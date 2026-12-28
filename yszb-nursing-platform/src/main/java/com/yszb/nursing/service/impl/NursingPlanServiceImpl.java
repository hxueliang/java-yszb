package com.yszb.nursing.service.impl;

import java.security.Security;
import java.util.List;

import cn.hutool.core.bean.BeanDesc;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor;
import com.yszb.common.utils.DateUtils;
import com.yszb.common.utils.SecurityUtils;
import com.yszb.nursing.controller.dto.NursingPlanDto;
import com.yszb.nursing.controller.vo.NursingPlanVo;
import com.yszb.nursing.domain.NursingProjectPlan;
import com.yszb.nursing.mapper.NursingProjectPlanMapper;
import com.yszb.nursing.service.INursingProjectPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.yszb.nursing.mapper.NursingPlanMapper;
import com.yszb.nursing.domain.NursingPlan;
import com.yszb.nursing.service.INursingPlanService;

/**
 * 护理计划Service业务层处理
 * 
 * @author hxl
 * @date 2026-12-25
 */
@Service
public class NursingPlanServiceImpl implements INursingPlanService 
{
    @Autowired
    private NursingPlanMapper nursingPlanMapper;

    @Autowired
    private INursingProjectPlanService nursingProjectPlanServiceImpl;

    /**
     * 查询护理计划
     * 
     * @param id 护理计划主键
     * @return 护理计划
     */
    @Override
    public NursingPlanVo selectNursingPlanById(Long id)
    {
        return nursingPlanMapper.findById(id);
    }

    /**
     * 查询护理计划列表
     * 
     * @param nursingPlan 护理计划
     * @return 护理计划
     */
    @Override
    public List<NursingPlan> selectNursingPlanList(NursingPlan nursingPlan)
    {
        return nursingPlanMapper.selectNursingPlanList(nursingPlan);
    }

    /**
     * 新增护理计划
     * 
     * @param nursingPlanDto 护理计划
     * @return 结果
     */
    @Override
    public int insertNursingPlan(NursingPlanDto nursingPlanDto)
    {
        // 1.增加护理计划
        NursingPlan plan = new NursingPlan();
        BeanUtil.copyProperties(nursingPlanDto, plan);

        Long userId = SecurityUtils.getUserId();

        plan.setId(null);
        plan.setCreateTime(DateUtils.getNowDate());
        plan.setUpdateTime(DateUtils.getNowDate());
        plan.setCreateBy(userId.toString());
        plan.setUpdateBy(userId.toString());

        int row = nursingPlanMapper.insertNursingPlan(plan);

        // 2.增加护理计划与护理项目关系数据
        List<NursingProjectPlan> projectPlans = nursingPlanDto.getProjectPlans();

        if(CollUtil.isNotEmpty(projectPlans)){
            projectPlans.stream().forEach(pp -> {
                pp.setId(null);
                pp.setPlanId(plan.getId()); // plan，insert完成，可以通过plan.getId()获取id
                pp.setCreateTime(DateUtils.getNowDate());
                pp.setUpdateTime(DateUtils.getNowDate());
                pp.setCreateBy(userId.toString());
                pp.setUpdateBy(userId.toString());
            });

            nursingProjectPlanServiceImpl.addList(projectPlans);
        }

        return row;

    }

    /**
     * 修改护理计划
     *
     * @param nursingPlanDto 护理计划
     * @return 结果
     */
    @Override
    public int updateNursingPlan(NursingPlanDto nursingPlanDto)
    {
        // 1.修改护理计划
        NursingPlan plan = new NursingPlan();
        BeanUtil.copyProperties(nursingPlanDto, plan);

        Long userId = SecurityUtils.getUserId();
        plan.setUpdateTime(DateUtils.getNowDate());
        plan.setUpdateBy(userId.toString());

        int row = nursingPlanMapper.updateNursingPlan(plan);

        // 2.护理项目列表不为空时，删除中间表旧数据后重新插入
        List<NursingProjectPlan> projectPlans = nursingPlanDto.getProjectPlans();
        if (CollUtil.isNotEmpty(projectPlans)) {
            Long planId = nursingPlanDto.getId().longValue();
            nursingProjectPlanServiceImpl.deleteByPlanIds(new Long[]{planId});

            projectPlans.forEach(pp -> {
                pp.setId(null);
                pp.setPlanId(planId);
                pp.setCreateTime(DateUtils.getNowDate());
                pp.setUpdateTime(DateUtils.getNowDate());
                pp.setCreateBy(userId.toString());
                pp.setUpdateBy(userId.toString());
            });

            nursingProjectPlanServiceImpl.addList(projectPlans);
        }

        return row;
    }

    /**
     * 批量删除护理计划
     *
     * @param ids 需要删除的护理计划主键
     * @return 结果
     */
    @Override
    public int deleteNursingPlanByIds(Long[] ids)
    {
        // 先删除护理计划与项目关联数据，再删除护理计划
        nursingProjectPlanServiceImpl.deleteByPlanIds(ids);
        return nursingPlanMapper.deleteNursingPlanByIds(ids);
    }

    /**
     * 删除护理计划信息
     *
     * @param id 护理计划主键
     * @return 结果
     */
    @Override
    public int deleteNursingPlanById(Long id)
    {
        nursingProjectPlanServiceImpl.deleteByPlanIds(new Long[]{id});
        return nursingPlanMapper.deleteNursingPlanById(id);
    }
}

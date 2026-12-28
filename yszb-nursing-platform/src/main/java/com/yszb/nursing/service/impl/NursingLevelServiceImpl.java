package com.yszb.nursing.service.impl;

import java.util.List;
import com.yszb.common.utils.DateUtils;
import com.yszb.common.utils.SecurityUtils;
import com.yszb.nursing.controller.vo.NursingLevelVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.yszb.nursing.mapper.NursingLevelMapper;
import com.yszb.nursing.domain.NursingLevel;
import com.yszb.nursing.service.INursingLevelService;

/**
 * 护理等级Service业务层处理
 * 
 * @author hxl
 * @date 2026-12-25
 */
@Service
public class NursingLevelServiceImpl implements INursingLevelService 
{
    @Autowired
    private NursingLevelMapper nursingLevelMapper;

    /**
     * 查询护理等级
     * 
     * @param id 护理等级主键
     * @return 护理等级
     */
    @Override
    public NursingLevel selectNursingLevelById(Long id)
    {
        return nursingLevelMapper.selectNursingLevelById(id);
    }

    /**
     * 查询护理等级列表
     * 
     * @param nursingLevel 护理等级
     * @return 护理等级
     */
    @Override
    public List<NursingLevelVo> selectNursingLevelList(NursingLevel nursingLevel)
    {
        return nursingLevelMapper.selectNursingLevelList(nursingLevel);
    }

    /**
     * 新增护理等级
     *
     * @param nursingLevel 护理等级
     * @return 结果
     */
    @Override
    public int insertNursingLevel(NursingLevel nursingLevel)
    {
        Long userId = SecurityUtils.getUserId();
        nursingLevel.setId(null);
        nursingLevel.setCreateTime(DateUtils.getNowDate());
        nursingLevel.setUpdateTime(DateUtils.getNowDate());
        nursingLevel.setCreateBy(userId.toString());
        nursingLevel.setUpdateBy(userId.toString());
        return nursingLevelMapper.insertNursingLevel(nursingLevel);
    }

    /**
     * 修改护理等级
     *
     * @param nursingLevel 护理等级
     * @return 结果
     */
    @Override
    public int updateNursingLevel(NursingLevel nursingLevel)
    {
        Long userId = SecurityUtils.getUserId();
        nursingLevel.setUpdateTime(DateUtils.getNowDate());
        nursingLevel.setUpdateBy(userId.toString());
        return nursingLevelMapper.updateNursingLevel(nursingLevel);
    }

    /**
     * 批量删除护理等级
     * 
     * @param ids 需要删除的护理等级主键
     * @return 结果
     */
    @Override
    public int deleteNursingLevelByIds(Long[] ids)
    {
        return nursingLevelMapper.deleteNursingLevelByIds(ids);
    }

    /**
     * 删除护理等级信息
     * 
     * @param id 护理等级主键
     * @return 结果
     */
    @Override
    public int deleteNursingLevelById(Long id)
    {
        return nursingLevelMapper.deleteNursingLevelById(id);
    }
}

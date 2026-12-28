package com.yszb.nursing.controller.vo;

import com.yszb.nursing.domain.NursingProjectPlan;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NursingPlanVo {
    private Integer id; // 编辑
    private String planName; // 计划名称
    private Integer sortNo; // 排序号
    private Integer status; // 状态（0：禁用，1：启用）
    private List<NursingProjectPlan> projectPlans; // 护理项目计划列表
}

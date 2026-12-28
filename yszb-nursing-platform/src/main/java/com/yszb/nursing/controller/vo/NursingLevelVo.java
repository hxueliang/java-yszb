package com.yszb.nursing.controller.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NursingLevelVo {
    private Long id; // 护理等级ID
    private String name; // 等级名称
    private Long planId; // 护理计划ID
    private BigDecimal fee; // 护理费用
    private Integer status; // 状态（0：禁用，1：启用）
    private String description; // 等级说明
    private String nursingPlanName; // 护理计划名称
    private String remark; // 备注
    private String createBy; // 创建人
    private Date createTime; // 创建时间
    private String updateBy; // 更新人
    private Date updateTime; // 更新时间
}

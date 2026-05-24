package com.goldengym.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 运动目标视图对象，用于返回给前端的目标数据
 */
@Data
public class GoalVO {
    /** 目标ID */
    private Long id;
    /** 目标周期 */
    private String period;
    /** 目标运动天数 */
    private Integer targetDays;
    /** 目标运动时长（分钟） */
    private Integer targetDuration;
    /** 目标消耗卡路里 */
    private Integer targetCalories;
    /** 是否已完成 */
    private Boolean completed;
    /** 创建时间 */
    private LocalDateTime createTime;
}

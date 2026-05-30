package com.goldengym.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 运动目标数据传输对象，用于创建目标时的参数校验
 */
@Data
public class GoalDTO {
    /** 用户ID，必填 */
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    /** 目标周期（如 week、month），必填 */
    @NotBlank(message = "目标周期不能为空")
    private String period;

    /** 目标运动天数，选填 */
    private Integer targetDays;
    /** 目标运动时长（分钟），选填 */
    private Integer targetDuration;
    /** 目标消耗卡路里，选填 */
    private Integer targetCalories;
}

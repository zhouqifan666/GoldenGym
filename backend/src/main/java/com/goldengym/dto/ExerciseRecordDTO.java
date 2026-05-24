package com.goldengym.dto;

import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * 运动记录数据传输对象，用于新增/更新运动记录时的参数校验
 */
@Data
public class ExerciseRecordDTO {
    /** 用户ID，必填 */
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    /** 运动类型，必填 */
    @NotBlank(message = "运动类型不能为空")
    private String type;

    /** 运动日期，必填 */
    @NotNull(message = "运动日期不能为空")
    private LocalDate date;

    /** 运动时长（分钟），必填且必须大于0 */
    @NotNull(message = "运动时长不能为空")
    @Min(value = 1, message = "运动时长必须大于0")
    private Integer duration;

    /** 消耗卡路里，选填 */
    private Integer calories;
    /** 平均心率，选填 */
    private Integer avgHeartRate;
    /** 备注，选填 */
    private String note;
}

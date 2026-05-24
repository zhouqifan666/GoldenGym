package com.goldengym.vo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 运动记录视图对象，用于返回给前端的运动记录数据
 */
@Data
public class ExerciseRecordVO {
    /** 记录ID */
    private Long id;
    /** 运动类型 */
    private String type;
    /** 运动日期 */
    private LocalDate date;
    /** 运动时长（分钟） */
    private Integer duration;
    /** 消耗卡路里 */
    private Integer calories;
    /** 平均心率 */
    private Integer avgHeartRate;
    /** 备注 */
    private String note;
    /** 创建时间 */
    private LocalDateTime createTime;
}

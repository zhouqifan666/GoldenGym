package com.goldengym.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 运动记录实体类，对应数据库 exercise_record 表
 */
@Data
@TableName("exercise_record")
public class ExerciseRecord {
    /** 主键ID，自增 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 用户ID */
    private Long userId;
    /** 运动类型（如跑步、游泳、健身等） */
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

package com.goldengym.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 运动目标实体类，对应数据库 exercise_goal 表
 */
@Data
@TableName("exercise_goal")
public class ExerciseGoal {
    /** 主键ID，自增 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 用户ID */
    private Long userId;
    /** 目标周期（如 week、month） */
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

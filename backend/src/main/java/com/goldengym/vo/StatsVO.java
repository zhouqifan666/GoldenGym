package com.goldengym.vo;

import lombok.Data;

/**
 * 统计视图对象，用于返回运动统计数据
 */
@Data
public class StatsVO {
    /** 运动记录总次数 */
    private Integer count;
    /** 运动天数（去重） */
    private Integer days;
    /** 总运动时长（分钟） */
    private Integer totalDuration;
    /** 总消耗卡路里 */
    private Integer totalCalories;
}

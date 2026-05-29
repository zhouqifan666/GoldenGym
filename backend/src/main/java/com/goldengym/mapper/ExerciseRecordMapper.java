package com.goldengym.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.goldengym.entity.ExerciseRecord;
import com.goldengym.vo.StatsVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

/**
 * 运动记录Mapper接口，提供基础CRUD及自定义聚合查询
 */
@Mapper
public interface ExerciseRecordMapper extends BaseMapper<ExerciseRecord> {

    /**
     * 查询指定用户某年月内有运动记录的日期列表（去重），用于日历打点
     */
    @Select("SELECT DISTINCT date FROM exercise_record WHERE user_id = #{userId} AND YEAR(date) = #{year} AND MONTH(date) = #{month}")
    List<LocalDate> selectCalendarDates(@Param("userId") Long userId, @Param("year") int year, @Param("month") int month);

    /**
     * 按日期范围统计用户的运动数据（次数、天数、总时长、总卡路里）
     */
    @Select("SELECT COUNT(*) as count, COUNT(DISTINCT date) as days, IFNULL(SUM(duration),0) as totalDuration, IFNULL(SUM(calories),0) as totalCalories " +
            "FROM exercise_record WHERE user_id = #{userId} AND date >= #{startDate} AND date <= #{endDate}")
    StatsVO selectStatsByDateRange(@Param("userId") Long userId, @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    /**
     * 统计用户全部运动数据（次数、总时长、总卡路里）
     */
    @Select("SELECT COUNT(*) as count, COUNT(DISTINCT date) as days, IFNULL(SUM(duration),0) as totalDuration, IFNULL(SUM(calories),0) as totalCalories " +
            "FROM exercise_record WHERE user_id = #{userId}")
    StatsVO selectTotalStats(@Param("userId") Long userId);
}

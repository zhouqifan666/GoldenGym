package com.goldengym.service;

import com.goldengym.common.Result;
import com.goldengym.dto.ExerciseRecordDTO;
import com.goldengym.vo.ExerciseRecordVO;
import com.goldengym.vo.StatsVO;

import java.util.List;
import java.util.Map;

/**
 * 运动记录服务接口，定义运动打卡相关的业务方法
 */
public interface ExerciseService {
    /** 新增运动打卡记录 */
    Result<Void> addRecord(ExerciseRecordDTO dto);
    /** 分页查询运动记录，支持按类型和周期筛选 */
    Result<Map<String, Object>> getRecords(Long userId, Integer page, Integer size, String type, String period);
    /** 获取本周运动统计 */
    Result<StatsVO> getWeekStats(Long userId);
    /** 获取本月运动统计 */
    Result<StatsVO> getMonthStats(Long userId);
    /** 获取全部运动统计 */
    Result<StatsVO> getTotalStats(Long userId);
    /** 按类型和周期筛选统计运动数据 */
    Result<StatsVO> getFilteredStats(Long userId, String type, String period);
    /** 获取指定年月有运动记录的日期列表，用于日历打点 */
    Result<List<String>> getCalendarDates(Long userId, int year, int month);
    /** 获取某一天的详细运动记录 */
    Result<List<ExerciseRecordVO>> getRecordsByDate(Long userId, String date);
    /** 删除运动记录 */
    Result<Void> deleteRecord(Long id, Long userId);
    /** 更新运动记录 */
    Result<Void> updateRecord(Long id, ExerciseRecordDTO dto);
}

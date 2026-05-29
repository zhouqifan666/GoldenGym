package com.goldengym.controller;

import com.goldengym.common.Result;
import com.goldengym.dto.ExerciseRecordDTO;
import com.goldengym.service.ExerciseService;
import com.goldengym.vo.ExerciseRecordVO;
import com.goldengym.vo.StatsVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 运动记录控制器，提供运动打卡相关的RESTful API
 */
@RestController
@RequestMapping("/api/exercise")
public class ExerciseController {

    @Autowired
    private ExerciseService exerciseService;

    /** 新增运动打卡记录 */
    @PostMapping("/record")
    public Result<Void> addRecord(@Valid @RequestBody ExerciseRecordDTO dto) {
        return exerciseService.addRecord(dto);
    }

    /** 分页查询运动记录，支持按运动类型和周期筛选 */
    @GetMapping("/records")
    public Result<Map<String, Object>> getRecords(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String period) {
        return exerciseService.getRecords(userId, page, size, type, period);
    }

    /** 删除运动记录 */
    @DeleteMapping("/record/{id}")
    public Result<Void> deleteRecord(@PathVariable Long id, @RequestParam Long userId) {
        return exerciseService.deleteRecord(id, userId);
    }

    /** 更新运动记录（支持部分更新，仅传需要修改的字段即可） */
    @PutMapping("/record/{id}")
    public Result<Void> updateRecord(@PathVariable Long id, @RequestBody ExerciseRecordDTO dto) {
        return exerciseService.updateRecord(id, dto);
    }

    /** 获取本周运动统计 */
    @GetMapping("/stats/week")
    public Result<StatsVO> getWeekStats(@RequestParam Long userId) {
        return exerciseService.getWeekStats(userId);
    }

    /** 获取本月运动统计 */
    @GetMapping("/stats/month")
    public Result<StatsVO> getMonthStats(@RequestParam Long userId) {
        return exerciseService.getMonthStats(userId);
    }

    /** 获取全部运动统计 */
    @GetMapping("/stats/total")
    public Result<StatsVO> getTotalStats(@RequestParam Long userId) {
        return exerciseService.getTotalStats(userId);
    }

    /** 按类型和周期筛选统计运动数据 */
    @GetMapping("/stats/filtered")
    public Result<StatsVO> getFilteredStats(
            @RequestParam Long userId,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String period) {
        return exerciseService.getFilteredStats(userId, type, period);
    }

    /** 获取指定年月有运动记录的日期列表，用于日历打点 */
    @GetMapping("/calendar/{year}/{month}")
    public Result<List<String>> getCalendarDates(
            @PathVariable int year,
            @PathVariable int month,
            @RequestParam Long userId) {
        return exerciseService.getCalendarDates(userId, year, month);
    }

    /** 获取某一天的详细运动记录 */
    @GetMapping("/records/{date}")
    public Result<List<ExerciseRecordVO>> getRecordsByDate(
            @PathVariable String date,
            @RequestParam Long userId) {
        return exerciseService.getRecordsByDate(userId, date);
    }
}

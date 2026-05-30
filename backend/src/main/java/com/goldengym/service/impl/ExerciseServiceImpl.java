package com.goldengym.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.goldengym.common.Result;
import com.goldengym.dto.ExerciseRecordDTO;
import com.goldengym.entity.ExerciseRecord;
import com.goldengym.mapper.ExerciseRecordMapper;
import com.goldengym.service.ExerciseService;
import com.goldengym.vo.ExerciseRecordVO;
import com.goldengym.vo.StatsVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 运动记录服务实现类
 */
@Service
public class ExerciseServiceImpl implements ExerciseService {

    @Autowired
    private ExerciseRecordMapper exerciseRecordMapper;

    /**
     * 新增运动打卡记录，将DTO转为实体后插入数据库
     */
    @Override
    public Result<Void> addRecord(ExerciseRecordDTO dto) {
        ExerciseRecord record = new ExerciseRecord();
        BeanUtils.copyProperties(dto, record);
        exerciseRecordMapper.insert(record);
        return Result.success();
    }

    /**
     * 分页查询运动记录，支持按运动类型和周期筛选
     * 周期筛选：week=本周（周一到周日），month=本月
     * 按日期降序、时长降序排列，返回记录列表及分页信息
     */
    @Override
    public Result<Map<String, Object>> getRecords(Long userId, Integer page, Integer size, String type, String period) {
        Page<ExerciseRecord> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<ExerciseRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ExerciseRecord::getUserId, userId);
        if (StringUtils.hasText(type)) {
            wrapper.eq(ExerciseRecord::getType, type);
        }
        if ("week".equals(period)) {
            LocalDate today = LocalDate.now();
            LocalDate startOfWeek = today.with(DayOfWeek.MONDAY);
            LocalDate endOfWeek = today.with(DayOfWeek.SUNDAY);
            wrapper.ge(ExerciseRecord::getDate, startOfWeek);
            wrapper.le(ExerciseRecord::getDate, endOfWeek);
        } else if ("month".equals(period)) {
            YearMonth currentMonth = YearMonth.now();
            LocalDate startOfMonth = currentMonth.atDay(1);
            LocalDate endOfMonth = currentMonth.atEndOfMonth();
            wrapper.ge(ExerciseRecord::getDate, startOfMonth);
            wrapper.le(ExerciseRecord::getDate, endOfMonth);
        }
        wrapper.orderByDesc(ExerciseRecord::getDate)
                .orderByDesc(ExerciseRecord::getDuration);
        exerciseRecordMapper.selectPage(pageParam, wrapper);

        List<ExerciseRecordVO> voList = pageParam.getRecords().stream().map(r -> {
            ExerciseRecordVO vo = new ExerciseRecordVO();
            BeanUtils.copyProperties(r, vo);
            return vo;
        }).collect(Collectors.toList());

        Map<String, Object> result = new java.util.HashMap<>();
        result.put("records", voList);
        result.put("total", pageParam.getTotal());
        result.put("page", page);
        result.put("size", size);
        return Result.success(result);
    }

    /**
     * 获取本周运动统计（周一到周日）
     */
    @Override
    public Result<StatsVO> getWeekStats(Long userId) {
        LocalDate today = LocalDate.now();
        LocalDate startOfWeek = today.with(DayOfWeek.MONDAY);
        LocalDate endOfWeek = today.with(DayOfWeek.SUNDAY);
        StatsVO stats = exerciseRecordMapper.selectStatsByDateRange(userId, startOfWeek, endOfWeek);
        return Result.success(stats);
    }

    /**
     * 获取本月运动统计（月初到月末）
     */
    @Override
    public Result<StatsVO> getMonthStats(Long userId) {
        YearMonth currentMonth = YearMonth.now();
        LocalDate startOfMonth = currentMonth.atDay(1);
        LocalDate endOfMonth = currentMonth.atEndOfMonth();
        StatsVO stats = exerciseRecordMapper.selectStatsByDateRange(userId, startOfMonth, endOfMonth);
        return Result.success(stats);
    }

    /**
     * 获取全部运动统计
     */
    @Override
    public Result<StatsVO> getTotalStats(Long userId) {
        StatsVO stats = exerciseRecordMapper.selectTotalStats(userId);
        return Result.success(stats);
    }

    /**
     * 按类型和周期筛选统计运动数据
     * 周期筛选：week=本周（周一到周日），month=本月
     */
    @Override
    public Result<StatsVO> getFilteredStats(Long userId, String type, String period) {
        LocalDate startDate = null;
        LocalDate endDate = null;
        if ("week".equals(period)) {
            LocalDate today = LocalDate.now();
            startDate = today.with(DayOfWeek.MONDAY);
            endDate = today.with(DayOfWeek.SUNDAY);
        } else if ("month".equals(period)) {
            YearMonth currentMonth = YearMonth.now();
            startDate = currentMonth.atDay(1);
            endDate = currentMonth.atEndOfMonth();
        }
        StatsVO stats = exerciseRecordMapper.selectFilteredStats(userId,
                (type != null && !type.isEmpty()) ? type : null, startDate, endDate);
        return Result.success(stats);
    }

    /**
     * 获取指定年月有运动记录的日期列表，格式化为yyyy-MM-dd字符串
     */
    @Override
    public Result<List<String>> getCalendarDates(Long userId, int year, int month) {
        List<LocalDate> dates = exerciseRecordMapper.selectCalendarDates(userId, year, month);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<String> dateStrings = dates.stream()
                .map(d -> d.format(formatter))
                .collect(Collectors.toList());
        return Result.success(dateStrings);
    }

    /**
     * 查询某一天的所有运动记录，按创建时间降序排列
     */
    @Override
    public Result<List<ExerciseRecordVO>> getRecordsByDate(Long userId, String date) {
        LocalDate localDate = LocalDate.parse(date);
        LambdaQueryWrapper<ExerciseRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ExerciseRecord::getUserId, userId)
                .eq(ExerciseRecord::getDate, localDate)
                .orderByDesc(ExerciseRecord::getCreateTime);
        List<ExerciseRecord> records = exerciseRecordMapper.selectList(wrapper);
        List<ExerciseRecordVO> voList = records.stream().map(r -> {
            ExerciseRecordVO vo = new ExerciseRecordVO();
            BeanUtils.copyProperties(r, vo);
            return vo;
        }).collect(Collectors.toList());
        return Result.success(voList);
    }

    /**
     * 根据ID删除运动记录，需校验记录归属
     */
    @Override
    public Result<Void> deleteRecord(Long id, Long userId) {
        ExerciseRecord record = exerciseRecordMapper.selectById(id);
        if (record == null) {
            return Result.fail("记录不存在");
        }
        if (!userId.equals(record.getUserId())) {
            return Result.fail(403, "无权删除此记录");
        }
        exerciseRecordMapper.deleteById(id);
        return Result.success();
    }

    /**
     * 更新运动记录，仅更新非空字段（部分更新策略）
     */
    @Override
    public Result<Void> updateRecord(Long id, ExerciseRecordDTO dto) {
        ExerciseRecord record = exerciseRecordMapper.selectById(id);
        if (record == null) {
            return Result.fail("记录不存在");
        }
        if (dto.getUserId() != null && !dto.getUserId().equals(record.getUserId())) {
            return Result.fail(403, "无权修改此记录");
        }
        if (dto.getType() != null) record.setType(dto.getType());
        if (dto.getDate() != null) record.setDate(dto.getDate());
        if (dto.getDuration() != null) record.setDuration(dto.getDuration());
        if (dto.getCalories() != null) record.setCalories(dto.getCalories());
        if (dto.getAvgHeartRate() != null) record.setAvgHeartRate(dto.getAvgHeartRate());
        if (dto.getNote() != null) record.setNote(dto.getNote());
        exerciseRecordMapper.updateById(record);
        return Result.success();
    }
}

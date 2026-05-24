package com.goldengym.controller;

import com.goldengym.common.Result;
import com.goldengym.dto.GoalDTO;
import com.goldengym.service.GoalService;
import com.goldengym.vo.GoalVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 运动目标控制器，提供目标管理相关的RESTful API
 */
@RestController
@RequestMapping("/api/goal")
public class GoalController {

    @Autowired
    private GoalService goalService;

    /** 创建运动目标 */
    @PostMapping("/create")
    public Result<Void> createGoal(@Valid @RequestBody GoalDTO dto) {
        return goalService.createGoal(dto);
    }

    /** 查询用户的所有目标列表 */
    @GetMapping("/list")
    public Result<List<GoalVO>> listGoals(@RequestParam Long userId) {
        return goalService.listGoals(userId);
    }

    /** 切换目标的完成状态 */
    @PutMapping("/{id}/complete")
    public Result<Void> toggleComplete(@PathVariable Long id) {
        return goalService.toggleComplete(id);
    }

    /** 删除运动目标 */
    @DeleteMapping("/{id}")
    public Result<Void> deleteGoal(@PathVariable Long id) {
        return goalService.deleteGoal(id);
    }
}

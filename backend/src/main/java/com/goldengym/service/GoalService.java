package com.goldengym.service;

import com.goldengym.common.Result;
import com.goldengym.dto.GoalDTO;
import com.goldengym.vo.GoalVO;

import java.util.List;

/**
 * 运动目标服务接口，定义目标管理相关的业务方法
 */
public interface GoalService {
    /** 创建运动目标 */
    Result<Void> createGoal(GoalDTO dto);
    /** 查询用户的所有目标列表 */
    Result<List<GoalVO>> listGoals(Long userId);
    /** 切换目标的完成状态 */
    Result<Void> toggleComplete(Long id);
    /** 删除运动目标 */
    Result<Void> deleteGoal(Long id);
}

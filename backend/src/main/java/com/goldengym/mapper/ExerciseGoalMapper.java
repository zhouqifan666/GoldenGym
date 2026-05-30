package com.goldengym.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.goldengym.entity.ExerciseGoal;
import org.apache.ibatis.annotations.Mapper;

/**
 * 运动目标Mapper接口，继承MyBatis-Plus的BaseMapper提供基础CRUD操作
 */
@Mapper
public interface ExerciseGoalMapper extends BaseMapper<ExerciseGoal> {
}

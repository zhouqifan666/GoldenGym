package com.goldengym.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.goldengym.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户表Mapper接口，继承MyBatis-Plus的BaseMapper提供基础CRUD操作
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}

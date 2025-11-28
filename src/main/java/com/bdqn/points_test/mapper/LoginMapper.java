package com.bdqn.points_test.mapper;

import com.bdqn.points_test.entity.UsersEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 登入Mapper接口
 * */
@Mapper
public interface LoginMapper {
    @Select("SELECT * FROM `users` where username=#{username} and password_hash=#{password}")
    UsersEntity loginUser(@Param("username") String username, @Param("password") String password);
    @Select("SELECT userType FROM `users` WHERE username=#{username}")
    int getUsertype(@Param("username") String username);
}

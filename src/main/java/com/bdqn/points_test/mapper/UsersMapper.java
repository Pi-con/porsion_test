package com.bdqn.points_test.mapper;

import com.bdqn.points_test.entity.UsersEntity;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 用户管理Mapper
 * */
public interface UsersMapper {
    /**
     * 如果是老师页面显示所有
     * @return
     */
    @Select("SELECT * FROM users,membership_levels where users.membership_Name = membership_levels.level_name ORDER BY user_id LIMIT #{offset},#{pageSize}")

    @Results({
            @Result(property = "user_id",column = "user_id"),
            @Result(property = "username",column = "username"),
            @Result(property = "phone",column = "phone"),
            @Result(property = "register_date",column = "register_date"),
            @Result(property = "membership_Name",column = "membership_Name"),
            @Result(property = "membership_levels",column = "membership_levels")
    })
    List<UsersEntity> getAll(@Param("offset") int offset , @Param("pageSize") int pageSize);

    /**
     * 新增用户
     * @param usersEntity
     */
        @Insert("insert into users(username,phone,password_hash,userType,`status`,avatar_url) VALUE(#{username},#{phone},#{password_Hash},#{userType},#{status},#{avatar_url})")
        void UserAdd(UsersEntity usersEntity);
    /**
     * 修改状态
     * @param usersEntity
     */
    @Update("UPDATE users SET username=#{username},phone=#{phone},status=#{status},membership_Name=#{membership_Name} where user_id=#{user_id}")
    UsersEntity UserStatus(UsersEntity usersEntity);

    /**
     * 根据id获取数据
     * @param usersEntity
     * @return
     */
    @Select("SELECT * FROM `users` where user_id=#{user_id}")
    List<UsersEntity> getByUsername(UsersEntity usersEntity);

}

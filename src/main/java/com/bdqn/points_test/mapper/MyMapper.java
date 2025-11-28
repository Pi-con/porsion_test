package com.bdqn.points_test.mapper;

import com.bdqn.points_test.entity.ActivityLogsEntity;
import com.bdqn.points_test.entity.UsersEntity;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 我的Mapper
 * */
public interface MyMapper {
    @Update({
            "UPDATE users ",
            "SET username = #{username}, ",
            "phone = #{phone}, ",
            "membership_level = #{membership_level}, ",
            "password_hash = CASE ",
            "  WHEN #{password_hash} IS NOT NULL AND #{password_hash} != '' ",
            "  THEN #{password_hash} ",
            "  ELSE password_hash ",
            "END ",
            "WHERE user_id = #{user_id}"
    })
    int update(UsersEntity user);
    @Select(" SELECT user_id, username, register_date, last_login, membership_Name, verified, total_points_earned, current_points, points_spent FROM users WHERE user_id=#{user_id}")
    UsersEntity Select(@Param("user_id")int user_id);

    @Select("SELECT * FROM activity_logs WHERE user_id = #{user_id} ORDER BY activity_date DESC LIMIT 5")
    List<ActivityLogsEntity> getRecentActivitiesByUserId(@Param("user_id") int user_id);

    // 根据用户ID获取当前头像URL
    @Select("SELECT * FROM users WHERE user_id = #{userId}")
    UsersEntity getAvatarUrl(@Param("userId") Long userId);

    // 更新用户头像URL
    @Update("UPDATE users SET avatar_url = #{avatarUrl} WHERE user_id = #{userId}")
    int updateAvatarUrl(@Param("userId") Long userId, @Param("avatarUrl") String avatarUrl);

    // 检查用户是否存在
    @Select("SELECT COUNT(*) FROM users WHERE user_id = #{userId}")
    int checkUserExists(@Param("userId") Long userId);
}

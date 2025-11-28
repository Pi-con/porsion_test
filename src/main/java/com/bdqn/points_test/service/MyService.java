package com.bdqn.points_test.service;

import com.bdqn.points_test.entity.ActivityLogsEntity;
import com.bdqn.points_test.entity.UsersEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * 我的Service接口
 * */
@Service
public interface MyService {
    int update(UsersEntity usersEntity);
    UsersEntity Select(int id);
    List<ActivityLogsEntity> getRecentActivitiesByUserId(int user_id);

    /**
     * 上传用户头像
     * @param userId 用户ID
     * @param file 头像文件
     * @return 包含操作结果的Map
     */
    Map<String, Object> uploadAvatar(Long userId, MultipartFile file);

    /**
     * 获取用户当前头像URL
     * @param userId 用户ID
     * @return 头像URL
     */
    UsersEntity getCurrentAvatar(Long userId);
}

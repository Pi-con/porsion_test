package com.bdqn.points_test.service;

import com.bdqn.points_test.entity.UsersEntity;

/**
 * 登入Service接口
 * */
public interface LoginService {
    UsersEntity loginUser(String username,String password);
    int getUsertype(String username);
}

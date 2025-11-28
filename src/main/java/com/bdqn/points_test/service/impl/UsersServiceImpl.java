package com.bdqn.points_test.service.impl;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.mapper.UsersMapper;
import com.bdqn.points_test.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * 用户管理Service实现接口
 * */
@Service
public class UsersServiceImpl implements UsersService {
    @Autowired
    UsersMapper usersMapper;

    @Override
    public List<UsersEntity> getAll(int offset,int pageSize) {
        return usersMapper.getAll((offset-1)*pageSize, pageSize);
    }

    @Override
    public void UserAdd(UsersEntity usersEntity) {
        usersMapper.UserAdd(usersEntity);
    }

    @Override
    public UsersEntity UserStatus(UsersEntity usersEntity) {
        return usersMapper.UserStatus(usersEntity);
    }





    @Override
    public void addActive_url(String active_url) {

    }

}

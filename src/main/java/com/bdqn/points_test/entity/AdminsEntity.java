package com.bdqn.points_test.entity;
import java.util.Date;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * (Admins)实体类
 *
 * @author makejava
 * @since 2025-05-28 15:55:40
 */


@Data
@AllArgsConstructor
@NoArgsConstructor

public class AdminsEntity implements Serializable {
    private static final long serialVersionUID = -75575369278657325L;
/**
     * 管理员ID，自增主键
     */
    private Integer adminId;

/**
     * 管理员用户名，唯一
     */
    private String username;

/**
     * 密码哈希值
     */
    private String passwordHash;

/**
     * 头像URL
     */
    private String avatarUrl;

/**
     * 最后登录时间
     */
    private Date lastLogin;

/**
     * 角色(admin/teacher/student)
     */
    private Object role;

/**
     * 状态(active/disabled)
     */
    private Object status;



}


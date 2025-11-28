package com.bdqn.points_test.entity;
import java.util.Date;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * (PointTransactions)实体类
 *
 * @author makejava
 * @since 2025-05-28 15:55:40
 */


@Data
@AllArgsConstructor
@NoArgsConstructor

public class PointTransactionsEntity implements Serializable {
    private static final long serialVersionUID = 115966326309166053L;
/**
     * 交易ID，自增主键
     */
    private Integer transactionId;

/**
     * 外键关联users表
     */
    private Integer userId;

/**
     * 积分变动值(正为增加，负为减少)
     */
    private Integer pointsChange;

/**
     * 交易类型(earn/spend/adjust/expire)
     */
    private Object transactionType;

/**
     * 交易时间，默认为当前时间
     */
    private Date transactionDate;

/**
     * 交易描述
     */
    private String description;

/**
     * 相关活动
     */
    private String relatedActivity;



}


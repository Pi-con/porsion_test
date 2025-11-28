package com.bdqn.points_test.service;

import com.bdqn.points_test.entity.RedemptionsEntity;
import com.bdqn.points_test.entity.Transaction;

import java.util.List;

/**
 * 兑换记录Service接口
 * */
public interface TransactionsService {
    List<Transaction> getAll();
    int add(RedemptionsEntity redemptionsEntity);
}

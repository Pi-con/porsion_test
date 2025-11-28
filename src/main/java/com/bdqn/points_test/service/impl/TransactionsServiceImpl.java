package com.bdqn.points_test.service.impl;

import com.bdqn.points_test.entity.RedemptionsEntity;
import com.bdqn.points_test.entity.Transaction;
import com.bdqn.points_test.mapper.TransactionsMapper;
import com.bdqn.points_test.service.TransactionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 兑换记录Service实现接口
 * */
@Service
public class TransactionsServiceImpl implements TransactionsService {
    @Autowired
    private TransactionsMapper transactionsMapper;


    @Override
    public List<Transaction> getAll() {
        return transactionsMapper.getAll();
    }


    @Override
    public int add(RedemptionsEntity redemptionsEntity) {
        return transactionsMapper.add(redemptionsEntity);
    }
}

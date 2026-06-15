package com.zh.expense_tracker_shenshou.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zh.expense_tracker_shenshou.domain.po.Transactions;
import com.zh.expense_tracker_shenshou.service.TransactionsService;
import com.zh.expense_tracker_shenshou.mapper.TransactionsMapper;
import org.springframework.stereotype.Service;

/**
* @author asus
* @description 针对表【transactions】的数据库操作Service实现
* @createDate 2026-06-14 22:16:45
*/
@Service
public class TransactionsServiceImpl extends ServiceImpl<TransactionsMapper, Transactions>
    implements TransactionsService{

}





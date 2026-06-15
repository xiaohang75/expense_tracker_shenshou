package com.zh.expense_tracker_shenshou.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zh.expense_tracker_shenshou.domain.po.Users;
import com.zh.expense_tracker_shenshou.service.UsersService;
import com.zh.expense_tracker_shenshou.mapper.UsersMapper;
import org.springframework.stereotype.Service;

/**
* @author asus
* @description 针对表【users】的数据库操作Service实现
* @createDate 2026-06-14 22:16:48
*/
@Service
public class UsersServiceImpl extends ServiceImpl<UsersMapper, Users>
    implements UsersService{

}





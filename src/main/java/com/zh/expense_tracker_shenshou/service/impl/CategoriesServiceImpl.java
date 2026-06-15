package com.zh.expense_tracker_shenshou.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zh.expense_tracker_shenshou.domain.po.Categories;
import com.zh.expense_tracker_shenshou.service.CategoriesService;
import com.zh.expense_tracker_shenshou.mapper.CategoriesMapper;
import org.springframework.stereotype.Service;

/**
* @author asus
* @description 针对表【categories】的数据库操作Service实现
* @createDate 2026-06-14 22:16:39
*/
@Service
public class CategoriesServiceImpl extends ServiceImpl<CategoriesMapper, Categories>
    implements CategoriesService{

}





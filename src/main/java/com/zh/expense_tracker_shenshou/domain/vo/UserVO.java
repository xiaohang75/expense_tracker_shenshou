package com.zh.expense_tracker_shenshou.domain.vo;

import com.baomidou.mybatisplus.annotation.TableId;

public class UserVO {
    /**
     *
     */
    @TableId
    private String id;

    /**
     *
     */
    private String username;

    /**
     *
     */
    private String password;

    /**
     *
     */
    private String avatar;
}

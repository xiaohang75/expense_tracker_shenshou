package com.zh.expense_tracker_shenshou.exception;

/**
 * 业务异常
 */
public class BaseException extends RuntimeException{
    public BaseException() {
    }

    public BaseException(String msg) {
        super(msg);
    }
}
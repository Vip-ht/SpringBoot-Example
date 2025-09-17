package com.learnspb.jpasql.exception;

public enum ErrorCode {
    UNCATEGORIZED_ERROR(9999,"Uncategorized error"),
    USER_EXISTED(1002,"User existed"),
    USER_INVALID(1003,"Username must be at least 3 characters"),
    PASS_INVALID(1004, "Password must be at least 8 characters")
    ;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    private int code;
    private String message;

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}

package com.xhu.framework.common.exception;
//业务异常Biz即business

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter//自动生成get,set方法，调用该类中的变量
public class BizException extends RuntimeException{
    //异常码
    private String errorCode;
    //错误信息
    private String errorMessage;

    public BizException(BaseExceptionInterface baseExceptionInterface){
        this.errorCode=baseExceptionInterface.getErrorCode();
        this.errorMessage=baseExceptionInterface.getErrorMessage();
    }

}

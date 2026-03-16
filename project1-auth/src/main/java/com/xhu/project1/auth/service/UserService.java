package com.xhu.project1.auth.service;

import com.xhu.framework.common.response.Response;
import com.xhu.project1.auth.model.vo.user.UserLoginReqVO;

public interface UserService {

    /**
     * 登录与注册
     * @param userLoginReqVO
     * @return
     */
    Response<String> loginAndRegister(UserLoginReqVO userLoginReqVO);
}
package com.xhu.project1.auth.service.impl;

import com.xhu.framework.common.response.Response;
import com.xhu.project1.auth.model.vo.veriticationcode.SendVerificationCodeReqVO;

public interface VerificationCodeService {

    /**
     * 发送短信验证码
     *
     * @param sendVerificationCodeReqVO
     * @return
     */
    Response<?> send(SendVerificationCodeReqVO sendVerificationCodeReqVO);
}

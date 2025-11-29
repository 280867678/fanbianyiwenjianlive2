package com.seven.movie.commonservice.net.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.common.NetModelCallback;

public interface NetBizService extends BizService {
    void checkToken(NetModelCallback<Boolean> netModelCallback);

    void initNetEnv(NetModelCallback<Boolean> netModelCallback);

    void startCheckToken();
}

package com.seven.movie.net.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.net.service.NetBizService;
import com.seven.movie.net.global.CheckTokenManager;

@Route(name = "网络业务接口服务", path = "/net/service/NetBizService")
public class NetBizServiceImpl extends HBizService implements NetBizService {
    public void initNetEnv(NetModelCallback<Boolean> netModelCallback) {
    }

    public void startCheckToken() {
        CheckTokenManager.getInstance().startCheckToken();
    }

    public void checkToken(final NetModelCallback<Boolean> netModelCallback) {
        CheckTokenManager.getInstance().fetchToken(new NetModelCallback<Boolean>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(Boolean bool) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(bool);
                }
            }

            public void onFail(String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }
}

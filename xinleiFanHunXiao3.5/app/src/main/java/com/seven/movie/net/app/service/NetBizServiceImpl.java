package com.seven.movie.net.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.net.service.NetBizService;
import com.seven.movie.net.global.CheckTokenManager;

@Route(name = "网络业务接口服务", path = RouterHub.NetComponent.NET_BIZ_SERVICE)
/* loaded from: classes14.dex */
public class NetBizServiceImpl extends HBizService implements NetBizService {
    @Override // com.seven.movie.commonservice.net.service.NetBizService
    public void initNetEnv(NetModelCallback<Boolean> netModelCallback) {
    }

    @Override // com.seven.movie.commonservice.net.service.NetBizService
    public void startCheckToken() {
        CheckTokenManager.getInstance().startCheckToken();
    }

    @Override // com.seven.movie.commonservice.net.service.NetBizService
    public void checkToken(final NetModelCallback<Boolean> netModelCallback) {
        CheckTokenManager.getInstance().fetchToken(new NetModelCallback<Boolean>() { // from class: com.seven.movie.net.app.service.NetBizServiceImpl.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Boolean bool) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(bool);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }
}

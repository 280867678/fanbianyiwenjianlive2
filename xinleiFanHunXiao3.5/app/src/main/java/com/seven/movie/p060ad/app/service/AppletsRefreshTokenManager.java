package com.seven.movie.p060ad.app.service;

import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.p060ad.mvp.model.api.Api;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* renamed from: com.seven.movie.ad.app.service.AppletsRefreshTokenManager */
/* loaded from: classes8.dex */
public class AppletsRefreshTokenManager {
    private static AppletsRefreshTokenManager appletsRefreshTokenManager;

    /* renamed from: com.seven.movie.ad.app.service.AppletsRefreshTokenManager$RefreshTokenResultListener */
    /* loaded from: classes8.dex */
    interface RefreshTokenResultListener {
        void onError();

        void onSuccess(String str);
    }

    public static AppletsRefreshTokenManager getInstance() {
        if (appletsRefreshTokenManager == null) {
            appletsRefreshTokenManager = new AppletsRefreshTokenManager();
        }
        return appletsRefreshTokenManager;
    }

    public void refreshGameToken(int i, final RefreshTokenResultListener refreshTokenResultListener) {
        AppComponent obtainAppComponentFromContext = ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp());
        BaseReq<Integer> baseReq = new BaseReq<>();
        baseReq.setData(Integer.valueOf(i));
        ((Api) obtainAppComponentFromContext.repositoryManager().obtainRetrofitService(Api.class)).fetchAppletToken(baseReq).subscribeOn(Schedulers.m107io()).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new ResultHandleSubscriber() { // from class: com.seven.movie.ad.app.service.AppletsRefreshTokenManager.1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) {
                refreshTokenResultListener.onSuccess(obj.toString());
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                refreshTokenResultListener.onError();
            }
        });
    }
}

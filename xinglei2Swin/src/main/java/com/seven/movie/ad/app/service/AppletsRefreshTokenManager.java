package com.seven.movie.ad.app.service;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.ad.mvp.model.api.Api;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.BaseReq;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class AppletsRefreshTokenManager {
    private static AppletsRefreshTokenManager appletsRefreshTokenManager;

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
        BaseReq baseReq = new BaseReq();
        baseReq.setData(Integer.valueOf(i));
        ((Api) obtainAppComponentFromContext.repositoryManager().obtainRetrofitService(Api.class)).fetchAppletToken(baseReq).subscribeOn(Schedulers.io()).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new ResultHandleSubscriber() {
            public void onSuccessHandler(Object obj) {
                refreshTokenResultListener.onSuccess(obj.toString());
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                refreshTokenResultListener.onError();
            }
        });
    }
}

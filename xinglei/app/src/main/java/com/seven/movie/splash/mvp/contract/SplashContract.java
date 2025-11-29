package com.seven.movie.splash.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.ad.bean.PBootADs;

/* loaded from: classes4.dex */
public interface SplashContract {

    /* loaded from: classes5.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes5.dex */
    public interface View extends IView {
        void onFail(String str);

        void showNetworkErrorDialog();

        void showSplashAD(PBootADs pBootADs);

        void startCountdown();
    }
}

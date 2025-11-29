package com.seven.movie.splash.mvp.presenter.base;

import com.seven.movie.commonservice.p069ad.bean.PBootADs;

/* loaded from: classes4.dex */
public interface StartupTaskListener {
    void showNetworkErrorView();

    void showSplashAD(PBootADs pBootADs);
}

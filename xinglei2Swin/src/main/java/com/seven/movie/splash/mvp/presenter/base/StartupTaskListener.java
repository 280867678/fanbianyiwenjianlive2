package com.seven.movie.splash.mvp.presenter.base;

import com.seven.movie.commonservice.ad.bean.PBootADs;

public interface StartupTaskListener {
    void showNetworkErrorView();

    void showSplashAD(PBootADs pBootADs);
}

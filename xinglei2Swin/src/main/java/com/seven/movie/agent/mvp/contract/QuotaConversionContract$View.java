package com.seven.movie.agent.mvp.contract;

import com.seven.movie.common.mvp.IPageView;

public interface QuotaConversionContract$View extends IPageView {
    void dismissLoading();

    void showLoading();
}

package com.seven.movie.home.mvp.contract;

import com.seven.movie.common.mvp.IPageView;

public interface ColumnFlowContract$View extends IPageView {
    void showBannerView();

    void updateTitle(String str);
}

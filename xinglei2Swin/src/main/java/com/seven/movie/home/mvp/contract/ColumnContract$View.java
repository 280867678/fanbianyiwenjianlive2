package com.seven.movie.home.mvp.contract;

import com.seven.movie.common.mvp.IPageView;

public interface ColumnContract$View extends IPageView {
    void showBannerView();

    void updateTitle(String str);
}

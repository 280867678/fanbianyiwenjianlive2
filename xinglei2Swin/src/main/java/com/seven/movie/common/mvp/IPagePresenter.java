package com.seven.movie.common.mvp;

import com.jess.arms.mvp.IPresenter;

public interface IPagePresenter extends IPresenter {
    void loadFirstData();

    void onLoadMore();

    void onRefresh();
}

package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IView;

public interface MyLVideoWorksContract$View extends IView {
    void initView(int i);

    void refreshList(int i);

    void showReviewPosition();
}

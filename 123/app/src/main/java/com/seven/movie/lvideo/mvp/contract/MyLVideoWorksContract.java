package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;

/* loaded from: classes13.dex */
public interface MyLVideoWorksContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        void initView(int i);

        void refreshList(int i);

        void showReviewPosition();
    }
}

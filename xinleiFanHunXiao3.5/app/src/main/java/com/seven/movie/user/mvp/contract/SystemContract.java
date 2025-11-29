package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;

/* loaded from: classes6.dex */
public interface SystemContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes6.dex */
    public interface View extends IPageView {
        void hiddenDialog();

        void showNewDialog();
    }
}

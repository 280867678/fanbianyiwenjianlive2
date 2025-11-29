package com.seven.movie.actress.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;

/* loaded from: classes8.dex */
public interface MovieListContract {

    /* loaded from: classes8.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes8.dex */
    public interface View extends IPageView {
        void setTitle(String str);
    }
}

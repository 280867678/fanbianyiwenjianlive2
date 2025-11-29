package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;

/* loaded from: classes14.dex */
public interface LVideoContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes14.dex */
    public interface View extends IView {
        void showBackView(boolean z);

        void showUpload(boolean z);

        void videoResume();
    }
}

package com.seven.movie.cachemovie.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.HEditListView;

/* loaded from: classes8.dex */
public interface DownloadingContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes9.dex */
    public interface View extends IPageView {
        void setEditOperation(HEditListView.IEditOperation iEditOperation);

        void showDeleteSuccess();

        void showItemSelectState();
    }
}

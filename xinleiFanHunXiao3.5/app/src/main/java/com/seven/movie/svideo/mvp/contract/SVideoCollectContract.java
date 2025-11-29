package com.seven.movie.svideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.HEditListView;

/* loaded from: classes4.dex */
public interface SVideoCollectContract {

    /* loaded from: classes4.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes4.dex */
    public interface View extends IPageView {
        void setEditOperation(HEditListView.IEditOperation iEditOperation);

        void showDeleteSuccess();

        void showItemSelectState();
    }
}

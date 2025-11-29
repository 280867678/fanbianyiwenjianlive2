package com.seven.movie.actress.mvp.contract;

import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.HEditListView.IEditOperation;

public interface ActressCollectContract$View extends IPageView {
    void setEditOperation(IEditOperation iEditOperation);

    void showDeleteSuccess();

    void showItemSelectState();
}

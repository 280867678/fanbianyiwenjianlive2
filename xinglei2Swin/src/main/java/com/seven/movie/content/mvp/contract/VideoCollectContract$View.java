package com.seven.movie.content.mvp.contract;

import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.HEditListView.IEditOperation;

public interface VideoCollectContract$View extends IPageView {
    void setEditOperation(IEditOperation iEditOperation);

    void showDeleteSuccess();

    void showItemSelectState();
}

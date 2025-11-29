package com.seven.movie.lvideo.mvp.contract;

import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.HEditListView.IEditOperation;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;

public interface WorksListContract$View extends IPageView {
    RefreshTotalNumListener getRefreshTotalNumListener();

    void setEditOperation(IEditOperation iEditOperation);

    void showDeleteSuccess();

    void showItemSelectState();

    void showSearchText();
}

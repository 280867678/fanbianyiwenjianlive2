package com.paginate.abslistview;

import android.database.DataSetObserver;
import android.widget.AbsListView;
import android.widget.AbsListView.OnScrollListener;
import android.widget.BaseAdapter;
import android.widget.HeaderViewListAdapter;
import com.paginate.Paginate;
import com.paginate.Paginate.Callbacks;
import com.paginate.abslistview.EndScrollListener.Callback;

public final class AbsListViewPaginate extends Paginate implements Callback {
    private final AbsListView absListView;
    private final Callbacks callbacks;
    private final DataSetObserver dataSetObserver = new AbsListViewPaginate$1(this);
    private EndScrollListener scrollListener;
    private WrapperAdapter wrapperAdapter;

    AbsListViewPaginate(AbsListView absListView, Callbacks callbacks, int i, OnScrollListener onScrollListener, boolean z, LoadingListItemCreator loadingListItemCreator) {
        this.absListView = absListView;
        this.callbacks = callbacks;
        this.scrollListener = new EndScrollListener(this);
        this.scrollListener.setThreshold(i);
        this.scrollListener.setDelegate(onScrollListener);
        absListView.setOnScrollListener(this.scrollListener);
        if (z) {
            if ((absListView.getAdapter() instanceof BaseAdapter) != null) {
                callbacks = (BaseAdapter) absListView.getAdapter();
            } else if ((absListView.getAdapter() instanceof HeaderViewListAdapter) != null) {
                callbacks = (BaseAdapter) ((HeaderViewListAdapter) absListView.getAdapter()).getWrappedAdapter();
            } else {
                throw new IllegalStateException("Adapter needs to be subclass of BaseAdapter");
            }
            this.wrapperAdapter = new WrapperAdapter(callbacks, loadingListItemCreator);
            callbacks.registerDataSetObserver(this.dataSetObserver);
            absListView.setAdapter(this.wrapperAdapter);
        }
    }

    public void setHasMoreDataToLoad(boolean z) {
        WrapperAdapter wrapperAdapter = this.wrapperAdapter;
        if (wrapperAdapter != null) {
            wrapperAdapter.displayLoadingRow(z);
        }
    }

    public void onEndReached() {
        if (!this.callbacks.isLoading() && !this.callbacks.hasLoadedAllItems()) {
            this.callbacks.onLoadMore();
        }
    }

    public void unbind() {
        this.absListView.setOnScrollListener(this.scrollListener.getDelegateScrollListener());
        if (this.absListView.getAdapter() instanceof WrapperAdapter) {
            BaseAdapter baseAdapter = (BaseAdapter) ((WrapperAdapter) this.absListView.getAdapter()).getWrappedAdapter();
            baseAdapter.unregisterDataSetObserver(this.dataSetObserver);
            this.absListView.setAdapter(baseAdapter);
        }
    }
}

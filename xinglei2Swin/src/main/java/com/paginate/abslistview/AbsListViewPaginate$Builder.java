package com.paginate.abslistview;

import android.widget.AbsListView;
import android.widget.AbsListView.OnScrollListener;
import com.paginate.Paginate;
import com.paginate.Paginate.Callbacks;

public class AbsListViewPaginate$Builder {
    private final AbsListView absListView;
    private boolean addLoadingListItem = true;
    private final Callbacks callbacks;
    private LoadingListItemCreator loadingListItemCreator;
    private int loadingTriggerThreshold = 5;
    private OnScrollListener onScrollListener;

    public AbsListViewPaginate$Builder(AbsListView absListView, Callbacks callbacks) {
        this.absListView = absListView;
        this.callbacks = callbacks;
    }

    public AbsListViewPaginate$Builder setLoadingTriggerThreshold(int i) {
        this.loadingTriggerThreshold = i;
        return this;
    }

    public AbsListViewPaginate$Builder setOnScrollListener(OnScrollListener onScrollListener) {
        this.onScrollListener = onScrollListener;
        return this;
    }

    public AbsListViewPaginate$Builder addLoadingListItem(boolean z) {
        this.addLoadingListItem = z;
        return this;
    }

    public AbsListViewPaginate$Builder setLoadingListItemCreator(LoadingListItemCreator loadingListItemCreator) {
        this.loadingListItemCreator = loadingListItemCreator;
        return this;
    }

    public Paginate build() {
        if (this.absListView.getAdapter() != null) {
            if (this.loadingListItemCreator == null) {
                this.loadingListItemCreator = LoadingListItemCreator.DEFAULT;
            }
            return new AbsListViewPaginate(this.absListView, this.callbacks, this.loadingTriggerThreshold, this.onScrollListener, this.addLoadingListItem, this.loadingListItemCreator);
        }
        throw new IllegalStateException("Adapter needs to be set!");
    }
}

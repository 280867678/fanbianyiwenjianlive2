package com.paginate.recycler;

import androidx.recyclerview.widget.RecyclerView;
import com.paginate.Paginate;
import com.paginate.Paginate.Callbacks;

public class RecyclerPaginate$Builder {
    private boolean addLoadingListItem = true;
    private final Callbacks callbacks;
    private LoadingListItemCreator loadingListItemCreator;
    private LoadingListItemSpanLookup loadingListItemSpanLookup;
    private int loadingTriggerThreshold = 5;
    private final RecyclerView recyclerView;

    public RecyclerPaginate$Builder(RecyclerView recyclerView, Callbacks callbacks) {
        this.recyclerView = recyclerView;
        this.callbacks = callbacks;
    }

    public RecyclerPaginate$Builder setLoadingTriggerThreshold(int i) {
        this.loadingTriggerThreshold = i;
        return this;
    }

    public RecyclerPaginate$Builder addLoadingListItem(boolean z) {
        this.addLoadingListItem = z;
        return this;
    }

    public RecyclerPaginate$Builder setLoadingListItemCreator(LoadingListItemCreator loadingListItemCreator) {
        this.loadingListItemCreator = loadingListItemCreator;
        return this;
    }

    public RecyclerPaginate$Builder setLoadingListItemSpanSizeLookup(LoadingListItemSpanLookup loadingListItemSpanLookup) {
        this.loadingListItemSpanLookup = loadingListItemSpanLookup;
        return this;
    }

    public Paginate build() {
        if (this.recyclerView.getAdapter() == null) {
            throw new IllegalStateException("Adapter needs to be set!");
        } else if (this.recyclerView.getLayoutManager() != null) {
            if (this.loadingListItemCreator == null) {
                this.loadingListItemCreator = LoadingListItemCreator.DEFAULT;
            }
            if (this.loadingListItemSpanLookup == null) {
                this.loadingListItemSpanLookup = new DefaultLoadingListItemSpanLookup(this.recyclerView.getLayoutManager());
            }
            return new RecyclerPaginate(this.recyclerView, this.callbacks, this.loadingTriggerThreshold, this.addLoadingListItem, this.loadingListItemCreator, this.loadingListItemSpanLookup);
        } else {
            throw new IllegalStateException("LayoutManager needs to be set on the RecyclerView");
        }
    }
}

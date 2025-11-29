package com.paginate.recycler;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.AdapterDataObserver;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.paginate.Paginate;
import com.paginate.Paginate.Callbacks;

public final class RecyclerPaginate extends Paginate {
    private final Callbacks callbacks;
    private final int loadingTriggerThreshold;
    private final AdapterDataObserver mDataObserver = new AdapterDataObserver() {
        public void onChanged() {
            RecyclerPaginate.this.wrapperAdapter.notifyDataSetChanged();
            RecyclerPaginate.this.onAdapterDataChanged();
        }

        public void onItemRangeInserted(int i, int i2) {
            RecyclerPaginate.this.wrapperAdapter.notifyItemRangeInserted(i, i2);
            RecyclerPaginate.this.onAdapterDataChanged();
        }

        public void onItemRangeChanged(int i, int i2) {
            RecyclerPaginate.this.wrapperAdapter.notifyItemRangeChanged(i, i2);
            RecyclerPaginate.this.onAdapterDataChanged();
        }

        public void onItemRangeChanged(int i, int i2, Object obj) {
            RecyclerPaginate.this.wrapperAdapter.notifyItemRangeChanged(i, i2, obj);
            RecyclerPaginate.this.onAdapterDataChanged();
        }

        public void onItemRangeRemoved(int i, int i2) {
            RecyclerPaginate.this.wrapperAdapter.notifyItemRangeRemoved(i, i2);
            RecyclerPaginate.this.onAdapterDataChanged();
        }

        public void onItemRangeMoved(int i, int i2, int i3) {
            RecyclerPaginate.this.wrapperAdapter.notifyItemMoved(i, i2);
            RecyclerPaginate.this.onAdapterDataChanged();
        }
    };
    private final OnScrollListener mOnScrollListener = new OnScrollListener() {
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            RecyclerPaginate.this.checkEndOffset();
        }
    };
    private final RecyclerView recyclerView;
    private WrapperAdapter wrapperAdapter;
    private WrapperSpanSizeLookup wrapperSpanSizeLookup;

    RecyclerPaginate(RecyclerView recyclerView, Callbacks callbacks, int i, boolean z, LoadingListItemCreator loadingListItemCreator, LoadingListItemSpanLookup loadingListItemSpanLookup) {
        this.recyclerView = recyclerView;
        this.callbacks = callbacks;
        this.loadingTriggerThreshold = i;
        recyclerView.addOnScrollListener(this.mOnScrollListener);
        if (z) {
            callbacks = recyclerView.getAdapter();
            this.wrapperAdapter = new WrapperAdapter(callbacks, loadingListItemCreator);
            callbacks.registerAdapterDataObserver(this.mDataObserver);
            recyclerView.setAdapter(this.wrapperAdapter);
            if ((recyclerView.getLayoutManager() instanceof GridLayoutManager) != null) {
                this.wrapperSpanSizeLookup = new WrapperSpanSizeLookup(((GridLayoutManager) recyclerView.getLayoutManager()).getSpanSizeLookup(), loadingListItemSpanLookup, this.wrapperAdapter);
                ((GridLayoutManager) recyclerView.getLayoutManager()).setSpanSizeLookup(this.wrapperSpanSizeLookup);
            }
        }
        checkEndOffset();
    }

    public void setHasMoreDataToLoad(boolean z) {
        WrapperAdapter wrapperAdapter = this.wrapperAdapter;
        if (wrapperAdapter != null) {
            wrapperAdapter.displayLoadingRow(z);
        }
    }

    public void unbind() {
        this.recyclerView.removeOnScrollListener(this.mOnScrollListener);
        if (this.recyclerView.getAdapter() instanceof WrapperAdapter) {
            Adapter wrappedAdapter = ((WrapperAdapter) this.recyclerView.getAdapter()).getWrappedAdapter();
            wrappedAdapter.unregisterAdapterDataObserver(this.mDataObserver);
            this.recyclerView.setAdapter(wrappedAdapter);
        }
        if (this.recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            WrapperSpanSizeLookup wrapperSpanSizeLookup = this.wrapperSpanSizeLookup;
            if (wrapperSpanSizeLookup != null) {
                ((GridLayoutManager) this.recyclerView.getLayoutManager()).setSpanSizeLookup(wrapperSpanSizeLookup.getWrappedSpanSizeLookup());
            }
        }
    }

    void checkEndOffset() {
        int childCount = this.recyclerView.getChildCount();
        int itemCount = this.recyclerView.getLayoutManager().getItemCount();
        int i = 0;
        if (this.recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            i = ((LinearLayoutManager) this.recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        } else if (!(this.recyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager)) {
            throw new IllegalStateException("LayoutManager needs to subclass LinearLayoutManager or StaggeredGridLayoutManager");
        } else if (this.recyclerView.getLayoutManager().getChildCount() > 0) {
            i = ((StaggeredGridLayoutManager) this.recyclerView.getLayoutManager()).findFirstVisibleItemPositions(null)[0];
        }
        if ((itemCount - childCount <= i + this.loadingTriggerThreshold || itemCount == 0) && !this.callbacks.isLoading() && !this.callbacks.hasLoadedAllItems()) {
            this.callbacks.onLoadMore();
        }
    }

    private void onAdapterDataChanged() {
        this.wrapperAdapter.displayLoadingRow(this.callbacks.hasLoadedAllItems() ^ 1);
        checkEndOffset();
    }
}

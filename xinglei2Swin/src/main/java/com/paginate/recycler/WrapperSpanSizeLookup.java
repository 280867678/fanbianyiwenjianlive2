package com.paginate.recycler;

import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;

class WrapperSpanSizeLookup extends SpanSizeLookup {
    private final LoadingListItemSpanLookup loadingListItemSpanLookup;
    private final SpanSizeLookup wrappedSpanSizeLookup;
    private final WrapperAdapter wrapperAdapter;

    public WrapperSpanSizeLookup(SpanSizeLookup spanSizeLookup, LoadingListItemSpanLookup loadingListItemSpanLookup, WrapperAdapter wrapperAdapter) {
        this.wrappedSpanSizeLookup = spanSizeLookup;
        this.loadingListItemSpanLookup = loadingListItemSpanLookup;
        this.wrapperAdapter = wrapperAdapter;
    }

    public int getSpanSize(int i) {
        if (this.wrapperAdapter.isLoadingRow(i)) {
            return this.loadingListItemSpanLookup.getSpanSize();
        }
        return this.wrappedSpanSizeLookup.getSpanSize(i);
    }

    public SpanSizeLookup getWrappedSpanSizeLookup() {
        return this.wrappedSpanSizeLookup;
    }
}

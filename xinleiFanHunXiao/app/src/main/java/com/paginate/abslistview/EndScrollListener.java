package com.paginate.abslistview;

import android.widget.AbsListView;

/* loaded from: classes7.dex */
class EndScrollListener implements AbsListView.OnScrollListener {
    private final Callback callback;
    private AbsListView.OnScrollListener delegate;
    private int visibleThreshold = 5;

    /* loaded from: classes7.dex */
    public interface Callback {
        void onEndReached();
    }

    public EndScrollListener(Callback callback) {
        this.callback = callback;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        if (i3 - i2 <= this.visibleThreshold + i) {
            this.callback.onEndReached();
        }
        AbsListView.OnScrollListener onScrollListener = this.delegate;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i, i2, i3);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        AbsListView.OnScrollListener onScrollListener = this.delegate;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i);
        }
    }

    public void setThreshold(int i) {
        this.visibleThreshold = Math.max(0, i);
    }

    public void setDelegate(AbsListView.OnScrollListener onScrollListener) {
        this.delegate = onScrollListener;
    }

    public AbsListView.OnScrollListener getDelegateScrollListener() {
        return this.delegate;
    }
}

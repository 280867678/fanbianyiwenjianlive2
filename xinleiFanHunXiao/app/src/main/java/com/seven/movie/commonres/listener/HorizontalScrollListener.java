package com.seven.movie.commonres.listener;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public abstract class HorizontalScrollListener extends RecyclerView.OnScrollListener {
    public boolean startLoad = false;

    protected abstract void onLeftLoadMore();

    protected abstract void onRightLoadMore();

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        int computeHorizontalScrollExtent = recyclerView.computeHorizontalScrollExtent();
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
        if (i == 0 && computeHorizontalScrollExtent + computeHorizontalScrollOffset == computeHorizontalScrollRange) {
            if (!this.startLoad) {
                this.startLoad = true;
                onRightLoadMore();
            }
        } else if (i == 0 && computeHorizontalScrollOffset == 0 && !this.startLoad) {
            this.startLoad = true;
            onLeftLoadMore();
        }
    }

    public void loadComplete() {
        this.startLoad = false;
    }
}

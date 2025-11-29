package com.seven.movie.commonres.listener;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;

public abstract class HorizontalScrollListener extends OnScrollListener {
    public boolean startLoad = false;

    protected abstract void onLeftLoadMore();

    protected abstract void onRightLoadMore();

    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        int computeHorizontalScrollExtent = recyclerView.computeHorizontalScrollExtent();
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        recyclerView = recyclerView.computeHorizontalScrollRange();
        if (i == 0 && computeHorizontalScrollExtent + computeHorizontalScrollOffset == recyclerView) {
            if (this.startLoad == null) {
                this.startLoad = true;
                onRightLoadMore();
            }
        } else if (i == 0 && computeHorizontalScrollOffset == 0 && this.startLoad == null) {
            this.startLoad = true;
            onLeftLoadMore();
        }
    }

    public void loadComplete() {
        this.startLoad = false;
    }
}

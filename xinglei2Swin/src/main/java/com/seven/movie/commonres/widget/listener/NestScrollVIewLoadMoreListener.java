package com.seven.movie.commonres.widget.listener;

import androidx.core.widget.NestedScrollView;
import androidx.core.widget.NestedScrollView.OnScrollChangeListener;

public abstract class NestScrollVIewLoadMoreListener implements OnScrollChangeListener {
    private int lastScrollerY = 0;
    public boolean startLoad = false;

    protected abstract void loadMoreComment();

    public void loadComplete() {
        this.startLoad = false;
    }

    public int getLastScrollerY() {
        return this.lastScrollerY;
    }

    public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        this.lastScrollerY = i2;
        if (i2 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight() && this.startLoad == null) {
            this.startLoad = true;
            loadMoreComment();
        }
    }
}

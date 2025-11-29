package com.seven.movie.commonres.widget.listener;

import androidx.core.widget.NestedScrollView;

/* loaded from: classes10.dex */
public abstract class NestScrollVIewLoadMoreListener implements NestedScrollView.OnScrollChangeListener {
    public boolean startLoad = false;
    private int lastScrollerY = 0;

    protected abstract void loadMoreComment();

    public void loadComplete() {
        this.startLoad = false;
    }

    public int getLastScrollerY() {
        return this.lastScrollerY;
    }

    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
    public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        this.lastScrollerY = i2;
        if (i2 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight() && !this.startLoad) {
            this.startLoad = true;
            loadMoreComment();
        }
    }
}

package com.one.tomato.thirdpart.recyclerview;

import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.PagerSnapHelper;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;

public class ViewPagerLayoutManager extends LinearLayoutManager {
    private RecyclerView.OnChildAttachStateChangeListener mChildAttachStateChangeListener;
    private ViewPagerLayouListener mOnViewPagerListener;
    private PagerSnapHelper mPagerSnapHelper;
    private RecyclerView mRecyclerView;

    @Override // android.support.p005v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.mPagerSnapHelper.attachToRecyclerView(recyclerView);
        this.mRecyclerView = recyclerView;
        this.mRecyclerView.addOnChildAttachStateChangeListener(this.mChildAttachStateChangeListener);
    }

    @Override // android.support.p005v7.widget.RecyclerView.LayoutManager, android.support.p005v7.widget.LinearLayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
    }

    @Override // android.support.p005v7.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        View findSnapView;
        boolean z = true;
        if (i == 0) {
            View findSnapView2 = this.mPagerSnapHelper.findSnapView(this);
            if (findSnapView2 != null) {
                int position = getPosition(findSnapView2);
                if (this.mOnViewPagerListener != null && getChildCount() == 1) {
                    ViewPagerLayouListener viewPagerLayouListener = this.mOnViewPagerListener;
                    if (position != getItemCount() - 1) {
                        z = false;
                    }
                    viewPagerLayouListener.onPageSelected(position, z);
                }
            }
        } else if (i == 1) {
            View findSnapView3 = this.mPagerSnapHelper.findSnapView(this);
            if (findSnapView3 != null) {
                int position2 = getPosition(findSnapView3);
                ViewPagerLayouListener viewPagerLayouListener2 = this.mOnViewPagerListener;
                if (viewPagerLayouListener2 != null) {
                    viewPagerLayouListener2.onPageDragging(position2);
                }
            }
        } else if (i == 2 && (findSnapView = this.mPagerSnapHelper.findSnapView(this)) != null) {
            int position3 = getPosition(findSnapView);
            ViewPagerLayouListener viewPagerLayouListener3 = this.mOnViewPagerListener;
            if (viewPagerLayouListener3 != null) {
                viewPagerLayouListener3.onPageSettling(position3);
            }
        }
    }

    @Override // android.support.p005v7.widget.RecyclerView.LayoutManager, android.support.p005v7.widget.LinearLayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return super.scrollVerticallyBy(i, recycler, state);
    }

    @Override // android.support.p005v7.widget.RecyclerView.LayoutManager, android.support.p005v7.widget.LinearLayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return super.scrollHorizontallyBy(i, recycler, state);
    }
}

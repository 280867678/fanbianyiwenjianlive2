package com.dingmouren.layoutmanagergroup.slide;

import android.support.v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes.dex */
public class SlideLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public View.OnTouchListener f1258a;

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        detachAndScrapAttachedViews(recycler);
        int itemCount = getItemCount();
        if (itemCount > 3) {
            for (int i3 = 3; i3 >= 0; i3--) {
                View viewForPosition = recycler.getViewForPosition(i3);
                addView(viewForPosition);
                measureChildWithMargins(viewForPosition, 0, 0);
                int width = (getWidth() - getDecoratedMeasuredWidth(viewForPosition)) / 2;
                int height = (getHeight() - getDecoratedMeasuredHeight(viewForPosition)) / 5;
                layoutDecoratedWithMargins(viewForPosition, width, height, width + getDecoratedMeasuredWidth(viewForPosition), height + getDecoratedMeasuredHeight(viewForPosition));
                if (i3 == 3) {
                    float f2 = 1.0f - ((i3 - 1) * 0.1f);
                    viewForPosition.setScaleX(f2);
                    viewForPosition.setScaleY(f2);
                    viewForPosition.setTranslationY((i2 * viewForPosition.getMeasuredHeight()) / 14);
                } else if (i3 > 0) {
                    float f3 = 1.0f - (i3 * 0.1f);
                    viewForPosition.setScaleX(f3);
                    viewForPosition.setScaleY(f3);
                    viewForPosition.setTranslationY((viewForPosition.getMeasuredHeight() * i3) / 14);
                } else {
                    viewForPosition.setOnTouchListener(this.f1258a);
                }
            }
            return;
        }
        for (int i4 = itemCount - 1; i4 >= 0; i4--) {
            View viewForPosition2 = recycler.getViewForPosition(i4);
            addView(viewForPosition2);
            measureChildWithMargins(viewForPosition2, 0, 0);
            int width2 = (getWidth() - getDecoratedMeasuredWidth(viewForPosition2)) / 2;
            int height2 = (getHeight() - getDecoratedMeasuredHeight(viewForPosition2)) / 5;
            layoutDecoratedWithMargins(viewForPosition2, width2, height2, width2 + getDecoratedMeasuredWidth(viewForPosition2), height2 + getDecoratedMeasuredHeight(viewForPosition2));
            if (i4 > 0) {
                float f4 = 1.0f - (i4 * 0.1f);
                viewForPosition2.setScaleX(f4);
                viewForPosition2.setScaleY(f4);
                viewForPosition2.setTranslationY((viewForPosition2.getMeasuredHeight() * i4) / 14);
            } else {
                viewForPosition2.setOnTouchListener(this.f1258a);
            }
        }
    }
}

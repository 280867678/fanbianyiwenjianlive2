package com.chad.library.adapter.base.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public interface OnItemSwipeListener {
    void clearView(RecyclerView.AbstractC0675d0 abstractC0675d0, int i);

    void onItemSwipeMoving(Canvas canvas, RecyclerView.AbstractC0675d0 abstractC0675d0, float f, float f2, boolean z);

    void onItemSwipeStart(RecyclerView.AbstractC0675d0 abstractC0675d0, int i);

    void onItemSwiped(RecyclerView.AbstractC0675d0 abstractC0675d0, int i);
}

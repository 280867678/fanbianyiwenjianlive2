package com.chad.library.adapter.base.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public interface OnItemSwipeListener {
    void clearView(RecyclerView.AbstractC0658d0 abstractC0658d0, int i);

    void onItemSwipeMoving(Canvas canvas, RecyclerView.AbstractC0658d0 abstractC0658d0, float f, float f2, boolean z);

    void onItemSwipeStart(RecyclerView.AbstractC0658d0 abstractC0658d0, int i);

    void onItemSwiped(RecyclerView.AbstractC0658d0 abstractC0658d0, int i);
}

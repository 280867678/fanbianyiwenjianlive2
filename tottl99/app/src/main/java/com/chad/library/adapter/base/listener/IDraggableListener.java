package com.chad.library.adapter.base.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public interface IDraggableListener {
    boolean hasToggleView();

    boolean isItemDraggable();

    boolean isItemSwipeEnable();

    void onItemDragEnd(RecyclerView.AbstractC0658d0 abstractC0658d0);

    void onItemDragMoving(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0658d0 abstractC0658d02);

    void onItemDragStart(RecyclerView.AbstractC0658d0 abstractC0658d0);

    void onItemSwipeClear(RecyclerView.AbstractC0658d0 abstractC0658d0);

    void onItemSwipeStart(RecyclerView.AbstractC0658d0 abstractC0658d0);

    void onItemSwiped(RecyclerView.AbstractC0658d0 abstractC0658d0);

    void onItemSwiping(Canvas canvas, RecyclerView.AbstractC0658d0 abstractC0658d0, float f, float f2, boolean z);
}

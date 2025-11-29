package com.chad.library.adapter.base.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public interface IDraggableListener {
    boolean hasToggleView();

    boolean isItemDraggable();

    boolean isItemSwipeEnable();

    void onItemDragEnd(RecyclerView.AbstractC0675d0 abstractC0675d0);

    void onItemDragMoving(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02);

    void onItemDragStart(RecyclerView.AbstractC0675d0 abstractC0675d0);

    void onItemSwipeClear(RecyclerView.AbstractC0675d0 abstractC0675d0);

    void onItemSwipeStart(RecyclerView.AbstractC0675d0 abstractC0675d0);

    void onItemSwiped(RecyclerView.AbstractC0675d0 abstractC0675d0);

    void onItemSwiping(Canvas canvas, RecyclerView.AbstractC0675d0 abstractC0675d0, float f, float f2, boolean z);
}

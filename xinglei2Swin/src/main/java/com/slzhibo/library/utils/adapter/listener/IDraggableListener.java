package com.slzhibo.library.utils.adapter.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public interface IDraggableListener {
    boolean hasToggleView();

    boolean isItemDraggable();

    boolean isItemSwipeEnable();

    void onItemDragEnd(ViewHolder viewHolder);

    void onItemDragMoving(ViewHolder viewHolder, ViewHolder viewHolder2);

    void onItemDragStart(ViewHolder viewHolder);

    void onItemSwipeClear(ViewHolder viewHolder);

    void onItemSwipeStart(ViewHolder viewHolder);

    void onItemSwiped(ViewHolder viewHolder);

    void onItemSwiping(Canvas canvas, ViewHolder viewHolder, float f, float f2, boolean z);
}

package com.chad.library.adapter.base;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.C0751h;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.listener.OnItemDragListener;
import com.chad.library.adapter.base.listener.OnItemSwipeListener;
import java.util.Collections;
import java.util.List;
import p006b.p028g.p038l.C1145j;
import p063c.p097f.p098a.C1502a;

/* loaded from: classes.dex */
public abstract class BaseItemDraggableAdapter<T, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    private static final String ERROR_NOT_SAME_ITEMTOUCHHELPER = "Item drag and item swipe should pass the same ItemTouchHelper";
    private static final int NO_TOGGLE_VIEW = 0;
    protected C0751h mItemTouchHelper;
    protected OnItemDragListener mOnItemDragListener;
    protected OnItemSwipeListener mOnItemSwipeListener;
    protected View.OnLongClickListener mOnToggleViewLongClickListener;
    protected View.OnTouchListener mOnToggleViewTouchListener;
    protected int mToggleViewId = 0;
    protected boolean itemDragEnabled = false;
    protected boolean itemSwipeEnabled = false;
    protected boolean mDragOnLongPress = true;

    public BaseItemDraggableAdapter(int i, List<T> list) {
        super(i, list);
    }

    public BaseItemDraggableAdapter(List<T> list) {
        super(list);
    }

    private boolean inRange(int i) {
        return i >= 0 && i < this.mData.size();
    }

    public void disableDragItem() {
        this.itemDragEnabled = false;
        this.mItemTouchHelper = null;
    }

    public void disableSwipeItem() {
        this.itemSwipeEnabled = false;
    }

    public void enableDragItem(C0751h c0751h) {
        enableDragItem(c0751h, 0, true);
    }

    public void enableDragItem(C0751h c0751h, int i) {
        enableDragItem(c0751h, i, true);
    }

    public void enableDragItem(C0751h c0751h, int i, boolean z) {
        this.itemDragEnabled = true;
        this.mItemTouchHelper = c0751h;
        setToggleViewId(i);
        setToggleDragOnLongPress(z);
    }

    public void enableSwipeItem() {
        this.itemSwipeEnabled = true;
    }

    public int getViewHolderPosition(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return abstractC0675d0.getAdapterPosition() - getHeaderLayoutCount();
    }

    public boolean hasToggleView() {
        return this.mToggleViewId != 0;
    }

    public boolean isItemDraggable() {
        return this.itemDragEnabled;
    }

    public boolean isItemSwipeEnable() {
        return this.itemSwipeEnabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        onBindViewHolder((BaseItemDraggableAdapter<T, K>) ((BaseViewHolder) abstractC0675d0), i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(K k, int i) {
        View view;
        super.onBindViewHolder((BaseItemDraggableAdapter<T, K>) k, i);
        int itemViewType = k.getItemViewType();
        if (this.mItemTouchHelper == null || !this.itemDragEnabled || itemViewType == 546 || itemViewType == 273 || itemViewType == 1365 || itemViewType == 819 || !hasToggleView() || (view = k.getView(this.mToggleViewId)) == null) {
            return;
        }
        view.setTag(C1502a.f6906c, k);
        if (this.mDragOnLongPress) {
            view.setOnLongClickListener(this.mOnToggleViewLongClickListener);
        } else {
            view.setOnTouchListener(this.mOnToggleViewTouchListener);
        }
    }

    public void onItemDragEnd(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        OnItemDragListener onItemDragListener = this.mOnItemDragListener;
        if (onItemDragListener == null || !this.itemDragEnabled) {
            return;
        }
        onItemDragListener.onItemDragEnd(abstractC0675d0, getViewHolderPosition(abstractC0675d0));
    }

    public void onItemDragMoving(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02) {
        int viewHolderPosition = getViewHolderPosition(abstractC0675d0);
        int viewHolderPosition2 = getViewHolderPosition(abstractC0675d02);
        if (inRange(viewHolderPosition) && inRange(viewHolderPosition2)) {
            int i = viewHolderPosition;
            if (viewHolderPosition < viewHolderPosition2) {
                while (i < viewHolderPosition2) {
                    int i2 = i + 1;
                    Collections.swap(this.mData, i, i2);
                    i = i2;
                }
            } else {
                while (i > viewHolderPosition2) {
                    Collections.swap(this.mData, i, i - 1);
                    i--;
                }
            }
            notifyItemMoved(abstractC0675d0.getAdapterPosition(), abstractC0675d02.getAdapterPosition());
        }
        OnItemDragListener onItemDragListener = this.mOnItemDragListener;
        if (onItemDragListener == null || !this.itemDragEnabled) {
            return;
        }
        onItemDragListener.onItemDragMoving(abstractC0675d0, viewHolderPosition, abstractC0675d02, viewHolderPosition2);
    }

    public void onItemDragStart(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        OnItemDragListener onItemDragListener = this.mOnItemDragListener;
        if (onItemDragListener == null || !this.itemDragEnabled) {
            return;
        }
        onItemDragListener.onItemDragStart(abstractC0675d0, getViewHolderPosition(abstractC0675d0));
    }

    public void onItemSwipeClear(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        OnItemSwipeListener onItemSwipeListener = this.mOnItemSwipeListener;
        if (onItemSwipeListener == null || !this.itemSwipeEnabled) {
            return;
        }
        onItemSwipeListener.clearView(abstractC0675d0, getViewHolderPosition(abstractC0675d0));
    }

    public void onItemSwipeStart(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        OnItemSwipeListener onItemSwipeListener = this.mOnItemSwipeListener;
        if (onItemSwipeListener == null || !this.itemSwipeEnabled) {
            return;
        }
        onItemSwipeListener.onItemSwipeStart(abstractC0675d0, getViewHolderPosition(abstractC0675d0));
    }

    public void onItemSwiped(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        int viewHolderPosition = getViewHolderPosition(abstractC0675d0);
        if (inRange(viewHolderPosition)) {
            this.mData.remove(viewHolderPosition);
            notifyItemRemoved(abstractC0675d0.getAdapterPosition());
            OnItemSwipeListener onItemSwipeListener = this.mOnItemSwipeListener;
            if (onItemSwipeListener == null || !this.itemSwipeEnabled) {
                return;
            }
            onItemSwipeListener.onItemSwiped(abstractC0675d0, viewHolderPosition);
        }
    }

    public void onItemSwiping(Canvas canvas, RecyclerView.AbstractC0675d0 abstractC0675d0, float f, float f2, boolean z) {
        OnItemSwipeListener onItemSwipeListener = this.mOnItemSwipeListener;
        if (onItemSwipeListener == null || !this.itemSwipeEnabled) {
            return;
        }
        onItemSwipeListener.onItemSwipeMoving(canvas, abstractC0675d0, f, f2, z);
    }

    public void setOnItemDragListener(OnItemDragListener onItemDragListener) {
        this.mOnItemDragListener = onItemDragListener;
    }

    public void setOnItemSwipeListener(OnItemSwipeListener onItemSwipeListener) {
        this.mOnItemSwipeListener = onItemSwipeListener;
    }

    public void setToggleDragOnLongPress(boolean z) {
        this.mDragOnLongPress = z;
        if (z) {
            this.mOnToggleViewTouchListener = null;
            this.mOnToggleViewLongClickListener = new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.BaseItemDraggableAdapter.1
                {
                    BaseItemDraggableAdapter.this = this;
                }

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    BaseItemDraggableAdapter baseItemDraggableAdapter = BaseItemDraggableAdapter.this;
                    C0751h c0751h = baseItemDraggableAdapter.mItemTouchHelper;
                    if (c0751h == null || !baseItemDraggableAdapter.itemDragEnabled) {
                        return true;
                    }
                    c0751h.m24213E((RecyclerView.AbstractC0675d0) view.getTag(C1502a.f6906c));
                    return true;
                }
            };
            return;
        }
        this.mOnToggleViewTouchListener = new View.OnTouchListener() { // from class: com.chad.library.adapter.base.BaseItemDraggableAdapter.2
            {
                BaseItemDraggableAdapter.this = this;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (C1145j.m22684c(motionEvent) == 0) {
                    BaseItemDraggableAdapter baseItemDraggableAdapter = BaseItemDraggableAdapter.this;
                    if (baseItemDraggableAdapter.mDragOnLongPress) {
                        return false;
                    }
                    C0751h c0751h = baseItemDraggableAdapter.mItemTouchHelper;
                    if (c0751h == null || !baseItemDraggableAdapter.itemDragEnabled) {
                        return true;
                    }
                    c0751h.m24213E((RecyclerView.AbstractC0675d0) view.getTag(C1502a.f6906c));
                    return true;
                }
                return false;
            }
        };
        this.mOnToggleViewLongClickListener = null;
    }

    public void setToggleViewId(int i) {
        this.mToggleViewId = i;
    }
}

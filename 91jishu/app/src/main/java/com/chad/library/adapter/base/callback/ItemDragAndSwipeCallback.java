package com.chad.library.adapter.base.callback;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.C0751h;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseItemDraggableAdapter;
import com.chad.library.adapter.base.DraggableController;
import com.chad.library.adapter.base.listener.IDraggableListener;
import p063c.p097f.p098a.C1487a;

/* loaded from: classes.dex */
public class ItemDragAndSwipeCallback extends C0751h.AbstractC0752a {
    private BaseItemDraggableAdapter mBaseItemDraggableAdapter;
    private IDraggableListener mDraggableListener;
    private float mMoveThreshold = 0.1f;
    private float mSwipeThreshold = 0.7f;
    private int mDragMoveFlags = 15;
    private int mSwipeMoveFlags = 32;

    public ItemDragAndSwipeCallback(BaseItemDraggableAdapter baseItemDraggableAdapter) {
        this.mBaseItemDraggableAdapter = baseItemDraggableAdapter;
    }

    public ItemDragAndSwipeCallback(DraggableController draggableController) {
        this.mDraggableListener = draggableController;
    }

    private boolean isViewCreateByAdapter(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        int itemViewType = abstractC0675d0.getItemViewType();
        return itemViewType == 273 || itemViewType == 546 || itemViewType == 819 || itemViewType == 1365;
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public void clearView(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0) {
        super.clearView(recyclerView, abstractC0675d0);
        if (isViewCreateByAdapter(abstractC0675d0)) {
            return;
        }
        View view = abstractC0675d0.itemView;
        int i = C1487a.f6899a;
        if (view.getTag(i) != null && ((Boolean) abstractC0675d0.itemView.getTag(i)).booleanValue()) {
            BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
            if (baseItemDraggableAdapter != null) {
                baseItemDraggableAdapter.onItemDragEnd(abstractC0675d0);
            } else {
                IDraggableListener iDraggableListener = this.mDraggableListener;
                if (iDraggableListener != null) {
                    iDraggableListener.onItemDragEnd(abstractC0675d0);
                }
            }
            abstractC0675d0.itemView.setTag(i, Boolean.FALSE);
        }
        View view2 = abstractC0675d0.itemView;
        int i2 = C1487a.f6900b;
        if (view2.getTag(i2) == null || !((Boolean) abstractC0675d0.itemView.getTag(i2)).booleanValue()) {
            return;
        }
        BaseItemDraggableAdapter baseItemDraggableAdapter2 = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter2 != null) {
            baseItemDraggableAdapter2.onItemSwipeClear(abstractC0675d0);
        } else {
            IDraggableListener iDraggableListener2 = this.mDraggableListener;
            if (iDraggableListener2 != null) {
                iDraggableListener2.onItemSwipeClear(abstractC0675d0);
            }
        }
        abstractC0675d0.itemView.setTag(i2, Boolean.FALSE);
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public float getMoveThreshold(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return this.mMoveThreshold;
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return isViewCreateByAdapter(abstractC0675d0) ? C0751h.AbstractC0752a.makeMovementFlags(0, 0) : C0751h.AbstractC0752a.makeMovementFlags(this.mDragMoveFlags, this.mSwipeMoveFlags);
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public float getSwipeThreshold(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return this.mSwipeThreshold;
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public boolean isItemViewSwipeEnabled() {
        BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter != null) {
            return baseItemDraggableAdapter.isItemSwipeEnable();
        }
        IDraggableListener iDraggableListener = this.mDraggableListener;
        if (iDraggableListener == null) {
            return false;
        }
        return iDraggableListener.isItemSwipeEnable();
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public boolean isLongPressDragEnabled() {
        BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter != null) {
            return baseItemDraggableAdapter.isItemDraggable() && !this.mBaseItemDraggableAdapter.hasToggleView();
        }
        IDraggableListener iDraggableListener = this.mDraggableListener;
        return iDraggableListener != null && iDraggableListener.isItemDraggable() && !this.mDraggableListener.hasToggleView();
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, float f, float f2, int i, boolean z) {
        float right;
        super.onChildDrawOver(canvas, recyclerView, abstractC0675d0, f, f2, i, z);
        if (i != 1 || isViewCreateByAdapter(abstractC0675d0)) {
            return;
        }
        View view = abstractC0675d0.itemView;
        canvas.save();
        if (f > 0.0f) {
            canvas.clipRect(view.getLeft(), view.getTop(), view.getLeft() + f, view.getBottom());
            right = view.getLeft();
        } else {
            canvas.clipRect(view.getRight() + f, view.getTop(), view.getRight(), view.getBottom());
            right = view.getRight() + f;
        }
        canvas.translate(right, view.getTop());
        BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter != null) {
            baseItemDraggableAdapter.onItemSwiping(canvas, abstractC0675d0, f, f2, z);
        } else {
            IDraggableListener iDraggableListener = this.mDraggableListener;
            if (iDraggableListener != null) {
                iDraggableListener.onItemSwiping(canvas, abstractC0675d0, f, f2, z);
            }
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public boolean onMove(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02) {
        return abstractC0675d0.getItemViewType() == abstractC0675d02.getItemViewType();
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public void onMoved(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, int i, RecyclerView.AbstractC0675d0 abstractC0675d02, int i2, int i3, int i4) {
        super.onMoved(recyclerView, abstractC0675d0, i, abstractC0675d02, i2, i3, i4);
        BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter != null) {
            baseItemDraggableAdapter.onItemDragMoving(abstractC0675d0, abstractC0675d02);
            return;
        }
        IDraggableListener iDraggableListener = this.mDraggableListener;
        if (iDraggableListener == null) {
            return;
        }
        iDraggableListener.onItemDragMoving(abstractC0675d0, abstractC0675d02);
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public void onSelectedChanged(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        View view;
        int i2;
        if (i != 2 || isViewCreateByAdapter(abstractC0675d0)) {
            if (i == 1 && !isViewCreateByAdapter(abstractC0675d0)) {
                BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
                if (baseItemDraggableAdapter != null) {
                    baseItemDraggableAdapter.onItemSwipeStart(abstractC0675d0);
                } else {
                    IDraggableListener iDraggableListener = this.mDraggableListener;
                    if (iDraggableListener != null) {
                        iDraggableListener.onItemSwipeStart(abstractC0675d0);
                    }
                }
                view = abstractC0675d0.itemView;
                i2 = C1487a.f6900b;
            }
            super.onSelectedChanged(abstractC0675d0, i);
        }
        BaseItemDraggableAdapter baseItemDraggableAdapter2 = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter2 != null) {
            baseItemDraggableAdapter2.onItemDragStart(abstractC0675d0);
        } else {
            IDraggableListener iDraggableListener2 = this.mDraggableListener;
            if (iDraggableListener2 != null) {
                iDraggableListener2.onItemDragStart(abstractC0675d0);
            }
        }
        view = abstractC0675d0.itemView;
        i2 = C1487a.f6899a;
        view.setTag(i2, Boolean.TRUE);
        super.onSelectedChanged(abstractC0675d0, i);
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0752a
    public void onSwiped(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        if (!isViewCreateByAdapter(abstractC0675d0)) {
            BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
            if (baseItemDraggableAdapter != null) {
                baseItemDraggableAdapter.onItemSwiped(abstractC0675d0);
                return;
            }
            IDraggableListener iDraggableListener = this.mDraggableListener;
            if (iDraggableListener == null) {
                return;
            }
            iDraggableListener.onItemSwiped(abstractC0675d0);
        }
    }

    public void setDragMoveFlags(int i) {
        this.mDragMoveFlags = i;
    }

    public void setMoveThreshold(float f) {
        this.mMoveThreshold = f;
    }

    public void setSwipeMoveFlags(int i) {
        this.mSwipeMoveFlags = i;
    }

    public void setSwipeThreshold(float f) {
        this.mSwipeThreshold = f;
    }
}

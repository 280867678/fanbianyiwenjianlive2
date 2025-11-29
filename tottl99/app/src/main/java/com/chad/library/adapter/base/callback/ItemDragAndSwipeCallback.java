package com.chad.library.adapter.base.callback;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.C0734h;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseItemDraggableAdapter;
import com.chad.library.adapter.base.DraggableController;
import com.chad.library.adapter.base.listener.IDraggableListener;
import p063c.p097f.p098a.C1469a;

/* loaded from: classes.dex */
public class ItemDragAndSwipeCallback extends C0734h.AbstractC0735a {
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

    private boolean isViewCreateByAdapter(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        int itemViewType = abstractC0658d0.getItemViewType();
        return itemViewType == 273 || itemViewType == 546 || itemViewType == 819 || itemViewType == 1365;
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public void clearView(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0) {
        super.clearView(recyclerView, abstractC0658d0);
        if (isViewCreateByAdapter(abstractC0658d0)) {
            return;
        }
        View view = abstractC0658d0.itemView;
        int i = C1469a.f6893a;
        if (view.getTag(i) != null && ((Boolean) abstractC0658d0.itemView.getTag(i)).booleanValue()) {
            BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
            if (baseItemDraggableAdapter != null) {
                baseItemDraggableAdapter.onItemDragEnd(abstractC0658d0);
            } else {
                IDraggableListener iDraggableListener = this.mDraggableListener;
                if (iDraggableListener != null) {
                    iDraggableListener.onItemDragEnd(abstractC0658d0);
                }
            }
            abstractC0658d0.itemView.setTag(i, Boolean.FALSE);
        }
        View view2 = abstractC0658d0.itemView;
        int i2 = C1469a.f6894b;
        if (view2.getTag(i2) == null || !((Boolean) abstractC0658d0.itemView.getTag(i2)).booleanValue()) {
            return;
        }
        BaseItemDraggableAdapter baseItemDraggableAdapter2 = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter2 != null) {
            baseItemDraggableAdapter2.onItemSwipeClear(abstractC0658d0);
        } else {
            IDraggableListener iDraggableListener2 = this.mDraggableListener;
            if (iDraggableListener2 != null) {
                iDraggableListener2.onItemSwipeClear(abstractC0658d0);
            }
        }
        abstractC0658d0.itemView.setTag(i2, Boolean.FALSE);
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public float getMoveThreshold(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        return this.mMoveThreshold;
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0) {
        return isViewCreateByAdapter(abstractC0658d0) ? C0734h.AbstractC0735a.makeMovementFlags(0, 0) : C0734h.AbstractC0735a.makeMovementFlags(this.mDragMoveFlags, this.mSwipeMoveFlags);
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public float getSwipeThreshold(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        return this.mSwipeThreshold;
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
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

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public boolean isLongPressDragEnabled() {
        BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter != null) {
            return baseItemDraggableAdapter.isItemDraggable() && !this.mBaseItemDraggableAdapter.hasToggleView();
        }
        IDraggableListener iDraggableListener = this.mDraggableListener;
        return iDraggableListener != null && iDraggableListener.isItemDraggable() && !this.mDraggableListener.hasToggleView();
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, float f, float f2, int i, boolean z) {
        float right;
        super.onChildDrawOver(canvas, recyclerView, abstractC0658d0, f, f2, i, z);
        if (i != 1 || isViewCreateByAdapter(abstractC0658d0)) {
            return;
        }
        View view = abstractC0658d0.itemView;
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
            baseItemDraggableAdapter.onItemSwiping(canvas, abstractC0658d0, f, f2, z);
        } else {
            IDraggableListener iDraggableListener = this.mDraggableListener;
            if (iDraggableListener != null) {
                iDraggableListener.onItemSwiping(canvas, abstractC0658d0, f, f2, z);
            }
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public boolean onMove(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0658d0 abstractC0658d02) {
        return abstractC0658d0.getItemViewType() == abstractC0658d02.getItemViewType();
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public void onMoved(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, int i, RecyclerView.AbstractC0658d0 abstractC0658d02, int i2, int i3, int i4) {
        super.onMoved(recyclerView, abstractC0658d0, i, abstractC0658d02, i2, i3, i4);
        BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter != null) {
            baseItemDraggableAdapter.onItemDragMoving(abstractC0658d0, abstractC0658d02);
            return;
        }
        IDraggableListener iDraggableListener = this.mDraggableListener;
        if (iDraggableListener == null) {
            return;
        }
        iDraggableListener.onItemDragMoving(abstractC0658d0, abstractC0658d02);
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public void onSelectedChanged(RecyclerView.AbstractC0658d0 abstractC0658d0, int i) {
        View view;
        int i2;
        if (i != 2 || isViewCreateByAdapter(abstractC0658d0)) {
            if (i == 1 && !isViewCreateByAdapter(abstractC0658d0)) {
                BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
                if (baseItemDraggableAdapter != null) {
                    baseItemDraggableAdapter.onItemSwipeStart(abstractC0658d0);
                } else {
                    IDraggableListener iDraggableListener = this.mDraggableListener;
                    if (iDraggableListener != null) {
                        iDraggableListener.onItemSwipeStart(abstractC0658d0);
                    }
                }
                view = abstractC0658d0.itemView;
                i2 = C1469a.f6894b;
            }
            super.onSelectedChanged(abstractC0658d0, i);
        }
        BaseItemDraggableAdapter baseItemDraggableAdapter2 = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter2 != null) {
            baseItemDraggableAdapter2.onItemDragStart(abstractC0658d0);
        } else {
            IDraggableListener iDraggableListener2 = this.mDraggableListener;
            if (iDraggableListener2 != null) {
                iDraggableListener2.onItemDragStart(abstractC0658d0);
            }
        }
        view = abstractC0658d0.itemView;
        i2 = C1469a.f6893a;
        view.setTag(i2, Boolean.TRUE);
        super.onSelectedChanged(abstractC0658d0, i);
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0735a
    public void onSwiped(RecyclerView.AbstractC0658d0 abstractC0658d0, int i) {
        if (!isViewCreateByAdapter(abstractC0658d0)) {
            BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
            if (baseItemDraggableAdapter != null) {
                baseItemDraggableAdapter.onItemSwiped(abstractC0658d0);
                return;
            }
            IDraggableListener iDraggableListener = this.mDraggableListener;
            if (iDraggableListener == null) {
                return;
            }
            iDraggableListener.onItemSwiped(abstractC0658d0);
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

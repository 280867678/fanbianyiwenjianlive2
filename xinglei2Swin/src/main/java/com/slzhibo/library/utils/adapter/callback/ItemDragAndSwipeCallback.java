package com.slzhibo.library.utils.adapter.callback;

import android.graphics.Canvas;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper.Callback;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.adapter.BaseItemDraggableAdapter;
import com.slzhibo.library.utils.adapter.DraggableController;
import com.slzhibo.library.utils.adapter.listener.IDraggableListener;

public class ItemDragAndSwipeCallback extends Callback {
    private BaseItemDraggableAdapter mBaseItemDraggableAdapter;
    private int mDragMoveFlags = 15;
    private IDraggableListener mDraggableListener;
    private float mMoveThreshold = 0.1f;
    private int mSwipeMoveFlags = 32;
    private float mSwipeThreshold = 0.7f;

    public ItemDragAndSwipeCallback(BaseItemDraggableAdapter baseItemDraggableAdapter) {
        this.mBaseItemDraggableAdapter = baseItemDraggableAdapter;
    }

    public ItemDragAndSwipeCallback(DraggableController draggableController) {
        this.mDraggableListener = draggableController;
    }

    public boolean isLongPressDragEnabled() {
        BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
        boolean z = true;
        if (baseItemDraggableAdapter != null) {
            if (!baseItemDraggableAdapter.isItemDraggable() || this.mBaseItemDraggableAdapter.hasToggleView()) {
                z = false;
            }
            return z;
        }
        IDraggableListener iDraggableListener = this.mDraggableListener;
        if (iDraggableListener == null) {
            return false;
        }
        if (!iDraggableListener.isItemDraggable() || this.mDraggableListener.hasToggleView()) {
            z = false;
        }
        return z;
    }

    public boolean isItemViewSwipeEnabled() {
        BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
        if (baseItemDraggableAdapter != null) {
            return baseItemDraggableAdapter.isItemSwipeEnable();
        }
        IDraggableListener iDraggableListener = this.mDraggableListener;
        return iDraggableListener != null ? iDraggableListener.isItemSwipeEnable() : false;
    }

    public void onSelectedChanged(ViewHolder viewHolder, int i) {
        Boolean valueOf = Boolean.valueOf(true);
        BaseItemDraggableAdapter baseItemDraggableAdapter;
        IDraggableListener iDraggableListener;
        if (i == 2 && !isViewCreateByAdapter(viewHolder)) {
            baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
            if (baseItemDraggableAdapter != null) {
                baseItemDraggableAdapter.onItemDragStart(viewHolder);
            } else {
                iDraggableListener = this.mDraggableListener;
                if (iDraggableListener != null) {
                    iDraggableListener.onItemDragStart(viewHolder);
                }
            }
            viewHolder.itemView.setTag(R.id.fq_common_BaseQuickAdapter_dragging_support, valueOf);
        } else if (i == 1 && !isViewCreateByAdapter(viewHolder)) {
            baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
            if (baseItemDraggableAdapter != null) {
                baseItemDraggableAdapter.onItemSwipeStart(viewHolder);
            } else {
                iDraggableListener = this.mDraggableListener;
                if (iDraggableListener != null) {
                    iDraggableListener.onItemSwipeStart(viewHolder);
                }
            }
            viewHolder.itemView.setTag(R.id.fq_common_BaseQuickAdapter_swiping_support, valueOf);
        }
        super.onSelectedChanged(viewHolder, i);
    }

    public void clearView(@NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        if (isViewCreateByAdapter(viewHolder) == null) {
            if (!(viewHolder.itemView.getTag(R.id.fq_common_BaseQuickAdapter_dragging_support) == null || ((Boolean) viewHolder.itemView.getTag(R.id.fq_common_BaseQuickAdapter_dragging_support)).booleanValue() == null)) {
                recyclerView = this.mBaseItemDraggableAdapter;
                if (recyclerView != null) {
                    recyclerView.onItemDragEnd(viewHolder);
                } else {
                    recyclerView = this.mDraggableListener;
                    if (recyclerView != null) {
                        recyclerView.onItemDragEnd(viewHolder);
                    }
                }
                viewHolder.itemView.setTag(R.id.fq_common_BaseQuickAdapter_dragging_support, Boolean.valueOf(false));
            }
            if (!(viewHolder.itemView.getTag(R.id.fq_common_BaseQuickAdapter_swiping_support) == null || ((Boolean) viewHolder.itemView.getTag(R.id.fq_common_BaseQuickAdapter_swiping_support)).booleanValue() == null)) {
                recyclerView = this.mBaseItemDraggableAdapter;
                if (recyclerView != null) {
                    recyclerView.onItemSwipeClear(viewHolder);
                } else {
                    recyclerView = this.mDraggableListener;
                    if (recyclerView != null) {
                        recyclerView.onItemSwipeClear(viewHolder);
                    }
                }
                viewHolder.itemView.setTag(R.id.fq_common_BaseQuickAdapter_swiping_support, Boolean.valueOf(false));
            }
        }
    }

    public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder) {
        if (isViewCreateByAdapter(viewHolder) != null) {
            return Callback.makeMovementFlags(0, 0);
        }
        return Callback.makeMovementFlags(this.mDragMoveFlags, this.mSwipeMoveFlags);
    }

    public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder, @NonNull ViewHolder viewHolder2) {
        return viewHolder.getItemViewType() == viewHolder2.getItemViewType() ? true : null;
    }

    public void onMoved(@NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder, int i, @NonNull ViewHolder viewHolder2, int i2, int i3, int i4) {
        super.onMoved(recyclerView, viewHolder, i, viewHolder2, i2, i3, i4);
        recyclerView = this.mBaseItemDraggableAdapter;
        if (recyclerView != null) {
            recyclerView.onItemDragMoving(viewHolder, viewHolder2);
            return;
        }
        recyclerView = this.mDraggableListener;
        if (recyclerView != null) {
            recyclerView.onItemDragMoving(viewHolder, viewHolder2);
        }
    }

    public void onSwiped(@NonNull ViewHolder viewHolder, int i) {
        if (isViewCreateByAdapter(viewHolder) == 0) {
            i = this.mBaseItemDraggableAdapter;
            if (i != 0) {
                i.onItemSwiped(viewHolder);
                return;
            }
            i = this.mDraggableListener;
            if (i != 0) {
                i.onItemSwiped(viewHolder);
            }
        }
    }

    public float getMoveThreshold(@NonNull ViewHolder viewHolder) {
        return this.mMoveThreshold;
    }

    public float getSwipeThreshold(@NonNull ViewHolder viewHolder) {
        return this.mSwipeThreshold;
    }

    public void setSwipeThreshold(float f) {
        this.mSwipeThreshold = f;
    }

    public void setMoveThreshold(float f) {
        this.mMoveThreshold = f;
    }

    public void setDragMoveFlags(int i) {
        this.mDragMoveFlags = i;
    }

    public void setSwipeMoveFlags(int i) {
        this.mSwipeMoveFlags = i;
    }

    public void onChildDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        super.onChildDrawOver(canvas, recyclerView, viewHolder, f, f2, i, z);
        if (i == 1 && isViewCreateByAdapter(viewHolder) == null) {
            recyclerView = viewHolder.itemView;
            canvas.save();
            if (f > 0) {
                canvas.clipRect((float) recyclerView.getLeft(), (float) recyclerView.getTop(), ((float) recyclerView.getLeft()) + f, (float) recyclerView.getBottom());
                canvas.translate((float) recyclerView.getLeft(), (float) recyclerView.getTop());
            } else {
                canvas.clipRect(((float) recyclerView.getRight()) + f, (float) recyclerView.getTop(), (float) recyclerView.getRight(), (float) recyclerView.getBottom());
                canvas.translate(((float) recyclerView.getRight()) + f, (float) recyclerView.getTop());
            }
            BaseItemDraggableAdapter baseItemDraggableAdapter = this.mBaseItemDraggableAdapter;
            if (baseItemDraggableAdapter != null) {
                baseItemDraggableAdapter.onItemSwiping(canvas, viewHolder, f, f2, z);
            } else {
                IDraggableListener iDraggableListener = this.mDraggableListener;
                if (iDraggableListener != null) {
                    iDraggableListener.onItemSwiping(canvas, viewHolder, f, f2, z);
                }
            }
            canvas.restore();
        }
    }

    private boolean isViewCreateByAdapter(@NonNull ViewHolder viewHolder) {
        viewHolder = viewHolder.getItemViewType();
        if (!(viewHolder == 273 || viewHolder == 546 || viewHolder == 819)) {
            if (viewHolder != 1365) {
                return null;
            }
        }
        return true;
    }
}

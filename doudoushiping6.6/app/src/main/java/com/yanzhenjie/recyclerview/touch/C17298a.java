package com.yanzhenjie.recyclerview.touch;

import android.graphics.Canvas;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.helper.ItemTouchHelper;

/* renamed from: com.yanzhenjie.recyclerview.touch.a */
/* loaded from: classes5.dex */
class C17298a extends ItemTouchHelper.Callback {

    /* renamed from: a */
    private AbstractC17300c f54978a;

    /* renamed from: b */
    private AbstractC17299b f54979b;

    /* renamed from: c */
    private AbstractC17301d f54980c;

    /* renamed from: d */
    private boolean f54981d;

    /* renamed from: e */
    private boolean f54982e;

    /* renamed from: a */
    public void m18876a(boolean z) {
        this.f54982e = z;
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        return this.f54982e;
    }

    /* renamed from: b */
    public void m18874b(boolean z) {
        this.f54981d = z;
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return this.f54981d;
    }

    public void setOnItemMoveListener(AbstractC17299b bVar) {
        this.f54979b = bVar;
    }

    /* renamed from: a */
    public AbstractC17299b m18877a() {
        return this.f54979b;
    }

    public void setOnItemMovementListener(AbstractC17300c cVar) {
        this.f54978a = cVar;
    }

    /* renamed from: b */
    public AbstractC17300c m18875b() {
        return this.f54978a;
    }

    public void setOnItemStateChangedListener(AbstractC17301d dVar) {
        this.f54980c = dVar;
    }

    /* renamed from: c */
    public AbstractC17301d m18873c() {
        return this.f54980c;
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        AbstractC17300c cVar = this.f54978a;
        if (cVar != null) {
            return makeMovementFlags(cVar.m18870a(recyclerView, viewHolder), this.f54978a.m18869b(recyclerView, viewHolder));
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            if (((LinearLayoutManager) layoutManager).getOrientation() == 0) {
                return makeMovementFlags(15, 3);
            }
            return makeMovementFlags(15, 12);
        } else if (!(layoutManager instanceof LinearLayoutManager)) {
            return makeMovementFlags(0, 0);
        } else {
            if (((LinearLayoutManager) layoutManager).getOrientation() == 0) {
                return makeMovementFlags(12, 3);
            }
            return makeMovementFlags(3, 12);
        }
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        float abs;
        int width;
        if (i == 1) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            float f3 = 1.0f;
            if (layoutManager instanceof LinearLayoutManager) {
                int orientation = ((LinearLayoutManager) layoutManager).getOrientation();
                if (orientation == 0) {
                    abs = Math.abs(f2);
                    width = viewHolder.itemView.getHeight();
                } else if (orientation == 1) {
                    abs = Math.abs(f);
                    width = viewHolder.itemView.getWidth();
                }
                f3 = 1.0f - (abs / width);
            }
            viewHolder.itemView.setAlpha(f3);
        }
        super.onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, z);
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        AbstractC17299b bVar = this.f54979b;
        if (bVar != null) {
            return bVar.m18871a(viewHolder, viewHolder2);
        }
        return false;
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC17299b bVar = this.f54979b;
        if (bVar != null) {
            bVar.m18872a(viewHolder);
        }
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        super.onSelectedChanged(viewHolder, i);
        AbstractC17301d dVar = this.f54980c;
        if (dVar != null && i != 0) {
            dVar.m18868a(viewHolder, i);
        }
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        AbstractC17301d dVar = this.f54980c;
        if (dVar != null) {
            dVar.m18868a(viewHolder, 0);
        }
    }
}

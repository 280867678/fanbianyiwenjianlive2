package com.chad.library.adapter.base.dragswipe;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.C2887R;
import com.chad.library.adapter.base.module.BaseDraggableModule;

/* loaded from: classes.dex */
public class DragAndSwipeCallback extends ItemTouchHelper.Callback {

    /* renamed from: d */
    public BaseDraggableModule f12486d;

    /* renamed from: e */
    public float f12487e = 0.1f;

    /* renamed from: f */
    public float f12488f = 0.7f;

    /* renamed from: g */
    public int f12489g = 15;

    /* renamed from: h */
    public int f12490h = 32;

    public DragAndSwipeCallback(BaseDraggableModule baseDraggableModule) {
        this.f12486d = baseDraggableModule;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: a */
    public void mo31883a(RecyclerView.ViewHolder viewHolder, int i) {
        if (i == 2 && !m31874c(viewHolder)) {
            BaseDraggableModule baseDraggableModule = this.f12486d;
            if (baseDraggableModule != null) {
                baseDraggableModule.m31838c(viewHolder);
            }
            viewHolder.itemView.setTag(C2887R.C2891id.BaseQuickAdapter_dragging_support, true);
        } else if (i == 1 && !m31874c(viewHolder)) {
            BaseDraggableModule baseDraggableModule2 = this.f12486d;
            if (baseDraggableModule2 != null) {
                baseDraggableModule2.m31834e(viewHolder);
            }
            viewHolder.itemView.setTag(C2887R.C2891id.BaseQuickAdapter_swiping_support, true);
        }
        super.mo31883a(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: b */
    public boolean mo31880b() {
        BaseDraggableModule baseDraggableModule = this.f12486d;
        if (baseDraggableModule != null) {
            return baseDraggableModule.m31833f();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: c */
    public boolean mo31875c() {
        BaseDraggableModule baseDraggableModule = this.f12486d;
        return baseDraggableModule != null && baseDraggableModule.m31837d() && !this.f12486d.m31841b();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: b */
    public boolean mo31876b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
        return viewHolder.getItemViewType() == viewHolder2.getItemViewType();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: c */
    public int mo31873c(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        if (m31874c(viewHolder)) {
            return ItemTouchHelper.Callback.m37740d(0, 0);
        }
        return ItemTouchHelper.Callback.m37740d(this.f12489g, this.f12490h);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: b */
    public void mo31877b(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        BaseDraggableModule baseDraggableModule;
        if (!m31874c(viewHolder) && (baseDraggableModule = this.f12486d) != null) {
            baseDraggableModule.m31832f(viewHolder);
        }
    }

    /* renamed from: c */
    public final boolean m31874c(@NonNull RecyclerView.ViewHolder viewHolder) {
        int itemViewType = viewHolder.getItemViewType();
        return itemViewType == 268435729 || itemViewType == 268436002 || itemViewType == 268436275 || itemViewType == 268436821;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: b */
    public float mo31878b(@NonNull RecyclerView.ViewHolder viewHolder) {
        return this.f12488f;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: b */
    public void mo31879b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        super.mo31879b(canvas, recyclerView, viewHolder, f, f2, i, z);
        if (i == 1 && !m31874c(viewHolder)) {
            View view = viewHolder.itemView;
            canvas.save();
            if (f > 0.0f) {
                canvas.clipRect(view.getLeft(), view.getTop(), view.getLeft() + f, view.getBottom());
                canvas.translate(view.getLeft(), view.getTop());
            } else {
                canvas.clipRect(view.getRight() + f, view.getTop(), view.getRight(), view.getBottom());
                canvas.translate(view.getRight() + f, view.getTop());
            }
            BaseDraggableModule baseDraggableModule = this.f12486d;
            if (baseDraggableModule != null) {
                baseDraggableModule.m31846a(canvas, viewHolder, f, f2, z);
            }
            canvas.restore();
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: a */
    public void mo31882a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        super.mo31882a(recyclerView, viewHolder);
        if (!m31874c(viewHolder)) {
            if (viewHolder.itemView.getTag(C2887R.C2891id.BaseQuickAdapter_dragging_support) != null && ((Boolean) viewHolder.itemView.getTag(C2887R.C2891id.BaseQuickAdapter_dragging_support)).booleanValue()) {
                BaseDraggableModule baseDraggableModule = this.f12486d;
                if (baseDraggableModule != null) {
                    baseDraggableModule.m31840b(viewHolder);
                }
                viewHolder.itemView.setTag(C2887R.C2891id.BaseQuickAdapter_dragging_support, false);
            }
            if (viewHolder.itemView.getTag(C2887R.C2891id.BaseQuickAdapter_swiping_support) != null && ((Boolean) viewHolder.itemView.getTag(C2887R.C2891id.BaseQuickAdapter_swiping_support)).booleanValue()) {
                BaseDraggableModule baseDraggableModule2 = this.f12486d;
                if (baseDraggableModule2 != null) {
                    baseDraggableModule2.m31836d(viewHolder);
                }
                viewHolder.itemView.setTag(C2887R.C2891id.BaseQuickAdapter_swiping_support, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: a */
    public void mo31881a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull RecyclerView.ViewHolder viewHolder2, int i2, int i3, int i4) {
        super.mo31881a(recyclerView, viewHolder, i, viewHolder2, i2, i3, i4);
        BaseDraggableModule baseDraggableModule = this.f12486d;
        if (baseDraggableModule != null) {
            baseDraggableModule.m31844a(viewHolder, viewHolder2);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    /* renamed from: a */
    public float mo31884a(@NonNull RecyclerView.ViewHolder viewHolder) {
        return this.f12487e;
    }
}

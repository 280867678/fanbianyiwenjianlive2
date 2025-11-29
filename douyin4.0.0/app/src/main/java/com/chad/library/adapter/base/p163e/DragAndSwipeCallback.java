package com.chad.library.adapter.base.p163e;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.C2285R;
import com.chad.library.adapter.base.module.BaseDraggableModule;

/* renamed from: com.chad.library.adapter.base.e.a */
/* loaded from: classes.dex */
public class DragAndSwipeCallback extends ItemTouchHelper.AbstractC1034a {

    /* renamed from: d */
    private BaseDraggableModule f14501d;

    /* renamed from: e */
    private float f14502e = 0.1f;

    /* renamed from: f */
    private float f14503f = 0.7f;

    /* renamed from: g */
    private int f14504g = 15;

    /* renamed from: h */
    private int f14505h = 32;

    public DragAndSwipeCallback(BaseDraggableModule aVar) {
        this.f14501d = aVar;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: b */
    public boolean mo27001b() {
        BaseDraggableModule aVar = this.f14501d;
        return aVar != null && aVar.m26964a() && !this.f14501d.m26932j();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: c */
    public boolean mo26995c() {
        BaseDraggableModule aVar = this.f14501d;
        if (aVar != null) {
            return aVar.m26950b();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: b */
    public void mo26997b(RecyclerView.AbstractC0959t tVar, int i) {
        if (i == 2 && !m26993c(tVar)) {
            BaseDraggableModule aVar = this.f14501d;
            if (aVar != null) {
                aVar.m26948b(tVar);
            }
            tVar.itemView.setTag(C2285R.C2287id.BaseQuickAdapter_dragging_support, true);
        } else if (i == 1 && !m26993c(tVar)) {
            BaseDraggableModule aVar2 = this.f14501d;
            if (aVar2 != null) {
                aVar2.m26940d(tVar);
            }
            tVar.itemView.setTag(C2285R.C2287id.BaseQuickAdapter_swiping_support, true);
        }
        super.mo26997b(tVar, i);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: e */
    public void mo26991e(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar) {
        super.mo26991e(recyclerView, tVar);
        if (!m26993c(tVar)) {
            if (tVar.itemView.getTag(C2285R.C2287id.BaseQuickAdapter_dragging_support) != null && ((Boolean) tVar.itemView.getTag(C2285R.C2287id.BaseQuickAdapter_dragging_support)).booleanValue()) {
                BaseDraggableModule aVar = this.f14501d;
                if (aVar != null) {
                    aVar.m26943c(tVar);
                }
                tVar.itemView.setTag(C2285R.C2287id.BaseQuickAdapter_dragging_support, false);
            }
            if (tVar.itemView.getTag(C2285R.C2287id.BaseQuickAdapter_swiping_support) != null && ((Boolean) tVar.itemView.getTag(C2285R.C2287id.BaseQuickAdapter_swiping_support)).booleanValue()) {
                BaseDraggableModule aVar2 = this.f14501d;
                if (aVar2 != null) {
                    aVar2.m26938e(tVar);
                }
                tVar.itemView.setTag(C2285R.C2287id.BaseQuickAdapter_swiping_support, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: a */
    public int mo27003a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar) {
        if (m26993c(tVar)) {
            return m36127b(0, 0);
        }
        return m36127b(this.f14504g, this.f14505h);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: b */
    public boolean mo26996b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar, @NonNull RecyclerView.AbstractC0959t tVar2) {
        return tVar.getItemViewType() == tVar2.getItemViewType();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: a */
    public void mo27002a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar, int i, @NonNull RecyclerView.AbstractC0959t tVar2, int i2, int i3, int i4) {
        super.mo27002a(recyclerView, tVar, i, tVar2, i2, i3, i4);
        BaseDraggableModule aVar = this.f14501d;
        if (aVar != null) {
            aVar.m26958a(tVar, tVar2);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: a */
    public void mo27004a(@NonNull RecyclerView.AbstractC0959t tVar, int i) {
        BaseDraggableModule aVar;
        if (!m26993c(tVar) && (aVar = this.f14501d) != null) {
            aVar.m26936f(tVar);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: b */
    public float mo26998b(@NonNull RecyclerView.AbstractC0959t tVar) {
        return this.f14502e;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: a */
    public float mo27005a(@NonNull RecyclerView.AbstractC0959t tVar) {
        return this.f14503f;
    }

    /* renamed from: c */
    public void m26994c(float f) {
        this.f14503f = f;
    }

    /* renamed from: d */
    public void m26992d(float f) {
        this.f14502e = f;
    }

    /* renamed from: a */
    public void m27006a(int i) {
        this.f14504g = i;
    }

    /* renamed from: b */
    public void m27000b(int i) {
        this.f14505h = i;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
    /* renamed from: b */
    public void mo26999b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar, float f, float f2, int i, boolean z) {
        super.mo26999b(canvas, recyclerView, tVar, f, f2, i, z);
        if (i == 1 && !m26993c(tVar)) {
            View view = tVar.itemView;
            canvas.save();
            if (f > 0.0f) {
                canvas.clipRect(view.getLeft(), view.getTop(), view.getLeft() + f, view.getBottom());
                canvas.translate(view.getLeft(), view.getTop());
            } else {
                canvas.clipRect(view.getRight() + f, view.getTop(), view.getRight(), view.getBottom());
                canvas.translate(view.getRight() + f, view.getTop());
            }
            BaseDraggableModule aVar = this.f14501d;
            if (aVar != null) {
                aVar.m26962a(canvas, tVar, f, f2, z);
            }
            canvas.restore();
        }
    }

    /* renamed from: c */
    private boolean m26993c(@NonNull RecyclerView.AbstractC0959t tVar) {
        int itemViewType = tVar.getItemViewType();
        return itemViewType == 268435729 || itemViewType == 268436002 || itemViewType == 268436275 || itemViewType == 268436821;
    }
}

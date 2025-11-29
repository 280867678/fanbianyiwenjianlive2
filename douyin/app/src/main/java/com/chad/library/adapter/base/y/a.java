package com.chad.library.adapter.base.y;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import com.chad.library.R;

/* compiled from: DragAndSwipeCallback.java */
/* loaded from: classes.dex */
public class a extends m.f {
    private com.chad.library.adapter.base.b0.a i;
    private float j = 0.1f;
    private float k = 0.7f;
    private int l = 15;
    private int m = 32;

    public a(com.chad.library.adapter.base.b0.a aVar) {
        this.i = aVar;
    }

    @Override // androidx.recyclerview.widget.m.f
    public void a(RecyclerView.a0 a0Var, int i) {
        if (i == 2 && !c(a0Var)) {
            com.chad.library.adapter.base.b0.a aVar = this.i;
            if (aVar != null) {
                aVar.c(a0Var);
            }
            a0Var.itemView.setTag(R.id.BaseQuickAdapter_dragging_support, true);
        } else if (i == 1 && !c(a0Var)) {
            com.chad.library.adapter.base.b0.a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.e(a0Var);
            }
            a0Var.itemView.setTag(R.id.BaseQuickAdapter_swiping_support, true);
        }
        super.a(a0Var, i);
    }

    @Override // androidx.recyclerview.widget.m.f
    public boolean b() {
        com.chad.library.adapter.base.b0.a aVar = this.i;
        if (aVar != null) {
            return aVar.k();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.m.f
    public boolean c() {
        com.chad.library.adapter.base.b0.a aVar = this.i;
        return aVar != null && aVar.i() && !this.i.h();
    }

    public void d(float f) {
        this.k = f;
    }

    @Override // androidx.recyclerview.widget.m.f
    public boolean b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.a0 a0Var2) {
        return a0Var.getItemViewType() == a0Var2.getItemViewType();
    }

    @Override // androidx.recyclerview.widget.m.f
    public int c(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
        if (c(a0Var)) {
            return m.f.d(0, 0);
        }
        return m.f.d(this.l, this.m);
    }

    @Override // androidx.recyclerview.widget.m.f
    public void b(@NonNull RecyclerView.a0 a0Var, int i) {
        com.chad.library.adapter.base.b0.a aVar;
        if (!c(a0Var) && (aVar = this.i) != null) {
            aVar.f(a0Var);
        }
    }

    public void c(float f) {
        this.j = f;
    }

    private boolean c(@NonNull RecyclerView.a0 a0Var) {
        int itemViewType = a0Var.getItemViewType();
        return itemViewType == 268435729 || itemViewType == 268436002 || itemViewType == 268436275 || itemViewType == 268436821;
    }

    @Override // androidx.recyclerview.widget.m.f
    public float b(@NonNull RecyclerView.a0 a0Var) {
        return this.k;
    }

    public void b(int i) {
        this.m = i;
    }

    @Override // androidx.recyclerview.widget.m.f
    public void b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, float f, float f2, int i, boolean z) {
        super.b(canvas, recyclerView, a0Var, f, f2, i, z);
        if (i == 1 && !c(a0Var)) {
            View view = a0Var.itemView;
            canvas.save();
            if (f > 0.0f) {
                canvas.clipRect(view.getLeft(), view.getTop(), view.getLeft() + f, view.getBottom());
                canvas.translate(view.getLeft(), view.getTop());
            } else {
                canvas.clipRect(view.getRight() + f, view.getTop(), view.getRight(), view.getBottom());
                canvas.translate(view.getRight() + f, view.getTop());
            }
            com.chad.library.adapter.base.b0.a aVar = this.i;
            if (aVar != null) {
                aVar.a(canvas, a0Var, f, f2, z);
            }
            canvas.restore();
        }
    }

    @Override // androidx.recyclerview.widget.m.f
    public void a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
        super.a(recyclerView, a0Var);
        if (!c(a0Var)) {
            if (a0Var.itemView.getTag(R.id.BaseQuickAdapter_dragging_support) != null && ((Boolean) a0Var.itemView.getTag(R.id.BaseQuickAdapter_dragging_support)).booleanValue()) {
                com.chad.library.adapter.base.b0.a aVar = this.i;
                if (aVar != null) {
                    aVar.b(a0Var);
                }
                a0Var.itemView.setTag(R.id.BaseQuickAdapter_dragging_support, false);
            }
            if (a0Var.itemView.getTag(R.id.BaseQuickAdapter_swiping_support) != null && ((Boolean) a0Var.itemView.getTag(R.id.BaseQuickAdapter_swiping_support)).booleanValue()) {
                com.chad.library.adapter.base.b0.a aVar2 = this.i;
                if (aVar2 != null) {
                    aVar2.d(a0Var);
                }
                a0Var.itemView.setTag(R.id.BaseQuickAdapter_swiping_support, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.m.f
    public void a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, int i, @NonNull RecyclerView.a0 a0Var2, int i2, int i3, int i4) {
        super.a(recyclerView, a0Var, i, a0Var2, i2, i3, i4);
        com.chad.library.adapter.base.b0.a aVar = this.i;
        if (aVar != null) {
            aVar.a(a0Var, a0Var2);
        }
    }

    @Override // androidx.recyclerview.widget.m.f
    public float a(@NonNull RecyclerView.a0 a0Var) {
        return this.j;
    }

    public void a(int i) {
        this.l = i;
    }
}

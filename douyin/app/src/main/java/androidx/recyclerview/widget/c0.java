package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: SimpleItemAnimator.java */
/* loaded from: classes.dex */
public abstract class c0 extends RecyclerView.ItemAnimator {
    private static final boolean m = false;
    private static final String n = "SimpleItemAnimator";
    boolean l = true;

    public void a(boolean z) {
        this.l = z;
    }

    public abstract boolean a(RecyclerView.a0 a0Var, int i, int i2, int i3, int i4);

    public abstract boolean a(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i, int i2, int i3, int i4);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean b(@NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.ItemAnimator.c cVar, @Nullable RecyclerView.ItemAnimator.c cVar2) {
        int i = cVar.f1549a;
        int i2 = cVar.f1550b;
        View view = a0Var.itemView;
        int left = cVar2 == null ? view.getLeft() : cVar2.f1549a;
        int top2 = cVar2 == null ? view.getTop() : cVar2.f1550b;
        if (a0Var.isRemoved() || (i == left && i2 == top2)) {
            return i(a0Var);
        }
        view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
        return a(a0Var, i, i2, left, top2);
    }

    public void c(RecyclerView.a0 a0Var, boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean c(@NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.ItemAnimator.c cVar, @NonNull RecyclerView.ItemAnimator.c cVar2) {
        if (cVar.f1549a != cVar2.f1549a || cVar.f1550b != cVar2.f1550b) {
            return a(a0Var, cVar.f1549a, cVar.f1550b, cVar2.f1549a, cVar2.f1550b);
        }
        l(a0Var);
        return false;
    }

    public void d(RecyclerView.a0 a0Var, boolean z) {
    }

    public abstract boolean h(RecyclerView.a0 a0Var);

    public abstract boolean i(RecyclerView.a0 a0Var);

    public boolean j() {
        return this.l;
    }

    public final void k(RecyclerView.a0 a0Var) {
        q(a0Var);
    }

    public final void l(RecyclerView.a0 a0Var) {
        r(a0Var);
        b(a0Var);
    }

    public final void m(RecyclerView.a0 a0Var) {
        s(a0Var);
    }

    public final void n(RecyclerView.a0 a0Var) {
        t(a0Var);
        b(a0Var);
    }

    public final void o(RecyclerView.a0 a0Var) {
        u(a0Var);
    }

    public void p(RecyclerView.a0 a0Var) {
    }

    public void q(RecyclerView.a0 a0Var) {
    }

    public void r(RecyclerView.a0 a0Var) {
    }

    public void s(RecyclerView.a0 a0Var) {
    }

    public void t(RecyclerView.a0 a0Var) {
    }

    public void u(RecyclerView.a0 a0Var) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean a(@NonNull RecyclerView.a0 a0Var) {
        return !this.l || a0Var.isInvalid();
    }

    public final void j(RecyclerView.a0 a0Var) {
        p(a0Var);
        b(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean a(@NonNull RecyclerView.a0 a0Var, @Nullable RecyclerView.ItemAnimator.c cVar, @NonNull RecyclerView.ItemAnimator.c cVar2) {
        if (cVar == null || (cVar.f1549a == cVar2.f1549a && cVar.f1550b == cVar2.f1550b)) {
            return h(a0Var);
        }
        return a(a0Var, cVar.f1549a, cVar.f1550b, cVar2.f1549a, cVar2.f1550b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean a(@NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.a0 a0Var2, @NonNull RecyclerView.ItemAnimator.c cVar, @NonNull RecyclerView.ItemAnimator.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.f1549a;
        int i4 = cVar.f1550b;
        if (a0Var2.shouldIgnore()) {
            int i5 = cVar.f1549a;
            i = cVar.f1550b;
            i2 = i5;
        } else {
            i2 = cVar2.f1549a;
            i = cVar2.f1550b;
        }
        return a(a0Var, a0Var2, i3, i4, i2, i);
    }

    public final void b(RecyclerView.a0 a0Var, boolean z) {
        d(a0Var, z);
    }

    public final void a(RecyclerView.a0 a0Var, boolean z) {
        c(a0Var, z);
        b(a0Var);
    }
}

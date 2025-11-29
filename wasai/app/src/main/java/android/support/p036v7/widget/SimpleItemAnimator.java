package android.support.p036v7.widget;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;

/* renamed from: android.support.v7.widget.bi */
/* loaded from: classes.dex */
public abstract class SimpleItemAnimator extends RecyclerView.AbstractC0652f {

    /* renamed from: h */
    boolean f4085h = true;

    /* renamed from: a */
    public abstract boolean mo3219a(RecyclerView.AbstractC0681x xVar);

    /* renamed from: a */
    public abstract boolean mo3218a(RecyclerView.AbstractC0681x xVar, int i, int i2, int i3, int i4);

    /* renamed from: a */
    public abstract boolean mo3217a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0681x xVar2, int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract boolean mo3206b(RecyclerView.AbstractC0681x xVar);

    /* renamed from: c */
    public void m22072c(RecyclerView.AbstractC0681x xVar, boolean z) {
    }

    /* renamed from: d */
    public void m22071d(RecyclerView.AbstractC0681x xVar, boolean z) {
    }

    /* renamed from: o */
    public void m22063o(RecyclerView.AbstractC0681x xVar) {
    }

    /* renamed from: p */
    public void m22062p(RecyclerView.AbstractC0681x xVar) {
    }

    /* renamed from: q */
    public void m22061q(RecyclerView.AbstractC0681x xVar) {
    }

    /* renamed from: r */
    public void m22060r(RecyclerView.AbstractC0681x xVar) {
    }

    /* renamed from: s */
    public void m22059s(RecyclerView.AbstractC0681x xVar) {
    }

    /* renamed from: t */
    public void m22058t(RecyclerView.AbstractC0681x xVar) {
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: h */
    public boolean mo22070h(RecyclerView.AbstractC0681x xVar) {
        return !this.f4085h || xVar.isInvalid();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: a */
    public boolean mo22078a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0652f.C0655c cVar, RecyclerView.AbstractC0652f.C0655c cVar2) {
        int i = cVar.f3508a;
        int i2 = cVar.f3509b;
        View view = xVar.itemView;
        int left = cVar2 == null ? view.getLeft() : cVar2.f3508a;
        int top = cVar2 == null ? view.getTop() : cVar2.f3509b;
        if (xVar.isRemoved() || (i == left && i2 == top)) {
            return mo3219a(xVar);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo3218a(xVar, i, i2, left, top);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: b */
    public boolean mo22075b(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0652f.C0655c cVar, RecyclerView.AbstractC0652f.C0655c cVar2) {
        if (cVar == null || (cVar.f3508a == cVar2.f3508a && cVar.f3509b == cVar2.f3509b)) {
            return mo3206b(xVar);
        }
        return mo3218a(xVar, cVar.f3508a, cVar.f3509b, cVar2.f3508a, cVar2.f3509b);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: c */
    public boolean mo22073c(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0652f.C0655c cVar, RecyclerView.AbstractC0652f.C0655c cVar2) {
        if (cVar.f3508a != cVar2.f3508a || cVar.f3509b != cVar2.f3509b) {
            return mo3218a(xVar, cVar.f3508a, cVar.f3509b, cVar2.f3508a, cVar2.f3509b);
        }
        m22068j(xVar);
        return false;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f
    /* renamed from: a */
    public boolean mo22077a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0681x xVar2, RecyclerView.AbstractC0652f.C0655c cVar, RecyclerView.AbstractC0652f.C0655c cVar2) {
        int i;
        int i2;
        int i3 = cVar.f3508a;
        int i4 = cVar.f3509b;
        if (xVar2.shouldIgnore()) {
            int i5 = cVar.f3508a;
            i = cVar.f3509b;
            i2 = i5;
        } else {
            i2 = cVar2.f3508a;
            i = cVar2.f3509b;
        }
        return mo3217a(xVar, xVar2, i3, i4, i2, i);
    }

    /* renamed from: i */
    public final void m22069i(RecyclerView.AbstractC0681x xVar) {
        m22062p(xVar);
        m22751f(xVar);
    }

    /* renamed from: j */
    public final void m22068j(RecyclerView.AbstractC0681x xVar) {
        m22058t(xVar);
        m22751f(xVar);
    }

    /* renamed from: k */
    public final void m22067k(RecyclerView.AbstractC0681x xVar) {
        m22060r(xVar);
        m22751f(xVar);
    }

    /* renamed from: a */
    public final void m22076a(RecyclerView.AbstractC0681x xVar, boolean z) {
        m22071d(xVar, z);
        m22751f(xVar);
    }

    /* renamed from: l */
    public final void m22066l(RecyclerView.AbstractC0681x xVar) {
        m22063o(xVar);
    }

    /* renamed from: m */
    public final void m22065m(RecyclerView.AbstractC0681x xVar) {
        m22059s(xVar);
    }

    /* renamed from: n */
    public final void m22064n(RecyclerView.AbstractC0681x xVar) {
        m22061q(xVar);
    }

    /* renamed from: b */
    public final void m22074b(RecyclerView.AbstractC0681x xVar, boolean z) {
        m22072c(xVar, z);
    }
}

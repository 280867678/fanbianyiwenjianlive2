package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.s */
/* loaded from: classes.dex */
public abstract class AbstractC0755s extends RecyclerView.AbstractC0668m {

    /* renamed from: g */
    boolean f3856g = true;

    /* renamed from: A */
    public final void mo4560A(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        mo4568I(abstractC0658d0);
        mo4164h(abstractC0658d0);
    }

    /* renamed from: B */
    public final void mo4561B(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        mo4569J(abstractC0658d0);
    }

    /* renamed from: C */
    public final void mo4562C(RecyclerView.AbstractC0658d0 abstractC0658d0, boolean z) {
        mo4570K(abstractC0658d0, z);
        mo4164h(abstractC0658d0);
    }

    /* renamed from: D */
    public final void mo4563D(RecyclerView.AbstractC0658d0 abstractC0658d0, boolean z) {
        mo4571L(abstractC0658d0, z);
    }

    /* renamed from: E */
    public final void mo4564E(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        mo4572M(abstractC0658d0);
        mo4164h(abstractC0658d0);
    }

    /* renamed from: F */
    public final void mo4565F(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        mo4573N(abstractC0658d0);
    }

    /* renamed from: G */
    public final void mo4566G(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        mo4574O(abstractC0658d0);
        mo4164h(abstractC0658d0);
    }

    /* renamed from: H */
    public final void mo4567H(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        mo4575P(abstractC0658d0);
    }

    /* renamed from: I */
    public void mo4568I(RecyclerView.AbstractC0658d0 abstractC0658d0) {
    }

    /* renamed from: J */
    public void mo4569J(RecyclerView.AbstractC0658d0 abstractC0658d0) {
    }

    /* renamed from: K */
    public void mo4570K(RecyclerView.AbstractC0658d0 abstractC0658d0, boolean z) {
    }

    /* renamed from: L */
    public void mo4571L(RecyclerView.AbstractC0658d0 abstractC0658d0, boolean z) {
    }

    /* renamed from: M */
    public void mo4572M(RecyclerView.AbstractC0658d0 abstractC0658d0) {
    }

    /* renamed from: N */
    public void mo4573N(RecyclerView.AbstractC0658d0 abstractC0658d0) {
    }

    /* renamed from: O */
    public void mo4574O(RecyclerView.AbstractC0658d0 abstractC0658d0) {
    }

    /* renamed from: P */
    public void mo4575P(RecyclerView.AbstractC0658d0 abstractC0658d0) {
    }

    /* renamed from: Q */
    public void mo4576Q(boolean z) {
        this.f3856g = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: a */
    public boolean mo4158a(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0668m.C0671c c0671c, RecyclerView.AbstractC0668m.C0671c c0671c2) {
        int i;
        int i2;
        return (c0671c == null || ((i = c0671c.f3570a) == (i2 = c0671c2.f3570a) && c0671c.f3571b == c0671c2.f3571b)) ? mo4417w(abstractC0658d0) : mo4419y(abstractC0658d0, i, c0671c.f3571b, i2, c0671c2.f3571b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: b */
    public boolean mo4159b(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0658d0 abstractC0658d02, RecyclerView.AbstractC0668m.C0671c c0671c, RecyclerView.AbstractC0668m.C0671c c0671c2) {
        int i;
        int i2;
        int i3 = c0671c.f3570a;
        int i4 = c0671c.f3571b;
        if (abstractC0658d02.shouldIgnore()) {
            int i5 = c0671c.f3570a;
            i2 = c0671c.f3571b;
            i = i5;
        } else {
            i = c0671c2.f3570a;
            i2 = c0671c2.f3571b;
        }
        return mo4418x(abstractC0658d0, abstractC0658d02, i3, i4, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: c */
    public boolean mo4160c(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0668m.C0671c c0671c, RecyclerView.AbstractC0668m.C0671c c0671c2) {
        int i = c0671c.f3570a;
        int i2 = c0671c.f3571b;
        View view = abstractC0658d0.itemView;
        int left = c0671c2 == null ? view.getLeft() : c0671c2.f3570a;
        int top = c0671c2 == null ? view.getTop() : c0671c2.f3571b;
        if (abstractC0658d0.isRemoved() || (i == left && i2 == top)) {
            return mo4420z(abstractC0658d0);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo4419y(abstractC0658d0, i, i2, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: d */
    public boolean mo4161d(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0668m.C0671c c0671c, RecyclerView.AbstractC0668m.C0671c c0671c2) {
        int i = c0671c.f3570a;
        int i2 = c0671c2.f3570a;
        if (i == i2 && c0671c.f3571b == c0671c2.f3571b) {
            mo4564E(abstractC0658d0);
            return false;
        }
        return mo4419y(abstractC0658d0, i, c0671c.f3571b, i2, c0671c2.f3571b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m
    /* renamed from: f */
    public boolean mo4162f(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        return !this.f3856g || abstractC0658d0.isInvalid();
    }

    /* renamed from: w */
    public abstract boolean mo4417w(RecyclerView.AbstractC0658d0 abstractC0658d0);

    /* renamed from: x */
    public abstract boolean mo4418x(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0658d0 abstractC0658d02, int i, int i2, int i3, int i4);

    /* renamed from: y */
    public abstract boolean mo4419y(RecyclerView.AbstractC0658d0 abstractC0658d0, int i, int i2, int i3, int i4);

    /* renamed from: z */
    public abstract boolean mo4420z(RecyclerView.AbstractC0658d0 abstractC0658d0);
}

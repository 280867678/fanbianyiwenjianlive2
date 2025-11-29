package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.s */
/* loaded from: classes.dex */
public abstract class AbstractC0772s extends RecyclerView.AbstractC0685m {

    /* renamed from: g */
    boolean f3862g = true;

    /* renamed from: A */
    public final void m23118A(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m23110I(abstractC0675d0);
        m23552h(abstractC0675d0);
    }

    /* renamed from: B */
    public final void m23117B(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m23109J(abstractC0675d0);
    }

    /* renamed from: C */
    public final void m23116C(RecyclerView.AbstractC0675d0 abstractC0675d0, boolean z) {
        m23108K(abstractC0675d0, z);
        m23552h(abstractC0675d0);
    }

    /* renamed from: D */
    public final void m23115D(RecyclerView.AbstractC0675d0 abstractC0675d0, boolean z) {
        m23107L(abstractC0675d0, z);
    }

    /* renamed from: E */
    public final void m23114E(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m23106M(abstractC0675d0);
        m23552h(abstractC0675d0);
    }

    /* renamed from: F */
    public final void m23113F(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m23105N(abstractC0675d0);
    }

    /* renamed from: G */
    public final void m23112G(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m23104O(abstractC0675d0);
        m23552h(abstractC0675d0);
    }

    /* renamed from: H */
    public final void m23111H(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m23103P(abstractC0675d0);
    }

    /* renamed from: I */
    public void m23110I(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: J */
    public void m23109J(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: K */
    public void m23108K(RecyclerView.AbstractC0675d0 abstractC0675d0, boolean z) {
    }

    /* renamed from: L */
    public void m23107L(RecyclerView.AbstractC0675d0 abstractC0675d0, boolean z) {
    }

    /* renamed from: M */
    public void m23106M(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: N */
    public void m23105N(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: O */
    public void m23104O(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: P */
    public void m23103P(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: Q */
    public void m23102Q(boolean z) {
        this.f3862g = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: a */
    public boolean mo23101a(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2) {
        int i;
        int i2;
        return (c0688c == null || ((i = c0688c.f3573a) == (i2 = c0688c2.f3573a) && c0688c.f3574b == c0688c2.f3574b)) ? mo23096w(abstractC0675d0) : mo23094y(abstractC0675d0, i, c0688c.f3574b, i2, c0688c2.f3574b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: b */
    public boolean mo23100b(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2) {
        int i;
        int i2;
        int i3 = c0688c.f3573a;
        int i4 = c0688c.f3574b;
        if (abstractC0675d02.shouldIgnore()) {
            int i5 = c0688c.f3573a;
            i2 = c0688c.f3574b;
            i = i5;
        } else {
            i = c0688c2.f3573a;
            i2 = c0688c2.f3574b;
        }
        return mo23095x(abstractC0675d0, abstractC0675d02, i3, i4, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: c */
    public boolean mo23099c(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2) {
        int i = c0688c.f3573a;
        int i2 = c0688c.f3574b;
        View view = abstractC0675d0.itemView;
        int left = c0688c2 == null ? view.getLeft() : c0688c2.f3573a;
        int top = c0688c2 == null ? view.getTop() : c0688c2.f3574b;
        if (abstractC0675d0.isRemoved() || (i == left && i2 == top)) {
            return mo23093z(abstractC0675d0);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo23094y(abstractC0675d0, i, i2, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: d */
    public boolean mo23098d(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2) {
        int i = c0688c.f3573a;
        int i2 = c0688c2.f3573a;
        if (i == i2 && c0688c.f3574b == c0688c2.f3574b) {
            m23114E(abstractC0675d0);
            return false;
        }
        return mo23094y(abstractC0675d0, i, c0688c.f3574b, i2, c0688c2.f3574b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: f */
    public boolean mo23097f(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return !this.f3862g || abstractC0675d0.isInvalid();
    }

    /* renamed from: w */
    public abstract boolean mo23096w(RecyclerView.AbstractC0675d0 abstractC0675d0);

    /* renamed from: x */
    public abstract boolean mo23095x(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02, int i, int i2, int i3, int i4);

    /* renamed from: y */
    public abstract boolean mo23094y(RecyclerView.AbstractC0675d0 abstractC0675d0, int i, int i2, int i3, int i4);

    /* renamed from: z */
    public abstract boolean mo23093z(RecyclerView.AbstractC0675d0 abstractC0675d0);
}

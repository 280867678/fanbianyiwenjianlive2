package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.s */
/* loaded from: classes.dex */
public abstract class AbstractC0779s extends RecyclerView.AbstractC0685m {

    /* renamed from: g */
    boolean f3907g = true;

    /* renamed from: A */
    public abstract boolean mo24120A(RecyclerView.AbstractC0675d0 abstractC0675d0);

    /* renamed from: B */
    public final void m24119B(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m24111J(abstractC0675d0);
        m24587h(abstractC0675d0);
    }

    /* renamed from: C */
    public final void m24118C(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m24110K(abstractC0675d0);
    }

    /* renamed from: D */
    public final void m24117D(RecyclerView.AbstractC0675d0 abstractC0675d0, boolean z) {
        m24109L(abstractC0675d0, z);
        m24587h(abstractC0675d0);
    }

    /* renamed from: E */
    public final void m24116E(RecyclerView.AbstractC0675d0 abstractC0675d0, boolean z) {
        m24108M(abstractC0675d0, z);
    }

    /* renamed from: F */
    public final void m24115F(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m24107N(abstractC0675d0);
        m24587h(abstractC0675d0);
    }

    /* renamed from: G */
    public final void m24114G(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m24106O(abstractC0675d0);
    }

    /* renamed from: H */
    public final void m24113H(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m24105P(abstractC0675d0);
        m24587h(abstractC0675d0);
    }

    /* renamed from: I */
    public final void m24112I(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m24104Q(abstractC0675d0);
    }

    /* renamed from: J */
    public void m24111J(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: K */
    public void m24110K(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: L */
    public void m24109L(RecyclerView.AbstractC0675d0 abstractC0675d0, boolean z) {
    }

    /* renamed from: M */
    public void m24108M(RecyclerView.AbstractC0675d0 abstractC0675d0, boolean z) {
    }

    /* renamed from: N */
    public void m24107N(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: O */
    public void m24106O(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: P */
    public void m24105P(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: Q */
    public void m24104Q(RecyclerView.AbstractC0675d0 abstractC0675d0) {
    }

    /* renamed from: R */
    public void m24103R(boolean z) {
        this.f3907g = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: a */
    public boolean mo24102a(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2) {
        int i;
        int i2;
        return (c0688c == null || ((i = c0688c.f3573a) == (i2 = c0688c2.f3573a) && c0688c.f3574b == c0688c2.f3574b)) ? mo24097x(abstractC0675d0) : mo24095z(abstractC0675d0, i, c0688c.f3574b, i2, c0688c2.f3574b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: b */
    public boolean mo24101b(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2) {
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
        return mo24096y(abstractC0675d0, abstractC0675d02, i3, i4, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: c */
    public boolean mo24100c(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2) {
        int i = c0688c.f3573a;
        int i2 = c0688c.f3574b;
        View view = abstractC0675d0.itemView;
        int left = c0688c2 == null ? view.getLeft() : c0688c2.f3573a;
        int top = c0688c2 == null ? view.getTop() : c0688c2.f3574b;
        if (abstractC0675d0.isRemoved() || (i == left && i2 == top)) {
            return mo24120A(abstractC0675d0);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo24095z(abstractC0675d0, i, i2, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: d */
    public boolean mo24099d(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2) {
        int i = c0688c.f3573a;
        int i2 = c0688c2.f3573a;
        if (i == i2 && c0688c.f3574b == c0688c2.f3574b) {
            m24115F(abstractC0675d0);
            return false;
        }
        return mo24095z(abstractC0675d0, i, c0688c.f3574b, i2, c0688c2.f3574b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m
    /* renamed from: f */
    public boolean mo24098f(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return !this.f3907g || abstractC0675d0.isInvalid();
    }

    /* renamed from: x */
    public abstract boolean mo24097x(RecyclerView.AbstractC0675d0 abstractC0675d0);

    /* renamed from: y */
    public abstract boolean mo24096y(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02, int i, int i2, int i3, int i4);

    /* renamed from: z */
    public abstract boolean mo24095z(RecyclerView.AbstractC0675d0 abstractC0675d0, int i, int i2, int i3, int i4);
}

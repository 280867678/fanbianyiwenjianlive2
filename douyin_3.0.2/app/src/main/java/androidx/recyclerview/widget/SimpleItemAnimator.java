package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.aa */
/* loaded from: classes.dex */
public abstract class SimpleItemAnimator extends RecyclerView.ItemAnimator {

    /* renamed from: a */
    private static final boolean f6370a = false;

    /* renamed from: b */
    private static final String f6371b = "SimpleItemAnimator";

    /* renamed from: m */
    boolean f6372m = true;

    /* renamed from: a */
    public abstract boolean mo32198a(RecyclerView.AbstractC0832u uVar);

    /* renamed from: a */
    public abstract boolean mo32197a(RecyclerView.AbstractC0832u uVar, int i, int i2, int i3, int i4);

    /* renamed from: a */
    public abstract boolean mo32196a(RecyclerView.AbstractC0832u uVar, RecyclerView.AbstractC0832u uVar2, int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract boolean mo32189b(RecyclerView.AbstractC0832u uVar);

    /* renamed from: c */
    public void m32364c(RecyclerView.AbstractC0832u uVar, boolean z) {
    }

    /* renamed from: d */
    public void m32363d(RecyclerView.AbstractC0832u uVar, boolean z) {
    }

    /* renamed from: q */
    public void m32354q(RecyclerView.AbstractC0832u uVar) {
    }

    /* renamed from: r */
    public void m32353r(RecyclerView.AbstractC0832u uVar) {
    }

    /* renamed from: s */
    public void m32352s(RecyclerView.AbstractC0832u uVar) {
    }

    /* renamed from: t */
    public void m32351t(RecyclerView.AbstractC0832u uVar) {
    }

    /* renamed from: u */
    public void m32350u(RecyclerView.AbstractC0832u uVar) {
    }

    /* renamed from: v */
    public void m32349v(RecyclerView.AbstractC0832u uVar) {
    }

    /* renamed from: k */
    public boolean m32361k() {
        return this.f6372m;
    }

    /* renamed from: a */
    public void m32368a(boolean z) {
        this.f6372m = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: j */
    public boolean mo32362j(@NonNull RecyclerView.AbstractC0832u uVar) {
        return !this.f6372m || uVar.m32569p();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo32371a(@NonNull RecyclerView.AbstractC0832u uVar, @NonNull RecyclerView.ItemAnimator.C0803c cVar, @Nullable RecyclerView.ItemAnimator.C0803c cVar2) {
        int i = cVar.f6124a;
        int i2 = cVar.f6125b;
        View view = uVar.f6243a;
        int left = cVar2 == null ? view.getLeft() : cVar2.f6124a;
        int top2 = cVar2 == null ? view.getTop() : cVar2.f6125b;
        if (uVar.m32566s() || (i == left && i2 == top2)) {
            return mo32198a(uVar);
        }
        view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
        return mo32197a(uVar, i, i2, left, top2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: b */
    public boolean mo32367b(@NonNull RecyclerView.AbstractC0832u uVar, @Nullable RecyclerView.ItemAnimator.C0803c cVar, @NonNull RecyclerView.ItemAnimator.C0803c cVar2) {
        if (cVar == null || (cVar.f6124a == cVar2.f6124a && cVar.f6125b == cVar2.f6125b)) {
            return mo32189b(uVar);
        }
        return mo32197a(uVar, cVar.f6124a, cVar.f6125b, cVar2.f6124a, cVar2.f6125b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: c */
    public boolean mo32365c(@NonNull RecyclerView.AbstractC0832u uVar, @NonNull RecyclerView.ItemAnimator.C0803c cVar, @NonNull RecyclerView.ItemAnimator.C0803c cVar2) {
        if (cVar.f6124a != cVar2.f6124a || cVar.f6125b != cVar2.f6125b) {
            return mo32197a(uVar, cVar.f6124a, cVar.f6125b, cVar2.f6124a, cVar2.f6125b);
        }
        m32359l(uVar);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo32370a(@NonNull RecyclerView.AbstractC0832u uVar, @NonNull RecyclerView.AbstractC0832u uVar2, @NonNull RecyclerView.ItemAnimator.C0803c cVar, @NonNull RecyclerView.ItemAnimator.C0803c cVar2) {
        int i;
        int i2;
        int i3 = cVar.f6124a;
        int i4 = cVar.f6125b;
        if (uVar2.m32582c()) {
            int i5 = cVar.f6124a;
            i = cVar.f6125b;
            i2 = i5;
        } else {
            i2 = cVar2.f6124a;
            i = cVar2.f6125b;
        }
        return mo32196a(uVar, uVar2, i3, i4, i2, i);
    }

    /* renamed from: k */
    public final void m32360k(RecyclerView.AbstractC0832u uVar) {
        m32353r(uVar);
        m32864f(uVar);
    }

    /* renamed from: l */
    public final void m32359l(RecyclerView.AbstractC0832u uVar) {
        m32349v(uVar);
        m32864f(uVar);
    }

    /* renamed from: m */
    public final void m32358m(RecyclerView.AbstractC0832u uVar) {
        m32351t(uVar);
        m32864f(uVar);
    }

    /* renamed from: a */
    public final void m32369a(RecyclerView.AbstractC0832u uVar, boolean z) {
        m32363d(uVar, z);
        m32864f(uVar);
    }

    /* renamed from: n */
    public final void m32357n(RecyclerView.AbstractC0832u uVar) {
        m32354q(uVar);
    }

    /* renamed from: o */
    public final void m32356o(RecyclerView.AbstractC0832u uVar) {
        m32350u(uVar);
    }

    /* renamed from: p */
    public final void m32355p(RecyclerView.AbstractC0832u uVar) {
        m32352s(uVar);
    }

    /* renamed from: b */
    public final void m32366b(RecyclerView.AbstractC0832u uVar, boolean z) {
        m32364c(uVar, z);
    }
}

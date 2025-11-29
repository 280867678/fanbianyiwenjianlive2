package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.ac */
/* loaded from: classes.dex */
public abstract class SimpleItemAnimator extends RecyclerView.ItemAnimator {

    /* renamed from: a */
    private static final boolean f7640a = false;

    /* renamed from: b */
    private static final String f7641b = "SimpleItemAnimator";

    /* renamed from: m */
    boolean f7642m = true;

    /* renamed from: a */
    public abstract boolean mo36259a(RecyclerView.AbstractC0959t tVar);

    /* renamed from: a */
    public abstract boolean mo36258a(RecyclerView.AbstractC0959t tVar, int i, int i2, int i3, int i4);

    /* renamed from: a */
    public abstract boolean mo36257a(RecyclerView.AbstractC0959t tVar, RecyclerView.AbstractC0959t tVar2, int i, int i2, int i3, int i4);

    /* renamed from: b */
    public abstract boolean mo36250b(RecyclerView.AbstractC0959t tVar);

    /* renamed from: c */
    public void m36434c(RecyclerView.AbstractC0959t tVar, boolean z) {
    }

    /* renamed from: d */
    public void m36433d(RecyclerView.AbstractC0959t tVar, boolean z) {
    }

    /* renamed from: q */
    public void m36424q(RecyclerView.AbstractC0959t tVar) {
    }

    /* renamed from: r */
    public void m36423r(RecyclerView.AbstractC0959t tVar) {
    }

    /* renamed from: s */
    public void m36422s(RecyclerView.AbstractC0959t tVar) {
    }

    /* renamed from: t */
    public void m36421t(RecyclerView.AbstractC0959t tVar) {
    }

    /* renamed from: u */
    public void m36420u(RecyclerView.AbstractC0959t tVar) {
    }

    /* renamed from: v */
    public void m36419v(RecyclerView.AbstractC0959t tVar) {
    }

    /* renamed from: k */
    public boolean m36431k() {
        return this.f7642m;
    }

    /* renamed from: a */
    public void m36438a(boolean z) {
        this.f7642m = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: j */
    public boolean mo36432j(@NonNull RecyclerView.AbstractC0959t tVar) {
        return !this.f7642m || tVar.isInvalid();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo36441a(@NonNull RecyclerView.AbstractC0959t tVar, @NonNull RecyclerView.ItemAnimator.C0931c cVar, @Nullable RecyclerView.ItemAnimator.C0931c cVar2) {
        int i = cVar.f7450a;
        int i2 = cVar.f7451b;
        View view = tVar.itemView;
        int left = cVar2 == null ? view.getLeft() : cVar2.f7450a;
        int top2 = cVar2 == null ? view.getTop() : cVar2.f7451b;
        if (tVar.isRemoved() || (i == left && i2 == top2)) {
            return mo36259a(tVar);
        }
        view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
        return mo36258a(tVar, i, i2, left, top2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: b */
    public boolean mo36437b(@NonNull RecyclerView.AbstractC0959t tVar, @Nullable RecyclerView.ItemAnimator.C0931c cVar, @NonNull RecyclerView.ItemAnimator.C0931c cVar2) {
        if (cVar == null || (cVar.f7450a == cVar2.f7450a && cVar.f7451b == cVar2.f7451b)) {
            return mo36250b(tVar);
        }
        return mo36258a(tVar, cVar.f7450a, cVar.f7451b, cVar2.f7450a, cVar2.f7451b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: c */
    public boolean mo36435c(@NonNull RecyclerView.AbstractC0959t tVar, @NonNull RecyclerView.ItemAnimator.C0931c cVar, @NonNull RecyclerView.ItemAnimator.C0931c cVar2) {
        if (cVar.f7450a != cVar2.f7450a || cVar.f7451b != cVar2.f7451b) {
            return mo36258a(tVar, cVar.f7450a, cVar.f7451b, cVar2.f7450a, cVar2.f7451b);
        }
        m36429l(tVar);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo36440a(@NonNull RecyclerView.AbstractC0959t tVar, @NonNull RecyclerView.AbstractC0959t tVar2, @NonNull RecyclerView.ItemAnimator.C0931c cVar, @NonNull RecyclerView.ItemAnimator.C0931c cVar2) {
        int i;
        int i2;
        int i3 = cVar.f7450a;
        int i4 = cVar.f7451b;
        if (tVar2.shouldIgnore()) {
            int i5 = cVar.f7450a;
            i = cVar.f7451b;
            i2 = i5;
        } else {
            i2 = cVar2.f7450a;
            i = cVar2.f7451b;
        }
        return mo36257a(tVar, tVar2, i3, i4, i2, i);
    }

    /* renamed from: k */
    public final void m36430k(RecyclerView.AbstractC0959t tVar) {
        m36423r(tVar);
        m36743f(tVar);
    }

    /* renamed from: l */
    public final void m36429l(RecyclerView.AbstractC0959t tVar) {
        m36419v(tVar);
        m36743f(tVar);
    }

    /* renamed from: m */
    public final void m36428m(RecyclerView.AbstractC0959t tVar) {
        m36421t(tVar);
        m36743f(tVar);
    }

    /* renamed from: a */
    public final void m36439a(RecyclerView.AbstractC0959t tVar, boolean z) {
        m36433d(tVar, z);
        m36743f(tVar);
    }

    /* renamed from: n */
    public final void m36427n(RecyclerView.AbstractC0959t tVar) {
        m36424q(tVar);
    }

    /* renamed from: o */
    public final void m36426o(RecyclerView.AbstractC0959t tVar) {
        m36420u(tVar);
    }

    /* renamed from: p */
    public final void m36425p(RecyclerView.AbstractC0959t tVar) {
        m36422s(tVar);
    }

    /* renamed from: b */
    public final void m36436b(RecyclerView.AbstractC0959t tVar, boolean z) {
        m36434c(tVar, z);
    }
}

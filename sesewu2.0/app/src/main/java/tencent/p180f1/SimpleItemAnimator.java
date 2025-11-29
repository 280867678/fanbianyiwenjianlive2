package tencent.p180f1;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: tencent.f1.s */
/* loaded from: classes.dex */
public abstract class SimpleItemAnimator extends RecyclerView.AbstractC0163l {

    /* renamed from: g */
    public boolean f8726g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0163l
    /* renamed from: a */
    public boolean mo8772a(RecyclerView.AbstractC0155d0 d0Var, RecyclerView.AbstractC0155d0 d0Var2, RecyclerView.AbstractC0163l.C0166c cVar, RecyclerView.AbstractC0163l.C0166c cVar2) {
        int i;
        int i2;
        int i3 = cVar.f1036a;
        int i4 = cVar.f1037b;
        if (d0Var2.shouldIgnore()) {
            int i5 = cVar.f1036a;
            i = cVar.f1037b;
            i2 = i5;
        } else {
            i2 = cVar2.f1036a;
            i = cVar2.f1037b;
        }
        return mo8770l(d0Var, d0Var2, i3, i4, i2, i);
    }

    /* renamed from: k */
    public abstract boolean mo8771k(RecyclerView.AbstractC0155d0 d0Var);

    /* renamed from: l */
    public abstract boolean mo8770l(RecyclerView.AbstractC0155d0 d0Var, RecyclerView.AbstractC0155d0 d0Var2, int i, int i2, int i3, int i4);

    /* renamed from: m */
    public abstract boolean mo8769m(RecyclerView.AbstractC0155d0 d0Var, int i, int i2, int i3, int i4);

    /* renamed from: n */
    public abstract boolean mo8768n(RecyclerView.AbstractC0155d0 d0Var);
}

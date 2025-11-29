package p067e.p170j.p171a.p172a.p177l0.p178a;

import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;

/* renamed from: e.j.a.a.l0.a.b */
/* loaded from: classes.dex */
public final class RtmpDataSourceFactory implements AbstractC4625j.AbstractC4626a {
    @Nullable

    /* renamed from: a */
    public final AbstractC4617a0 f13756a;

    public RtmpDataSourceFactory(@Nullable AbstractC4617a0 a0Var) {
        this.f13756a = a0Var;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j.AbstractC4626a
    /* renamed from: a */
    public AbstractC4625j mo6417a() {
        RtmpDataSource aVar = new RtmpDataSource();
        AbstractC4617a0 a0Var = this.f13756a;
        if (a0Var != null) {
            aVar.mo6399a(a0Var);
        }
        return aVar;
    }
}

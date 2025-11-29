package p067e.p170j.p171a.p172a.p217v0;

import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.v0.f */
/* loaded from: classes.dex */
public abstract class BaseDataSource implements AbstractC4625j {

    /* renamed from: a */
    public final boolean f16282a;

    /* renamed from: b */
    public final ArrayList<AbstractC4617a0> f16283b = new ArrayList<>(1);

    /* renamed from: c */
    public int f16284c;
    @Nullable

    /* renamed from: d */
    public DataSpec f16285d;

    public BaseDataSource(boolean z) {
        this.f16282a = z;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public /* synthetic */ Map<String, List<String>> mo6400a() {
        return DataSource.m6465a(this);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public final void mo6399a(AbstractC4617a0 a0Var) {
        if (!this.f16283b.contains(a0Var)) {
            this.f16283b.add(a0Var);
            this.f16284c++;
        }
    }

    /* renamed from: b */
    public final void m6470b(DataSpec lVar) {
        for (int i = 0; i < this.f16284c; i++) {
            this.f16283b.get(i).mo6439c(this, lVar, this.f16282a);
        }
    }

    /* renamed from: c */
    public final void m6468c(DataSpec lVar) {
        this.f16285d = lVar;
        for (int i = 0; i < this.f16284c; i++) {
            this.f16283b.get(i).mo6441b(this, lVar, this.f16282a);
        }
    }

    /* renamed from: a */
    public final void m6471a(int i) {
        DataSpec lVar = this.f16285d;
        C4643i0.m6265a(lVar);
        DataSpec lVar2 = lVar;
        for (int i2 = 0; i2 < this.f16284c; i2++) {
            this.f16283b.get(i2).mo6443a(this, lVar2, this.f16282a, i);
        }
    }

    /* renamed from: c */
    public final void m6469c() {
        DataSpec lVar = this.f16285d;
        C4643i0.m6265a(lVar);
        DataSpec lVar2 = lVar;
        for (int i = 0; i < this.f16284c; i++) {
            this.f16283b.get(i).mo6444a(this, lVar2, this.f16282a);
        }
        this.f16285d = null;
    }
}

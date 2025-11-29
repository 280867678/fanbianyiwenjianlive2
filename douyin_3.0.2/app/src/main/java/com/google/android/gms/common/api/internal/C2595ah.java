package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2800ae;

/* renamed from: com.google.android.gms.common.api.internal.ah */
/* loaded from: classes.dex */
public final class C2595ah implements AbstractC2619be {

    /* renamed from: a */
    private final C2620bf f18930a;

    /* renamed from: b */
    private boolean f18931b = false;

    public C2595ah(C2620bf bfVar) {
        this.f18930a = bfVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: a */
    public final void mo19667a() {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: a */
    public final void mo19665a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: a */
    public final void mo19664a(ConnectionResult connectionResult, C2554a<?> aVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: a */
    public final <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19663a(T t) {
        return (T) mo19661b(t);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: b */
    public final <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19661b(T t) {
        try {
            this.f18930a.f19012f.f18978h.m19611a(t);
            C2610aw awVar = this.f18930a.f19012f;
            C2554a.AbstractC2566f fVar = awVar.f18975e.get(t.m19594b());
            C2793aa.m19049a(fVar, "Appropriate Api was not requested.");
            if (fVar.m19847b() || !this.f18930a.f19010d.containsKey(t.m19594b())) {
                boolean z = fVar instanceof C2800ae;
                C2554a.AbstractC2568h hVar = fVar;
                if (z) {
                    hVar = ((C2800ae) fVar).m19035C();
                }
                t.m19596a(hVar);
            } else {
                t.mo19592a(new Status(17));
            }
        } catch (DeadObjectException unused) {
            this.f18930a.m19657a(new C2596ai(this, this));
        }
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: b */
    public final boolean mo19662b() {
        if (this.f18931b) {
            return false;
        }
        if (this.f18930a.f19012f.m19674n()) {
            this.f18931b = true;
            for (C2656cn cnVar : this.f18930a.f19012f.f18977g) {
                cnVar.m19626a();
            }
            return false;
        }
        this.f18930a.m19659a((ConnectionResult) null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: c */
    public final void mo19660c() {
        if (this.f18931b) {
            this.f18931b = false;
            this.f18930a.m19657a(new C2597aj(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: a */
    public final void mo19666a(int i) {
        this.f18930a.m19659a((ConnectionResult) null);
        this.f18930a.f19013g.mo19547a(i, this.f18931b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void m19740d() {
        if (this.f18931b) {
            this.f18931b = false;
            this.f18930a.f19012f.f18978h.m19612a();
            mo19662b();
        }
    }
}

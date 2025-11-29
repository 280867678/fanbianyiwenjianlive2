package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3163ae;

/* renamed from: com.google.android.gms.common.api.internal.ah */
/* loaded from: classes.dex */
public final class C2958ah implements AbstractC2982be {

    /* renamed from: a */
    private final C2983bf f20956a;

    /* renamed from: b */
    private boolean f20957b = false;

    public C2958ah(C2983bf bfVar) {
        this.f20956a = bfVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: a */
    public final void mo22252a() {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: a */
    public final void mo22250a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: a */
    public final void mo22249a(ConnectionResult connectionResult, C2917a<?> aVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: a */
    public final <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22248a(T t) {
        return (T) mo22246b(t);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: b */
    public final <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22246b(T t) {
        try {
            this.f20956a.f21038f.f21004h.m22196a(t);
            C2973aw awVar = this.f20956a.f21038f;
            C2917a.AbstractC2929f fVar = awVar.f21001e.get(t.m22179b());
            C3156aa.m21634a(fVar, "Appropriate Api was not requested.");
            if (fVar.m22432b() || !this.f20956a.f21036d.containsKey(t.m22179b())) {
                boolean z = fVar instanceof C3163ae;
                C2917a.AbstractC2931h hVar = fVar;
                if (z) {
                    hVar = ((C3163ae) fVar).m21620C();
                }
                t.m22181a(hVar);
            } else {
                t.mo22177a(new Status(17));
            }
        } catch (DeadObjectException unused) {
            this.f20956a.m22242a(new C2959ai(this, this));
        }
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: b */
    public final boolean mo22247b() {
        if (this.f20957b) {
            return false;
        }
        if (this.f20956a.f21038f.m22259n()) {
            this.f20957b = true;
            for (C3019cn cnVar : this.f20956a.f21038f.f21003g) {
                cnVar.m22211a();
            }
            return false;
        }
        this.f20956a.m22244a((ConnectionResult) null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: c */
    public final void mo22245c() {
        if (this.f20957b) {
            this.f20957b = false;
            this.f20956a.m22242a(new C2960aj(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: a */
    public final void mo22251a(int i) {
        this.f20956a.m22244a((ConnectionResult) null);
        this.f20956a.f21039g.mo22132a(i, this.f20957b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void m22325d() {
        if (this.f20957b) {
            this.f20957b = false;
            this.f20956a.f21038f.f21004h.m22197a();
            mo22247b();
        }
    }
}

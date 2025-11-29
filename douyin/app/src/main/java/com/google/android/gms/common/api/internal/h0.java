package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.e0;

/* loaded from: classes.dex */
public final class h0 implements e1 {

    /* renamed from: a  reason: collision with root package name */
    private final f1 f5824a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5825b = false;

    public h0(f1 f1Var) {
        this.f5824a = f1Var;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final <A extends a.b, T extends d.a<? extends p, A>> T a(T t) {
        try {
            this.f5824a.p.B.a(t);
            w0 w0Var = this.f5824a.p;
            a.f fVar = w0Var.s.get(t.i());
            a0.a(fVar, "Appropriate Api was not requested.");
            if (fVar.isConnected() || !this.f5824a.i.containsKey(t.i())) {
                boolean z = fVar instanceof e0;
                a.h hVar = fVar;
                if (z) {
                    hVar = ((e0) fVar).C();
                }
                t.b(hVar);
            } else {
                t.a(new Status(17));
            }
        } catch (DeadObjectException unused) {
            this.f5824a.a(new i0(this, this));
        }
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void a() {
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void a(ConnectionResult connectionResult, a<?> aVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final <A extends a.b, R extends p, T extends d.a<R, A>> T b(T t) {
        return (T) a((h0) t);
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void connect() {
        if (this.f5825b) {
            this.f5825b = false;
            this.f5824a.a(new j0(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final boolean disconnect() {
        if (this.f5825b) {
            return false;
        }
        if (this.f5824a.p.n()) {
            this.f5825b = true;
            for (n2 n2Var : this.f5824a.p.A) {
                n2Var.a();
            }
            return false;
        }
        this.f5824a.a((ConnectionResult) null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void g(int i) {
        this.f5824a.a((ConnectionResult) null);
        this.f5824a.q.a(i, this.f5825b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        if (this.f5825b) {
            this.f5825b = false;
            this.f5824a.p.B.a();
            disconnect();
        }
    }
}

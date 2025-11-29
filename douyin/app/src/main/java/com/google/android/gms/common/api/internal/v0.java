package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.p;
import java.util.Collections;

/* loaded from: classes.dex */
public final class v0 implements e1 {

    /* renamed from: a  reason: collision with root package name */
    private final f1 f5890a;

    public v0(f1 f1Var) {
        this.f5890a = f1Var;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void a() {
        for (a.f fVar : this.f5890a.h.values()) {
            fVar.disconnect();
        }
        this.f5890a.p.t = Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void a(ConnectionResult connectionResult, a<?> aVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final <A extends a.b, R extends p, T extends d.a<R, A>> T b(T t) {
        this.f5890a.p.l.add(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void connect() {
        this.f5890a.e();
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final boolean disconnect() {
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void g(int i) {
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final <A extends a.b, T extends d.a<? extends p, A>> T a(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}

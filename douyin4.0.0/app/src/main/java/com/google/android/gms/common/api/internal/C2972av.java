package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.internal.C3032d;
import java.util.Collections;

/* renamed from: com.google.android.gms.common.api.internal.av */
/* loaded from: classes.dex */
public final class C2972av implements AbstractC2982be {

    /* renamed from: a */
    private final C2983bf f20997a;

    public C2972av(C2983bf bfVar) {
        this.f20997a = bfVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: a */
    public final void mo22251a(int i) {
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
    /* renamed from: b */
    public final boolean mo22247b() {
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: a */
    public final void mo22252a() {
        for (C2917a.AbstractC2929f fVar : this.f20997a.f21035c.values()) {
            fVar.mo21275a();
        }
        this.f20997a.f21038f.f21002f = Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: a */
    public final <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22248a(T t) {
        this.f20997a.f21038f.f21000d.add(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: b */
    public final <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22246b(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: c */
    public final void mo22245c() {
        this.f20997a.m22239d();
    }
}

package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.internal.C2669d;
import java.util.Collections;

/* renamed from: com.google.android.gms.common.api.internal.av */
/* loaded from: classes.dex */
public final class C2609av implements AbstractC2619be {

    /* renamed from: a */
    private final C2620bf f18971a;

    public C2609av(C2620bf bfVar) {
        this.f18971a = bfVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: a */
    public final void mo19666a(int i) {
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
    /* renamed from: b */
    public final boolean mo19662b() {
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: a */
    public final void mo19667a() {
        for (C2554a.AbstractC2566f fVar : this.f18971a.f19009c.values()) {
            fVar.mo18690a();
        }
        this.f18971a.f19012f.f18976f = Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: a */
    public final <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19663a(T t) {
        this.f18971a.f19012f.f18974d.add(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: b */
    public final <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19661b(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: c */
    public final void mo19660c() {
        this.f18971a.m19654d();
    }
}

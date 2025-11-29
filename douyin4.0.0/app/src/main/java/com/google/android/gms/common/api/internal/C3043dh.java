package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.internal.C3156aa;

/* renamed from: com.google.android.gms.common.api.internal.dh */
/* loaded from: classes.dex */
public final class C3043dh implements AbstractC2944i.AbstractC2946b, AbstractC2944i.AbstractC2947c {

    /* renamed from: c */
    public final C2917a<?> f21148c;

    /* renamed from: d */
    private final boolean f21149d;

    /* renamed from: e */
    private AbstractC3044di f21150e;

    public C3043dh(C2917a<?> aVar, boolean z) {
        this.f21148c = aVar;
        this.f21149d = z;
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    /* renamed from: a */
    public final void mo22051a(@Nullable Bundle bundle) {
        m22155a();
        this.f21150e.mo22051a(bundle);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    /* renamed from: a */
    public final void mo22052a(int i) {
        m22155a();
        this.f21150e.mo22052a(i);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2947c
    /* renamed from: a */
    public final void mo22050a(@NonNull ConnectionResult connectionResult) {
        m22155a();
        this.f21150e.mo22049a(connectionResult, this.f21148c, this.f21149d);
    }

    /* renamed from: a */
    public final void m22154a(AbstractC3044di diVar) {
        this.f21150e = diVar;
    }

    /* renamed from: a */
    private final void m22155a() {
        C3156aa.m21634a(this.f21150e, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
    }
}

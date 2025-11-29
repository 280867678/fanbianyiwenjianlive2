package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.internal.C2793aa;

/* renamed from: com.google.android.gms.common.api.internal.dh */
/* loaded from: classes.dex */
public final class C2680dh implements AbstractC2581i.AbstractC2583b, AbstractC2581i.AbstractC2584c {

    /* renamed from: c */
    public final C2554a<?> f19122c;

    /* renamed from: d */
    private final boolean f19123d;

    /* renamed from: e */
    private AbstractC2681di f19124e;

    public C2680dh(C2554a<?> aVar, boolean z) {
        this.f19122c = aVar;
        this.f19123d = z;
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    /* renamed from: a */
    public final void mo19466a(@Nullable Bundle bundle) {
        m19570a();
        this.f19124e.mo19466a(bundle);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    /* renamed from: a */
    public final void mo19467a(int i) {
        m19570a();
        this.f19124e.mo19467a(i);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2584c
    /* renamed from: a */
    public final void mo19465a(@NonNull ConnectionResult connectionResult) {
        m19570a();
        this.f19124e.mo19464a(connectionResult, this.f19122c, this.f19123d);
    }

    /* renamed from: a */
    public final void m19569a(AbstractC2681di diVar) {
        this.f19124e = diVar;
    }

    /* renamed from: a */
    private final void m19570a() {
        C2793aa.m19049a(this.f19124e, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
    }
}

package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.q */
/* loaded from: classes.dex */
public final class C3791q extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ String f22521c;

    /* renamed from: d */
    private final /* synthetic */ String f22522d;

    /* renamed from: e */
    private final /* synthetic */ boolean f22523e;

    /* renamed from: f */
    private final /* synthetic */ BinderC3688ix f22524f;

    /* renamed from: g */
    private final /* synthetic */ C3781mi f22525g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3791q(C3781mi miVar, String str, String str2, boolean z, BinderC3688ix ixVar) {
        super(miVar);
        this.f22525g = miVar;
        this.f22521c = str;
        this.f22522d = str2;
        this.f22523e = z;
        this.f22524f = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22525g.f22503r;
        kzVar.getUserProperties(this.f22521c, this.f22522d, this.f22523e, this.f22524f);
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: b */
    protected final void mo19830b() {
        this.f22524f.mo19894a((Bundle) null);
    }
}

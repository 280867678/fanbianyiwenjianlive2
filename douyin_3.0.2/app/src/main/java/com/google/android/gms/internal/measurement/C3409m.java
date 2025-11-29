package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.m */
/* loaded from: classes.dex */
public final class C3409m extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ BinderC3325ix f20458c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f20459d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3409m(C3418mi miVar, BinderC3325ix ixVar) {
        super(miVar);
        this.f20459d = miVar;
        this.f20458c = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20459d.f20477r;
        kzVar.getCachedAppInstanceId(this.f20458c);
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: b */
    protected final void mo17245b() {
        this.f20458c.mo17309a((Bundle) null);
    }
}

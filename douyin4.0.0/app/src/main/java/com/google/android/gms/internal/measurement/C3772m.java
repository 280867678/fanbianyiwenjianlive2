package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.m */
/* loaded from: classes.dex */
public final class C3772m extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ BinderC3688ix f22484c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22485d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3772m(C3781mi miVar, BinderC3688ix ixVar) {
        super(miVar);
        this.f22485d = miVar;
        this.f22484c = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22485d.f22503r;
        kzVar.getCachedAppInstanceId(this.f22484c);
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: b */
    protected final void mo19830b() {
        this.f22484c.mo19894a((Bundle) null);
    }
}

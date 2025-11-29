package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.s */
/* loaded from: classes.dex */
public final class C3793s extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ Bundle f22528c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3688ix f22529d;

    /* renamed from: e */
    private final /* synthetic */ C3781mi f22530e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3793s(C3781mi miVar, Bundle bundle, BinderC3688ix ixVar) {
        super(miVar);
        this.f22530e = miVar;
        this.f22528c = bundle;
        this.f22529d = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22530e.f22503r;
        kzVar.performAction(this.f22528c, this.f22529d, this.f22504a);
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: b */
    protected final void mo19830b() {
        this.f22529d.mo19894a((Bundle) null);
    }
}

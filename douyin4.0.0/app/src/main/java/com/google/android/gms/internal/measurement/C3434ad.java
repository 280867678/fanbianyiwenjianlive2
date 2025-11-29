package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ad */
/* loaded from: classes.dex */
public final class C3434ad extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ Bundle f21951c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f21952d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3434ad(C3781mi miVar, Bundle bundle) {
        super(miVar);
        this.f21952d = miVar;
        this.f21951c = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f21952d.f22503r;
        kzVar.setConditionalUserProperty(this.f21951c, this.f22504a);
    }
}

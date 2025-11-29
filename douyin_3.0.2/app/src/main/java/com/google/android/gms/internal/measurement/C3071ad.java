package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ad */
/* loaded from: classes.dex */
public final class C3071ad extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ Bundle f19925c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f19926d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3071ad(C3418mi miVar, Bundle bundle) {
        super(miVar);
        this.f19926d = miVar;
        this.f19925c = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f19926d.f20477r;
        kzVar.setConditionalUserProperty(this.f19925c, this.f20478a);
    }
}

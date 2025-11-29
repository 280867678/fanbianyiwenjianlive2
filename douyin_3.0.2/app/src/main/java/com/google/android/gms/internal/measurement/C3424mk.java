package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mk */
/* loaded from: classes.dex */
public final class C3424mk extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ String f20485c;

    /* renamed from: d */
    private final /* synthetic */ String f20486d;

    /* renamed from: e */
    private final /* synthetic */ Bundle f20487e;

    /* renamed from: f */
    private final /* synthetic */ C3418mi f20488f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3424mk(C3418mi miVar, String str, String str2, Bundle bundle) {
        super(miVar);
        this.f20488f = miVar;
        this.f20485c = str;
        this.f20486d = str2;
        this.f20487e = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20488f.f20477r;
        kzVar.clearConditionalUserProperty(this.f20485c, this.f20486d, this.f20487e);
    }
}

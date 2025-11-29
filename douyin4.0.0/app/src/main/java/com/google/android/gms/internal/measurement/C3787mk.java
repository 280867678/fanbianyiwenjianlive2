package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mk */
/* loaded from: classes.dex */
public final class C3787mk extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ String f22511c;

    /* renamed from: d */
    private final /* synthetic */ String f22512d;

    /* renamed from: e */
    private final /* synthetic */ Bundle f22513e;

    /* renamed from: f */
    private final /* synthetic */ C3781mi f22514f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3787mk(C3781mi miVar, String str, String str2, Bundle bundle) {
        super(miVar);
        this.f22514f = miVar;
        this.f22511c = str;
        this.f22512d = str2;
        this.f22513e = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22514f.f22503r;
        kzVar.clearConditionalUserProperty(this.f22511c, this.f22512d, this.f22513e);
    }
}

package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.j */
/* loaded from: classes.dex */
public final class C3691j extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ long f22378c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22379d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3691j(C3781mi miVar, long j) {
        super(miVar);
        this.f22379d = miVar;
        this.f22378c = j;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22379d.f22503r;
        kzVar.setSessionTimeoutDuration(this.f22378c);
    }
}

package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.j */
/* loaded from: classes.dex */
public final class C3328j extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ long f20352c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f20353d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3328j(C3418mi miVar, long j) {
        super(miVar);
        this.f20353d = miVar;
        this.f20352c = j;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20353d.f20477r;
        kzVar.setSessionTimeoutDuration(this.f20352c);
    }
}

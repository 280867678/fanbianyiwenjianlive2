package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.c */
/* loaded from: classes.dex */
public final class C3490c extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ String f22044c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22045d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3490c(C3781mi miVar, String str) {
        super(miVar);
        this.f22045d = miVar;
        this.f22044c = str;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22045d.f22503r;
        kzVar.setUserId(this.f22044c, this.f22504a);
    }
}

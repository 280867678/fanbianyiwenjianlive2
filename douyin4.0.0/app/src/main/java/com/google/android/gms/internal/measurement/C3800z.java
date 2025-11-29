package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.z */
/* loaded from: classes.dex */
public final class C3800z extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ boolean f22549c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22550d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3800z(C3781mi miVar, boolean z) {
        super(miVar);
        this.f22550d = miVar;
        this.f22549c = z;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22550d.f22503r;
        kzVar.setDataCollectionEnabled(this.f22549c);
    }
}

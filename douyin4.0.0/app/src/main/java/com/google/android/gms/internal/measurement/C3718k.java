package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;
import com.google.android.gms.measurement.internal.AbstractC4013gc;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.k */
/* loaded from: classes.dex */
public final class C3718k extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ AbstractC4013gc f22408c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22409d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3718k(C3781mi miVar, AbstractC4013gc gcVar) {
        super(miVar);
        this.f22409d = miVar;
        this.f22408c = gcVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22409d.f22503r;
        kzVar.setEventInterceptor(new C3781mi.BinderC3784c(this.f22408c));
    }
}

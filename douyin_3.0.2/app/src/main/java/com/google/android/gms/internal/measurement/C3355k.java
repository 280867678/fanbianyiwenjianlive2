package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;
import com.google.android.gms.measurement.internal.AbstractC3650gc;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.k */
/* loaded from: classes.dex */
public final class C3355k extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ AbstractC3650gc f20382c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f20383d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3355k(C3418mi miVar, AbstractC3650gc gcVar) {
        super(miVar);
        this.f20383d = miVar;
        this.f20382c = gcVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20383d.f20477r;
        kzVar.setEventInterceptor(new C3418mi.BinderC3421c(this.f20382c));
    }
}

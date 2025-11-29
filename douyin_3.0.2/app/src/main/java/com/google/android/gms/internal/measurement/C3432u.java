package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.u */
/* loaded from: classes.dex */
public final class C3432u extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ BinderC3325ix f20511c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f20512d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3432u(C3418mi miVar, BinderC3325ix ixVar) {
        super(miVar);
        this.f20512d = miVar;
        this.f20511c = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20512d.f20477r;
        kzVar.getAppInstanceId(this.f20511c);
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: b */
    protected final void mo17245b() {
        this.f20511c.mo17309a((Bundle) null);
    }
}

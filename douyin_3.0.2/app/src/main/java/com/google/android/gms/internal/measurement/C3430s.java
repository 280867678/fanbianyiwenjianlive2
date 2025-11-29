package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.s */
/* loaded from: classes.dex */
public final class C3430s extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ Bundle f20502c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3325ix f20503d;

    /* renamed from: e */
    private final /* synthetic */ C3418mi f20504e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430s(C3418mi miVar, Bundle bundle, BinderC3325ix ixVar) {
        super(miVar);
        this.f20504e = miVar;
        this.f20502c = bundle;
        this.f20503d = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20504e.f20477r;
        kzVar.performAction(this.f20502c, this.f20503d, this.f20478a);
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: b */
    protected final void mo17245b() {
        this.f20503d.mo17309a((Bundle) null);
    }
}

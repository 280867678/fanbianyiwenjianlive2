package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.v */
/* loaded from: classes.dex */
public final class C3433v extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ String f20513c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3325ix f20514d;

    /* renamed from: e */
    private final /* synthetic */ C3418mi f20515e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3433v(C3418mi miVar, String str, BinderC3325ix ixVar) {
        super(miVar);
        this.f20515e = miVar;
        this.f20513c = str;
        this.f20514d = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20515e.f20477r;
        kzVar.getMaxUserProperties(this.f20513c, this.f20514d);
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: b */
    protected final void mo17245b() {
        this.f20514d.mo17309a((Bundle) null);
    }
}

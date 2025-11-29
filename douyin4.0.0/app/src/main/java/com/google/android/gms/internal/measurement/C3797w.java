package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.w */
/* loaded from: classes.dex */
public final class C3797w extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ BinderC3688ix f22542c;

    /* renamed from: d */
    private final /* synthetic */ int f22543d;

    /* renamed from: e */
    private final /* synthetic */ C3781mi f22544e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3797w(C3781mi miVar, BinderC3688ix ixVar, int i) {
        super(miVar);
        this.f22544e = miVar;
        this.f22542c = ixVar;
        this.f22543d = i;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22544e.f22503r;
        kzVar.getTestFlag(this.f22542c, this.f22543d);
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: b */
    protected final void mo19830b() {
        this.f22542c.mo19894a((Bundle) null);
    }
}

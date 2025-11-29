package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.o */
/* loaded from: classes.dex */
public final class C3789o extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ BinderC3688ix f22517c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22518d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3789o(C3781mi miVar, BinderC3688ix ixVar) {
        super(miVar);
        this.f22518d = miVar;
        this.f22517c = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22518d.f22503r;
        kzVar.getCurrentScreenName(this.f22517c);
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: b */
    protected final void mo19830b() {
        this.f22517c.mo19894a((Bundle) null);
    }
}

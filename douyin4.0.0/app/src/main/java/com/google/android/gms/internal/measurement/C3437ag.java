package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC3356f;
import com.google.android.gms.internal.measurement.C3781mi;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ag */
/* loaded from: classes.dex */
final class C3437ag extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ Activity f21958c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi.C3785d f21959d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3437ag(C3781mi.C3785d dVar, Activity activity) {
        super(C3781mi.this);
        this.f21959d = dVar;
        this.f21958c = activity;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = C3781mi.this.f22503r;
        kzVar.onActivityStarted(BinderC3356f.m20922a(this.f21958c), this.f22505b);
    }
}

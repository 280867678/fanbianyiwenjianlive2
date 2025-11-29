package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC3356f;
import com.google.android.gms.internal.measurement.C3781mi;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ak */
/* loaded from: classes.dex */
final class C3441ak extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ Activity f21966c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3688ix f21967d;

    /* renamed from: e */
    private final /* synthetic */ C3781mi.C3785d f21968e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3441ak(C3781mi.C3785d dVar, Activity activity, BinderC3688ix ixVar) {
        super(C3781mi.this);
        this.f21968e = dVar;
        this.f21966c = activity;
        this.f21967d = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = C3781mi.this.f22503r;
        kzVar.onActivitySaveInstanceState(BinderC3356f.m20922a(this.f21966c), this.f21967d, this.f22505b);
    }
}

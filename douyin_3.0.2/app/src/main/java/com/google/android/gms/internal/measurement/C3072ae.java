package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC2993f;
import com.google.android.gms.internal.measurement.C3418mi;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ae */
/* loaded from: classes.dex */
final class C3072ae extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ Activity f19927c;

    /* renamed from: d */
    private final /* synthetic */ Bundle f19928d;

    /* renamed from: e */
    private final /* synthetic */ C3418mi.C3422d f19929e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3072ae(C3418mi.C3422d dVar, Activity activity, Bundle bundle) {
        super(C3418mi.this);
        this.f19929e = dVar;
        this.f19927c = activity;
        this.f19928d = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = C3418mi.this.f20477r;
        kzVar.onActivityCreated(BinderC2993f.m18337a(this.f19927c), this.f19928d, this.f20479b);
    }
}

package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC2993f;
import com.google.android.gms.internal.measurement.C3418mi;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ak */
/* loaded from: classes.dex */
final class C3078ak extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ Activity f19940c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3325ix f19941d;

    /* renamed from: e */
    private final /* synthetic */ C3418mi.C3422d f19942e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3078ak(C3418mi.C3422d dVar, Activity activity, BinderC3325ix ixVar) {
        super(C3418mi.this);
        this.f19942e = dVar;
        this.f19940c = activity;
        this.f19941d = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = C3418mi.this.f20477r;
        kzVar.onActivitySaveInstanceState(BinderC2993f.m18337a(this.f19940c), this.f19941d, this.f20479b);
    }
}

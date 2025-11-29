package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC3356f;
import com.google.android.gms.internal.measurement.C3781mi;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ai */
/* loaded from: classes.dex */
final class C3439ai extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ Activity f21962c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi.C3785d f21963d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3439ai(C3781mi.C3785d dVar, Activity activity) {
        super(C3781mi.this);
        this.f21963d = dVar;
        this.f21962c = activity;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = C3781mi.this.f22503r;
        kzVar.onActivityPaused(BinderC3356f.m20922a(this.f21962c), this.f22505b);
    }
}

package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.d */
/* loaded from: classes.dex */
public final class C3518d extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ String f22074c;

    /* renamed from: d */
    private final /* synthetic */ String f22075d;

    /* renamed from: e */
    private final /* synthetic */ BinderC3688ix f22076e;

    /* renamed from: f */
    private final /* synthetic */ C3781mi f22077f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3518d(C3781mi miVar, String str, String str2, BinderC3688ix ixVar) {
        super(miVar);
        this.f22077f = miVar;
        this.f22074c = str;
        this.f22075d = str2;
        this.f22076e = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22077f.f22503r;
        kzVar.getConditionalUserProperties(this.f22074c, this.f22075d, this.f22076e);
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: b */
    protected final void mo19830b() {
        this.f22076e.mo19894a((Bundle) null);
    }
}

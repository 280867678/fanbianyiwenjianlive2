package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.v */
/* loaded from: classes.dex */
public final class C3796v extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ String f22539c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3688ix f22540d;

    /* renamed from: e */
    private final /* synthetic */ C3781mi f22541e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3796v(C3781mi miVar, String str, BinderC3688ix ixVar) {
        super(miVar);
        this.f22541e = miVar;
        this.f22539c = str;
        this.f22540d = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22541e.f22503r;
        kzVar.getMaxUserProperties(this.f22539c, this.f22540d);
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: b */
    protected final void mo19830b() {
        this.f22540d.mo19894a((Bundle) null);
    }
}

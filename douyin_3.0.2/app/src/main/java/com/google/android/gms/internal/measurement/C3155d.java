package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.d */
/* loaded from: classes.dex */
public final class C3155d extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ String f20048c;

    /* renamed from: d */
    private final /* synthetic */ String f20049d;

    /* renamed from: e */
    private final /* synthetic */ BinderC3325ix f20050e;

    /* renamed from: f */
    private final /* synthetic */ C3418mi f20051f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155d(C3418mi miVar, String str, String str2, BinderC3325ix ixVar) {
        super(miVar);
        this.f20051f = miVar;
        this.f20048c = str;
        this.f20049d = str2;
        this.f20050e = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20051f.f20477r;
        kzVar.getConditionalUserProperties(this.f20048c, this.f20049d, this.f20050e);
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: b */
    protected final void mo17245b() {
        this.f20050e.mo17309a((Bundle) null);
    }
}

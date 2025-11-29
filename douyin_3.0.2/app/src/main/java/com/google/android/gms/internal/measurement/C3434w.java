package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.w */
/* loaded from: classes.dex */
public final class C3434w extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ BinderC3325ix f20516c;

    /* renamed from: d */
    private final /* synthetic */ int f20517d;

    /* renamed from: e */
    private final /* synthetic */ C3418mi f20518e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3434w(C3418mi miVar, BinderC3325ix ixVar, int i) {
        super(miVar);
        this.f20518e = miVar;
        this.f20516c = ixVar;
        this.f20517d = i;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20518e.f20477r;
        kzVar.getTestFlag(this.f20516c, this.f20517d);
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: b */
    protected final void mo17245b() {
        this.f20516c.mo17309a((Bundle) null);
    }
}

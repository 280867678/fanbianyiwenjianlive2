package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.q */
/* loaded from: classes.dex */
public final class C3428q extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ String f20495c;

    /* renamed from: d */
    private final /* synthetic */ String f20496d;

    /* renamed from: e */
    private final /* synthetic */ boolean f20497e;

    /* renamed from: f */
    private final /* synthetic */ BinderC3325ix f20498f;

    /* renamed from: g */
    private final /* synthetic */ C3418mi f20499g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3428q(C3418mi miVar, String str, String str2, boolean z, BinderC3325ix ixVar) {
        super(miVar);
        this.f20499g = miVar;
        this.f20495c = str;
        this.f20496d = str2;
        this.f20497e = z;
        this.f20498f = ixVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20499g.f20477r;
        kzVar.getUserProperties(this.f20495c, this.f20496d, this.f20497e, this.f20498f);
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: b */
    protected final void mo17245b() {
        this.f20498f.mo17309a((Bundle) null);
    }
}

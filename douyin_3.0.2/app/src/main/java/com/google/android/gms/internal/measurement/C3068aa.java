package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC2993f;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.aa */
/* loaded from: classes.dex */
public final class C3068aa extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ String f19912c;

    /* renamed from: d */
    private final /* synthetic */ String f19913d;

    /* renamed from: e */
    private final /* synthetic */ Object f19914e;

    /* renamed from: f */
    private final /* synthetic */ boolean f19915f;

    /* renamed from: g */
    private final /* synthetic */ C3418mi f19916g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3068aa(C3418mi miVar, String str, String str2, Object obj, boolean z) {
        super(miVar);
        this.f19916g = miVar;
        this.f19912c = str;
        this.f19913d = str2;
        this.f19914e = obj;
        this.f19915f = z;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f19916g.f20477r;
        kzVar.setUserProperty(this.f19912c, this.f19913d, BinderC2993f.m18337a(this.f19914e), this.f19915f, this.f20478a);
    }
}

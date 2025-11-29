package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC2993f;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.f */
/* loaded from: classes.dex */
public final class C3216f extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ Activity f20148c;

    /* renamed from: d */
    private final /* synthetic */ String f20149d;

    /* renamed from: e */
    private final /* synthetic */ String f20150e;

    /* renamed from: f */
    private final /* synthetic */ C3418mi f20151f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3216f(C3418mi miVar, Activity activity, String str, String str2) {
        super(miVar);
        this.f20151f = miVar;
        this.f20148c = activity;
        this.f20149d = str;
        this.f20150e = str2;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20151f.f20477r;
        kzVar.setCurrentScreen(BinderC2993f.m18337a(this.f20148c), this.f20149d, this.f20150e, this.f20478a);
    }
}

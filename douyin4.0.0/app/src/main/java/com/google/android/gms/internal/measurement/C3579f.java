package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC3356f;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.f */
/* loaded from: classes.dex */
public final class C3579f extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ Activity f22174c;

    /* renamed from: d */
    private final /* synthetic */ String f22175d;

    /* renamed from: e */
    private final /* synthetic */ String f22176e;

    /* renamed from: f */
    private final /* synthetic */ C3781mi f22177f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3579f(C3781mi miVar, Activity activity, String str, String str2) {
        super(miVar);
        this.f22177f = miVar;
        this.f22174c = activity;
        this.f22175d = str;
        this.f22176e = str2;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22177f.f22503r;
        kzVar.setCurrentScreen(BinderC3356f.m20922a(this.f22174c), this.f22175d, this.f22176e, this.f22504a);
    }
}

package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzam extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ Activity f20211e;

    /* renamed from: f */
    public final /* synthetic */ String f20212f;

    /* renamed from: g */
    public final /* synthetic */ String f20213g;

    /* renamed from: h */
    public final /* synthetic */ zzag f20214h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzam(zzag zzagVar, Activity activity, String str, String str2) {
        super(zzagVar);
        this.f20214h = zzagVar;
        this.f20211e = activity;
        this.f20212f = str;
        this.f20213g = str2;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20214h.f20188l;
        zzvVar.setCurrentScreen(ObjectWrapper.m24693a(this.f20211e), this.f20212f, this.f20213g, this.f20190a);
    }
}

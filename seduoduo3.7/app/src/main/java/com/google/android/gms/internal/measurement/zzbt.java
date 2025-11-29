package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbt extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ Activity f20298e;

    /* renamed from: f */
    public final /* synthetic */ zzag.zzc f20299f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbt(zzag.zzc zzcVar, Activity activity) {
        super(zzag.this);
        this.f20299f = zzcVar;
        this.f20298e = activity;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = zzag.this.f20188l;
        zzvVar.onActivityStopped(ObjectWrapper.m24693a(this.f20298e), this.f20191b);
    }
}

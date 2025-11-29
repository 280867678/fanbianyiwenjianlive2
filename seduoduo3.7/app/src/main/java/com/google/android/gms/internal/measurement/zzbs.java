package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbs extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ Activity f20295e;

    /* renamed from: f */
    public final /* synthetic */ zzt f20296f;

    /* renamed from: g */
    public final /* synthetic */ zzag.zzc f20297g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbs(zzag.zzc zzcVar, Activity activity, zzt zztVar) {
        super(zzag.this);
        this.f20297g = zzcVar;
        this.f20295e = activity;
        this.f20296f = zztVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = zzag.this.f20188l;
        zzvVar.onActivitySaveInstanceState(ObjectWrapper.m24693a(this.f20295e), this.f20296f, this.f20191b);
    }
}

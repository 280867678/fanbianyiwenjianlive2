package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzba extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ String f20240e;

    /* renamed from: f */
    public final /* synthetic */ String f20241f;

    /* renamed from: g */
    public final /* synthetic */ boolean f20242g;

    /* renamed from: h */
    public final /* synthetic */ zzt f20243h;

    /* renamed from: i */
    public final /* synthetic */ zzag f20244i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzba(zzag zzagVar, String str, String str2, boolean z, zzt zztVar) {
        super(zzagVar);
        this.f20244i = zzagVar;
        this.f20240e = str;
        this.f20241f = str2;
        this.f20242g = z;
        this.f20243h = zztVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20244i.f20188l;
        zzvVar.getUserProperties(this.f20240e, this.f20241f, this.f20242g, this.f20243h);
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: b */
    public final void mo24571b() {
        this.f20243h.mo22864a((Bundle) null);
    }
}

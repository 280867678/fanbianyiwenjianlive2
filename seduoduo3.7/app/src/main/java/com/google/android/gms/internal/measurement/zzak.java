package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzak extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ String f20203e;

    /* renamed from: f */
    public final /* synthetic */ String f20204f;

    /* renamed from: g */
    public final /* synthetic */ zzt f20205g;

    /* renamed from: h */
    public final /* synthetic */ zzag f20206h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzak(zzag zzagVar, String str, String str2, zzt zztVar) {
        super(zzagVar);
        this.f20206h = zzagVar;
        this.f20203e = str;
        this.f20204f = str2;
        this.f20205g = zztVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20206h.f20188l;
        zzvVar.getConditionalUserProperties(this.f20203e, this.f20204f, this.f20205g);
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: b */
    public final void mo24571b() {
        this.f20205g.mo22864a((Bundle) null);
    }
}

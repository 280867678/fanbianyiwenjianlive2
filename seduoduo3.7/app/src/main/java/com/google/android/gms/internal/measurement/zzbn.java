package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbn extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ Long f20279e;

    /* renamed from: f */
    public final /* synthetic */ String f20280f;

    /* renamed from: g */
    public final /* synthetic */ String f20281g;

    /* renamed from: h */
    public final /* synthetic */ Bundle f20282h;

    /* renamed from: i */
    public final /* synthetic */ boolean f20283i;

    /* renamed from: j */
    public final /* synthetic */ boolean f20284j;

    /* renamed from: k */
    public final /* synthetic */ zzag f20285k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzag zzagVar, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(zzagVar);
        this.f20285k = zzagVar;
        this.f20279e = l;
        this.f20280f = str;
        this.f20281g = str2;
        this.f20282h = bundle;
        this.f20283i = z;
        this.f20284j = z2;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        Long l = this.f20279e;
        long longValue = l == null ? this.f20190a : l.longValue();
        zzvVar = this.f20285k.f20188l;
        zzvVar.logEvent(this.f20280f, this.f20281g, this.f20282h, this.f20283i, this.f20284j, longValue);
    }
}

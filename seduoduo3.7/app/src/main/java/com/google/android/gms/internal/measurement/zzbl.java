package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzag;
import com.google.android.gms.measurement.internal.zzhc;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbl extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ zzhc f20272e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20273f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbl(zzag zzagVar, zzhc zzhcVar) {
        super(zzagVar);
        this.f20273f = zzagVar;
        this.f20272e = zzhcVar;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x000b */
    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo24570a() throws android.os.RemoteException {
        /*
            r4 = this;
            r0 = 0
        L1:
            com.google.android.gms.internal.measurement.zzag r1 = r4.f20273f
            java.util.List r1 = com.google.android.gms.internal.measurement.zzag.m24589d(r1)
            int r1 = r1.size()
            if (r0 >= r1) goto L32
            com.google.android.gms.measurement.internal.zzhc r1 = r4.f20272e
            com.google.android.gms.internal.measurement.zzag r2 = r4.f20273f
            java.util.List r2 = com.google.android.gms.internal.measurement.zzag.m24589d(r2)
            java.lang.Object r2 = r2.get(r0)
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.first
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L2f
            com.google.android.gms.internal.measurement.zzag r0 = r4.f20273f
            java.lang.String r0 = com.google.android.gms.internal.measurement.zzag.m24599b(r0)
            java.lang.String r1 = "OnEventListener already registered."
            android.util.Log.w(r0, r1)
            return
        L2f:
            int r0 = r0 + 1
            goto L1
        L32:
            com.google.android.gms.internal.measurement.zzag$zzd r0 = new com.google.android.gms.internal.measurement.zzag$zzd
            com.google.android.gms.measurement.internal.zzhc r1 = r4.f20272e
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.zzag r1 = r4.f20273f
            java.util.List r1 = com.google.android.gms.internal.measurement.zzag.m24589d(r1)
            android.util.Pair r2 = new android.util.Pair
            com.google.android.gms.measurement.internal.zzhc r3 = r4.f20272e
            r2.<init>(r3, r0)
            r1.add(r2)
            com.google.android.gms.internal.measurement.zzag r1 = r4.f20273f
            com.google.android.gms.internal.measurement.zzv r1 = com.google.android.gms.internal.measurement.zzag.m24593c(r1)
            r1.registerOnMeasurementEventListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzbl.mo24570a():void");
    }
}

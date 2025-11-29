package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzafn {
    public final int zza;
    public final long zzb;

    public zzafn(int i, long j) {
        this.zza = i;
        this.zzb = j;
    }

    public static zzafn zza(zzwq zzwqVar, zzfd zzfdVar) throws IOException {
        ((zzwk) zzwqVar).zzm(zzfdVar.zzH(), 0, 8, false);
        zzfdVar.zzF(0);
        return new zzafn(zzfdVar.zze(), zzfdVar.zzq());
    }
}

package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzwe {
    public static final zzwe zza = new zzwe(-3, C1080C.TIME_UNSET, -1);
    public final int zzb;
    public final long zzc;
    public final long zzd;

    public zzwe(int i, long j, long j2) {
        this.zzb = i;
        this.zzc = j;
        this.zzd = j2;
    }

    public static zzwe zzd(long j, long j2) {
        return new zzwe(-1, j, j2);
    }

    public static zzwe zze(long j) {
        return new zzwe(0, C1080C.TIME_UNSET, j);
    }

    public static zzwe zzf(long j, long j2) {
        return new zzwe(-2, j, j2);
    }
}

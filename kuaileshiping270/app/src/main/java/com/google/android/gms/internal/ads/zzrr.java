package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzrr extends zzcd {
    public static final Object zzc = new Object();
    public static final zzaz zzd;
    public final long zze;
    public final long zzf;
    public final boolean zzg;
    @Nullable
    public final zzaz zzh;
    @Nullable
    public final zzas zzi;

    static {
        zzaf zzafVar = new zzaf();
        zzafVar.zza("SinglePeriodTimeline");
        zzafVar.zzb(Uri.EMPTY);
        zzd = zzafVar.zzc();
    }

    public zzrr(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, @Nullable Object obj, zzaz zzazVar, @Nullable zzas zzasVar) {
        this.zze = j4;
        this.zzf = j5;
        this.zzg = z;
        this.zzh = zzazVar;
        this.zzi = zzasVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcd
    public final int zza(Object obj) {
        return zzc.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcd
    public final int zzb() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzcd
    public final int zzc() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzcd
    public final zzca zzd(int i, zzca zzcaVar, boolean z) {
        zzdy.zza(i, 0, 1);
        zzcaVar.zzj(null, z ? zzc : null, 0, this.zze, 0L, zzd.zza, false);
        return zzcaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcd
    public final zzcc zze(int i, zzcc zzccVar, long j) {
        zzdy.zza(i, 0, 1);
        zzccVar.zza(zzcc.zza, this.zzh, null, C1080C.TIME_UNSET, C1080C.TIME_UNSET, C1080C.TIME_UNSET, this.zzg, false, this.zzi, 0L, this.zzf, 0, 0, 0L);
        return zzccVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcd
    public final Object zzf(int i) {
        zzdy.zza(i, 0, 1);
        return zzc;
    }
}

package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class zzbl extends Exception {
    public static final zzj<zzbl> zza = zzbk.zza;
    public final int zzb;
    public final long zzc;

    public zzbl(@Nullable String str, @Nullable Throwable th, int i, long j) {
        super(str, th);
        this.zzb = i;
        this.zzc = j;
    }
}

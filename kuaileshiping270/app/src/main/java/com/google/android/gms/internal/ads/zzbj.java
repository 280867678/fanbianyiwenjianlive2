package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes6.dex */
public class zzbj extends IOException {
    public final boolean zza;
    public final int zzb;

    public zzbj(@Nullable String str, @Nullable Throwable th, boolean z, int i) {
        super(str, th);
        this.zza = z;
        this.zzb = i;
    }

    public static zzbj zza(@Nullable String str, @Nullable Throwable th) {
        return new zzbj(str, th, true, 1);
    }

    public static zzbj zzb(@Nullable String str, @Nullable Throwable th) {
        return new zzbj(str, th, true, 0);
    }

    public static zzbj zzc(@Nullable String str) {
        return new zzbj(str, null, false, 1);
    }
}

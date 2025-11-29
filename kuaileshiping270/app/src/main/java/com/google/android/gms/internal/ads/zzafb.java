package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzafb {
    public final int zza;
    @Nullable
    public final String zzb;
    public final List<zzafa> zzc;
    public final byte[] zzd;

    public zzafb(int i, @Nullable String str, @Nullable List<zzafa> list, byte[] bArr) {
        this.zza = i;
        this.zzb = str;
        this.zzc = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.zzd = bArr;
    }
}

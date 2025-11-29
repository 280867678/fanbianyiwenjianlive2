package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
/* loaded from: classes6.dex */
public final class zzbfe {
    public Bundle zza = new Bundle();
    public List<String> zzb = new ArrayList();
    public boolean zzc = false;
    public int zzd = -1;
    public final Bundle zze = new Bundle();
    public final Bundle zzf = new Bundle();
    public final List<String> zzg = new ArrayList();
    public int zzh = -1;
    public String zzi = null;
    public final List<String> zzj = new ArrayList();
    public int zzk = 60000;

    public final zzbfd zza() {
        return new zzbfd(8, -1L, this.zza, -1, this.zzb, this.zzc, this.zzd, false, null, null, null, null, this.zze, this.zzf, this.zzg, null, null, false, null, this.zzh, this.zzi, this.zzj, this.zzk, null);
    }

    public final zzbfe zzb(Bundle bundle) {
        this.zza = bundle;
        return this;
    }

    public final zzbfe zzc(int i) {
        this.zzk = i;
        return this;
    }

    public final zzbfe zzd(boolean z) {
        this.zzc = z;
        return this;
    }

    public final zzbfe zze(List<String> list) {
        this.zzb = list;
        return this;
    }

    public final zzbfe zzf(String str) {
        this.zzi = str;
        return this;
    }

    public final zzbfe zzg(int i) {
        this.zzd = i;
        return this;
    }

    public final zzbfe zzh(int i) {
        this.zzh = i;
        return this;
    }
}

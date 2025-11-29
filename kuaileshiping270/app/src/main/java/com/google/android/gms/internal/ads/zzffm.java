package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class zzffm {
    public final int zzb;
    public final int zzc;
    public final LinkedList<zzffw<?, ?>> zza = new LinkedList<>();
    public final zzfgl zzd = new zzfgl();

    public zzffm(int i, int i2) {
        this.zzb = i;
        this.zzc = i2;
    }

    private final void zzi() {
        while (!this.zza.isEmpty() && zzt.zzA().currentTimeMillis() - this.zza.getFirst().zzd >= this.zzc) {
            this.zzd.zzg();
            this.zza.remove();
        }
    }

    public final int zza() {
        return this.zzd.zza();
    }

    public final int zzb() {
        zzi();
        return this.zza.size();
    }

    public final long zzc() {
        return this.zzd.zzb();
    }

    public final long zzd() {
        return this.zzd.zzc();
    }

    public final zzffw<?, ?> zze() {
        this.zzd.zzf();
        zzi();
        if (this.zza.isEmpty()) {
            return null;
        }
        zzffw<?, ?> remove = this.zza.remove();
        if (remove != null) {
            this.zzd.zzh();
        }
        return remove;
    }

    public final zzfgk zzf() {
        return this.zzd.zzd();
    }

    public final String zzg() {
        return this.zzd.zze();
    }

    public final boolean zzh(zzffw<?, ?> zzffwVar) {
        this.zzd.zzf();
        zzi();
        if (this.zza.size() == this.zzb) {
            return false;
        }
        this.zza.add(zzffwVar);
        return true;
    }
}

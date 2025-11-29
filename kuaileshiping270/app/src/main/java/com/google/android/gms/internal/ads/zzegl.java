package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzegl {
    public int zza = 0;
    public long zzb = 0;
    public long zzc = 0;
    public long zzd = 0;
    public final Object zze = new Object();
    public final Object zzf = new Object();
    public final Object zzg = new Object();
    public final Object zzh = new Object();

    public final int zza() {
        int i;
        synchronized (this.zze) {
            i = this.zza;
        }
        return i;
    }

    public final synchronized long zzb() {
        long j;
        synchronized (this.zzh) {
            j = this.zzd;
        }
        return j;
    }

    public final synchronized long zzc() {
        long j;
        synchronized (this.zzg) {
            j = this.zzc;
        }
        return j;
    }

    public final long zzd() {
        long j;
        synchronized (this.zzf) {
            j = this.zzb;
        }
        return j;
    }

    public final synchronized void zze(long j) {
        synchronized (this.zzh) {
            this.zzd = j;
        }
    }

    public final synchronized void zzf(long j) {
        synchronized (this.zzg) {
            this.zzc = j;
        }
    }

    public final void zzg(int i) {
        synchronized (this.zze) {
            this.zza = i;
        }
    }

    public final void zzh(long j) {
        synchronized (this.zzf) {
            this.zzb = j;
        }
    }
}

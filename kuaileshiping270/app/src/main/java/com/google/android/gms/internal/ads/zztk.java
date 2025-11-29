package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zztk {
    public int zzb;
    public int zzc;
    public int zzd = 0;
    public zzsx[] zze = new zzsx[100];
    public final zzsx[] zza = new zzsx[1];

    public zztk(boolean z, int i) {
    }

    public final synchronized int zza() {
        return this.zzc * 65536;
    }

    public final synchronized zzsx zzb() {
        zzsx zzsxVar;
        this.zzc++;
        int i = this.zzd;
        if (i > 0) {
            zzsx[] zzsxVarArr = this.zze;
            int i2 = i - 1;
            this.zzd = i2;
            zzsxVar = zzsxVarArr[i2];
            if (zzsxVar != null) {
                zzsxVarArr[i2] = null;
            } else {
                throw null;
            }
        } else {
            zzsxVar = new zzsx(new byte[65536], 0);
        }
        return zzsxVar;
    }

    public final synchronized void zzc(zzsx zzsxVar) {
        zzsx[] zzsxVarArr = this.zza;
        zzsxVarArr[0] = zzsxVar;
        zzd(zzsxVarArr);
    }

    public final synchronized void zzd(zzsx[] zzsxVarArr) {
        int length = this.zzd + zzsxVarArr.length;
        zzsx[] zzsxVarArr2 = this.zze;
        int length2 = zzsxVarArr2.length;
        if (length >= length2) {
            this.zze = (zzsx[]) Arrays.copyOf(zzsxVarArr2, Math.max(length2 + length2, length));
        }
        for (zzsx zzsxVar : zzsxVarArr) {
            zzsx[] zzsxVarArr3 = this.zze;
            int i = this.zzd;
            this.zzd = i + 1;
            zzsxVarArr3[i] = zzsxVar;
        }
        this.zzc -= zzsxVarArr.length;
        notifyAll();
    }

    public final synchronized void zze() {
        zzf(0);
    }

    public final synchronized void zzf(int i) {
        int i2 = this.zzb;
        this.zzb = i;
        if (i < i2) {
            zzg();
        }
    }

    public final synchronized void zzg() {
        int max = Math.max(0, zzfn.zze(this.zzb, 65536) - this.zzc);
        int i = this.zzd;
        if (max < i) {
            Arrays.fill(this.zze, max, i, (Object) null);
            this.zzd = max;
        }
    }
}

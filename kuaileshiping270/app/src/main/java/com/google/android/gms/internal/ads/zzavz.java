package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzavz {
    public int zzb;
    public int zzc;
    public int zzd = 0;
    public zzavt[] zze = new zzavt[100];
    public final zzavt[] zza = new zzavt[1];

    public zzavz(boolean z, int i) {
    }

    public final synchronized int zza() {
        return this.zzc * 65536;
    }

    public final synchronized zzavt zzb() {
        zzavt zzavtVar;
        this.zzc++;
        int i = this.zzd;
        if (i > 0) {
            zzavt[] zzavtVarArr = this.zze;
            int i2 = i - 1;
            this.zzd = i2;
            zzavtVar = zzavtVarArr[i2];
            zzavtVarArr[i2] = null;
        } else {
            zzavtVar = new zzavt(new byte[65536], 0);
        }
        return zzavtVar;
    }

    public final synchronized void zzc(zzavt zzavtVar) {
        zzavt[] zzavtVarArr = this.zza;
        zzavtVarArr[0] = zzavtVar;
        zzd(zzavtVarArr);
    }

    public final synchronized void zzd(zzavt[] zzavtVarArr) {
        int length = this.zzd + zzavtVarArr.length;
        zzavt[] zzavtVarArr2 = this.zze;
        int length2 = zzavtVarArr2.length;
        if (length >= length2) {
            this.zze = (zzavt[]) Arrays.copyOf(zzavtVarArr2, Math.max(length2 + length2, length));
        }
        for (zzavt zzavtVar : zzavtVarArr) {
            byte[] bArr = zzavtVar.zza;
            zzavt[] zzavtVarArr3 = this.zze;
            int i = this.zzd;
            this.zzd = i + 1;
            zzavtVarArr3[i] = zzavtVar;
        }
        this.zzc -= zzavtVarArr.length;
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
        int max = Math.max(0, zzaxb.zzd(this.zzb, 65536) - this.zzc);
        int i = this.zzd;
        if (max < i) {
            Arrays.fill(this.zze, max, i, (Object) null);
            this.zzd = max;
        }
    }
}

package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzadz {
    public final zzxt zza;
    public final zzfe zzd;
    public final byte[] zze;
    public int zzf;
    public long zzg;
    public long zzh;
    public long zzl;
    public long zzm;
    public boolean zzn;
    public final SparseArray<zzet> zzb = new SparseArray<>();
    public final SparseArray<zzes> zzc = new SparseArray<>();
    public final zzady zzi = new zzady(null);
    public final zzady zzj = new zzady(null);
    public boolean zzk = false;

    public zzadz(zzxt zzxtVar, boolean z, boolean z2) {
        this.zza = zzxtVar;
        byte[] bArr = new byte[128];
        this.zze = bArr;
        this.zzd = new zzfe(bArr, 0, 0);
    }

    public final void zza(zzes zzesVar) {
        this.zzc.append(zzesVar.zza, zzesVar);
    }

    public final void zzb(zzet zzetVar) {
        this.zzb.append(zzetVar.zzd, zzetVar);
    }

    public final void zzc() {
        this.zzk = false;
    }

    public final void zzd(long j, int i, long j2) {
        this.zzf = i;
        this.zzh = j2;
        this.zzg = j;
    }

    public final boolean zze(long j, int i, boolean z, boolean z2) {
        boolean z3 = false;
        if (this.zzf == 9) {
            if (z && this.zzk) {
                long j2 = this.zzg;
                int i2 = i + ((int) (j - j2));
                long j3 = this.zzm;
                if (j3 != C1080C.TIME_UNSET) {
                    boolean z4 = this.zzn;
                    long j4 = this.zzl;
                    this.zza.zzs(j3, z4 ? 1 : 0, (int) (j2 - j4), i2, null);
                }
            }
            this.zzl = this.zzg;
            this.zzm = this.zzh;
            this.zzn = false;
            this.zzk = true;
        }
        boolean z5 = this.zzn;
        int i3 = this.zzf;
        if (i3 == 5 || (z2 && i3 == 1)) {
            z3 = true;
        }
        boolean z6 = z5 | z3;
        this.zzn = z6;
        return z6;
    }
}

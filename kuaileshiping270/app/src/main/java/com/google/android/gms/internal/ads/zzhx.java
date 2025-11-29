package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzhx {
    public final zzca zza = new zzca();
    public final zzcc zzb = new zzcc();
    @Nullable
    public final zzlb zzc;
    public final Handler zzd;
    public long zze;
    public int zzf;
    public boolean zzg;
    @Nullable
    public zzhu zzh;
    @Nullable
    public zzhu zzi;
    @Nullable
    public zzhu zzj;
    public int zzk;
    @Nullable
    public Object zzl;
    public long zzm;

    public zzhx(@Nullable zzlb zzlbVar, Handler handler) {
        this.zzc = zzlbVar;
        this.zzd = handler;
    }

    private final boolean zzA(zzcd zzcdVar, zzpz zzpzVar) {
        if (!zzC(zzpzVar)) {
            return false;
        }
        return zzcdVar.zze(zzcdVar.zzn(zzpzVar.zza, this.zza).zzd, this.zzb, 0L).zzp == zzcdVar.zza(zzpzVar.zza);
    }

    private final boolean zzB(zzcd zzcdVar) {
        zzhu zzhuVar = this.zzh;
        if (zzhuVar == null) {
            return true;
        }
        int zza = zzcdVar.zza(zzhuVar.zzb);
        while (true) {
            zza = zzcdVar.zzi(zza, this.zza, this.zzb, this.zzf, this.zzg);
            while (zzhuVar.zzh() != null && !zzhuVar.zzf.zzg) {
                zzhuVar = zzhuVar.zzh();
            }
            zzhu zzh = zzhuVar.zzh();
            if (zza == -1 || zzh == null || zzcdVar.zza(zzh.zzb) != zza) {
                break;
            }
            zzhuVar = zzh;
        }
        boolean zzm = zzm(zzhuVar);
        zzhuVar.zzf = zzg(zzcdVar, zzhuVar.zzf);
        return !zzm;
    }

    public static final boolean zzC(zzpz zzpzVar) {
        return !zzpzVar.zzb() && zzpzVar.zze == -1;
    }

    private final long zzs(zzcd zzcdVar, Object obj, int i) {
        zzcdVar.zzn(obj, this.zza);
        this.zza.zzg(i);
        this.zza.zzi(i);
        return 0L;
    }

    @Nullable
    private final zzhv zzt(zzcd zzcdVar, zzhu zzhuVar, long j) {
        long j2;
        zzhv zzhvVar = zzhuVar.zzf;
        long zze = (zzhuVar.zze() + zzhvVar.zze) - j;
        if (zzhvVar.zzg) {
            long j3 = 0;
            int zzi = zzcdVar.zzi(zzcdVar.zza(zzhvVar.zza.zza), this.zza, this.zzb, this.zzf, this.zzg);
            if (zzi == -1) {
                return null;
            }
            int i = zzcdVar.zzd(zzi, this.zza, true).zzd;
            Object obj = this.zza.zzc;
            long j4 = zzhvVar.zza.zzd;
            if (zzcdVar.zze(i, this.zzb, 0L).zzo == zzi) {
                Pair<Object, Long> zzm = zzcdVar.zzm(this.zzb, this.zza, i, C1080C.TIME_UNSET, Math.max(0L, zze));
                if (zzm == null) {
                    return null;
                }
                obj = zzm.first;
                j2 = ((Long) zzm.second).longValue();
                zzhu zzh = zzhuVar.zzh();
                if (zzh == null || !zzh.zzb.equals(obj)) {
                    j4 = this.zze;
                    this.zze = 1 + j4;
                } else {
                    j4 = zzh.zzf.zza.zzd;
                }
                j3 = C1080C.TIME_UNSET;
            } else {
                j2 = 0;
            }
            return zzu(zzcdVar, zzx(zzcdVar, obj, j2, j4, this.zza), j3, j2);
        }
        zzpz zzpzVar = zzhvVar.zza;
        zzcdVar.zzn(zzpzVar.zza, this.zza);
        if (zzpzVar.zzb()) {
            int i2 = zzpzVar.zzb;
            if (this.zza.zza(i2) == -1) {
                return null;
            }
            int zze2 = this.zza.zze(i2, zzpzVar.zzc);
            if (zze2 < 0) {
                return zzv(zzcdVar, zzpzVar.zza, i2, zze2, zzhvVar.zzc, zzpzVar.zzd);
            }
            long j5 = zzhvVar.zzc;
            if (j5 == C1080C.TIME_UNSET) {
                zzcc zzccVar = this.zzb;
                zzca zzcaVar = this.zza;
                Pair<Object, Long> zzm2 = zzcdVar.zzm(zzccVar, zzcaVar, zzcaVar.zzd, C1080C.TIME_UNSET, Math.max(0L, zze));
                if (zzm2 == null) {
                    return null;
                }
                j5 = ((Long) zzm2.second).longValue();
            }
            zzs(zzcdVar, zzpzVar.zza, zzpzVar.zzb);
            return zzw(zzcdVar, zzpzVar.zza, Math.max(0L, j5), zzhvVar.zzc, zzpzVar.zzd);
        }
        int zzd = this.zza.zzd(zzpzVar.zze);
        if (zzd != this.zza.zza(zzpzVar.zze)) {
            return zzv(zzcdVar, zzpzVar.zza, zzpzVar.zze, zzd, zzhvVar.zze, zzpzVar.zzd);
        }
        zzs(zzcdVar, zzpzVar.zza, zzpzVar.zze);
        return zzw(zzcdVar, zzpzVar.zza, 0L, zzhvVar.zze, zzpzVar.zzd);
    }

    @Nullable
    private final zzhv zzu(zzcd zzcdVar, zzpz zzpzVar, long j, long j2) {
        zzcdVar.zzn(zzpzVar.zza, this.zza);
        return zzpzVar.zzb() ? zzv(zzcdVar, zzpzVar.zza, zzpzVar.zzb, zzpzVar.zzc, j, zzpzVar.zzd) : zzw(zzcdVar, zzpzVar.zza, j2, j, zzpzVar.zzd);
    }

    private final zzhv zzv(zzcd zzcdVar, Object obj, int i, int i2, long j, long j2) {
        zzpz zzpzVar = new zzpz(obj, i, i2, j2);
        long zzf = zzcdVar.zzn(zzpzVar.zza, this.zza).zzf(zzpzVar.zzb, zzpzVar.zzc);
        if (i2 == this.zza.zzd(i)) {
            this.zza.zzh();
        }
        this.zza.zzk(zzpzVar.zzb);
        long j3 = 0;
        if (zzf != C1080C.TIME_UNSET && zzf <= 0) {
            j3 = Math.max(0L, (-1) + zzf);
        }
        return new zzhv(zzpzVar, j3, j, C1080C.TIME_UNSET, zzf, false, false, false, false);
    }

    private final zzhv zzw(zzcd zzcdVar, Object obj, long j, long j2, long j3) {
        long j4;
        long j5 = j;
        zzcdVar.zzn(obj, this.zza);
        int zzb = this.zza.zzb(j5);
        zzpz zzpzVar = new zzpz(obj, j3, zzb);
        boolean zzC = zzC(zzpzVar);
        boolean zzA = zzA(zzcdVar, zzpzVar);
        boolean zzz = zzz(zzcdVar, zzpzVar, zzC);
        if (zzb != -1) {
            this.zza.zzk(zzb);
        }
        if (zzb != -1) {
            this.zza.zzg(zzb);
            j4 = 0;
        } else {
            j4 = -9223372036854775807L;
        }
        long j6 = j4 != C1080C.TIME_UNSET ? j4 : this.zza.zze;
        if (j6 != C1080C.TIME_UNSET && j5 >= j6) {
            j5 = Math.max(0L, (-1) + j6);
        }
        return new zzhv(zzpzVar, j5, j2, j4, j6, false, zzC, zzA, zzz);
    }

    public static zzpz zzx(zzcd zzcdVar, Object obj, long j, long j2, zzca zzcaVar) {
        zzcdVar.zzn(obj, zzcaVar);
        int zzc = zzcaVar.zzc(j);
        if (zzc == -1) {
            return new zzpz(obj, j2, zzcaVar.zzb(j));
        }
        return new zzpz(obj, zzc, zzcaVar.zzd(zzc), j2);
    }

    private final void zzy() {
        final zzfsp zzi = zzfss.zzi();
        for (zzhu zzhuVar = this.zzh; zzhuVar != null; zzhuVar = zzhuVar.zzh()) {
            zzi.zze((zzfsp) zzhuVar.zzf.zza);
        }
        zzhu zzhuVar2 = this.zzi;
        final zzpz zzpzVar = zzhuVar2 == null ? null : zzhuVar2.zzf.zza;
        this.zzd.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzhw
            @Override // java.lang.Runnable
            public final void run() {
                zzhx.this.zzj(zzi, zzpzVar);
            }
        });
    }

    private final boolean zzz(zzcd zzcdVar, zzpz zzpzVar, boolean z) {
        int zza = zzcdVar.zza(zzpzVar.zza);
        return !zzcdVar.zze(zzcdVar.zzd(zza, this.zza, false).zzd, this.zzb, 0L).zzi && zzcdVar.zzi(zza, this.zza, this.zzb, this.zzf, this.zzg) == -1 && z;
    }

    @Nullable
    public final zzhu zza() {
        zzhu zzhuVar = this.zzh;
        if (zzhuVar == null) {
            return null;
        }
        if (zzhuVar == this.zzi) {
            this.zzi = zzhuVar.zzh();
        }
        this.zzh.zzn();
        int i = this.zzk - 1;
        this.zzk = i;
        if (i == 0) {
            this.zzj = null;
            zzhu zzhuVar2 = this.zzh;
            this.zzl = zzhuVar2.zzb;
            this.zzm = zzhuVar2.zzf.zza.zzd;
        }
        this.zzh = this.zzh.zzh();
        zzy();
        return this.zzh;
    }

    public final zzhu zzb() {
        zzhu zzhuVar = this.zzi;
        boolean z = false;
        if (!(zzhuVar == null || zzhuVar.zzh() == null)) {
            z = true;
        }
        zzdy.zzf(z);
        this.zzi = this.zzi.zzh();
        zzy();
        return this.zzi;
    }

    @Nullable
    public final zzhu zzc() {
        return this.zzj;
    }

    @Nullable
    public final zzhu zzd() {
        return this.zzh;
    }

    @Nullable
    public final zzhu zze() {
        return this.zzi;
    }

    @Nullable
    public final zzhv zzf(long j, zzif zzifVar) {
        zzhu zzhuVar = this.zzj;
        return zzhuVar == null ? zzu(zzifVar.zza, zzifVar.zzb, zzifVar.zzc, zzifVar.zzs) : zzt(zzifVar.zza, zzhuVar, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzhv zzg(com.google.android.gms.internal.ads.zzcd r19, com.google.android.gms.internal.ads.zzhv r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.google.android.gms.internal.ads.zzpz r3 = r2.zza
            boolean r12 = zzC(r3)
            boolean r13 = r0.zzA(r1, r3)
            boolean r14 = r0.zzz(r1, r3, r12)
            com.google.android.gms.internal.ads.zzpz r4 = r2.zza
            java.lang.Object r4 = r4.zza
            com.google.android.gms.internal.ads.zzca r5 = r0.zza
            r1.zzn(r4, r5)
            boolean r1 = r3.zzb()
            r4 = -1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L36
            int r1 = r3.zze
            if (r1 != r4) goto L2e
            goto L36
        L2e:
            com.google.android.gms.internal.ads.zzca r7 = r0.zza
            r7.zzg(r1)
            r7 = 0
            goto L37
        L36:
            r7 = r5
        L37:
            boolean r1 = r3.zzb()
            if (r1 == 0) goto L49
            com.google.android.gms.internal.ads.zzca r1 = r0.zza
            int r5 = r3.zzb
            int r6 = r3.zzc
            long r5 = r1.zzf(r5, r6)
        L47:
            r9 = r5
            goto L54
        L49:
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 == 0) goto L4f
            r9 = r7
            goto L54
        L4f:
            com.google.android.gms.internal.ads.zzca r1 = r0.zza
            long r5 = r1.zze
            goto L47
        L54:
            boolean r1 = r3.zzb()
            if (r1 == 0) goto L62
            com.google.android.gms.internal.ads.zzca r1 = r0.zza
            int r4 = r3.zzb
            r1.zzk(r4)
            goto L6b
        L62:
            int r1 = r3.zze
            if (r1 == r4) goto L6b
            com.google.android.gms.internal.ads.zzca r4 = r0.zza
            r4.zzk(r1)
        L6b:
            com.google.android.gms.internal.ads.zzhv r15 = new com.google.android.gms.internal.ads.zzhv
            long r4 = r2.zzb
            long r1 = r2.zzc
            r11 = 0
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhx.zzg(com.google.android.gms.internal.ads.zzcd, com.google.android.gms.internal.ads.zzhv):com.google.android.gms.internal.ads.zzhv");
    }

    public final zzpz zzh(zzcd zzcdVar, Object obj, long j) {
        long j2;
        int zza;
        int i = zzcdVar.zzn(obj, this.zza).zzd;
        Object obj2 = this.zzl;
        if (obj2 == null || (zza = zzcdVar.zza(obj2)) == -1 || zzcdVar.zzd(zza, this.zza, false).zzd != i) {
            zzhu zzhuVar = this.zzh;
            while (true) {
                if (zzhuVar == null) {
                    zzhu zzhuVar2 = this.zzh;
                    while (true) {
                        if (zzhuVar2 != null) {
                            int zza2 = zzcdVar.zza(zzhuVar2.zzb);
                            if (zza2 != -1 && zzcdVar.zzd(zza2, this.zza, false).zzd == i) {
                                j2 = zzhuVar2.zzf.zza.zzd;
                                break;
                            }
                            zzhuVar2 = zzhuVar2.zzh();
                        } else {
                            j2 = this.zze;
                            this.zze = 1 + j2;
                            if (this.zzh == null) {
                                this.zzl = obj;
                                this.zzm = j2;
                            }
                        }
                    }
                } else if (zzhuVar.zzb.equals(obj)) {
                    j2 = zzhuVar.zzf.zza.zzd;
                    break;
                } else {
                    zzhuVar = zzhuVar.zzh();
                }
            }
        } else {
            j2 = this.zzm;
        }
        return zzx(zzcdVar, obj, j, j2, this.zza);
    }

    public final void zzi() {
        if (this.zzk != 0) {
            zzhu zzhuVar = this.zzh;
            zzdy.zzb(zzhuVar);
            this.zzl = zzhuVar.zzb;
            this.zzm = zzhuVar.zzf.zza.zzd;
            while (zzhuVar != null) {
                zzhuVar.zzn();
                zzhuVar = zzhuVar.zzh();
            }
            this.zzh = null;
            this.zzj = null;
            this.zzi = null;
            this.zzk = 0;
            zzy();
        }
    }

    public final /* synthetic */ void zzj(zzfsp zzfspVar, zzpz zzpzVar) {
        this.zzc.zzX(zzfspVar.zzf(), zzpzVar);
    }

    public final void zzk(long j) {
        zzhu zzhuVar = this.zzj;
        if (zzhuVar != null) {
            zzhuVar.zzm(j);
        }
    }

    public final boolean zzl(zzpy zzpyVar) {
        zzhu zzhuVar = this.zzj;
        return zzhuVar != null && zzhuVar.zza == zzpyVar;
    }

    public final boolean zzm(zzhu zzhuVar) {
        boolean z = false;
        zzdy.zzf(zzhuVar != null);
        if (zzhuVar.equals(this.zzj)) {
            return false;
        }
        this.zzj = zzhuVar;
        while (zzhuVar.zzh() != null) {
            zzhuVar = zzhuVar.zzh();
            if (zzhuVar == this.zzi) {
                this.zzi = this.zzh;
                z = true;
            }
            zzhuVar.zzn();
            this.zzk--;
        }
        this.zzj.zzo(null);
        zzy();
        return z;
    }

    public final boolean zzn() {
        zzhu zzhuVar = this.zzj;
        if (zzhuVar != null) {
            return !zzhuVar.zzf.zzi && zzhuVar.zzr() && this.zzj.zzf.zze != C1080C.TIME_UNSET && this.zzk < 100;
        }
        return true;
    }

    public final boolean zzo(zzcd zzcdVar, long j, long j2) {
        zzhv zzhvVar;
        boolean z;
        zzhu zzhuVar = null;
        for (zzhu zzhuVar2 = this.zzh; zzhuVar2 != null; zzhuVar2 = zzhuVar2.zzh()) {
            zzhv zzhvVar2 = zzhuVar2.zzf;
            if (zzhuVar == null) {
                zzhvVar = zzg(zzcdVar, zzhvVar2);
            } else {
                zzhv zzt = zzt(zzcdVar, zzhuVar, j);
                if (zzt == null) {
                    return !zzm(zzhuVar);
                }
                if (zzhvVar2.zzb != zzt.zzb || !zzhvVar2.zza.equals(zzt.zza)) {
                    return !zzm(zzhuVar);
                }
                zzhvVar = zzt;
            }
            zzhuVar2.zzf = zzhvVar.zza(zzhvVar2.zzc);
            long j3 = zzhvVar2.zze;
            long j4 = zzhvVar.zze;
            if (j3 == C1080C.TIME_UNSET || j3 == j4) {
                zzhuVar = zzhuVar2;
            } else {
                zzhuVar2.zzq();
                long j5 = zzhvVar.zze;
                long zze = j5 == C1080C.TIME_UNSET ? Long.MAX_VALUE : j5 + zzhuVar2.zze();
                if (zzhuVar2 == this.zzi) {
                    boolean z2 = zzhuVar2.zzf.zzf;
                    if (j2 == Long.MIN_VALUE || j2 >= zze) {
                        z = true;
                        return zzm(zzhuVar2) && !z;
                    }
                }
                z = false;
                if (zzm(zzhuVar2)) {
                }
            }
        }
        return true;
    }

    public final boolean zzp(zzcd zzcdVar, int i) {
        this.zzf = i;
        return zzB(zzcdVar);
    }

    public final boolean zzq(zzcd zzcdVar, boolean z) {
        this.zzg = z;
        return zzB(zzcdVar);
    }

    public final zzhu zzr(zzim[] zzimVarArr, zzsv zzsvVar, zztk zztkVar, zzie zzieVar, zzhv zzhvVar, zzsw zzswVar) {
        zzhu zzhuVar = this.zzj;
        long j = 0;
        if (zzhuVar != null) {
            j = (zzhuVar.zze() + this.zzj.zzf.zze) - zzhvVar.zzb;
        } else if (zzhvVar.zza.zzb()) {
            long j2 = zzhvVar.zzc;
            if (j2 != C1080C.TIME_UNSET) {
                j = j2;
            }
        }
        zzhu zzhuVar2 = new zzhu(zzimVarArr, j, zzsvVar, zztkVar, zzieVar, zzhvVar, zzswVar, null);
        zzhu zzhuVar3 = this.zzj;
        if (zzhuVar3 != null) {
            zzhuVar3.zzo(zzhuVar2);
        } else {
            this.zzh = zzhuVar2;
            this.zzi = zzhuVar2;
        }
        this.zzl = null;
        this.zzj = zzhuVar2;
        this.zzk++;
        zzy();
        return zzhuVar2;
    }
}

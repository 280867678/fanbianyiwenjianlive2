package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes6.dex */
public final class zzhf extends zzi {
    public int zzA;
    public long zzB;
    public final zzgx zzC;
    public zzrq zzD;
    public final zzsw zzb;
    public final zzbr zzc;
    public final zzil[] zzd;
    public final zzsv zze;
    public final zzei zzf;
    public final zzhp zzg;
    public final zzeo<zzbs> zzh;
    public final CopyOnWriteArraySet<zzgh> zzi;
    public final zzca zzj;
    public final List<zzhe> zzk;
    public final boolean zzl;
    public final zzqk zzm;
    @Nullable
    public final zzlb zzn;
    public final Looper zzo;
    public final zzte zzp;
    public final zzdz zzq;
    public int zzr;
    public int zzs;
    public boolean zzt;
    public int zzu;
    public zzio zzv;
    public zzbr zzw;
    public zzbe zzx;
    public zzbe zzy;
    public zzif zzz;

    @SuppressLint({"HandlerLeak"})
    public zzhf(zzil[] zzilVarArr, zzsv zzsvVar, zzqk zzqkVar, zzhs zzhsVar, zzte zzteVar, @Nullable zzlb zzlbVar, boolean z, zzio zzioVar, long j, long j2, zzgb zzgbVar, long j3, boolean z2, zzdz zzdzVar, Looper looper, @Nullable final zzbw zzbwVar, zzbr zzbrVar, byte[] bArr) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzfn.zze;
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
        sb.append("Init ");
        sb.append(hexString);
        sb.append(" [ExoPlayerLib/2.15.1] [");
        sb.append(str);
        sb.append("]");
        sb.toString();
        int length = zzilVarArr.length;
        if (zzilVarArr != null) {
            this.zzd = zzilVarArr;
            if (zzsvVar != null) {
                this.zze = zzsvVar;
                this.zzm = zzqkVar;
                this.zzp = zzteVar;
                this.zzn = zzlbVar;
                this.zzl = true;
                this.zzv = zzioVar;
                this.zzo = looper;
                this.zzq = zzdzVar;
                this.zzh = new zzeo<>(looper, zzdzVar, new zzem() { // from class: com.google.android.gms.internal.ads.zzgw
                    @Override // com.google.android.gms.internal.ads.zzem
                    public final void zza(Object obj, zzw zzwVar) {
                        zzbs zzbsVar = (zzbs) obj;
                    }
                });
                this.zzi = new CopyOnWriteArraySet<>();
                this.zzk = new ArrayList();
                this.zzD = new zzrq(0);
                this.zzb = new zzsw(new zzin[2], new zzsb[2], zzcr.zza, null, null);
                this.zzj = new zzca();
                zzbp zzbpVar = new zzbp();
                zzbpVar.zzc(1, 2, 12, 13, 14, 15, 16, 17, 18, 19, 29);
                zzbpVar.zzd(28, true);
                zzbpVar.zzb(zzbrVar);
                this.zzc = zzbpVar.zze();
                zzbp zzbpVar2 = new zzbp();
                zzbpVar2.zzb(this.zzc);
                zzbpVar2.zza(3);
                zzbpVar2.zza(9);
                this.zzw = zzbpVar2.zze();
                zzbe zzbeVar = zzbe.zza;
                this.zzx = zzbeVar;
                this.zzy = zzbeVar;
                this.zzA = -1;
                this.zzf = zzdzVar.zza(looper, null);
                this.zzC = new zzgx(this);
                this.zzz = zzif.zzh(this.zzb);
                zzlbVar.zzW(zzbwVar, looper);
                this.zzh.zzb(zzlbVar);
                zzteVar.zze(new Handler(looper), zzlbVar);
                this.zzg = new zzhp(zzilVarArr, zzsvVar, this.zzb, zzhsVar, zzteVar, 0, false, zzlbVar, zzioVar, zzgbVar, 500L, false, looper, zzdzVar, this.zzC, null);
                return;
            }
            throw null;
        }
        throw null;
    }

    private final int zzJ() {
        if (this.zzz.zza.zzo()) {
            return this.zzA;
        }
        zzif zzifVar = this.zzz;
        return zzifVar.zza.zzn(zzifVar.zzb.zza, this.zzj).zzd;
    }

    private final long zzK(zzif zzifVar) {
        if (zzifVar.zza.zzo()) {
            return zzk.zzc(this.zzB);
        }
        if (zzifVar.zzb.zzb()) {
            return zzifVar.zzs;
        }
        zzcd zzcdVar = zzifVar.zza;
        zzpz zzpzVar = zzifVar.zzb;
        long j = zzifVar.zzs;
        zzM(zzcdVar, zzpzVar, j);
        return j;
    }

    public static long zzL(zzif zzifVar) {
        zzcc zzccVar = new zzcc();
        zzca zzcaVar = new zzca();
        zzifVar.zza.zzn(zzifVar.zzb.zza, zzcaVar);
        long j = zzifVar.zzc;
        if (j != C1080C.TIME_UNSET) {
            return j;
        }
        long j2 = zzifVar.zza.zze(zzcaVar.zzd, zzccVar, 0L).zzm;
        return 0L;
    }

    private final long zzM(zzcd zzcdVar, zzpz zzpzVar, long j) {
        zzcdVar.zzn(zzpzVar.zza, this.zzj);
        return j;
    }

    @Nullable
    private final Pair<Object, Long> zzN(zzcd zzcdVar, int i, long j) {
        if (zzcdVar.zzo()) {
            this.zzA = i;
            if (j == C1080C.TIME_UNSET) {
                j = 0;
            }
            this.zzB = j;
            return null;
        }
        if (i == -1 || i >= zzcdVar.zzc()) {
            i = zzcdVar.zzg(false);
            long j2 = zzcdVar.zze(i, this.zza, 0L).zzm;
            j = zzk.zzd(0L);
        }
        return zzcdVar.zzl(this.zza, this.zzj, i, zzk.zzc(j));
    }

    private final zzif zzO(zzif zzifVar, zzcd zzcdVar, @Nullable Pair<Object, Long> pair) {
        zzpz zzpzVar;
        zzch zzchVar;
        zzsw zzswVar;
        zzpz zzpzVar2;
        List<zzdd> list;
        int i;
        zzif zzifVar2;
        long j;
        zzdy.zzd(zzcdVar.zzo() || pair != null);
        zzcd zzcdVar2 = zzifVar.zza;
        zzif zzg = zzifVar.zzg(zzcdVar);
        if (zzcdVar.zzo()) {
            zzpz zzi = zzif.zzi();
            long zzc = zzk.zzc(this.zzB);
            zzif zza = zzg.zzb(zzi, zzc, zzc, zzc, 0L, zzch.zza, this.zzb, zzfss.zzo()).zza(zzi);
            zza.zzq = zza.zzs;
            return zza;
        }
        Object obj = zzg.zzb.zza;
        int i2 = zzfn.zza;
        boolean z = !obj.equals(pair.first);
        if (z) {
            zzpzVar = new zzpz(pair.first);
        } else {
            zzpzVar = zzg.zzb;
        }
        zzpz zzpzVar3 = zzpzVar;
        long longValue = ((Long) pair.second).longValue();
        long zzc2 = zzk.zzc(zzj());
        if (!zzcdVar2.zzo()) {
            zzcdVar2.zzn(obj, this.zzj);
        }
        if (z || longValue < zzc2) {
            zzdy.zzf(!zzpzVar3.zzb());
            if (z) {
                zzchVar = zzch.zza;
            } else {
                zzchVar = zzg.zzh;
            }
            zzch zzchVar2 = zzchVar;
            if (z) {
                zzpzVar2 = zzpzVar3;
                zzswVar = this.zzb;
            } else {
                zzpzVar2 = zzpzVar3;
                zzswVar = zzg.zzi;
            }
            zzsw zzswVar2 = zzswVar;
            if (z) {
                list = zzfss.zzo();
            } else {
                list = zzg.zzj;
            }
            zzif zza2 = zzg.zzb(zzpzVar2, longValue, longValue, longValue, 0L, zzchVar2, zzswVar2, list).zza(zzpzVar2);
            zza2.zzq = longValue;
            return zza2;
        }
        if (i == 0) {
            int zza3 = zzcdVar.zza(zzg.zzk.zza);
            if (zza3 != -1 && zzcdVar.zzd(zza3, this.zzj, false).zzd == zzcdVar.zzn(zzpzVar3.zza, this.zzj).zzd) {
                return zzg;
            }
            zzcdVar.zzn(zzpzVar3.zza, this.zzj);
            if (zzpzVar3.zzb()) {
                j = this.zzj.zzf(zzpzVar3.zzb, zzpzVar3.zzc);
            } else {
                j = this.zzj.zze;
            }
            zzifVar2 = zzg.zzb(zzpzVar3, zzg.zzs, zzg.zzs, zzg.zzd, j - zzg.zzs, zzg.zzh, zzg.zzi, zzg.zzj).zza(zzpzVar3);
            zzifVar2.zzq = j;
        } else {
            zzdy.zzf(!zzpzVar3.zzb());
            long max = Math.max(0L, zzg.zzr - (longValue - zzc2));
            long j2 = zzg.zzq;
            if (zzg.zzk.equals(zzg.zzb)) {
                j2 = longValue + max;
            }
            zzifVar2 = zzg.zzb(zzpzVar3, longValue, longValue, longValue, max, zzg.zzh, zzg.zzi, zzg.zzj);
            zzifVar2.zzq = j2;
        }
        return zzifVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x0428, code lost:
        if (r4.zze(zzg(), r40.zza, 0).zzi != false) goto L162;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04c0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzP(final com.google.android.gms.internal.ads.zzif r41, final int r42, final int r43, boolean r44, boolean r45, final int r46, long r47, int r49) {
        /*
            Method dump skipped, instructions count: 1217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhf.zzP(com.google.android.gms.internal.ads.zzif, int, int, boolean, boolean, int, long, int):void");
    }

    public static boolean zzQ(zzif zzifVar) {
        return zzifVar.zze == 3 && zzifVar.zzl && zzifVar.zzm == 0;
    }

    public final /* synthetic */ void zzA(zzbs zzbsVar) {
        zzbsVar.zza(this.zzw);
    }

    public final void zzC() {
        zzif zzifVar = this.zzz;
        if (zzifVar.zze == 1) {
            zzif zze = zzifVar.zze(null);
            zzif zzf = zze.zzf(true != zze.zza.zzo() ? 2 : 4);
            this.zzr++;
            this.zzg.zzk();
            zzP(zzf, 1, 1, false, false, 5, C1080C.TIME_UNSET, -1);
        }
    }

    public final void zzD() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzfn.zze;
        String zza = zzt.zza();
        int length = String.valueOf(hexString).length();
        StringBuilder sb = new StringBuilder(length + 36 + String.valueOf(str).length() + String.valueOf(zza).length());
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [ExoPlayerLib/2.15.1] [");
        sb.append(str);
        sb.append("] [");
        sb.append(zza);
        sb.append("]");
        sb.toString();
        if (!this.zzg.zzp()) {
            zzeo<zzbs> zzeoVar = this.zzh;
            zzeoVar.zzd(10, zzgu.zza);
            zzeoVar.zzc();
        }
        this.zzh.zze();
        this.zzf.zzd(null);
        zzlb zzlbVar = this.zzn;
        if (zzlbVar != null) {
            this.zzp.zzf(zzlbVar);
        }
        zzif zzf = this.zzz.zzf(1);
        this.zzz = zzf;
        zzif zza2 = zzf.zza(zzf.zzb);
        this.zzz = zza2;
        zza2.zzq = zza2.zzs;
        this.zzz.zzr = 0L;
    }

    public final void zzE(List<zzqb> list, boolean z) {
        zzJ();
        zzk();
        this.zzr++;
        if (!this.zzk.isEmpty()) {
            int size = this.zzk.size();
            for (int i = size - 1; i >= 0; i--) {
                this.zzk.remove(i);
            }
            this.zzD = this.zzD.zzh(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzic zzicVar = new zzic(list.get(i2), this.zzl);
            arrayList.add(zzicVar);
            this.zzk.add(i2, new zzhe(zzicVar.zzb, zzicVar.zza.zzz()));
        }
        this.zzD = this.zzD.zzg(0, arrayList.size());
        zzij zzijVar = new zzij(this.zzk, this.zzD, null);
        if (zzijVar.zzo() || zzijVar.zzc() >= 0) {
            int zzg = zzijVar.zzg(false);
            zzif zzO = zzO(this.zzz, zzijVar, zzN(zzijVar, zzg, C1080C.TIME_UNSET));
            int i3 = zzO.zze;
            if (!(zzg == -1 || i3 == 1)) {
                i3 = (zzijVar.zzo() || zzg >= zzijVar.zzc()) ? 4 : 2;
            }
            zzif zzf = zzO.zzf(i3);
            this.zzg.zzq(arrayList, zzg, zzk.zzc(C1080C.TIME_UNSET), this.zzD);
            zzP(zzf, 0, 1, false, !this.zzz.zzb.zza.equals(zzf.zzb.zza) && !this.zzz.zza.zzo(), 4, zzK(zzf), -1);
            return;
        }
        throw new zzac(zzijVar, -1, C1080C.TIME_UNSET);
    }

    public final void zzF(boolean z, int i, int i2) {
        zzif zzifVar = this.zzz;
        if (zzifVar.zzl != z || zzifVar.zzm != i) {
            this.zzr++;
            zzif zzd = zzifVar.zzd(z, i);
            this.zzg.zzn(z, i);
            zzP(zzd, 0, i2, false, false, 5, C1080C.TIME_UNSET, -1);
        }
    }

    public final void zzG(boolean z, @Nullable zzgg zzggVar) {
        zzif zzifVar = this.zzz;
        zzif zza = zzifVar.zza(zzifVar.zzb);
        zza.zzq = zza.zzs;
        zza.zzr = 0L;
        zzif zzf = zza.zzf(1);
        if (zzggVar != null) {
            zzf = zzf.zze(zzggVar);
        }
        zzif zzifVar2 = zzf;
        this.zzr++;
        this.zzg.zzo();
        zzP(zzifVar2, 0, 1, false, zzifVar2.zza.zzo() && !this.zzz.zza.zzo(), 4, zzK(zzifVar2), -1);
    }

    public final boolean zzH() {
        return this.zzz.zzp;
    }

    public final boolean zzI() {
        return this.zzz.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zze() {
        if (zzp()) {
            return this.zzz.zzb.zzb;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zzf() {
        if (zzp()) {
            return this.zzz.zzb.zzc;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zzg() {
        int zzJ = zzJ();
        if (zzJ == -1) {
            return 0;
        }
        return zzJ;
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zzh() {
        if (this.zzz.zza.zzo()) {
            return 0;
        }
        zzif zzifVar = this.zzz;
        return zzifVar.zza.zza(zzifVar.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zzi() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final long zzj() {
        if (!zzp()) {
            return zzk();
        }
        zzif zzifVar = this.zzz;
        zzifVar.zza.zzn(zzifVar.zzb.zza, this.zzj);
        zzif zzifVar2 = this.zzz;
        if (zzifVar2.zzc != C1080C.TIME_UNSET) {
            return zzk.zzd(0L) + zzk.zzd(this.zzz.zzc);
        }
        long j = zzifVar2.zza.zze(zzg(), this.zza, 0L).zzm;
        return zzk.zzd(0L);
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final long zzk() {
        return zzk.zzd(zzK(this.zzz));
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final long zzl() {
        return zzk.zzd(this.zzz.zzr);
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final zzcd zzm() {
        return this.zzz.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final void zzn(int i, long j) {
        zzcd zzcdVar = this.zzz.zza;
        if (i < 0 || (!zzcdVar.zzo() && i >= zzcdVar.zzc())) {
            throw new zzac(zzcdVar, i, j);
        }
        int i2 = 1;
        this.zzr++;
        if (!zzp()) {
            if (this.zzz.zze != 1) {
                i2 = 2;
            }
            int zzg = zzg();
            zzif zzO = zzO(this.zzz.zzf(i2), zzcdVar, zzN(zzcdVar, i, j));
            this.zzg.zzl(zzcdVar, i, zzk.zzc(j));
            zzP(zzO, 0, 1, true, true, 1, zzK(zzO), zzg);
            return;
        }
        zzhn zzhnVar = new zzhn(this.zzz);
        zzhnVar.zza(1);
        this.zzC.zza.zzz(zzhnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final boolean zzo() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final boolean zzp() {
        return this.zzz.zzb.zzb();
    }

    public final int zzq() {
        return this.zzz.zze;
    }

    public final int zzr() {
        int length = this.zzd.length;
        return 2;
    }

    public final long zzs() {
        if (zzp()) {
            zzif zzifVar = this.zzz;
            if (zzifVar.zzk.equals(zzifVar.zzb)) {
                return zzk.zzd(this.zzz.zzq);
            }
            return zzt();
        } else if (this.zzz.zza.zzo()) {
            return this.zzB;
        } else {
            zzif zzifVar2 = this.zzz;
            long j = 0;
            if (zzifVar2.zzk.zzd != zzifVar2.zzb.zzd) {
                return zzk.zzd(zzifVar2.zza.zze(zzg(), this.zza, 0L).zzn);
            }
            long j2 = zzifVar2.zzq;
            if (this.zzz.zzk.zzb()) {
                zzif zzifVar3 = this.zzz;
                zzifVar3.zza.zzn(zzifVar3.zzk.zza, this.zzj).zzg(this.zzz.zzk.zzb);
            } else {
                j = j2;
            }
            zzif zzifVar4 = this.zzz;
            zzM(zzifVar4.zza, zzifVar4.zzk, j);
            return zzk.zzd(j);
        }
    }

    public final long zzt() {
        if (!zzp()) {
            zzcd zzcdVar = this.zzz.zza;
            return zzcdVar.zzo() ? C1080C.TIME_UNSET : zzk.zzd(zzcdVar.zze(zzg(), this.zza, 0L).zzn);
        }
        zzif zzifVar = this.zzz;
        zzpz zzpzVar = zzifVar.zzb;
        zzifVar.zza.zzn(zzpzVar.zza, this.zzj);
        return zzk.zzd(this.zzj.zzf(zzpzVar.zzb, zzpzVar.zzc));
    }

    public final Looper zzu() {
        return this.zzo;
    }

    public final zzii zzv(zzih zzihVar) {
        return new zzii(this.zzg, zzihVar, this.zzz.zza, zzg(), this.zzq, this.zzg.zzb());
    }

    public final void zzw(zzgh zzghVar) {
        this.zzi.add(zzghVar);
    }

    public final void zzx(zzbs zzbsVar) {
        this.zzh.zzb(zzbsVar);
    }

    public final /* synthetic */ void zzy(zzhn zzhnVar) {
        long j;
        boolean z;
        long j2;
        int i = this.zzr - zzhnVar.zzb;
        this.zzr = i;
        boolean z2 = true;
        if (zzhnVar.zzc) {
            this.zzs = zzhnVar.zzd;
            this.zzt = true;
        }
        if (zzhnVar.zze) {
            this.zzu = zzhnVar.zzf;
        }
        if (i == 0) {
            zzcd zzcdVar = zzhnVar.zza.zza;
            if (!this.zzz.zza.zzo() && zzcdVar.zzo()) {
                this.zzA = -1;
                this.zzB = 0L;
            }
            if (!zzcdVar.zzo()) {
                List<zzcd> zzw = ((zzij) zzcdVar).zzw();
                zzdy.zzf(zzw.size() == this.zzk.size());
                for (int i2 = 0; i2 < zzw.size(); i2++) {
                    this.zzk.get(i2).zzb = zzw.get(i2);
                }
            }
            if (this.zzt) {
                if (zzhnVar.zza.zzb.equals(this.zzz.zzb) && zzhnVar.zza.zzd == this.zzz.zzs) {
                    z2 = false;
                }
                if (z2) {
                    if (zzcdVar.zzo() || zzhnVar.zza.zzb.zzb()) {
                        j2 = zzhnVar.zza.zzd;
                    } else {
                        zzif zzifVar = zzhnVar.zza;
                        zzpz zzpzVar = zzifVar.zzb;
                        j2 = zzifVar.zzd;
                        zzM(zzcdVar, zzpzVar, j2);
                    }
                    z = z2;
                    j = j2;
                } else {
                    j = -9223372036854775807L;
                    z = z2;
                }
            } else {
                j = -9223372036854775807L;
                z = false;
            }
            this.zzt = false;
            zzP(zzhnVar.zza, 1, this.zzu, false, z, this.zzs, j, -1);
        }
    }

    public final /* synthetic */ void zzz(final zzhn zzhnVar) {
        this.zzf.zzg(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgy
            @Override // java.lang.Runnable
            public final void run() {
                zzhf.this.zzy(zzhnVar);
            }
        });
    }
}

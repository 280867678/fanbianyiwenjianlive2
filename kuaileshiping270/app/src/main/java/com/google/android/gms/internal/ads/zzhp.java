package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.ExoPlayerImplInternal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzhp implements Handler.Callback, zzpx, zzsu, zzid, zzgd, zzig {
    public boolean zzC;
    public boolean zzD;
    public boolean zzE;
    public int zzF;
    @Nullable
    public zzho zzG;
    public long zzH;
    public int zzI;
    public boolean zzJ;
    @Nullable
    public zzgg zzK;
    public final zzgx zzL;
    public final zzgb zzM;
    public final zzil[] zza;
    public final Set<zzil> zzb;
    public final zzsv zzd;
    public final zzsw zze;
    public final zzhs zzf;
    public final zzte zzg;
    public final zzei zzh;
    public final HandlerThread zzi;
    public final Looper zzj;
    public final zzcc zzk;
    public final zzca zzl;
    public final long zzm;
    public final zzge zzn;
    public final ArrayList<zzhm> zzo;
    public final zzdz zzp;
    public final zzhx zzq;
    public final zzie zzr;
    public zzio zzs;
    public zzif zzt;
    public zzhn zzu;
    public boolean zzv;
    public boolean zzx;
    public boolean zzy;
    public boolean zzz;
    public int zzA = 0;
    public boolean zzB = false;
    public boolean zzw = false;
    public final zzim[] zzc = new zzim[2];

    public zzhp(zzil[] zzilVarArr, zzsv zzsvVar, zzsw zzswVar, zzhs zzhsVar, zzte zzteVar, int i, boolean z, @Nullable zzlb zzlbVar, zzio zzioVar, zzgb zzgbVar, long j, boolean z2, Looper looper, zzdz zzdzVar, zzgx zzgxVar, byte[] bArr) {
        this.zzL = zzgxVar;
        this.zza = zzilVarArr;
        this.zzd = zzsvVar;
        this.zze = zzswVar;
        this.zzf = zzhsVar;
        this.zzg = zzteVar;
        this.zzs = zzioVar;
        this.zzM = zzgbVar;
        this.zzp = zzdzVar;
        this.zzm = zzhsVar.zza();
        zzhsVar.zze();
        zzif zzh = zzif.zzh(zzswVar);
        this.zzt = zzh;
        this.zzu = new zzhn(zzh);
        for (int i2 = 0; i2 < 2; i2++) {
            zzilVarArr[i2].zzB(i2);
            this.zzc[i2] = zzilVarArr[i2].zzj();
        }
        this.zzn = new zzge(this, zzdzVar);
        this.zzo = new ArrayList<>();
        this.zzb = Collections.newSetFromMap(new IdentityHashMap());
        this.zzk = new zzcc();
        this.zzl = new zzca();
        zzsvVar.zzl(this, zzteVar);
        this.zzJ = true;
        Handler handler = new Handler(looper);
        this.zzq = new zzhx(zzlbVar, handler);
        this.zzr = new zzie(this, zzlbVar, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.zzi = handlerThread;
        handlerThread.start();
        Looper looper2 = this.zzi.getLooper();
        this.zzj = looper2;
        this.zzh = zzdzVar.zza(looper2, this);
    }

    private final void zzA(zzil zzilVar) throws zzgg {
        if (zzab(zzilVar)) {
            this.zzn.zzd(zzilVar);
            zzah(zzilVar);
            zzilVar.zzm();
            this.zzF--;
        }
    }

    private final void zzB() throws zzgg {
        zzC(new boolean[2]);
    }

    private final void zzC(boolean[] zArr) throws zzgg {
        zzhu zze = this.zzq.zze();
        zzsw zzi = zze.zzi();
        for (int i = 0; i < 2; i++) {
            if (!zzi.zzb(i) && this.zzb.remove(this.zza[i])) {
                this.zza[i].zzy();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (zzi.zzb(i2)) {
                boolean z = zArr[i2];
                zzil zzilVar = this.zza[i2];
                if (!zzab(zzilVar)) {
                    zzhu zze2 = this.zzq.zze();
                    boolean z2 = zze2 == this.zzq.zzd();
                    zzsw zzi2 = zze2.zzi();
                    zzin zzinVar = zzi2.zzb[i2];
                    zzab[] zzaj = zzaj(zzi2.zze[i2]);
                    boolean z3 = zzae() && this.zzt.zze == 3;
                    boolean z4 = !z && z3;
                    this.zzF++;
                    this.zzb.add(zzilVar);
                    zzilVar.zzn(zzinVar, zzaj, zze2.zzc[i2], this.zzH, z4, z2, zze2.zzf(), zze2.zze());
                    zzilVar.zzo(11, new zzhi(this));
                    this.zzn.zze(zzilVar);
                    if (z3) {
                        zzilVar.zzD();
                    }
                }
            }
        }
        zze.zzg = true;
    }

    private final void zzD(IOException iOException, int i) {
        zzgg zzc = zzgg.zzc(iOException, i);
        zzhu zzd = this.zzq.zzd();
        if (zzd != null) {
            zzc = zzc.zza(zzd.zzf.zza);
        }
        zzep.zza(ExoPlayerImplInternal.TAG, "Playback error", zzc);
        zzT(false, false);
        this.zzt = this.zzt.zze(zzc);
    }

    private final void zzE(boolean z) {
        zzpz zzpzVar;
        long j;
        zzhu zzc = this.zzq.zzc();
        if (zzc == null) {
            zzpzVar = this.zzt.zzb;
        } else {
            zzpzVar = zzc.zzf.zza;
        }
        boolean z2 = !this.zzt.zzk.equals(zzpzVar);
        if (z2) {
            this.zzt = this.zzt.zza(zzpzVar);
        }
        zzif zzifVar = this.zzt;
        if (zzc == null) {
            j = zzifVar.zzs;
        } else {
            j = zzc.zzc();
        }
        zzifVar.zzq = j;
        this.zzt.zzr = zzt();
        if ((z2 || z) && zzc != null && zzc.zzd) {
            zzX(zzc.zzg(), zzc.zzi());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x0364, code lost:
        if (r1.zzn(r2, r15.zzl).zzg != false) goto L187;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0354 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b5  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.google.android.gms.internal.ads.zzca] */
    /* JADX WARN: Type inference failed for: r14v4, types: [com.google.android.gms.internal.ads.zzho] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r1v43, types: [com.google.android.gms.internal.ads.zzcd] */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.google.android.gms.internal.ads.zzcd] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzF(com.google.android.gms.internal.ads.zzcd r29, boolean r30) throws com.google.android.gms.internal.ads.zzgg {
        /*
            Method dump skipped, instructions count: 933
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhp.zzF(com.google.android.gms.internal.ads.zzcd, boolean):void");
    }

    private final void zzG(zzbn zzbnVar, boolean z) throws zzgg {
        zzH(zzbnVar, zzbnVar.zzc, true, z);
    }

    private final void zzH(zzbn zzbnVar, float f, boolean z, boolean z2) throws zzgg {
        int i;
        zzhp zzhpVar = this;
        if (z) {
            if (z2) {
                zzhpVar.zzu.zza(1);
            }
            zzif zzifVar = zzhpVar.zzt;
            zzhpVar = this;
            zzhpVar.zzt = new zzif(zzifVar.zza, zzifVar.zzb, zzifVar.zzc, zzifVar.zzd, zzifVar.zze, zzifVar.zzf, zzifVar.zzg, zzifVar.zzh, zzifVar.zzi, zzifVar.zzj, zzifVar.zzk, zzifVar.zzl, zzifVar.zzm, zzbnVar, zzifVar.zzq, zzifVar.zzr, zzifVar.zzs, zzifVar.zzo, zzifVar.zzp);
        }
        float f2 = zzbnVar.zzc;
        zzhu zzd = zzhpVar.zzq.zzd();
        while (true) {
            i = 0;
            if (zzd == null) {
                break;
            }
            zzsb[] zzsbVarArr = zzd.zzi().zze;
            int length = zzsbVarArr.length;
            while (i < length) {
                zzsb zzsbVar = zzsbVarArr[i];
                i++;
            }
            zzd = zzd.zzh();
        }
        zzil[] zzilVarArr = zzhpVar.zza;
        while (i < 2) {
            zzil zzilVar = zzilVarArr[i];
            if (zzilVar != null) {
                zzilVar.zzC(f, zzbnVar.zzc);
            }
            i++;
        }
    }

    private final void zzI() {
        boolean z;
        long j;
        long j2;
        if (!zzaa()) {
            z = false;
        } else {
            zzhu zzc = this.zzq.zzc();
            long zzu = zzu(zzc.zzd());
            if (zzc == this.zzq.zzd()) {
                j2 = this.zzH;
                j = zzc.zze();
            } else {
                j2 = this.zzH - zzc.zze();
                j = zzc.zzf.zzb;
            }
            z = this.zzf.zzf(j2 - j, zzu, this.zzn.zzc().zzc);
        }
        this.zzz = z;
        if (z) {
            this.zzq.zzc().zzk(this.zzH);
        }
        zzV();
    }

    private final void zzJ() {
        boolean z;
        this.zzu.zzc(this.zzt);
        z = this.zzu.zzg;
        if (z) {
            zzgx zzgxVar = this.zzL;
            zzgxVar.zza.zzz(this.zzu);
            this.zzu = new zzhn(this.zzt);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzK(boolean r31, boolean r32, boolean r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhp.zzK(boolean, boolean, boolean, boolean):void");
    }

    private final void zzL() {
        zzhu zzd = this.zzq.zzd();
        boolean z = false;
        if (zzd != null && zzd.zzf.zzh && this.zzw) {
            z = true;
        }
        this.zzx = z;
    }

    private final void zzM(long j) throws zzgg {
        zzsb[] zzsbVarArr;
        zzhu zzd = this.zzq.zzd();
        if (zzd != null) {
            j += zzd.zze();
        }
        this.zzH = j;
        this.zzn.zzf(j);
        zzil[] zzilVarArr = this.zza;
        for (int i = 0; i < 2; i++) {
            zzil zzilVar = zzilVarArr[i];
            if (zzab(zzilVar)) {
                zzilVar.zzz(this.zzH);
            }
        }
        for (zzhu zzd2 = this.zzq.zzd(); zzd2 != null; zzd2 = zzd2.zzh()) {
            for (zzsb zzsbVar : zzd2.zzi().zze) {
            }
        }
    }

    private final void zzN(zzcd zzcdVar, zzcd zzcdVar2) {
        if (!zzcdVar.zzo() || !zzcdVar2.zzo()) {
            int size = this.zzo.size() - 1;
            if (size < 0) {
                Collections.sort(this.zzo);
                return;
            }
            zzhm zzhmVar = this.zzo.get(size);
            Object obj = zzhmVar.zzb;
            zzii zziiVar = zzhmVar.zza;
            zzk.zzc(C1080C.TIME_UNSET);
            zzii zziiVar2 = zzhmVar.zza;
            throw null;
        }
    }

    private final void zzO(long j, long j2) {
        this.zzh.zze(2);
        this.zzh.zzi(2, j + j2);
    }

    private final void zzP(boolean z) throws zzgg {
        zzpz zzpzVar = this.zzq.zzd().zzf.zza;
        long zzw = zzw(zzpzVar, this.zzt.zzs, true, false);
        if (zzw != this.zzt.zzs) {
            zzif zzifVar = this.zzt;
            this.zzt = zzz(zzpzVar, zzw, zzifVar.zzc, zzifVar.zzd, z, 5);
        }
    }

    private final void zzQ(boolean z, int i, boolean z2, int i2) throws zzgg {
        zzsb[] zzsbVarArr;
        this.zzu.zza(z2 ? 1 : 0);
        this.zzu.zzb(i2);
        this.zzt = this.zzt.zzd(z, i);
        this.zzy = false;
        for (zzhu zzd = this.zzq.zzd(); zzd != null; zzd = zzd.zzh()) {
            for (zzsb zzsbVar : zzd.zzi().zze) {
            }
        }
        if (!zzae()) {
            zzU();
            zzY();
            return;
        }
        int i3 = this.zzt.zze;
        if (i3 == 3) {
            zzS();
            this.zzh.zzh(2);
        } else if (i3 == 2) {
            this.zzh.zzh(2);
        }
    }

    private final void zzR(int i) {
        zzif zzifVar = this.zzt;
        if (zzifVar.zze != i) {
            this.zzt = zzifVar.zzf(i);
        }
    }

    private final void zzS() throws zzgg {
        this.zzy = false;
        this.zzn.zzh();
        zzil[] zzilVarArr = this.zza;
        for (int i = 0; i < 2; i++) {
            zzil zzilVar = zzilVarArr[i];
            if (zzab(zzilVar)) {
                zzilVar.zzD();
            }
        }
    }

    private final void zzT(boolean z, boolean z2) {
        zzK(z || !this.zzC, false, true, false);
        this.zzu.zza(z2 ? 1 : 0);
        this.zzf.zzd();
        zzR(1);
    }

    private final void zzU() throws zzgg {
        this.zzn.zzi();
        zzil[] zzilVarArr = this.zza;
        for (int i = 0; i < 2; i++) {
            zzil zzilVar = zzilVarArr[i];
            if (zzab(zzilVar)) {
                zzah(zzilVar);
            }
        }
    }

    private final void zzV() {
        zzhu zzc = this.zzq.zzc();
        boolean z = this.zzz || (zzc != null && zzc.zza.zzo());
        zzif zzifVar = this.zzt;
        if (z != zzifVar.zzg) {
            this.zzt = new zzif(zzifVar.zza, zzifVar.zzb, zzifVar.zzc, zzifVar.zzd, zzifVar.zze, zzifVar.zzf, z, zzifVar.zzh, zzifVar.zzi, zzifVar.zzj, zzifVar.zzk, zzifVar.zzl, zzifVar.zzm, zzifVar.zzn, zzifVar.zzq, zzifVar.zzr, zzifVar.zzs, zzifVar.zzo, zzifVar.zzp);
        }
    }

    private final void zzW(zzcd zzcdVar, zzpz zzpzVar, zzcd zzcdVar2, zzpz zzpzVar2, long j) {
        if (zzcdVar.zzo() || !zzaf(zzcdVar, zzpzVar)) {
            float f = this.zzn.zzc().zzc;
            zzbn zzbnVar = this.zzt.zzn;
            if (f != zzbnVar.zzc) {
                this.zzn.zzg(zzbnVar);
                return;
            }
            return;
        }
        zzcdVar.zze(zzcdVar.zzn(zzpzVar.zza, this.zzl).zzd, this.zzk, 0L);
        zzgb zzgbVar = this.zzM;
        zzas zzasVar = this.zzk.zzk;
        int i = zzfn.zza;
        zzgbVar.zzd(zzasVar);
        if (j != C1080C.TIME_UNSET) {
            this.zzM.zze(zzs(zzcdVar, zzpzVar.zza, j));
            return;
        }
        if (!zzfn.zzP(!zzcdVar2.zzo() ? zzcdVar2.zze(zzcdVar2.zzn(zzpzVar2.zza, this.zzl).zzd, this.zzk, 0L).zzc : null, this.zzk.zzc)) {
            this.zzM.zze(C1080C.TIME_UNSET);
        }
    }

    private final void zzX(zzch zzchVar, zzsw zzswVar) {
        this.zzf.zzi(this.zza, zzchVar, zzswVar.zze);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac A[LOOP:0: B:29:0x009c->B:36:0x00ac, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009b -> B:29:0x009c). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzY() throws com.google.android.gms.internal.ads.zzgg {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhp.zzY():void");
    }

    private final synchronized void zzZ(zzfqs<Boolean> zzfqsVar, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() + 500;
        boolean z = false;
        for (long j2 = 500; !Boolean.valueOf(((zzhg) zzfqsVar).zza.zzv).booleanValue() && j2 > 0; j2 = elapsedRealtime - SystemClock.elapsedRealtime()) {
            try {
                wait(j2);
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final boolean zzaa() {
        zzhu zzc = this.zzq.zzc();
        return (zzc == null || zzc.zzd() == Long.MIN_VALUE) ? false : true;
    }

    public static boolean zzab(zzil zzilVar) {
        return zzilVar.zzbm() != 0;
    }

    private final boolean zzac() {
        zzhu zzd = this.zzq.zzd();
        long j = zzd.zzf.zze;
        if (zzd.zzd) {
            return j == C1080C.TIME_UNSET || this.zzt.zzs < j || !zzae();
        }
        return false;
    }

    public static boolean zzad(zzif zzifVar, zzca zzcaVar) {
        zzpz zzpzVar = zzifVar.zzb;
        zzcd zzcdVar = zzifVar.zza;
        return zzcdVar.zzo() || zzcdVar.zzn(zzpzVar.zza, zzcaVar).zzg;
    }

    private final boolean zzae() {
        zzif zzifVar = this.zzt;
        return zzifVar.zzl && zzifVar.zzm == 0;
    }

    private final boolean zzaf(zzcd zzcdVar, zzpz zzpzVar) {
        if (!zzpzVar.zzb() && !zzcdVar.zzo()) {
            zzcdVar.zze(zzcdVar.zzn(zzpzVar.zza, this.zzl).zzd, this.zzk, 0L);
            if (this.zzk.zzb()) {
                zzcc zzccVar = this.zzk;
                if (zzccVar.zzi && zzccVar.zzf != C1080C.TIME_UNSET) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void zzag(zzii zziiVar) throws zzgg {
        zziiVar.zzj();
        try {
            zziiVar.zzc().zzo(zziiVar.zza(), zziiVar.zzg());
        } finally {
            zziiVar.zzh(true);
        }
    }

    public static final void zzah(zzil zzilVar) throws zzgg {
        if (zzilVar.zzbm() == 2) {
            zzilVar.zzE();
        }
    }

    public static final void zzai(zzil zzilVar, long j) {
        zzilVar.zzA();
        if (zzilVar instanceof zzrw) {
            zzrw zzrwVar = (zzrw) zzilVar;
            throw null;
        }
    }

    public static zzab[] zzaj(zzsb zzsbVar) {
        int zzc = zzsbVar != null ? zzsbVar.zzc() : 0;
        zzab[] zzabVarArr = new zzab[zzc];
        for (int i = 0; i < zzc; i++) {
            zzabVarArr[i] = zzsbVar.zzd(i);
        }
        return zzabVarArr;
    }

    @Nullable
    public static Object zze(zzcc zzccVar, zzca zzcaVar, int i, boolean z, Object obj, zzcd zzcdVar, zzcd zzcdVar2) {
        int zza = zzcdVar.zza(obj);
        int zzb = zzcdVar.zzb();
        int i2 = 0;
        int i3 = zza;
        int i4 = -1;
        while (true) {
            if (i2 >= zzb || i4 != -1) {
                break;
            }
            i3 = zzcdVar.zzi(i3, zzcaVar, zzccVar, i, z);
            if (i3 == -1) {
                i4 = -1;
                break;
            }
            i4 = zzcdVar2.zza(zzcdVar.zzf(i3));
            i2++;
        }
        if (i4 == -1) {
            return null;
        }
        return zzcdVar2.zzf(i4);
    }

    public static final /* synthetic */ void zzr(zzii zziiVar) {
        try {
            zzag(zziiVar);
        } catch (zzgg e) {
            zzep.zza(ExoPlayerImplInternal.TAG, "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    private final long zzs(zzcd zzcdVar, Object obj, long j) {
        zzcdVar.zze(zzcdVar.zzn(obj, this.zzl).zzd, this.zzk, 0L);
        zzcc zzccVar = this.zzk;
        if (zzccVar.zzf != C1080C.TIME_UNSET && zzccVar.zzb()) {
            zzcc zzccVar2 = this.zzk;
            if (zzccVar2.zzi) {
                return zzk.zzc(zzfn.zzq(zzccVar2.zzg) - this.zzk.zzf) - j;
            }
        }
        return C1080C.TIME_UNSET;
    }

    private final long zzt() {
        return zzu(this.zzt.zzq);
    }

    private final long zzu(long j) {
        zzhu zzc = this.zzq.zzc();
        if (zzc == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.zzH - zzc.zze()));
    }

    private final long zzv(zzpz zzpzVar, long j, boolean z) throws zzgg {
        return zzw(zzpzVar, j, this.zzq.zzd() != this.zzq.zze(), z);
    }

    private final long zzw(zzpz zzpzVar, long j, boolean z, boolean z2) throws zzgg {
        zzU();
        this.zzy = false;
        if (z2 || this.zzt.zze == 3) {
            zzR(2);
        }
        zzhu zzd = this.zzq.zzd();
        zzhu zzhuVar = zzd;
        while (zzhuVar != null && !zzpzVar.equals(zzhuVar.zzf.zza)) {
            zzhuVar = zzhuVar.zzh();
        }
        if (z || zzd != zzhuVar || (zzhuVar != null && zzhuVar.zze() + j < 0)) {
            zzil[] zzilVarArr = this.zza;
            for (int i = 0; i < 2; i++) {
                zzA(zzilVarArr[i]);
            }
            if (zzhuVar != null) {
                while (this.zzq.zzd() != zzhuVar) {
                    this.zzq.zza();
                }
                this.zzq.zzm(zzhuVar);
                zzhuVar.zzp(0L);
                zzB();
            }
        }
        if (zzhuVar != null) {
            this.zzq.zzm(zzhuVar);
            if (!zzhuVar.zzd) {
                zzhuVar.zzf = zzhuVar.zzf.zzb(j);
            } else if (zzhuVar.zze) {
                j = zzhuVar.zza.zze(j);
                zzhuVar.zza.zzh(j - this.zzm, false);
            }
            zzM(j);
            zzI();
        } else {
            this.zzq.zzi();
            zzM(j);
        }
        zzE(false);
        this.zzh.zzh(2);
        return j;
    }

    private final Pair<zzpz, Long> zzx(zzcd zzcdVar) {
        long j = 0;
        if (zzcdVar.zzo()) {
            return Pair.create(zzif.zzi(), 0L);
        }
        Pair<Object, Long> zzl = zzcdVar.zzl(this.zzk, this.zzl, zzcdVar.zzg(this.zzB), C1080C.TIME_UNSET);
        zzpz zzh = this.zzq.zzh(zzcdVar, zzl.first, 0L);
        j = ((Long) zzl.second).longValue();
        if (zzh.zzb()) {
            zzcdVar.zzn(zzh.zza, this.zzl);
            if (zzh.zzc == this.zzl.zzd(zzh.zzb)) {
                this.zzl.zzh();
            }
        }
        return Pair.create(zzh, Long.valueOf(j));
    }

    @Nullable
    public static Pair<Object, Long> zzy(zzcd zzcdVar, zzho zzhoVar, boolean z, int i, boolean z2, zzcc zzccVar, zzca zzcaVar) {
        Pair<Object, Long> zzl;
        zzcd zzcdVar2 = zzhoVar.zza;
        if (zzcdVar.zzo()) {
            return null;
        }
        zzcd zzcdVar3 = true == zzcdVar2.zzo() ? zzcdVar : zzcdVar2;
        try {
            zzl = zzcdVar3.zzl(zzccVar, zzcaVar, zzhoVar.zzb, zzhoVar.zzc);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (zzcdVar.equals(zzcdVar3)) {
            return zzl;
        }
        if (zzcdVar.zza(zzl.first) != -1) {
            return (!zzcdVar3.zzn(zzl.first, zzcaVar).zzg || zzcdVar3.zze(zzcaVar.zzd, zzccVar, 0L).zzo != zzcdVar3.zza(zzl.first)) ? zzl : zzcdVar.zzl(zzccVar, zzcaVar, zzcdVar.zzn(zzl.first, zzcaVar).zzd, zzhoVar.zzc);
        }
        Object zze = zze(zzccVar, zzcaVar, i, z2, zzl.first, zzcdVar3, zzcdVar);
        if (zze != null) {
            return zzcdVar.zzl(zzccVar, zzcaVar, zzcdVar.zzn(zze, zzcaVar).zzd, C1080C.TIME_UNSET);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    @androidx.annotation.CheckResult
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.google.android.gms.internal.ads.zzif zzz(com.google.android.gms.internal.ads.zzpz r17, long r18, long r20, long r22, boolean r24, int r25) {
        /*
            r16 = this;
            r0 = r16
            r2 = r17
            r5 = r20
            boolean r1 = r0.zzJ
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L21
            com.google.android.gms.internal.ads.zzif r1 = r0.zzt
            long r7 = r1.zzs
            int r1 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
            if (r1 != 0) goto L21
            com.google.android.gms.internal.ads.zzif r1 = r0.zzt
            com.google.android.gms.internal.ads.zzpz r1 = r1.zzb
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L1f
            goto L21
        L1f:
            r1 = 0
            goto L22
        L21:
            r1 = 1
        L22:
            r0.zzJ = r1
            r16.zzL()
            com.google.android.gms.internal.ads.zzif r1 = r0.zzt
            com.google.android.gms.internal.ads.zzch r7 = r1.zzh
            com.google.android.gms.internal.ads.zzsw r8 = r1.zzi
            java.util.List<com.google.android.gms.internal.ads.zzdd> r1 = r1.zzj
            com.google.android.gms.internal.ads.zzie r9 = r0.zzr
            boolean r9 = r9.zzi()
            if (r9 == 0) goto L96
            com.google.android.gms.internal.ads.zzhx r1 = r0.zzq
            com.google.android.gms.internal.ads.zzhu r1 = r1.zzd()
            if (r1 != 0) goto L42
            com.google.android.gms.internal.ads.zzch r7 = com.google.android.gms.internal.ads.zzch.zza
            goto L46
        L42:
            com.google.android.gms.internal.ads.zzch r7 = r1.zzg()
        L46:
            if (r1 != 0) goto L4b
            com.google.android.gms.internal.ads.zzsw r8 = r0.zze
            goto L4f
        L4b:
            com.google.android.gms.internal.ads.zzsw r8 = r1.zzi()
        L4f:
            com.google.android.gms.internal.ads.zzsb[] r9 = r8.zze
            com.google.android.gms.internal.ads.zzfsp r10 = new com.google.android.gms.internal.ads.zzfsp
            r10.<init>()
            int r11 = r9.length
            r12 = 0
            r13 = 0
        L59:
            if (r12 >= r11) goto L79
            r14 = r9[r12]
            if (r14 == 0) goto L76
            com.google.android.gms.internal.ads.zzab r14 = r14.zzd(r3)
            com.google.android.gms.internal.ads.zzdd r14 = r14.zzk
            if (r14 != 0) goto L72
            com.google.android.gms.internal.ads.zzdd r14 = new com.google.android.gms.internal.ads.zzdd
            com.google.android.gms.internal.ads.zzdc[] r15 = new com.google.android.gms.internal.ads.zzdc[r3]
            r14.<init>(r15)
            r10.zze(r14)
            goto L76
        L72:
            r10.zze(r14)
            r13 = 1
        L76:
            int r12 = r12 + 1
            goto L59
        L79:
            if (r13 == 0) goto L80
            com.google.android.gms.internal.ads.zzfss r3 = r10.zzf()
            goto L84
        L80:
            com.google.android.gms.internal.ads.zzfss r3 = com.google.android.gms.internal.ads.zzfss.zzo()
        L84:
            if (r1 == 0) goto L94
            com.google.android.gms.internal.ads.zzhv r4 = r1.zzf
            long r9 = r4.zzc
            int r11 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r11 == 0) goto L94
            com.google.android.gms.internal.ads.zzhv r4 = r4.zza(r5)
            r1.zzf = r4
        L94:
            r13 = r3
            goto Lad
        L96:
            com.google.android.gms.internal.ads.zzif r3 = r0.zzt
            com.google.android.gms.internal.ads.zzpz r3 = r3.zzb
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto Lac
            com.google.android.gms.internal.ads.zzch r1 = com.google.android.gms.internal.ads.zzch.zza
            com.google.android.gms.internal.ads.zzsw r3 = r0.zze
            com.google.android.gms.internal.ads.zzfss r4 = com.google.android.gms.internal.ads.zzfss.zzo()
            r11 = r1
            r12 = r3
            r13 = r4
            goto Laf
        Lac:
            r13 = r1
        Lad:
            r11 = r7
            r12 = r8
        Laf:
            if (r24 == 0) goto Lb8
            com.google.android.gms.internal.ads.zzhn r1 = r0.zzu
            r3 = r25
            r1.zzd(r3)
        Lb8:
            com.google.android.gms.internal.ads.zzif r1 = r0.zzt
            long r9 = r16.zzt()
            r2 = r17
            r3 = r18
            r5 = r20
            r7 = r22
            com.google.android.gms.internal.ads.zzif r1 = r1.zzb(r2, r3, r5, r7, r9, r11, r12, r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhp.zzz(com.google.android.gms.internal.ads.zzpz, long, long, long, boolean, int):com.google.android.gms.internal.ads.zzif");
    }

    /* JADX WARN: Code restructure failed: missing block: B:419:0x0865, code lost:
        if (zzac() != false) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x08f4, code lost:
        if (r2 == false) goto L456;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x044f A[Catch: all -> 0x04ed, TryCatch #7 {all -> 0x04ed, blocks: (B:179:0x0445, B:181:0x044f, B:183:0x0454, B:185:0x045b, B:186:0x045e, B:188:0x0465, B:190:0x046f, B:192:0x0477, B:196:0x047f, B:198:0x0489, B:200:0x0499, B:203:0x04a2, B:208:0x04b4, B:212:0x04be), top: B:571:0x0445 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0814 A[Catch: RuntimeException -> 0x0a70, IOException -> 0x0a9b, zzpd -> 0x0aa3, zzdj -> 0x0aab, zzbj -> 0x0ab3, zznc -> 0x0aca, zzgg -> 0x0ad3, TryCatch #6 {zzbj -> 0x0ab3, zzdj -> 0x0aab, zzgg -> 0x0ad3, zznc -> 0x0aca, zzpd -> 0x0aa3, IOException -> 0x0a9b, RuntimeException -> 0x0a70, blocks: (B:3:0x0006, B:4:0x0012, B:6:0x0017, B:7:0x001c, B:11:0x0023, B:13:0x0027, B:18:0x0034, B:19:0x003b, B:20:0x0043, B:24:0x004a, B:26:0x0053, B:28:0x0061, B:29:0x0069, B:30:0x0074, B:31:0x0088, B:32:0x00a0, B:33:0x00bc, B:35:0x00cb, B:36:0x00cf, B:37:0x00e0, B:39:0x00ef, B:40:0x010b, B:41:0x011e, B:42:0x0127, B:44:0x0139, B:45:0x013e, B:46:0x014e, B:48:0x015a, B:51:0x0165, B:52:0x016c, B:53:0x0179, B:57:0x0180, B:59:0x0188, B:61:0x018c, B:63:0x0191, B:65:0x0199, B:67:0x01a1, B:68:0x01a4, B:70:0x01a9, B:77:0x01b6, B:78:0x01b7, B:82:0x01be, B:84:0x01cc, B:85:0x01cf, B:86:0x01d4, B:88:0x01e4, B:89:0x01e7, B:90:0x01ec, B:92:0x0203, B:94:0x0207, B:96:0x0215, B:100:0x021f, B:102:0x0224, B:104:0x022a, B:108:0x0232, B:110:0x023a, B:112:0x025d, B:116:0x0266, B:118:0x0288, B:119:0x028b, B:120:0x028e, B:122:0x0292, B:124:0x02a2, B:126:0x02a8, B:127:0x02ac, B:129:0x02b0, B:130:0x02b5, B:131:0x02ba, B:132:0x02be, B:134:0x02c8, B:135:0x02db, B:137:0x02e6, B:138:0x02f3, B:140:0x02ff, B:141:0x030b, B:143:0x0317, B:145:0x033f, B:146:0x035f, B:147:0x0364, B:148:0x0376, B:155:0x0381, B:156:0x0382, B:157:0x0389, B:158:0x0391, B:159:0x03a6, B:161:0x03c8, B:163:0x03ef, B:167:0x0403, B:169:0x0413, B:171:0x042a, B:173:0x0433, B:205:0x04ab, B:206:0x04af, B:220:0x04df, B:225:0x04f2, B:226:0x0503, B:227:0x0504, B:229:0x0512, B:232:0x051c, B:234:0x052b, B:236:0x0537, B:238:0x0566, B:239:0x056d, B:240:0x0571, B:242:0x0575, B:243:0x057f, B:244:0x0582, B:247:0x058c, B:249:0x0592, B:252:0x0598, B:255:0x05a3, B:257:0x05a8, B:260:0x05b6, B:262:0x05bc, B:263:0x05c5, B:264:0x05c8, B:266:0x05d0, B:268:0x05de, B:270:0x05f0, B:272:0x05fa, B:275:0x0604, B:277:0x060c, B:278:0x060f, B:282:0x0616, B:284:0x0620, B:286:0x062a, B:288:0x063b, B:290:0x0641, B:291:0x064c, B:292:0x064f, B:294:0x0655, B:297:0x065a, B:299:0x065f, B:301:0x0667, B:303:0x066d, B:305:0x0673, B:309:0x0681, B:311:0x068d, B:312:0x0690, B:313:0x0693, B:315:0x069b, B:317:0x06a3, B:320:0x06a8, B:321:0x06b4, B:323:0x06b9, B:325:0x06c1, B:329:0x06d2, B:331:0x06d8, B:332:0x06f2, B:334:0x06f8, B:336:0x06fd, B:338:0x0702, B:340:0x0706, B:342:0x070c, B:344:0x0710, B:346:0x0718, B:348:0x071e, B:350:0x0728, B:353:0x072e, B:354:0x0731, B:355:0x077e, B:360:0x078d, B:362:0x0797, B:363:0x079e, B:365:0x07ae, B:366:0x07c4, B:368:0x07c9, B:371:0x07d2, B:373:0x07d9, B:377:0x07e2, B:379:0x07ec, B:385:0x07fb, B:387:0x0801, B:397:0x0814, B:398:0x0817, B:399:0x081b, B:400:0x0822, B:402:0x0828, B:406:0x0830, B:408:0x0838, B:410:0x083c, B:411:0x0847, B:413:0x084d, B:414:0x0856, B:416:0x085d, B:418:0x0861, B:423:0x086e, B:425:0x0872, B:427:0x0884, B:428:0x088a, B:430:0x0898, B:434:0x08a1, B:436:0x08ab, B:442:0x08b6, B:445:0x08d3, B:447:0x08de, B:448:0x08e2, B:450:0x08e9, B:452:0x08ed, B:456:0x08f6, B:458:0x0904, B:460:0x090c, B:462:0x0916, B:463:0x091b, B:464:0x0920, B:465:0x0925, B:466:0x0928, B:469:0x0930, B:471:0x0934, B:473:0x093c, B:475:0x094a, B:476:0x0951, B:477:0x0955, B:479:0x095b, B:481:0x0964, B:484:0x096b, B:485:0x0972, B:486:0x0973, B:488:0x097b, B:489:0x0981, B:491:0x0987, B:493:0x098e, B:495:0x0995, B:497:0x0999, B:500:0x09a1, B:501:0x09a9, B:502:0x09ac, B:506:0x09b3, B:507:0x09b9, B:509:0x09c0, B:511:0x09c6, B:512:0x0a21, B:513:0x0a29, B:514:0x0a31, B:518:0x0a38, B:519:0x0a40, B:523:0x0a5e), top: B:574:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x097b A[Catch: RuntimeException -> 0x0a70, IOException -> 0x0a9b, zzpd -> 0x0aa3, zzdj -> 0x0aab, zzbj -> 0x0ab3, zznc -> 0x0aca, zzgg -> 0x0ad3, TryCatch #6 {zzbj -> 0x0ab3, zzdj -> 0x0aab, zzgg -> 0x0ad3, zznc -> 0x0aca, zzpd -> 0x0aa3, IOException -> 0x0a9b, RuntimeException -> 0x0a70, blocks: (B:3:0x0006, B:4:0x0012, B:6:0x0017, B:7:0x001c, B:11:0x0023, B:13:0x0027, B:18:0x0034, B:19:0x003b, B:20:0x0043, B:24:0x004a, B:26:0x0053, B:28:0x0061, B:29:0x0069, B:30:0x0074, B:31:0x0088, B:32:0x00a0, B:33:0x00bc, B:35:0x00cb, B:36:0x00cf, B:37:0x00e0, B:39:0x00ef, B:40:0x010b, B:41:0x011e, B:42:0x0127, B:44:0x0139, B:45:0x013e, B:46:0x014e, B:48:0x015a, B:51:0x0165, B:52:0x016c, B:53:0x0179, B:57:0x0180, B:59:0x0188, B:61:0x018c, B:63:0x0191, B:65:0x0199, B:67:0x01a1, B:68:0x01a4, B:70:0x01a9, B:77:0x01b6, B:78:0x01b7, B:82:0x01be, B:84:0x01cc, B:85:0x01cf, B:86:0x01d4, B:88:0x01e4, B:89:0x01e7, B:90:0x01ec, B:92:0x0203, B:94:0x0207, B:96:0x0215, B:100:0x021f, B:102:0x0224, B:104:0x022a, B:108:0x0232, B:110:0x023a, B:112:0x025d, B:116:0x0266, B:118:0x0288, B:119:0x028b, B:120:0x028e, B:122:0x0292, B:124:0x02a2, B:126:0x02a8, B:127:0x02ac, B:129:0x02b0, B:130:0x02b5, B:131:0x02ba, B:132:0x02be, B:134:0x02c8, B:135:0x02db, B:137:0x02e6, B:138:0x02f3, B:140:0x02ff, B:141:0x030b, B:143:0x0317, B:145:0x033f, B:146:0x035f, B:147:0x0364, B:148:0x0376, B:155:0x0381, B:156:0x0382, B:157:0x0389, B:158:0x0391, B:159:0x03a6, B:161:0x03c8, B:163:0x03ef, B:167:0x0403, B:169:0x0413, B:171:0x042a, B:173:0x0433, B:205:0x04ab, B:206:0x04af, B:220:0x04df, B:225:0x04f2, B:226:0x0503, B:227:0x0504, B:229:0x0512, B:232:0x051c, B:234:0x052b, B:236:0x0537, B:238:0x0566, B:239:0x056d, B:240:0x0571, B:242:0x0575, B:243:0x057f, B:244:0x0582, B:247:0x058c, B:249:0x0592, B:252:0x0598, B:255:0x05a3, B:257:0x05a8, B:260:0x05b6, B:262:0x05bc, B:263:0x05c5, B:264:0x05c8, B:266:0x05d0, B:268:0x05de, B:270:0x05f0, B:272:0x05fa, B:275:0x0604, B:277:0x060c, B:278:0x060f, B:282:0x0616, B:284:0x0620, B:286:0x062a, B:288:0x063b, B:290:0x0641, B:291:0x064c, B:292:0x064f, B:294:0x0655, B:297:0x065a, B:299:0x065f, B:301:0x0667, B:303:0x066d, B:305:0x0673, B:309:0x0681, B:311:0x068d, B:312:0x0690, B:313:0x0693, B:315:0x069b, B:317:0x06a3, B:320:0x06a8, B:321:0x06b4, B:323:0x06b9, B:325:0x06c1, B:329:0x06d2, B:331:0x06d8, B:332:0x06f2, B:334:0x06f8, B:336:0x06fd, B:338:0x0702, B:340:0x0706, B:342:0x070c, B:344:0x0710, B:346:0x0718, B:348:0x071e, B:350:0x0728, B:353:0x072e, B:354:0x0731, B:355:0x077e, B:360:0x078d, B:362:0x0797, B:363:0x079e, B:365:0x07ae, B:366:0x07c4, B:368:0x07c9, B:371:0x07d2, B:373:0x07d9, B:377:0x07e2, B:379:0x07ec, B:385:0x07fb, B:387:0x0801, B:397:0x0814, B:398:0x0817, B:399:0x081b, B:400:0x0822, B:402:0x0828, B:406:0x0830, B:408:0x0838, B:410:0x083c, B:411:0x0847, B:413:0x084d, B:414:0x0856, B:416:0x085d, B:418:0x0861, B:423:0x086e, B:425:0x0872, B:427:0x0884, B:428:0x088a, B:430:0x0898, B:434:0x08a1, B:436:0x08ab, B:442:0x08b6, B:445:0x08d3, B:447:0x08de, B:448:0x08e2, B:450:0x08e9, B:452:0x08ed, B:456:0x08f6, B:458:0x0904, B:460:0x090c, B:462:0x0916, B:463:0x091b, B:464:0x0920, B:465:0x0925, B:466:0x0928, B:469:0x0930, B:471:0x0934, B:473:0x093c, B:475:0x094a, B:476:0x0951, B:477:0x0955, B:479:0x095b, B:481:0x0964, B:484:0x096b, B:485:0x0972, B:486:0x0973, B:488:0x097b, B:489:0x0981, B:491:0x0987, B:493:0x098e, B:495:0x0995, B:497:0x0999, B:500:0x09a1, B:501:0x09a9, B:502:0x09ac, B:506:0x09b3, B:507:0x09b9, B:509:0x09c0, B:511:0x09c6, B:512:0x0a21, B:513:0x0a29, B:514:0x0a31, B:518:0x0a38, B:519:0x0a40, B:523:0x0a5e), top: B:574:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0987 A[Catch: RuntimeException -> 0x0a70, IOException -> 0x0a9b, zzpd -> 0x0aa3, zzdj -> 0x0aab, zzbj -> 0x0ab3, zznc -> 0x0aca, zzgg -> 0x0ad3, TryCatch #6 {zzbj -> 0x0ab3, zzdj -> 0x0aab, zzgg -> 0x0ad3, zznc -> 0x0aca, zzpd -> 0x0aa3, IOException -> 0x0a9b, RuntimeException -> 0x0a70, blocks: (B:3:0x0006, B:4:0x0012, B:6:0x0017, B:7:0x001c, B:11:0x0023, B:13:0x0027, B:18:0x0034, B:19:0x003b, B:20:0x0043, B:24:0x004a, B:26:0x0053, B:28:0x0061, B:29:0x0069, B:30:0x0074, B:31:0x0088, B:32:0x00a0, B:33:0x00bc, B:35:0x00cb, B:36:0x00cf, B:37:0x00e0, B:39:0x00ef, B:40:0x010b, B:41:0x011e, B:42:0x0127, B:44:0x0139, B:45:0x013e, B:46:0x014e, B:48:0x015a, B:51:0x0165, B:52:0x016c, B:53:0x0179, B:57:0x0180, B:59:0x0188, B:61:0x018c, B:63:0x0191, B:65:0x0199, B:67:0x01a1, B:68:0x01a4, B:70:0x01a9, B:77:0x01b6, B:78:0x01b7, B:82:0x01be, B:84:0x01cc, B:85:0x01cf, B:86:0x01d4, B:88:0x01e4, B:89:0x01e7, B:90:0x01ec, B:92:0x0203, B:94:0x0207, B:96:0x0215, B:100:0x021f, B:102:0x0224, B:104:0x022a, B:108:0x0232, B:110:0x023a, B:112:0x025d, B:116:0x0266, B:118:0x0288, B:119:0x028b, B:120:0x028e, B:122:0x0292, B:124:0x02a2, B:126:0x02a8, B:127:0x02ac, B:129:0x02b0, B:130:0x02b5, B:131:0x02ba, B:132:0x02be, B:134:0x02c8, B:135:0x02db, B:137:0x02e6, B:138:0x02f3, B:140:0x02ff, B:141:0x030b, B:143:0x0317, B:145:0x033f, B:146:0x035f, B:147:0x0364, B:148:0x0376, B:155:0x0381, B:156:0x0382, B:157:0x0389, B:158:0x0391, B:159:0x03a6, B:161:0x03c8, B:163:0x03ef, B:167:0x0403, B:169:0x0413, B:171:0x042a, B:173:0x0433, B:205:0x04ab, B:206:0x04af, B:220:0x04df, B:225:0x04f2, B:226:0x0503, B:227:0x0504, B:229:0x0512, B:232:0x051c, B:234:0x052b, B:236:0x0537, B:238:0x0566, B:239:0x056d, B:240:0x0571, B:242:0x0575, B:243:0x057f, B:244:0x0582, B:247:0x058c, B:249:0x0592, B:252:0x0598, B:255:0x05a3, B:257:0x05a8, B:260:0x05b6, B:262:0x05bc, B:263:0x05c5, B:264:0x05c8, B:266:0x05d0, B:268:0x05de, B:270:0x05f0, B:272:0x05fa, B:275:0x0604, B:277:0x060c, B:278:0x060f, B:282:0x0616, B:284:0x0620, B:286:0x062a, B:288:0x063b, B:290:0x0641, B:291:0x064c, B:292:0x064f, B:294:0x0655, B:297:0x065a, B:299:0x065f, B:301:0x0667, B:303:0x066d, B:305:0x0673, B:309:0x0681, B:311:0x068d, B:312:0x0690, B:313:0x0693, B:315:0x069b, B:317:0x06a3, B:320:0x06a8, B:321:0x06b4, B:323:0x06b9, B:325:0x06c1, B:329:0x06d2, B:331:0x06d8, B:332:0x06f2, B:334:0x06f8, B:336:0x06fd, B:338:0x0702, B:340:0x0706, B:342:0x070c, B:344:0x0710, B:346:0x0718, B:348:0x071e, B:350:0x0728, B:353:0x072e, B:354:0x0731, B:355:0x077e, B:360:0x078d, B:362:0x0797, B:363:0x079e, B:365:0x07ae, B:366:0x07c4, B:368:0x07c9, B:371:0x07d2, B:373:0x07d9, B:377:0x07e2, B:379:0x07ec, B:385:0x07fb, B:387:0x0801, B:397:0x0814, B:398:0x0817, B:399:0x081b, B:400:0x0822, B:402:0x0828, B:406:0x0830, B:408:0x0838, B:410:0x083c, B:411:0x0847, B:413:0x084d, B:414:0x0856, B:416:0x085d, B:418:0x0861, B:423:0x086e, B:425:0x0872, B:427:0x0884, B:428:0x088a, B:430:0x0898, B:434:0x08a1, B:436:0x08ab, B:442:0x08b6, B:445:0x08d3, B:447:0x08de, B:448:0x08e2, B:450:0x08e9, B:452:0x08ed, B:456:0x08f6, B:458:0x0904, B:460:0x090c, B:462:0x0916, B:463:0x091b, B:464:0x0920, B:465:0x0925, B:466:0x0928, B:469:0x0930, B:471:0x0934, B:473:0x093c, B:475:0x094a, B:476:0x0951, B:477:0x0955, B:479:0x095b, B:481:0x0964, B:484:0x096b, B:485:0x0972, B:486:0x0973, B:488:0x097b, B:489:0x0981, B:491:0x0987, B:493:0x098e, B:495:0x0995, B:497:0x0999, B:500:0x09a1, B:501:0x09a9, B:502:0x09ac, B:506:0x09b3, B:507:0x09b9, B:509:0x09c0, B:511:0x09c6, B:512:0x0a21, B:513:0x0a29, B:514:0x0a31, B:518:0x0a38, B:519:0x0a40, B:523:0x0a5e), top: B:574:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:504:0x09b0  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x09c6 A[Catch: RuntimeException -> 0x0a70, IOException -> 0x0a9b, zzpd -> 0x0aa3, zzdj -> 0x0aab, zzbj -> 0x0ab3, zznc -> 0x0aca, zzgg -> 0x0ad3, TryCatch #6 {zzbj -> 0x0ab3, zzdj -> 0x0aab, zzgg -> 0x0ad3, zznc -> 0x0aca, zzpd -> 0x0aa3, IOException -> 0x0a9b, RuntimeException -> 0x0a70, blocks: (B:3:0x0006, B:4:0x0012, B:6:0x0017, B:7:0x001c, B:11:0x0023, B:13:0x0027, B:18:0x0034, B:19:0x003b, B:20:0x0043, B:24:0x004a, B:26:0x0053, B:28:0x0061, B:29:0x0069, B:30:0x0074, B:31:0x0088, B:32:0x00a0, B:33:0x00bc, B:35:0x00cb, B:36:0x00cf, B:37:0x00e0, B:39:0x00ef, B:40:0x010b, B:41:0x011e, B:42:0x0127, B:44:0x0139, B:45:0x013e, B:46:0x014e, B:48:0x015a, B:51:0x0165, B:52:0x016c, B:53:0x0179, B:57:0x0180, B:59:0x0188, B:61:0x018c, B:63:0x0191, B:65:0x0199, B:67:0x01a1, B:68:0x01a4, B:70:0x01a9, B:77:0x01b6, B:78:0x01b7, B:82:0x01be, B:84:0x01cc, B:85:0x01cf, B:86:0x01d4, B:88:0x01e4, B:89:0x01e7, B:90:0x01ec, B:92:0x0203, B:94:0x0207, B:96:0x0215, B:100:0x021f, B:102:0x0224, B:104:0x022a, B:108:0x0232, B:110:0x023a, B:112:0x025d, B:116:0x0266, B:118:0x0288, B:119:0x028b, B:120:0x028e, B:122:0x0292, B:124:0x02a2, B:126:0x02a8, B:127:0x02ac, B:129:0x02b0, B:130:0x02b5, B:131:0x02ba, B:132:0x02be, B:134:0x02c8, B:135:0x02db, B:137:0x02e6, B:138:0x02f3, B:140:0x02ff, B:141:0x030b, B:143:0x0317, B:145:0x033f, B:146:0x035f, B:147:0x0364, B:148:0x0376, B:155:0x0381, B:156:0x0382, B:157:0x0389, B:158:0x0391, B:159:0x03a6, B:161:0x03c8, B:163:0x03ef, B:167:0x0403, B:169:0x0413, B:171:0x042a, B:173:0x0433, B:205:0x04ab, B:206:0x04af, B:220:0x04df, B:225:0x04f2, B:226:0x0503, B:227:0x0504, B:229:0x0512, B:232:0x051c, B:234:0x052b, B:236:0x0537, B:238:0x0566, B:239:0x056d, B:240:0x0571, B:242:0x0575, B:243:0x057f, B:244:0x0582, B:247:0x058c, B:249:0x0592, B:252:0x0598, B:255:0x05a3, B:257:0x05a8, B:260:0x05b6, B:262:0x05bc, B:263:0x05c5, B:264:0x05c8, B:266:0x05d0, B:268:0x05de, B:270:0x05f0, B:272:0x05fa, B:275:0x0604, B:277:0x060c, B:278:0x060f, B:282:0x0616, B:284:0x0620, B:286:0x062a, B:288:0x063b, B:290:0x0641, B:291:0x064c, B:292:0x064f, B:294:0x0655, B:297:0x065a, B:299:0x065f, B:301:0x0667, B:303:0x066d, B:305:0x0673, B:309:0x0681, B:311:0x068d, B:312:0x0690, B:313:0x0693, B:315:0x069b, B:317:0x06a3, B:320:0x06a8, B:321:0x06b4, B:323:0x06b9, B:325:0x06c1, B:329:0x06d2, B:331:0x06d8, B:332:0x06f2, B:334:0x06f8, B:336:0x06fd, B:338:0x0702, B:340:0x0706, B:342:0x070c, B:344:0x0710, B:346:0x0718, B:348:0x071e, B:350:0x0728, B:353:0x072e, B:354:0x0731, B:355:0x077e, B:360:0x078d, B:362:0x0797, B:363:0x079e, B:365:0x07ae, B:366:0x07c4, B:368:0x07c9, B:371:0x07d2, B:373:0x07d9, B:377:0x07e2, B:379:0x07ec, B:385:0x07fb, B:387:0x0801, B:397:0x0814, B:398:0x0817, B:399:0x081b, B:400:0x0822, B:402:0x0828, B:406:0x0830, B:408:0x0838, B:410:0x083c, B:411:0x0847, B:413:0x084d, B:414:0x0856, B:416:0x085d, B:418:0x0861, B:423:0x086e, B:425:0x0872, B:427:0x0884, B:428:0x088a, B:430:0x0898, B:434:0x08a1, B:436:0x08ab, B:442:0x08b6, B:445:0x08d3, B:447:0x08de, B:448:0x08e2, B:450:0x08e9, B:452:0x08ed, B:456:0x08f6, B:458:0x0904, B:460:0x090c, B:462:0x0916, B:463:0x091b, B:464:0x0920, B:465:0x0925, B:466:0x0928, B:469:0x0930, B:471:0x0934, B:473:0x093c, B:475:0x094a, B:476:0x0951, B:477:0x0955, B:479:0x095b, B:481:0x0964, B:484:0x096b, B:485:0x0972, B:486:0x0973, B:488:0x097b, B:489:0x0981, B:491:0x0987, B:493:0x098e, B:495:0x0995, B:497:0x0999, B:500:0x09a1, B:501:0x09a9, B:502:0x09ac, B:506:0x09b3, B:507:0x09b9, B:509:0x09c0, B:511:0x09c6, B:512:0x0a21, B:513:0x0a29, B:514:0x0a31, B:518:0x0a38, B:519:0x0a40, B:523:0x0a5e), top: B:574:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0817 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.google.android.gms.internal.ads.zzdx, com.google.android.gms.internal.ads.zzte] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMessage(android.os.Message r49) {
        /*
            Method dump skipped, instructions count: 2908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhp.handleMessage(android.os.Message):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zza(zzbn zzbnVar) {
        this.zzh.zzb(16, zzbnVar).zza();
    }

    public final Looper zzb() {
        return this.zzj;
    }

    public final /* synthetic */ Boolean zzd() {
        return Boolean.valueOf(this.zzv);
    }

    @Override // com.google.android.gms.internal.ads.zzro
    public final /* bridge */ /* synthetic */ void zzg(zzpy zzpyVar) {
        this.zzh.zzb(9, zzpyVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzid
    public final void zzh() {
        this.zzh.zzh(22);
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final void zzi(zzpy zzpyVar) {
        this.zzh.zzb(8, zzpyVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzsu
    public final void zzj() {
        this.zzh.zzh(10);
    }

    public final void zzk() {
        this.zzh.zza(0).zza();
    }

    public final void zzl(zzcd zzcdVar, int i, long j) {
        this.zzh.zzb(3, new zzho(zzcdVar, i, j)).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzig
    public final synchronized void zzm(zzii zziiVar) {
        if (!this.zzv && this.zzi.isAlive()) {
            this.zzh.zzb(14, zziiVar).zza();
            return;
        }
        zziiVar.zzh(false);
    }

    public final void zzn(boolean z, int i) {
        this.zzh.zzc(1, z ? 1 : 0, i).zza();
    }

    public final void zzo() {
        this.zzh.zza(6).zza();
    }

    public final synchronized boolean zzp() {
        if (!this.zzv && this.zzi.isAlive()) {
            this.zzh.zzh(7);
            zzZ(new zzhg(this), 500L);
            return this.zzv;
        }
        return true;
    }

    public final void zzq(List<zzic> list, int i, long j, zzrq zzrqVar) {
        this.zzh.zzb(17, new zzhk(list, zzrqVar, i, j, null, null)).zza();
    }
}

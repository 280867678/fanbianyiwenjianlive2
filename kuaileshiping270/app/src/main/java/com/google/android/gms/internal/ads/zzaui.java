package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import com.google.android.exoplayer2.C1080C;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzaui implements zzaum, zzark, zzawg, zzauw {
    public long zzB;
    public int zzD;
    public boolean zzE;
    public boolean zzF;
    public final zzavz zzG;
    public final Uri zza;
    public final zzavw zzb;
    public final int zzc;
    public final Handler zzd;
    public final zzauj zze;
    public final zzaun zzf;
    public final long zzg;
    public final zzaug zzi;
    public zzaul zzo;
    public zzarq zzp;
    public boolean zzq;
    public boolean zzr;
    public boolean zzs;
    public boolean zzt;
    public int zzu;
    public zzavd zzv;
    public long zzw;
    public boolean[] zzx;
    public boolean[] zzy;
    public boolean zzz;
    public final zzawk zzh = new zzawk("Loader:ExtractorMediaPeriod");
    public final zzawo zzj = new zzawo();
    public final Runnable zzk = new zzaub(this);
    public final Runnable zzl = new zzauc(this);
    public final Handler zzm = new Handler();
    public long zzC = C1080C.TIME_UNSET;
    public final SparseArray<zzaux> zzn = new SparseArray<>();
    public long zzA = -1;

    public zzaui(Uri uri, zzavw zzavwVar, zzarj[] zzarjVarArr, int i, Handler handler, zzauj zzaujVar, zzaun zzaunVar, zzavz zzavzVar, String str, int i2, byte[] bArr) {
        this.zza = uri;
        this.zzb = zzavwVar;
        this.zzc = i;
        this.zzd = handler;
        this.zze = zzaujVar;
        this.zzf = zzaunVar;
        this.zzG = zzavzVar;
        this.zzg = i2;
        this.zzi = new zzaug(zzarjVarArr, this);
    }

    private final int zzC() {
        int size = this.zzn.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.zzn.valueAt(i2).zze();
        }
        return i;
    }

    private final long zzD() {
        int size = this.zzn.size();
        long j = Long.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            j = Math.max(j, this.zzn.valueAt(i).zzg());
        }
        return j;
    }

    private final void zzE(zzauf zzaufVar) {
        long j;
        if (this.zzA == -1) {
            j = zzaufVar.zzj;
            this.zzA = j;
        }
    }

    private final void zzF() {
        zzarq zzarqVar;
        zzauf zzaufVar = new zzauf(this, this.zza, this.zzb, this.zzi, this.zzj);
        if (this.zzr) {
            zzawm.zze(zzG());
            long j = this.zzw;
            if (j == C1080C.TIME_UNSET || this.zzC < j) {
                zzaufVar.zzd(this.zzp.zzb(this.zzC), this.zzC);
                this.zzC = C1080C.TIME_UNSET;
            } else {
                this.zzE = true;
                this.zzC = C1080C.TIME_UNSET;
                return;
            }
        }
        this.zzD = zzC();
        int i = this.zzc;
        if (i == -1) {
            i = (this.zzr && this.zzA == -1 && ((zzarqVar = this.zzp) == null || zzarqVar.zza() == C1080C.TIME_UNSET)) ? 6 : 3;
        }
        this.zzh.zza(zzaufVar, this, i);
    }

    private final boolean zzG() {
        return this.zzC != C1080C.TIME_UNSET;
    }

    public static /* bridge */ /* synthetic */ void zzp(zzaui zzauiVar) {
        if (!zzauiVar.zzF && !zzauiVar.zzr && zzauiVar.zzp != null && zzauiVar.zzq) {
            int size = zzauiVar.zzn.size();
            for (int i = 0; i < size; i++) {
                if (zzauiVar.zzn.valueAt(i).zzh() == null) {
                    return;
                }
            }
            zzauiVar.zzj.zzb();
            zzavc[] zzavcVarArr = new zzavc[size];
            zzauiVar.zzy = new boolean[size];
            zzauiVar.zzx = new boolean[size];
            zzauiVar.zzw = zzauiVar.zzp.zza();
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (i2 < size) {
                    zzapg zzh = zzauiVar.zzn.valueAt(i2).zzh();
                    zzavcVarArr[i2] = new zzavc(zzh);
                    String str = zzh.zzf;
                    if (!zzawr.zzb(str) && !zzawr.zza(str)) {
                        z = false;
                    }
                    zzauiVar.zzy[i2] = z;
                    zzauiVar.zzz = z | zzauiVar.zzz;
                    i2++;
                } else {
                    zzauiVar.zzv = new zzavd(zzavcVarArr);
                    zzauiVar.zzr = true;
                    zzauiVar.zzf.zze(new zzavb(zzauiVar.zzw, zzauiVar.zzp.zzc()), null);
                    zzauiVar.zzo.zzd(zzauiVar);
                    return;
                }
            }
        }
    }

    public final boolean zzA(int i) {
        return this.zzE || (!zzG() && this.zzn.valueAt(i).zzm());
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final long zzB(zzavh[] zzavhVarArr, boolean[] zArr, zzauy[] zzauyVarArr, boolean[] zArr2, long j) {
        zzavh zzavhVar;
        int i;
        zzawm.zze(this.zzr);
        for (int i2 = 0; i2 < zzavhVarArr.length; i2++) {
            zzauy zzauyVar = zzauyVarArr[i2];
            if (zzauyVar != null && (zzavhVarArr[i2] == null || !zArr[i2])) {
                i = ((zzauh) zzauyVar).zzb;
                zzawm.zze(this.zzx[i]);
                this.zzu--;
                this.zzx[i] = false;
                this.zzn.valueAt(i).zzi();
                zzauyVarArr[i2] = null;
            }
        }
        boolean z = false;
        for (int i3 = 0; i3 < zzavhVarArr.length; i3++) {
            if (zzauyVarArr[i3] == null && (zzavhVar = zzavhVarArr[i3]) != null) {
                zzavhVar.zzb();
                zzawm.zze(zzavhVar.zza(0) == 0);
                int zza = this.zzv.zza(zzavhVar.zzd());
                zzawm.zze(!this.zzx[zza]);
                this.zzu++;
                this.zzx[zza] = true;
                zzauyVarArr[i3] = new zzauh(this, zza);
                zArr2[i3] = true;
                z = true;
            }
        }
        if (!this.zzs) {
            int size = this.zzn.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (!this.zzx[i4]) {
                    this.zzn.valueAt(i4).zzi();
                }
            }
        }
        if (this.zzu == 0) {
            this.zzt = false;
            if (this.zzh.zzi()) {
                this.zzh.zzf();
            }
        } else if (!this.zzs ? j != 0 : z) {
            j = zzi(j);
            for (int i5 = 0; i5 < zzauyVarArr.length; i5++) {
                if (zzauyVarArr[i5] != null) {
                    zArr2[i5] = true;
                }
            }
        }
        this.zzs = true;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzaum, com.google.android.gms.internal.ads.zzava
    public final long zza() {
        if (this.zzu == 0) {
            return Long.MIN_VALUE;
        }
        return zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzark
    public final void zzb() {
        this.zzq = true;
        this.zzm.post(this.zzk);
    }

    @Override // com.google.android.gms.internal.ads.zzark
    public final zzars zzbq(int i, int i2) {
        zzaux zzauxVar = this.zzn.get(i);
        if (zzauxVar != null) {
            return zzauxVar;
        }
        zzaux zzauxVar2 = new zzaux(this.zzG, null);
        zzauxVar2.zzk(this);
        this.zzn.put(i, zzauxVar2);
        return zzauxVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzaum, com.google.android.gms.internal.ads.zzava
    public final boolean zzbr(long j) {
        if (this.zzE) {
            return false;
        }
        if (this.zzr && this.zzu == 0) {
            return false;
        }
        boolean zzc = this.zzj.zzc();
        if (this.zzh.zzi()) {
            return zzc;
        }
        zzF();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzark
    public final void zzc(zzarq zzarqVar) {
        this.zzp = zzarqVar;
        this.zzm.post(this.zzk);
    }

    @Override // com.google.android.gms.internal.ads.zzawg
    public final /* bridge */ /* synthetic */ int zzd(zzawi zzawiVar, long j, long j2, IOException iOException) {
        zzarq zzarqVar;
        zzauf zzaufVar = (zzauf) zzawiVar;
        zzE(zzaufVar);
        Handler handler = this.zzd;
        if (handler != null) {
            handler.post(new zzaue(this, iOException));
        }
        if (iOException instanceof zzave) {
            return 3;
        }
        int zzC = zzC();
        int i = this.zzD;
        if (this.zzA == -1 && ((zzarqVar = this.zzp) == null || zzarqVar.zza() == C1080C.TIME_UNSET)) {
            this.zzB = 0L;
            this.zzt = this.zzr;
            int size = this.zzn.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.zzn.valueAt(i2).zzj(!this.zzr || this.zzx[i2]);
            }
            zzaufVar.zzd(0L, 0L);
        }
        this.zzD = zzC();
        return zzC <= i ? 0 : 1;
    }

    public final int zze(int i, zzaph zzaphVar, zzarb zzarbVar, boolean z) {
        if (this.zzt || zzG()) {
            return -3;
        }
        return this.zzn.valueAt(i).zzf(zzaphVar, zzarbVar, z, this.zzE, this.zzB);
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final long zzg() {
        long j;
        if (this.zzE) {
            return Long.MIN_VALUE;
        }
        if (zzG()) {
            return this.zzC;
        }
        if (this.zzz) {
            int size = this.zzn.size();
            j = Long.MAX_VALUE;
            for (int i = 0; i < size; i++) {
                if (this.zzy[i]) {
                    j = Math.min(j, this.zzn.valueAt(i).zzg());
                }
            }
        } else {
            j = zzD();
        }
        return j == Long.MIN_VALUE ? this.zzB : j;
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final long zzh() {
        if (!this.zzt) {
            return C1080C.TIME_UNSET;
        }
        this.zzt = false;
        return this.zzB;
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final long zzi(long j) {
        if (true != this.zzp.zzc()) {
            j = 0;
        }
        this.zzB = j;
        int size = this.zzn.size();
        boolean zzG = true ^ zzG();
        int i = 0;
        while (true) {
            if (zzG) {
                if (i >= size) {
                    break;
                }
                if (this.zzx[i]) {
                    zzG = this.zzn.valueAt(i).zzn(j, false);
                }
                i++;
            } else {
                this.zzC = j;
                this.zzE = false;
                if (this.zzh.zzi()) {
                    this.zzh.zzf();
                } else {
                    for (int i2 = 0; i2 < size; i2++) {
                        this.zzn.valueAt(i2).zzj(this.zzx[i2]);
                    }
                }
            }
        }
        this.zzt = false;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final zzavd zzn() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final void zzq(long j) {
    }

    public final void zzr() throws IOException {
        this.zzh.zzg(Integer.MIN_VALUE);
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final void zzs() throws IOException {
        this.zzh.zzg(Integer.MIN_VALUE);
    }

    @Override // com.google.android.gms.internal.ads.zzawg
    public final /* bridge */ /* synthetic */ void zzt(zzawi zzawiVar, long j, long j2, boolean z) {
        zzE((zzauf) zzawiVar);
        if (!z && this.zzu > 0) {
            int size = this.zzn.size();
            for (int i = 0; i < size; i++) {
                this.zzn.valueAt(i).zzj(this.zzx[i]);
            }
            this.zzo.zzc(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzawg
    public final /* bridge */ /* synthetic */ void zzu(zzawi zzawiVar, long j, long j2) {
        zzE((zzauf) zzawiVar);
        this.zzE = true;
        if (this.zzw == C1080C.TIME_UNSET) {
            long zzD = zzD();
            long j3 = zzD == Long.MIN_VALUE ? 0L : zzD + 10000;
            this.zzw = j3;
            this.zzf.zze(new zzavb(j3, this.zzp.zzc()), null);
        }
        this.zzo.zzc(this);
    }

    @Override // com.google.android.gms.internal.ads.zzauw
    public final void zzv(zzapg zzapgVar) {
        this.zzm.post(this.zzk);
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final void zzw(zzaul zzaulVar, long j) {
        this.zzo = zzaulVar;
        this.zzj.zzc();
        zzF();
    }

    public final void zzx() {
        this.zzh.zzh(new zzaud(this, this.zzi));
        this.zzm.removeCallbacksAndMessages(null);
        this.zzF = true;
    }

    public final void zzy(int i, long j) {
        zzaux valueAt = this.zzn.valueAt(i);
        if (!this.zzE || j <= valueAt.zzg()) {
            valueAt.zzn(j, true);
        } else {
            valueAt.zzl();
        }
    }
}

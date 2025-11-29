package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.C1080C;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes6.dex */
public final class zzaoz implements zzaow {
    public final zzapl[] zza;
    public final zzavr zzb;
    public final zzavp zzc;
    public final Handler zzd;
    public final zzape zze;
    public final CopyOnWriteArraySet<zzaot> zzf;
    public final zzapq zzg;
    public final zzapp zzh;
    public boolean zzi;
    public boolean zzj;
    public int zzk;
    public int zzl;
    public int zzm;
    public boolean zzn;
    public zzapr zzo;
    public Object zzp;
    public zzavd zzq;
    public zzavp zzr;
    public zzapk zzs;
    public zzapb zzt;
    public long zzu;

    @SuppressLint({"HandlerLeak"})
    public zzaoz(zzapl[] zzaplVarArr, zzavr zzavrVar, zzcmd zzcmdVar, byte[] bArr) {
        String str = zzaxb.zze;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26);
        sb.append("Init ExoPlayerLib/2.4.2 [");
        sb.append(str);
        sb.append("]");
        sb.toString();
        this.zza = zzaplVarArr;
        if (zzavrVar != null) {
            this.zzb = zzavrVar;
            this.zzj = false;
            this.zzk = 1;
            this.zzf = new CopyOnWriteArraySet<>();
            this.zzc = new zzavp(new zzavh[2], null);
            this.zzo = zzapr.zza;
            this.zzg = new zzapq();
            this.zzh = new zzapp();
            this.zzq = zzavd.zza;
            this.zzr = this.zzc;
            this.zzs = zzapk.zza;
            this.zzd = new zzaoy(this, Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
            zzapb zzapbVar = new zzapb(0, 0L);
            this.zzt = zzapbVar;
            this.zze = new zzape(zzaplVarArr, zzavrVar, zzcmdVar, this.zzj, 0, this.zzd, zzapbVar, this, null);
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final int zza() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final long zzb() {
        if (this.zzo.zzh() || this.zzl > 0) {
            return this.zzu;
        }
        this.zzo.zzd(this.zzt.zza, this.zzh, false);
        return zzaor.zzb(0L) + zzaor.zzb(this.zzt.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final long zzc() {
        if (this.zzo.zzh() || this.zzl > 0) {
            return this.zzu;
        }
        this.zzo.zzd(this.zzt.zza, this.zzh, false);
        return zzaor.zzb(0L) + zzaor.zzb(this.zzt.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final long zzd() {
        if (this.zzo.zzh()) {
            return C1080C.TIME_UNSET;
        }
        zzapr zzaprVar = this.zzo;
        zzr();
        return zzaor.zzb(zzaprVar.zzg(0, this.zzg, false).zza);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zze(zzaot zzaotVar) {
        this.zzf.add(zzaotVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzf(zzaov... zzaovVarArr) {
        this.zze.zza(zzaovVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzg() {
        this.zze.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzh(zzauo zzauoVar) {
        if (!this.zzo.zzh() || this.zzp != null) {
            this.zzo = zzapr.zza;
            this.zzp = null;
            Iterator<zzaot> it = this.zzf.iterator();
            while (it.hasNext()) {
                it.next().zzf(this.zzo, this.zzp);
            }
        }
        if (this.zzi) {
            this.zzi = false;
            this.zzq = zzavd.zza;
            this.zzr = this.zzc;
            this.zzb.zzd(null);
            Iterator<zzaot> it2 = this.zzf.iterator();
            while (it2.hasNext()) {
                it2.next().zzg(this.zzq, this.zzr);
            }
        }
        this.zzm++;
        this.zze.zzg(zzauoVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzi() {
        this.zze.zzh();
        this.zzd.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzj(zzaot zzaotVar) {
        this.zzf.remove(zzaotVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzk(long j) {
        zzr();
        if (this.zzo.zzh() || this.zzo.zzc() > 0) {
            this.zzl++;
            if (!this.zzo.zzh()) {
                this.zzo.zzg(0, this.zzg, false);
                long zza = zzaor.zza(j);
                long j2 = this.zzo.zzd(0, this.zzh, false).zzc;
                if (j2 != C1080C.TIME_UNSET) {
                    int i = (zza > j2 ? 1 : (zza == j2 ? 0 : -1));
                }
            }
            this.zzu = j;
            this.zze.zzi(this.zzo, 0, zzaor.zza(j));
            Iterator<zzaot> it = this.zzf.iterator();
            while (it.hasNext()) {
                it.next().zze();
            }
            return;
        }
        throw new zzapi(this.zzo, 0, j);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzl(zzaov... zzaovVarArr) {
        this.zze.zzj(zzaovVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzm(int i) {
        this.zze.zzk(i);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzn(int i) {
        this.zze.zzl(i);
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzo(boolean z) {
        if (this.zzj != z) {
            this.zzj = z;
            this.zze.zzm(z);
            Iterator<zzaot> it = this.zzf.iterator();
            while (it.hasNext()) {
                it.next().zzd(z, this.zzk);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final void zzp() {
        this.zze.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzaow
    public final boolean zzq() {
        return this.zzj;
    }

    public final int zzr() {
        if (!this.zzo.zzh() && this.zzl <= 0) {
            this.zzo.zzd(this.zzt.zza, this.zzh, false);
        }
        return 0;
    }

    public final void zzs(Message message) {
        boolean z = true;
        switch (message.what) {
            case 0:
                this.zzm--;
                return;
            case 1:
                this.zzk = message.arg1;
                Iterator<zzaot> it = this.zzf.iterator();
                while (it.hasNext()) {
                    it.next().zzd(this.zzj, this.zzk);
                }
                return;
            case 2:
                if (message.arg1 == 0) {
                    z = false;
                }
                this.zzn = z;
                Iterator<zzaot> it2 = this.zzf.iterator();
                while (it2.hasNext()) {
                    it2.next().zza(this.zzn);
                }
                return;
            case 3:
                if (this.zzm == 0) {
                    zzavs zzavsVar = (zzavs) message.obj;
                    this.zzi = true;
                    this.zzq = zzavsVar.zza;
                    this.zzr = zzavsVar.zzb;
                    this.zzb.zzd(zzavsVar.zzc);
                    Iterator<zzaot> it3 = this.zzf.iterator();
                    while (it3.hasNext()) {
                        it3.next().zzg(this.zzq, this.zzr);
                    }
                    return;
                }
                return;
            case 4:
                int i = this.zzl - 1;
                this.zzl = i;
                if (i == 0) {
                    this.zzt = (zzapb) message.obj;
                    if (message.arg1 != 0) {
                        Iterator<zzaot> it4 = this.zzf.iterator();
                        while (it4.hasNext()) {
                            it4.next().zze();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (this.zzl == 0) {
                    this.zzt = (zzapb) message.obj;
                    Iterator<zzaot> it5 = this.zzf.iterator();
                    while (it5.hasNext()) {
                        it5.next().zze();
                    }
                    return;
                }
                return;
            case 6:
                zzapd zzapdVar = (zzapd) message.obj;
                this.zzl -= zzapdVar.zzd;
                if (this.zzm == 0) {
                    this.zzo = zzapdVar.zza;
                    this.zzp = zzapdVar.zzb;
                    this.zzt = zzapdVar.zzc;
                    Iterator<zzaot> it6 = this.zzf.iterator();
                    while (it6.hasNext()) {
                        it6.next().zzf(this.zzo, this.zzp);
                    }
                    return;
                }
                return;
            case 7:
                zzapk zzapkVar = (zzapk) message.obj;
                if (!this.zzs.equals(zzapkVar)) {
                    this.zzs = zzapkVar;
                    Iterator<zzaot> it7 = this.zzf.iterator();
                    while (it7.hasNext()) {
                        it7.next().zzb(zzapkVar);
                    }
                    return;
                }
                return;
            case 8:
                zzaos zzaosVar = (zzaos) message.obj;
                Iterator<zzaot> it8 = this.zzf.iterator();
                while (it8.hasNext()) {
                    it8.next().zzc(zzaosVar);
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }
}

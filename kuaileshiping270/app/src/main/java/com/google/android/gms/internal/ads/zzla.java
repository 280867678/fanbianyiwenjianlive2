package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes6.dex */
public final class zzla {
    public final zzca zza;
    public zzfss<zzpz> zzb = zzfss.zzo();
    public zzfsw<zzpz, zzcd> zzc = zzfsw.zzd();
    @Nullable
    public zzpz zzd;
    public zzpz zze;
    public zzpz zzf;

    public zzla(zzca zzcaVar) {
        this.zza = zzcaVar;
    }

    @Nullable
    public static zzpz zzj(zzbw zzbwVar, zzfss<zzpz> zzfssVar, @Nullable zzpz zzpzVar, zzca zzcaVar) {
        zzcd zzm = zzbwVar.zzm();
        int zzh = zzbwVar.zzh();
        Object zzf = zzm.zzo() ? null : zzm.zzf(zzh);
        int zzb = (zzbwVar.zzp() || zzm.zzo()) ? -1 : zzm.zzd(zzh, zzcaVar, false).zzb(zzk.zzc(zzbwVar.zzk()));
        for (int i = 0; i < zzfssVar.size(); i++) {
            zzpz zzpzVar2 = zzfssVar.get(i);
            if (zzm(zzpzVar2, zzf, zzbwVar.zzp(), zzbwVar.zze(), zzbwVar.zzf(), zzb)) {
                return zzpzVar2;
            }
        }
        if (zzfssVar.isEmpty() && zzpzVar != null) {
            if (zzm(zzpzVar, zzf, zzbwVar.zzp(), zzbwVar.zze(), zzbwVar.zzf(), zzb)) {
                return zzpzVar;
            }
        }
        return null;
    }

    private final void zzk(zzfsv<zzpz, zzcd> zzfsvVar, @Nullable zzpz zzpzVar, zzcd zzcdVar) {
        if (zzpzVar != null) {
            if (zzcdVar.zza(zzpzVar.zza) != -1) {
                zzfsvVar.zza(zzpzVar, zzcdVar);
                return;
            }
            zzcd zzcdVar2 = this.zzc.get(zzpzVar);
            if (zzcdVar2 != null) {
                zzfsvVar.zza(zzpzVar, zzcdVar2);
            }
        }
    }

    private final void zzl(zzcd zzcdVar) {
        zzfsv<zzpz, zzcd> zzfsvVar = new zzfsv<>();
        if (this.zzb.isEmpty()) {
            zzk(zzfsvVar, this.zze, zzcdVar);
            if (!zzfqc.zza(this.zzf, this.zze)) {
                zzk(zzfsvVar, this.zzf, zzcdVar);
            }
            if (!zzfqc.zza(this.zzd, this.zze) && !zzfqc.zza(this.zzd, this.zzf)) {
                zzk(zzfsvVar, this.zzd, zzcdVar);
            }
        } else {
            for (int i = 0; i < this.zzb.size(); i++) {
                zzk(zzfsvVar, this.zzb.get(i), zzcdVar);
            }
            if (!this.zzb.contains(this.zzd)) {
                zzk(zzfsvVar, this.zzd, zzcdVar);
            }
        }
        this.zzc = zzfsvVar.zzc();
    }

    public static boolean zzm(zzpz zzpzVar, @Nullable Object obj, boolean z, int i, int i2, int i3) {
        if (!zzpzVar.zza.equals(obj)) {
            return false;
        }
        if (z) {
            if (!(zzpzVar.zzb == i && zzpzVar.zzc == i2)) {
                return false;
            }
        } else if (!(zzpzVar.zzb == -1 && zzpzVar.zze == i3)) {
            return false;
        }
        return true;
    }

    @Nullable
    public final zzcd zza(zzpz zzpzVar) {
        return this.zzc.get(zzpzVar);
    }

    @Nullable
    public final zzpz zzb() {
        return this.zzd;
    }

    @Nullable
    public final zzpz zzc() {
        zzpz zzpzVar;
        zzpz next;
        if (this.zzb.isEmpty()) {
            return null;
        }
        zzfss<zzpz> zzfssVar = this.zzb;
        if (!(zzfssVar instanceof List)) {
            Iterator<zzpz> it = zzfssVar.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            zzpzVar = next;
        } else if (!zzfssVar.isEmpty()) {
            zzpzVar = zzfssVar.get(zzfssVar.size() - 1);
        } else {
            throw new NoSuchElementException();
        }
        return zzpzVar;
    }

    @Nullable
    public final zzpz zzd() {
        return this.zze;
    }

    @Nullable
    public final zzpz zze() {
        return this.zzf;
    }

    public final void zzg(zzbw zzbwVar) {
        this.zzd = zzj(zzbwVar, this.zzb, this.zze, this.zza);
    }

    public final void zzh(List<zzpz> list, @Nullable zzpz zzpzVar, zzbw zzbwVar) {
        this.zzb = zzfss.zzm(list);
        if (!list.isEmpty()) {
            this.zze = list.get(0);
            if (zzpzVar != null) {
                this.zzf = zzpzVar;
            } else {
                throw null;
            }
        }
        if (this.zzd == null) {
            this.zzd = zzj(zzbwVar, this.zzb, this.zze, this.zza);
        }
        zzl(zzbwVar.zzm());
    }

    public final void zzi(zzbw zzbwVar) {
        this.zzd = zzj(zzbwVar, this.zzb, this.zze, this.zza);
        zzl(zzbwVar.zzm());
    }
}

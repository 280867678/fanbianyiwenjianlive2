package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzge implements zzht {
    public final zziv zza;
    public final zzgd zzb;
    @Nullable
    public zzil zzc;
    @Nullable
    public zzht zzd;
    public boolean zze = true;
    public boolean zzf;

    public zzge(zzgd zzgdVar, zzdz zzdzVar) {
        this.zzb = zzgdVar;
        this.zza = new zziv(zzdzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final long zza() {
        throw null;
    }

    public final long zzb(boolean z) {
        zzil zzilVar = this.zzc;
        if (zzilVar == null || zzilVar.zzL() || (!this.zzc.zzM() && (z || this.zzc.zzF()))) {
            this.zze = true;
            if (this.zzf) {
                this.zza.zzd();
            }
        } else {
            zzht zzhtVar = this.zzd;
            if (zzhtVar != null) {
                long zza = zzhtVar.zza();
                if (this.zze) {
                    if (zza < this.zza.zza()) {
                        this.zza.zze();
                    } else {
                        this.zze = false;
                        if (this.zzf) {
                            this.zza.zzd();
                        }
                    }
                }
                this.zza.zzb(zza);
                zzbn zzc = zzhtVar.zzc();
                if (!zzc.equals(this.zza.zzc())) {
                    this.zza.zzg(zzc);
                    this.zzb.zza(zzc);
                }
            } else {
                throw null;
            }
        }
        if (this.zze) {
            return this.zza.zza();
        }
        zzht zzhtVar2 = this.zzd;
        if (zzhtVar2 != null) {
            return zzhtVar2.zza();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final zzbn zzc() {
        zzht zzhtVar = this.zzd;
        return zzhtVar != null ? zzhtVar.zzc() : this.zza.zzc();
    }

    public final void zzd(zzil zzilVar) {
        if (zzilVar == this.zzc) {
            this.zzd = null;
            this.zzc = null;
            this.zze = true;
        }
    }

    public final void zze(zzil zzilVar) throws zzgg {
        zzht zzhtVar;
        zzht zzi = zzilVar.zzi();
        if (zzi != null && zzi != (zzhtVar = this.zzd)) {
            if (zzhtVar == null) {
                this.zzd = zzi;
                this.zzc = zzilVar;
                zzi.zzg(this.zza.zzc());
                return;
            }
            throw zzgg.zzd(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void zzf(long j) {
        this.zza.zzb(j);
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final void zzg(zzbn zzbnVar) {
        zzht zzhtVar = this.zzd;
        if (zzhtVar != null) {
            zzhtVar.zzg(zzbnVar);
            zzbnVar = this.zzd.zzc();
        }
        this.zza.zzg(zzbnVar);
    }

    public final void zzh() {
        this.zzf = true;
        this.zza.zzd();
    }

    public final void zzi() {
        this.zzf = false;
        this.zza.zze();
    }
}

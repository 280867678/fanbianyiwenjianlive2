package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzaz {
    public static final zzaz zza = new zzaf().zzc();
    public static final zzj<zzaz> zzb = zzad.zza;
    public final String zzc;
    @Nullable
    public final zzau zzd;
    @Nullable
    @Deprecated
    public final zzaw zze;
    public final zzas zzf;
    public final zzbe zzg;
    public final zzaj zzh;
    @Deprecated
    public final zzal zzi;

    public /* synthetic */ zzaz(String str, zzal zzalVar, zzaw zzawVar, zzas zzasVar, zzbe zzbeVar, zzay zzayVar) {
        this.zzc = str;
        this.zzd = zzawVar;
        this.zze = zzawVar;
        this.zzf = zzasVar;
        this.zzg = zzbeVar;
        this.zzh = zzalVar;
        this.zzi = zzalVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaz)) {
            return false;
        }
        zzaz zzazVar = (zzaz) obj;
        return zzfn.zzP(this.zzc, zzazVar.zzc) && this.zzh.equals(zzazVar.zzh) && zzfn.zzP(this.zzd, zzazVar.zzd) && zzfn.zzP(this.zzf, zzazVar.zzf) && zzfn.zzP(this.zzg, zzazVar.zzg);
    }

    public final int hashCode() {
        int hashCode = this.zzc.hashCode() * 31;
        zzau zzauVar = this.zzd;
        return ((((((hashCode + (zzauVar != null ? zzauVar.hashCode() : 0)) * 31) + this.zzf.hashCode()) * 31) + this.zzh.hashCode()) * 31) + this.zzg.hashCode();
    }
}

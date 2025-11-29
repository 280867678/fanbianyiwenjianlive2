package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzdea;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzfay<R extends zzdea<? extends zzdav>> {
    public final zzffn zza;
    public final R zzb;
    public final Executor zzc;
    public zzfax zzd;

    public zzfay(zzffn zzffnVar, R r, Executor executor) {
        this.zza = zzffnVar;
        this.zzb = r;
        this.zzc = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public final zzffx zze() {
        zzfef zzg = this.zzb.zzg();
        return this.zza.zzc(zzg.zzd, zzg.zzf, zzg.zzj);
    }

    public final zzfxa<zzfax> zzc() {
        zzfxa zzfxaVar;
        zzfax zzfaxVar = this.zzd;
        if (zzfaxVar != null) {
            return zzfwq.zzi(zzfaxVar);
        }
        if (!zzbnc.zza.zze().booleanValue()) {
            zzfax zzfaxVar2 = new zzfax(null, zze(), null);
            this.zzd = zzfaxVar2;
            zzfxaVar = zzfwq.zzi(zzfaxVar2);
        } else {
            zzfxaVar = zzfwq.zzf(zzfwq.zzm(zzfwh.zzw(this.zzb.zzb().zze(this.zza.zza())), new zzfav(this), this.zzc), zzeeg.class, new zzfau(this), this.zzc);
        }
        return zzfwq.zzm(zzfxaVar, zzfat.zza, this.zzc);
    }
}

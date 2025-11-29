package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final class zzeuy implements zzevn<zzeuz> {
    public final zzchh zza;
    public final zzfxb zzb;
    public final Context zzc;

    public zzeuy(zzchh zzchhVar, zzfxb zzfxbVar, Context context) {
        this.zza = zzchhVar;
        this.zzb = zzfxbVar;
        this.zzc = context;
    }

    public final /* synthetic */ zzeuz zza() throws Exception {
        if (!this.zza.zzu(this.zzc)) {
            return new zzeuz(null, null, null, null, null);
        }
        String zze = this.zza.zze(this.zzc);
        String str = zze == null ? "" : zze;
        String zzc = this.zza.zzc(this.zzc);
        String str2 = zzc == null ? "" : zzc;
        String zza = this.zza.zza(this.zzc);
        String str3 = zza == null ? "" : zza;
        String zzb = this.zza.zzb(this.zzc);
        return new zzeuz(str, str2, str3, zzb == null ? "" : zzb, "TIME_OUT".equals(str2) ? (Long) zzbgq.zzc().zzb(zzblj.zzaa) : null);
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzeuz> zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeux
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzeuy.this.zza();
            }
        });
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.common.util.Clock;

/* loaded from: classes6.dex */
public final class zzcgp extends zzchi {
    public final Clock zzb;
    public final zzcgp zzc = this;
    public final zzgqe<Context> zzd;
    public final zzgqe<zzg> zze;
    public final zzgqe<zzchh> zzf;
    public final zzgqe<zzcgg> zzg;
    public final zzgqe<Clock> zzh;
    public final zzgqe<zzcgi> zzi;
    public final zzgqe<zzcgk> zzj;
    public final zzgqe<zzchm> zzk;

    public /* synthetic */ zzcgp(Context context, Clock clock, zzg zzgVar, zzchh zzchhVar, zzcgo zzcgoVar) {
        this.zzb = clock;
        this.zzd = zzgps.zza(context);
        this.zze = zzgps.zza(zzgVar);
        zzgpr zza = zzgps.zza(zzchhVar);
        this.zzf = zza;
        this.zzg = zzgpq.zzc(new zzcgh(this.zzd, this.zze, zza));
        zzgpr zza2 = zzgps.zza(clock);
        this.zzh = zza2;
        zzgqe<zzcgi> zzc = zzgpq.zzc(new zzcgj(zza2, this.zze, this.zzf));
        this.zzi = zzc;
        zzcgl zzcglVar = new zzcgl(this.zzh, zzc);
        this.zzj = zzcglVar;
        this.zzk = zzgpq.zzc(new zzchn(this.zzd, zzcglVar));
    }

    @Override // com.google.android.gms.internal.ads.zzchi
    public final zzcgg zza() {
        return this.zzg.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzchi
    public final zzcgk zzb() {
        return new zzcgk(this.zzb, this.zzi.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzchi
    public final zzchm zzc() {
        return this.zzk.zzb();
    }
}

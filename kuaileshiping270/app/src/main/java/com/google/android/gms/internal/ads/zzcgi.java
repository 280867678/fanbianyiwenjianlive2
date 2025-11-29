package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.common.util.Clock;

/* loaded from: classes6.dex */
public final class zzcgi {
    public final Clock zza;
    public final zzg zzb;
    public final zzchh zzc;

    public zzcgi(Clock clock, zzg zzgVar, zzchh zzchhVar) {
        this.zza = clock;
        this.zzb = zzgVar;
        this.zzc = zzchhVar;
    }

    public final void zza() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzal)).booleanValue()) {
            this.zzc.zzt();
        }
    }

    public final void zzb(int i, long j) {
        if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzak)).booleanValue()) {
            if (j - this.zzb.zze() < 0) {
                zze.zza("Receiving npa decision in the past, ignoring.");
                return;
            }
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzal)).booleanValue()) {
                this.zzb.zzG(-1);
                this.zzb.zzH(j);
            } else {
                this.zzb.zzG(i);
                this.zzb.zzH(j);
            }
            zza();
        }
    }
}

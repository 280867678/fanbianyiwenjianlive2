package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzerb implements zzevn<zzevm<Bundle>> {
    public final Executor zza;
    public final zzcik zzb;

    public zzerb(Executor executor, zzcik zzcikVar) {
        this.zza = executor;
        this.zzb = zzcikVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzevm<Bundle>> zzb() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbT)).booleanValue()) {
            return zzfwq.zzi(null);
        }
        return zzfwq.zzm(this.zzb.zzj(), zzera.zza, this.zza);
    }
}

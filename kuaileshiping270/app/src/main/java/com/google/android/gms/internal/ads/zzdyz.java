package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.Executor;

@Deprecated
/* loaded from: classes6.dex */
public final class zzdyz {
    public final zzdze zza;
    public final Executor zzb;
    public final Map<String, String> zzc;

    public zzdyz(zzdze zzdzeVar, Executor executor) {
        this.zza = zzdzeVar;
        this.zzc = zzdzeVar.zza();
        this.zzb = executor;
    }

    public final zzdyy zza() {
        zzdyy zzdyyVar = new zzdyy(this);
        zzdyy.zza(zzdyyVar);
        return zzdyyVar;
    }
}

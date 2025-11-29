package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzcxm implements zzgpr<Set<zzdlw<zzaya>>> {
    public final zzgqe<zzcxf> zza;
    public final zzgqe<Executor> zzb;
    public final zzgqe<JSONObject> zzc;

    public zzcxm(zzgqe<zzcxf> zzgqeVar, zzgqe<Executor> zzgqeVar2, zzgqe<JSONObject> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        zzcxf zzb = this.zza.zzb();
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        if (this.zzc.zzb() == null) {
            set = Collections.emptySet();
        } else {
            set = Collections.singleton(new zzdlw(zzb, zzfxbVar));
        }
        zzgpz.zzb(set);
        return set;
    }
}

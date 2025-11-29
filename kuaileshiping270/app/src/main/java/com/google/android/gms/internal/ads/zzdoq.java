package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzdoq implements zzgpr<Set<String>> {
    public final zzgqe<zzdqn> zza;

    public zzdoq(zzgqe<zzdqn> zzgqeVar) {
        this.zza = zzgqeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        if (((zzdon) this.zza).zza().zze() != null) {
            set = Collections.singleton("banner");
        } else {
            set = Collections.emptySet();
        }
        zzgpz.zzb(set);
        return set;
    }
}

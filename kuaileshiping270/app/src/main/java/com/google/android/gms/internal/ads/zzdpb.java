package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzdpb implements zzbrt<Object> {
    public final WeakReference<zzdpc> zza;

    public /* synthetic */ zzdpb(zzdpc zzdpcVar, zzdpa zzdpaVar) {
        this.zza = new WeakReference<>(zzdpcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final void zza(Object obj, Map<String, String> map) {
        zzdpc zzdpcVar = this.zza.get();
        if (zzdpcVar != null) {
            zzdpc.zzb(zzdpcVar).zza();
        }
    }
}

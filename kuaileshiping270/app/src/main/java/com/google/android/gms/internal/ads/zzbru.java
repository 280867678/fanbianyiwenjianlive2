package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzbru implements zzbrt<Object> {
    public final zzebt zza;

    public zzbru(zzebt zzebtVar) {
        Preconditions.checkNotNull(zzebtVar, "The Inspector Manager must not be null");
        this.zza = zzebtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final void zza(Object obj, Map<String, String> map) {
        if (map != null && map.containsKey("extras")) {
            long j = Long.MAX_VALUE;
            if (map.containsKey("expires")) {
                try {
                    j = Long.parseLong(map.get("expires"));
                } catch (NumberFormatException unused) {
                }
            }
            this.zza.zzh(map.get("extras"), j);
        }
    }
}

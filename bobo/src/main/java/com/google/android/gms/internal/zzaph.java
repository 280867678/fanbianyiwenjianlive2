package com.google.android.gms.internal;

import com.google.android.gms.analytics.zzh;
import com.google.android.gms.common.internal.zzbq;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class zzaph extends zzh<zzaph> {
    private final Map<String, Object> zzbsr = new HashMap();

    public final void set(String str, String str2) {
        zzbq.zzgm(str);
        if (str != null && str.startsWith("&")) {
            str = str.substring(1);
        }
        zzbq.zzh(str, "Name can not be empty or \"&\"");
        this.zzbsr.put(str, str2);
    }

    public final String toString() {
        return zzl(this.zzbsr);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.analytics.zzh] */
    @Override // com.google.android.gms.analytics.zzh
    public final /* synthetic */ void zzb(zzaph zzaph) {
        zzaph zzaph2 = zzaph;
        zzbq.checkNotNull(zzaph2);
        zzaph2.zzbsr.putAll(this.zzbsr);
    }

    public final Map<String, Object> zzvt() {
        return Collections.unmodifiableMap(this.zzbsr);
    }
}

package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzg;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzcvt implements zzcvr {
    public final zzg zza;

    public zzcvt(zzg zzgVar) {
        this.zza = zzgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcvr
    public final void zza(Map<String, String> map) {
        this.zza.zzv(Boolean.parseBoolean(map.get("content_url_opted_out")));
    }
}

package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes6.dex */
public final class zzbqu implements zzbrt<Object> {
    public final zzbqv zza;

    public zzbqu(zzbqv zzbqvVar) {
        this.zza = zzbqvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final void zza(Object obj, Map<String, String> map) {
        String str = map.get("name");
        if (str == null) {
            zzciz.zzj("App event with no name parameter.");
        } else {
            this.zza.zzbL(str, map.get("info"));
        }
    }
}

package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzcwj implements zzcvr {
    public final zzebt zza;

    public zzcwj(zzebt zzebtVar) {
        this.zza = zzebtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcvr
    public final void zza(Map<String, String> map) {
        String str = map.get("test_mode_enabled");
        if (!TextUtils.isEmpty(str)) {
            this.zza.zzl(str.equals("true"));
        }
    }
}

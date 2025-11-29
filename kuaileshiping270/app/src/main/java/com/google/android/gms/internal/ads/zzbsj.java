package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzbsj implements zzbrt<Object> {
    public final zzbsi zza;

    public zzbsj(zzbsi zzbsiVar) {
        this.zza = zzbsiVar;
    }

    public static void zzb(zzcop zzcopVar, zzbsi zzbsiVar) {
        zzcopVar.zzaf("/reward", new zzbsj(zzbsiVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final void zza(Object obj, Map<String, String> map) {
        String str = map.get("action");
        if ("grant".equals(str)) {
            zzces zzcesVar = null;
            try {
                int parseInt = Integer.parseInt(map.get("amount"));
                String str2 = map.get("type");
                if (!TextUtils.isEmpty(str2)) {
                    zzcesVar = new zzces(str2, parseInt);
                }
            } catch (NumberFormatException e) {
                zzciz.zzk("Unable to parse reward amount.", e);
            }
            this.zza.zza(zzcesVar);
        } else if ("video_start".equals(str)) {
            this.zza.zzc();
        } else if ("video_complete".equals(str)) {
            this.zza.zzb();
        }
    }
}

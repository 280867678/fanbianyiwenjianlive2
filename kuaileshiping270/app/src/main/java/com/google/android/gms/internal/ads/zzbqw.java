package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.core.app.NotificationCompatJellybean;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzbqw implements zzbrt<zzcop> {
    @Override // com.google.android.gms.internal.ads.zzbrt
    public final /* bridge */ /* synthetic */ void zza(zzcop zzcopVar, Map map) {
        zzcop zzcopVar2 = zzcopVar;
        String str = (String) map.get("action");
        if ("tick".equals(str)) {
            String str2 = (String) map.get(NotificationCompatJellybean.KEY_LABEL);
            String str3 = (String) map.get("start_label");
            String str4 = (String) map.get("timestamp");
            if (TextUtils.isEmpty(str2)) {
                zzciz.zzj("No label given for CSI tick.");
            } else if (TextUtils.isEmpty(str4)) {
                zzciz.zzj("No timestamp given for CSI tick.");
            } else {
                try {
                    long elapsedRealtime = zzt.zzA().elapsedRealtime() + (Long.parseLong(str4) - zzt.zzA().currentTimeMillis());
                    if (true == TextUtils.isEmpty(str3)) {
                        str3 = "native:view_load";
                    }
                    zzcopVar2.zzo().zzc(str2, str3, elapsedRealtime);
                } catch (NumberFormatException e) {
                    zzciz.zzk("Malformed timestamp for CSI tick.", e);
                }
            }
        } else if ("experiment".equals(str)) {
            String str5 = (String) map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
            if (TextUtils.isEmpty(str5)) {
                zzciz.zzj("No value given for CSI experiment.");
            } else {
                zzcopVar2.zzo().zza().zzd("e", str5);
            }
        } else if ("extra".equals(str)) {
            String str6 = (String) map.get("name");
            String str7 = (String) map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
            if (TextUtils.isEmpty(str7)) {
                zzciz.zzj("No value given for CSI extra.");
            } else if (TextUtils.isEmpty(str6)) {
                zzciz.zzj("No name given for CSI extra.");
            } else {
                zzcopVar2.zzo().zza().zzd(str6, str7);
            }
        }
    }
}

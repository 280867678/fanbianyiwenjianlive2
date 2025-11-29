package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.gms.ads.internal.zzt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public final class zzblm {
    public final String zza = zzbms.zzb.zze();
    public final Map<String, String> zzb;
    public final Context zzc;
    public final String zzd;

    public zzblm(Context context, String str) {
        String str2;
        this.zzc = context;
        this.zzd = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzb = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        this.zzb.put(WebvttCueParser.TAG_VOICE, ExifInterface.GPS_MEASUREMENT_3D);
        this.zzb.put("os", Build.VERSION.RELEASE);
        this.zzb.put("api_v", Build.VERSION.SDK);
        Map<String, String> map = this.zzb;
        zzt.zzp();
        map.put("device", com.google.android.gms.ads.internal.util.zzt.zzx());
        Map<String, String> map2 = this.zzb;
        if (context.getApplicationContext() != null) {
            str2 = context.getApplicationContext().getPackageName();
        } else {
            str2 = context.getPackageName();
        }
        map2.put("app", str2);
        Map<String, String> map3 = this.zzb;
        zzt.zzp();
        map3.put("is_lite_sdk", true != com.google.android.gms.ads.internal.util.zzt.zzI(context) ? "0" : "1");
        Future<zzcdv> zzb = zzt.zzm().zzb(this.zzc);
        try {
            this.zzb.put("network_coarse", Integer.toString(zzb.get().zzk));
            this.zzb.put("network_fine", Integer.toString(zzb.get().zzl));
        } catch (Exception e) {
            zzt.zzo().zzs(e, "CsiConfiguration.CsiConfiguration");
        }
    }

    public final Context zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zza;
    }

    public final Map<String, String> zzd() {
        return this.zzb;
    }
}

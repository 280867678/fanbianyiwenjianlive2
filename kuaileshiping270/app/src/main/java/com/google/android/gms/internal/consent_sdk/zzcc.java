package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzcc {
    @Nullable
    public static zzcb zza(Context context, String str) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("/", -1);
        if (split.length == 1) {
            str3 = String.valueOf(context.getPackageName()).concat("_preferences");
            str2 = split[0];
        } else {
            if (split.length == 2) {
                str3 = split[0];
                str2 = split[1];
            }
            return null;
        }
        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
            return new zzcb(str3, str2);
        }
        return null;
    }

    public static void zza(Context context, Set<String> set) {
        SharedPreferences.Editor zza;
        zzce zzceVar = new zzce(context);
        for (String str : set) {
            zzcb zza2 = zza(context, str);
            if (zza2 == null) {
                String valueOf = String.valueOf(str);
                if (valueOf.length() != 0) {
                    "clearKeys: unable to process key: ".concat(valueOf);
                } else {
                    new String("clearKeys: unable to process key: ");
                }
            } else {
                zza = zzceVar.zza(zza2.zza);
                zza.remove(zza2.zzb);
            }
        }
        zzceVar.zza();
    }
}

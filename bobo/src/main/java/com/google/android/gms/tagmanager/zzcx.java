package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import java.util.Map;

public class zzcx {
    private static String zzkge;
    static Map<String, String> zzkgf = new HashMap();

    static void zzai(Context context, String str) {
        zzfu.zze(context, "gtm_install_referrer", AopConstants.REFERRER, str);
        zzak(context, str);
    }

    public static String zzaj(Context context, String str) {
        if (zzkge == null) {
            synchronized (zzcx.class) {
                if (zzkge == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_install_referrer", 0);
                    zzkge = sharedPreferences != null ? sharedPreferences.getString(AopConstants.REFERRER, "") : "";
                }
            }
        }
        return zzax(zzkge, str);
    }

    public static void zzak(Context context, String str) {
        String zzax = zzax(str, "conv");
        if (zzax != null && zzax.length() > 0) {
            zzkgf.put(zzax, str);
            zzfu.zze(context, "gtm_click_referrers", zzax, str);
        }
    }

    public static String zzax(String str, String str2) {
        if (str2 != null) {
            String valueOf = String.valueOf(str);
            return Uri.parse(valueOf.length() != 0 ? "http://hostname/?".concat(valueOf) : new String("http://hostname/?")).getQueryParameter(str2);
        } else if (str.length() > 0) {
            return str;
        } else {
            return null;
        }
    }

    public static void zzlr(String str) {
        synchronized (zzcx.class) {
            zzkge = str;
        }
    }
}

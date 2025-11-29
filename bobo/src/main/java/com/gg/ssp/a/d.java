package com.gg.ssp.a;

import android.text.TextUtils;
import android.util.Log;
import com.gg.ssp.config.a;

/* compiled from: SspLogUtil */
public class d {
    public static void a(String str) {
        if (a.a()) {
            a("Ssp_AD", str);
        }
    }

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "Ssp_AD";
        }
        Log.e(str, str2);
    }
}

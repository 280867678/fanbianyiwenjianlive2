package com.hex.wanshiwu.v2.util;

import android.content.Intent;
import android.util.Log;
import com.fanchen.imovie.AbstractMovieApplication;

/* renamed from: com.hex.wanshiwu.v2.util.CommonUtils */
/* loaded from: classes2.dex */
public class CommonUtils {

    /* renamed from: a */
    public static final String f32297a = "CommonUtils";

    /* renamed from: a */
    public static boolean m8927a(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        Intent launchIntentForPackage = AbstractMovieApplication.getContext().getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage != null) {
            AbstractMovieApplication.getContext().startActivity(launchIntentForPackage);
            return true;
        }
        String str2 = f32297a;
        Log.d(str2, "open target pkg :" + str + " fail");
        return false;
    }
}

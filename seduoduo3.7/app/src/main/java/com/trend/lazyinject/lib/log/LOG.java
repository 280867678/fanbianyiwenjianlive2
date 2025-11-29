package com.trend.lazyinject.lib.log;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes2.dex */
public class LOG {
    /* renamed from: a */
    public static void m7410a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m7409a(String str, String str2, Throwable th) {
        if (!TextUtils.isEmpty(str2)) {
            Log.e(str, str2, th);
        }
    }
}

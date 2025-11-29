package com.danikula.videocache;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;

/* renamed from: com.danikula.videocache.h */
/* loaded from: classes.dex */
public class HttpProxyCacheDebuger {

    /* renamed from: a */
    static final String f14693a = "HttpProxyCacheDebuger";

    /* renamed from: b */
    static boolean f14694b = true;

    /* renamed from: a */
    public static void m26712a() {
        f14694b = true;
    }

    /* renamed from: b */
    public static void m26707b() {
        f14694b = false;
    }

    /* renamed from: c */
    public static boolean m26704c() {
        return f14694b;
    }

    /* renamed from: a */
    public static void m26708a(String str, String str2) {
        if (f14694b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m26710a(String str) {
        m26708a(f14693a, str);
    }

    /* renamed from: b */
    public static void m26705b(String str, String str2) {
        if (f14694b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }

    /* renamed from: b */
    public static void m26706b(String str) {
        m26705b(f14693a, str);
    }

    /* renamed from: c */
    public static void m26703c(String str) {
        if (f14694b && !TextUtils.isEmpty(str)) {
            Log.e(f14693a, str);
        }
    }

    /* renamed from: c */
    public static void m26702c(String str, String str2) {
        if (f14694b && !TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m26709a(String str, Exception exc) {
        if (f14694b) {
            if (!TextUtils.isEmpty(str)) {
                Log.e(f14693a, str);
            }
            exc.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26711a(Activity activity, String str) {
        if (f14694b && !TextUtils.isEmpty(str)) {
            Toast.makeText(activity, str, 0).show();
        }
    }
}

package com.danikula.videocache;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;

/* renamed from: com.danikula.videocache.h */
/* loaded from: classes.dex */
public class HttpProxyCacheDebuger {

    /* renamed from: a */
    static final String f12755a = "HttpProxyCacheDebuger";

    /* renamed from: b */
    static boolean f12756b = true;

    /* renamed from: a */
    public static void m24029a() {
        f12756b = true;
    }

    /* renamed from: b */
    public static void m24024b() {
        f12756b = false;
    }

    /* renamed from: c */
    public static boolean m24021c() {
        return f12756b;
    }

    /* renamed from: a */
    public static void m24025a(String str, String str2) {
        if (f12756b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m24027a(String str) {
        m24025a(f12755a, str);
    }

    /* renamed from: b */
    public static void m24022b(String str, String str2) {
        if (f12756b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }

    /* renamed from: b */
    public static void m24023b(String str) {
        m24022b(f12755a, str);
    }

    /* renamed from: c */
    public static void m24020c(String str) {
        if (f12756b && !TextUtils.isEmpty(str)) {
            Log.e(f12755a, str);
        }
    }

    /* renamed from: c */
    public static void m24019c(String str, String str2) {
        if (f12756b && !TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m24026a(String str, Exception exc) {
        if (f12756b) {
            if (!TextUtils.isEmpty(str)) {
                Log.e(f12755a, str);
            }
            exc.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m24028a(Activity activity, String str) {
        if (f12756b && !TextUtils.isEmpty(str)) {
            Toast.makeText(activity, str, 0).show();
        }
    }
}

package com.danikula.videocache;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;

/* compiled from: HttpProxyCacheDebuger.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    static final String f4338a = "HttpProxyCacheDebuger";

    /* renamed from: b  reason: collision with root package name */
    static boolean f4339b = true;

    public static void a() {
        f4339b = false;
    }

    public static void b() {
        f4339b = true;
    }

    public static boolean c() {
        return f4339b;
    }

    public static void a(String str) {
        if (f4339b && !TextUtils.isEmpty(str)) {
            Log.e(f4338a, str);
        }
    }

    public static void b(String str, String str2) {
        if (f4339b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.i(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (f4339b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }

    public static void a(String str, String str2) {
        if (f4339b && !TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    public static void b(String str) {
        b(f4338a, str);
    }

    public static void c(String str) {
        c(f4338a, str);
    }

    public static void a(String str, Exception exc) {
        if (f4339b) {
            if (!TextUtils.isEmpty(str)) {
                Log.e(f4338a, str);
            }
            exc.printStackTrace();
        }
    }

    public static void a(Activity activity, String str) {
        if (f4339b && !TextUtils.isEmpty(str)) {
            Toast.makeText(activity, str, 0).show();
        }
    }
}

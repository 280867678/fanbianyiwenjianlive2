package com.shuyu.gsyvideoplayer.k;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;

/* compiled from: Debuger.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    static final String f9517a = "GSYVideoPlayer";

    /* renamed from: b  reason: collision with root package name */
    static boolean f9518b;

    public static void a() {
        f9518b = false;
    }

    public static void b() {
        f9518b = true;
    }

    public static boolean c() {
        return f9518b;
    }

    public static void a(String str) {
        if (f9518b && !TextUtils.isEmpty(str)) {
            Log.e(f9517a, str);
        }
    }

    public static void b(String str, String str2) {
        if (f9518b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.i(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (f9518b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }

    public static void a(String str, String str2) {
        if (f9518b && !TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    public static void b(String str) {
        b(f9517a, str);
    }

    public static void c(String str) {
        c(f9517a, str);
    }

    public static void a(String str, Exception exc) {
        if (f9518b) {
            if (!TextUtils.isEmpty(str)) {
                Log.e(f9517a, str);
            }
            exc.printStackTrace();
        }
    }

    public static void a(Activity activity, String str) {
        if (f9518b && !TextUtils.isEmpty(str)) {
            Toast.makeText(activity, str, 0).show();
        }
    }
}

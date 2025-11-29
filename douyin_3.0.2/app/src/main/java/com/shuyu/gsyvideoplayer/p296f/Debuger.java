package com.shuyu.gsyvideoplayer.p296f;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;

/* renamed from: com.shuyu.gsyvideoplayer.f.c */
/* loaded from: classes2.dex */
public class Debuger {

    /* renamed from: a */
    static final String f30130a = "GSYVideoPlayer";

    /* renamed from: b */
    static boolean f30131b;

    /* renamed from: a */
    public static void m5580a() {
        f30131b = true;
    }

    /* renamed from: b */
    public static void m5575b() {
        f30131b = false;
    }

    /* renamed from: c */
    public static boolean m5572c() {
        return f30131b;
    }

    /* renamed from: a */
    public static void m5576a(String str, String str2) {
        if (f30131b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m5578a(String str) {
        m5576a(f30130a, str);
    }

    /* renamed from: b */
    public static void m5573b(String str, String str2) {
        if (f30131b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }

    /* renamed from: b */
    public static void m5574b(String str) {
        m5573b(f30130a, str);
    }

    /* renamed from: c */
    public static void m5571c(String str) {
        if (f30131b && !TextUtils.isEmpty(str)) {
            Log.e(f30130a, str);
        }
    }

    /* renamed from: c */
    public static void m5570c(String str, String str2) {
        if (f30131b && !TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m5577a(String str, Exception exc) {
        if (f30131b) {
            if (!TextUtils.isEmpty(str)) {
                Log.e(f30130a, str);
            }
            exc.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m5579a(Activity activity, String str) {
        if (f30131b && !TextUtils.isEmpty(str)) {
            Toast.makeText(activity, str, 0).show();
        }
    }
}

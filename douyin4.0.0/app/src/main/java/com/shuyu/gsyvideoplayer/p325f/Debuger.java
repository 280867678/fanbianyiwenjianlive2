package com.shuyu.gsyvideoplayer.p325f;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;

/* renamed from: com.shuyu.gsyvideoplayer.f.c */
/* loaded from: classes2.dex */
public class Debuger {

    /* renamed from: a */
    static final String f33763a = "GSYVideoPlayer";

    /* renamed from: b */
    static boolean f33764b;

    /* renamed from: a */
    public static void m5501a() {
        f33764b = true;
    }

    /* renamed from: b */
    public static void m5496b() {
        f33764b = false;
    }

    /* renamed from: c */
    public static boolean m5493c() {
        return f33764b;
    }

    /* renamed from: a */
    public static void m5497a(String str, String str2) {
        if (f33764b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m5499a(String str) {
        m5497a(f33763a, str);
    }

    /* renamed from: b */
    public static void m5494b(String str, String str2) {
        if (f33764b && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }

    /* renamed from: b */
    public static void m5495b(String str) {
        m5494b(f33763a, str);
    }

    /* renamed from: c */
    public static void m5492c(String str) {
        if (f33764b && !TextUtils.isEmpty(str)) {
            Log.e(f33763a, str);
        }
    }

    /* renamed from: c */
    public static void m5491c(String str, String str2) {
        if (f33764b && !TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m5498a(String str, Exception exc) {
        if (f33764b) {
            if (!TextUtils.isEmpty(str)) {
                Log.e(f33763a, str);
            }
            exc.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m5500a(Activity activity, String str) {
        if (f33764b && !TextUtils.isEmpty(str)) {
            Toast.makeText(activity, str, 0).show();
        }
    }
}

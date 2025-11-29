package com.gen.p172mh.webapps.utils;

import android.util.Log;
import com.amazonaws.services.p092s3.internal.Constants;

/* renamed from: com.gen.mh.webapps.utils.Logger */
/* loaded from: classes3.dex */
public class Logger {
    public static boolean DEBUG = true;
    private static final String TAG = "WebAppSdk";

    /* renamed from: i */
    public static void m51441i(Object obj) {
        if (DEBUG) {
            Log.i(TAG, obj == null ? Constants.f8361n : obj.toString());
        }
    }

    /* renamed from: i */
    public static void m51440i(String str, Object obj) {
        if (DEBUG) {
            Log.i("WebAppSdk_" + str, obj == null ? Constants.f8361n : obj.toString());
        }
    }

    /* renamed from: d */
    public static void m51445d(Object obj) {
        if (DEBUG) {
            Log.d(TAG, obj == null ? Constants.f8361n : obj.toString());
        }
    }

    /* renamed from: d */
    public static void m51444d(String str, Object obj) {
        if (DEBUG) {
            Log.d("WebAppSdk_" + str, obj == null ? Constants.f8361n : obj.toString());
        }
    }

    /* renamed from: v */
    public static void m51439v(Object obj) {
        if (DEBUG) {
            Log.v(TAG, obj == null ? Constants.f8361n : obj.toString());
        }
    }

    /* renamed from: v */
    public static void m51438v(String str, Object obj) {
        if (DEBUG) {
            Log.v("WebAppSdk_" + str, obj == null ? Constants.f8361n : obj.toString());
        }
    }

    /* renamed from: w */
    public static void m51437w(Object obj) {
        if (DEBUG) {
            Log.w(TAG, obj == null ? Constants.f8361n : obj.toString());
        }
    }

    /* renamed from: w */
    public static void m51436w(String str, Object obj) {
        if (DEBUG) {
            Log.w("WebAppSdk_" + str, obj == null ? Constants.f8361n : obj.toString());
        }
    }

    /* renamed from: e */
    public static void m51443e(Object obj) {
        if (DEBUG) {
            Log.e(TAG, obj == null ? Constants.f8361n : obj.toString());
        }
    }

    /* renamed from: e */
    public static void m51442e(String str, Object obj) {
        if (DEBUG) {
            Log.e("WebAppSdk_" + str, obj == null ? Constants.f8361n : obj.toString());
        }
    }
}

package com.gen.p031mh.webapps.utils;

import android.util.Log;
import com.amazonaws.services.p025s3.internal.Constants;

/* renamed from: com.gen.mh.webapps.utils.Logger */
/* loaded from: classes6.dex */
public class Logger {
    public static boolean DEBUG = true;
    private static final String TAG = "WebAppSdk";

    /* renamed from: i */
    public static void m1661i(Object obj) {
        if (DEBUG) {
            Log.i(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: i */
    public static void m1660i(String str, Object obj) {
        if (DEBUG) {
            Log.i("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: d */
    public static void m1665d(Object obj) {
        if (DEBUG) {
            Log.d(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: d */
    public static void m1664d(String str, Object obj) {
        if (DEBUG) {
            Log.d("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: v */
    public static void m1659v(Object obj) {
        if (DEBUG) {
            Log.v(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: v */
    public static void m1658v(String str, Object obj) {
        if (DEBUG) {
            Log.v("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: w */
    public static void m1657w(Object obj) {
        if (DEBUG) {
            Log.w(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: w */
    public static void m1656w(String str, Object obj) {
        if (DEBUG) {
            Log.w("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: e */
    public static void m1663e(Object obj) {
        if (DEBUG) {
            Log.e(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: e */
    public static void m1662e(String str, Object obj) {
        if (DEBUG) {
            Log.e("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }
}

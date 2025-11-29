package com.gen.p031mh.webapps.utils;

import android.util.Log;
import com.amazonaws.services.p025s3.internal.Constants;

/* renamed from: com.gen.mh.webapps.utils.Logger */
/* loaded from: classes7.dex */
public class Logger {
    public static boolean DEBUG = true;
    private static final String TAG = "WebAppSdk";

    /* renamed from: i */
    public static void m1534i(Object obj) {
        if (DEBUG) {
            Log.i(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: i */
    public static void m1533i(String str, Object obj) {
        if (DEBUG) {
            Log.i("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: d */
    public static void m1538d(Object obj) {
        if (DEBUG) {
            Log.d(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: d */
    public static void m1537d(String str, Object obj) {
        if (DEBUG) {
            Log.d("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: v */
    public static void m1532v(Object obj) {
        if (DEBUG) {
            Log.v(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: v */
    public static void m1531v(String str, Object obj) {
        if (DEBUG) {
            Log.v("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: w */
    public static void m1530w(Object obj) {
        if (DEBUG) {
            Log.w(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: w */
    public static void m1529w(String str, Object obj) {
        if (DEBUG) {
            Log.w("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: e */
    public static void m1536e(Object obj) {
        if (DEBUG) {
            Log.e(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    /* renamed from: e */
    public static void m1535e(String str, Object obj) {
        if (DEBUG) {
            Log.e("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }
}

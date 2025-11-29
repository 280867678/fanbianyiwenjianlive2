package com.gen.mh.webapps.utils;

import android.util.Log;
import com.amazonaws.services.s3.internal.Constants;

/* loaded from: classes6.dex */
public class Logger {
    public static boolean DEBUG = true;
    private static final String TAG = "WebAppSdk";

    public static void i(Object obj) {
        if (DEBUG) {
            Log.i(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void i(String str, Object obj) {
        if (DEBUG) {
            Log.i("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void d(Object obj) {
        if (DEBUG) {
            Log.d(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void d(String str, Object obj) {
        if (DEBUG) {
            Log.d("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void v(Object obj) {
        if (DEBUG) {
            Log.v(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void v(String str, Object obj) {
        if (DEBUG) {
            Log.v("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void w(Object obj) {
        if (DEBUG) {
            Log.w(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void w(String str, Object obj) {
        if (DEBUG) {
            Log.w("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void e(Object obj) {
        if (DEBUG) {
            Log.e(TAG, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void e(String str, Object obj) {
        if (DEBUG) {
            Log.e("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }
}

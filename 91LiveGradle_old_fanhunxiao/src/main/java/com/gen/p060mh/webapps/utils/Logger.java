package com.gen.p060mh.webapps.utils;

import android.util.Log;

/* renamed from: com.gen.mh.webapps.utils.Logger */
public class Logger {
    public static boolean DEBUG = true;
    private static final String TAG = "WebAppSdk";

    /* renamed from: i */
    public static void m1711i(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = "null";
            } else {
                str = obj.toString();
            }
            Log.i(TAG, str);
        }
    }

    /* renamed from: i */
    public static void m1712i(String str, Object obj) {
        if (DEBUG) {
            Log.i("WebAppSdk_" + str, obj == null ? "null" : obj.toString());
        }
    }

    /* renamed from: d */
    public static void m1707d(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = "null";
            } else {
                str = obj.toString();
            }
            Log.d(TAG, str);
        }
    }

    /* renamed from: d */
    public static void m1708d(String str, Object obj) {
        if (DEBUG) {
            Log.d("WebAppSdk_" + str, obj == null ? "null" : obj.toString());
        }
    }

    /* renamed from: v */
    public static void m1713v(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = "null";
            } else {
                str = obj.toString();
            }
            Log.v(TAG, str);
        }
    }

    /* renamed from: v */
    public static void m1714v(String str, Object obj) {
        if (DEBUG) {
            Log.v("WebAppSdk_" + str, obj == null ? "null" : obj.toString());
        }
    }

    /* renamed from: w */
    public static void m1715w(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = "null";
            } else {
                str = obj.toString();
            }
            Log.w(TAG, str);
        }
    }

    /* renamed from: w */
    public static void m1716w(String str, Object obj) {
        if (DEBUG) {
            Log.w("WebAppSdk_" + str, obj == null ? "null" : obj.toString());
        }
    }

    /* renamed from: e */
    public static void m1709e(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = "null";
            } else {
                str = obj.toString();
            }
            Log.e(TAG, str);
        }
    }

    /* renamed from: e */
    public static void m1710e(String str, Object obj) {
        if (DEBUG) {
            Log.e("WebAppSdk_" + str, obj == null ? "null" : obj.toString());
        }
    }
}

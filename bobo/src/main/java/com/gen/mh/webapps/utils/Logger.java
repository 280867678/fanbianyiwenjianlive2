package com.gen.mh.webapps.utils;

import android.util.Log;
import com.amazonaws.services.s3.internal.Constants;

public class Logger {
    public static boolean DEBUG = true;
    private static final String TAG = "WebAppSdk";

    public static void i(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = Constants.NULL_VERSION_ID;
            } else {
                str = obj.toString();
            }
            Log.i(TAG, str);
        }
    }

    public static void i(String str, Object obj) {
        if (DEBUG) {
            Log.i("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void d(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = Constants.NULL_VERSION_ID;
            } else {
                str = obj.toString();
            }
            Log.d(TAG, str);
        }
    }

    public static void d(String str, Object obj) {
        if (DEBUG) {
            Log.d("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void v(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = Constants.NULL_VERSION_ID;
            } else {
                str = obj.toString();
            }
            Log.v(TAG, str);
        }
    }

    public static void v(String str, Object obj) {
        if (DEBUG) {
            Log.v("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void w(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = Constants.NULL_VERSION_ID;
            } else {
                str = obj.toString();
            }
            Log.w(TAG, str);
        }
    }

    public static void w(String str, Object obj) {
        if (DEBUG) {
            Log.w("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }

    public static void e(Object obj) {
        String str;
        if (DEBUG) {
            if (obj == null) {
                str = Constants.NULL_VERSION_ID;
            } else {
                str = obj.toString();
            }
            Log.e(TAG, str);
        }
    }

    public static void e(String str, Object obj) {
        if (DEBUG) {
            Log.e("WebAppSdk_" + str, obj == null ? Constants.NULL_VERSION_ID : obj.toString());
        }
    }
}

package com.taobao.gcanvas.util;

import android.util.Log;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import com.taobao.gcanvas.GCanvasJNI;

/* loaded from: classes9.dex */
public class GLog {
    public static final int LEVEL_ASSERT = 7;
    public static final int LEVEL_DEBUG = 3;
    public static final int LEVEL_ERROR = 6;
    public static final int LEVEL_FORCE = 0;
    public static final int LEVEL_INFO = 4;
    public static final int LEVEL_NULL = 9;
    public static final int LEVEL_VERBOSE = 2;
    public static final int LEVEL_WARN = 5;
    public static final String TAG = "CANVAS";
    public static int logLevel = 4;

    public static void setLevel(String str) {
        if (str != null) {
            if (str.equals("force")) {
                logLevel = 0;
            } else if (str.equals("debug")) {
                logLevel = 3;
            } else if (str.equals("info")) {
                logLevel = 4;
            } else if (str.equals(ConnectSocketParams.MESSAGE_WARN_TYPE)) {
                logLevel = 5;
            } else if (str.equals("error")) {
                logLevel = 6;
            } else if (str.equals("fatal")) {
                logLevel = 7;
            }
            GCanvasJNI.setLogLevel(str);
        }
    }

    public static int getLevel() {
        return logLevel;
    }

    public static void force(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: i */
    public static void m1068i(String str) {
        m1067i(TAG, str);
    }

    /* renamed from: i */
    public static void m1067i(String str, String str2) {
        int i = logLevel;
        if (i == 0) {
            force(str, str2);
        } else if (i <= 4) {
            Log.i(str, str2);
        }
    }

    /* renamed from: i */
    public static void m1066i(String str, String str2, Throwable th) {
        if (logLevel <= 4) {
            Log.i(str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m1074d(String str) {
        m1073d(TAG, str);
    }

    /* renamed from: d */
    public static void m1073d(String str, String str2) {
        int i = logLevel;
        if (i == 0) {
            force(str, str2);
        } else if (i <= 3) {
            Log.i(str, str2);
        }
    }

    /* renamed from: d */
    public static void m1072d(String str, String str2, Throwable th) {
        if (logLevel <= 3) {
            Log.i(str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m1071e(String str) {
        m1070e(TAG, str);
    }

    /* renamed from: e */
    public static void m1070e(String str, String str2) {
        if (logLevel <= 6) {
            Log.e(str, str2);
        }
    }

    /* renamed from: e */
    public static void m1069e(String str, String str2, Throwable th) {
        if (logLevel <= 6) {
            Log.e(str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m1062w(String str) {
        m1061w(TAG, str);
    }

    /* renamed from: w */
    public static void m1061w(String str, String str2) {
        int i = logLevel;
        if (i == 0) {
            force(str, str2);
        } else if (i <= 5) {
            Log.w(str, str2);
        }
    }

    /* renamed from: w */
    public static void m1060w(String str, String str2, Throwable th) {
        if (logLevel <= 5) {
            Log.w(str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m1065v(String str) {
        m1064v(TAG, str);
    }

    /* renamed from: v */
    public static void m1064v(String str, String str2) {
        int i = logLevel;
        if (i == 0) {
            force(str, str2);
        } else if (i <= 2) {
            Log.v(str, str2);
        }
    }

    /* renamed from: v */
    public static void m1063v(String str, String str2, Throwable th) {
        if (logLevel <= 2) {
            Log.v(str, str2, th);
        }
    }
}

package com.taobao.gcanvas.p348b;

import android.util.Log;
import com.taobao.gcanvas.GCanvasJNI;
import com.tomatolive.library.websocket.nvwebsocket.ConnectSocketParams;

/* renamed from: com.taobao.gcanvas.b.c */
/* loaded from: classes5.dex */
public class C12118c {

    /* renamed from: a */
    public static final String f41128a = "CANVAS";

    /* renamed from: b */
    public static final int f41129b = 0;

    /* renamed from: c */
    public static final int f41130c = 2;

    /* renamed from: d */
    public static final int f41131d = 3;

    /* renamed from: e */
    public static final int f41132e = 4;

    /* renamed from: f */
    public static final int f41133f = 5;

    /* renamed from: g */
    public static final int f41134g = 6;

    /* renamed from: h */
    public static final int f41135h = 7;

    /* renamed from: i */
    public static final int f41136i = 9;

    /* renamed from: j */
    public static int f41137j = 4;

    /* renamed from: a */
    public static void m31276a(String str) {
        if (str != null) {
            if (str.equals("force")) {
                f41137j = 0;
            } else if (str.equals("debug")) {
                f41137j = 3;
            } else if (str.equals("info")) {
                f41137j = 4;
            } else if (str.equals(ConnectSocketParams.MESSAGE_WARN_TYPE)) {
                f41137j = 5;
            } else if (str.equals("error")) {
                f41137j = 6;
            } else if (str.equals("fatal")) {
                f41137j = 7;
            }
            GCanvasJNI.setLogLevel(str);
        }
    }

    /* renamed from: a */
    public static int m31277a() {
        return f41137j;
    }

    /* renamed from: a */
    public static void m31275a(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: b */
    public static void m31273b(String str) {
        m31272b(f41128a, str);
    }

    /* renamed from: b */
    public static void m31272b(String str, String str2) {
        int i = f41137j;
        if (i == 0) {
            m31275a(str, str2);
        } else if (i <= 4) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m31274a(String str, String str2, Throwable th) {
        if (f41137j <= 4) {
            Log.i(str, str2, th);
        }
    }

    /* renamed from: c */
    public static void m31270c(String str) {
        m31269c(f41128a, str);
    }

    /* renamed from: c */
    public static void m31269c(String str, String str2) {
        int i = f41137j;
        if (i == 0) {
            m31275a(str, str2);
        } else if (i <= 3) {
            Log.i(str, str2);
        }
    }

    /* renamed from: b */
    public static void m31271b(String str, String str2, Throwable th) {
        if (f41137j <= 3) {
            Log.i(str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m31267d(String str) {
        m31266d(f41128a, str);
    }

    /* renamed from: d */
    public static void m31266d(String str, String str2) {
        if (f41137j <= 6) {
            Log.e(str, str2);
        }
    }

    /* renamed from: c */
    public static void m31268c(String str, String str2, Throwable th) {
        if (f41137j <= 6) {
            Log.e(str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m31264e(String str) {
        m31263e(f41128a, str);
    }

    /* renamed from: e */
    public static void m31263e(String str, String str2) {
        int i = f41137j;
        if (i == 0) {
            m31275a(str, str2);
        } else if (i <= 5) {
            Log.w(str, str2);
        }
    }

    /* renamed from: d */
    public static void m31265d(String str, String str2, Throwable th) {
        if (f41137j <= 5) {
            Log.w(str, str2, th);
        }
    }

    /* renamed from: f */
    public static void m31261f(String str) {
        m31260f(f41128a, str);
    }

    /* renamed from: f */
    public static void m31260f(String str, String str2) {
        int i = f41137j;
        if (i == 0) {
            m31275a(str, str2);
        } else if (i <= 2) {
            Log.v(str, str2);
        }
    }

    /* renamed from: e */
    public static void m31262e(String str, String str2, Throwable th) {
        if (f41137j <= 2) {
            Log.v(str, str2, th);
        }
    }
}

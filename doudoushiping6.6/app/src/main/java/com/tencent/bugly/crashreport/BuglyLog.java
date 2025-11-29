package com.tencent.bugly.crashreport;

import android.support.p014f.C0460a;
import android.util.Log;
import com.amazonaws.services.p092s3.internal.Constants;
import com.tencent.bugly.C12198b;
import com.tencent.bugly.proguard.C12297y;
import com.tencent.rtmp.sharp.jni.QLog;

/* loaded from: classes5.dex */
public class BuglyLog {
    /* renamed from: v */
    public static void m31062v(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = Constants.f8361n;
        }
        if (C12198b.f41323c) {
            Log.v(str, str2);
        }
        C12297y.m30565a(C0460a.f1906el, str, str2);
    }

    /* renamed from: d */
    public static void m31066d(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = Constants.f8361n;
        }
        if (C12198b.f41323c) {
            Log.d(str, str2);
        }
        C12297y.m30565a(QLog.TAG_REPORTLEVEL_DEVELOPER, str, str2);
    }

    /* renamed from: i */
    public static void m31063i(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = Constants.f8361n;
        }
        if (C12198b.f41323c) {
            Log.i(str, str2);
        }
        C12297y.m30565a("I", str, str2);
    }

    /* renamed from: w */
    public static void m31061w(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = Constants.f8361n;
        }
        if (C12198b.f41323c) {
            Log.w(str, str2);
        }
        C12297y.m30565a("W", str, str2);
    }

    /* renamed from: e */
    public static void m31065e(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = Constants.f8361n;
        }
        if (C12198b.f41323c) {
            Log.e(str, str2);
        }
        C12297y.m30565a("E", str, str2);
    }

    /* renamed from: e */
    public static void m31064e(String str, String str2, Throwable th) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = Constants.f8361n;
        }
        if (C12198b.f41323c) {
            Log.e(str, str2, th);
        }
        C12297y.m30563a("E", str, th);
    }

    public static void setCache(int i) {
        C12297y.m30567a(i);
    }
}

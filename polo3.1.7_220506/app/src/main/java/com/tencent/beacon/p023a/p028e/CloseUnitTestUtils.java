package com.tencent.beacon.p023a.p028e;

import android.os.Build;

/* renamed from: com.tencent.beacon.a.e.a */
/* loaded from: classes2.dex */
public class CloseUnitTestUtils {

    /* renamed from: a */
    public static String f9885a;

    /* renamed from: a */
    public static String m12936a() {
        String str = f9885a;
        if (str != null) {
            return str;
        }
        try {
            f9885a = (String) Class.forName("android.app.ActivityThread").getDeclaredMethod(Build.VERSION.SDK_INT >= 18 ? "currentProcessName" : "currentPackageName", new Class[0]).invoke(null, new Object[0]);
            return "";
        } catch (Throwable th) {
            ELog.m12908a(th);
            return "";
        }
    }
}

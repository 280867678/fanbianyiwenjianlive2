package com.tencent.beacon.a.e;

import android.os.Build;

/* compiled from: CloseUnitTestUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static String f5977a;

    public static String a() {
        String str = f5977a;
        if (str != null) {
            return str;
        }
        try {
            f5977a = (String) Class.forName("android.app.ActivityThread").getDeclaredMethod(Build.VERSION.SDK_INT >= 18 ? "currentProcessName" : "currentPackageName", new Class[0]).invoke(null, new Object[0]);
            return "";
        } catch (Throwable th) {
            c.a(th);
            return "";
        }
    }
}

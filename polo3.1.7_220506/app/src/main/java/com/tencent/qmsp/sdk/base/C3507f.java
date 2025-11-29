package com.tencent.qmsp.sdk.base;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.tencent.qmsp.sdk.base.f */
/* loaded from: classes2.dex */
public class C3507f {

    /* renamed from: a */
    public static Context f10467a;

    /* renamed from: a */
    public static Context m12328a() {
        Context context;
        synchronized (C3507f.class) {
            if (f10467a == null) {
                f10467a = m12326b();
            }
            context = f10467a;
        }
        return context;
    }

    /* renamed from: a */
    public static String m12327a(Context context) {
        ApplicationInfo applicationInfo;
        String str = "";
        if (context == null) {
            return str;
        }
        try {
            applicationInfo = context.getApplicationInfo();
        } catch (Exception unused) {
        }
        if (applicationInfo != null && !TextUtils.isEmpty(applicationInfo.packageName)) {
            str = applicationInfo.packageName;
            return str;
        }
        str = m12328a().getPackageName();
        return str;
    }

    /* renamed from: b */
    public static Context m12326b() {
        try {
            return (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
            e.printStackTrace();
            return null;
        }
    }
}

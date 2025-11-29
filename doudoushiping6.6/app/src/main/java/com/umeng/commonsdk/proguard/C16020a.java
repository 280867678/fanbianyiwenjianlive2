package com.umeng.commonsdk.proguard;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.C15976e;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* renamed from: com.umeng.commonsdk.proguard.a */
/* loaded from: classes3.dex */
public class C16020a {

    /* renamed from: a */
    private static Object f49742a = new Object();

    /* renamed from: b */
    private static String f49743b;

    /* renamed from: a */
    public static void m24451a(Context context) {
        Constructor<?> constructor;
        Object newInstance;
        try {
            Class<?>[] clsArr = {Context.class};
            try {
                Class<?> cls = Class.forName("com.wireless.security.securityenv.sdk.SecurityEnvSDK");
                if (cls != null && (constructor = cls.getConstructor(clsArr)) != null && (newInstance = constructor.newInstance(context)) != null) {
                    Method declaredMethod = cls.getDeclaredMethod("initSync", new Class[0]);
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(newInstance, new Object[0]);
                    }
                    Method declaredMethod2 = cls.getDeclaredMethod("getToken", new Class[0]);
                    if (declaredMethod2 != null) {
                        declaredMethod2.setAccessible(true);
                        String str = (String) declaredMethod2.invoke(newInstance, new Object[0]);
                        if (!TextUtils.isEmpty(str)) {
                            synchronized (f49742a) {
                                f49743b = str;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Exception e) {
            C16138j.m23888c(C15976e.f49582d, "e is " + e);
        }
    }

    /* renamed from: b */
    public static String m24450b(Context context) {
        String str;
        synchronized (f49742a) {
            str = f49743b;
        }
        return str;
    }
}

package com.qq.e.comm.managers.plugin;

import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static Method f4096a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f4097b;

    public static void a(Throwable th, String str) {
        try {
            Exception exc = new Exception("插件错误：" + str, th);
            if (f4097b) {
                return;
            }
            if (f4096a == null) {
                Method declaredMethod = Class.forName("com.tencent.bugly.crashreport.CrashReport").getDeclaredMethod("postCatchedException", Throwable.class);
                f4096a = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            f4096a.invoke(null, exc);
        } catch (Throwable unused) {
            f4097b = true;
        }
    }
}

package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import java.lang.reflect.Method;

/* loaded from: classes7.dex */
public class TTAppContextHolder {

    /* renamed from: a  reason: collision with root package name */
    private static volatile Context f1050a;

    public static Context getContext() {
        if (f1050a == null) {
            setContext(null);
        }
        return f1050a;
    }

    public static synchronized void setContext(Context context) {
        synchronized (TTAppContextHolder.class) {
            if (f1050a == null) {
                if (context != null) {
                    f1050a = context.getApplicationContext();
                } else if (a.a() != null) {
                    try {
                        f1050a = a.a();
                        if (f1050a != null) {
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static volatile Application f1051a;

        public static Application a() {
            return f1051a;
        }

        static {
            try {
                Object b2 = b();
                f1051a = (Application) b2.getClass().getMethod("getApplication", new Class[0]).invoke(b2, new Object[0]);
                com.bytedance.sdk.openadsdk.api.a.d("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.api.a.b("MyApplication", "application get failed", th);
            }
        }

        private static Object b() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.api.a.b("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}

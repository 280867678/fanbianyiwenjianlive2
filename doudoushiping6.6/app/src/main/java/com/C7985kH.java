package com;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Message;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Objects;

/* compiled from: ۖۢۖۖۢۖۖۖۢۢۖۢۖۢۖۢۢۖۖۖۖۖۖۢۢۢۖۢۢۢ */
/* renamed from: com.kH */
/* loaded from: classes6.dex */
public class C7985kH {
    @SuppressLint({"PrivateApi"})
    /* renamed from: a */
    public static Application m43653a() {
        try {
            return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Object m43649a(Object obj, Object obj2, Method method, Object[] objArr) {
        if ("startActivity".equals(method.getName())) {
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] instanceof Intent) {
                    Intent intent = (Intent) objArr[i];
                    if (intent.getComponent().getClassName().equals(ActivityC8053lW.class.getName())) {
                        return method.invoke(obj, objArr);
                    }
                    Application a = m43653a();
                    if (a != null && a.getPackageManager().resolveActivity(intent, 0) == null) {
                        Intent intent2 = new Intent();
                        intent2.setComponent(new ComponentName(intent.getComponent().getPackageName(), ActivityC8053lW.class.getName()));
                        intent2.putExtra("target_intent", intent);
                        objArr[i] = intent2;
                        return method.invoke(obj, objArr);
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
        if ("startService".equals(method.getName())) {
            for (int i2 = 0; i2 < objArr.length; i2++) {
                if (objArr[i2] instanceof Intent) {
                    Intent intent3 = new Intent((Intent) objArr[i2]);
                    Application a2 = m43653a();
                    if (a2 != null && a2.getPackageManager().resolveService(intent3, 0) == null) {
                        String packageName = intent3.getComponent().getPackageName();
                        String className = intent3.getComponent().getClassName();
                        intent3.setClassName(packageName, ServiceC8054lX.class.getCanonicalName());
                        intent3.putExtra("target_service", className);
                        objArr[i2] = intent3;
                        return method.invoke(obj, objArr);
                    }
                }
            }
        }
        return method.invoke(obj, objArr);
    }

    /* renamed from: a */
    public static Field m43651a(Class<?> cls, String str) {
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: a */
    public static void m43650a(Object obj) {
        Field a = m43651a(Class.forName("android.util.Singleton"), "mInstance");
        final Object obj2 = a.get(obj);
        a.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), obj2.getClass().getInterfaces(), new InvocationHandler() { // from class: com.ke
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj3, Method method, Object[] objArr) {
                return C7985kH.m43649a(obj2, obj3, method, objArr);
            }
        }));
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m43652a(Message message) {
        Intent intent;
        int i = message.what;
        try {
            if (i == 100) {
                Field a = m43651a(message.obj.getClass(), "intent");
                Intent intent2 = (Intent) a.get(message.obj);
                if (!(intent2 == null || (intent = (Intent) intent2.getParcelableExtra("target_intent")) == null)) {
                    a.set(message.obj, intent);
                }
            } else if (i == 159) {
                List list = (List) m43651a(message.obj.getClass(), "mActivityCallbacks").get(message.obj);
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (list.get(i2).getClass().getName().equals("android.app.servertransaction.LaunchActivityItem")) {
                        Object obj = list.get(i2);
                        Field a2 = m43651a(obj.getClass(), "mIntent");
                        Intent intent3 = (Intent) ((Intent) Objects.requireNonNull((Intent) a2.get(obj))).getParcelableExtra("target_intent");
                        if (intent3 != null) {
                            a2.set(obj, intent3);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: b */
    public static void m43648b() {
        try {
            Object obj = (Build.VERSION.SDK_INT >= 29 ? m43651a(Class.forName("android.app.ActivityTaskManager"), "IActivityTaskManagerSingleton") : Build.VERSION.SDK_INT >= 26 ? m43651a(Class.forName("android.app.ActivityManager"), "IActivityManagerSingleton") : m43651a(Class.forName("android.app.ActivityManagerNative"), "gDefault")).get(null);
            m43650a(obj);
            Field a = Build.VERSION.SDK_INT >= 26 ? m43651a(Class.forName("android.app.ActivityManager"), "IActivityManagerSingleton") : m43651a(Class.forName("android.app.ActivityManagerNative"), "gDefault");
            if (obj != a.get(null)) {
                m43650a(a.get(null));
            }
        } catch (Exception unused) {
        }
    }
}

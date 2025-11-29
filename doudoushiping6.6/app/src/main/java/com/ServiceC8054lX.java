package com;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ۖۢۢۖۖۖۖۖۖۢۢۢۢۢۖۖۖۢۢۢۢۢۢۢۖۖۖۢۖۖ */
/* renamed from: com.lX */
/* loaded from: classes6.dex */
public class ServiceC8054lX extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    @SuppressLint({"PrivateApi"})
    public int onStartCommand(Intent intent, int i, int i2) {
        String stringExtra;
        int i3;
        int i4;
        Service service;
        Field declaredField;
        if (intent == null || !intent.hasExtra("target_service") || (stringExtra = intent.getStringExtra("target_service")) == null) {
            return 1;
        }
        Service service2 = null;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Field declaredField2 = cls.getDeclaredField("sCurrentActivityThread");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(null);
            Method declaredMethod = cls.getDeclaredMethod("getApplicationThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(obj, new Object[0]);
            Method declaredMethod2 = Class.forName("android.os.IInterface").getDeclaredMethod("asBinder", new Class[0]);
            declaredMethod2.setAccessible(true);
            Object invoke2 = declaredMethod2.invoke(invoke, new Object[0]);
            Method declaredMethod3 = Class.forName("android.app.Service").getDeclaredMethod("attach", Context.class, cls, String.class, IBinder.class, Application.class, Object.class);
            declaredMethod3.setAccessible(true);
            if (Build.VERSION.SDK_INT >= 26) {
                declaredField = Class.forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            } else {
                declaredField = Class.forName("android.app.ActivityManagerNative").getDeclaredField("gDefault");
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(null);
            Field declaredField3 = Class.forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj2);
            service = (Service) Class.forName(stringExtra).newInstance();
            try {
                declaredMethod3.invoke(service, this, obj, intent.getComponent().getClassName(), invoke2, getApplication(), obj3);
                service.onCreate();
                i4 = i;
                i3 = i2;
            } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
                service2 = service;
                i3 = i2;
                service = service2;
                i4 = i;
                service.onStartCommand(intent, i4, i3);
                return 1;
            }
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused2) {
        }
        service.onStartCommand(intent, i4, i3);
        return 1;
    }
}

package com.swift.sandhook.xposedcompat.utils;

import android.app.Application;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class ApplicationUtils {
    public static Application application;
    public static Class classActivityThread;
    public static Method currentApplicationMethod;

    public static Application currentApplication() {
        Application application2 = application;
        if (application2 != null) {
            return application2;
        }
        if (currentApplicationMethod == null) {
            try {
                classActivityThread = Class.forName("android.app.ActivityThread");
                currentApplicationMethod = classActivityThread.getDeclaredMethod("currentApplication", new Class[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Method method = currentApplicationMethod;
        if (method == null) {
            return null;
        }
        try {
            application = (Application) method.invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
        return application;
    }
}

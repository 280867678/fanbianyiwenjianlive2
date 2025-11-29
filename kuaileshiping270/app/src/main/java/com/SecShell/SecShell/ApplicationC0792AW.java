package com.SecShell.SecShell;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;

/* renamed from: com.SecShell.SecShell.AW */
/* loaded from: classes2.dex */
public class ApplicationC0792AW extends Application {

    /* renamed from: a */
    private static Application f79a = null;

    /* renamed from: b */
    private static Application f80b = null;

    /* renamed from: c */
    private static boolean f81c = false;

    /* renamed from: d */
    public static String f82d = "true";

    /* renamed from: mC */
    private static Context f83mC;

    /* renamed from: a */
    public static void m1074a() {
        Application application;
        try {
            int[] iArr = new int[0];
            if (!f81c && (application = f79a) != null) {
                f81c = true;
                C0794H.m1072bb(f83mC, f80b, application);
            }
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        try {
            int[] iArr = new int[0];
            f83mC = context;
            System.loadLibrary(C0794H.is_x86_byso() ? "SecShell-x86" : "SecShell");
            f80b = this;
            super.attachBaseContext(context);
            try {
                if (!"".equals(C0794H.APPNAME) && (C0794H.m1049q() == 0 || C0794H.m1054mu() == 0)) {
                    f79a = (Application) getClassLoader().loadClass(C0794H.APPNAME).newInstance();
                }
            } catch (Exception unused) {
                f79a = null;
            }
            C0794H.attach(f79a, context);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        try {
            int[] iArr = new int[0];
            Application application = f79a;
            return application != null ? application : super.getApplicationContext();
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        try {
            int[] iArr = new int[0];
            m1074a();
            super.onCreate();
            Application application = f79a;
            if (application != null) {
                C0794H.attach(application, null);
                f79a.onCreate();
            }
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.app.Application
    @TargetApi(14)
    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        try {
            int[] iArr = new int[0];
            super.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            Application application = f79a;
            if (application != null) {
                application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        } catch (Exception ex1) {
            throw ex1;
        }
    }
}

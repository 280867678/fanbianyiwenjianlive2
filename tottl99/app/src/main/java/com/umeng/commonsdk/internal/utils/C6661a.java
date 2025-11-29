package com.umeng.commonsdk.internal.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: com.umeng.commonsdk.internal.utils.a */
/* loaded from: classes.dex */
public class C6661a {

    /* renamed from: com.umeng.commonsdk.internal.utils.a$a */
    /* loaded from: classes.dex */
    public static class C6662a {

        /* renamed from: a */
        public String f25036a;

        /* renamed from: b */
        public String f25037b;
    }

    /* renamed from: a */
    public static float m28981a(Context context) {
        if (context == null) {
            return 0.0f;
        }
        Configuration configuration = new Configuration();
        try {
            configuration.updateFrom(context.getResources().getConfiguration());
            return configuration.fontScale;
        } catch (Exception e) {
            ULog.m29132e("getFontSize:" + e.getMessage());
            return 0.0f;
        }
    }

    /* renamed from: a */
    public static long m28982a(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m29132e("getAppFirstInstallTime" + e.getMessage());
            return 0L;
        }
    }

    /* renamed from: a */
    public static boolean m28983a() {
        return C6672g.m29013a();
    }

    /* renamed from: b */
    public static long m28984b(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m29132e("getAppLastUpdateTime:" + e.getMessage());
            return 0L;
        }
    }

    /* renamed from: b */
    public static String m28985b() {
        return new SimpleDateFormat().format(new Date());
    }

    /* renamed from: b */
    public static void m28986b(Context context) {
    }

    /* renamed from: c */
    public static int m28987c(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: c */
    public static long m28988c() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    /* renamed from: c */
    public static String m28989c(Context context, String str) {
        try {
            return context.getPackageManager().getInstallerPackageName(str);
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m29132e("getAppInstaller:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    public static int m28990d(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    /* renamed from: d */
    public static int m28991d(Context context, String str) {
        if (context == null) {
            return 0;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(str, 0).applicationInfo;
            if (applicationInfo == null) {
                return 0;
            }
            return applicationInfo.uid;
        } catch (PackageManager.NameNotFoundException e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m29132e("getAppUid:" + e.getMessage());
            return 0;
        }
    }

    /* renamed from: d */
    public static String m28992d() {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            String obj = declaredMethod.invoke(null, "net.hostname").toString();
            return (obj == null || obj.equalsIgnoreCase("")) ? obj : HelperUtils.getUmengMD5(obj);
        } catch (Exception e) {
            ULog.m29132e("getHostName:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: e */
    public static DisplayMetrics m28993e(Context context) {
        if (context == null) {
            return null;
        }
        return context.getResources().getDisplayMetrics();
    }

    /* renamed from: e */
    private static String m28994e(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo == null) {
                return null;
            }
            return (String) applicationInfo.loadLabel(context.getPackageManager());
        } catch (Exception e) {
            ULog.m29132e("getLabel:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: f */
    public static List<InputMethodInfo> m28995f(Context context) {
        InputMethodManager inputMethodManager;
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return null;
        }
        return inputMethodManager.getInputMethodList();
    }

    /* renamed from: g */
    public static List<C6662a> m28996g(Context context) {
        String[] list;
        if (context == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(Environment.getExternalStorageDirectory() + "/Android/data/");
            if (file.isDirectory() && (list = file.list()) != null && list.length > 0) {
                for (String str : list) {
                    if (str != null && !str.startsWith(".")) {
                        C6662a c6662a = new C6662a();
                        c6662a.f25036a = str;
                        c6662a.f25037b = m28994e(context, str);
                        arrayList.add(c6662a);
                    }
                }
            }
        } catch (Exception e) {
            ULog.m29132e("getAppList:" + e.getMessage());
        }
        return arrayList;
    }

    /* renamed from: h */
    public static ActivityManager.MemoryInfo m28997h(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* renamed from: i */
    public static String m28998i(Context context) {
        return null;
    }

    /* renamed from: j */
    public static String m28999j(Context context) {
        return null;
    }
}

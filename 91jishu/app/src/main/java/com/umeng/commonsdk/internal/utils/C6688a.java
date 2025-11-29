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
public class C6688a {

    /* renamed from: com.umeng.commonsdk.internal.utils.a$a */
    /* loaded from: classes.dex */
    public static class C6689a {

        /* renamed from: a */
        public String f27885a;

        /* renamed from: b */
        public String f27886b;
    }

    /* renamed from: a */
    public static float m3284a(Context context) {
        if (context == null) {
            return 0.0f;
        }
        Configuration configuration = new Configuration();
        try {
            configuration.updateFrom(context.getResources().getConfiguration());
            return configuration.fontScale;
        } catch (Exception e) {
            ULog.m3134e("getFontSize:" + e.getMessage());
            return 0.0f;
        }
    }

    /* renamed from: a */
    public static long m3283a(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m3134e("getAppFirstInstallTime" + e.getMessage());
            return 0L;
        }
    }

    /* renamed from: a */
    public static boolean m3285a() {
        return C6699g.m3253a();
    }

    /* renamed from: b */
    public static long m3280b(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m3134e("getAppLastUpdateTime:" + e.getMessage());
            return 0L;
        }
    }

    /* renamed from: b */
    public static String m3282b() {
        return new SimpleDateFormat().format(new Date());
    }

    /* renamed from: b */
    public static void m3281b(Context context) {
    }

    /* renamed from: c */
    public static int m3278c(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: c */
    public static long m3279c() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    /* renamed from: c */
    public static String m3277c(Context context, String str) {
        try {
            return context.getPackageManager().getInstallerPackageName(str);
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m3134e("getAppInstaller:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    public static int m3275d(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    /* renamed from: d */
    public static int m3274d(Context context, String str) {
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
            ULog.m3134e("getAppUid:" + e.getMessage());
            return 0;
        }
    }

    /* renamed from: d */
    public static String m3276d() {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            String obj = declaredMethod.invoke(null, "net.hostname").toString();
            return (obj == null || obj.equalsIgnoreCase("")) ? obj : HelperUtils.getUmengMD5(obj);
        } catch (Exception e) {
            ULog.m3134e("getHostName:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: e */
    public static DisplayMetrics m3273e(Context context) {
        if (context == null) {
            return null;
        }
        return context.getResources().getDisplayMetrics();
    }

    /* renamed from: e */
    private static String m3272e(Context context, String str) {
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
            ULog.m3134e("getLabel:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: f */
    public static List<InputMethodInfo> m3271f(Context context) {
        InputMethodManager inputMethodManager;
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return null;
        }
        return inputMethodManager.getInputMethodList();
    }

    /* renamed from: g */
    public static List<C6689a> m3270g(Context context) {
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
                        C6689a c6689a = new C6689a();
                        c6689a.f27885a = str;
                        c6689a.f27886b = m3272e(context, str);
                        arrayList.add(c6689a);
                    }
                }
            }
        } catch (Exception e) {
            ULog.m3134e("getAppList:" + e.getMessage());
        }
        return arrayList;
    }

    /* renamed from: h */
    public static ActivityManager.MemoryInfo m3269h(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* renamed from: i */
    public static String m3268i(Context context) {
        return null;
    }

    /* renamed from: j */
    public static String m3267j(Context context) {
        return null;
    }
}

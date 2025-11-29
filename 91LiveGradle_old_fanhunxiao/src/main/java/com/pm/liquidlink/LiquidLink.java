package com.pm.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.io.liquidlink.C2059b;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;
import com.pm.liquidlink.p089c.C2718c;

/* renamed from: com.pm.liquidlink.LiquidLink */
public class LiquidLink {

    /* renamed from: a */
    private static C2059b f1777a;

    /* renamed from: b */
    private static volatile boolean f1778b;

    private LiquidLink() {
    }

    /* renamed from: a */
    private static String m2062a(Context context) {
        Bundle bundle;
        Object obj = null;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (!(applicationInfo == null || (bundle = applicationInfo.metaData) == null)) {
                obj = bundle.get("com.pm.liquidlink.APP_KEY");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (obj == null) {
            return "";
        }
        try {
            return String.valueOf(obj);
        } catch (Exception unused2) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m2063a() {
        if (f1778b) {
            return true;
        }
        if (C2718c.f1804a) {
            C2718c.m2094d("请先调用 init(Context) 初始化", new Object[0]);
        }
        return false;
    }

    public static boolean checkYYB(Intent intent) {
        return f1777a.mo33364b(intent);
    }

    public static void getInstall(AppInstallListener appInstallListener) {
        getInstall(appInstallListener, 0);
    }

    public static void getInstall(AppInstallListener appInstallListener, int i) {
        if (!m2063a()) {
            appInstallListener.onInstallFinish(null, null);
        } else {
            f1777a.mo33361a((long) i, appInstallListener);
        }
    }

    public static boolean getWakeUpYYB(Intent intent, AppWakeUpListener appWakeUpListener) {
        if (!m2063a() || !checkYYB(intent)) {
            return false;
        }
        f1777a.mo33362a(appWakeUpListener);
        return true;
    }

    public static void init(Context context) {
        init(context, m2062a(context));
    }

    public static void init(Context context, String str) {
        if (context == null) {
            throw new IllegalArgumentException("context不能为空");
        } else if (!TextUtils.isEmpty(str)) {
            if (C2718c.f1804a) {
                C2718c.m2092b("SDK VERSION : %s", "2.5.0");
            }
            synchronized (LiquidLink.class) {
                if (!f1778b) {
                    if (f1777a == null) {
                        f1777a = C2059b.m1742a(context);
                        f1777a.mo33363a(str);
                    }
                    f1778b = true;
                }
            }
        } else {
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        }
    }
}

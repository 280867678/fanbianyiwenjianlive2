package com.p054pm.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.jess.arms.utils.DeviceUtils;
import com.p037io.liquidlink.C3043b;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.listener.GetUpdateApkListener;
import com.p054pm.liquidlink.p057c.C3590c;

/* renamed from: com.pm.liquidlink.LiquidLink */
/* loaded from: classes7.dex */
public class LiquidLink {

    /* renamed from: a */
    private static C3043b f1466a;

    /* renamed from: b */
    private static volatile boolean f1467b;

    private LiquidLink() {
    }

    /* renamed from: a */
    private static String m1419a(Context context) {
        Bundle bundle;
        Object obj = null;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (!(applicationInfo == null || (bundle = applicationInfo.metaData) == null)) {
                obj = bundle.get(DeviceUtils.META_APPKEY);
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
    private static boolean m1420a() {
        if (f1467b) {
            return true;
        }
        if (C3590c.f1496a) {
            C3590c.m1388d("请先调用 init(Context) 初始化", new Object[0]);
        }
        return false;
    }

    public static boolean checkYYB(Intent intent) {
        return f1466a.m1618b(intent);
    }

    public static void getInstall(AppInstallListener appInstallListener) {
        getInstall(appInstallListener, 0);
    }

    public static void getInstall(AppInstallListener appInstallListener, int i) {
        if (!m1420a()) {
            appInstallListener.onInstallFinish(null, null);
        } else {
            f1466a.m1628a(i, appInstallListener);
        }
    }

    public static void getUpdateApk(GetUpdateApkListener getUpdateApkListener) {
        if (!m1420a()) {
            getUpdateApkListener.onGetFinish(null);
        } else {
            f1466a.m1622a(getUpdateApkListener);
        }
    }

    public static boolean getWakeUp(Intent intent, AppWakeUpListener appWakeUpListener) {
        if (!m1420a() || !isValidIntent(intent)) {
            return false;
        }
        f1466a.m1625a(intent, appWakeUpListener);
        return true;
    }

    public static boolean getWakeUpYYB(Intent intent, AppWakeUpListener appWakeUpListener) {
        if (!m1420a() || !checkYYB(intent)) {
            return false;
        }
        f1466a.m1623a(appWakeUpListener);
        return true;
    }

    public static void init(Context context) {
        init(context, m1419a(context));
    }

    public static void init(Context context, String str) {
        if (context == null) {
            throw new IllegalArgumentException("context不能为空");
        } else if (!TextUtils.isEmpty(str)) {
            if (C3590c.f1496a) {
                C3590c.m1390b("SDK VERSION : %s", "2.5.0");
            }
            synchronized (LiquidLink.class) {
                if (!f1467b) {
                    if (f1466a == null) {
                        f1466a = C3043b.m1627a(context);
                        f1466a.m1621a(str);
                    }
                    f1467b = true;
                }
            }
        } else {
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        }
    }

    public static void init(Context context, String str, String str2) {
        if (context == null) {
            throw new IllegalArgumentException("context不能为空");
        } else if (!TextUtils.isEmpty(str)) {
            if (C3590c.f1496a) {
                C3590c.m1390b("SDK VERSION : %s", "2.5.0");
            }
            synchronized (LiquidLink.class) {
                if (!f1467b) {
                    if (f1466a == null) {
                        f1466a = C3043b.m1627a(context);
                        f1466a.m1619a(str, str2);
                    }
                    f1467b = true;
                }
            }
        } else {
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        }
    }

    public static void initDcc(Context context, String str) {
        if (context != null) {
            String a = m1419a(context);
            if (!TextUtils.isEmpty(a)) {
                if (C3590c.f1496a) {
                    C3590c.m1390b("SDK VERSION : %s", "2.5.0");
                }
                synchronized (LiquidLink.class) {
                    if (!f1467b) {
                        if (f1466a == null) {
                            f1466a = C3043b.m1627a(context);
                            f1466a.m1619a(a, str);
                        }
                        f1467b = true;
                    }
                }
                return;
            }
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        }
        throw new IllegalArgumentException("context不能为空");
    }

    public static boolean isValidIntent(Intent intent) {
        return f1466a.m1626a(intent);
    }

    public static void reportEffectPoint(String str, long j) {
        if (m1420a()) {
            f1466a.m1620a(str, j);
        }
    }

    public static void reportRegister() {
        if (m1420a()) {
            f1466a.m1629a();
        }
    }

    public static void setDebug(boolean z) {
        C3590c.f1496a = z;
    }
}

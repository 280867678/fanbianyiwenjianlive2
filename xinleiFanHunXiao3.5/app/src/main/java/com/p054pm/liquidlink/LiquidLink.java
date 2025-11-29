package com.p054pm.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.jess.arms.utils.DeviceUtils;
import com.p037io.liquidlink.C3041b;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.listener.GetUpdateApkListener;
import com.p054pm.liquidlink.p057c.C3578c;

/* renamed from: com.pm.liquidlink.LiquidLink */
/* loaded from: classes8.dex */
public class LiquidLink {

    /* renamed from: a */
    private static C3041b f1465a = null;

    /* renamed from: b */
    private static volatile boolean f1466b = false;

    private LiquidLink() {
    }

    /* renamed from: a */
    private static String m1292a(Context context) {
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
    private static boolean m1293a() {
        if (f1466b) {
            return true;
        }
        if (C3578c.f1495a) {
            C3578c.m1261d("请先调用 init(Context) 初始化", new Object[0]);
        }
        return false;
    }

    public static boolean checkYYB(Intent intent) {
        return f1465a.m1491b(intent);
    }

    public static void getInstall(AppInstallListener appInstallListener) {
        getInstall(appInstallListener, 0);
    }

    public static void getInstall(AppInstallListener appInstallListener, int i) {
        if (!m1293a()) {
            appInstallListener.onInstallFinish(null, null);
        } else {
            f1465a.m1501a(i, appInstallListener);
        }
    }

    public static void getUpdateApk(GetUpdateApkListener getUpdateApkListener) {
        if (!m1293a()) {
            getUpdateApkListener.onGetFinish(null);
        } else {
            f1465a.m1495a(getUpdateApkListener);
        }
    }

    public static boolean getWakeUp(Intent intent, AppWakeUpListener appWakeUpListener) {
        if (!m1293a() || !isValidIntent(intent)) {
            return false;
        }
        f1465a.m1498a(intent, appWakeUpListener);
        return true;
    }

    public static boolean getWakeUpYYB(Intent intent, AppWakeUpListener appWakeUpListener) {
        if (!m1293a() || !checkYYB(intent)) {
            return false;
        }
        f1465a.m1496a(appWakeUpListener);
        return true;
    }

    public static void init(Context context) {
        init(context, m1292a(context));
    }

    public static void init(Context context, String str) {
        if (context == null) {
            throw new IllegalArgumentException("context不能为空");
        } else if (!TextUtils.isEmpty(str)) {
            if (C3578c.f1495a) {
                C3578c.m1263b("SDK VERSION : %s", "2.5.0");
            }
            synchronized (LiquidLink.class) {
                if (!f1466b) {
                    if (f1465a == null) {
                        f1465a = C3041b.m1500a(context);
                        f1465a.m1494a(str);
                    }
                    f1466b = true;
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
            if (C3578c.f1495a) {
                C3578c.m1263b("SDK VERSION : %s", "2.5.0");
            }
            synchronized (LiquidLink.class) {
                if (!f1466b) {
                    if (f1465a == null) {
                        f1465a = C3041b.m1500a(context);
                        f1465a.m1492a(str, str2);
                    }
                    f1466b = true;
                }
            }
        } else {
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        }
    }

    public static void initDcc(Context context, String str) {
        if (context != null) {
            String a = m1292a(context);
            if (!TextUtils.isEmpty(a)) {
                if (C3578c.f1495a) {
                    C3578c.m1263b("SDK VERSION : %s", "2.5.0");
                }
                synchronized (LiquidLink.class) {
                    if (!f1466b) {
                        if (f1465a == null) {
                            f1465a = C3041b.m1500a(context);
                            f1465a.m1492a(a, str);
                        }
                        f1466b = true;
                    }
                }
                return;
            }
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        }
        throw new IllegalArgumentException("context不能为空");
    }

    public static boolean isValidIntent(Intent intent) {
        return f1465a.m1499a(intent);
    }

    public static void reportEffectPoint(String str, long j) {
        if (m1293a()) {
            f1465a.m1493a(str, j);
        }
    }

    public static void reportRegister() {
        if (m1293a()) {
            f1465a.m1502a();
        }
    }

    public static void setDebug(boolean z) {
        C3578c.f1495a = z;
    }
}

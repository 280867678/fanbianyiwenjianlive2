package com.pm.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.io.liquidlink.b;
import com.jess.arms.utils.DeviceUtils;
import com.pm.liquidlink.c.c;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;
import com.pm.liquidlink.listener.GetUpdateApkListener;

/* loaded from: classes7.dex */
public class LiquidLink {
    private static b a;
    private static volatile boolean b;

    private LiquidLink() {
    }

    private static String a(Context context) {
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

    private static boolean a() {
        if (b) {
            return true;
        }
        if (c.a) {
            c.d("请先调用 init(Context) 初始化", new Object[0]);
        }
        return false;
    }

    public static boolean checkYYB(Intent intent) {
        return a.b(intent);
    }

    public static void getInstall(AppInstallListener appInstallListener) {
        getInstall(appInstallListener, 0);
    }

    public static void getInstall(AppInstallListener appInstallListener, int i) {
        if (!a()) {
            appInstallListener.onInstallFinish(null, null);
        } else {
            a.a(i, appInstallListener);
        }
    }

    public static void getUpdateApk(GetUpdateApkListener getUpdateApkListener) {
        if (!a()) {
            getUpdateApkListener.onGetFinish(null);
        } else {
            a.a(getUpdateApkListener);
        }
    }

    public static boolean getWakeUp(Intent intent, AppWakeUpListener appWakeUpListener) {
        if (!a() || !isValidIntent(intent)) {
            return false;
        }
        a.a(intent, appWakeUpListener);
        return true;
    }

    public static boolean getWakeUpYYB(Intent intent, AppWakeUpListener appWakeUpListener) {
        if (!a() || !checkYYB(intent)) {
            return false;
        }
        a.a(appWakeUpListener);
        return true;
    }

    public static void init(Context context) {
        init(context, a(context));
    }

    public static void init(Context context, String str) {
        if (context == null) {
            throw new IllegalArgumentException("context不能为空");
        } else if (!TextUtils.isEmpty(str)) {
            if (c.a) {
                c.b("SDK VERSION : %s", "2.5.0");
            }
            synchronized (LiquidLink.class) {
                if (!b) {
                    if (a == null) {
                        a = b.a(context);
                        a.a(str);
                    }
                    b = true;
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
            if (c.a) {
                c.b("SDK VERSION : %s", "2.5.0");
            }
            synchronized (LiquidLink.class) {
                if (!b) {
                    if (a == null) {
                        a = b.a(context);
                        a.a(str, str2);
                    }
                    b = true;
                }
            }
        } else {
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        }
    }

    public static void initDcc(Context context, String str) {
        if (context != null) {
            String a2 = a(context);
            if (!TextUtils.isEmpty(a2)) {
                if (c.a) {
                    c.b("SDK VERSION : %s", "2.5.0");
                }
                synchronized (LiquidLink.class) {
                    if (!b) {
                        if (a == null) {
                            a = b.a(context);
                            a.a(a2, str);
                        }
                        b = true;
                    }
                }
                return;
            }
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        }
        throw new IllegalArgumentException("context不能为空");
    }

    public static boolean isValidIntent(Intent intent) {
        return a.a(intent);
    }

    public static void reportEffectPoint(String str, long j) {
        if (a()) {
            a.a(str, j);
        }
    }

    public static void reportRegister() {
        if (a()) {
            a.a();
        }
    }

    public static void setDebug(boolean z) {
        c.a = z;
    }
}

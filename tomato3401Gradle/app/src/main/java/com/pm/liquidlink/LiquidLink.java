package com.pm.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.io.liquidlink.b;
import com.pm.liquidlink.c.c;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;

/* loaded from: classes3.dex */
public class LiquidLink {

    /* renamed from: a  reason: collision with root package name */
    private static b f629a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f630b;

    private LiquidLink() {
    }

    private static String a(Context context) {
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

    private static boolean a() {
        if (f630b) {
            return true;
        }
        if (c.f643a) {
            c.d("请先调用 init(Context) 初始化", new Object[0]);
        }
        return false;
    }

    public static boolean checkYYB(Intent intent) {
        return f629a.b(intent);
    }

    public static void getInstall(AppInstallListener appInstallListener) {
        getInstall(appInstallListener, 0);
    }

    public static void getInstall(AppInstallListener appInstallListener, int i) {
        if (!a()) {
            appInstallListener.onInstallFinish(null, null);
        } else {
            f629a.a(i, appInstallListener);
        }
    }

    public static boolean getWakeUpYYB(Intent intent, AppWakeUpListener appWakeUpListener) {
        if (!a() || !checkYYB(intent)) {
            return false;
        }
        f629a.a(appWakeUpListener);
        return true;
    }

    public static void init(Context context) {
        init(context, a(context));
    }

    public static void init(Context context, String str) {
        if (context == null) {
            throw new IllegalArgumentException("context不能为空");
        } else if (!TextUtils.isEmpty(str)) {
            if (c.f643a) {
                c.b("SDK VERSION : %s", "2.5.0");
            }
            synchronized (LiquidLink.class) {
                if (!f630b) {
                    if (f629a == null) {
                        f629a = b.a(context);
                        f629a.a(str);
                    }
                    f630b = true;
                }
            }
        } else {
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        }
    }
}

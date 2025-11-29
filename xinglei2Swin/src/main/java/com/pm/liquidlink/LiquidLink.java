package com.pm.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.io.liquidlink.b;
import com.pm.liquidlink.c.c;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;
import com.pm.liquidlink.listener.GetUpdateApkListener;

public class LiquidLink {
    private static b a;
    private static volatile boolean b;

    private LiquidLink() {
    }

    private static java.lang.String a(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.pm.liquidlink.LiquidLink.a(android.content.Context):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = r3.getPackageManager();
        r3 = r3.getPackageName();
        r2 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r3 = r1.getApplicationInfo(r3, r2);
        if (r3 == 0) goto L_0x001e;
        r3 = r3.metaData;
        if (r3 == 0) goto L_0x001e;
        r1 = "com.pm.liquidlink.APP_KEY";
        r3 = r3.get(r1);
        r0 = r3;
        goto L_0x001e;
        if (r0 == 0) goto L_0x0025;
        r3 = java.lang.String.valueOf(r0);
        return r3;
        r3 = "";
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pm.liquidlink.LiquidLink.a(android.content.Context):java.lang.String");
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
        if (a()) {
            a.a((long) i, appInstallListener);
        } else {
            appInstallListener.onInstallFinish(null, null);
        }
    }

    public static void getUpdateApk(GetUpdateApkListener getUpdateApkListener) {
        if (a()) {
            a.a(getUpdateApkListener);
        } else {
            getUpdateApkListener.onGetFinish(null);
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
        } else if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        } else {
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
        }
    }

    public static void init(Context context, String str, String str2) {
        if (context == null) {
            throw new IllegalArgumentException("context不能为空");
        } else if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
        } else {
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
        }
    }

    public static void initDcc(Context context, String str) {
        if (context != null) {
            Object a = a(context);
            if (TextUtils.isEmpty(a)) {
                throw new IllegalArgumentException("请在AndroidManifest.xml中配置LiquidLink提供的AppKey");
            }
            if (c.a) {
                c.b("SDK VERSION : %s", "2.5.0");
            }
            synchronized (LiquidLink.class) {
                if (!b) {
                    if (a == null) {
                        a = b.a(context);
                        a.a(a, str);
                    }
                    b = true;
                }
            }
            return;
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

package cn.jpush.android.p158r;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p156p.C1406b;
import java.io.File;
import java.lang.reflect.Method;

/* renamed from: cn.jpush.android.r.h */
/* loaded from: classes.dex */
public class C1423h {
    /* renamed from: a */
    public static int m18099a(Context context) {
        boolean z = false;
        if (Build.VERSION.SDK_INT < 24) {
            return 0;
        }
        if (!C1406b.f6885c) {
            return !C1320a.m18671a(context, "android.permission.REQUEST_INSTALL_PACKAGES") ? 1281 : 1280;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return 0;
        }
        if (context != null) {
            try {
                z = context.getPackageManager().canRequestPackageInstalls();
                if (!z) {
                    Logger.m18388w("InAppInstallApkUtils", "user not grant the permission of installing app from unknown source");
                } else {
                    Logger.m18398d("InAppInstallApkUtils", "user grant the permission of installing app from unknown source");
                }
            } catch (Throwable th) {
                Logger.m18388w("InAppInstallApkUtils", "get can request package install failed, sdk version: " + Build.VERSION.SDK_INT + ", error: " + th.getMessage());
            }
        }
        return z ? 1286 : 1285;
    }

    /* renamed from: a */
    private static Uri m18096a(File file) {
        if (file == null) {
            return null;
        }
        try {
            new ProcessBuilder("chmod", "777", file.toString()).start();
            return Uri.fromFile(file);
        } catch (Throwable th) {
            Logger.m18388w("InAppInstallApkUtils", "get apk uri error: " + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m18097a(android.content.Context r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            r0 = 1
            r1 = 0
            if (r6 == 0) goto L_0x0076
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            boolean r3 = android.text.TextUtils.isEmpty(r7)     // Catch: Throwable -> 0x0049
            if (r3 != 0) goto L_0x0076
            java.lang.String r3 = "com.android.browser"
            boolean r3 = cn.jpush.android.p141ad.C1320a.m18646d(r6, r3)     // Catch: Throwable -> 0x0049
            if (r3 == 0) goto L_0x003a
            android.content.Intent r3 = new android.content.Intent     // Catch: Throwable -> 0x0049
            r3.<init>()     // Catch: Throwable -> 0x0049
            java.lang.String r4 = "android.intent.action.VIEW"
            r3.setAction(r4)     // Catch: Throwable -> 0x0049
            android.net.Uri r4 = android.net.Uri.parse(r7)     // Catch: Throwable -> 0x0049
            r3.setData(r4)     // Catch: Throwable -> 0x0049
            r3.setFlags(r2)     // Catch: Throwable -> 0x0049
            java.lang.String r4 = "com.android.browser"
            java.lang.String r5 = "com.android.browser.BrowserActivity"
            r3.setClassName(r4, r5)     // Catch: Throwable -> 0x0049
            java.lang.String r4 = "infoProvider"
            java.lang.String r5 = "JPush"
            r3.putExtra(r4, r5)     // Catch: Throwable -> 0x0049
            r6.startActivity(r3)     // Catch: Throwable -> 0x0049
            goto L_0x0077
        L_0x003a:
            java.lang.String r3 = "InAppInstallApkUtils"
            java.lang.String r4 = "install apk not found com.android.browser,user will choose other browser"
            cn.jpush.android.helper.Logger.m18397dd(r3, r4)     // Catch: Throwable -> 0x0049
            java.lang.Throwable r3 = new java.lang.Throwable     // Catch: Throwable -> 0x0049
            java.lang.String r4 = "not found com.android.browser,user will choose other browser"
            r3.<init>(r4)     // Catch: Throwable -> 0x0049
            throw r3     // Catch: Throwable -> 0x0049
        L_0x0049:
            android.content.Intent r7 = android.content.Intent.parseUri(r7, r1)     // Catch: Throwable -> 0x005b
            r7.setFlags(r2)     // Catch: Throwable -> 0x005b
            java.lang.String r2 = "infoProvider"
            java.lang.String r3 = "JPush"
            r7.putExtra(r2, r3)     // Catch: Throwable -> 0x005b
            r6.startActivity(r7)     // Catch: Throwable -> 0x005b
            goto L_0x0077
        L_0x005b:
            r7 = move-exception
            java.lang.String r0 = "InAppInstallApkUtils"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "[installByWeb] start install apk fail by web error:"
            r2.append(r3)
            java.lang.String r7 = r7.getMessage()
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            cn.jpush.android.helper.Logger.m18388w(r0, r7)
        L_0x0076:
            r0 = 0
        L_0x0077:
            if (r0 == 0) goto L_0x007c
            r7 = 1275(0x4fb, float:1.787E-42)
            goto L_0x007e
        L_0x007c:
            r7 = 1274(0x4fa, float:1.785E-42)
        L_0x007e:
            cn.jpush.android.helper.C1374c.m18377a(r8, r7, r6)
            if (r0 == 0) goto L_0x00a5
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r8)
            java.lang.String r0 = ","
            r7.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r7.append(r0)
            java.lang.String r0 = ","
            r7.append(r0)
            r7.append(r9)
            r7.toString()
            cn.jpush.android.p156p.C1406b.m18212a(r6, r8, r9)
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p158r.C1423h.m18097a(android.content.Context, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* renamed from: a */
    public static boolean m18098a(Context context, String str) {
        return Build.VERSION.SDK_INT >= 26 ? m18093d(context, str) : Build.VERSION.SDK_INT >= 24 ? m18094c(context, str) : m18095b(context, str);
    }

    /* renamed from: b */
    private static boolean m18095b(Context context, String str) {
        try {
            if (m18096a(new File(str)) == null || context == null) {
                return false;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse("file://" + str), "application/vnd.android.package-archive");
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            Logger.m18388w("InAppInstallApkUtils", "[startInstall] error, " + th.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m18094c(Context context, String str) {
        Throwable th;
        ProviderInfo j;
        boolean z = false;
        if (context == null) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (j = C1320a.m18635j(context)) == null) {
                return false;
            }
            Method method = Class.forName(j.name).getMethod("getUriForFile", Context.class, String.class, File.class);
            String str2 = j.authority;
            Object[] objArr = {context, str2, new File(str)};
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            intent.addFlags(1);
            intent.setDataAndType((Uri) method.invoke(null, objArr), "application/vnd.android.package-archive");
            context.startActivity(intent);
            try {
                Logger.m18398d("InAppInstallApkUtils", "[startInstallN] method: " + method.getName() + ", authority: " + str2 + ", className: " + j.name);
                return true;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                Logger.m18388w("InAppInstallApkUtils", "[startInstallN] FileProvider start install failed, error: " + th.getMessage());
                return z;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: d */
    private static boolean m18093d(Context context, String str) {
        if (context == null) {
            return false;
        }
        boolean z = true;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                z = context.getPackageManager().canRequestPackageInstalls();
            }
            if (!z) {
                Logger.m18388w("InAppInstallApkUtils", "need grand permission");
            }
            return m18094c(context, str);
        } catch (Throwable unused) {
            return false;
        }
    }
}

package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.a;
import com.tencent.smtt.utils.b;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TbsShareManager {
    private static Context a;
    private static boolean b;
    private static String c;
    private static String d;
    private static int e;
    private static String f;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static String j;
    private static boolean k;
    private static boolean l;
    public static boolean mHasQueryed;

    static int a(Context context, boolean z) {
        b(context, z);
        return e;
    }

    static String a() {
        return d;
    }

    static void a(Context context) {
        String str = "TbsShareManager";
        TbsLog.i(str, "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            a(context, tbsLinuxToolsJni, o.a().q(context));
            File r = o.a().r(context);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("shareTbsCore tbsShareDir is ");
            stringBuilder.append(r.getAbsolutePath());
            TbsLog.i(str, stringBuilder.toString());
            tbsLinuxToolsJni.a(r.getAbsolutePath(), "755");
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("shareTbsCore tbsShareDir error is ");
            stringBuilder2.append(th.getMessage());
            stringBuilder2.append(" ## ");
            stringBuilder2.append(th.getCause());
            TbsLog.i(str, stringBuilder2.toString());
            th.printStackTrace();
        }
    }

    private static void a(Context context, int i) {
        if (!TbsPVConfig.getInstance(a).isDisableHostBackupCore() && o.a().t(context)) {
            String[] strArr = new String[]{TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("find host backup core to unzip #1");
            stringBuilder.append(Log.getStackTraceString(new Throwable()));
            String str = "TbsShareManager";
            TbsLog.i(str, stringBuilder.toString());
            int length = strArr.length;
            int i2 = 0;
            while (i2 < length) {
                File backupCoreFile;
                StringBuilder stringBuilder2;
                String str2;
                String str3 = strArr[i2];
                String str4 = " packageName is ";
                if (i == getBackupCoreVersion(context, str3)) {
                    if (o.a().f(getPackageContext(context, str3, false))) {
                        backupCoreFile = getBackupCoreFile(context, str3);
                        if (a.a(context, backupCoreFile, 0, i)) {
                            stringBuilder2 = new StringBuilder();
                            str2 = "find host backup core to unzip normal coreVersion is ";
                        }
                    }
                    i2++;
                } else {
                    if (i == getBackupDecoupleCoreVersion(context, str3)) {
                        if (o.a().f(getPackageContext(context, str3, false))) {
                            backupCoreFile = getBackupDecoupleCoreFile(context, str3);
                            if (a.a(context, backupCoreFile, 0, i)) {
                                stringBuilder2 = new StringBuilder();
                                str2 = "find host backup core to unzip decouple coreVersion is ";
                            }
                        }
                    } else {
                        continue;
                    }
                    i2++;
                }
                stringBuilder2.append(str2);
                stringBuilder2.append(i);
                stringBuilder2.append(str4);
                stringBuilder2.append(str3);
                TbsLog.i(str, stringBuilder2.toString());
                o.a().b(context, backupCoreFile, i);
                break;
            }
            o.a().b();
        }
    }

    private static void a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        String str = "TbsShareManager";
        TbsLog.i(str, "shareAllDirsAndFiles #1");
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("shareAllDirsAndFiles dir is ");
                stringBuilder.append(file.getAbsolutePath());
                TbsLog.i(str, stringBuilder.toString());
                String str2 = "755";
                tbsLinuxToolsJni.a(file.getAbsolutePath(), str2);
                for (File file2 : file.listFiles()) {
                    if (file2.isFile()) {
                        int indexOf = file2.getAbsolutePath().indexOf(".so");
                        String absolutePath = file2.getAbsolutePath();
                        if (indexOf > 0) {
                            tbsLinuxToolsJni.a(absolutePath, str2);
                        } else {
                            tbsLinuxToolsJni.a(absolutePath, "644");
                        }
                    } else if (file2.isDirectory()) {
                        a(context, tbsLinuxToolsJni, file2);
                    } else {
                        TbsLog.e(str, "unknown file type.", true);
                    }
                }
            }
        }
    }

    static void b(Context context) {
        try {
            a(context, new TbsLinuxToolsJni(context), o.a().p(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    static boolean b(Context context, boolean z) {
        if (i(context)) {
            return true;
        }
        if (z) {
            QbSdk.a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        }
        return false;
    }

    static String c(Context context) {
        j(context);
        return d;
    }

    private static void c(android.content.Context r1, boolean r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.TbsShareManager.c(android.content.Context, boolean):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = "core_info";
        r1 = getTbsShareFile(r6, r1);
        if (r1 != 0) goto L_0x000a;
        return;
        r2 = new java.io.FileInputStream;
        r2.<init>(r1);
        r3 = new java.io.BufferedInputStream;
        r3.<init>(r2);
        r2 = new java.util.Properties;
        r2.<init>();
        r2.load(r3);
        r4 = "core_disabled";
        r5 = 0;
        r5 = java.lang.String.valueOf(r5);
        r2.setProperty(r4, r5);
        if (r7 == 0) goto L_0x0053;
        r7 = com.tencent.smtt.sdk.o.a();
        r7 = r7.q(r6);
        r7 = r7.getAbsolutePath();
        r4 = r6.getApplicationContext();
        r4 = r4.getPackageName();
        r6 = com.tencent.smtt.utils.b.d(r6);
        r5 = "core_packagename";
        r2.setProperty(r5, r4);
        r4 = "core_path";
        r2.setProperty(r4, r7);
        r7 = "app_version";
        r6 = java.lang.String.valueOf(r6);
        r2.setProperty(r7, r6);
        r6 = new java.io.FileOutputStream;
        r6.<init>(r1);
        r7 = new java.io.BufferedOutputStream;
        r7.<init>(r6);
        r2.store(r7, r0);
        r3.close();
    L_0x0063:
        r7.close();
        goto L_0x007d;
    L_0x0067:
        r6 = move-exception;
        r0 = r7;
        goto L_0x006e;
    L_0x006a:
        r6 = move-exception;
        goto L_0x006e;
    L_0x006c:
        r6 = move-exception;
        r3 = r0;
        r6.printStackTrace();
        if (r3 == 0) goto L_0x0078;
        r3.close();
        goto L_0x0078;
        if (r0 == 0) goto L_0x007d;
        r0.close();
    L_0x007d:
        return;
    L_0x007e:
        r6 = move-exception;
        if (r3 == 0) goto L_0x0086;
        r3.close();
        goto L_0x0086;
        if (r0 == 0) goto L_0x008b;
        r0.close();
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.c(android.content.Context, boolean):void");
    }

    static int d(Context context) {
        return a(context, true);
    }

    private static String[] d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        String[] coreProviderAppList = getCoreProviderAppList();
        if (!z) {
            return coreProviderAppList;
        }
        return new String[]{context.getApplicationContext().getPackageName()};
    }

    static Context e(Context context) {
        j(context);
        String str = f;
        Context context2 = null;
        if (str != null) {
            context = getPackageContext(context, str, true);
            if (o.a().f(context)) {
                context2 = context;
            }
        }
        return c != null ? a : context2;
    }

    static synchronized java.lang.String f(android.content.Context r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.sdk.TbsShareManager.class;
        monitor-enter(r0);
        r1 = 0;
        r2 = "core_info";	 Catch:{ all -> 0x003c }
        r5 = getTbsShareFile(r5, r2);	 Catch:{ all -> 0x003c }
        if (r5 != 0) goto L_0x000e;
    L_0x000c:
        monitor-exit(r0);
        return r1;
    L_0x000e:
        r2 = new java.io.FileInputStream;	 Catch:{ all -> 0x003c }
        r2.<init>(r5);	 Catch:{ all -> 0x003c }
        r5 = new java.io.BufferedInputStream;	 Catch:{ all -> 0x003c }
        r5.<init>(r2);	 Catch:{ all -> 0x003c }
        r2 = new java.util.Properties;	 Catch:{ all -> 0x003a }
        r2.<init>();	 Catch:{ all -> 0x003a }
        r2.load(r5);	 Catch:{ all -> 0x003a }
        r3 = "core_packagename";	 Catch:{ all -> 0x003a }
        r4 = "";	 Catch:{ all -> 0x003a }
        r2 = r2.getProperty(r3, r4);	 Catch:{ all -> 0x003a }
        r3 = "";	 Catch:{ all -> 0x003a }
        r3 = r3.equals(r2);	 Catch:{ all -> 0x003a }
        if (r3 != 0) goto L_0x0035;
    L_0x0030:
        r5.close();	 Catch:{ Exception -> 0x0033 }
    L_0x0033:
        monitor-exit(r0);
        return r2;
    L_0x0035:
        r5.close();	 Catch:{ Exception -> 0x0038 }
    L_0x0038:
        monitor-exit(r0);
        return r1;
    L_0x003a:
        r2 = move-exception;
        goto L_0x003e;
    L_0x003c:
        r2 = move-exception;
        r5 = r1;
    L_0x003e:
        r2.printStackTrace();	 Catch:{ all -> 0x004b }
        if (r5 == 0) goto L_0x0049;
    L_0x0043:
        r5.close();	 Catch:{ Exception -> 0x0049 }
        goto L_0x0049;
    L_0x0047:
        r5 = move-exception;
        goto L_0x0052;
    L_0x0049:
        monitor-exit(r0);
        return r1;
    L_0x004b:
        r1 = move-exception;
        if (r5 == 0) goto L_0x0051;
    L_0x004e:
        r5.close();	 Catch:{ Exception -> 0x0051 }
    L_0x0051:
        throw r1;	 Catch:{ all -> 0x0047 }
    L_0x0052:
        monitor-exit(r0);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.f(android.content.Context):java.lang.String");
    }

    public static int findCoreForThirdPartyApp(Context context) {
        ApplicationInfo applicationInfo;
        n(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("core_info mAvailableCoreVersion is ");
        stringBuilder.append(e);
        stringBuilder.append(" mAvailableCorePath is ");
        stringBuilder.append(d);
        stringBuilder.append(" mSrcPackageName is ");
        stringBuilder.append(f);
        String str = "TbsShareManager";
        TbsLog.i(str, stringBuilder.toString());
        if (f == null) {
            TbsLog.e(str, "mSrcPackageName is null !!!");
        }
        String str2 = f;
        Object obj;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!(k(context) || l(context))) {
                e = 0;
                d = null;
                f = null;
                str2 = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
            }
            if (e > 0) {
                applicationInfo = context.getApplicationInfo();
                if (!"com.tencent.android.qqdownloader".equals(applicationInfo.packageName)) {
                    if ("com.jd.jrapp".equals(applicationInfo.packageName)) {
                        obj = null;
                        if ((obj != null ? QbSdk.a(context, e) : false) || g) {
                            e = 0;
                            d = null;
                            f = null;
                            TbsLog.i(str, "core_info error QbSdk.isX5Disabled ");
                        }
                    }
                }
                obj = 1;
                if (obj != null) {
                }
                e = 0;
                d = null;
                f = null;
                TbsLog.i(str, "core_info error QbSdk.isX5Disabled ");
            }
            return e;
        }
        if (e != o.a().a(c)) {
            e = 0;
            d = null;
            f = null;
            stringBuilder = new StringBuilder();
            stringBuilder.append("check AppDefined core is error src is ");
            stringBuilder.append(e);
            stringBuilder.append(" dest is ");
            stringBuilder.append(o.a().a(c));
            str2 = stringBuilder.toString();
        }
        if (e > 0) {
            applicationInfo = context.getApplicationInfo();
            if ("com.tencent.android.qqdownloader".equals(applicationInfo.packageName)) {
                if ("com.jd.jrapp".equals(applicationInfo.packageName)) {
                    obj = null;
                    if (obj != null) {
                    }
                    e = 0;
                    d = null;
                    f = null;
                    TbsLog.i(str, "core_info error QbSdk.isX5Disabled ");
                }
            }
            obj = 1;
            if (obj != null) {
            }
            e = 0;
            d = null;
            f = null;
            TbsLog.i(str, "core_info error QbSdk.isX5Disabled ");
        }
        return e;
        TbsLog.i(str, str2);
        if (e > 0) {
            applicationInfo = context.getApplicationInfo();
            if ("com.tencent.android.qqdownloader".equals(applicationInfo.packageName)) {
                if ("com.jd.jrapp".equals(applicationInfo.packageName)) {
                    obj = null;
                    if (obj != null) {
                    }
                    e = 0;
                    d = null;
                    f = null;
                    TbsLog.i(str, "core_info error QbSdk.isX5Disabled ");
                }
            }
            obj = 1;
            if (obj != null) {
            }
            e = 0;
            d = null;
            f = null;
            TbsLog.i(str, "core_info error QbSdk.isX5Disabled ");
        }
        return e;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) {
        if (context == null) {
            return false;
        }
        if (o.a().a(context, null)) {
            return false;
        }
        String str = TbsConfig.APP_DEMO;
        int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str);
        if (sharedTbsCoreVersion <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), str, o.a().q(getPackageContext(context, str, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(android.content.Context r14, boolean r15) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.sdk.QbSdk.isNeedInitX5FirstTime();	 Catch:{ Exception -> 0x0243 }
        if (r0 != 0) goto L_0x0007;	 Catch:{ Exception -> 0x0243 }
    L_0x0006:
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x0007:
        r0 = isThirdPartyApp(r14);	 Catch:{ Exception -> 0x0243 }
        if (r0 != 0) goto L_0x000e;	 Catch:{ Exception -> 0x0243 }
    L_0x000d:
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x000e:
        r0 = com.tencent.smtt.sdk.QbSdk.getOnlyDownload();	 Catch:{ Exception -> 0x0243 }
        if (r0 == 0) goto L_0x0015;	 Catch:{ Exception -> 0x0243 }
    L_0x0014:
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x0015:
        r0 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x0243 }
        r0 = r0.r(r14);	 Catch:{ Exception -> 0x0243 }
        if (r0 != 0) goto L_0x0020;	 Catch:{ Exception -> 0x0243 }
    L_0x001f:
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x0020:
        if (r15 == 0) goto L_0x0030;	 Catch:{ Exception -> 0x0243 }
    L_0x0022:
        r15 = new java.io.File;	 Catch:{ Exception -> 0x0243 }
        r1 = "core_info";	 Catch:{ Exception -> 0x0243 }
        r15.<init>(r0, r1);	 Catch:{ Exception -> 0x0243 }
        r15 = r15.exists();	 Catch:{ Exception -> 0x0243 }
        if (r15 == 0) goto L_0x0030;	 Catch:{ Exception -> 0x0243 }
    L_0x002f:
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x0030:
        r15 = c;	 Catch:{ Exception -> 0x0243 }
        r0 = "#";
        r1 = " ";
        r2 = 1;
        r3 = "TbsShareManager";
        if (r15 == 0) goto L_0x0088;
    L_0x003b:
        r15 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x0243 }
        r4 = c;	 Catch:{ Exception -> 0x0243 }
        r15 = r15.a(r4);	 Catch:{ Exception -> 0x0243 }
        if (r15 <= 0) goto L_0x0088;	 Catch:{ Exception -> 0x0243 }
    L_0x0047:
        r4 = c;	 Catch:{ Exception -> 0x0243 }
        d = r4;	 Catch:{ Exception -> 0x0243 }
        r4 = "AppDefined";	 Catch:{ Exception -> 0x0243 }
        f = r4;	 Catch:{ Exception -> 0x0243 }
        e = r15;	 Catch:{ Exception -> 0x0243 }
        r15 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0243 }
        r15.<init>();	 Catch:{ Exception -> 0x0243 }
        r4 = "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: ";	 Catch:{ Exception -> 0x0243 }
        r15.append(r4);	 Catch:{ Exception -> 0x0243 }
        r4 = e;	 Catch:{ Exception -> 0x0243 }
        r15.append(r4);	 Catch:{ Exception -> 0x0243 }
        r15.append(r1);	 Catch:{ Exception -> 0x0243 }
        r1 = new java.lang.Throwable;	 Catch:{ Exception -> 0x0243 }
        r1.<init>(r0);	 Catch:{ Exception -> 0x0243 }
        r0 = android.util.Log.getStackTraceString(r1);	 Catch:{ Exception -> 0x0243 }
        r15.append(r0);	 Catch:{ Exception -> 0x0243 }
        r15 = r15.toString();	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r15);	 Catch:{ Exception -> 0x0243 }
        r15 = e;	 Catch:{ Exception -> 0x0243 }
        r15 = java.lang.Integer.toString(r15);	 Catch:{ Exception -> 0x0243 }
        r0 = f;	 Catch:{ Exception -> 0x0243 }
        r1 = d;	 Catch:{ Exception -> 0x0243 }
        r2 = java.lang.Integer.toString(r2);	 Catch:{ Exception -> 0x0243 }
        writeProperties(r14, r15, r0, r1, r2);	 Catch:{ Exception -> 0x0243 }
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x0088:
        r15 = "forceToLoadX5ForThirdApp #1";	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r15);	 Catch:{ Exception -> 0x0243 }
        r15 = h(r14);	 Catch:{ Exception -> 0x0243 }
        r4 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x0243 }
        r4 = r4.i(r14);	 Catch:{ Exception -> 0x0243 }
        r5 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0243 }
        r5.<init>();	 Catch:{ Exception -> 0x0243 }
        r6 = "forceToLoadX5ForThirdApp coreVersionFromConfig is ";	 Catch:{ Exception -> 0x0243 }
        r5.append(r6);	 Catch:{ Exception -> 0x0243 }
        r5.append(r15);	 Catch:{ Exception -> 0x0243 }
        r5 = r5.toString();	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r5);	 Catch:{ Exception -> 0x0243 }
        r5 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0243 }
        r5.<init>();	 Catch:{ Exception -> 0x0243 }
        r6 = "forceToLoadX5ForThirdApp coreVersionFromCoreShare is ";	 Catch:{ Exception -> 0x0243 }
        r5.append(r6);	 Catch:{ Exception -> 0x0243 }
        r5.append(r4);	 Catch:{ Exception -> 0x0243 }
        r5 = r5.toString();	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r5);	 Catch:{ Exception -> 0x0243 }
        r5 = getCoreProviderAppList();	 Catch:{ Exception -> 0x0243 }
        r6 = r5.length;	 Catch:{ Exception -> 0x0243 }
        r7 = 0;	 Catch:{ Exception -> 0x0243 }
        r8 = 0;	 Catch:{ Exception -> 0x0243 }
    L_0x00c8:
        r9 = 0;	 Catch:{ Exception -> 0x0243 }
        if (r8 >= r6) goto L_0x013d;	 Catch:{ Exception -> 0x0243 }
    L_0x00cb:
        r10 = r5[r8];	 Catch:{ Exception -> 0x0243 }
        r11 = getCoreShareDecoupleCoreVersion(r14, r10);	 Catch:{ Exception -> 0x0243 }
        if (r11 < r15) goto L_0x013a;	 Catch:{ Exception -> 0x0243 }
    L_0x00d3:
        if (r11 >= r4) goto L_0x00d6;	 Catch:{ Exception -> 0x0243 }
    L_0x00d5:
        goto L_0x013a;	 Catch:{ Exception -> 0x0243 }
    L_0x00d6:
        if (r11 <= 0) goto L_0x013a;	 Catch:{ Exception -> 0x0243 }
    L_0x00d8:
        r12 = getPackageContext(r14, r10, r2);	 Catch:{ Exception -> 0x0243 }
        r13 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x0243 }
        r12 = r13.c(r14, r12);	 Catch:{ Exception -> 0x0243 }
        r12 = r12.getAbsolutePath();	 Catch:{ Exception -> 0x0243 }
        d = r12;	 Catch:{ Exception -> 0x0243 }
        f = r10;	 Catch:{ Exception -> 0x0243 }
        e = r11;	 Catch:{ Exception -> 0x0243 }
        r10 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0243 }
        r10.<init>();	 Catch:{ Exception -> 0x0243 }
        r11 = "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: ";	 Catch:{ Exception -> 0x0243 }
        r10.append(r11);	 Catch:{ Exception -> 0x0243 }
        r11 = e;	 Catch:{ Exception -> 0x0243 }
        r10.append(r11);	 Catch:{ Exception -> 0x0243 }
        r10.append(r1);	 Catch:{ Exception -> 0x0243 }
        r11 = new java.lang.Throwable;	 Catch:{ Exception -> 0x0243 }
        r11.<init>(r0);	 Catch:{ Exception -> 0x0243 }
        r11 = android.util.Log.getStackTraceString(r11);	 Catch:{ Exception -> 0x0243 }
        r10.append(r11);	 Catch:{ Exception -> 0x0243 }
        r10 = r10.toString();	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r10);	 Catch:{ Exception -> 0x0243 }
        r10 = com.tencent.smtt.sdk.QbSdk.canLoadX5FirstTimeThirdApp(r14);	 Catch:{ Exception -> 0x0243 }
        if (r10 == 0) goto L_0x0134;	 Catch:{ Exception -> 0x0243 }
    L_0x0119:
        r15 = com.tencent.smtt.utils.b.d(r14);	 Catch:{ Exception -> 0x0243 }
        r0 = "forceToLoadX5ForThirdApp #2";	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r0);	 Catch:{ Exception -> 0x0243 }
        r0 = e;	 Catch:{ Exception -> 0x0243 }
        r0 = java.lang.Integer.toString(r0);	 Catch:{ Exception -> 0x0243 }
        r1 = f;	 Catch:{ Exception -> 0x0243 }
        r2 = d;	 Catch:{ Exception -> 0x0243 }
        r15 = java.lang.Integer.toString(r15);	 Catch:{ Exception -> 0x0243 }
        writeProperties(r14, r0, r1, r2, r15);	 Catch:{ Exception -> 0x0243 }
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x0134:
        e = r7;	 Catch:{ Exception -> 0x0243 }
        d = r9;	 Catch:{ Exception -> 0x0243 }
        f = r9;	 Catch:{ Exception -> 0x0243 }
    L_0x013a:
        r8 = r8 + 1;	 Catch:{ Exception -> 0x0243 }
        goto L_0x00c8;	 Catch:{ Exception -> 0x0243 }
    L_0x013d:
        r6 = r5.length;	 Catch:{ Exception -> 0x0243 }
        r8 = 0;	 Catch:{ Exception -> 0x0243 }
    L_0x013f:
        if (r8 >= r6) goto L_0x01ae;	 Catch:{ Exception -> 0x0243 }
    L_0x0141:
        r10 = r5[r8];	 Catch:{ Exception -> 0x0243 }
        r11 = getSharedTbsCoreVersion(r14, r10);	 Catch:{ Exception -> 0x0243 }
        if (r11 < r15) goto L_0x01ab;	 Catch:{ Exception -> 0x0243 }
    L_0x0149:
        if (r11 >= r4) goto L_0x014c;	 Catch:{ Exception -> 0x0243 }
    L_0x014b:
        goto L_0x01ab;	 Catch:{ Exception -> 0x0243 }
    L_0x014c:
        if (r11 <= 0) goto L_0x01ab;	 Catch:{ Exception -> 0x0243 }
    L_0x014e:
        r12 = getPackageContext(r14, r10, r2);	 Catch:{ Exception -> 0x0243 }
        r13 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x0243 }
        r12 = r13.b(r14, r12);	 Catch:{ Exception -> 0x0243 }
        r12 = r12.getAbsolutePath();	 Catch:{ Exception -> 0x0243 }
        d = r12;	 Catch:{ Exception -> 0x0243 }
        f = r10;	 Catch:{ Exception -> 0x0243 }
        e = r11;	 Catch:{ Exception -> 0x0243 }
        r10 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0243 }
        r10.<init>();	 Catch:{ Exception -> 0x0243 }
        r11 = "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: ";	 Catch:{ Exception -> 0x0243 }
        r10.append(r11);	 Catch:{ Exception -> 0x0243 }
        r11 = e;	 Catch:{ Exception -> 0x0243 }
        r10.append(r11);	 Catch:{ Exception -> 0x0243 }
        r10.append(r1);	 Catch:{ Exception -> 0x0243 }
        r11 = new java.lang.Throwable;	 Catch:{ Exception -> 0x0243 }
        r11.<init>(r0);	 Catch:{ Exception -> 0x0243 }
        r11 = android.util.Log.getStackTraceString(r11);	 Catch:{ Exception -> 0x0243 }
        r10.append(r11);	 Catch:{ Exception -> 0x0243 }
        r10 = r10.toString();	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r10);	 Catch:{ Exception -> 0x0243 }
        r10 = com.tencent.smtt.sdk.QbSdk.canLoadX5FirstTimeThirdApp(r14);	 Catch:{ Exception -> 0x0243 }
        if (r10 == 0) goto L_0x01a5;	 Catch:{ Exception -> 0x0243 }
    L_0x018f:
        r15 = com.tencent.smtt.utils.b.d(r14);	 Catch:{ Exception -> 0x0243 }
        r0 = e;	 Catch:{ Exception -> 0x0243 }
        r0 = java.lang.Integer.toString(r0);	 Catch:{ Exception -> 0x0243 }
        r1 = f;	 Catch:{ Exception -> 0x0243 }
        r2 = d;	 Catch:{ Exception -> 0x0243 }
        r15 = java.lang.Integer.toString(r15);	 Catch:{ Exception -> 0x0243 }
        writeProperties(r14, r0, r1, r2, r15);	 Catch:{ Exception -> 0x0243 }
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x01a5:
        e = r7;	 Catch:{ Exception -> 0x0243 }
        d = r9;	 Catch:{ Exception -> 0x0243 }
        f = r9;	 Catch:{ Exception -> 0x0243 }
    L_0x01ab:
        r8 = r8 + 1;	 Catch:{ Exception -> 0x0243 }
        goto L_0x013f;	 Catch:{ Exception -> 0x0243 }
    L_0x01ae:
        r0 = a;	 Catch:{ Exception -> 0x0243 }
        r0 = com.tencent.smtt.sdk.TbsPVConfig.getInstance(r0);	 Catch:{ Exception -> 0x0243 }
        r0 = r0.isDisableHostBackupCore();	 Catch:{ Exception -> 0x0243 }
        if (r0 != 0) goto L_0x0243;	 Catch:{ Exception -> 0x0243 }
    L_0x01ba:
        r0 = java.lang.Thread.currentThread();	 Catch:{ Exception -> 0x0243 }
        r1 = android.os.Looper.getMainLooper();	 Catch:{ Exception -> 0x0243 }
        r1 = r1.getThread();	 Catch:{ Exception -> 0x0243 }
        if (r0 == r1) goto L_0x023e;	 Catch:{ Exception -> 0x0243 }
    L_0x01c8:
        r0 = r5.length;	 Catch:{ Exception -> 0x0243 }
    L_0x01c9:
        if (r7 >= r0) goto L_0x0243;	 Catch:{ Exception -> 0x0243 }
    L_0x01cb:
        r1 = r5[r7];	 Catch:{ Exception -> 0x0243 }
        r2 = getBackupCoreVersion(r14, r1);	 Catch:{ Exception -> 0x0243 }
        r6 = " packageName is ";
        if (r2 < r15) goto L_0x0205;
    L_0x01d5:
        if (r2 >= r4) goto L_0x01d8;
    L_0x01d7:
        goto L_0x0205;
    L_0x01d8:
        if (r2 <= 0) goto L_0x0205;
    L_0x01da:
        r15 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0243 }
        r15.<init>();	 Catch:{ Exception -> 0x0243 }
        r0 = "find host backup core to unzip forceload coreVersion is ";	 Catch:{ Exception -> 0x0243 }
        r15.append(r0);	 Catch:{ Exception -> 0x0243 }
        r15.append(r2);	 Catch:{ Exception -> 0x0243 }
        r15.append(r6);	 Catch:{ Exception -> 0x0243 }
        r15.append(r1);	 Catch:{ Exception -> 0x0243 }
        r15 = r15.toString();	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r15);	 Catch:{ Exception -> 0x0243 }
        r15 = getBackupCoreFile(r14, r1);	 Catch:{ Exception -> 0x0243 }
        r0 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x0243 }
        r0.a(r14, r15, r2);	 Catch:{ Exception -> 0x0243 }
        r14 = "find host backup core to unzip forceload after unzip ";	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r14);	 Catch:{ Exception -> 0x0243 }
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x0205:
        r2 = getBackupDecoupleCoreVersion(r14, r1);	 Catch:{ Exception -> 0x0243 }
        if (r2 < r15) goto L_0x023b;	 Catch:{ Exception -> 0x0243 }
    L_0x020b:
        if (r2 >= r4) goto L_0x020e;	 Catch:{ Exception -> 0x0243 }
    L_0x020d:
        goto L_0x023b;	 Catch:{ Exception -> 0x0243 }
    L_0x020e:
        if (r2 <= 0) goto L_0x023b;	 Catch:{ Exception -> 0x0243 }
    L_0x0210:
        r15 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0243 }
        r15.<init>();	 Catch:{ Exception -> 0x0243 }
        r0 = "find host backup core to unzip forceload decouple coreVersion is ";	 Catch:{ Exception -> 0x0243 }
        r15.append(r0);	 Catch:{ Exception -> 0x0243 }
        r15.append(r2);	 Catch:{ Exception -> 0x0243 }
        r15.append(r6);	 Catch:{ Exception -> 0x0243 }
        r15.append(r1);	 Catch:{ Exception -> 0x0243 }
        r15 = r15.toString();	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r15);	 Catch:{ Exception -> 0x0243 }
        r15 = getBackupCoreFile(r14, r1);	 Catch:{ Exception -> 0x0243 }
        r0 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x0243 }
        r0.a(r14, r15, r2);	 Catch:{ Exception -> 0x0243 }
        r14 = "find host backup decouple core to unzip forceload after unzip ";	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r14);	 Catch:{ Exception -> 0x0243 }
        return;	 Catch:{ Exception -> 0x0243 }
    L_0x023b:
        r7 = r7 + 1;	 Catch:{ Exception -> 0x0243 }
        goto L_0x01c9;	 Catch:{ Exception -> 0x0243 }
    L_0x023e:
        r14 = "in mainthread so do not find host backup core to install ";	 Catch:{ Exception -> 0x0243 }
        com.tencent.smtt.utils.TbsLog.i(r3, r14);	 Catch:{ Exception -> 0x0243 }
    L_0x0243:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.forceToLoadX5ForThirdApp(android.content.Context, boolean):void");
    }

    static String g(Context context) {
        try {
            n(context);
            if (d != null) {
                if (!TextUtils.isEmpty(d)) {
                    StringBuilder stringBuilder = new StringBuilder(d);
                    stringBuilder.append(File.separator);
                    stringBuilder.append("res.apk");
                    return stringBuilder.toString();
                }
            }
            return null;
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("getTbsResourcesPath exception: ");
            stringBuilder2.append(Log.getStackTraceString(th));
            Log.e("", stringBuilder2.toString());
            return null;
        }
    }

    public static java.io.File getBackupCoreFile(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r2 = getPackageContext(r2, r3, r0);	 Catch:{ all -> 0x001f }
        r3 = new java.io.File;	 Catch:{ all -> 0x001f }
        r1 = 4;	 Catch:{ all -> 0x001f }
        r2 = com.tencent.smtt.utils.FileUtil.a(r2, r1);	 Catch:{ all -> 0x001f }
        r3.<init>(r2);	 Catch:{ all -> 0x001f }
        r2 = new java.io.File;	 Catch:{ all -> 0x001f }
        r0 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r0);	 Catch:{ all -> 0x001f }
        r2.<init>(r3, r0);	 Catch:{ all -> 0x001f }
        r3 = r2.exists();	 Catch:{ all -> 0x001f }
        if (r3 == 0) goto L_0x001f;
    L_0x001e:
        return r2;
    L_0x001f:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.getBackupCoreFile(android.content.Context, java.lang.String):java.io.File");
    }

    public static int getBackupCoreVersion(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r2 = getPackageContext(r2, r3, r0);	 Catch:{ all -> 0x0023 }
        r3 = new java.io.File;	 Catch:{ all -> 0x0023 }
        r1 = 4;	 Catch:{ all -> 0x0023 }
        r2 = com.tencent.smtt.utils.FileUtil.a(r2, r1);	 Catch:{ all -> 0x0023 }
        r3.<init>(r2);	 Catch:{ all -> 0x0023 }
        r2 = new java.io.File;	 Catch:{ all -> 0x0023 }
        r1 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r0);	 Catch:{ all -> 0x0023 }
        r2.<init>(r3, r1);	 Catch:{ all -> 0x0023 }
        r3 = r2.exists();	 Catch:{ all -> 0x0023 }
        if (r3 == 0) goto L_0x0023;	 Catch:{ all -> 0x0023 }
    L_0x001e:
        r2 = com.tencent.smtt.utils.a.b(r2);	 Catch:{ all -> 0x0023 }
        return r2;
    L_0x0023:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.getBackupCoreVersion(android.content.Context, java.lang.String):int");
    }

    public static java.io.File getBackupDecoupleCoreFile(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 1;
        r2 = getPackageContext(r2, r3, r0);	 Catch:{ all -> 0x001f }
        r3 = new java.io.File;	 Catch:{ all -> 0x001f }
        r1 = 4;	 Catch:{ all -> 0x001f }
        r2 = com.tencent.smtt.utils.FileUtil.a(r2, r1);	 Catch:{ all -> 0x001f }
        r3.<init>(r2);	 Catch:{ all -> 0x001f }
        r2 = new java.io.File;	 Catch:{ all -> 0x001f }
        r0 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r0);	 Catch:{ all -> 0x001f }
        r2.<init>(r3, r0);	 Catch:{ all -> 0x001f }
        r3 = r2.exists();	 Catch:{ all -> 0x001f }
        if (r3 == 0) goto L_0x001f;
    L_0x001e:
        return r2;
    L_0x001f:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.getBackupDecoupleCoreFile(android.content.Context, java.lang.String):java.io.File");
    }

    public static int getBackupDecoupleCoreVersion(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r2 = getPackageContext(r2, r3, r0);	 Catch:{ all -> 0x0024 }
        r3 = new java.io.File;	 Catch:{ all -> 0x0024 }
        r1 = 4;	 Catch:{ all -> 0x0024 }
        r2 = com.tencent.smtt.utils.FileUtil.a(r2, r1);	 Catch:{ all -> 0x0024 }
        r3.<init>(r2);	 Catch:{ all -> 0x0024 }
        r2 = new java.io.File;	 Catch:{ all -> 0x0024 }
        r1 = 1;	 Catch:{ all -> 0x0024 }
        r1 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r1);	 Catch:{ all -> 0x0024 }
        r2.<init>(r3, r1);	 Catch:{ all -> 0x0024 }
        r3 = r2.exists();	 Catch:{ all -> 0x0024 }
        if (r3 == 0) goto L_0x0024;	 Catch:{ all -> 0x0024 }
    L_0x001f:
        r2 = com.tencent.smtt.utils.a.b(r2);	 Catch:{ all -> 0x0024 }
        return r2;
    L_0x0024:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.getBackupDecoupleCoreVersion(android.content.Context, java.lang.String):int");
    }

    public static boolean getCoreDisabled() {
        return g;
    }

    public static boolean getCoreFormOwn() {
        return k;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, "com.tencent.qqlite"};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        context = getPackageContext(context, str, true);
        return context != null ? o.a().h(context) : 0;
    }

    public static String getHostCorePathAppDefined() {
        return c;
    }

    public static long getHostCoreVersions(Context context) {
        long j = 0;
        for (String str : getCoreProviderAppList()) {
            long sharedTbsCoreVersion;
            long j2;
            if (str.equalsIgnoreCase(TbsConfig.APP_WX)) {
                sharedTbsCoreVersion = (long) getSharedTbsCoreVersion(context, str);
                j2 = 10000000000L;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QQ)) {
                sharedTbsCoreVersion = (long) getSharedTbsCoreVersion(context, str);
                j2 = 100000;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QZONE)) {
                sharedTbsCoreVersion = (long) getSharedTbsCoreVersion(context, str);
                j += sharedTbsCoreVersion;
            } else {
            }
            sharedTbsCoreVersion *= j2;
            j += sharedTbsCoreVersion;
        }
        return j;
    }

    public static android.content.Context getPackageContext(android.content.Context r2, java.lang.String r3, boolean r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r4 == 0) goto L_0x0025;
    L_0x0003:
        r4 = r2.getPackageName();	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        r4 = r4.equals(r3);	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        if (r4 != 0) goto L_0x0025;	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
    L_0x000d:
        r4 = "TbsShareManager";	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        r1 = "gray no core app,skip get context";	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        com.tencent.smtt.utils.TbsLog.i(r4, r1);	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        r4 = com.tencent.smtt.sdk.TbsPVConfig.getInstance(r2);	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        r4 = r4.isEnableNoCoreGray();	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        if (r4 != 0) goto L_0x0024;	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
    L_0x001e:
        r4 = android.os.Build.VERSION.SDK_INT;	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        r1 = 29;	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        if (r4 < r1) goto L_0x0025;	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
    L_0x0024:
        return r0;	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
    L_0x0025:
        r4 = 2;	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        r2 = r2.createPackageContext(r3, r4);	 Catch:{ NameNotFoundException -> 0x002f, Exception -> 0x002b }
        return r2;
    L_0x002b:
        r2 = move-exception;
        r2.printStackTrace();
    L_0x002f:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.getPackageContext(android.content.Context, java.lang.String, boolean):android.content.Context");
    }

    public static int getSharedTbsCoreVersion(Context context, String str) {
        context = getPackageContext(context, str, true);
        return context != null ? o.a().i(context) : 0;
    }

    public static File getTbsShareFile(Context context, String str) {
        File r = o.a().r(context);
        if (r == null) {
            return null;
        }
        File file = new File(r, str);
        if (file.exists()) {
            return file;
        }
        try {
            file.createNewFile();
            return file;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    static synchronized int h(android.content.Context r6) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Exception block dominator not found, method:com.tencent.smtt.sdk.TbsShareManager.h(android.content.Context):int. bs: [B:17:0x004e, B:39:0x006f]
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:86)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = com.tencent.smtt.sdk.TbsShareManager.class;
        monitor-enter(r0);
        r1 = "TbsShareManager";	 Catch:{ all -> 0x0092 }
        r2 = "readCoreVersionFromConfig #1";	 Catch:{ all -> 0x0092 }
        com.tencent.smtt.utils.TbsLog.i(r1, r2);	 Catch:{ all -> 0x0092 }
        r1 = 0;
        r2 = "core_info";	 Catch:{ all -> 0x006b }
        r6 = getTbsShareFile(r6, r2);	 Catch:{ all -> 0x006b }
        r2 = 0;	 Catch:{ all -> 0x006b }
        if (r6 != 0) goto L_0x001d;	 Catch:{ all -> 0x006b }
    L_0x0014:
        r6 = "TbsShareManager";	 Catch:{ all -> 0x006b }
        r3 = "readCoreVersionFromConfig #2";	 Catch:{ all -> 0x006b }
        com.tencent.smtt.utils.TbsLog.i(r6, r3);	 Catch:{ all -> 0x006b }
        monitor-exit(r0);
        return r2;
    L_0x001d:
        r3 = new java.io.FileInputStream;	 Catch:{ all -> 0x006b }
        r3.<init>(r6);	 Catch:{ all -> 0x006b }
        r6 = new java.io.BufferedInputStream;	 Catch:{ all -> 0x006b }
        r6.<init>(r3);	 Catch:{ all -> 0x006b }
        r1 = new java.util.Properties;	 Catch:{ all -> 0x0069 }
        r1.<init>();	 Catch:{ all -> 0x0069 }
        r1.load(r6);	 Catch:{ all -> 0x0069 }
        r3 = "core_version";	 Catch:{ all -> 0x0069 }
        r4 = "";	 Catch:{ all -> 0x0069 }
        r1 = r1.getProperty(r3, r4);	 Catch:{ all -> 0x0069 }
        r3 = "";	 Catch:{ all -> 0x0069 }
        r3 = r3.equals(r1);	 Catch:{ all -> 0x0069 }
        if (r3 != 0) goto L_0x0058;	 Catch:{ all -> 0x0069 }
    L_0x003f:
        r3 = "TbsShareManager";	 Catch:{ all -> 0x0069 }
        r4 = "readCoreVersionFromConfig #3";	 Catch:{ all -> 0x0069 }
        com.tencent.smtt.utils.TbsLog.i(r3, r4);	 Catch:{ all -> 0x0069 }
        r1 = java.lang.Integer.parseInt(r1);	 Catch:{ all -> 0x0069 }
        r1 = java.lang.Math.max(r1, r2);	 Catch:{ all -> 0x0069 }
        r6.close();	 Catch:{ Exception -> 0x0052 }
        goto L_0x0056;
    L_0x0052:
        r6 = move-exception;
        r6.printStackTrace();	 Catch:{ all -> 0x0092 }
    L_0x0056:
        monitor-exit(r0);
        return r1;
    L_0x0058:
        r1 = "TbsShareManager";	 Catch:{ all -> 0x0069 }
        r3 = "readCoreVersionFromConfig #4";	 Catch:{ all -> 0x0069 }
        com.tencent.smtt.utils.TbsLog.i(r1, r3);	 Catch:{ all -> 0x0069 }
        r6.close();	 Catch:{ Exception -> 0x0063 }
        goto L_0x0067;
    L_0x0063:
        r6 = move-exception;
        r6.printStackTrace();	 Catch:{ all -> 0x0092 }
    L_0x0067:
        monitor-exit(r0);
        return r2;
    L_0x0069:
        r1 = move-exception;
        goto L_0x006f;
    L_0x006b:
        r6 = move-exception;
        r5 = r1;
        r1 = r6;
        r6 = r5;
    L_0x006f:
        r1.printStackTrace();	 Catch:{ all -> 0x0086 }
        if (r6 == 0) goto L_0x007c;
    L_0x0074:
        r6.close();	 Catch:{ Exception -> 0x0078 }
        goto L_0x007c;
    L_0x0078:
        r6 = move-exception;
        r6.printStackTrace();	 Catch:{ all -> 0x0092 }
    L_0x007c:
        r6 = "TbsShareManager";	 Catch:{ all -> 0x0092 }
        r1 = "readCoreVersionFromConfig #5";	 Catch:{ all -> 0x0092 }
        com.tencent.smtt.utils.TbsLog.i(r6, r1);	 Catch:{ all -> 0x0092 }
        r6 = -2;
        monitor-exit(r0);
        return r6;
    L_0x0086:
        r1 = move-exception;
        if (r6 == 0) goto L_0x0091;
    L_0x0089:
        r6.close();	 Catch:{ Exception -> 0x008d }
        goto L_0x0091;
    L_0x008d:
        r6 = move-exception;
        r6.printStackTrace();	 Catch:{ all -> 0x0092 }
    L_0x0091:
        throw r1;	 Catch:{ all -> 0x0092 }
    L_0x0092:
        r6 = move-exception;
        monitor-exit(r0);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.h(android.content.Context):int");
    }

    static boolean i(Context context) {
        try {
            if (e == 0) {
                findCoreForThirdPartyApp(context);
            }
            if (e == 0) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_NO_SHARE_X5CORE, null, new Object[0]);
                return false;
            }
            if (c == null) {
                if (e != 0 && getSharedTbsCoreVersion(context, f) == e) {
                    return true;
                }
            } else if (e != 0 && o.a().a(c) == e) {
                return true;
            }
            if (l(context)) {
                return true;
            }
            TbsCoreLoadStat instance = TbsCoreLoadStat.getInstance();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("mAvailableCoreVersion=");
            stringBuilder.append(e);
            stringBuilder.append("; mSrcPackageName=");
            stringBuilder.append(f);
            stringBuilder.append("; getSharedTbsCoreVersion(ctx, mSrcPackageName) is ");
            stringBuilder.append(getSharedTbsCoreVersion(context, f));
            stringBuilder.append("; getHostCoreVersions is ");
            stringBuilder.append(getHostCoreVersions(context));
            instance.a(context, ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable(stringBuilder.toString()));
            d = null;
            e = 0;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_CONFLICT_X5CORE, null, new Object[0]);
            QbSdk.a(context, "TbsShareManager::isShareTbsCoreAvailableInner forceSysWebViewInner!");
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_UNAVAIL_X5CORE, null, new Object[0]);
            return false;
        }
    }

    public static boolean isThirdPartyApp(Context context) {
        try {
            if (a != null && a.equals(context.getApplicationContext())) {
                return b;
            }
            a = context.getApplicationContext();
            String packageName = a.getPackageName();
            for (Object equals : getCoreProviderAppList()) {
                if (packageName.equals(equals)) {
                    b = false;
                    return false;
                }
            }
            b = true;
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    static boolean j(Context context) {
        return b(context, true);
    }

    private static boolean k(Context context) {
        String str = f;
        return str == null ? false : e == getSharedTbsCoreVersion(context, str) || e == getCoreShareDecoupleCoreVersion(context, f);
    }

    private static boolean l(Context context) {
        if (QbSdk.getOnlyDownload()) {
            return false;
        }
        Context packageContext;
        String[] coreProviderAppList = getCoreProviderAppList();
        for (String str : coreProviderAppList) {
            int i = e;
            if (i > 0 && i == getSharedTbsCoreVersion(context, str)) {
                packageContext = getPackageContext(context, str, true);
                if (o.a().f(context)) {
                    File b = o.a().b(context, packageContext);
                    break;
                }
            }
        }
        for (String str2 : coreProviderAppList) {
            i = e;
            if (i > 0 && i == getCoreShareDecoupleCoreVersion(context, str2)) {
                packageContext = getPackageContext(context, str2, true);
                if (o.a().f(context)) {
                    b = o.a().c(context, packageContext);
                    d = b.getAbsolutePath();
                    f = str2;
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean m(Context context) {
        if (context == null) {
            return false;
        }
        String str = "";
        writeProperties(context, Integer.toString(0), str, str, Integer.toString(0));
        return true;
    }

    private static void n(Context context) {
        Exception e;
        Throwable th;
        if (!l) {
            synchronized (TbsShareManager.class) {
                if (l) {
                    return;
                }
                BufferedInputStream bufferedInputStream;
                try {
                    File tbsShareFile = getTbsShareFile(context, "core_info");
                    if (tbsShareFile == null) {
                        return;
                    }
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                    try {
                        Properties properties = new Properties();
                        properties.load(bufferedInputStream);
                        String property = properties.getProperty("core_version", "");
                        if (!"".equals(property)) {
                            e = Math.max(Integer.parseInt(property), 0);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("loadProperties -- mAvailableCoreVersion: ");
                            stringBuilder.append(e);
                            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            stringBuilder.append(Log.getStackTraceString(new Throwable("#")));
                            TbsLog.i("TbsShareManager", stringBuilder.toString());
                        }
                        property = properties.getProperty("core_packagename", "");
                        if (!"".equals(property)) {
                            f = property;
                        }
                        if (!(f == null || a == null)) {
                            if (f.equals(a.getPackageName())) {
                                k = true;
                            } else {
                                k = false;
                            }
                        }
                        property = properties.getProperty("core_path", "");
                        if (!"".equals(property)) {
                            d = property;
                        }
                        property = properties.getProperty(AopConstants.APP_VERSION, "");
                        if (!"".equals(property)) {
                            j = property;
                        }
                        g = Boolean.parseBoolean(properties.getProperty("core_disabled", "false"));
                        l = true;
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e3) {
                                    e = e3;
                                    e.printStackTrace();
                                }
                            }
                        } catch (Throwable th3) {
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = null;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                }
            }
        }
    }

    public static void setHostCorePathAppDefined(String str) {
        c = str;
    }

    public static synchronized void writeCoreInfoForThirdPartyApp(Context context, int i, boolean z) {
        Throwable th;
        synchronized (TbsShareManager.class) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("writeCoreInfoForThirdPartyApp coreVersion is ");
            stringBuilder.append(i);
            TbsLog.i("TbsShareManager", stringBuilder.toString());
            if (i == 0) {
                m(context);
                TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-401);
                return;
            }
            int h = h(context);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("writeCoreInfoForThirdPartyApp coreVersionFromConfig is ");
            stringBuilder2.append(h);
            TbsLog.i("TbsShareManager", stringBuilder2.toString());
            if (h < 0) {
                TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-402);
                return;
            } else if (i == h) {
                if (d(context) == 0 && !z) {
                    a(context, i);
                }
                c(context, z);
                TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-403);
                return;
            } else if (i < h) {
                m(context);
                TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-404);
                return;
            } else {
                h = o.a().i(context);
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("writeCoreInfoForThirdPartyApp coreVersionFromCoreShare is ");
                stringBuilder3.append(h);
                TbsLog.i("TbsShareManager", stringBuilder3.toString());
                if (i < h) {
                    m(context);
                    TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-404);
                    return;
                }
                String str;
                String[] d = d(context, z);
                boolean z2 = true;
                if (c != null) {
                    File tbsShareFile;
                    TbsLinuxToolsJni tbsLinuxToolsJni;
                    if (i == o.a().a(c)) {
                        writeProperties(context, Integer.toString(i), "AppDefined", c, Integer.toString(1));
                        try {
                            tbsShareFile = getTbsShareFile(context, "core_info");
                            if (!(i || tbsShareFile == null)) {
                                tbsLinuxToolsJni = new TbsLinuxToolsJni(a);
                                tbsLinuxToolsJni.a(tbsShareFile.getAbsolutePath(), "644");
                                tbsLinuxToolsJni.a(o.a().r(context).getAbsolutePath(), "755");
                                i = true;
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    } else if (i > o.a().a(c)) {
                        for (String str2 : d) {
                            if (i == getSharedTbsCoreVersion(context, str2)) {
                                Context packageContext = getPackageContext(context, str2, true);
                                String absolutePath = o.a().q(packageContext).getAbsolutePath();
                                b.d(context);
                                if (o.a().f(packageContext)) {
                                    try {
                                        FileUtil.a(new File(absolutePath), new File(c), new FileFilter() {
                                            public boolean accept(File file) {
                                                return file.getName().endsWith(ShareConstants.DEX_SUFFIX) ^ 1;
                                            }
                                        });
                                        writeProperties(context, Integer.toString(i), "AppDefined", c, Integer.toString(1));
                                        tbsShareFile = getTbsShareFile(context, "core_info");
                                        if (!(i || tbsShareFile == null)) {
                                            tbsLinuxToolsJni = new TbsLinuxToolsJni(a);
                                            tbsLinuxToolsJni.a(tbsShareFile.getAbsolutePath(), "644");
                                            tbsLinuxToolsJni.a(o.a().r(context).getAbsolutePath(), "755");
                                            i = true;
                                        }
                                    } catch (Throwable th22) {
                                        th22.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                }
                int length = d.length;
                int i2 = 0;
                while (i2 < length) {
                    str2 = d[i2];
                    try {
                        Context packageContext2;
                        String absolutePath2;
                        int d2;
                        StringBuilder stringBuilder4;
                        File tbsShareFile2;
                        TbsLinuxToolsJni tbsLinuxToolsJni2;
                        if (i == getSharedTbsCoreVersion(context, str2)) {
                            packageContext2 = getPackageContext(context, str2, true);
                            if (packageContext2 != null) {
                                absolutePath2 = o.a().q(packageContext2).getAbsolutePath();
                                d2 = b.d(context);
                                if (o.a().f(packageContext2)) {
                                    if (!str2.equals(context.getApplicationContext().getPackageName())) {
                                        stringBuilder4 = new StringBuilder();
                                        stringBuilder4.append("thirdAPP pre--> delete old core_share Directory:");
                                        stringBuilder4.append(i);
                                        TbsLog.i("TbsShareManager", stringBuilder4.toString());
                                        m.a(a).a("remove_old_core", 1);
                                    }
                                    writeProperties(context, Integer.toString(i), str2, absolutePath2, Integer.toString(d2));
                                    try {
                                        tbsShareFile2 = getTbsShareFile(context, "core_info");
                                        if (!i && tbsShareFile2 != null) {
                                            tbsLinuxToolsJni2 = new TbsLinuxToolsJni(a);
                                            tbsLinuxToolsJni2.a(tbsShareFile2.getAbsolutePath(), "644");
                                            tbsLinuxToolsJni2.a(o.a().r(context).getAbsolutePath(), "755");
                                            i = true;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                            }
                            i2++;
                        } else {
                            if (i == getCoreShareDecoupleCoreVersion(context, str2)) {
                                packageContext2 = getPackageContext(context, str2, true);
                                absolutePath2 = o.a().p(packageContext2).getAbsolutePath();
                                d2 = b.d(context);
                                if (o.a().f(packageContext2)) {
                                    if (!str2.equals(context.getApplicationContext().getPackageName())) {
                                        stringBuilder4 = new StringBuilder();
                                        stringBuilder4.append("thirdAPP pre--> delete old core_share Directory:");
                                        stringBuilder4.append(i);
                                        TbsLog.i("TbsShareManager", stringBuilder4.toString());
                                        try {
                                            FileUtil.b(o.a().q(context));
                                            TbsLog.i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
                                        } catch (Throwable th4) {
                                            th4.printStackTrace();
                                        }
                                    }
                                    writeProperties(context, Integer.toString(i), str2, absolutePath2, Integer.toString(d2));
                                    try {
                                        tbsShareFile2 = getTbsShareFile(context, "core_info");
                                        if (!i && tbsShareFile2 != null) {
                                            tbsLinuxToolsJni2 = new TbsLinuxToolsJni(a);
                                            tbsLinuxToolsJni2.a(tbsShareFile2.getAbsolutePath(), "644");
                                            tbsLinuxToolsJni2.a(o.a().r(context).getAbsolutePath(), "755");
                                            i = true;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                }
                            } else {
                                continue;
                            }
                            i2++;
                        }
                    } catch (Throwable th6) {
                        TbsLog.i(th6);
                    }
                }
                z2 = false;
                if (!(z2 || z)) {
                    a(context, i);
                }
            }
        }
        return;
        return;
        th6.printStackTrace();
        a(context, i);
    }

    public static void writeProperties(android.content.Context r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "writeProperties coreVersion is ";
        r0.append(r1);
        r0.append(r7);
        r1 = " corePackageName is ";
        r0.append(r1);
        r0.append(r8);
        r1 = " corePath is ";
        r0.append(r1);
        r0.append(r9);
        r0 = r0.toString();
        r1 = "TbsShareManager";
        com.tencent.smtt.utils.TbsLog.i(r1, r0);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r2 = "writeProperties -- stack: ";
        r0.append(r2);
        r2 = new java.lang.Throwable;
        r3 = "#";
        r2.<init>(r3);
        r2 = android.util.Log.getStackTraceString(r2);
        r0.append(r2);
        r0 = r0.toString();
        com.tencent.smtt.utils.TbsLog.i(r1, r0);
        r0 = 0;
        r1 = "core_info";	 Catch:{ all -> 0x00c7 }
        r6 = getTbsShareFile(r6, r1);	 Catch:{ all -> 0x00c7 }
        if (r6 != 0) goto L_0x005a;	 Catch:{ all -> 0x00c7 }
    L_0x004e:
        r6 = a;	 Catch:{ all -> 0x00c7 }
        r6 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r6);	 Catch:{ all -> 0x00c7 }
        r7 = -405; // 0xfffffffffffffe6b float:NaN double:NaN;	 Catch:{ all -> 0x00c7 }
        r6.setDownloadInterruptCode(r7);	 Catch:{ all -> 0x00c7 }
        return;	 Catch:{ all -> 0x00c7 }
    L_0x005a:
        r1 = new java.io.FileInputStream;	 Catch:{ all -> 0x00c7 }
        r1.<init>(r6);	 Catch:{ all -> 0x00c7 }
        r2 = new java.io.BufferedInputStream;	 Catch:{ all -> 0x00c7 }
        r2.<init>(r1);	 Catch:{ all -> 0x00c7 }
        r1 = new java.util.Properties;	 Catch:{ all -> 0x00c5 }
        r1.<init>();	 Catch:{ all -> 0x00c5 }
        r1.load(r2);	 Catch:{ all -> 0x00c5 }
        r3 = 0;
        r4 = java.lang.Integer.parseInt(r7);	 Catch:{ Exception -> 0x0072 }
        goto L_0x0073;
    L_0x0072:
        r4 = 0;
    L_0x0073:
        r5 = "core_disabled";
        if (r4 == 0) goto L_0x0093;
    L_0x0077:
        r4 = "core_version";	 Catch:{ all -> 0x00c5 }
        r1.setProperty(r4, r7);	 Catch:{ all -> 0x00c5 }
        r7 = java.lang.String.valueOf(r3);	 Catch:{ all -> 0x00c5 }
        r1.setProperty(r5, r7);	 Catch:{ all -> 0x00c5 }
        r7 = "core_packagename";	 Catch:{ all -> 0x00c5 }
        r1.setProperty(r7, r8);	 Catch:{ all -> 0x00c5 }
        r7 = "core_path";	 Catch:{ all -> 0x00c5 }
        r1.setProperty(r7, r9);	 Catch:{ all -> 0x00c5 }
        r7 = "app_version";	 Catch:{ all -> 0x00c5 }
        r1.setProperty(r7, r10);	 Catch:{ all -> 0x00c5 }
        goto L_0x009b;	 Catch:{ all -> 0x00c5 }
    L_0x0093:
        r7 = 1;	 Catch:{ all -> 0x00c5 }
        r7 = java.lang.String.valueOf(r7);	 Catch:{ all -> 0x00c5 }
        r1.setProperty(r5, r7);	 Catch:{ all -> 0x00c5 }
    L_0x009b:
        r7 = new java.io.FileOutputStream;	 Catch:{ all -> 0x00c5 }
        r7.<init>(r6);	 Catch:{ all -> 0x00c5 }
        r6 = new java.io.BufferedOutputStream;	 Catch:{ all -> 0x00c5 }
        r6.<init>(r7);	 Catch:{ all -> 0x00c5 }
        r1.store(r6, r0);	 Catch:{ all -> 0x00c1 }
        l = r3;	 Catch:{ all -> 0x00c1 }
        r7 = a;	 Catch:{ all -> 0x00c1 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x00c1 }
        r8 = -406; // 0xfffffffffffffe6a float:NaN double:NaN;	 Catch:{ all -> 0x00c1 }
        r7.setDownloadInterruptCode(r8);	 Catch:{ all -> 0x00c1 }
        r2.close();	 Catch:{ Exception -> 0x00b9 }
        goto L_0x00bd;
    L_0x00b9:
        r7 = move-exception;
        r7.printStackTrace();
    L_0x00bd:
        r6.close();	 Catch:{ Exception -> 0x00dc }
        goto L_0x00e0;
    L_0x00c1:
        r7 = move-exception;
        r0 = r6;
        r6 = r7;
        goto L_0x00c9;
    L_0x00c5:
        r6 = move-exception;
        goto L_0x00c9;
    L_0x00c7:
        r6 = move-exception;
        r2 = r0;
    L_0x00c9:
        r6.printStackTrace();	 Catch:{ all -> 0x00e1 }
        if (r2 == 0) goto L_0x00d6;
    L_0x00ce:
        r2.close();	 Catch:{ Exception -> 0x00d2 }
        goto L_0x00d6;
    L_0x00d2:
        r6 = move-exception;
        r6.printStackTrace();
    L_0x00d6:
        if (r0 == 0) goto L_0x00e0;
    L_0x00d8:
        r0.close();	 Catch:{ Exception -> 0x00dc }
        goto L_0x00e0;
    L_0x00dc:
        r6 = move-exception;
        r6.printStackTrace();
    L_0x00e0:
        return;
    L_0x00e1:
        r6 = move-exception;
        if (r2 == 0) goto L_0x00ec;
    L_0x00e4:
        r2.close();	 Catch:{ Exception -> 0x00e8 }
        goto L_0x00ec;
    L_0x00e8:
        r7 = move-exception;
        r7.printStackTrace();
    L_0x00ec:
        if (r0 == 0) goto L_0x00f6;
    L_0x00ee:
        r0.close();	 Catch:{ Exception -> 0x00f2 }
        goto L_0x00f6;
    L_0x00f2:
        r7 = move-exception;
        r7.printStackTrace();
    L_0x00f6:
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.writeProperties(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}

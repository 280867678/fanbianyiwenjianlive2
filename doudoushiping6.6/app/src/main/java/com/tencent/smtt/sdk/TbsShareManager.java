package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.C13264a;
import com.tencent.smtt.utils.C13265b;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: classes3.dex */
public class TbsShareManager {

    /* renamed from: a */
    private static Context f46020a;

    /* renamed from: b */
    private static boolean f46021b;

    /* renamed from: c */
    private static String f46022c;

    /* renamed from: d */
    private static String f46023d;

    /* renamed from: e */
    private static int f46024e;

    /* renamed from: f */
    private static String f46025f;

    /* renamed from: g */
    private static boolean f46026g;

    /* renamed from: h */
    private static boolean f46027h;

    /* renamed from: i */
    private static boolean f46028i;

    /* renamed from: j */
    private static String f46029j;

    /* renamed from: k */
    private static boolean f46030k;

    /* renamed from: l */
    private static boolean f46031l;
    public static boolean mHasQueryed;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m27143a(Context context, boolean z) {
        m27141b(context, z);
        return f46024e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m27147a() {
        return f46023d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m27146a(Context context) {
        TbsLog.m26595i("TbsShareManager", "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            m27144a(context, tbsLinuxToolsJni, C13217o.m26933a().m26869q(context));
            File r = C13217o.m26933a().m26868r(context);
            TbsLog.m26595i("TbsShareManager", "shareTbsCore tbsShareDir is " + r.getAbsolutePath());
            tbsLinuxToolsJni.m27189a(r.getAbsolutePath(), "755");
        } catch (Throwable th) {
            TbsLog.m26595i("TbsShareManager", "shareTbsCore tbsShareDir error is " + th.getMessage() + " ## " + th.getCause());
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private static void m27145a(Context context, int i) {
        File backupDecoupleCoreFile;
        StringBuilder sb;
        String str;
        if (!TbsPVConfig.getInstance(f46020a).isDisableHostBackupCore() && C13217o.m26933a().m26866t(context)) {
            String[] strArr = {TbsConfig.APP_DEMO, "com.tencent.mm", TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
            TbsLog.m26595i("TbsShareManager", "find host backup core to unzip #1" + Log.getStackTraceString(new Throwable()));
            for (String str2 : strArr) {
                if (i == getBackupCoreVersion(context, str2)) {
                    if (C13217o.m26933a().m26887f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupCoreFile(context, str2);
                        if (C13264a.m26581a(context, backupDecoupleCoreFile, 0L, i)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip normal coreVersion is ";
                            sb.append(str);
                            sb.append(i);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.m26595i("TbsShareManager", sb.toString());
                            C13217o.m26933a().m26906b(context, backupDecoupleCoreFile, i);
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i == getBackupDecoupleCoreVersion(context, str2) && C13217o.m26933a().m26887f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupDecoupleCoreFile(context, str2);
                        if (C13264a.m26581a(context, backupDecoupleCoreFile, 0L, i)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip decouple coreVersion is ";
                            sb.append(str);
                            sb.append(i);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.m26595i("TbsShareManager", sb.toString());
                            C13217o.m26933a().m26906b(context, backupDecoupleCoreFile, i);
                            break;
                        }
                    }
                }
            }
            C13217o.m26933a().m26912b();
        }
    }

    /* renamed from: a */
    private static void m27144a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        File[] listFiles;
        TbsLog.m26595i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.m26595i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.m27189a(file.getAbsolutePath(), "755");
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    if (file2.getAbsolutePath().indexOf(".so") > 0) {
                        tbsLinuxToolsJni.m27189a(file2.getAbsolutePath(), "755");
                    } else {
                        tbsLinuxToolsJni.m27189a(file2.getAbsolutePath(), "644");
                    }
                } else if (file2.isDirectory()) {
                    m27144a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.m26596e("TbsShareManager", "unknown file type.", true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m27142b(Context context) {
        try {
            m27144a(context, new TbsLinuxToolsJni(context), C13217o.m26933a().m26870p(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    static boolean m27141b(Context context, boolean z) {
        if (m27132i(context)) {
            return true;
        }
        if (!z) {
            return false;
        }
        QbSdk.m27239a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static String m27140c(Context context) {
        m27131j(context);
        return f46023d;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:14:0x0067
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: c */
    private static void m27139c(android.content.Context r6, boolean r7) {
        /*
            r0 = 0
            java.lang.String r1 = "core_info"
            java.io.File r1 = getTbsShareFile(r6, r1)     // Catch: java.lang.Throwable -> L74
            if (r1 != 0) goto La
            return
        La:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L74
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L74
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L74
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L74
            java.util.Properties r2 = new java.util.Properties     // Catch: java.lang.Throwable -> L6d
            r2.<init>()     // Catch: java.lang.Throwable -> L6d
            r2.load(r3)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r4 = "core_disabled"
            r5 = 0
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L6d
            r2.setProperty(r4, r5)     // Catch: java.lang.Throwable -> L6d
            if (r7 == 0) goto L53
            com.tencent.smtt.sdk.o r7 = com.tencent.smtt.sdk.C13217o.m26933a()     // Catch: java.lang.Throwable -> L6d
            java.io.File r7 = r7.m26869q(r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r7 = r7.getAbsolutePath()     // Catch: java.lang.Throwable -> L6d
            android.content.Context r4 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L6d
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> L6d
            int r6 = com.tencent.smtt.utils.C13265b.m26560d(r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r5 = "core_packagename"
            r2.setProperty(r5, r4)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r4 = "core_path"
            r2.setProperty(r4, r7)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r7 = "app_version"
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L6d
            r2.setProperty(r7, r6)     // Catch: java.lang.Throwable -> L6d
        L53:
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6d
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L6d
            java.io.BufferedOutputStream r7 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L6d
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L6d
            r2.store(r7, r0)     // Catch: java.lang.Throwable -> L69
            r3.close()     // Catch: java.lang.Exception -> L63
        L63:
            r7.close()     // Catch: java.lang.Exception -> L81
            goto L81
        L67:
            r6 = move-exception
            goto L84
        L69:
            r6 = move-exception
            goto L6f
        L6b:
            r6 = move-exception
            goto L85
        L6d:
            r6 = move-exception
            r7 = r0
        L6f:
            r0 = r3
            goto L76
        L71:
            r6 = move-exception
            r3 = r0
            goto L85
        L74:
            r6 = move-exception
            r7 = r0
        L76:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L7e
            r0.close()     // Catch: java.lang.Exception -> L7e
        L7e:
            if (r7 == 0) goto L81
            goto L63
        L81:
            return
        L82:
            r6 = move-exception
            r3 = r0
        L84:
            r0 = r7
        L85:
            if (r3 == 0) goto L8a
            r3.close()     // Catch: java.lang.Exception -> L8a
        L8a:
            if (r0 == 0) goto L8f
            r0.close()     // Catch: java.lang.Exception -> L8f
        L8f:
            goto L91
        L90:
            throw r6
        L91:
            goto L90
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.m27139c(android.content.Context, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m27138d(Context context) {
        return m27143a(context, true);
    }

    /* renamed from: d */
    private static String[] m27137d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        return z ? new String[]{context.getApplicationContext().getPackageName()} : getCoreProviderAppList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static Context m27136e(Context context) {
        m27131j(context);
        String str = f46025f;
        Context context2 = null;
        if (str != null) {
            Context packageContext = getPackageContext(context, str, true);
            if (C13217o.m26933a().m26887f(packageContext)) {
                context2 = packageContext;
            }
        }
        return f46022c != null ? f46020a : context2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static synchronized String m27135f(Context context) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        synchronized (TbsShareManager.class) {
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    return null;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_packagename", "");
                    if (!"".equals(property)) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception unused) {
                        }
                        return property;
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (Exception unused2) {
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
            }
        }
    }

    public static int findCoreForThirdPartyApp(Context context) {
        String str;
        m27127n(context);
        TbsLog.m26595i("TbsShareManager", "core_info mAvailableCoreVersion is " + f46024e + " mAvailableCorePath is " + f46023d + " mSrcPackageName is " + f46025f);
        if (f46025f == null) {
            TbsLog.m26597e("TbsShareManager", "mSrcPackageName is null !!!");
        }
        String str2 = f46025f;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!m27130k(context) && !m27129l(context)) {
                f46024e = 0;
                f46023d = null;
                f46025f = null;
                str = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
                TbsLog.m26595i("TbsShareManager", str);
            }
        } else if (f46024e != C13217o.m26933a().m26914a(f46022c)) {
            f46024e = 0;
            f46023d = null;
            f46025f = null;
            str = "check AppDefined core is error src is " + f46024e + " dest is " + C13217o.m26933a().m26914a(f46022c);
            TbsLog.m26595i("TbsShareManager", str);
        }
        if (f46024e > 0) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if ((!("com.tencent.android.qqdownloader".equals(applicationInfo.packageName) || "com.jd.jrapp".equals(applicationInfo.packageName)) ? QbSdk.m27243a(context, f46024e) : false) || f46026g) {
                f46024e = 0;
                f46023d = null;
                f46025f = null;
                TbsLog.m26595i("TbsShareManager", "core_info error QbSdk.isX5Disabled ");
            }
        }
        return f46024e;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) {
        int sharedTbsCoreVersion;
        if (context == null || C13217o.m26933a().m26919a(context, (File[]) null) || (sharedTbsCoreVersion = getSharedTbsCoreVersion(context, TbsConfig.APP_DEMO)) <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), TbsConfig.APP_DEMO, C13217o.m26933a().m26869q(getPackageContext(context, TbsConfig.APP_DEMO, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(Context context, boolean z) {
        File r;
        int a;
        try {
            if (!QbSdk.isNeedInitX5FirstTime() || !isThirdPartyApp(context) || QbSdk.getOnlyDownload() || (r = C13217o.m26933a().m26868r(context)) == null) {
                return;
            }
            if (z && new File(r, "core_info").exists()) {
                return;
            }
            if (f46022c == null || (a = C13217o.m26933a().m26914a(f46022c)) <= 0) {
                TbsLog.m26595i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int h = m27133h(context);
                int i = C13217o.m26933a().m26879i(context);
                TbsLog.m26595i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + h);
                TbsLog.m26595i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + i);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= h && coreShareDecoupleCoreVersion >= i && coreShareDecoupleCoreVersion > 0) {
                        f46023d = C13217o.m26933a().m26900c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        f46025f = str;
                        f46024e = coreShareDecoupleCoreVersion;
                        TbsLog.m26595i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + f46024e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int d = C13265b.m26560d(context);
                            TbsLog.m26595i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(f46024e), f46025f, f46023d, Integer.toString(d));
                            return;
                        }
                        f46024e = 0;
                        f46023d = null;
                        f46025f = null;
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= h && sharedTbsCoreVersion >= i && sharedTbsCoreVersion > 0) {
                        f46023d = C13217o.m26933a().m26909b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        f46025f = str2;
                        f46024e = sharedTbsCoreVersion;
                        TbsLog.m26595i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + f46024e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(f46024e), f46025f, f46023d, Integer.toString(C13265b.m26560d(context)));
                            return;
                        }
                        f46024e = 0;
                        f46023d = null;
                        f46025f = null;
                    }
                }
                if (TbsPVConfig.getInstance(f46020a).isDisableHostBackupCore()) {
                    return;
                }
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    for (String str3 : coreProviderAppList) {
                        int backupCoreVersion = getBackupCoreVersion(context, str3);
                        if (backupCoreVersion < h || backupCoreVersion < i || backupCoreVersion <= 0) {
                            int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str3);
                            if (backupDecoupleCoreVersion >= h && backupDecoupleCoreVersion >= i && backupDecoupleCoreVersion > 0) {
                                TbsLog.m26595i("TbsShareManager", "find host backup core to unzip forceload decouple coreVersion is " + backupDecoupleCoreVersion + " packageName is " + str3);
                                C13217o.m26933a().m26924a(context, getBackupCoreFile(context, str3), backupDecoupleCoreVersion);
                                TbsLog.m26595i("TbsShareManager", "find host backup decouple core to unzip forceload after unzip ");
                                return;
                            }
                        } else {
                            TbsLog.m26595i("TbsShareManager", "find host backup core to unzip forceload coreVersion is " + backupCoreVersion + " packageName is " + str3);
                            C13217o.m26933a().m26924a(context, getBackupCoreFile(context, str3), backupCoreVersion);
                            TbsLog.m26595i("TbsShareManager", "find host backup core to unzip forceload after unzip ");
                            return;
                        }
                    }
                    return;
                }
                TbsLog.m26595i("TbsShareManager", "in mainthread so do not find host backup core to install ");
                return;
            }
            f46023d = f46022c;
            f46025f = "AppDefined";
            f46024e = a;
            TbsLog.m26595i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + f46024e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
            writeProperties(context, Integer.toString(f46024e), f46025f, f46023d, Integer.toString(1));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static String m27134g(Context context) {
        try {
            m27127n(context);
            if (f46023d != null && !TextUtils.isEmpty(f46023d)) {
                return f46023d + File.separator + "res.apk";
            }
            return null;
        } catch (Throwable th) {
            Log.e("", "getTbsResourcesPath exception: " + Log.getStackTraceString(th));
            return null;
        }
    }

    public static File getBackupCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m26635a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
            if (file.exists()) {
                return file;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getBackupCoreVersion(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m26635a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
            if (file.exists()) {
                return C13264a.m26576b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static File getBackupDecoupleCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m26635a(getPackageContext(context, str, true), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                return file;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getBackupDecoupleCoreVersion(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m26635a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                return C13264a.m26576b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static boolean getCoreDisabled() {
        return f46026g;
    }

    public static boolean getCoreFormOwn() {
        return f46030k;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, "com.tencent.mm", TbsConfig.APP_QQ, TbsConfig.APP_QZONE, "com.tencent.qqlite"};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return C13217o.m26933a().m26881h(packageContext);
        }
        return 0;
    }

    public static String getHostCorePathAppDefined() {
        return f46022c;
    }

    public static long getHostCoreVersions(Context context) {
        String[] coreProviderAppList;
        long sharedTbsCoreVersion;
        long sharedTbsCoreVersion2;
        long j;
        long j2 = 0;
        for (String str : getCoreProviderAppList()) {
            if (str.equalsIgnoreCase("com.tencent.mm")) {
                sharedTbsCoreVersion2 = getSharedTbsCoreVersion(context, str);
                j = 10000000000L;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QQ)) {
                sharedTbsCoreVersion2 = getSharedTbsCoreVersion(context, str);
                j = 100000;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QZONE)) {
                sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str);
                j2 += sharedTbsCoreVersion;
            }
            sharedTbsCoreVersion = sharedTbsCoreVersion2 * j;
            j2 += sharedTbsCoreVersion;
        }
        return j2;
    }

    public static Context getPackageContext(Context context, String str, boolean z) {
        if (z) {
            try {
                if (!context.getPackageName().equals(str)) {
                    TbsLog.m26595i("TbsShareManager", "gray no core app,skip get context");
                    if (TbsPVConfig.getInstance(context).isEnableNoCoreGray() || Build.VERSION.SDK_INT >= 29) {
                        return null;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return context.createPackageContext(str, 2);
    }

    public static int getSharedTbsCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return C13217o.m26933a().m26879i(packageContext);
        }
        return 0;
    }

    public static File getTbsShareFile(Context context, String str) {
        File r = C13217o.m26933a().m26868r(context);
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

    /* renamed from: h */
    static synchronized int m27133h(Context context) {
        Throwable th;
        synchronized (TbsShareManager.class) {
            TbsLog.m26595i("TbsShareManager", "readCoreVersionFromConfig #1");
            BufferedInputStream bufferedInputStream = null;
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsLog.m26595i("TbsShareManager", "readCoreVersionFromConfig #2");
                    return 0;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_version", "");
                    if (!"".equals(property)) {
                        TbsLog.m26595i("TbsShareManager", "readCoreVersionFromConfig #3");
                        int max = Math.max(Integer.parseInt(property), 0);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return max;
                    }
                    TbsLog.m26595i("TbsShareManager", "readCoreVersionFromConfig #4");
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    TbsLog.m26595i("TbsShareManager", "readCoreVersionFromConfig #5");
                    return -2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static boolean m27132i(Context context) {
        try {
            if (f46024e == 0) {
                findCoreForThirdPartyApp(context);
            }
            if (f46024e == 0) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_NO_SHARE_X5CORE, null, new Object[0]);
                return false;
            }
            if (f46022c == null) {
                if (f46024e != 0 && getSharedTbsCoreVersion(context, f46025f) == f46024e) {
                    return true;
                }
            } else if (f46024e != 0 && C13217o.m26933a().m26914a(f46022c) == f46024e) {
                return true;
            }
            if (m27129l(context)) {
                return true;
            }
            TbsCoreLoadStat tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
            tbsCoreLoadStat.m27218a(context, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable("mAvailableCoreVersion=" + f46024e + "; mSrcPackageName=" + f46025f + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, f46025f) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
            f46023d = null;
            f46024e = 0;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_CONFLICT_X5CORE, null, new Object[0]);
            QbSdk.m27239a(context, "TbsShareManager::isShareTbsCoreAvailableInner forceSysWebViewInner!");
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_UNAVAIL_X5CORE, null, new Object[0]);
            return false;
        }
    }

    public static boolean isThirdPartyApp(Context context) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (f46020a != null && f46020a.equals(context.getApplicationContext())) {
            return f46021b;
        }
        f46020a = context.getApplicationContext();
        String packageName = f46020a.getPackageName();
        for (String str : getCoreProviderAppList()) {
            if (packageName.equals(str)) {
                f46021b = false;
                return false;
            }
        }
        f46021b = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static boolean m27131j(Context context) {
        return m27141b(context, true);
    }

    /* renamed from: k */
    private static boolean m27130k(Context context) {
        String str = f46025f;
        if (str == null) {
            return false;
        }
        return f46024e == getSharedTbsCoreVersion(context, str) || f46024e == getCoreShareDecoupleCoreVersion(context, f46025f);
    }

    /* renamed from: l */
    private static boolean m27129l(Context context) {
        String str;
        File c;
        if (QbSdk.getOnlyDownload()) {
            return false;
        }
        String[] coreProviderAppList = getCoreProviderAppList();
        int length = coreProviderAppList.length;
        int i = 0;
        while (true) {
            if (i < length) {
                str = coreProviderAppList[i];
                int i2 = f46024e;
                if (i2 > 0 && i2 == getSharedTbsCoreVersion(context, str)) {
                    Context packageContext = getPackageContext(context, str, true);
                    if (C13217o.m26933a().m26887f(context)) {
                        c = C13217o.m26933a().m26909b(context, packageContext);
                        break;
                    }
                }
                i++;
            } else {
                int length2 = coreProviderAppList.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    str = coreProviderAppList[i3];
                    int i4 = f46024e;
                    if (i4 > 0 && i4 == getCoreShareDecoupleCoreVersion(context, str)) {
                        Context packageContext2 = getPackageContext(context, str, true);
                        if (C13217o.m26933a().m26887f(context)) {
                            c = C13217o.m26933a().m26900c(context, packageContext2);
                        }
                    }
                }
                return false;
            }
        }
        f46023d = c.getAbsolutePath();
        f46025f = str;
        return true;
    }

    /* renamed from: m */
    private static boolean m27128m(Context context) {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    /* renamed from: n */
    private static void m27127n(Context context) {
        Throwable th;
        File tbsShareFile;
        if (!f46031l) {
            synchronized (TbsShareManager.class) {
                if (!f46031l) {
                    BufferedInputStream bufferedInputStream = null;
                    try {
                        tbsShareFile = getTbsShareFile(context, "core_info");
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (tbsShareFile != null) {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                        try {
                            Properties properties = new Properties();
                            properties.load(bufferedInputStream);
                            String property = properties.getProperty("core_version", "");
                            if (!"".equals(property)) {
                                f46024e = Math.max(Integer.parseInt(property), 0);
                                TbsLog.m26595i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + f46024e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                            }
                            String property2 = properties.getProperty("core_packagename", "");
                            if (!"".equals(property2)) {
                                f46025f = property2;
                            }
                            if (!(f46025f == null || f46020a == null)) {
                                if (f46025f.equals(f46020a.getPackageName())) {
                                    f46030k = true;
                                } else {
                                    f46030k = false;
                                }
                            }
                            String property3 = properties.getProperty("core_path", "");
                            if (!"".equals(property3)) {
                                f46023d = property3;
                            }
                            String property4 = properties.getProperty("app_version", "");
                            if (!"".equals(property4)) {
                                f46029j = property4;
                            }
                            f46026g = Boolean.parseBoolean(properties.getProperty("core_disabled", Bugly.SDK_IS_DEV));
                            f46031l = true;
                        } catch (Throwable th3) {
                            th = th3;
                            th.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                }
                            }
                        }
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public static void setHostCorePathAppDefined(String str) {
        f46022c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x01de, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01e0, code lost:
        com.tencent.smtt.utils.TbsLog.m26595i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
        com.tencent.smtt.sdk.C13215m.m26955a(com.tencent.smtt.sdk.TbsShareManager.f46020a).m26953a("remove_old_core", 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0201, code lost:
        writeProperties(r12, java.lang.Integer.toString(r13), r6, r8, java.lang.Integer.toString(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x020c, code lost:
        r6 = getTbsShareFile(r12, "core_info");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0214, code lost:
        if (com.tencent.smtt.sdk.TbsShareManager.f46028i != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0216, code lost:
        if (r6 == null) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0218, code lost:
        r7 = new com.tencent.smtt.sdk.TbsLinuxToolsJni(com.tencent.smtt.sdk.TbsShareManager.f46020a);
        r7.m27189a(r6.getAbsolutePath(), "644");
        r7.m27189a(com.tencent.smtt.sdk.C13217o.m26933a().m26868r(r12).getAbsolutePath(), "755");
        com.tencent.smtt.sdk.TbsShareManager.f46028i = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x023d, code lost:
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0275, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0277, code lost:
        com.tencent.smtt.utils.TbsLog.m26595i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0295, code lost:
        com.tencent.smtt.utils.FileUtil.m26613b(com.tencent.smtt.sdk.C13217o.m26933a().m26869q(r12));
        com.tencent.smtt.utils.TbsLog.m26595i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02a0, code lost:
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02a1, code lost:
        r7.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ed A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void writeCoreInfoForThirdPartyApp(android.content.Context r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.writeCoreInfoForThirdPartyApp(android.content.Context, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:22:0x00c3
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public static void writeProperties(android.content.Context r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.writeProperties(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}

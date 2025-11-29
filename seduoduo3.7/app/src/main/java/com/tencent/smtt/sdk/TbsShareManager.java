package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.C4875a;
import com.tencent.smtt.utils.C4876b;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: classes2.dex */
public class TbsShareManager {

    /* renamed from: a */
    public static Context f33383a;

    /* renamed from: b */
    public static boolean f33384b;

    /* renamed from: c */
    public static String f33385c;

    /* renamed from: d */
    public static String f33386d;

    /* renamed from: e */
    public static int f33387e;

    /* renamed from: f */
    public static String f33388f;

    /* renamed from: g */
    public static boolean f33389g;

    /* renamed from: h */
    public static boolean f33390h;

    /* renamed from: i */
    public static boolean f33391i;

    /* renamed from: j */
    public static String f33392j;

    /* renamed from: k */
    public static boolean f33393k;

    /* renamed from: l */
    public static boolean f33394l;
    public static boolean mHasQueryed;

    /* renamed from: a */
    public static int m8103a(Context context, boolean z) {
        m8101b(context, z);
        return f33387e;
    }

    /* renamed from: a */
    public static String m8107a() {
        return f33386d;
    }

    /* renamed from: a */
    public static void m8106a(Context context) {
        TbsLog.m7612i("TbsShareManager", "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            m8104a(context, tbsLinuxToolsJni, C4828m.m7949a().m7885q(context));
            File r = C4828m.m7949a().m7884r(context);
            TbsLog.m7612i("TbsShareManager", "shareTbsCore tbsShareDir is " + r.getAbsolutePath());
            tbsLinuxToolsJni.m8149a(r.getAbsolutePath(), "755");
        } catch (Throwable th) {
            TbsLog.m7612i("TbsShareManager", "shareTbsCore tbsShareDir error is " + th.getMessage() + " ## " + th.getCause());
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m8105a(Context context, int i) {
        File backupDecoupleCoreFile;
        StringBuilder sb;
        String str;
        if (!TbsPVConfig.getInstance(f33383a).isDisableHostBackupCore() && C4828m.m7949a().m7882t(context)) {
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
            TbsLog.m7612i("TbsShareManager", "find host backup core to unzip #1" + Log.getStackTraceString(new Throwable()));
            for (String str2 : strArr) {
                if (i == getBackupCoreVersion(context, str2)) {
                    if (C4828m.m7949a().m7903f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupCoreFile(context, str2);
                        if (C4875a.m7599a(context, backupDecoupleCoreFile, 0L, i)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip normal coreVersion is ";
                            sb.append(str);
                            sb.append(i);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.m7612i("TbsShareManager", sb.toString());
                            C4828m.m7949a().m7922b(context, backupDecoupleCoreFile, i);
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i == getBackupDecoupleCoreVersion(context, str2) && C4828m.m7949a().m7903f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupDecoupleCoreFile(context, str2);
                        if (C4875a.m7599a(context, backupDecoupleCoreFile, 0L, i)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip decouple coreVersion is ";
                            sb.append(str);
                            sb.append(i);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.m7612i("TbsShareManager", sb.toString());
                            C4828m.m7949a().m7922b(context, backupDecoupleCoreFile, i);
                            break;
                        }
                    }
                }
            }
            C4828m.m7949a().m7928b();
        }
    }

    /* renamed from: a */
    public static void m8104a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        File[] listFiles;
        TbsLog.m7612i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.m7612i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.m8149a(file.getAbsolutePath(), "755");
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    if (file2.getAbsolutePath().indexOf(".so") > 0) {
                        tbsLinuxToolsJni.m8149a(file2.getAbsolutePath(), "755");
                    } else {
                        tbsLinuxToolsJni.m8149a(file2.getAbsolutePath(), "644");
                    }
                } else if (file2.isDirectory()) {
                    m8104a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.m7613e("TbsShareManager", "unknown file type.", true);
                }
            }
        }
    }

    /* renamed from: b */
    public static void m8102b(Context context) {
        try {
            m8104a(context, new TbsLinuxToolsJni(context), C4828m.m7949a().m7886p(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    public static boolean m8101b(Context context, boolean z) {
        if (m8092i(context)) {
            return true;
        }
        if (!z) {
            return false;
        }
        QbSdk.m8199a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    /* renamed from: c */
    public static String m8100c(Context context) {
        m8091j(context);
        return f33386d;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:14:0x0067
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: c */
    public static void m8099c(android.content.Context r6, boolean r7) {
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
            com.tencent.smtt.sdk.m r7 = com.tencent.smtt.sdk.C4828m.m7949a()     // Catch: java.lang.Throwable -> L6d
            java.io.File r7 = r7.m7885q(r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r7 = r7.getAbsolutePath()     // Catch: java.lang.Throwable -> L6d
            android.content.Context r4 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L6d
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> L6d
            int r6 = com.tencent.smtt.utils.C4876b.m7582b(r6)     // Catch: java.lang.Throwable -> L6d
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
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.m8099c(android.content.Context, boolean):void");
    }

    /* renamed from: d */
    public static int m8098d(Context context) {
        return m8103a(context, true);
    }

    /* renamed from: d */
    public static String[] m8097d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        return z ? new String[]{context.getApplicationContext().getPackageName()} : getCoreProviderAppList();
    }

    /* renamed from: e */
    public static Context m8096e(Context context) {
        m8091j(context);
        String str = f33388f;
        Context context2 = null;
        if (str != null) {
            Context packageContext = getPackageContext(context, str, true);
            if (C4828m.m7949a().m7903f(packageContext)) {
                context2 = packageContext;
            }
        }
        return f33385c != null ? f33383a : context2;
    }

    /* renamed from: f */
    public static synchronized String m8095f(Context context) {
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
        m8087n(context);
        TbsLog.m7612i("TbsShareManager", "core_info mAvailableCoreVersion is " + f33387e + " mAvailableCorePath is " + f33386d + " mSrcPackageName is " + f33388f);
        if (f33388f == null) {
            TbsLog.m7614e("TbsShareManager", "mSrcPackageName is null !!!");
        }
        String str2 = f33388f;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!m8090k(context) && !m8089l(context)) {
                f33387e = 0;
                f33386d = null;
                f33388f = null;
                str = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
                TbsLog.m7612i("TbsShareManager", str);
            }
        } else if (f33387e != C4828m.m7949a().m7930a(f33385c)) {
            f33387e = 0;
            f33386d = null;
            f33388f = null;
            str = "check AppDefined core is error src is " + f33387e + " dest is " + C4828m.m7949a().m7930a(f33385c);
            TbsLog.m7612i("TbsShareManager", str);
        }
        if (f33387e > 0) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if ((!("com.tencent.android.qqdownloader".equals(applicationInfo.packageName) || "com.jd.jrapp".equals(applicationInfo.packageName)) ? QbSdk.m8202a(context, f33387e) : false) || f33389g) {
                f33387e = 0;
                f33386d = null;
                f33388f = null;
                TbsLog.m7612i("TbsShareManager", "core_info error QbSdk.isX5Disabled ");
            }
        }
        return f33387e;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) {
        int sharedTbsCoreVersion;
        if (context == null || C4828m.m7949a().m7935a(context, (File[]) null) || (sharedTbsCoreVersion = getSharedTbsCoreVersion(context, TbsConfig.APP_DEMO)) <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), TbsConfig.APP_DEMO, C4828m.m7949a().m7885q(getPackageContext(context, TbsConfig.APP_DEMO, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(Context context, boolean z) {
        File r;
        int a;
        try {
            if (!QbSdk.isNeedInitX5FirstTime() || !isThirdPartyApp(context) || QbSdk.getOnlyDownload() || (r = C4828m.m7949a().m7884r(context)) == null) {
                return;
            }
            if (z && new File(r, "core_info").exists()) {
                return;
            }
            if (f33385c == null || (a = C4828m.m7949a().m7930a(f33385c)) <= 0) {
                TbsLog.m7612i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int h = m8093h(context);
                int i = C4828m.m7949a().m7895i(context);
                TbsLog.m7612i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + h);
                TbsLog.m7612i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + i);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= h && coreShareDecoupleCoreVersion >= i && coreShareDecoupleCoreVersion > 0) {
                        f33386d = C4828m.m7949a().m7916c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        f33388f = str;
                        f33387e = coreShareDecoupleCoreVersion;
                        TbsLog.m7612i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + f33387e + " " + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int b = C4876b.m7582b(context);
                            TbsLog.m7612i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(f33387e), f33388f, f33386d, Integer.toString(b));
                            return;
                        }
                        f33387e = 0;
                        f33386d = null;
                        f33388f = null;
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= h && sharedTbsCoreVersion >= i && sharedTbsCoreVersion > 0) {
                        f33386d = C4828m.m7949a().m7925b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        f33388f = str2;
                        f33387e = sharedTbsCoreVersion;
                        TbsLog.m7612i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + f33387e + " " + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(f33387e), f33388f, f33386d, Integer.toString(C4876b.m7582b(context)));
                            return;
                        }
                        f33387e = 0;
                        f33386d = null;
                        f33388f = null;
                    }
                }
                if (TbsPVConfig.getInstance(f33383a).isDisableHostBackupCore()) {
                    return;
                }
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    for (String str3 : coreProviderAppList) {
                        int backupCoreVersion = getBackupCoreVersion(context, str3);
                        if (backupCoreVersion < h || backupCoreVersion < i || backupCoreVersion <= 0) {
                            int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str3);
                            if (backupDecoupleCoreVersion >= h && backupDecoupleCoreVersion >= i && backupDecoupleCoreVersion > 0) {
                                TbsLog.m7612i("TbsShareManager", "find host backup core to unzip forceload decouple coreVersion is " + backupDecoupleCoreVersion + " packageName is " + str3);
                                C4828m.m7949a().m7940a(context, getBackupCoreFile(context, str3), backupDecoupleCoreVersion);
                                TbsLog.m7612i("TbsShareManager", "find host backup decouple core to unzip forceload after unzip ");
                                return;
                            }
                        } else {
                            TbsLog.m7612i("TbsShareManager", "find host backup core to unzip forceload coreVersion is " + backupCoreVersion + " packageName is " + str3);
                            C4828m.m7949a().m7940a(context, getBackupCoreFile(context, str3), backupCoreVersion);
                            TbsLog.m7612i("TbsShareManager", "find host backup core to unzip forceload after unzip ");
                            return;
                        }
                    }
                    return;
                }
                TbsLog.m7612i("TbsShareManager", "in mainthread so do not find host backup core to install ");
                return;
            }
            f33386d = f33385c;
            f33388f = "AppDefined";
            f33387e = a;
            TbsLog.m7612i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + f33387e + " " + Log.getStackTraceString(new Throwable("#")));
            writeProperties(context, Integer.toString(f33387e), f33388f, f33386d, Integer.toString(1));
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public static String m8094g(Context context) {
        try {
            m8087n(context);
            if (f33386d != null && !TextUtils.isEmpty(f33386d)) {
                return f33386d + File.separator + "res.apk";
            }
            return null;
        } catch (Throwable th) {
            Log.e("", "getTbsResourcesPath exception: " + Log.getStackTraceString(th));
            return null;
        }
    }

    public static File getBackupCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m7652a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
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
            File file = new File(new File(FileUtil.m7652a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
            if (file.exists()) {
                return C4875a.m7594b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static File getBackupDecoupleCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m7652a(getPackageContext(context, str, true), 4)), TbsDownloader.getBackupFileName(true));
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
            File file = new File(new File(FileUtil.m7652a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                return C4875a.m7594b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static boolean getCoreDisabled() {
        return f33389g;
    }

    public static boolean getCoreFormOwn() {
        return f33393k;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, "com.tencent.qqlite"};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return C4828m.m7949a().m7897h(packageContext);
        }
        return 0;
    }

    public static String getHostCorePathAppDefined() {
        return f33385c;
    }

    public static long getHostCoreVersions(Context context) {
        String[] coreProviderAppList;
        long sharedTbsCoreVersion;
        long sharedTbsCoreVersion2;
        long j;
        long j2 = 0;
        for (String str : getCoreProviderAppList()) {
            if (str.equalsIgnoreCase(TbsConfig.APP_WX)) {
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
                if (!context.getPackageName().equals(str) && TbsPVConfig.getInstance(context).isEnableNoCoreGray()) {
                    TbsLog.m7612i("TbsShareManager", "gray no core app,skip get context");
                    return null;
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
            return C4828m.m7949a().m7895i(packageContext);
        }
        return 0;
    }

    public static File getTbsShareFile(Context context, String str) {
        File r = C4828m.m7949a().m7884r(context);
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
    public static synchronized int m8093h(Context context) {
        Throwable th;
        synchronized (TbsShareManager.class) {
            TbsLog.m7612i("TbsShareManager", "readCoreVersionFromConfig #1");
            BufferedInputStream bufferedInputStream = null;
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsLog.m7612i("TbsShareManager", "readCoreVersionFromConfig #2");
                    return 0;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_version", "");
                    if (!"".equals(property)) {
                        TbsLog.m7612i("TbsShareManager", "readCoreVersionFromConfig #3");
                        int max = Math.max(Integer.parseInt(property), 0);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return max;
                    }
                    TbsLog.m7612i("TbsShareManager", "readCoreVersionFromConfig #4");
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
                    TbsLog.m7612i("TbsShareManager", "readCoreVersionFromConfig #5");
                    return -2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: i */
    public static boolean m8092i(Context context) {
        try {
            if (f33387e == 0) {
                findCoreForThirdPartyApp(context);
            }
            if (f33387e == 0) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_NO_SHARE_X5CORE, null, new Object[0]);
                return false;
            }
            if (f33385c == null) {
                if (f33387e != 0 && getSharedTbsCoreVersion(context, f33388f) == f33387e) {
                    return true;
                }
            } else if (f33387e != 0 && C4828m.m7949a().m7930a(f33385c) == f33387e) {
                return true;
            }
            if (m8089l(context)) {
                return true;
            }
            TbsCoreLoadStat tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
            tbsCoreLoadStat.m8178a(context, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable("mAvailableCoreVersion=" + f33387e + "; mSrcPackageName=" + f33388f + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, f33388f) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
            f33386d = null;
            f33387e = 0;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_CONFLICT_X5CORE, null, new Object[0]);
            QbSdk.m8199a(context, "TbsShareManager::isShareTbsCoreAvailableInner forceSysWebViewInner!");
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
        if (f33383a != null && f33383a.equals(context.getApplicationContext())) {
            return f33384b;
        }
        f33383a = context.getApplicationContext();
        String packageName = f33383a.getPackageName();
        for (String str : getCoreProviderAppList()) {
            if (packageName.equals(str)) {
                f33384b = false;
                return false;
            }
        }
        f33384b = true;
        return true;
    }

    /* renamed from: j */
    public static boolean m8091j(Context context) {
        return m8101b(context, true);
    }

    /* renamed from: k */
    public static boolean m8090k(Context context) {
        String str = f33388f;
        if (str == null) {
            return false;
        }
        return f33387e == getSharedTbsCoreVersion(context, str) || f33387e == getCoreShareDecoupleCoreVersion(context, f33388f);
    }

    /* renamed from: l */
    public static boolean m8089l(Context context) {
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
                int i2 = f33387e;
                if (i2 > 0 && i2 == getSharedTbsCoreVersion(context, str)) {
                    Context packageContext = getPackageContext(context, str, true);
                    if (C4828m.m7949a().m7903f(context)) {
                        c = C4828m.m7949a().m7925b(context, packageContext);
                        break;
                    }
                }
                i++;
            } else {
                int length2 = coreProviderAppList.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    str = coreProviderAppList[i3];
                    int i4 = f33387e;
                    if (i4 > 0 && i4 == getCoreShareDecoupleCoreVersion(context, str)) {
                        Context packageContext2 = getPackageContext(context, str, true);
                        if (C4828m.m7949a().m7903f(context)) {
                            c = C4828m.m7949a().m7916c(context, packageContext2);
                        }
                    }
                }
                return false;
            }
        }
        f33386d = c.getAbsolutePath();
        f33388f = str;
        return true;
    }

    /* renamed from: m */
    public static boolean m8088m(Context context) {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    /* renamed from: n */
    public static void m8087n(Context context) {
        Throwable th;
        File tbsShareFile;
        if (!f33394l) {
            synchronized (TbsShareManager.class) {
                if (!f33394l) {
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
                                f33387e = Math.max(Integer.parseInt(property), 0);
                                TbsLog.m7612i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + f33387e + " " + Log.getStackTraceString(new Throwable("#")));
                            }
                            String property2 = properties.getProperty("core_packagename", "");
                            if (!"".equals(property2)) {
                                f33388f = property2;
                            }
                            if (!(f33388f == null || f33383a == null)) {
                                if (f33388f.equals(f33383a.getPackageName())) {
                                    f33393k = true;
                                } else {
                                    f33393k = false;
                                }
                            }
                            String property3 = properties.getProperty("core_path", "");
                            if (!"".equals(property3)) {
                                f33386d = property3;
                            }
                            String property4 = properties.getProperty("app_version", "");
                            if (!"".equals(property4)) {
                                f33392j = property4;
                            }
                            f33389g = Boolean.parseBoolean(properties.getProperty("core_disabled", "false"));
                            f33394l = true;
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
        f33385c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x01d7, code lost:
        if (r6.equals(r11.getApplicationContext().getPackageName()) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01d9, code lost:
        com.tencent.smtt.utils.TbsLog.m7612i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r12);
        com.tencent.smtt.sdk.C4826k.m7971a(com.tencent.smtt.sdk.TbsShareManager.f33383a).m7969a("remove_old_core", 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01fa, code lost:
        writeProperties(r11, java.lang.Integer.toString(r12), r6, r8, java.lang.Integer.toString(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0205, code lost:
        r1 = getTbsShareFile(r11, "core_info");
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x020d, code lost:
        if (com.tencent.smtt.sdk.TbsShareManager.f33391i != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x020f, code lost:
        if (r1 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0211, code lost:
        r2 = new com.tencent.smtt.sdk.TbsLinuxToolsJni(com.tencent.smtt.sdk.TbsShareManager.f33383a);
        r2.m8149a(r1.getAbsolutePath(), "644");
        r2.m8149a(com.tencent.smtt.sdk.C4828m.m7949a().m7884r(r11).getAbsolutePath(), "755");
        com.tencent.smtt.sdk.TbsShareManager.f33391i = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0236, code lost:
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0237, code lost:
        r1.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x026e, code lost:
        if (r6.equals(r11.getApplicationContext().getPackageName()) != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0270, code lost:
        com.tencent.smtt.utils.TbsLog.m7612i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x028e, code lost:
        com.tencent.smtt.utils.FileUtil.m7630b(com.tencent.smtt.sdk.C4828m.m7949a().m7885q(r11));
        com.tencent.smtt.utils.TbsLog.m7612i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x029d, code lost:
        writeProperties(r11, java.lang.Integer.toString(r12), r6, r8, java.lang.Integer.toString(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02a8, code lost:
        r1 = getTbsShareFile(r11, "core_info");
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02b0, code lost:
        if (com.tencent.smtt.sdk.TbsShareManager.f33391i != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02b2, code lost:
        if (r1 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02b4, code lost:
        r2 = new com.tencent.smtt.sdk.TbsLinuxToolsJni(com.tencent.smtt.sdk.TbsShareManager.f33383a);
        r2.m8149a(r1.getAbsolutePath(), "644");
        r2.m8149a(com.tencent.smtt.sdk.C4828m.m7949a().m7884r(r11).getAbsolutePath(), "755");
        com.tencent.smtt.sdk.TbsShareManager.f33391i = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02d8, code lost:
        r1 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02e2 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void writeCoreInfoForThirdPartyApp(android.content.Context r11, int r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.writeCoreInfoForThirdPartyApp(android.content.Context, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:22:0x00c1
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public static void writeProperties(android.content.Context r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.writeProperties(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}

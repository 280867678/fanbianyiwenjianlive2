package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.support.multidex.MultiDexExtractor;
import android.text.TextUtils;
import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.C3788a;
import com.tencent.smtt.utils.C3789b;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: classes2.dex */
public class TbsShareManager {

    /* renamed from: a */
    public static Context f10968a = null;

    /* renamed from: b */
    public static boolean f10969b = false;

    /* renamed from: c */
    public static String f10970c = null;

    /* renamed from: d */
    public static String f10971d = null;

    /* renamed from: e */
    public static int f10972e = 0;

    /* renamed from: f */
    public static String f10973f = null;

    /* renamed from: g */
    public static boolean f10974g = false;

    /* renamed from: h */
    public static boolean f10975h = false;

    /* renamed from: i */
    public static boolean f10976i = false;

    /* renamed from: j */
    public static String f10977j = null;

    /* renamed from: k */
    public static boolean f10978k = false;

    /* renamed from: l */
    public static boolean f10979l = false;
    public static boolean mHasQueryed = false;

    /* renamed from: a */
    public static int m11882a(Context context, boolean z) {
        m11880b(context, z);
        return f10972e;
    }

    /* renamed from: a */
    public static String m11886a() {
        return f10971d;
    }

    /* renamed from: a */
    public static void m11885a(Context context) {
        TbsLog.m11334i("TbsShareManager", "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            m11883a(context, tbsLinuxToolsJni, C3741o.m11672a().m11608q(context));
            File r = C3741o.m11672a().m11607r(context);
            TbsLog.m11334i("TbsShareManager", "shareTbsCore tbsShareDir is " + r.getAbsolutePath());
            tbsLinuxToolsJni.m11928a(r.getAbsolutePath(), "755");
        } catch (Throwable th) {
            TbsLog.m11334i("TbsShareManager", "shareTbsCore tbsShareDir error is " + th.getMessage() + " ## " + th.getCause());
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m11884a(Context context, int i) {
        File backupDecoupleCoreFile;
        StringBuilder sb;
        String str;
        if (!TbsPVConfig.getInstance(f10968a).isDisableHostBackupCore() && C3741o.m11672a().m11605t(context)) {
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
            TbsLog.m11334i("TbsShareManager", "find host backup core to unzip #1" + Log.getStackTraceString(new Throwable()));
            for (String str2 : strArr) {
                if (i == getBackupCoreVersion(context, str2)) {
                    if (C3741o.m11672a().m11626f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupCoreFile(context, str2);
                        if (C3788a.m11320a(context, backupDecoupleCoreFile, 0L, i)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip normal coreVersion is ";
                            sb.append(str);
                            sb.append(i);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.m11334i("TbsShareManager", sb.toString());
                            C3741o.m11672a().m11645b(context, backupDecoupleCoreFile, i);
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i == getBackupDecoupleCoreVersion(context, str2) && C3741o.m11672a().m11626f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupDecoupleCoreFile(context, str2);
                        if (C3788a.m11320a(context, backupDecoupleCoreFile, 0L, i)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip decouple coreVersion is ";
                            sb.append(str);
                            sb.append(i);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.m11334i("TbsShareManager", sb.toString());
                            C3741o.m11672a().m11645b(context, backupDecoupleCoreFile, i);
                            break;
                        }
                    }
                }
            }
            C3741o.m11672a().m11651b();
        }
    }

    /* renamed from: a */
    public static void m11883a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        File[] listFiles;
        TbsLog.m11334i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.m11334i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.m11928a(file.getAbsolutePath(), "755");
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    int indexOf = file2.getAbsolutePath().indexOf(".so");
                    String absolutePath = file2.getAbsolutePath();
                    if (indexOf > 0) {
                        tbsLinuxToolsJni.m11928a(absolutePath, "755");
                    } else {
                        tbsLinuxToolsJni.m11928a(absolutePath, "644");
                    }
                } else if (file2.isDirectory()) {
                    m11883a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.m11335e("TbsShareManager", "unknown file type.", true);
                }
            }
        }
    }

    /* renamed from: b */
    public static void m11881b(Context context) {
        try {
            m11883a(context, new TbsLinuxToolsJni(context), C3741o.m11672a().m11609p(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    public static boolean m11880b(Context context, boolean z) {
        if (m11871i(context)) {
            return true;
        }
        if (!z) {
            return false;
        }
        QbSdk.m11978a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    /* renamed from: c */
    public static String m11879c(Context context) {
        m11870j(context);
        return f10971d;
    }

    /* renamed from: c */
    public static void m11878c(Context context, boolean z) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile != null) {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                    try {
                        Properties properties = new Properties();
                        properties.load(bufferedInputStream);
                        properties.setProperty("core_disabled", String.valueOf(false));
                        if (z) {
                            String absolutePath = C3741o.m11672a().m11608q(context).getAbsolutePath();
                            String packageName = context.getApplicationContext().getPackageName();
                            int d = C3789b.m11299d(context);
                            properties.setProperty("core_packagename", packageName);
                            properties.setProperty("core_path", absolutePath);
                            properties.setProperty("app_version", String.valueOf(d));
                        }
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
                        try {
                            properties.store(bufferedOutputStream2, (String) null);
                            try {
                                bufferedInputStream.close();
                            } catch (Exception unused) {
                            }
                            bufferedOutputStream2.close();
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedOutputStream = bufferedOutputStream2;
                            try {
                                th.printStackTrace();
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                if (bufferedOutputStream != null) {
                                    bufferedOutputStream.close();
                                }
                            } catch (Throwable th3) {
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (Exception unused3) {
                                    }
                                }
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Exception unused5) {
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
        }
    }

    /* renamed from: d */
    public static int m11877d(Context context) {
        return m11882a(context, true);
    }

    /* renamed from: d */
    public static String[] m11876d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        return z ? new String[]{context.getApplicationContext().getPackageName()} : getCoreProviderAppList();
    }

    /* renamed from: e */
    public static Context m11875e(Context context) {
        m11870j(context);
        String str = f10973f;
        Context context2 = null;
        if (str != null) {
            Context packageContext = getPackageContext(context, str, true);
            if (C3741o.m11672a().m11626f(packageContext)) {
                context2 = packageContext;
            }
        }
        return f10970c != null ? f10968a : context2;
    }

    /* renamed from: f */
    public static synchronized String m11874f(Context context) {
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
        m11866n(context);
        TbsLog.m11334i("TbsShareManager", "core_info mAvailableCoreVersion is " + f10972e + " mAvailableCorePath is " + f10971d + " mSrcPackageName is " + f10973f);
        if (f10973f == null) {
            TbsLog.m11336e("TbsShareManager", "mSrcPackageName is null !!!");
        }
        String str2 = f10973f;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!m11869k(context) && !m11868l(context)) {
                f10972e = 0;
                f10971d = null;
                f10973f = null;
                str = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
                TbsLog.m11334i("TbsShareManager", str);
            }
        } else if (f10972e != C3741o.m11672a().m11653a(f10970c)) {
            f10972e = 0;
            f10971d = null;
            f10973f = null;
            str = "check AppDefined core is error src is " + f10972e + " dest is " + C3741o.m11672a().m11653a(f10970c);
            TbsLog.m11334i("TbsShareManager", str);
        }
        if (f10972e > 0) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if ((!("com.tencent.android.qqdownloader".equals(applicationInfo.packageName) || "com.jd.jrapp".equals(applicationInfo.packageName)) ? QbSdk.m11982a(context, f10972e) : false) || f10974g) {
                f10972e = 0;
                f10971d = null;
                f10973f = null;
                TbsLog.m11334i("TbsShareManager", "core_info error QbSdk.isX5Disabled ");
            }
        }
        return f10972e;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) {
        int sharedTbsCoreVersion;
        if (context == null || C3741o.m11672a().m11658a(context, (File[]) null) || (sharedTbsCoreVersion = getSharedTbsCoreVersion(context, TbsConfig.APP_DEMO)) <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), TbsConfig.APP_DEMO, C3741o.m11672a().m11608q(getPackageContext(context, TbsConfig.APP_DEMO, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(Context context, boolean z) {
        File r;
        int a;
        try {
            if (!QbSdk.isNeedInitX5FirstTime() || !isThirdPartyApp(context) || QbSdk.getOnlyDownload() || (r = C3741o.m11672a().m11607r(context)) == null) {
                return;
            }
            if (z && new File(r, "core_info").exists()) {
                return;
            }
            if (f10970c == null || (a = C3741o.m11672a().m11653a(f10970c)) <= 0) {
                TbsLog.m11334i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int h = m11872h(context);
                int i = C3741o.m11672a().m11618i(context);
                TbsLog.m11334i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + h);
                TbsLog.m11334i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + i);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= h && coreShareDecoupleCoreVersion >= i && coreShareDecoupleCoreVersion > 0) {
                        f10971d = C3741o.m11672a().m11639c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        f10973f = str;
                        f10972e = coreShareDecoupleCoreVersion;
                        TbsLog.m11334i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + f10972e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int d = C3789b.m11299d(context);
                            TbsLog.m11334i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(f10972e), f10973f, f10971d, Integer.toString(d));
                            return;
                        }
                        f10972e = 0;
                        f10971d = null;
                        f10973f = null;
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= h && sharedTbsCoreVersion >= i && sharedTbsCoreVersion > 0) {
                        f10971d = C3741o.m11672a().m11648b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        f10973f = str2;
                        f10972e = sharedTbsCoreVersion;
                        TbsLog.m11334i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + f10972e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(f10972e), f10973f, f10971d, Integer.toString(C3789b.m11299d(context)));
                            return;
                        }
                        f10972e = 0;
                        f10971d = null;
                        f10973f = null;
                    }
                }
                if (TbsPVConfig.getInstance(f10968a).isDisableHostBackupCore()) {
                    return;
                }
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    for (String str3 : coreProviderAppList) {
                        int backupCoreVersion = getBackupCoreVersion(context, str3);
                        if (backupCoreVersion < h || backupCoreVersion < i || backupCoreVersion <= 0) {
                            int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str3);
                            if (backupDecoupleCoreVersion >= h && backupDecoupleCoreVersion >= i && backupDecoupleCoreVersion > 0) {
                                TbsLog.m11334i("TbsShareManager", "find host backup core to unzip forceload decouple coreVersion is " + backupDecoupleCoreVersion + " packageName is " + str3);
                                C3741o.m11672a().m11663a(context, getBackupCoreFile(context, str3), backupDecoupleCoreVersion);
                                TbsLog.m11334i("TbsShareManager", "find host backup decouple core to unzip forceload after unzip ");
                                return;
                            }
                        } else {
                            TbsLog.m11334i("TbsShareManager", "find host backup core to unzip forceload coreVersion is " + backupCoreVersion + " packageName is " + str3);
                            C3741o.m11672a().m11663a(context, getBackupCoreFile(context, str3), backupCoreVersion);
                            TbsLog.m11334i("TbsShareManager", "find host backup core to unzip forceload after unzip ");
                            return;
                        }
                    }
                    return;
                }
                TbsLog.m11334i("TbsShareManager", "in mainthread so do not find host backup core to install ");
                return;
            }
            f10971d = f10970c;
            f10973f = "AppDefined";
            f10972e = a;
            TbsLog.m11334i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + f10972e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
            writeProperties(context, Integer.toString(f10972e), f10973f, f10971d, Integer.toString(1));
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public static String m11873g(Context context) {
        try {
            m11866n(context);
            if (f10971d != null && !TextUtils.isEmpty(f10971d)) {
                return f10971d + File.separator + "res.apk";
            }
            return null;
        } catch (Throwable th) {
            Log.e("", "getTbsResourcesPath exception: " + Log.getStackTraceString(th));
            return null;
        }
    }

    public static File getBackupCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m11374a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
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
            File file = new File(new File(FileUtil.m11374a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
            if (file.exists()) {
                return C3788a.m11315b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static File getBackupDecoupleCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m11374a(getPackageContext(context, str, true), 4)), TbsDownloader.getBackupFileName(true));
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
            File file = new File(new File(FileUtil.m11374a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                return C3788a.m11315b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static boolean getCoreDisabled() {
        return f10974g;
    }

    public static boolean getCoreFormOwn() {
        return f10978k;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, "com.tencent.qqlite"};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return C3741o.m11672a().m11620h(packageContext);
        }
        return 0;
    }

    public static String getHostCorePathAppDefined() {
        return f10970c;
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
                if (!context.getPackageName().equals(str)) {
                    TbsLog.m11334i("TbsShareManager", "gray no core app,skip get context");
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
            return C3741o.m11672a().m11618i(packageContext);
        }
        return 0;
    }

    public static File getTbsShareFile(Context context, String str) {
        File r = C3741o.m11672a().m11607r(context);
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
    public static synchronized int m11872h(Context context) {
        Throwable th;
        synchronized (TbsShareManager.class) {
            TbsLog.m11334i("TbsShareManager", "readCoreVersionFromConfig #1");
            BufferedInputStream bufferedInputStream = null;
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsLog.m11334i("TbsShareManager", "readCoreVersionFromConfig #2");
                    return 0;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_version", "");
                    if (!"".equals(property)) {
                        TbsLog.m11334i("TbsShareManager", "readCoreVersionFromConfig #3");
                        int max = Math.max(Integer.parseInt(property), 0);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return max;
                    }
                    TbsLog.m11334i("TbsShareManager", "readCoreVersionFromConfig #4");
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
                    TbsLog.m11334i("TbsShareManager", "readCoreVersionFromConfig #5");
                    return -2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: i */
    public static boolean m11871i(Context context) {
        try {
            if (f10972e == 0) {
                findCoreForThirdPartyApp(context);
            }
            if (f10972e == 0) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_NO_SHARE_X5CORE, null, new Object[0]);
                return false;
            }
            if (f10970c == null) {
                if (f10972e != 0 && getSharedTbsCoreVersion(context, f10973f) == f10972e) {
                    return true;
                }
            } else if (f10972e != 0 && C3741o.m11672a().m11653a(f10970c) == f10972e) {
                return true;
            }
            if (m11868l(context)) {
                return true;
            }
            TbsCoreLoadStat instance = TbsCoreLoadStat.getInstance();
            instance.m11957a(context, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable("mAvailableCoreVersion=" + f10972e + "; mSrcPackageName=" + f10973f + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, f10973f) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
            f10971d = null;
            f10972e = 0;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_CONFLICT_X5CORE, null, new Object[0]);
            QbSdk.m11978a(context, "TbsShareManager::isShareTbsCoreAvailableInner forceSysWebViewInner!");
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
        if (f10968a != null && f10968a.equals(context.getApplicationContext())) {
            return f10969b;
        }
        f10968a = context.getApplicationContext();
        String packageName = f10968a.getPackageName();
        for (String str : getCoreProviderAppList()) {
            if (packageName.equals(str)) {
                f10969b = false;
                return false;
            }
        }
        f10969b = true;
        return true;
    }

    /* renamed from: j */
    public static boolean m11870j(Context context) {
        return m11880b(context, true);
    }

    /* renamed from: k */
    public static boolean m11869k(Context context) {
        String str = f10973f;
        if (str == null) {
            return false;
        }
        return f10972e == getSharedTbsCoreVersion(context, str) || f10972e == getCoreShareDecoupleCoreVersion(context, f10973f);
    }

    /* renamed from: l */
    public static boolean m11868l(Context context) {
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
                int i2 = f10972e;
                if (i2 > 0 && i2 == getSharedTbsCoreVersion(context, str)) {
                    Context packageContext = getPackageContext(context, str, true);
                    if (C3741o.m11672a().m11626f(context)) {
                        c = C3741o.m11672a().m11648b(context, packageContext);
                        break;
                    }
                }
                i++;
            } else {
                int length2 = coreProviderAppList.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    str = coreProviderAppList[i3];
                    int i4 = f10972e;
                    if (i4 > 0 && i4 == getCoreShareDecoupleCoreVersion(context, str)) {
                        Context packageContext2 = getPackageContext(context, str, true);
                        if (C3741o.m11672a().m11626f(context)) {
                            c = C3741o.m11672a().m11639c(context, packageContext2);
                        }
                    }
                }
                return false;
            }
        }
        f10971d = c.getAbsolutePath();
        f10973f = str;
        return true;
    }

    /* renamed from: m */
    public static boolean m11867m(Context context) {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    /* renamed from: n */
    public static void m11866n(Context context) {
        Throwable th;
        File tbsShareFile;
        if (!f10979l) {
            synchronized (TbsShareManager.class) {
                if (!f10979l) {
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
                                f10972e = Math.max(Integer.parseInt(property), 0);
                                TbsLog.m11334i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + f10972e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                            }
                            String property2 = properties.getProperty("core_packagename", "");
                            if (!"".equals(property2)) {
                                f10973f = property2;
                            }
                            if (!(f10973f == null || f10968a == null)) {
                                if (f10973f.equals(f10968a.getPackageName())) {
                                    f10978k = true;
                                } else {
                                    f10978k = false;
                                }
                            }
                            String property3 = properties.getProperty("core_path", "");
                            if (!"".equals(property3)) {
                                f10971d = property3;
                            }
                            String property4 = properties.getProperty("app_version", "");
                            if (!"".equals(property4)) {
                                f10977j = property4;
                            }
                            f10974g = Boolean.parseBoolean(properties.getProperty("core_disabled", "false"));
                            f10979l = true;
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th.printStackTrace();
                            if (bufferedInputStream != null) {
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
        }
    }

    public static void setHostCorePathAppDefined(String str) {
        f10970c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x01db, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x01fe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01dd, code lost:
        com.tencent.smtt.utils.TbsLog.m11334i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
        com.tencent.smtt.sdk.C3739m.m11694a(com.tencent.smtt.sdk.TbsShareManager.f10968a).m11692a("remove_old_core", 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01fe, code lost:
        writeProperties(r12, java.lang.Integer.toString(r13), r6, r8, java.lang.Integer.toString(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0209, code lost:
        r6 = getTbsShareFile(r12, "core_info");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0211, code lost:
        if (com.tencent.smtt.sdk.TbsShareManager.f10976i != false) goto L_0x02e8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0213, code lost:
        if (r6 == null) goto L_0x02e8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0215, code lost:
        r7 = new com.tencent.smtt.sdk.TbsLinuxToolsJni(com.tencent.smtt.sdk.TbsShareManager.f10968a);
        r7.m11928a(r6.getAbsolutePath(), "644");
        r7.m11928a(com.tencent.smtt.sdk.C3741o.m11672a().m11607r(r12).getAbsolutePath(), "755");
        com.tencent.smtt.sdk.TbsShareManager.f10976i = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x023a, code lost:
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0272, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x02a1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0274, code lost:
        com.tencent.smtt.utils.TbsLog.m11334i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0292, code lost:
        com.tencent.smtt.utils.FileUtil.m11352b(com.tencent.smtt.sdk.C3741o.m11672a().m11608q(r12));
        com.tencent.smtt.utils.TbsLog.m11334i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x029d, code lost:
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x029e, code lost:
        r7.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ea A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void writeCoreInfoForThirdPartyApp(Context context, int i, boolean z) {
        boolean z2;
        String str;
        String absolutePath;
        int d;
        synchronized (TbsShareManager.class) {
            TbsLog.m11334i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersion is " + i);
            if (i == 0) {
                m11867m(context);
                TbsDownloadConfig.getInstance(f10968a).setDownloadInterruptCode(-401);
                return;
            }
            int h = m11872h(context);
            TbsLog.m11334i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromConfig is " + h);
            if (h < 0) {
                TbsDownloadConfig.getInstance(f10968a).setDownloadInterruptCode(-402);
                return;
            } else if (i == h) {
                if (m11877d(context) == 0 && !z) {
                    m11884a(context, i);
                }
                m11878c(context, z);
                TbsDownloadConfig.getInstance(f10968a).setDownloadInterruptCode(-403);
                return;
            } else if (i < h) {
                m11867m(context);
                TbsDownloadConfig.getInstance(f10968a).setDownloadInterruptCode(-404);
                return;
            } else {
                int i2 = C3741o.m11672a().m11618i(context);
                TbsLog.m11334i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromCoreShare is " + i2);
                if (i < i2) {
                    m11867m(context);
                    TbsDownloadConfig.getInstance(f10968a).setDownloadInterruptCode(-404);
                    return;
                }
                String[] d2 = m11876d(context, z);
                z2 = true;
                if (f10970c != null) {
                    if (i == C3741o.m11672a().m11653a(f10970c)) {
                        writeProperties(context, Integer.toString(i), "AppDefined", f10970c, Integer.toString(1));
                        File tbsShareFile = getTbsShareFile(context, "core_info");
                        if (!f10976i && tbsShareFile != null) {
                            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(f10968a);
                            tbsLinuxToolsJni.m11928a(tbsShareFile.getAbsolutePath(), "644");
                            tbsLinuxToolsJni.m11928a(C3741o.m11672a().m11607r(context).getAbsolutePath(), "755");
                            f10976i = true;
                        }
                        return;
                    } else if (i > C3741o.m11672a().m11653a(f10970c)) {
                        for (String str2 : d2) {
                            if (i == getSharedTbsCoreVersion(context, str2)) {
                                Context packageContext = getPackageContext(context, str2, true);
                                String absolutePath2 = C3741o.m11672a().m11608q(packageContext).getAbsolutePath();
                                C3789b.m11299d(context);
                                if (C3741o.m11672a().m11626f(packageContext)) {
                                    FileUtil.m11366a(new File(absolutePath2), new File(f10970c), new FileFilter() { // from class: com.tencent.smtt.sdk.TbsShareManager.1
                                        @Override // java.io.FileFilter
                                        public boolean accept(File file) {
                                            return !file.getName().endsWith(MultiDexExtractor.DEX_SUFFIX);
                                        }
                                    });
                                    writeProperties(context, Integer.toString(i), "AppDefined", f10970c, Integer.toString(1));
                                    File tbsShareFile2 = getTbsShareFile(context, "core_info");
                                    if (!f10976i && tbsShareFile2 != null) {
                                        TbsLinuxToolsJni tbsLinuxToolsJni2 = new TbsLinuxToolsJni(f10968a);
                                        tbsLinuxToolsJni2.m11928a(tbsShareFile2.getAbsolutePath(), "644");
                                        tbsLinuxToolsJni2.m11928a(C3741o.m11672a().m11607r(context).getAbsolutePath(), "755");
                                        f10976i = true;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
                int length = d2.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z2 = false;
                        break;
                    }
                    str = d2[i3];
                    try {
                    } catch (Exception e) {
                        TbsLog.m11332i(e);
                    }
                    if (i == getSharedTbsCoreVersion(context, str)) {
                        Context packageContext2 = getPackageContext(context, str, true);
                        if (packageContext2 != null) {
                            String absolutePath3 = C3741o.m11672a().m11608q(packageContext2).getAbsolutePath();
                            int d3 = C3789b.m11299d(context);
                            if (C3741o.m11672a().m11626f(packageContext2)) {
                                break;
                            }
                        }
                        i3++;
                    } else {
                        if (i == getCoreShareDecoupleCoreVersion(context, str)) {
                            Context packageContext3 = getPackageContext(context, str, true);
                            absolutePath = C3741o.m11672a().m11609p(packageContext3).getAbsolutePath();
                            d = C3789b.m11299d(context);
                            if (C3741o.m11672a().m11626f(packageContext3)) {
                                break;
                            }
                        } else {
                            continue;
                        }
                        i3++;
                    }
                }
                if (!z2 && !z) {
                    m11884a(context, i);
                }
            }
        }
        writeProperties(context, Integer.toString(i), str, absolutePath, Integer.toString(d));
        try {
            File tbsShareFile3 = getTbsShareFile(context, "core_info");
            if (!f10976i && tbsShareFile3 != null) {
                TbsLinuxToolsJni tbsLinuxToolsJni3 = new TbsLinuxToolsJni(f10968a);
                tbsLinuxToolsJni3.m11928a(tbsShareFile3.getAbsolutePath(), "644");
                tbsLinuxToolsJni3.m11928a(C3741o.m11672a().m11607r(context).getAbsolutePath(), "755");
                f10976i = true;
            }
        } catch (Throwable th) {
            th = th;
            th.printStackTrace();
            if (!z2) {
                m11884a(context, i);
            }
        }
        if (!z2) {
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00dd -> B:51:0x00e0). Please submit an issue!!! */
    public static void writeProperties(Context context, String str, String str2, String str3, String str4) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        File tbsShareFile;
        int i;
        TbsLog.m11334i("TbsShareManager", "writeProperties coreVersion is " + str + " corePackageName is " + str2 + " corePath is " + str3);
        StringBuilder sb = new StringBuilder();
        sb.append("writeProperties -- stack: ");
        sb.append(Log.getStackTraceString(new Throwable("#")));
        TbsLog.m11334i("TbsShareManager", sb.toString());
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                tbsShareFile = getTbsShareFile(context, "core_info");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream = null;
        }
        if (tbsShareFile == null) {
            TbsDownloadConfig.getInstance(f10968a).setDownloadInterruptCode(-405);
            return;
        }
        bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream);
            try {
                i = Integer.parseInt(str);
            } catch (Exception unused) {
                i = 0;
            }
            if (i != 0) {
                properties.setProperty("core_version", str);
                properties.setProperty("core_disabled", String.valueOf(false));
                properties.setProperty("core_packagename", str2);
                properties.setProperty("core_path", str3);
                properties.setProperty("app_version", str4);
            } else {
                properties.setProperty("core_disabled", String.valueOf(true));
            }
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
            try {
                properties.store(bufferedOutputStream2, (String) null);
                f10979l = false;
                TbsDownloadConfig.getInstance(f10968a).setDownloadInterruptCode(-406);
                try {
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                bufferedOutputStream2.close();
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = bufferedOutputStream2;
                try {
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                } catch (Throwable th4) {
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}

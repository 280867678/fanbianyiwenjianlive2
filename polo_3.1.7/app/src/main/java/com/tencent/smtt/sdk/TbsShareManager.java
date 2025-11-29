package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.a;
import com.tencent.smtt.utils.b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: classes2.dex */
public class TbsShareManager {

    /* renamed from: a  reason: collision with root package name */
    public static Context f6914a = null;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f6915b = false;

    /* renamed from: c  reason: collision with root package name */
    public static String f6916c = null;

    /* renamed from: d  reason: collision with root package name */
    public static String f6917d = null;

    /* renamed from: e  reason: collision with root package name */
    public static int f6918e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static String f6919f = null;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f6920g = false;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f6921h = false;

    /* renamed from: i  reason: collision with root package name */
    public static boolean f6922i = false;
    public static String j = null;
    public static boolean k = false;
    public static boolean l = false;
    public static boolean mHasQueryed = false;

    public static int a(Context context, boolean z) {
        b(context, z);
        return f6918e;
    }

    public static String a() {
        return f6917d;
    }

    public static void a(Context context) {
        TbsLog.i("TbsShareManager", "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            a(context, tbsLinuxToolsJni, o.a().q(context));
            File r = o.a().r(context);
            TbsLog.i("TbsShareManager", "shareTbsCore tbsShareDir is " + r.getAbsolutePath());
            tbsLinuxToolsJni.a(r.getAbsolutePath(), "755");
        } catch (Throwable th) {
            TbsLog.i("TbsShareManager", "shareTbsCore tbsShareDir error is " + th.getMessage() + " ## " + th.getCause());
            th.printStackTrace();
        }
    }

    public static void a(Context context, int i2) {
        File backupDecoupleCoreFile;
        StringBuilder sb;
        String str;
        if (!TbsPVConfig.getInstance(f6914a).isDisableHostBackupCore() && o.a().t(context)) {
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
            TbsLog.i("TbsShareManager", "find host backup core to unzip #1" + Log.getStackTraceString(new Throwable()));
            for (String str2 : strArr) {
                if (i2 == getBackupCoreVersion(context, str2)) {
                    if (o.a().f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupCoreFile(context, str2);
                        if (a.a(context, backupDecoupleCoreFile, 0L, i2)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip normal coreVersion is ";
                            sb.append(str);
                            sb.append(i2);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.i("TbsShareManager", sb.toString());
                            o.a().b(context, backupDecoupleCoreFile, i2);
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i2 == getBackupDecoupleCoreVersion(context, str2) && o.a().f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupDecoupleCoreFile(context, str2);
                        if (a.a(context, backupDecoupleCoreFile, 0L, i2)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip decouple coreVersion is ";
                            sb.append(str);
                            sb.append(i2);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.i("TbsShareManager", sb.toString());
                            o.a().b(context, backupDecoupleCoreFile, i2);
                            break;
                        }
                    }
                }
            }
            o.a().b();
        }
    }

    public static void a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        File[] listFiles;
        TbsLog.i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.a(file.getAbsolutePath(), "755");
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    int indexOf = file2.getAbsolutePath().indexOf(".so");
                    String absolutePath = file2.getAbsolutePath();
                    if (indexOf > 0) {
                        tbsLinuxToolsJni.a(absolutePath, "755");
                    } else {
                        tbsLinuxToolsJni.a(absolutePath, "644");
                    }
                } else if (file2.isDirectory()) {
                    a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.e("TbsShareManager", "unknown file type.", true);
                }
            }
        }
    }

    public static void b(Context context) {
        try {
            a(context, new TbsLinuxToolsJni(context), o.a().p(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean b(Context context, boolean z) {
        if (i(context)) {
            return true;
        }
        if (!z) {
            return false;
        }
        QbSdk.a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    public static String c(Context context) {
        j(context);
        return f6917d;
    }

    public static void c(Context context, boolean z) {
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
                            String absolutePath = o.a().q(context).getAbsolutePath();
                            String packageName = context.getApplicationContext().getPackageName();
                            int d2 = b.d(context);
                            properties.setProperty("core_packagename", packageName);
                            properties.setProperty("core_path", absolutePath);
                            properties.setProperty("app_version", String.valueOf(d2));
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

    public static int d(Context context) {
        return a(context, true);
    }

    public static String[] d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        return z ? new String[]{context.getApplicationContext().getPackageName()} : getCoreProviderAppList();
    }

    public static Context e(Context context) {
        j(context);
        String str = f6919f;
        Context context2 = null;
        if (str != null) {
            Context packageContext = getPackageContext(context, str, true);
            if (o.a().f(packageContext)) {
                context2 = packageContext;
            }
        }
        return f6916c != null ? f6914a : context2;
    }

    public static synchronized String f(Context context) {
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
        n(context);
        TbsLog.i("TbsShareManager", "core_info mAvailableCoreVersion is " + f6918e + " mAvailableCorePath is " + f6917d + " mSrcPackageName is " + f6919f);
        if (f6919f == null) {
            TbsLog.e("TbsShareManager", "mSrcPackageName is null !!!");
        }
        String str2 = f6919f;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!k(context) && !l(context)) {
                f6918e = 0;
                f6917d = null;
                f6919f = null;
                str = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
                TbsLog.i("TbsShareManager", str);
            }
        } else if (f6918e != o.a().a(f6916c)) {
            f6918e = 0;
            f6917d = null;
            f6919f = null;
            str = "check AppDefined core is error src is " + f6918e + " dest is " + o.a().a(f6916c);
            TbsLog.i("TbsShareManager", str);
        }
        if (f6918e > 0) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if ((!("com.tencent.android.qqdownloader".equals(applicationInfo.packageName) || "com.jd.jrapp".equals(applicationInfo.packageName)) ? QbSdk.a(context, f6918e) : false) || f6920g) {
                f6918e = 0;
                f6917d = null;
                f6919f = null;
                TbsLog.i("TbsShareManager", "core_info error QbSdk.isX5Disabled ");
            }
        }
        return f6918e;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) {
        int sharedTbsCoreVersion;
        if (context == null || o.a().a(context, (File[]) null) || (sharedTbsCoreVersion = getSharedTbsCoreVersion(context, TbsConfig.APP_DEMO)) <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), TbsConfig.APP_DEMO, o.a().q(getPackageContext(context, TbsConfig.APP_DEMO, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(Context context, boolean z) {
        File r;
        int a2;
        try {
            if (!QbSdk.isNeedInitX5FirstTime() || !isThirdPartyApp(context) || QbSdk.getOnlyDownload() || (r = o.a().r(context)) == null) {
                return;
            }
            if (z && new File(r, "core_info").exists()) {
                return;
            }
            if (f6916c == null || (a2 = o.a().a(f6916c)) <= 0) {
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int h2 = h(context);
                int i2 = o.a().i(context);
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + h2);
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + i2);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= h2 && coreShareDecoupleCoreVersion >= i2 && coreShareDecoupleCoreVersion > 0) {
                        f6917d = o.a().c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        f6919f = str;
                        f6918e = coreShareDecoupleCoreVersion;
                        TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + f6918e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int d2 = b.d(context);
                            TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(f6918e), f6919f, f6917d, Integer.toString(d2));
                            return;
                        }
                        f6918e = 0;
                        f6917d = null;
                        f6919f = null;
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= h2 && sharedTbsCoreVersion >= i2 && sharedTbsCoreVersion > 0) {
                        f6917d = o.a().b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        f6919f = str2;
                        f6918e = sharedTbsCoreVersion;
                        TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + f6918e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(f6918e), f6919f, f6917d, Integer.toString(b.d(context)));
                            return;
                        }
                        f6918e = 0;
                        f6917d = null;
                        f6919f = null;
                    }
                }
                if (TbsPVConfig.getInstance(f6914a).isDisableHostBackupCore()) {
                    return;
                }
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    for (String str3 : coreProviderAppList) {
                        int backupCoreVersion = getBackupCoreVersion(context, str3);
                        if (backupCoreVersion < h2 || backupCoreVersion < i2 || backupCoreVersion <= 0) {
                            int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str3);
                            if (backupDecoupleCoreVersion >= h2 && backupDecoupleCoreVersion >= i2 && backupDecoupleCoreVersion > 0) {
                                TbsLog.i("TbsShareManager", "find host backup core to unzip forceload decouple coreVersion is " + backupDecoupleCoreVersion + " packageName is " + str3);
                                o.a().a(context, getBackupCoreFile(context, str3), backupDecoupleCoreVersion);
                                TbsLog.i("TbsShareManager", "find host backup decouple core to unzip forceload after unzip ");
                                return;
                            }
                        } else {
                            TbsLog.i("TbsShareManager", "find host backup core to unzip forceload coreVersion is " + backupCoreVersion + " packageName is " + str3);
                            o.a().a(context, getBackupCoreFile(context, str3), backupCoreVersion);
                            TbsLog.i("TbsShareManager", "find host backup core to unzip forceload after unzip ");
                            return;
                        }
                    }
                    return;
                }
                TbsLog.i("TbsShareManager", "in mainthread so do not find host backup core to install ");
                return;
            }
            f6917d = f6916c;
            f6919f = "AppDefined";
            f6918e = a2;
            TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + f6918e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
            writeProperties(context, Integer.toString(f6918e), f6919f, f6917d, Integer.toString(1));
        } catch (Exception unused) {
        }
    }

    public static String g(Context context) {
        try {
            n(context);
            if (f6917d != null && !TextUtils.isEmpty(f6917d)) {
                return f6917d + File.separator + "res.apk";
            }
            return null;
        } catch (Throwable th) {
            Log.e("", "getTbsResourcesPath exception: " + Log.getStackTraceString(th));
            return null;
        }
    }

    public static File getBackupCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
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
            File file = new File(new File(FileUtil.a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
            if (file.exists()) {
                return a.b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static File getBackupDecoupleCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.a(getPackageContext(context, str, true), 4)), TbsDownloader.getBackupFileName(true));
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
            File file = new File(new File(FileUtil.a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                return a.b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static boolean getCoreDisabled() {
        return f6920g;
    }

    public static boolean getCoreFormOwn() {
        return k;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, "com.tencent.qqlite"};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return o.a().h(packageContext);
        }
        return 0;
    }

    public static String getHostCorePathAppDefined() {
        return f6916c;
    }

    public static long getHostCoreVersions(Context context) {
        String[] coreProviderAppList;
        long sharedTbsCoreVersion;
        long sharedTbsCoreVersion2;
        long j2;
        long j3 = 0;
        for (String str : getCoreProviderAppList()) {
            if (str.equalsIgnoreCase(TbsConfig.APP_WX)) {
                sharedTbsCoreVersion2 = getSharedTbsCoreVersion(context, str);
                j2 = 10000000000L;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QQ)) {
                sharedTbsCoreVersion2 = getSharedTbsCoreVersion(context, str);
                j2 = 100000;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QZONE)) {
                sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str);
                j3 += sharedTbsCoreVersion;
            }
            sharedTbsCoreVersion = sharedTbsCoreVersion2 * j2;
            j3 += sharedTbsCoreVersion;
        }
        return j3;
    }

    public static Context getPackageContext(Context context, String str, boolean z) {
        if (z) {
            try {
                if (!context.getPackageName().equals(str)) {
                    TbsLog.i("TbsShareManager", "gray no core app,skip get context");
                    if (TbsPVConfig.getInstance(context).isEnableNoCoreGray() || Build.VERSION.SDK_INT >= 29) {
                        return null;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }
        return context.createPackageContext(str, 2);
    }

    public static int getSharedTbsCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return o.a().i(packageContext);
        }
        return 0;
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
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static synchronized int h(Context context) {
        Throwable th;
        synchronized (TbsShareManager.class) {
            TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #1");
            BufferedInputStream bufferedInputStream = null;
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #2");
                    return 0;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_version", "");
                    if (!"".equals(property)) {
                        TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #3");
                        int max = Math.max(Integer.parseInt(property), 0);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        return max;
                    }
                    TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #4");
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #5");
                    return -2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static boolean i(Context context) {
        try {
            if (f6918e == 0) {
                findCoreForThirdPartyApp(context);
            }
            if (f6918e == 0) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_NO_SHARE_X5CORE, null, new Object[0]);
                return false;
            }
            if (f6916c == null) {
                if (f6918e != 0 && getSharedTbsCoreVersion(context, f6919f) == f6918e) {
                    return true;
                }
            } else if (f6918e != 0 && o.a().a(f6916c) == f6918e) {
                return true;
            }
            if (l(context)) {
                return true;
            }
            TbsCoreLoadStat instance = TbsCoreLoadStat.getInstance();
            instance.a(context, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable("mAvailableCoreVersion=" + f6918e + "; mSrcPackageName=" + f6919f + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, f6919f) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
            f6917d = null;
            f6918e = 0;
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
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (f6914a != null && f6914a.equals(context.getApplicationContext())) {
            return f6915b;
        }
        f6914a = context.getApplicationContext();
        String packageName = f6914a.getPackageName();
        for (String str : getCoreProviderAppList()) {
            if (packageName.equals(str)) {
                f6915b = false;
                return false;
            }
        }
        f6915b = true;
        return true;
    }

    public static boolean j(Context context) {
        return b(context, true);
    }

    public static boolean k(Context context) {
        String str = f6919f;
        if (str == null) {
            return false;
        }
        return f6918e == getSharedTbsCoreVersion(context, str) || f6918e == getCoreShareDecoupleCoreVersion(context, f6919f);
    }

    public static boolean l(Context context) {
        String str;
        File c2;
        if (QbSdk.getOnlyDownload()) {
            return false;
        }
        String[] coreProviderAppList = getCoreProviderAppList();
        int length = coreProviderAppList.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                str = coreProviderAppList[i2];
                int i3 = f6918e;
                if (i3 > 0 && i3 == getSharedTbsCoreVersion(context, str)) {
                    Context packageContext = getPackageContext(context, str, true);
                    if (o.a().f(context)) {
                        c2 = o.a().b(context, packageContext);
                        break;
                    }
                }
                i2++;
            } else {
                int length2 = coreProviderAppList.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    str = coreProviderAppList[i4];
                    int i5 = f6918e;
                    if (i5 > 0 && i5 == getCoreShareDecoupleCoreVersion(context, str)) {
                        Context packageContext2 = getPackageContext(context, str, true);
                        if (o.a().f(context)) {
                            c2 = o.a().c(context, packageContext2);
                        }
                    }
                }
                return false;
            }
        }
        f6917d = c2.getAbsolutePath();
        f6919f = str;
        return true;
    }

    public static boolean m(Context context) {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    public static void n(Context context) {
        Throwable th;
        File tbsShareFile;
        if (!l) {
            synchronized (TbsShareManager.class) {
                if (!l) {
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
                                f6918e = Math.max(Integer.parseInt(property), 0);
                                TbsLog.i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + f6918e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                            }
                            String property2 = properties.getProperty("core_packagename", "");
                            if (!"".equals(property2)) {
                                f6919f = property2;
                            }
                            if (!(f6919f == null || f6914a == null)) {
                                if (f6919f.equals(f6914a.getPackageName())) {
                                    k = true;
                                } else {
                                    k = false;
                                }
                            }
                            String property3 = properties.getProperty("core_path", "");
                            if (!"".equals(property3)) {
                                f6917d = property3;
                            }
                            String property4 = properties.getProperty("app_version", "");
                            if (!"".equals(property4)) {
                                j = property4;
                            }
                            f6920g = Boolean.parseBoolean(properties.getProperty("core_disabled", "false"));
                            l = true;
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e3) {
                                    e = e3;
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
        f6916c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x01db, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x01fe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01dd, code lost:
        com.tencent.smtt.utils.TbsLog.i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
        com.tencent.smtt.sdk.m.a(com.tencent.smtt.sdk.TbsShareManager.f6914a).a("remove_old_core", 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01fe, code lost:
        writeProperties(r12, java.lang.Integer.toString(r13), r6, r8, java.lang.Integer.toString(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0209, code lost:
        r6 = getTbsShareFile(r12, "core_info");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0211, code lost:
        if (com.tencent.smtt.sdk.TbsShareManager.f6922i != false) goto L_0x02e8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0213, code lost:
        if (r6 == null) goto L_0x02e8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0215, code lost:
        r7 = new com.tencent.smtt.sdk.TbsLinuxToolsJni(com.tencent.smtt.sdk.TbsShareManager.f6914a);
        r7.a(r6.getAbsolutePath(), "644");
        r7.a(com.tencent.smtt.sdk.o.a().r(r12).getAbsolutePath(), "755");
        com.tencent.smtt.sdk.TbsShareManager.f6922i = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x023a, code lost:
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0272, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x02a1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0274, code lost:
        com.tencent.smtt.utils.TbsLog.i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0292, code lost:
        com.tencent.smtt.utils.FileUtil.b(com.tencent.smtt.sdk.o.a().q(r12));
        com.tencent.smtt.utils.TbsLog.i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void writeCoreInfoForThirdPartyApp(android.content.Context r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.writeCoreInfoForThirdPartyApp(android.content.Context, int, boolean):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00dd -> B:51:0x00e0). Please submit an issue!!! */
    public static void writeProperties(Context context, String str, String str2, String str3, String str4) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        File tbsShareFile;
        int i2;
        TbsLog.i("TbsShareManager", "writeProperties coreVersion is " + str + " corePackageName is " + str2 + " corePath is " + str3);
        StringBuilder sb = new StringBuilder();
        sb.append("writeProperties -- stack: ");
        sb.append(Log.getStackTraceString(new Throwable("#")));
        TbsLog.i("TbsShareManager", sb.toString());
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                tbsShareFile = getTbsShareFile(context, "core_info");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream = null;
        }
        if (tbsShareFile == null) {
            TbsDownloadConfig.getInstance(f6914a).setDownloadInterruptCode(-405);
            return;
        }
        bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream);
            try {
                i2 = Integer.parseInt(str);
            } catch (Exception unused) {
                i2 = 0;
            }
            if (i2 != 0) {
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
                l = false;
                TbsDownloadConfig.getInstance(f6914a).setDownloadInterruptCode(-406);
                try {
                    bufferedInputStream.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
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
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                } catch (Throwable th4) {
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Exception e6) {
                            e6.printStackTrace();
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

package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.a;
import com.tencent.smtt.utils.b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class TbsShareManager {
    private static Context a = null;
    private static boolean b = false;
    private static String c = null;
    private static String d = null;
    private static int e = 0;
    private static String f = null;
    private static boolean g = false;
    private static boolean h = false;
    private static boolean i = false;
    private static String j = null;
    private static boolean k = false;
    private static boolean l = false;
    public static boolean mHasQueryed = false;

    static int a(Context context, boolean z) {
        b(context, z);
        return e;
    }

    static String a() {
        return d;
    }

    static void a(Context context) {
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

    private static void a(Context context, int i2) {
        String str;
        File backupDecoupleCoreFile;
        StringBuilder sb;
        String str2;
        if (!TbsPVConfig.getInstance(a).isDisableHostBackupCore() && o.a().t(context)) {
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
            TbsLog.i("TbsShareManager", "find host backup core to unzip #1" + Log.getStackTraceString(new Throwable()));
            int length = strArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                str = strArr[i3];
                if (i2 == getBackupCoreVersion(context, str)) {
                    if (o.a().f(getPackageContext(context, str, false))) {
                        backupDecoupleCoreFile = getBackupCoreFile(context, str);
                        if (a.a(context, backupDecoupleCoreFile, 0, i2)) {
                            sb = new StringBuilder();
                            str2 = "find host backup core to unzip normal coreVersion is ";
                            break;
                        }
                    } else {
                        continue;
                    }
                    i3++;
                } else {
                    if (i2 == getBackupDecoupleCoreVersion(context, str)) {
                        if (o.a().f(getPackageContext(context, str, false))) {
                            backupDecoupleCoreFile = getBackupDecoupleCoreFile(context, str);
                            if (a.a(context, backupDecoupleCoreFile, 0, i2)) {
                                sb = new StringBuilder();
                                str2 = "find host backup core to unzip decouple coreVersion is ";
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                    i3++;
                }
            }
            sb.append(str2);
            sb.append(i2);
            sb.append(" packageName is ");
            sb.append(str);
            TbsLog.i("TbsShareManager", sb.toString());
            o.a().b(context, backupDecoupleCoreFile, i2);
            o.a().b();
        }
    }

    private static void a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        TbsLog.i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.a(file.getAbsolutePath(), "755");
            File[] listFiles = file.listFiles();
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    if (file2.getAbsolutePath().indexOf(".so") > 0) {
                        tbsLinuxToolsJni.a(file2.getAbsolutePath(), "755");
                    } else {
                        tbsLinuxToolsJni.a(file2.getAbsolutePath(), "644");
                    }
                } else if (file2.isDirectory()) {
                    a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.e("TbsShareManager", "unknown file type.", true);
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
        if (!z) {
            return false;
        }
        QbSdk.a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    static String c(Context context) {
        j(context);
        return d;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:5|6|7|(1:9)|10|11|12|13|14|15|16|49) */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0063 */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007b A[SYNTHETIC, Splitter:B:30:0x007b] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0087 A[SYNTHETIC, Splitter:B:39:0x0087] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x008c A[SYNTHETIC, Splitter:B:43:0x008c] */
    /* JADX WARNING: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    private static void c(Context context, boolean z) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        Throwable th2;
        BufferedInputStream bufferedInputStream2 = null;
        r0 = null;
        BufferedOutputStream bufferedOutputStream2 = null;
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
                        properties.setProperty(AopConstants.APP_VERSION, String.valueOf(d2));
                    }
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
                    try {
                        properties.store(bufferedOutputStream, (String) null);
                        bufferedInputStream.close();
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream2 = bufferedOutputStream;
                        if (bufferedInputStream != null) {
                        }
                        if (bufferedOutputStream2 != null) {
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (bufferedInputStream != null) {
                    }
                    if (bufferedOutputStream2 != null) {
                    }
                    throw th;
                }
                bufferedOutputStream.close();
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (Exception unused) {
                }
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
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
            Context packageContext = getPackageContext(context, str, true);
            if (o.a().f(packageContext)) {
                context2 = packageContext;
            }
        }
        return c != null ? a : context2;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:40:0x0056 */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0048 A[SYNTHETIC, Splitter:B:30:0x0048] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0053 A[SYNTHETIC, Splitter:B:38:0x0053] */
    static synchronized String f(Context context) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Throwable th2;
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
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        th2.printStackTrace();
                        if (bufferedInputStream != null) {
                        }
                        return null;
                    } catch (Throwable th4) {
                        th = th4;
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
                if (bufferedInputStream != null) {
                }
                throw th;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x009b  */
    public static int findCoreForThirdPartyApp(Context context) {
        String str;
        n(context);
        TbsLog.i("TbsShareManager", "core_info mAvailableCoreVersion is " + e + " mAvailableCorePath is " + d + " mSrcPackageName is " + f);
        if (f == null) {
            TbsLog.e("TbsShareManager", "mSrcPackageName is null !!!");
        }
        String str2 = f;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!k(context) && !l(context)) {
                e = 0;
                d = null;
                f = null;
                str = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
            }
            if (e > 0) {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if ((!("com.tencent.android.qqdownloader".equals(applicationInfo.packageName) || "com.jd.jrapp".equals(applicationInfo.packageName)) ? QbSdk.a(context, e) : false) || g) {
                    e = 0;
                    d = null;
                    f = null;
                    TbsLog.i("TbsShareManager", "core_info error QbSdk.isX5Disabled ");
                }
            }
            return e;
        }
        if (e != o.a().a(c)) {
            e = 0;
            d = null;
            f = null;
            str = "check AppDefined core is error src is " + e + " dest is " + o.a().a(c);
        }
        if (e > 0) {
        }
        return e;
        TbsLog.i("TbsShareManager", str);
        if (e > 0) {
        }
        return e;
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
            if (c == null || (a2 = o.a().a(c)) <= 0) {
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int h2 = h(context);
                int i2 = o.a().i(context);
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + h2);
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + i2);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= h2 && coreShareDecoupleCoreVersion >= i2 && coreShareDecoupleCoreVersion > 0) {
                        d = o.a().c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        f = str;
                        e = coreShareDecoupleCoreVersion;
                        TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int d2 = b.d(context);
                            TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(e), f, d, Integer.toString(d2));
                            return;
                        }
                        e = 0;
                        d = null;
                        f = null;
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= h2 && sharedTbsCoreVersion >= i2 && sharedTbsCoreVersion > 0) {
                        d = o.a().b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        f = str2;
                        e = sharedTbsCoreVersion;
                        TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(e), f, d, Integer.toString(b.d(context)));
                            return;
                        }
                        e = 0;
                        d = null;
                        f = null;
                    }
                }
                if (TbsPVConfig.getInstance(a).isDisableHostBackupCore()) {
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
            d = c;
            f = "AppDefined";
            e = a2;
            TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
            writeProperties(context, Integer.toString(e), f, d, Integer.toString(1));
        } catch (Exception unused) {
        }
    }

    static String g(Context context) {
        try {
            n(context);
            if (d != null) {
                if (!TextUtils.isEmpty(d)) {
                    return d + File.separator + "res.apk";
                }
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
        return g;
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
        return c;
    }

    public static long getHostCoreVersions(Context context) {
        long sharedTbsCoreVersion;
        long sharedTbsCoreVersion2;
        long j2;
        String[] coreProviderAppList = getCoreProviderAppList();
        long j3 = 0;
        for (String str : coreProviderAppList) {
            if (str.equalsIgnoreCase(TbsConfig.APP_WX)) {
                sharedTbsCoreVersion2 = (long) getSharedTbsCoreVersion(context, str);
                j2 = 10000000000L;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QQ)) {
                sharedTbsCoreVersion2 = (long) getSharedTbsCoreVersion(context, str);
                j2 = 100000;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QZONE)) {
                sharedTbsCoreVersion = (long) getSharedTbsCoreVersion(context, str);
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

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0079 A[SYNTHETIC, Splitter:B:38:0x0079] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008e A[SYNTHETIC, Splitter:B:47:0x008e] */
    static synchronized int h(Context context) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Throwable th2;
        synchronized (TbsShareManager.class) {
            TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #1");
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
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        th2.printStackTrace();
                        if (bufferedInputStream != null) {
                        }
                        TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #5");
                        return -2;
                    } catch (Throwable th4) {
                        th = th4;
                        if (bufferedInputStream != null) {
                        }
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        }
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
            instance.a(context, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable("mAvailableCoreVersion=" + e + "; mSrcPackageName=" + f + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, f) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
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
            for (String str : getCoreProviderAppList()) {
                if (packageName.equals(str)) {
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
        if (str == null) {
            return false;
        }
        return e == getSharedTbsCoreVersion(context, str) || e == getCoreShareDecoupleCoreVersion(context, f);
    }

    private static boolean l(Context context) {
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
                int i3 = e;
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
                    int i5 = e;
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
        d = c2.getAbsolutePath();
        f = str;
        return true;
    }

    private static boolean m(Context context) {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ec A[SYNTHETIC, Splitter:B:51:0x00ec] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00f7 A[SYNTHETIC, Splitter:B:58:0x00f7] */
    private static void n(Context context) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Throwable th2;
        if (!l) {
            synchronized (TbsShareManager.class) {
                if (!l) {
                    try {
                        File tbsShareFile = getTbsShareFile(context, "core_info");
                        if (tbsShareFile != null) {
                            bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                            try {
                                Properties properties = new Properties();
                                properties.load(bufferedInputStream);
                                String property = properties.getProperty("core_version", "");
                                if (!"".equals(property)) {
                                    e = Math.max(Integer.parseInt(property), 0);
                                    TbsLog.i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                                }
                                String property2 = properties.getProperty("core_packagename", "");
                                if (!"".equals(property2)) {
                                    f = property2;
                                }
                                if (!(f == null || a == null)) {
                                    if (f.equals(a.getPackageName())) {
                                        k = true;
                                    } else {
                                        k = false;
                                    }
                                }
                                String property3 = properties.getProperty("core_path", "");
                                if (!"".equals(property3)) {
                                    d = property3;
                                }
                                String property4 = properties.getProperty(AopConstants.APP_VERSION, "");
                                if (!"".equals(property4)) {
                                    j = property4;
                                }
                                g = Boolean.parseBoolean(properties.getProperty("core_disabled", "false"));
                                l = true;
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    th2.printStackTrace();
                                    if (bufferedInputStream != null) {
                                        try {
                                            bufferedInputStream.close();
                                        } catch (Exception e3) {
                                            e = e3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (bufferedInputStream != null) {
                                    }
                                    throw th;
                                }
                            }
                        }
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedInputStream = null;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } else {
                    return;
                }
            }
        } else {
            return;
        }
        e.printStackTrace();
    }

    public static void setHostCorePathAppDefined(String str) {
        c = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01db, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x01fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01dd, code lost:
        com.tencent.smtt.utils.TbsLog.i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
        com.tencent.smtt.sdk.m.a(com.tencent.smtt.sdk.TbsShareManager.a).a("remove_old_core", 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01fe, code lost:
        writeProperties(r12, java.lang.Integer.toString(r13), r6, r8, java.lang.Integer.toString(r9));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:?, code lost:
        r6 = getTbsShareFile(r12, "core_info");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0211, code lost:
        if (com.tencent.smtt.sdk.TbsShareManager.i != false) goto L_0x02e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0213, code lost:
        if (r6 == null) goto L_0x02e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0215, code lost:
        r7 = new com.tencent.smtt.sdk.TbsLinuxToolsJni(com.tencent.smtt.sdk.TbsShareManager.a);
        r7.a(r6.getAbsolutePath(), "644");
        r7.a(com.tencent.smtt.sdk.o.a().r(r12).getAbsolutePath(), "755");
        com.tencent.smtt.sdk.TbsShareManager.i = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x023a, code lost:
        r6 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0272, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x02a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0274, code lost:
        com.tencent.smtt.utils.TbsLog.i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:?, code lost:
        com.tencent.smtt.utils.FileUtil.b(com.tencent.smtt.sdk.o.a().q(r12));
        com.tencent.smtt.utils.TbsLog.i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x029d, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x029e, code lost:
        r7.printStackTrace();
     */
    public static synchronized void writeCoreInfoForThirdPartyApp(Context context, int i2, boolean z) {
        String str;
        String absolutePath;
        int d2;
        synchronized (TbsShareManager.class) {
            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersion is " + i2);
            if (i2 == 0) {
                m(context);
                TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-401);
                return;
            }
            int h2 = h(context);
            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromConfig is " + h2);
            if (h2 < 0) {
                TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-402);
                return;
            } else if (i2 == h2) {
                if (d(context) == 0 && !z) {
                    a(context, i2);
                }
                c(context, z);
                TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-403);
                return;
            } else if (i2 < h2) {
                m(context);
                TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-404);
                return;
            } else {
                int i3 = o.a().i(context);
                TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromCoreShare is " + i3);
                if (i2 < i3) {
                    m(context);
                    TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-404);
                    return;
                }
                String[] d3 = d(context, z);
                boolean z2 = true;
                if (c != null) {
                    if (i2 == o.a().a(c)) {
                        writeProperties(context, Integer.toString(i2), "AppDefined", c, Integer.toString(1));
                        try {
                            File tbsShareFile = getTbsShareFile(context, "core_info");
                            if (!i && tbsShareFile != null) {
                                TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(a);
                                tbsLinuxToolsJni.a(tbsShareFile.getAbsolutePath(), "644");
                                tbsLinuxToolsJni.a(o.a().r(context).getAbsolutePath(), "755");
                                i = true;
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        return;
                    } else if (i2 > o.a().a(c)) {
                        for (String str2 : d3) {
                            if (i2 == getSharedTbsCoreVersion(context, str2)) {
                                Context packageContext = getPackageContext(context, str2, true);
                                String absolutePath2 = o.a().q(packageContext).getAbsolutePath();
                                b.d(context);
                                if (o.a().f(packageContext)) {
                                    try {
                                        FileUtil.a(new File(absolutePath2), new File(c), new FileFilter() {
                                            /* class com.tencent.smtt.sdk.TbsShareManager.AnonymousClass1 */

                                            public boolean accept(File file) {
                                                return !file.getName().endsWith(".dex");
                                            }
                                        });
                                        writeProperties(context, Integer.toString(i2), "AppDefined", c, Integer.toString(1));
                                        File tbsShareFile2 = getTbsShareFile(context, "core_info");
                                        if (!i && tbsShareFile2 != null) {
                                            TbsLinuxToolsJni tbsLinuxToolsJni2 = new TbsLinuxToolsJni(a);
                                            tbsLinuxToolsJni2.a(tbsShareFile2.getAbsolutePath(), "644");
                                            tbsLinuxToolsJni2.a(o.a().r(context).getAbsolutePath(), "755");
                                            i = true;
                                        }
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
                int length = d3.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        z2 = false;
                        break;
                    }
                    str = d3[i4];
                    try {
                        if (i2 == getSharedTbsCoreVersion(context, str)) {
                            Context packageContext2 = getPackageContext(context, str, true);
                            if (packageContext2 != null) {
                                String absolutePath3 = o.a().q(packageContext2).getAbsolutePath();
                                int d4 = b.d(context);
                                if (o.a().f(packageContext2)) {
                                    break;
                                }
                            }
                            i4++;
                        } else {
                            if (i2 == getCoreShareDecoupleCoreVersion(context, str)) {
                                Context packageContext3 = getPackageContext(context, str, true);
                                absolutePath = o.a().p(packageContext3).getAbsolutePath();
                                d2 = b.d(context);
                                if (o.a().f(packageContext3)) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                            i4++;
                        }
                    } catch (Exception e2) {
                        TbsLog.i(e2);
                    }
                }
                if (!z2 && !z) {
                    a(context, i2);
                }
            }
        }
        writeProperties(context, Integer.toString(i2), str, absolutePath, Integer.toString(d2));
        try {
            File tbsShareFile3 = getTbsShareFile(context, "core_info");
            if (!i && tbsShareFile3 != null) {
                TbsLinuxToolsJni tbsLinuxToolsJni3 = new TbsLinuxToolsJni(a);
                tbsLinuxToolsJni3.a(tbsShareFile3.getAbsolutePath(), "644");
                tbsLinuxToolsJni3.a(o.a().r(context).getAbsolutePath(), "755");
                i = true;
            }
        } catch (Throwable th3) {
            th = th3;
            th.printStackTrace();
            a(context, i2);
        }
        a(context, i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00db A[SYNTHETIC, Splitter:B:41:0x00db] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f3 A[SYNTHETIC, Splitter:B:52:0x00f3] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00fd A[SYNTHETIC, Splitter:B:57:0x00fd] */
    /* JADX WARNING: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    public static void writeProperties(Context context, String str, String str2, String str3, String str4) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        Throwable th2;
        int i2;
        TbsLog.i("TbsShareManager", "writeProperties coreVersion is " + str + " corePackageName is " + str2 + " corePath is " + str3);
        StringBuilder sb = new StringBuilder();
        sb.append("writeProperties -- stack: ");
        sb.append(Log.getStackTraceString(new Throwable("#")));
        TbsLog.i("TbsShareManager", sb.toString());
        BufferedInputStream bufferedInputStream2 = null;
        r0 = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            File tbsShareFile = getTbsShareFile(context, "core_info");
            if (tbsShareFile == null) {
                TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-405);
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
                    properties.setProperty(AopConstants.APP_VERSION, str4);
                } else {
                    properties.setProperty("core_disabled", String.valueOf(true));
                }
                BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
                try {
                    properties.store(bufferedOutputStream3, (String) null);
                    l = false;
                    TbsDownloadConfig.getInstance(a).setDownloadInterruptCode(-406);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    try {
                        bufferedOutputStream3.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } catch (Throwable th3) {
                    bufferedOutputStream2 = bufferedOutputStream3;
                    th = th3;
                    if (bufferedInputStream != null) {
                    }
                    if (bufferedOutputStream2 != null) {
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                if (bufferedInputStream != null) {
                }
                if (bufferedOutputStream2 != null) {
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
    }
}

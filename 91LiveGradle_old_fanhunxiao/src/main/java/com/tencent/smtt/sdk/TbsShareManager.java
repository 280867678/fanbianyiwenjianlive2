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
import com.tencent.smtt.utils.C4725a;
import com.tencent.smtt.utils.C4726b;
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

public class TbsShareManager {

    /* renamed from: a */
    private static Context f2313a;

    /* renamed from: b */
    private static boolean f2314b;

    /* renamed from: c */
    private static String f2315c;

    /* renamed from: d */
    private static String f2316d;

    /* renamed from: e */
    private static int f2317e;

    /* renamed from: f */
    private static String f2318f;

    /* renamed from: g */
    private static boolean f2319g;

    /* renamed from: h */
    private static boolean f2320h;

    /* renamed from: i */
    private static boolean f2321i;

    /* renamed from: j */
    private static String f2322j;

    /* renamed from: k */
    private static boolean f2323k;

    /* renamed from: l */
    private static boolean f2324l;
    public static boolean mHasQueryed;

    /* renamed from: a */
    static int m2418a(Context context, boolean z) {
        m2424b(context, z);
        return f2317e;
    }

    /* renamed from: a */
    static String m2419a() {
        return f2316d;
    }

    /* renamed from: a */
    static void m2420a(Context context) {
        TbsLog.m2975i("TbsShareManager", "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            m2422a(context, tbsLinuxToolsJni, C4678o.m2633a().mo52393q(context));
            File r = C4678o.m2633a().mo52394r(context);
            TbsLog.m2975i("TbsShareManager", "shareTbsCore tbsShareDir is " + r.getAbsolutePath());
            tbsLinuxToolsJni.mo51791a(r.getAbsolutePath(), "755");
        } catch (Throwable th) {
            TbsLog.m2975i("TbsShareManager", "shareTbsCore tbsShareDir error is " + th.getMessage() + " ## " + th.getCause());
            th.printStackTrace();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x008c, code lost:
        r0.append(r1);
        r0.append(r12);
        r0.append(" packageName is ");
        r0.append(r5);
        com.tencent.smtt.utils.TbsLog.m2975i("TbsShareManager", r0.toString());
        com.tencent.smtt.sdk.C4678o.m2633a().mo52368b(r11, r6, r12);
     */
    /* renamed from: a */
    private static void m2421a(Context context, int i) {
        File backupDecoupleCoreFile;
        StringBuilder sb;
        String str;
        if (!TbsPVConfig.getInstance(f2313a).isDisableHostBackupCore() && C4678o.m2633a().mo52395t(context)) {
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
            TbsLog.m2975i("TbsShareManager", "find host backup core to unzip #1" + Log.getStackTraceString(new Throwable()));
            int length = strArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                String str2 = strArr[i2];
                if (i == getBackupCoreVersion(context, str2)) {
                    if (C4678o.m2633a().mo52381f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupCoreFile(context, str2);
                        if (C4725a.m2993a(context, backupDecoupleCoreFile, 0, i)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip normal coreVersion is ";
                            break;
                        }
                    } else {
                        continue;
                    }
                    i2++;
                } else {
                    if (i == getBackupDecoupleCoreVersion(context, str2)) {
                        if (C4678o.m2633a().mo52381f(getPackageContext(context, str2, false))) {
                            backupDecoupleCoreFile = getBackupDecoupleCoreFile(context, str2);
                            if (C4725a.m2993a(context, backupDecoupleCoreFile, 0, i)) {
                                sb = new StringBuilder();
                                str = "find host backup core to unzip decouple coreVersion is ";
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                    i2++;
                }
            }
            C4678o.m2633a().mo52365b();
        }
    }

    /* renamed from: a */
    private static void m2422a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        TbsLog.m2975i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.m2975i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.mo51791a(file.getAbsolutePath(), "755");
            File[] listFiles = file.listFiles();
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    int indexOf = file2.getAbsolutePath().indexOf(".so");
                    String absolutePath = file2.getAbsolutePath();
                    if (indexOf > 0) {
                        tbsLinuxToolsJni.mo51791a(absolutePath, "755");
                    } else {
                        tbsLinuxToolsJni.mo51791a(absolutePath, "644");
                    }
                } else if (file2.isDirectory()) {
                    m2422a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.m2974e("TbsShareManager", "unknown file type.", true);
                }
            }
        }
    }

    /* renamed from: b */
    static void m2423b(Context context) {
        try {
            m2422a(context, new TbsLinuxToolsJni(context), C4678o.m2633a().mo52392p(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    static boolean m2424b(Context context, boolean z) {
        if (m2433i(context)) {
            return true;
        }
        if (!z) {
            return false;
        }
        QbSdk.m2321a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    /* renamed from: c */
    static String m2425c(Context context) {
        m2434j(context);
        return f2316d;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:11|12|13|14|15|16|44) */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0068 */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078 A[SYNTHETIC, Splitter:B:25:0x0078] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    private static void m2426c(Context context, boolean z) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        Properties properties;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            File tbsShareFile = getTbsShareFile(context, "core_info");
            if (tbsShareFile != null) {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    properties = new Properties();
                    properties.load(bufferedInputStream);
                    properties.setProperty("core_disabled", String.valueOf(false));
                    if (z) {
                        String absolutePath = C4678o.m2633a().mo52393q(context).getAbsolutePath();
                        String packageName = context.getApplicationContext().getPackageName();
                        int d = C4726b.m3009d(context);
                        properties.setProperty("core_packagename", packageName);
                        properties.setProperty("core_path", absolutePath);
                        properties.setProperty("app_version", String.valueOf(d));
                    }
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        if (bufferedInputStream != null) {
                        }
                        if (bufferedOutputStream2 != null) {
                        }
                    } catch (Throwable th3) {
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
                        throw th3;
                    }
                }
                try {
                    properties.store(bufferedOutputStream, (String) null);
                    bufferedInputStream.close();
                    bufferedOutputStream.close();
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream2 = bufferedOutputStream;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                    }
                    if (bufferedOutputStream2 != null) {
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            th.printStackTrace();
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (Exception unused3) {
                }
            }
            if (bufferedOutputStream2 != null) {
                bufferedOutputStream2.close();
            }
        }
    }

    /* renamed from: d */
    static int m2427d(Context context) {
        return m2418a(context, true);
    }

    /* renamed from: d */
    private static String[] m2428d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        String[] coreProviderAppList = getCoreProviderAppList();
        if (!z) {
            return coreProviderAppList;
        }
        return new String[]{context.getApplicationContext().getPackageName()};
    }

    /* renamed from: e */
    static Context m2429e(Context context) {
        m2434j(context);
        String str = f2318f;
        Context context2 = null;
        if (str != null) {
            Context packageContext = getPackageContext(context, str, true);
            if (C4678o.m2633a().mo52381f(packageContext)) {
                context2 = packageContext;
            }
        }
        return f2315c != null ? f2313a : context2;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:38:0x0055 */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0047 A[SYNTHETIC, Splitter:B:28:0x0047] */
    /* renamed from: f */
    static synchronized String m2430f(Context context) {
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
                    try {
                        th.printStackTrace();
                        if (bufferedInputStream != null) {
                        }
                        return null;
                    } catch (Throwable th3) {
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = null;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x00a4  */
    public static int findCoreForThirdPartyApp(Context context) {
        String str;
        m2438n(context);
        TbsLog.m2975i("TbsShareManager", "core_info mAvailableCoreVersion is " + f2317e + " mAvailableCorePath is " + f2316d + " mSrcPackageName is " + f2318f);
        if (f2318f == null) {
            TbsLog.m2973e("TbsShareManager", "mSrcPackageName is null !!!");
        }
        String str2 = f2318f;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!m2435k(context) && !m2436l(context)) {
                f2317e = 0;
                f2316d = null;
                f2318f = null;
                str = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
            }
            if (f2317e > 0) {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if ((!("com.tencent.android.qqdownloader".equals(applicationInfo.packageName) || "com.jd.jrapp".equals(applicationInfo.packageName)) ? QbSdk.m2323a(context, f2317e) : false) || f2319g) {
                    f2317e = 0;
                    f2316d = null;
                    f2318f = null;
                    TbsLog.m2975i("TbsShareManager", "core_info error QbSdk.isX5Disabled ");
                }
            }
            return f2317e;
        }
        if (f2317e != C4678o.m2633a().mo52353a(f2315c)) {
            f2317e = 0;
            f2316d = null;
            f2318f = null;
            str = "check AppDefined core is error src is " + f2317e + " dest is " + C4678o.m2633a().mo52353a(f2315c);
        }
        if (f2317e > 0) {
        }
        return f2317e;
        TbsLog.m2975i("TbsShareManager", str);
        if (f2317e > 0) {
        }
        return f2317e;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) {
        int sharedTbsCoreVersion;
        if (context == null || C4678o.m2633a().mo52362a(context, (File[]) null) || (sharedTbsCoreVersion = getSharedTbsCoreVersion(context, TbsConfig.APP_DEMO)) <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), TbsConfig.APP_DEMO, C4678o.m2633a().mo52393q(getPackageContext(context, TbsConfig.APP_DEMO, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(Context context, boolean z) {
        File r;
        int a;
        try {
            if (!QbSdk.isNeedInitX5FirstTime() || !isThirdPartyApp(context) || QbSdk.getOnlyDownload() || (r = C4678o.m2633a().mo52394r(context)) == null) {
                return;
            }
            if (z && new File(r, "core_info").exists()) {
                return;
            }
            if (f2315c == null || (a = C4678o.m2633a().mo52353a(f2315c)) <= 0) {
                TbsLog.m2975i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int h = m2432h(context);
                int i = C4678o.m2633a().mo52385i(context);
                TbsLog.m2975i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + h);
                TbsLog.m2975i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + i);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= h && coreShareDecoupleCoreVersion >= i && coreShareDecoupleCoreVersion > 0) {
                        f2316d = C4678o.m2633a().mo52372c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        f2318f = str;
                        f2317e = coreShareDecoupleCoreVersion;
                        TbsLog.m2975i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + f2317e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int d = C4726b.m3009d(context);
                            TbsLog.m2975i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(f2317e), f2318f, f2316d, Integer.toString(d));
                            return;
                        }
                        f2317e = 0;
                        f2316d = null;
                        f2318f = null;
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= h && sharedTbsCoreVersion >= i && sharedTbsCoreVersion > 0) {
                        f2316d = C4678o.m2633a().mo52364b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        f2318f = str2;
                        f2317e = sharedTbsCoreVersion;
                        TbsLog.m2975i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + f2317e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(f2317e), f2318f, f2316d, Integer.toString(C4726b.m3009d(context)));
                            return;
                        }
                        f2317e = 0;
                        f2316d = null;
                        f2318f = null;
                    }
                }
                if (TbsPVConfig.getInstance(f2313a).isDisableHostBackupCore()) {
                    return;
                }
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    for (String str3 : coreProviderAppList) {
                        int backupCoreVersion = getBackupCoreVersion(context, str3);
                        if (backupCoreVersion < h || backupCoreVersion < i || backupCoreVersion <= 0) {
                            int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str3);
                            if (backupDecoupleCoreVersion >= h && backupDecoupleCoreVersion >= i && backupDecoupleCoreVersion > 0) {
                                TbsLog.m2975i("TbsShareManager", "find host backup core to unzip forceload decouple coreVersion is " + backupDecoupleCoreVersion + " packageName is " + str3);
                                C4678o.m2633a().mo52358a(context, getBackupCoreFile(context, str3), backupDecoupleCoreVersion);
                                TbsLog.m2975i("TbsShareManager", "find host backup decouple core to unzip forceload after unzip ");
                                return;
                            }
                        } else {
                            TbsLog.m2975i("TbsShareManager", "find host backup core to unzip forceload coreVersion is " + backupCoreVersion + " packageName is " + str3);
                            C4678o.m2633a().mo52358a(context, getBackupCoreFile(context, str3), backupCoreVersion);
                            TbsLog.m2975i("TbsShareManager", "find host backup core to unzip forceload after unzip ");
                            return;
                        }
                    }
                    return;
                }
                TbsLog.m2975i("TbsShareManager", "in mainthread so do not find host backup core to install ");
                return;
            }
            f2316d = f2315c;
            f2318f = "AppDefined";
            f2317e = a;
            TbsLog.m2975i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + f2317e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
            writeProperties(context, Integer.toString(f2317e), f2318f, f2316d, Integer.toString(1));
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    static String m2431g(Context context) {
        try {
            m2438n(context);
            if (f2316d != null) {
                if (!TextUtils.isEmpty(f2316d)) {
                    return f2316d + File.separator + "res.apk";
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
            File file = new File(new File(FileUtil.m2935a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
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
            File file = new File(new File(FileUtil.m2935a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
            if (file.exists()) {
                return C4725a.m2994b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static File getBackupDecoupleCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m2935a(getPackageContext(context, str, true), 4)), TbsDownloader.getBackupFileName(true));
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
            File file = new File(new File(FileUtil.m2935a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                return C4725a.m2994b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static boolean getCoreDisabled() {
        return f2319g;
    }

    public static boolean getCoreFormOwn() {
        return f2323k;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, "com.tencent.qqlite"};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return C4678o.m2633a().mo52384h(packageContext);
        }
        return 0;
    }

    public static String getHostCorePathAppDefined() {
        return f2315c;
    }

    public static long getHostCoreVersions(Context context) {
        long sharedTbsCoreVersion;
        long sharedTbsCoreVersion2;
        long j;
        String[] coreProviderAppList = getCoreProviderAppList();
        long j2 = 0;
        for (String str : coreProviderAppList) {
            if (str.equalsIgnoreCase(TbsConfig.APP_WX)) {
                sharedTbsCoreVersion2 = (long) getSharedTbsCoreVersion(context, str);
                j = 10000000000L;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QQ)) {
                sharedTbsCoreVersion2 = (long) getSharedTbsCoreVersion(context, str);
                j = 100000;
            } else if (str.equalsIgnoreCase(TbsConfig.APP_QZONE)) {
                sharedTbsCoreVersion = (long) getSharedTbsCoreVersion(context, str);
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
                    TbsLog.m2975i("TbsShareManager", "gray no core app,skip get context");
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
            return C4678o.m2633a().mo52385i(packageContext);
        }
        return 0;
    }

    public static File getTbsShareFile(Context context, String str) {
        File r = C4678o.m2633a().mo52394r(context);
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

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0080 A[SYNTHETIC, Splitter:B:36:0x0080] */
    /* renamed from: h */
    static synchronized int m2432h(Context context) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        synchronized (TbsShareManager.class) {
            TbsLog.m2975i("TbsShareManager", "readCoreVersionFromConfig #1");
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsLog.m2975i("TbsShareManager", "readCoreVersionFromConfig #2");
                    return 0;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_version", "");
                    if (!"".equals(property)) {
                        TbsLog.m2975i("TbsShareManager", "readCoreVersionFromConfig #3");
                        int max = Math.max(Integer.parseInt(property), 0);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return max;
                    }
                    TbsLog.m2975i("TbsShareManager", "readCoreVersionFromConfig #4");
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        TbsLog.m2975i("TbsShareManager", "readCoreVersionFromConfig #5");
                        return -2;
                    } finally {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
                th.printStackTrace();
                TbsLog.m2975i("TbsShareManager", "readCoreVersionFromConfig #5");
                return -2;
            }
        }
    }

    /* renamed from: i */
    static boolean m2433i(Context context) {
        try {
            if (f2317e == 0) {
                findCoreForThirdPartyApp(context);
            }
            if (f2317e == 0) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_NO_SHARE_X5CORE, null, new Object[0]);
                return false;
            }
            if (f2315c == null) {
                if (f2317e != 0 && getSharedTbsCoreVersion(context, f2318f) == f2317e) {
                    return true;
                }
            } else if (f2317e != 0 && C4678o.m2633a().mo52353a(f2315c) == f2317e) {
                return true;
            }
            if (m2436l(context)) {
                return true;
            }
            TbsCoreLoadStat instance = TbsCoreLoadStat.getInstance();
            instance.mo51751a(context, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable("mAvailableCoreVersion=" + f2317e + "; mSrcPackageName=" + f2318f + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, f2318f) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
            f2316d = null;
            f2317e = 0;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_CONFLICT_X5CORE, null, new Object[0]);
            QbSdk.m2321a(context, "TbsShareManager::isShareTbsCoreAvailableInner forceSysWebViewInner!");
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_UNAVAIL_X5CORE, null, new Object[0]);
            return false;
        }
    }

    public static boolean isThirdPartyApp(Context context) {
        try {
            if (f2313a != null && f2313a.equals(context.getApplicationContext())) {
                return f2314b;
            }
            f2313a = context.getApplicationContext();
            String packageName = f2313a.getPackageName();
            for (String str : getCoreProviderAppList()) {
                if (packageName.equals(str)) {
                    f2314b = false;
                    return false;
                }
            }
            f2314b = true;
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: j */
    static boolean m2434j(Context context) {
        return m2424b(context, true);
    }

    /* renamed from: k */
    private static boolean m2435k(Context context) {
        String str = f2318f;
        if (str == null) {
            return false;
        }
        return f2317e == getSharedTbsCoreVersion(context, str) || f2317e == getCoreShareDecoupleCoreVersion(context, f2318f);
    }

    /* renamed from: l */
    private static boolean m2436l(Context context) {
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
                int i2 = f2317e;
                if (i2 > 0 && i2 == getSharedTbsCoreVersion(context, str)) {
                    Context packageContext = getPackageContext(context, str, true);
                    if (C4678o.m2633a().mo52381f(context)) {
                        c = C4678o.m2633a().mo52364b(context, packageContext);
                        break;
                    }
                }
                i++;
            } else {
                int length2 = coreProviderAppList.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    str = coreProviderAppList[i3];
                    int i4 = f2317e;
                    if (i4 > 0 && i4 == getCoreShareDecoupleCoreVersion(context, str)) {
                        Context packageContext2 = getPackageContext(context, str, true);
                        if (C4678o.m2633a().mo52381f(context)) {
                            c = C4678o.m2633a().mo52372c(context, packageContext2);
                        }
                    }
                }
                return false;
            }
        }
        f2316d = c.getAbsolutePath();
        f2318f = str;
        return true;
    }

    /* renamed from: m */
    private static boolean m2437m(Context context) {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x00fa A[SYNTHETIC, Splitter:B:49:0x00fa] */
    /* renamed from: n */
    private static void m2438n(Context context) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        if (!f2324l) {
            synchronized (TbsShareManager.class) {
                if (!f2324l) {
                    try {
                        File tbsShareFile = getTbsShareFile(context, "core_info");
                        if (tbsShareFile != null) {
                            bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                            try {
                                Properties properties = new Properties();
                                properties.load(bufferedInputStream);
                                String property = properties.getProperty("core_version", "");
                                if (!"".equals(property)) {
                                    f2317e = Math.max(Integer.parseInt(property), 0);
                                    TbsLog.m2975i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + f2317e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                                }
                                String property2 = properties.getProperty("core_packagename", "");
                                if (!"".equals(property2)) {
                                    f2318f = property2;
                                }
                                if (!(f2318f == null || f2313a == null)) {
                                    if (f2318f.equals(f2313a.getPackageName())) {
                                        f2323k = true;
                                    } else {
                                        f2323k = false;
                                    }
                                }
                                String property3 = properties.getProperty("core_path", "");
                                if (!"".equals(property3)) {
                                    f2316d = property3;
                                }
                                String property4 = properties.getProperty("app_version", "");
                                if (!"".equals(property4)) {
                                    f2322j = property4;
                                }
                                f2319g = Boolean.parseBoolean(properties.getProperty("core_disabled", "false"));
                                f2324l = true;
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e) {
                                    e = e;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    th.printStackTrace();
                                } finally {
                                    if (bufferedInputStream != null) {
                                        try {
                                            bufferedInputStream.close();
                                        } catch (Exception e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream = null;
                        th.printStackTrace();
                    }
                }
            }
        }
    }

    public static void setHostCorePathAppDefined(String str) {
        f2315c = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01e9, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x020f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01eb, code lost:
        com.tencent.smtt.utils.TbsLog.m2975i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
        com.tencent.smtt.sdk.C4676m.m2608a(com.tencent.smtt.sdk.TbsShareManager.f2313a).mo52339a("remove_old_core", 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x020f, code lost:
        writeProperties(r12, java.lang.Integer.toString(r13), r6, r8, java.lang.Integer.toString(r9));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:?, code lost:
        r6 = getTbsShareFile(r12, "core_info");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0223, code lost:
        if (com.tencent.smtt.sdk.TbsShareManager.f2321i != false) goto L_0x0303;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0225, code lost:
        if (r6 == null) goto L_0x0303;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0227, code lost:
        r7 = new com.tencent.smtt.sdk.TbsLinuxToolsJni(com.tencent.smtt.sdk.TbsShareManager.f2313a);
        r7.mo51791a(r6.getAbsolutePath(), "644");
        r7.mo51791a(com.tencent.smtt.sdk.C4678o.m2633a().mo52394r(r12).getAbsolutePath(), "755");
        com.tencent.smtt.sdk.TbsShareManager.f2321i = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x024e, code lost:
        r6 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0286, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x02b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0288, code lost:
        com.tencent.smtt.utils.TbsLog.m2975i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:?, code lost:
        com.tencent.smtt.utils.FileUtil.m2954b(com.tencent.smtt.sdk.C4678o.m2633a().mo52393q(r12));
        com.tencent.smtt.utils.TbsLog.m2975i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x02b5, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02b6, code lost:
        r7.printStackTrace();
     */
    public static synchronized void writeCoreInfoForThirdPartyApp(Context context, int i, boolean z) {
        String str;
        String absolutePath;
        int d;
        synchronized (TbsShareManager.class) {
            TbsLog.m2975i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersion is " + i);
            if (i == 0) {
                m2437m(context);
                TbsDownloadConfig.getInstance(f2313a).setDownloadInterruptCode(-401);
                return;
            }
            int h = m2432h(context);
            TbsLog.m2975i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromConfig is " + h);
            if (h < 0) {
                TbsDownloadConfig.getInstance(f2313a).setDownloadInterruptCode(-402);
                return;
            } else if (i == h) {
                if (m2427d(context) == 0 && !z) {
                    m2421a(context, i);
                }
                m2426c(context, z);
                TbsDownloadConfig.getInstance(f2313a).setDownloadInterruptCode(-403);
                return;
            } else if (i < h) {
                m2437m(context);
                TbsDownloadConfig.getInstance(f2313a).setDownloadInterruptCode(-404);
                return;
            } else {
                int i2 = C4678o.m2633a().mo52385i(context);
                TbsLog.m2975i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromCoreShare is " + i2);
                if (i < i2) {
                    m2437m(context);
                    TbsDownloadConfig.getInstance(f2313a).setDownloadInterruptCode(-404);
                    return;
                }
                String[] d2 = m2428d(context, z);
                boolean z2 = true;
                if (f2315c != null) {
                    if (i == C4678o.m2633a().mo52353a(f2315c)) {
                        writeProperties(context, Integer.toString(i), "AppDefined", f2315c, Integer.toString(1));
                        try {
                            File tbsShareFile = getTbsShareFile(context, "core_info");
                            if (!f2321i && tbsShareFile != null) {
                                TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(f2313a);
                                tbsLinuxToolsJni.mo51791a(tbsShareFile.getAbsolutePath(), "644");
                                tbsLinuxToolsJni.mo51791a(C4678o.m2633a().mo52394r(context).getAbsolutePath(), "755");
                                f2321i = true;
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        return;
                    } else if (i > C4678o.m2633a().mo52353a(f2315c)) {
                        for (String str2 : d2) {
                            if (i == getSharedTbsCoreVersion(context, str2)) {
                                Context packageContext = getPackageContext(context, str2, true);
                                String absolutePath2 = C4678o.m2633a().mo52393q(packageContext).getAbsolutePath();
                                C4726b.m3009d(context);
                                if (C4678o.m2633a().mo52381f(packageContext)) {
                                    try {
                                        FileUtil.m2945a(new File(absolutePath2), new File(f2315c), new FileFilter() {
                                            /* class com.tencent.smtt.sdk.TbsShareManager.C46281 */

                                            public boolean accept(File file) {
                                                return !file.getName().endsWith(".dex");
                                            }
                                        });
                                        writeProperties(context, Integer.toString(i), "AppDefined", f2315c, Integer.toString(1));
                                        File tbsShareFile2 = getTbsShareFile(context, "core_info");
                                        if (!f2321i && tbsShareFile2 != null) {
                                            TbsLinuxToolsJni tbsLinuxToolsJni2 = new TbsLinuxToolsJni(f2313a);
                                            tbsLinuxToolsJni2.mo51791a(tbsShareFile2.getAbsolutePath(), "644");
                                            tbsLinuxToolsJni2.mo51791a(C4678o.m2633a().mo52394r(context).getAbsolutePath(), "755");
                                            f2321i = true;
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
                int length = d2.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z2 = false;
                        break;
                    }
                    str = d2[i3];
                    try {
                        if (i == getSharedTbsCoreVersion(context, str)) {
                            Context packageContext2 = getPackageContext(context, str, true);
                            if (packageContext2 != null) {
                                String absolutePath3 = C4678o.m2633a().mo52393q(packageContext2).getAbsolutePath();
                                int d3 = C4726b.m3009d(context);
                                if (C4678o.m2633a().mo52381f(packageContext2)) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            if (i == getCoreShareDecoupleCoreVersion(context, str)) {
                                Context packageContext3 = getPackageContext(context, str, true);
                                absolutePath = C4678o.m2633a().mo52392p(packageContext3).getAbsolutePath();
                                d = C4726b.m3009d(context);
                                if (C4678o.m2633a().mo52381f(packageContext3)) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                            i3++;
                        }
                    } catch (Exception e) {
                        TbsLog.m2977i(e);
                    }
                }
                if (!z2 && !z) {
                    m2421a(context, i);
                }
            }
        }
        writeProperties(context, Integer.toString(i), str, absolutePath, Integer.toString(d));
        try {
            File tbsShareFile3 = getTbsShareFile(context, "core_info");
            if (!f2321i && tbsShareFile3 != null) {
                TbsLinuxToolsJni tbsLinuxToolsJni3 = new TbsLinuxToolsJni(f2313a);
                tbsLinuxToolsJni3.mo51791a(tbsShareFile3.getAbsolutePath(), "644");
                tbsLinuxToolsJni3.mo51791a(C4678o.m2633a().mo52394r(context).getAbsolutePath(), "755");
                f2321i = true;
            }
        } catch (Throwable th3) {
            th = th3;
            th.printStackTrace();
            m2421a(context, i);
        }
        m2421a(context, i);
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00da A[SYNTHETIC, Splitter:B:35:0x00da] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    public static void writeProperties(Context context, String str, String str2, String str3, String str4) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        Properties properties;
        int i;
        BufferedOutputStream bufferedOutputStream;
        TbsLog.m2975i("TbsShareManager", "writeProperties coreVersion is " + str + " corePackageName is " + str2 + " corePath is " + str3);
        StringBuilder sb = new StringBuilder();
        sb.append("writeProperties -- stack: ");
        sb.append(Log.getStackTraceString(new Throwable("#")));
        TbsLog.m2975i("TbsShareManager", sb.toString());
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            File tbsShareFile = getTbsShareFile(context, "core_info");
            if (tbsShareFile == null) {
                TbsDownloadConfig.getInstance(f2313a).setDownloadInterruptCode(-405);
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
            try {
                properties = new Properties();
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
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream2 != null) {
                        bufferedOutputStream2.close();
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream2 != null) {
                        try {
                            bufferedOutputStream2.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
            try {
                properties.store(bufferedOutputStream, (String) null);
                f2324l = false;
                TbsDownloadConfig.getInstance(f2313a).setDownloadInterruptCode(-406);
                try {
                    bufferedInputStream.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                try {
                    bufferedOutputStream.close();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            } catch (Throwable th4) {
                bufferedOutputStream2 = bufferedOutputStream;
                th = th4;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                }
                if (bufferedOutputStream2 != null) {
                }
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            th.printStackTrace();
            if (bufferedInputStream != null) {
            }
            if (bufferedOutputStream2 != null) {
            }
        }
    }
}

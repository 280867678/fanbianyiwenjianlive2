package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.hotfix.p082tk.shareutil.ShareConstants;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.C8626a;
import com.tencent.smtt.utils.C8627b;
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

/* loaded from: classes9.dex */
public class TbsShareManager {

    /* renamed from: a */
    private static Context f3563a = null;

    /* renamed from: b */
    private static boolean f3564b = false;

    /* renamed from: c */
    private static String f3565c = null;

    /* renamed from: d */
    private static String f3566d = null;

    /* renamed from: e */
    private static int f3567e = 0;

    /* renamed from: f */
    private static String f3568f = null;

    /* renamed from: g */
    private static boolean f3569g = false;

    /* renamed from: h */
    private static boolean f3570h = false;

    /* renamed from: i */
    private static boolean f3571i = false;

    /* renamed from: j */
    private static String f3572j = null;

    /* renamed from: k */
    private static boolean f3573k = false;

    /* renamed from: l */
    private static boolean f3574l = false;
    public static boolean mHasQueryed = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m942a(Context context, boolean z) {
        m940b(context, z);
        return f3567e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m946a() {
        return f3566d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m945a(Context context) {
        TbsLog.m394i("TbsShareManager", "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            m943a(context, tbsLinuxToolsJni, C8579o.m732a().m668q(context));
            File r = C8579o.m732a().m667r(context);
            TbsLog.m394i("TbsShareManager", "shareTbsCore tbsShareDir is " + r.getAbsolutePath());
            tbsLinuxToolsJni.m988a(r.getAbsolutePath(), "755");
        } catch (Throwable th) {
            TbsLog.m394i("TbsShareManager", "shareTbsCore tbsShareDir error is " + th.getMessage() + " ## " + th.getCause());
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private static void m944a(Context context, int i) {
        File backupDecoupleCoreFile;
        StringBuilder sb;
        String str;
        if (!TbsPVConfig.getInstance(f3563a).isDisableHostBackupCore() && C8579o.m732a().m665t(context)) {
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
            TbsLog.m394i("TbsShareManager", "find host backup core to unzip #1" + Log.getStackTraceString(new Throwable()));
            for (String str2 : strArr) {
                if (i == getBackupCoreVersion(context, str2)) {
                    if (C8579o.m732a().m686f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupCoreFile(context, str2);
                        if (C8626a.m380a(context, backupDecoupleCoreFile, 0L, i)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip normal coreVersion is ";
                            sb.append(str);
                            sb.append(i);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.m394i("TbsShareManager", sb.toString());
                            C8579o.m732a().m705b(context, backupDecoupleCoreFile, i);
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i == getBackupDecoupleCoreVersion(context, str2) && C8579o.m732a().m686f(getPackageContext(context, str2, false))) {
                        backupDecoupleCoreFile = getBackupDecoupleCoreFile(context, str2);
                        if (C8626a.m380a(context, backupDecoupleCoreFile, 0L, i)) {
                            sb = new StringBuilder();
                            str = "find host backup core to unzip decouple coreVersion is ";
                            sb.append(str);
                            sb.append(i);
                            sb.append(" packageName is ");
                            sb.append(str2);
                            TbsLog.m394i("TbsShareManager", sb.toString());
                            C8579o.m732a().m705b(context, backupDecoupleCoreFile, i);
                            break;
                        }
                    }
                }
            }
            C8579o.m732a().m711b();
        }
    }

    /* renamed from: a */
    private static void m943a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        File[] listFiles;
        TbsLog.m394i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.m394i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.m988a(file.getAbsolutePath(), "755");
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    int indexOf = file2.getAbsolutePath().indexOf(".so");
                    String absolutePath = file2.getAbsolutePath();
                    if (indexOf > 0) {
                        tbsLinuxToolsJni.m988a(absolutePath, "755");
                    } else {
                        tbsLinuxToolsJni.m988a(absolutePath, "644");
                    }
                } else if (file2.isDirectory()) {
                    m943a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.m395e("TbsShareManager", "unknown file type.", true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m941b(Context context) {
        try {
            m943a(context, new TbsLinuxToolsJni(context), C8579o.m732a().m669p(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    static boolean m940b(Context context, boolean z) {
        if (m931i(context)) {
            return true;
        }
        if (!z) {
            return false;
        }
        QbSdk.m1038a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static String m939c(Context context) {
        m930j(context);
        return f3566d;
    }

    /* renamed from: c */
    private static void m938c(Context context, boolean z) {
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
                            String absolutePath = C8579o.m732a().m668q(context).getAbsolutePath();
                            String packageName = context.getApplicationContext().getPackageName();
                            int d = C8627b.m359d(context);
                            properties.setProperty("core_packagename", packageName);
                            properties.setProperty("core_path", absolutePath);
                            properties.setProperty(AopConstants.APP_VERSION, String.valueOf(d));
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m937d(Context context) {
        return m942a(context, true);
    }

    /* renamed from: d */
    private static String[] m936d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        return z ? new String[]{context.getApplicationContext().getPackageName()} : getCoreProviderAppList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static Context m935e(Context context) {
        m930j(context);
        String str = f3568f;
        Context context2 = null;
        if (str != null) {
            Context packageContext = getPackageContext(context, str, true);
            if (C8579o.m732a().m686f(packageContext)) {
                context2 = packageContext;
            }
        }
        return f3565c != null ? f3563a : context2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static synchronized String m934f(Context context) {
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
        m926n(context);
        TbsLog.m394i("TbsShareManager", "core_info mAvailableCoreVersion is " + f3567e + " mAvailableCorePath is " + f3566d + " mSrcPackageName is " + f3568f);
        if (f3568f == null) {
            TbsLog.m396e("TbsShareManager", "mSrcPackageName is null !!!");
        }
        String str2 = f3568f;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!m929k(context) && !m928l(context)) {
                f3567e = 0;
                f3566d = null;
                f3568f = null;
                str = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
                TbsLog.m394i("TbsShareManager", str);
            }
        } else if (f3567e != C8579o.m732a().m713a(f3565c)) {
            f3567e = 0;
            f3566d = null;
            f3568f = null;
            str = "check AppDefined core is error src is " + f3567e + " dest is " + C8579o.m732a().m713a(f3565c);
            TbsLog.m394i("TbsShareManager", str);
        }
        if (f3567e > 0) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if ((!("com.tencent.android.qqdownloader".equals(applicationInfo.packageName) || "com.jd.jrapp".equals(applicationInfo.packageName)) ? QbSdk.m1042a(context, f3567e) : false) || f3569g) {
                f3567e = 0;
                f3566d = null;
                f3568f = null;
                TbsLog.m394i("TbsShareManager", "core_info error QbSdk.isX5Disabled ");
            }
        }
        return f3567e;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) {
        int sharedTbsCoreVersion;
        if (context == null || C8579o.m732a().m718a(context, (File[]) null) || (sharedTbsCoreVersion = getSharedTbsCoreVersion(context, TbsConfig.APP_DEMO)) <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), TbsConfig.APP_DEMO, C8579o.m732a().m668q(getPackageContext(context, TbsConfig.APP_DEMO, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(Context context, boolean z) {
        File r;
        int a;
        try {
            if (!QbSdk.isNeedInitX5FirstTime() || !isThirdPartyApp(context) || QbSdk.getOnlyDownload() || (r = C8579o.m732a().m667r(context)) == null) {
                return;
            }
            if (z && new File(r, "core_info").exists()) {
                return;
            }
            if (f3565c == null || (a = C8579o.m732a().m713a(f3565c)) <= 0) {
                TbsLog.m394i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int h = m932h(context);
                int i = C8579o.m732a().m678i(context);
                TbsLog.m394i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + h);
                TbsLog.m394i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + i);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= h && coreShareDecoupleCoreVersion >= i && coreShareDecoupleCoreVersion > 0) {
                        f3566d = C8579o.m732a().m699c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        f3568f = str;
                        f3567e = coreShareDecoupleCoreVersion;
                        TbsLog.m394i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + f3567e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int d = C8627b.m359d(context);
                            TbsLog.m394i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(f3567e), f3568f, f3566d, Integer.toString(d));
                            return;
                        }
                        f3567e = 0;
                        f3566d = null;
                        f3568f = null;
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= h && sharedTbsCoreVersion >= i && sharedTbsCoreVersion > 0) {
                        f3566d = C8579o.m732a().m708b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        f3568f = str2;
                        f3567e = sharedTbsCoreVersion;
                        TbsLog.m394i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + f3567e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(f3567e), f3568f, f3566d, Integer.toString(C8627b.m359d(context)));
                            return;
                        }
                        f3567e = 0;
                        f3566d = null;
                        f3568f = null;
                    }
                }
                if (TbsPVConfig.getInstance(f3563a).isDisableHostBackupCore()) {
                    return;
                }
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    for (String str3 : coreProviderAppList) {
                        int backupCoreVersion = getBackupCoreVersion(context, str3);
                        if (backupCoreVersion < h || backupCoreVersion < i || backupCoreVersion <= 0) {
                            int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str3);
                            if (backupDecoupleCoreVersion >= h && backupDecoupleCoreVersion >= i && backupDecoupleCoreVersion > 0) {
                                TbsLog.m394i("TbsShareManager", "find host backup core to unzip forceload decouple coreVersion is " + backupDecoupleCoreVersion + " packageName is " + str3);
                                C8579o.m732a().m723a(context, getBackupCoreFile(context, str3), backupDecoupleCoreVersion);
                                TbsLog.m394i("TbsShareManager", "find host backup decouple core to unzip forceload after unzip ");
                                return;
                            }
                        } else {
                            TbsLog.m394i("TbsShareManager", "find host backup core to unzip forceload coreVersion is " + backupCoreVersion + " packageName is " + str3);
                            C8579o.m732a().m723a(context, getBackupCoreFile(context, str3), backupCoreVersion);
                            TbsLog.m394i("TbsShareManager", "find host backup core to unzip forceload after unzip ");
                            return;
                        }
                    }
                    return;
                }
                TbsLog.m394i("TbsShareManager", "in mainthread so do not find host backup core to install ");
                return;
            }
            f3566d = f3565c;
            f3568f = "AppDefined";
            f3567e = a;
            TbsLog.m394i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + f3567e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
            writeProperties(context, Integer.toString(f3567e), f3568f, f3566d, Integer.toString(1));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static String m933g(Context context) {
        try {
            m926n(context);
            if (f3566d != null && !TextUtils.isEmpty(f3566d)) {
                return f3566d + File.separator + "res.apk";
            }
            return null;
        } catch (Throwable th) {
            Log.e("", "getTbsResourcesPath exception: " + Log.getStackTraceString(th));
            return null;
        }
    }

    public static File getBackupCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m434a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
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
            File file = new File(new File(FileUtil.m434a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(false));
            if (file.exists()) {
                return C8626a.m375b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static File getBackupDecoupleCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m434a(getPackageContext(context, str, true), 4)), TbsDownloader.getBackupFileName(true));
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
            File file = new File(new File(FileUtil.m434a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                return C8626a.m375b(file);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static boolean getCoreDisabled() {
        return f3569g;
    }

    public static boolean getCoreFormOwn() {
        return f3573k;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, "com.tencent.qqlite"};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return C8579o.m732a().m680h(packageContext);
        }
        return 0;
    }

    public static String getHostCorePathAppDefined() {
        return f3565c;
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
                    TbsLog.m394i("TbsShareManager", "gray no core app,skip get context");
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
            return C8579o.m732a().m678i(packageContext);
        }
        return 0;
    }

    public static File getTbsShareFile(Context context, String str) {
        File r = C8579o.m732a().m667r(context);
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
    static synchronized int m932h(Context context) {
        Throwable th;
        synchronized (TbsShareManager.class) {
            TbsLog.m394i("TbsShareManager", "readCoreVersionFromConfig #1");
            BufferedInputStream bufferedInputStream = null;
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsLog.m394i("TbsShareManager", "readCoreVersionFromConfig #2");
                    return 0;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_version", "");
                    if (!"".equals(property)) {
                        TbsLog.m394i("TbsShareManager", "readCoreVersionFromConfig #3");
                        int max = Math.max(Integer.parseInt(property), 0);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return max;
                    }
                    TbsLog.m394i("TbsShareManager", "readCoreVersionFromConfig #4");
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
                    TbsLog.m394i("TbsShareManager", "readCoreVersionFromConfig #5");
                    return -2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static boolean m931i(Context context) {
        try {
            if (f3567e == 0) {
                findCoreForThirdPartyApp(context);
            }
            if (f3567e == 0) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_NO_SHARE_X5CORE, null, new Object[0]);
                return false;
            }
            if (f3565c == null) {
                if (f3567e != 0 && getSharedTbsCoreVersion(context, f3568f) == f3567e) {
                    return true;
                }
            } else if (f3567e != 0 && C8579o.m732a().m713a(f3565c) == f3567e) {
                return true;
            }
            if (m928l(context)) {
                return true;
            }
            TbsCoreLoadStat instance = TbsCoreLoadStat.getInstance();
            instance.m1017a(context, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable("mAvailableCoreVersion=" + f3567e + "; mSrcPackageName=" + f3568f + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, f3568f) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
            f3566d = null;
            f3567e = 0;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_CONFLICT_X5CORE, null, new Object[0]);
            QbSdk.m1038a(context, "TbsShareManager::isShareTbsCoreAvailableInner forceSysWebViewInner!");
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
        if (f3563a != null && f3563a.equals(context.getApplicationContext())) {
            return f3564b;
        }
        f3563a = context.getApplicationContext();
        String packageName = f3563a.getPackageName();
        for (String str : getCoreProviderAppList()) {
            if (packageName.equals(str)) {
                f3564b = false;
                return false;
            }
        }
        f3564b = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static boolean m930j(Context context) {
        return m940b(context, true);
    }

    /* renamed from: k */
    private static boolean m929k(Context context) {
        String str = f3568f;
        if (str == null) {
            return false;
        }
        return f3567e == getSharedTbsCoreVersion(context, str) || f3567e == getCoreShareDecoupleCoreVersion(context, f3568f);
    }

    /* renamed from: l */
    private static boolean m928l(Context context) {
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
                int i2 = f3567e;
                if (i2 > 0 && i2 == getSharedTbsCoreVersion(context, str)) {
                    Context packageContext = getPackageContext(context, str, true);
                    if (C8579o.m732a().m686f(context)) {
                        c = C8579o.m732a().m708b(context, packageContext);
                        break;
                    }
                }
                i++;
            } else {
                int length2 = coreProviderAppList.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    str = coreProviderAppList[i3];
                    int i4 = f3567e;
                    if (i4 > 0 && i4 == getCoreShareDecoupleCoreVersion(context, str)) {
                        Context packageContext2 = getPackageContext(context, str, true);
                        if (C8579o.m732a().m686f(context)) {
                            c = C8579o.m732a().m699c(context, packageContext2);
                        }
                    }
                }
                return false;
            }
        }
        f3566d = c.getAbsolutePath();
        f3568f = str;
        return true;
    }

    /* renamed from: m */
    private static boolean m927m(Context context) {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    /* renamed from: n */
    private static void m926n(Context context) {
        Throwable th;
        File tbsShareFile;
        if (!f3574l) {
            synchronized (TbsShareManager.class) {
                if (!f3574l) {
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
                                f3567e = Math.max(Integer.parseInt(property), 0);
                                TbsLog.m394i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + f3567e + ConstantUtils.PLACEHOLDER_STR_ONE + Log.getStackTraceString(new Throwable("#")));
                            }
                            String property2 = properties.getProperty("core_packagename", "");
                            if (!"".equals(property2)) {
                                f3568f = property2;
                            }
                            if (!(f3568f == null || f3563a == null)) {
                                if (f3568f.equals(f3563a.getPackageName())) {
                                    f3573k = true;
                                } else {
                                    f3573k = false;
                                }
                            }
                            String property3 = properties.getProperty("core_path", "");
                            if (!"".equals(property3)) {
                                f3566d = property3;
                            }
                            String property4 = properties.getProperty(AopConstants.APP_VERSION, "");
                            if (!"".equals(property4)) {
                                f3572j = property4;
                            }
                            f3569g = Boolean.parseBoolean(properties.getProperty("core_disabled", "false"));
                            f3574l = true;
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
        f3565c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x01db, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x01fe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01dd, code lost:
        com.tencent.smtt.utils.TbsLog.m394i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
        com.tencent.smtt.sdk.C8577m.m754a(com.tencent.smtt.sdk.TbsShareManager.f3563a).m752a("remove_old_core", 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01fe, code lost:
        writeProperties(r12, java.lang.Integer.toString(r13), r6, r8, java.lang.Integer.toString(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0209, code lost:
        r6 = getTbsShareFile(r12, "core_info");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0211, code lost:
        if (com.tencent.smtt.sdk.TbsShareManager.f3571i != false) goto L_0x02e8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0213, code lost:
        if (r6 == null) goto L_0x02e8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0215, code lost:
        r7 = new com.tencent.smtt.sdk.TbsLinuxToolsJni(com.tencent.smtt.sdk.TbsShareManager.f3563a);
        r7.m988a(r6.getAbsolutePath(), "644");
        r7.m988a(com.tencent.smtt.sdk.C8579o.m732a().m667r(r12).getAbsolutePath(), "755");
        com.tencent.smtt.sdk.TbsShareManager.f3571i = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x023a, code lost:
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0272, code lost:
        if (r6.equals(r12.getApplicationContext().getPackageName()) != false) goto L_0x02a1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0274, code lost:
        com.tencent.smtt.utils.TbsLog.m394i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0292, code lost:
        com.tencent.smtt.utils.FileUtil.m412b(com.tencent.smtt.sdk.C8579o.m732a().m668q(r12));
        com.tencent.smtt.utils.TbsLog.m394i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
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
            TbsLog.m394i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersion is " + i);
            if (i == 0) {
                m927m(context);
                TbsDownloadConfig.getInstance(f3563a).setDownloadInterruptCode(-401);
                return;
            }
            int h = m932h(context);
            TbsLog.m394i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromConfig is " + h);
            if (h < 0) {
                TbsDownloadConfig.getInstance(f3563a).setDownloadInterruptCode(-402);
                return;
            } else if (i == h) {
                if (m937d(context) == 0 && !z) {
                    m944a(context, i);
                }
                m938c(context, z);
                TbsDownloadConfig.getInstance(f3563a).setDownloadInterruptCode(-403);
                return;
            } else if (i < h) {
                m927m(context);
                TbsDownloadConfig.getInstance(f3563a).setDownloadInterruptCode(-404);
                return;
            } else {
                int i2 = C8579o.m732a().m678i(context);
                TbsLog.m394i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromCoreShare is " + i2);
                if (i < i2) {
                    m927m(context);
                    TbsDownloadConfig.getInstance(f3563a).setDownloadInterruptCode(-404);
                    return;
                }
                String[] d2 = m936d(context, z);
                z2 = true;
                if (f3565c != null) {
                    if (i == C8579o.m732a().m713a(f3565c)) {
                        writeProperties(context, Integer.toString(i), "AppDefined", f3565c, Integer.toString(1));
                        File tbsShareFile = getTbsShareFile(context, "core_info");
                        if (!f3571i && tbsShareFile != null) {
                            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(f3563a);
                            tbsLinuxToolsJni.m988a(tbsShareFile.getAbsolutePath(), "644");
                            tbsLinuxToolsJni.m988a(C8579o.m732a().m667r(context).getAbsolutePath(), "755");
                            f3571i = true;
                        }
                        return;
                    } else if (i > C8579o.m732a().m713a(f3565c)) {
                        for (String str2 : d2) {
                            if (i == getSharedTbsCoreVersion(context, str2)) {
                                Context packageContext = getPackageContext(context, str2, true);
                                String absolutePath2 = C8579o.m732a().m668q(packageContext).getAbsolutePath();
                                C8627b.m359d(context);
                                if (C8579o.m732a().m686f(packageContext)) {
                                    FileUtil.m426a(new File(absolutePath2), new File(f3565c), new FileFilter() { // from class: com.tencent.smtt.sdk.TbsShareManager.1
                                        @Override // java.io.FileFilter
                                        public boolean accept(File file) {
                                            return !file.getName().endsWith(ShareConstants.DEX_SUFFIX);
                                        }
                                    });
                                    writeProperties(context, Integer.toString(i), "AppDefined", f3565c, Integer.toString(1));
                                    File tbsShareFile2 = getTbsShareFile(context, "core_info");
                                    if (!f3571i && tbsShareFile2 != null) {
                                        TbsLinuxToolsJni tbsLinuxToolsJni2 = new TbsLinuxToolsJni(f3563a);
                                        tbsLinuxToolsJni2.m988a(tbsShareFile2.getAbsolutePath(), "644");
                                        tbsLinuxToolsJni2.m988a(C8579o.m732a().m667r(context).getAbsolutePath(), "755");
                                        f3571i = true;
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
                        TbsLog.m392i(e);
                    }
                    if (i == getSharedTbsCoreVersion(context, str)) {
                        Context packageContext2 = getPackageContext(context, str, true);
                        if (packageContext2 != null) {
                            String absolutePath3 = C8579o.m732a().m668q(packageContext2).getAbsolutePath();
                            int d3 = C8627b.m359d(context);
                            if (C8579o.m732a().m686f(packageContext2)) {
                                break;
                            }
                        }
                        i3++;
                    } else {
                        if (i == getCoreShareDecoupleCoreVersion(context, str)) {
                            Context packageContext3 = getPackageContext(context, str, true);
                            absolutePath = C8579o.m732a().m669p(packageContext3).getAbsolutePath();
                            d = C8627b.m359d(context);
                            if (C8579o.m732a().m686f(packageContext3)) {
                                break;
                            }
                        } else {
                            continue;
                        }
                        i3++;
                    }
                }
                if (!z2 && !z) {
                    m944a(context, i);
                }
            }
        }
        writeProperties(context, Integer.toString(i), str, absolutePath, Integer.toString(d));
        try {
            File tbsShareFile3 = getTbsShareFile(context, "core_info");
            if (!f3571i && tbsShareFile3 != null) {
                TbsLinuxToolsJni tbsLinuxToolsJni3 = new TbsLinuxToolsJni(f3563a);
                tbsLinuxToolsJni3.m988a(tbsShareFile3.getAbsolutePath(), "644");
                tbsLinuxToolsJni3.m988a(C8579o.m732a().m667r(context).getAbsolutePath(), "755");
                f3571i = true;
            }
        } catch (Throwable th) {
            th = th;
            th.printStackTrace();
            if (!z2) {
                m944a(context, i);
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
        TbsLog.m394i("TbsShareManager", "writeProperties coreVersion is " + str + " corePackageName is " + str2 + " corePath is " + str3);
        StringBuilder sb = new StringBuilder();
        sb.append("writeProperties -- stack: ");
        sb.append(Log.getStackTraceString(new Throwable("#")));
        TbsLog.m394i("TbsShareManager", sb.toString());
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
            TbsDownloadConfig.getInstance(f3563a).setDownloadInterruptCode(-405);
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
                properties.setProperty(AopConstants.APP_VERSION, str4);
            } else {
                properties.setProperty("core_disabled", String.valueOf(true));
            }
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
            try {
                properties.store(bufferedOutputStream2, (String) null);
                f3574l = false;
                TbsDownloadConfig.getInstance(f3563a).setDownloadInterruptCode(-406);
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

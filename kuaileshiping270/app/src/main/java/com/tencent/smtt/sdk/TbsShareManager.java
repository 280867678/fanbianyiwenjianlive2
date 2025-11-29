package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.C2673a;
import com.tencent.smtt.utils.C2674b;
import com.tencent.smtt.utils.C2717q;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: classes4.dex */
public class TbsShareManager {

    /* renamed from: a */
    public static Context f1532a = null;

    /* renamed from: b */
    public static boolean f1533b = false;

    /* renamed from: c */
    public static String f1534c = null;

    /* renamed from: d */
    public static String f1535d = "";

    /* renamed from: e */
    public static String f1536e;

    /* renamed from: f */
    public static int f1537f;

    /* renamed from: g */
    public static String f1538g;

    /* renamed from: h */
    public static boolean f1539h;

    /* renamed from: i */
    public static boolean f1540i;

    /* renamed from: j */
    public static boolean f1541j;

    /* renamed from: k */
    public static String f1542k;

    /* renamed from: l */
    public static boolean f1543l;

    /* renamed from: m */
    public static boolean f1544m;
    public static boolean mHasQueryed;

    /* renamed from: a */
    public static int m794a(Context context, String str, int i) {
        File file;
        try {
            file = new File(new File(FileUtil.m258a(getPackageContext(context, str, false), i)), TbsDownloader.getBackupFileName(false));
        } catch (Throwable th) {
            TbsLog.m215i("TbsShareManager", "getSDCoreVersion exception,pkg=" + str + Log.getStackTraceString(th));
        }
        if (file.exists() && file.canRead()) {
            return C2673a.m192b(file);
        }
        TbsLog.m215i("TbsShareManager", "getSDCoreVersion,file not exist" + file);
        return 0;
    }

    /* renamed from: a */
    public static int m793a(Context context, boolean z) {
        m791b(context, z);
        return f1537f;
    }

    /* renamed from: a */
    public static String m798a() {
        return f1536e;
    }

    /* renamed from: a */
    public static void m797a(Context context) {
        TbsLog.m215i("TbsShareManager", "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            m795a(context, tbsLinuxToolsJni, C2626p.m563a().m497r(context));
            File s = C2626p.m563a().m496s(context);
            TbsLog.m215i("TbsShareManager", "shareTbsCore tbsShareDir is " + s.getAbsolutePath());
            tbsLinuxToolsJni.m840a(s.getAbsolutePath(), "755");
        } catch (Throwable th) {
            TbsLog.m215i("TbsShareManager", "shareTbsCore tbsShareDir error is " + th.getMessage() + " ## " + th.getCause());
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m796a(Context context, int i) {
        String str;
        int i2;
        File stableCoreFile;
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        if (TbsPVConfig.getInstance(f1532a).isDisableHostBackupCore()) {
            str = "installCoreWithUnzip do nothing #1";
        } else if (C2626p.m563a().m494u(context)) {
            int i3 = 5;
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, context.getPackageName()};
            TbsLog.m215i("TbsShareManager", "find host backup core to unzip #1" + Log.getStackTraceString(new Throwable()));
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    break;
                }
                String str2 = strArr[i4];
                int backupCoreVersion = getBackupCoreVersion(context, str2);
                strArr = strArr;
                String str3 = "";
                if (i == backupCoreVersion) {
                    StringBuilder sb4 = new StringBuilder();
                    i2 = i4;
                    sb4.append("installCoreWithUnzip getBackupCoreVersion ok, packageName is ");
                    sb4.append(str2);
                    sb4.append(" result version is ");
                    sb4.append(backupCoreVersion);
                    TbsLog.m215i("TbsShareManager", sb4.toString());
                    if (C2626p.m563a().m513g(getPackageContext(context, str2, false))) {
                        File backupCoreFile = getBackupCoreFile(context, str2);
                        if (C2673a.m198a(context, backupCoreFile, 0L, i)) {
                            TbsLog.m215i("TbsShareManager", "find host backup core to unzip normal coreVersion is " + i + " packageName is " + str2);
                            try {
                                str3 = str2.substring(str2.length() - 2);
                            } catch (Throwable th) {
                                TbsLog.m215i(TbsDownloader.LOGTAG, "throwable is " + Log.getStackTraceString(th));
                            }
                            C2717q.m48a("7is" + i + str3);
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append("coreVersionIs");
                            sb5.append(i);
                            C2717q.m49a(f1532a, "copy_host_core_v2", sb5.toString());
                            C2626p.m563a().m536b(context, backupCoreFile, i);
                            break;
                        }
                        sb3 = new StringBuilder();
                        sb3.append("find host backup core to unzip,verify apk failed,pkgName=");
                        sb3.append(str2);
                        sb3.append(";apk=");
                        sb3.append(backupCoreFile.getAbsolutePath());
                    } else {
                        sb3 = new StringBuilder();
                        sb3.append("find host backup core to unzip,verify app failed,pkgName=");
                        sb3.append(str2);
                    }
                    TbsLog.m215i("TbsShareManager", sb3.toString());
                } else {
                    i2 = i4;
                    TbsLog.m215i("TbsShareManager", "installCoreWithUnzip getBackupCoreVersion fail, packageName is " + str2 + " result version is " + backupCoreVersion);
                    int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str2);
                    if (i == backupDecoupleCoreVersion) {
                        TbsLog.m215i("TbsShareManager", "installCoreWithUnzip getBackupDecoupleCoreVersion ok, packageName is " + str2 + " result version is " + backupDecoupleCoreVersion);
                        if (C2626p.m563a().m513g(getPackageContext(context, str2, false))) {
                            stableCoreFile = getBackupDecoupleCoreFile(context, str2);
                            if (C2673a.m198a(context, stableCoreFile, 0L, i)) {
                                TbsLog.m215i("TbsShareManager", "find host backup core to unzip decouple coreVersion is " + i + " packageName is " + str2);
                                try {
                                    str3 = str2.substring(str2.length() - 2);
                                } catch (Throwable th2) {
                                    TbsLog.m215i(TbsDownloader.LOGTAG, "throwable is " + Log.getStackTraceString(th2));
                                }
                                C2717q.m48a("7is" + i + str3);
                                sb = new StringBuilder();
                                break;
                            }
                        }
                    } else {
                        TbsLog.m215i("TbsShareManager", "installCoreWithUnzip getBackupDecoupleCoreVersion fail, packageName is " + str2 + " result version is " + backupDecoupleCoreVersion);
                        int stableCoreVersion = getStableCoreVersion(context, str2);
                        if (i == stableCoreVersion) {
                            TbsLog.m215i("TbsShareManager", "installCoreWithUnzip getStableCoreVersion ok, packageName is " + str2 + " result version is " + stableCoreVersion);
                            if (C2626p.m563a().m513g(getPackageContext(context, str2, false))) {
                                stableCoreFile = getStableCoreFile(context, str2);
                                if (C2673a.m198a(context, stableCoreFile, 0L, i)) {
                                    TbsLog.m215i("TbsShareManager", "find host backup core to unzip normal coreVersion is " + i + " packageName is " + str2);
                                    try {
                                        str3 = str2.substring(str2.length() - 2);
                                    } catch (Throwable th3) {
                                        TbsLog.m215i(TbsDownloader.LOGTAG, "throwable is " + Log.getStackTraceString(th3));
                                    }
                                    C2717q.m48a("7is" + i + str3);
                                    sb = new StringBuilder();
                                    break;
                                }
                                sb2 = new StringBuilder();
                                sb2.append("find host backup core to unzip,verify apk failed,pkgName=");
                                sb2.append(str2);
                                sb2.append(";apk=");
                                sb2.append(stableCoreFile.getAbsolutePath());
                            } else {
                                sb2 = new StringBuilder();
                                sb2.append("find host backup core to unzip,verify app failed,pkgName=");
                                sb2.append(str2);
                            }
                            TbsLog.m215i("TbsShareManager", sb2.toString());
                        } else {
                            TbsLog.m215i("TbsShareManager", "installCoreWithUnzip getBackupCoreVersion fail, packageName is " + str2 + " result version is " + stableCoreVersion);
                            i4 = i2 + 1;
                            i3 = 5;
                        }
                    }
                }
                i4 = i2 + 1;
                i3 = 5;
            }
            sb.append("coreVersionIs");
            sb.append(i);
            C2717q.m49a(f1532a, "copy_host_core_v2", sb.toString());
            C2626p.m563a().m536b(context, stableCoreFile, i);
            C2626p.m563a().m542b();
            return;
        } else {
            str = "installCoreWithUnzip do nothing #2";
        }
        TbsLog.m215i("TbsShareManager", str);
    }

    /* renamed from: a */
    public static void m795a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        File[] listFiles;
        TbsLog.m215i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.m215i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.m840a(file.getAbsolutePath(), "755");
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    int indexOf = file2.getAbsolutePath().indexOf(".so");
                    String absolutePath = file2.getAbsolutePath();
                    if (indexOf > 0) {
                        tbsLinuxToolsJni.m840a(absolutePath, "755");
                    } else {
                        tbsLinuxToolsJni.m840a(absolutePath, "644");
                    }
                } else if (file2.isDirectory()) {
                    m795a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.m216e("TbsShareManager", "unknown file type.", true);
                }
            }
        }
    }

    /* renamed from: b */
    public static void m792b(Context context) {
        try {
            m795a(context, new TbsLinuxToolsJni(context), C2626p.m563a().m498q(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    public static boolean m791b(Context context, boolean z) {
        if (m782i(context)) {
            return true;
        }
        if (!z) {
            return false;
        }
        QbSdk.m892a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    /* renamed from: c */
    public static String m790c(Context context) {
        m781j(context);
        return f1536e;
    }

    /* renamed from: c */
    public static void m789c(Context context, boolean z) {
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        File tbsShareFile;
        BufferedInputStream bufferedInputStream = null;
        try {
            tbsShareFile = getTbsShareFile(context, "core_info");
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
        }
        if (tbsShareFile != null) {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(tbsShareFile));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream2);
                properties.setProperty("core_disabled", String.valueOf(false));
                if (z) {
                    String absolutePath = C2626p.m563a().m497r(context).getAbsolutePath();
                    String packageName = context.getApplicationContext().getPackageName();
                    int e = C2674b.m177e(context);
                    properties.setProperty("core_packagename", packageName);
                    properties.setProperty("core_path", absolutePath);
                    properties.setProperty("app_version", String.valueOf(e));
                }
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
                try {
                    properties.store(bufferedOutputStream, (String) null);
                    try {
                        bufferedInputStream2.close();
                    } catch (Exception unused) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        th.printStackTrace();
                    } finally {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedOutputStream = null;
            }
        }
    }

    /* renamed from: d */
    public static int m788d(Context context) {
        return m793a(context, true);
    }

    /* renamed from: d */
    public static String[] m787d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        return z ? new String[]{context.getApplicationContext().getPackageName()} : getCoreProviderAppList();
    }

    /* renamed from: e */
    public static Context m786e(Context context) {
        m781j(context);
        String str = f1538g;
        Context context2 = null;
        if (str != null) {
            Context packageContext = getPackageContext(context, str, true);
            if (C2626p.m563a().m513g(packageContext)) {
                context2 = packageContext;
            }
        }
        return f1534c != null ? f1532a : context2;
    }

    /* renamed from: f */
    public static synchronized String m785f(Context context) {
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
        m777n(context);
        TbsLog.m214i("TbsShareManager", "findCoreForThirdPartyApp", "core_info mAvailableCoreVersion is " + f1537f + " mAvailableCorePath is " + f1536e + " mSrcPackageName is " + f1538g);
        if (f1538g == null) {
            TbsLog.m217e("TbsShareManager", "findCoreForThirdPartyApp", "mSrcPackageName is null !!!");
        }
        String str2 = f1538g;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!m780k(context) && !m779l(context)) {
                f1537f = 0;
                f1536e = null;
                f1538g = null;
                str = "core_info error checkCoreInfo is false and checkCoreInOthers is false ";
                TbsLog.m207w("TbsShareManager", "findCoreForThirdPartyApp", str);
            }
        } else if (f1537f != C2626p.m563a().m544a(f1534c)) {
            f1537f = 0;
            f1536e = null;
            f1538g = null;
            str = "check AppDefined core is error src is " + f1537f + " dest is " + C2626p.m563a().m544a(f1534c);
            TbsLog.m207w("TbsShareManager", "findCoreForThirdPartyApp", str);
        }
        if (f1537f > 0 && f1539h) {
            f1537f = 0;
            f1536e = null;
            f1538g = null;
            TbsLog.m214i("TbsShareManager", "findCoreForThirdPartyApp", "core_info error mCoreDisabled");
        }
        return f1537f;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) {
        int sharedTbsCoreVersion;
        if (context == null || C2626p.m563a().m549a(context, (File[]) null) || (sharedTbsCoreVersion = getSharedTbsCoreVersion(context, TbsConfig.APP_DEMO)) <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), TbsConfig.APP_DEMO, C2626p.m563a().m497r(getPackageContext(context, TbsConfig.APP_DEMO, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(Context context, boolean z) {
        File s;
        int a;
        try {
            if (!QbSdk.isNeedInitX5FirstTime() || !isThirdPartyApp(context) || QbSdk.getOnlyDownload() || (s = C2626p.m563a().m496s(context)) == null) {
                return;
            }
            if (z && new File(s, "core_info").exists()) {
                return;
            }
            if (f1534c == null || (a = C2626p.m563a().m544a(f1534c)) <= 0) {
                TbsLog.m215i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int h = m783h(context);
                int j = C2626p.m563a().m506j(context);
                TbsLog.m215i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + h);
                TbsLog.m215i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + j);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= h && coreShareDecoupleCoreVersion >= j && coreShareDecoupleCoreVersion > 0) {
                        f1536e = C2626p.m563a().m530c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        f1538g = str;
                        f1537f = coreShareDecoupleCoreVersion;
                        TbsLog.m215i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + f1537f + " " + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int e = C2674b.m177e(context);
                            TbsLog.m215i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(f1537f), f1538g, f1536e, Integer.toString(e));
                            return;
                        }
                        f1537f = 0;
                        f1536e = null;
                        f1538g = null;
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= h && sharedTbsCoreVersion >= j && sharedTbsCoreVersion > 0) {
                        f1536e = C2626p.m563a().m539b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        f1538g = str2;
                        f1537f = sharedTbsCoreVersion;
                        TbsLog.m215i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + f1537f + " " + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(f1537f), f1538g, f1536e, Integer.toString(C2674b.m177e(context)));
                            return;
                        }
                        f1537f = 0;
                        f1536e = null;
                        f1538g = null;
                    }
                }
                if (TbsPVConfig.getInstance(f1532a).isDisableHostBackupCore()) {
                    return;
                }
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    for (String str3 : coreProviderAppList) {
                        int backupCoreVersion = getBackupCoreVersion(context, str3);
                        if (backupCoreVersion < h || backupCoreVersion < j || backupCoreVersion <= 0) {
                            int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str3);
                            if (backupDecoupleCoreVersion >= h && backupDecoupleCoreVersion >= j && backupDecoupleCoreVersion > 0) {
                                TbsLog.m215i("TbsShareManager", "find host backup core to unzip forceload decouple coreVersion is " + backupDecoupleCoreVersion + " packageName is " + str3);
                                C2626p.m563a().m554a(context, getBackupCoreFile(context, str3), backupDecoupleCoreVersion);
                                TbsLog.m215i("TbsShareManager", "find host backup decouple core to unzip forceload after unzip ");
                                return;
                            }
                            int stableCoreVersion = getStableCoreVersion(context, str3);
                            if (stableCoreVersion >= h && stableCoreVersion >= j && stableCoreVersion > 0) {
                                TbsLog.m215i("TbsShareManager", "find host stable core to unzip forceload coreVersion is " + stableCoreVersion + " packageName is " + str3);
                                C2626p.m563a().m554a(context, getStableCoreFile(context, str3), stableCoreVersion);
                                TbsLog.m215i("TbsShareManager", "find host stable core to unzip forceload after unzip ");
                                return;
                            }
                        } else {
                            TbsLog.m215i("TbsShareManager", "find host backup core to unzip forceload coreVersion is " + backupCoreVersion + " packageName is " + str3);
                            C2626p.m563a().m554a(context, getBackupCoreFile(context, str3), backupCoreVersion);
                            TbsLog.m215i("TbsShareManager", "find host backup core to unzip forceload after unzip ");
                            return;
                        }
                    }
                    return;
                }
                TbsLog.m215i("TbsShareManager", "in mainthread so do not find host backup core to install ");
                return;
            }
            f1536e = f1534c;
            f1538g = "AppDefined";
            f1537f = a;
            TbsLog.m215i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + f1537f + " " + Log.getStackTraceString(new Throwable("#")));
            writeProperties(context, Integer.toString(f1537f), f1538g, f1536e, Integer.toString(1));
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public static String m784g(Context context) {
        try {
            m777n(context);
            if (f1536e != null && !TextUtils.isEmpty(f1536e)) {
                return f1536e + File.separator + "res.apk";
            }
            return null;
        } catch (Throwable th) {
            String str = "getTbsResourcesPath exception: " + Log.getStackTraceString(th);
            return null;
        }
    }

    public static File getBackupCoreFile(Context context, String str) {
        return getSDCoreFile(context, str, 3);
    }

    public static int getBackupCoreVersion(Context context, String str) {
        return m794a(context, str, 3);
    }

    public static File getBackupDecoupleCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.m258a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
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
            File file = new File(new File(FileUtil.m258a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists() && file.canRead()) {
                return C2673a.m192b(file);
            }
        } catch (Throwable th) {
            TbsLog.m215i("TbsShareManager", "getBackupDecoupleCoreVersion exception,pkg=" + str + Log.getStackTraceString(th));
        }
        return 0;
    }

    public static boolean getCoreDisabled() {
        return f1539h;
    }

    public static boolean getCoreFormOwn() {
        return f1543l;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_QZONE, "com.tencent.qqlite"};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return C2626p.m563a().m508i(packageContext);
        }
        return 0;
    }

    public static String getHostCorePathAppDefined() {
        return f1534c;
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
                if (!context.getPackageName().equals(str) && !TbsConfig.APP_DEMO.equals(str) && (TbsPVConfig.getInstance(context).isEnableNoCoreGray() || Build.VERSION.SDK_INT >= 29)) {
                    TbsLog.m215i("TbsShareManager", "getPackageContext,ctx=" + context + ";pkgName=" + str + ";isShare=" + z);
                    return null;
                }
            } catch (Throwable th) {
                String str2 = "getPackageContext stack is " + Log.getStackTraceString(th);
                return null;
            }
        }
        Context createPackageContext = context.createPackageContext(str, 2);
        String str3 = "getPackageContext context is " + createPackageContext;
        return createPackageContext;
    }

    public static File getSDCoreFile(Context context, String str, int i) {
        try {
            File file = new File(new File(FileUtil.m258a(getPackageContext(context, str, false), i)), TbsDownloader.getBackupFileName(false));
            if (!file.exists()) {
                return null;
            }
            if (file.canRead()) {
                return file;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getSharedTbsCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return C2626p.m563a().m506j(packageContext);
        }
        return 0;
    }

    public static File getStableCoreFile(Context context, String str) {
        return getSDCoreFile(context, str, 4);
    }

    public static int getStableCoreVersion(Context context, String str) {
        return m794a(context, str, 4);
    }

    public static String getStableCoreZeroReason() {
        return f1535d;
    }

    public static File getTbsShareFile(Context context, String str) {
        File s = C2626p.m563a().m496s(context);
        if (s == null) {
            return null;
        }
        File file = new File(s, str);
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

    public static int getTbsStableCoreVersion(Context context, int i) {
        File file;
        try {
            Context packageContext = getPackageContext(context, TbsConfig.APP_WX, false);
            file = new File(packageContext == null ? new File(FileUtil.m255a(context, TbsConfig.APP_WX, 4, true)) : new File(FileUtil.m258a(packageContext, 4)), TbsDownloader.getBackupFileName(false, i));
            TbsLog.m215i(TbsDownloader.LOGTAG, "getTbsStableCoreVersion, coreStable is " + file.getAbsolutePath());
            f1535d = "none";
        } catch (Throwable th) {
            TbsLog.m215i(TbsDownloader.LOGTAG, "getTbsStableCoreVersion stack is " + Log.getStackTraceString(th));
            f1535d = Log.getStackTraceString(th);
        }
        if (!file.exists() || !file.canRead()) {
            TbsLog.m215i(TbsDownloader.LOGTAG, "getTbsStableCoreVersion,core stable not exist" + file);
            f1535d = file.getAbsolutePath() + " exist is " + file.exists() + " canRead is " + file.canRead();
            return 0;
        }
        int b = C2673a.m192b(file);
        return b <= 0 ? C2673a.m199a(context, file) : b;
    }

    /* renamed from: h */
    public static synchronized int m783h(Context context) {
        Throwable th;
        synchronized (TbsShareManager.class) {
            TbsLog.m215i("TbsShareManager", "readCoreVersionFromConfig #1");
            BufferedInputStream bufferedInputStream = null;
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsLog.m215i("TbsShareManager", "readCoreVersionFromConfig #2");
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    String property = properties.getProperty("core_version", "");
                    if (!"".equals(property)) {
                        TbsLog.m215i("TbsShareManager", "readCoreVersionFromConfig #3");
                        int max = Math.max(Integer.parseInt(property), 0);
                        try {
                            bufferedInputStream2.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return max;
                    }
                    TbsLog.m215i("TbsShareManager", "readCoreVersionFromConfig #4");
                    try {
                        bufferedInputStream2.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    TbsLog.m215i("TbsShareManager", "readCoreVersionFromConfig #5");
                    return -2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: i */
    public static boolean m782i(Context context) {
        TbsLog.m214i("TbsShareManager", "isShareTbsCoreAvailableInner", "#1# mAvailableCoreVersion: " + f1537f);
        try {
            if (f1537f == 0) {
                findCoreForThirdPartyApp(context);
            }
            if (f1537f == 0) {
                TbsLog.m207w("TbsShareManager", "isShareTbsCoreAvailableInner", "can not findCoreForThirdPartyApp");
                return false;
            }
            if (f1534c == null) {
                TbsLog.m214i("TbsShareManager", "isShareTbsCoreAvailableInner", "#2# check if the installed version is online version");
                if (f1537f != 0 && getSharedTbsCoreVersion(context, f1538g) == f1537f) {
                    return true;
                }
            } else if (f1537f != 0 && C2626p.m563a().m544a(f1534c) == f1537f) {
                return true;
            }
            TbsLog.m214i("TbsShareManager", "isShareTbsCoreAvailableInner", "#3# Core Resource path has been changed!");
            if (m779l(context)) {
                return true;
            }
            TbsLog.m214i("TbsShareManager", "isShareTbsCoreAvailableInner", "#4# Can not find core in others, mAvailableCoreVersion is " + f1537f);
            TbsCoreLoadStat tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
            tbsCoreLoadStat.m873a(context, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, new Throwable("mAvailableCoreVersion=" + f1537f + "; mSrcPackageName=" + f1538g + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, f1538g) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
            f1536e = null;
            f1537f = 0;
            TbsLog.m207w("TbsShareManager", "isShareTbsCoreAvailableInner", "[share] conflict x5core cannot share");
            QbSdk.m892a(context, "TbsShareManager::isShareTbsCoreAvailableInner forceSysWebViewInner!");
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLog.m207w("TbsShareManager", "isShareTbsCoreAvailableInner", "final available core inner false.");
            return false;
        }
    }

    public static boolean isThirdPartyApp(Context context) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (f1532a != null && f1532a.equals(context.getApplicationContext())) {
            return f1533b;
        }
        Context applicationContext = context.getApplicationContext();
        f1532a = applicationContext;
        String packageName = applicationContext.getPackageName();
        for (String str : getCoreProviderAppList()) {
            if (packageName.equals(str)) {
                f1533b = false;
                return false;
            }
        }
        f1533b = true;
        return true;
    }

    /* renamed from: j */
    public static boolean m781j(Context context) {
        return m791b(context, true);
    }

    /* renamed from: k */
    public static boolean m780k(Context context) {
        String str = f1538g;
        if (str == null) {
            return false;
        }
        return f1537f == getSharedTbsCoreVersion(context, str) || f1537f == getCoreShareDecoupleCoreVersion(context, f1538g);
    }

    /* renamed from: l */
    public static boolean m779l(Context context) {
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
                int i2 = f1537f;
                if (i2 > 0 && i2 == getSharedTbsCoreVersion(context, str)) {
                    Context packageContext = getPackageContext(context, str, true);
                    if (C2626p.m563a().m513g(context)) {
                        c = C2626p.m563a().m539b(context, packageContext);
                        break;
                    }
                }
                i++;
            } else {
                int length2 = coreProviderAppList.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    str = coreProviderAppList[i3];
                    int i4 = f1537f;
                    if (i4 > 0 && i4 == getCoreShareDecoupleCoreVersion(context, str)) {
                        Context packageContext2 = getPackageContext(context, str, true);
                        if (C2626p.m563a().m513g(context)) {
                            c = C2626p.m563a().m530c(context, packageContext2);
                        }
                    }
                }
                return false;
            }
        }
        f1536e = c.getAbsolutePath();
        f1538g = str;
        return true;
    }

    /* renamed from: m */
    public static boolean m778m(Context context) {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    /* renamed from: n */
    public static void m777n(Context context) {
        Throwable th;
        File tbsShareFile;
        TbsLog.m215i("TbsShareManager", "loadProperties -- core_info_already_read " + f1544m + " " + Log.getStackTraceString(new Throwable("#")));
        if (!f1544m) {
            synchronized (TbsShareManager.class) {
                if (!f1544m) {
                    BufferedInputStream bufferedInputStream = null;
                    try {
                        tbsShareFile = getTbsShareFile(context, "core_info");
                        TbsLog.m215i("TbsShareManager", "loadProperties -- propFile: " + tbsShareFile);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (tbsShareFile != null) {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                        try {
                            Properties properties = new Properties();
                            properties.load(bufferedInputStream);
                            String property = properties.getProperty("core_version", "");
                            TbsLog.m215i("TbsShareManager", "loadProperties -- tmp core version : " + property);
                            if (!"".equals(property)) {
                                f1537f = Math.max(Integer.parseInt(property), 0);
                                TbsLog.m215i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + f1537f);
                            }
                            String property2 = properties.getProperty("core_packagename", "");
                            if (!"".equals(property2)) {
                                f1538g = property2;
                            }
                            if (!(f1538g == null || f1532a == null)) {
                                if (f1538g.equals(f1532a.getPackageName())) {
                                    f1543l = true;
                                } else {
                                    f1543l = false;
                                }
                            }
                            String property3 = properties.getProperty("core_path", "");
                            if (!"".equals(property3)) {
                                f1536e = property3;
                            }
                            String property4 = properties.getProperty("app_version", "");
                            if (!"".equals(property4)) {
                                f1542k = property4;
                            }
                            f1539h = Boolean.parseBoolean(properties.getProperty("core_disabled", "false"));
                            f1544m = true;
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
        f1534c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0522 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void writeCoreInfoForThirdPartyApp(android.content.Context r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 1355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.writeCoreInfoForThirdPartyApp(android.content.Context, int, boolean):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e1 -> B:48:0x00e4). Please submit an issue!!! */
    public static void writeProperties(Context context, String str, String str2, String str3, String str4) {
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        File tbsShareFile;
        int i;
        TbsLog.m215i("TbsShareManager", "writeProperties coreVersion is " + str + " corePackageName is " + str2 + " corePath is " + str3);
        StringBuilder sb = new StringBuilder();
        sb.append("writeProperties -- stack: ");
        sb.append(Log.getStackTraceString(new Throwable("#")));
        TbsLog.m215i("TbsShareManager", sb.toString());
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                tbsShareFile = getTbsShareFile(context, "core_info");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
        }
        if (tbsShareFile == null) {
            TbsDownloadConfig.getInstance(f1532a).setDownloadInterruptCode(-405);
            return;
        }
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(tbsShareFile));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream2);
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
                f1544m = false;
                TbsDownloadConfig.getInstance(f1532a).setDownloadInterruptCode(-406);
                try {
                    bufferedInputStream2.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                bufferedOutputStream2.close();
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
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
            bufferedOutputStream = null;
            bufferedInputStream = bufferedInputStream2;
        }
    }
}

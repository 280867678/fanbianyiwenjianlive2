package com.tencent.smtt.utils;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.umeng.commonsdk.proguard.C16075n;
import com.umeng.socialize.net.utils.C16443b;
import com.wilbur.clingdemo.p436a.C16597c;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* renamed from: com.tencent.smtt.utils.b */
/* loaded from: classes2.dex */
public class C13265b {

    /* renamed from: a */
    public static String f46449a = "";

    /* renamed from: b */
    public static String f46450b = "";

    /* renamed from: c */
    public static String f46451c = "";

    /* renamed from: d */
    public static String f46452d = "";

    /* renamed from: e */
    public static String f46453e = "";

    /* renamed from: a */
    public static String m26575a() {
        try {
            return new String(Build.MODEL.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
            return Build.MODEL;
        }
    }

    /* renamed from: a */
    public static String m26574a(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[Catch: Exception -> 0x002f, TRY_LEAVE, TryCatch #0 {Exception -> 0x002f, blocks: (B:3:0x0003, B:5:0x0013, B:7:0x0017, B:9:0x001c, B:10:0x0022, B:13:0x002a), top: B:16:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m26573a(android.content.Context r4, java.io.File r5) {
        /*
            java.lang.String r0 = "AppUtil"
            r1 = 0
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Exception -> L2f
            java.lang.String r2 = r5.getAbsolutePath()     // Catch: java.lang.Exception -> L2f
            r3 = 65
            android.content.pm.PackageInfo r4 = r4.getPackageArchiveInfo(r2, r3)     // Catch: java.lang.Exception -> L2f
            if (r4 == 0) goto L27
            android.content.pm.Signature[] r2 = r4.signatures     // Catch: java.lang.Exception -> L2f
            if (r2 == 0) goto L22
            android.content.pm.Signature[] r2 = r4.signatures     // Catch: java.lang.Exception -> L2f
            int r2 = r2.length     // Catch: java.lang.Exception -> L2f
            if (r2 <= 0) goto L22
            android.content.pm.Signature[] r4 = r4.signatures     // Catch: java.lang.Exception -> L2f
            r2 = 0
            r4 = r4[r2]     // Catch: java.lang.Exception -> L2f
            goto L28
        L22:
            java.lang.String r4 = "[getSignatureFromApk] pkgInfo is not null BUT signatures is null!"
            com.tencent.smtt.utils.TbsLog.m26590w(r0, r4)     // Catch: java.lang.Exception -> L2f
        L27:
            r4 = r1
        L28:
            if (r4 == 0) goto L48
            java.lang.String r1 = r4.toCharsString()     // Catch: java.lang.Exception -> L2f
            goto L48
        L2f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r2 = "getSign "
            r4.append(r2)
            r4.append(r5)
            java.lang.String r5 = "failed"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.tencent.smtt.utils.TbsLog.m26595i(r0, r4)
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C13265b.m26573a(android.content.Context, java.io.File):java.lang.String");
    }

    /* renamed from: a */
    public static String m26572a(Context context, String str) {
        String str2;
        try {
            try {
                return String.valueOf(Integer.toHexString(Integer.parseInt(String.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(str)))));
            } catch (Exception unused) {
                return str2;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066 A[Catch: Throwable -> 0x0077, TryCatch #6 {Throwable -> 0x0077, blocks: (B:30:0x0056, B:32:0x0066, B:34:0x0071), top: B:51:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m26571a(android.content.Context r5, boolean r6, java.io.File r7) {
        /*
            java.lang.String r0 = "AppUtil"
            java.lang.String r1 = ""
            if (r7 == 0) goto Lb4
            boolean r2 = r7.exists()
            if (r2 != 0) goto Le
            goto Lb4
        Le:
            if (r6 == 0) goto L56
            r6 = 0
            r2 = 2
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            java.lang.String r4 = "r"
            r3.<init>(r7, r4)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r3.read(r2)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            r6.<init>(r2)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            java.lang.String r2 = "PK"
            boolean r6 = r6.equalsIgnoreCase(r2)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            if (r6 != 0) goto L34
            r3.close()     // Catch: java.io.IOException -> L2f
            goto L33
        L2f:
            r5 = move-exception
            r5.printStackTrace()
        L33:
            return r1
        L34:
            r3.close()     // Catch: java.io.IOException -> L47
            goto L56
        L38:
            r6 = move-exception
            goto L40
        L3a:
            r5 = move-exception
            r3 = r6
            goto L4d
        L3d:
            r1 = move-exception
            r3 = r6
            r6 = r1
        L40:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L4c
            r3.close()     // Catch: java.io.IOException -> L47
            goto L56
        L47:
            r6 = move-exception
            r6.printStackTrace()
            goto L56
        L4c:
            r5 = move-exception
        L4d:
            r3.close()     // Catch: java.io.IOException -> L51
            goto L55
        L51:
            r6 = move-exception
            r6.printStackTrace()
        L55:
            throw r5
        L56:
            android.content.Context r6 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L77
            java.lang.String r6 = r6.getPackageName()     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "com.jd.jrapp"
            boolean r6 = r6.contains(r1)     // Catch: java.lang.Throwable -> L77
            if (r6 == 0) goto L7c
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #1"
            com.tencent.smtt.utils.TbsLog.m26595i(r0, r6)     // Catch: java.lang.Throwable -> L77
            java.lang.String r6 = m26570a(r7)     // Catch: java.lang.Throwable -> L77
            if (r6 == 0) goto L7c
            java.lang.String r1 = "[AppUtil.getSignatureFromApk]  #2"
            com.tencent.smtt.utils.TbsLog.m26595i(r0, r1)     // Catch: java.lang.Throwable -> L77
            return r6
        L77:
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #3"
            com.tencent.smtt.utils.TbsLog.m26595i(r0, r6)
        L7c:
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #4"
            com.tencent.smtt.utils.TbsLog.m26595i(r0, r6)
            java.lang.String r5 = m26573a(r5, r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r1 = "[AppUtil.getSignatureFromApk]  android api signature="
            r6.append(r1)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.smtt.utils.TbsLog.m26595i(r0, r6)
            if (r5 != 0) goto Lb3
            java.lang.String r5 = m26570a(r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "[AppUtil.getSignatureFromApk]  java get signature="
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.smtt.utils.TbsLog.m26595i(r0, r6)
        Lb3:
            return r5
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C13265b.m26571a(android.content.Context, boolean, java.io.File):java.lang.String");
    }

    /* renamed from: a */
    private static String m26570a(File file) {
        try {
            JarFile jarFile = new JarFile(file);
            byte[] bArr = new byte[8192];
            String a = m26567a(m26568a(jarFile, jarFile.getJarEntry(ShareConstants.RES_MANIFEST), bArr)[0].getEncoded());
            Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                JarEntry nextElement = entries.nextElement();
                String name = nextElement.getName();
                if (name != null) {
                    Certificate[] a2 = m26568a(jarFile, nextElement, bArr);
                    String a3 = a2 != null ? m26567a(a2[0].getEncoded()) : null;
                    if (a3 == null) {
                        if (!name.startsWith("META-INF/")) {
                            return null;
                        }
                    } else if (!a3.equals(a)) {
                        return null;
                    }
                }
            }
            return a;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static String m26569a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    private static String m26567a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            int i2 = (b >> 4) & 15;
            int i3 = i * 2;
            cArr[i3] = (char) (i2 >= 10 ? (i2 + 97) - 10 : i2 + 48);
            int i4 = b & C16075n.f50006m;
            cArr[i3 + 1] = (char) (i4 >= 10 ? (i4 + 97) - 10 : i4 + 48);
        }
        return new String(cArr);
    }

    /* renamed from: a */
    private static Certificate[] m26568a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) throws Exception {
        InputStream inputStream = jarFile.getInputStream(jarEntry);
        do {
        } while (inputStream.read(bArr, 0, bArr.length) != -1);
        inputStream.close();
        if (jarEntry != null) {
            return jarEntry.getCertificates();
        }
        return null;
    }

    /* renamed from: b */
    public static int m26565b(Context context) {
        return Build.VERSION.SDK_INT;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:16:0x0046
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    public static java.lang.String m26566b() {
        /*
            java.lang.String r0 = "os.arch"
            java.lang.String r1 = com.tencent.smtt.utils.C13265b.f46451c
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Ld
            java.lang.String r0 = com.tencent.smtt.utils.C13265b.f46451c
            return r0
        Ld:
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = "getprop ro.product.cpu.abi"
            java.lang.Process r2 = r2.exec(r3)     // Catch: java.lang.Throwable -> L53
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L53
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Throwable -> L53
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L53
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L49
            java.lang.String r4 = "x86"
            boolean r1 = r1.contains(r4)     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L3a
            java.lang.String r1 = "i686"
        L35:
            java.lang.String r0 = m26569a(r1)     // Catch: java.lang.Throwable -> L49
            goto L3f
        L3a:
            java.lang.String r1 = java.lang.System.getProperty(r0)     // Catch: java.lang.Throwable -> L49
            goto L35
        L3f:
            r2.close()     // Catch: java.io.IOException -> L42
        L42:
            r3.close()     // Catch: java.io.IOException -> L68
            goto L68
        L46:
            r0 = move-exception
            r1 = r2
            goto L6a
        L49:
            r1 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L55
        L4e:
            r2 = move-exception
            goto L55
        L50:
            r0 = move-exception
            r3 = r1
            goto L6a
        L53:
            r2 = move-exception
            r3 = r1
        L55:
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = m26569a(r0)     // Catch: java.lang.Throwable -> L69
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L65
            r1.close()     // Catch: java.io.IOException -> L65
        L65:
            if (r3 == 0) goto L68
            goto L42
        L68:
            return r0
        L69:
            r0 = move-exception
        L6a:
            if (r1 == 0) goto L6f
            r1.close()     // Catch: java.io.IOException -> L6f
        L6f:
            if (r3 == 0) goto L74
            r3.close()     // Catch: java.io.IOException -> L74
        L74:
            goto L76
        L75:
            throw r0
        L76:
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C13265b.m26566b():java.lang.String");
    }

    /* renamed from: b */
    public static void m26564b(Context context, String str) {
        Log.d("0816", "saveGuid guid is " + str);
        try {
            TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
            tbsDownloadConfig.commit();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public static String m26563c() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase(C16597c.f52142a)) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    int length = hardwareAddress.length;
                    for (int i = 0; i < length; i++) {
                        sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "02:00:00:00:00:00";
        } catch (Exception unused) {
            return "02:00:00:00:00:00";
        }
    }

    /* renamed from: c */
    public static String m26562c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static int m26560d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: d */
    public static boolean m26561d() {
        Class<?> cls;
        Method declaredMethod;
        Object invoke;
        Method declaredMethod2;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (Build.VERSION.SDK_INT < 21 || (cls = Class.forName("dalvik.system.VMRuntime")) == null || (declaredMethod = cls.getDeclaredMethod("getRuntime", new Class[0])) == null || (invoke = declaredMethod.invoke(null, new Object[0])) == null || (declaredMethod2 = cls.getDeclaredMethod("is64Bit", new Class[0])) == null) {
            return false;
        }
        Object invoke2 = declaredMethod2.invoke(invoke, new Object[0]);
        if (invoke2 instanceof Boolean) {
            return ((Boolean) invoke2).booleanValue();
        }
        return false;
    }

    /* renamed from: e */
    public static String m26559e(Context context) {
        String str = "";
        try {
            str = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
        } catch (Exception unused) {
        }
        Log.d("0816", "getGuid guid is " + str);
        return str;
    }

    /* renamed from: f */
    public static String m26558f(Context context) {
        if (!TextUtils.isEmpty(f46449a)) {
            return f46449a;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception e) {
            TbsLog.m26593i(e);
            return "";
        }
    }

    /* renamed from: g */
    public static String m26557g(Context context) {
        if (!TextUtils.isEmpty(f46450b)) {
            return f46450b;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception e) {
            TbsLog.m26593i(e);
            return "";
        }
    }

    /* renamed from: h */
    public static String m26556h(Context context) {
        if (TextUtils.isEmpty(f46452d)) {
            if (Build.VERSION.SDK_INT < 23) {
                try {
                    WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI);
                    WifiInfo connectionInfo = wifiManager == null ? null : wifiManager.getConnectionInfo();
                    f46452d = connectionInfo == null ? "" : connectionInfo.getMacAddress();
                } catch (Exception e) {
                    TbsLog.m26593i(e);
                }
            } else {
                f46452d = m26563c();
            }
        }
        return f46452d;
    }

    /* renamed from: i */
    public static String m26555i(Context context) {
        if (!TextUtils.isEmpty(f46453e)) {
            return f46453e;
        }
        try {
            f46453e = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f46453e;
    }
}

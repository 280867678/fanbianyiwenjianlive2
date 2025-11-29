package com.tencent.smtt.utils;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.TbsDownloadConfig;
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
public class C3789b {

    /* renamed from: a */
    public static String f11397a = "";

    /* renamed from: b */
    public static String f11398b = "";

    /* renamed from: c */
    public static String f11399c = "";

    /* renamed from: d */
    public static String f11400d = "";

    /* renamed from: e */
    public static String f11401e = "";

    /* renamed from: a */
    public static String m11314a() {
        try {
            return new String(Build.MODEL.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
            return Build.MODEL;
        }
    }

    /* renamed from: a */
    public static String m11313a(Context context) {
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
    public static java.lang.String m11312a(android.content.Context r4, java.io.File r5) {
        /*
            java.lang.String r0 = "AppUtil"
            r1 = 0
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: Exception -> 0x002f
            java.lang.String r2 = r5.getAbsolutePath()     // Catch: Exception -> 0x002f
            r3 = 65
            android.content.pm.PackageInfo r4 = r4.getPackageArchiveInfo(r2, r3)     // Catch: Exception -> 0x002f
            if (r4 == 0) goto L_0x0027
            android.content.pm.Signature[] r2 = r4.signatures     // Catch: Exception -> 0x002f
            if (r2 == 0) goto L_0x0022
            android.content.pm.Signature[] r2 = r4.signatures     // Catch: Exception -> 0x002f
            int r2 = r2.length     // Catch: Exception -> 0x002f
            if (r2 <= 0) goto L_0x0022
            android.content.pm.Signature[] r4 = r4.signatures     // Catch: Exception -> 0x002f
            r2 = 0
            r4 = r4[r2]     // Catch: Exception -> 0x002f
            goto L_0x0028
        L_0x0022:
            java.lang.String r4 = "[getSignatureFromApk] pkgInfo is not null BUT signatures is null!"
            com.tencent.smtt.utils.TbsLog.m11329w(r0, r4)     // Catch: Exception -> 0x002f
        L_0x0027:
            r4 = r1
        L_0x0028:
            if (r4 == 0) goto L_0x0048
            java.lang.String r1 = r4.toCharsString()     // Catch: Exception -> 0x002f
            goto L_0x0048
        L_0x002f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r2 = "getSign "
            r4.append(r2)
            r4.append(r5)
            java.lang.String r5 = "failed"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.tencent.smtt.utils.TbsLog.m11334i(r0, r4)
        L_0x0048:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C3789b.m11312a(android.content.Context, java.io.File):java.lang.String");
    }

    /* renamed from: a */
    public static String m11311a(Context context, String str) {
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066 A[Catch: all -> 0x0077, TryCatch #2 {all -> 0x0077, blocks: (B:30:0x0056, B:32:0x0066, B:34:0x0071), top: B:45:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m11310a(android.content.Context r5, boolean r6, java.io.File r7) {
        /*
            java.lang.String r0 = "AppUtil"
            java.lang.String r1 = ""
            if (r7 == 0) goto L_0x00b4
            boolean r2 = r7.exists()
            if (r2 != 0) goto L_0x000e
            goto L_0x00b4
        L_0x000e:
            if (r6 == 0) goto L_0x0056
            r6 = 0
            r2 = 2
            byte[] r2 = new byte[r2]     // Catch: all -> 0x003a, Exception -> 0x003d
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch: all -> 0x003a, Exception -> 0x003d
            java.lang.String r4 = "r"
            r3.<init>(r7, r4)     // Catch: all -> 0x003a, Exception -> 0x003d
            r3.read(r2)     // Catch: Exception -> 0x0038, all -> 0x004c
            java.lang.String r6 = new java.lang.String     // Catch: Exception -> 0x0038, all -> 0x004c
            r6.<init>(r2)     // Catch: Exception -> 0x0038, all -> 0x004c
            java.lang.String r2 = "PK"
            boolean r6 = r6.equalsIgnoreCase(r2)     // Catch: Exception -> 0x0038, all -> 0x004c
            if (r6 != 0) goto L_0x0034
            r3.close()     // Catch: IOException -> 0x002f
            goto L_0x0033
        L_0x002f:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0033:
            return r1
        L_0x0034:
            r3.close()     // Catch: IOException -> 0x0047
            goto L_0x0056
        L_0x0038:
            r6 = move-exception
            goto L_0x0040
        L_0x003a:
            r5 = move-exception
            r3 = r6
            goto L_0x004d
        L_0x003d:
            r1 = move-exception
            r3 = r6
            r6 = r1
        L_0x0040:
            r6.printStackTrace()     // Catch: all -> 0x004c
            r3.close()     // Catch: IOException -> 0x0047
            goto L_0x0056
        L_0x0047:
            r6 = move-exception
            r6.printStackTrace()
            goto L_0x0056
        L_0x004c:
            r5 = move-exception
        L_0x004d:
            r3.close()     // Catch: IOException -> 0x0051
            goto L_0x0055
        L_0x0051:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0055:
            throw r5
        L_0x0056:
            android.content.Context r6 = r5.getApplicationContext()     // Catch: all -> 0x0077
            java.lang.String r6 = r6.getPackageName()     // Catch: all -> 0x0077
            java.lang.String r1 = "com.jd.jrapp"
            boolean r6 = r6.contains(r1)     // Catch: all -> 0x0077
            if (r6 == 0) goto L_0x007c
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #1"
            com.tencent.smtt.utils.TbsLog.m11334i(r0, r6)     // Catch: all -> 0x0077
            java.lang.String r6 = m11309a(r7)     // Catch: all -> 0x0077
            if (r6 == 0) goto L_0x007c
            java.lang.String r1 = "[AppUtil.getSignatureFromApk]  #2"
            com.tencent.smtt.utils.TbsLog.m11334i(r0, r1)     // Catch: all -> 0x0077
            return r6
        L_0x0077:
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #3"
            com.tencent.smtt.utils.TbsLog.m11334i(r0, r6)
        L_0x007c:
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #4"
            com.tencent.smtt.utils.TbsLog.m11334i(r0, r6)
            java.lang.String r5 = m11312a(r5, r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r1 = "[AppUtil.getSignatureFromApk]  android api signature="
            r6.append(r1)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.smtt.utils.TbsLog.m11334i(r0, r6)
            if (r5 != 0) goto L_0x00b3
            java.lang.String r5 = m11309a(r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "[AppUtil.getSignatureFromApk]  java get signature="
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.smtt.utils.TbsLog.m11334i(r0, r6)
        L_0x00b3:
            return r5
        L_0x00b4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C3789b.m11310a(android.content.Context, boolean, java.io.File):java.lang.String");
    }

    /* renamed from: a */
    public static String m11309a(File file) {
        try {
            JarFile jarFile = new JarFile(file);
            byte[] bArr = new byte[8192];
            String a = m11306a(m11307a(jarFile, jarFile.getJarEntry("AndroidManifest.xml"), bArr)[0].getEncoded());
            Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                JarEntry nextElement = entries.nextElement();
                String name = nextElement.getName();
                if (name != null) {
                    Certificate[] a2 = m11307a(jarFile, nextElement, bArr);
                    String a3 = a2 != null ? m11306a(a2[0].getEncoded()) : null;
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
    public static String m11308a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static String m11306a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            int i2 = (b >> 4) & 15;
            int i3 = i * 2;
            cArr[i3] = (char) (i2 >= 10 ? (i2 + 97) - 10 : i2 + 48);
            int i4 = b & 15;
            cArr[i3 + 1] = (char) (i4 >= 10 ? (i4 + 97) - 10 : i4 + 48);
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static Certificate[] m11307a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) throws Exception {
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
    public static int m11304b(Context context) {
        return Build.VERSION.SDK_INT;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
        if (r3 == null) goto L_0x0063;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m11305b() {
        /*
            java.lang.String r0 = "os.arch"
            java.lang.String r1 = com.tencent.smtt.utils.C3789b.f11399c
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x000d
            java.lang.String r0 = com.tencent.smtt.utils.C3789b.f11399c
            return r0
        L_0x000d:
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: all -> 0x004c
            java.lang.String r3 = "getprop ro.product.cpu.abi"
            java.lang.Process r2 = r2.exec(r3)     // Catch: all -> 0x004c
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: all -> 0x004c
            java.io.InputStream r2 = r2.getInputStream()     // Catch: all -> 0x004c
            r3.<init>(r2)     // Catch: all -> 0x004c
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x004a
            r2.<init>(r3)     // Catch: all -> 0x004a
            java.lang.String r1 = r2.readLine()     // Catch: all -> 0x0045
            java.lang.String r4 = "x86"
            boolean r1 = r1.contains(r4)     // Catch: all -> 0x0045
            if (r1 == 0) goto L_0x0039
            java.lang.String r1 = "i686"
        L_0x0034:
            java.lang.String r0 = m11308a(r1)     // Catch: all -> 0x0045
            goto L_0x003e
        L_0x0039:
            java.lang.String r1 = java.lang.System.getProperty(r0)     // Catch: all -> 0x0045
            goto L_0x0034
        L_0x003e:
            r2.close()     // Catch: IOException -> 0x0041
        L_0x0041:
            r3.close()     // Catch: IOException -> 0x0063
            goto L_0x0063
        L_0x0045:
            r1 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L_0x004e
        L_0x004a:
            r2 = move-exception
            goto L_0x004e
        L_0x004c:
            r2 = move-exception
            r3 = r1
        L_0x004e:
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: all -> 0x0064
            java.lang.String r0 = m11308a(r0)     // Catch: all -> 0x0064
            r2.printStackTrace()     // Catch: all -> 0x0064
            if (r1 == 0) goto L_0x0060
            r1.close()     // Catch: IOException -> 0x005f
            goto L_0x0060
        L_0x005f:
        L_0x0060:
            if (r3 == 0) goto L_0x0063
            goto L_0x0041
        L_0x0063:
            return r0
        L_0x0064:
            r0 = move-exception
            if (r1 == 0) goto L_0x006c
            r1.close()     // Catch: IOException -> 0x006b
            goto L_0x006c
        L_0x006b:
        L_0x006c:
            if (r3 == 0) goto L_0x0071
            r3.close()     // Catch: IOException -> 0x0071
        L_0x0071:
            goto L_0x0073
        L_0x0072:
            throw r0
        L_0x0073:
            goto L_0x0072
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C3789b.m11305b():java.lang.String");
    }

    /* renamed from: b */
    public static void m11303b(Context context, String str) {
        Log.d("0816", "saveGuid guid is " + str);
        try {
            TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
            instance.commit();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public static String m11302c() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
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
    public static String m11301c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static int m11299d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: d */
    public static boolean m11300d() {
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
    public static String m11298e(Context context) {
        String str = "";
        try {
            str = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
        } catch (Exception unused) {
        }
        Log.d("0816", "getGuid guid is " + str);
        return str;
    }

    /* renamed from: f */
    public static String m11297f(Context context) {
        if (!TextUtils.isEmpty(f11397a)) {
            return f11397a;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception e) {
            TbsLog.m11332i(e);
            return "";
        }
    }

    /* renamed from: g */
    public static String m11296g(Context context) {
        if (!TextUtils.isEmpty(f11398b)) {
            return f11398b;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception e) {
            TbsLog.m11332i(e);
            return "";
        }
    }

    /* renamed from: h */
    public static String m11295h(Context context) {
        if (TextUtils.isEmpty(f11400d)) {
            if (Build.VERSION.SDK_INT < 23) {
                try {
                    WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                    WifiInfo connectionInfo = wifiManager == null ? null : wifiManager.getConnectionInfo();
                    f11400d = connectionInfo == null ? "" : connectionInfo.getMacAddress();
                } catch (Exception e) {
                    TbsLog.m11332i(e);
                }
            } else {
                f11400d = m11302c();
            }
        }
        return f11400d;
    }

    /* renamed from: i */
    public static String m11294i(Context context) {
        if (!TextUtils.isEmpty(f11401e)) {
            return f11401e;
        }
        try {
            f11401e = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f11401e;
    }
}

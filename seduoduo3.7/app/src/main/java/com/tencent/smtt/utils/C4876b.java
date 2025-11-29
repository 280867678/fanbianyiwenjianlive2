package com.tencent.smtt.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* renamed from: com.tencent.smtt.utils.b */
/* loaded from: classes2.dex */
public class C4876b {

    /* renamed from: a */
    public static String f33759a = "";

    /* renamed from: b */
    public static String f33760b = "";

    /* renamed from: c */
    public static String f33761c = "";

    /* renamed from: d */
    public static String f33762d = "";

    /* renamed from: e */
    public static String f33763e = "";

    /* renamed from: a */
    public static PackageInfo m7586a(String str, int i) {
        Class<?> cls;
        try {
            Class<?> cls2 = Class.forName("android.content.pm.PackageParser");
            Class<?>[] declaredClasses = cls2.getDeclaredClasses();
            int length = declaredClasses.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    cls = null;
                    break;
                }
                cls = declaredClasses[i2];
                if (cls.getName().compareTo("android.content.pm.PackageParser$Package") == 0) {
                    break;
                }
                i2++;
            }
            Constructor<?> constructor = cls2.getConstructor(String.class);
            Method declaredMethod = cls2.getDeclaredMethod("parsePackage", File.class, String.class, DisplayMetrics.class, Integer.TYPE);
            Method declaredMethod2 = cls2.getDeclaredMethod("collectCertificates", cls, Integer.TYPE);
            Method declaredMethod3 = cls2.getDeclaredMethod("generatePackageInfo", cls, int[].class, Integer.TYPE, Long.TYPE, Long.TYPE);
            constructor.setAccessible(true);
            declaredMethod.setAccessible(true);
            declaredMethod2.setAccessible(true);
            declaredMethod3.setAccessible(true);
            Object newInstance = constructor.newInstance(str);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayMetrics.setToDefaults();
            Object invoke = declaredMethod.invoke(newInstance, new File(str), str, displayMetrics, 0);
            if (invoke == null) {
                return null;
            }
            if ((i & 64) != 0) {
                declaredMethod2.invoke(newInstance, invoke, 0);
            }
            return (PackageInfo) declaredMethod3.invoke(null, invoke, null, Integer.valueOf(i), 0, 0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:16:0x0045
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static java.lang.String m7593a() {
        /*
            java.lang.String r0 = "os.arch"
            java.lang.String r1 = com.tencent.smtt.utils.C4876b.f33761c
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Ld
            java.lang.String r0 = com.tencent.smtt.utils.C4876b.f33761c
            return r0
        Ld:
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L52
            java.lang.String r3 = "getprop ro.product.cpu.abi"
            java.lang.Process r2 = r2.exec(r3)     // Catch: java.lang.Throwable -> L52
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L52
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Throwable -> L52
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L52
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4d
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L48
            java.lang.String r4 = "x86"
            boolean r1 = r1.contains(r4)     // Catch: java.lang.Throwable -> L48
            if (r1 == 0) goto L39
            java.lang.String r1 = "i686"
        L34:
            java.lang.String r0 = m7587a(r1)     // Catch: java.lang.Throwable -> L48
            goto L3e
        L39:
            java.lang.String r1 = java.lang.System.getProperty(r0)     // Catch: java.lang.Throwable -> L48
            goto L34
        L3e:
            r2.close()     // Catch: java.io.IOException -> L41
        L41:
            r3.close()     // Catch: java.io.IOException -> L67
            goto L67
        L45:
            r0 = move-exception
            r1 = r2
            goto L69
        L48:
            r1 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L54
        L4d:
            r2 = move-exception
            goto L54
        L4f:
            r0 = move-exception
            r3 = r1
            goto L69
        L52:
            r2 = move-exception
            r3 = r1
        L54:
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = m7587a(r0)     // Catch: java.lang.Throwable -> L68
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L64
            r1.close()     // Catch: java.io.IOException -> L64
        L64:
            if (r3 == 0) goto L67
            goto L41
        L67:
            return r0
        L68:
            r0 = move-exception
        L69:
            if (r1 == 0) goto L6e
            r1.close()     // Catch: java.io.IOException -> L6e
        L6e:
            if (r3 == 0) goto L73
            r3.close()     // Catch: java.io.IOException -> L73
        L73:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C4876b.m7593a():java.lang.String");
    }

    /* renamed from: a */
    public static String m7592a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[Catch: Exception -> 0x003a, TRY_LEAVE, TryCatch #0 {Exception -> 0x003a, blocks: (B:4:0x0007, B:5:0x0010, B:7:0x001e, B:9:0x0022, B:11:0x0027, B:12:0x002d, B:15:0x0035), top: B:18:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m7591a(android.content.Context r3, java.io.File r4, boolean r5) {
        /*
            java.lang.String r0 = "AppUtil"
            r1 = 65
            r2 = 0
            if (r5 == 0) goto L10
            java.lang.String r3 = r4.getAbsolutePath()     // Catch: java.lang.Exception -> L3a
            android.content.pm.PackageInfo r3 = m7586a(r3, r1)     // Catch: java.lang.Exception -> L3a
            goto L1c
        L10:
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: java.lang.Exception -> L3a
            java.lang.String r5 = r4.getAbsolutePath()     // Catch: java.lang.Exception -> L3a
            android.content.pm.PackageInfo r3 = r3.getPackageArchiveInfo(r5, r1)     // Catch: java.lang.Exception -> L3a
        L1c:
            if (r3 == 0) goto L32
            android.content.pm.Signature[] r5 = r3.signatures     // Catch: java.lang.Exception -> L3a
            if (r5 == 0) goto L2d
            android.content.pm.Signature[] r5 = r3.signatures     // Catch: java.lang.Exception -> L3a
            int r5 = r5.length     // Catch: java.lang.Exception -> L3a
            if (r5 <= 0) goto L2d
            android.content.pm.Signature[] r3 = r3.signatures     // Catch: java.lang.Exception -> L3a
            r5 = 0
            r3 = r3[r5]     // Catch: java.lang.Exception -> L3a
            goto L33
        L2d:
            java.lang.String r3 = "[getSignatureFromApk] pkgInfo is not null BUT signatures is null!"
            com.tencent.smtt.utils.TbsLog.m7608w(r0, r3)     // Catch: java.lang.Exception -> L3a
        L32:
            r3 = r2
        L33:
            if (r3 == 0) goto L53
            java.lang.String r2 = r3.toCharsString()     // Catch: java.lang.Exception -> L3a
            goto L53
        L3a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "getSign "
            r3.append(r5)
            r3.append(r4)
            java.lang.String r4 = "failed"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.smtt.utils.TbsLog.m7612i(r0, r3)
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C4876b.m7591a(android.content.Context, java.io.File, boolean):java.lang.String");
    }

    /* renamed from: a */
    public static String m7590a(Context context, String str) {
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066 A[Catch: Throwable -> 0x0077, TryCatch #6 {Throwable -> 0x0077, blocks: (B:30:0x0056, B:32:0x0066, B:34:0x0071), top: B:53:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m7589a(android.content.Context r5, boolean r6, java.io.File r7) {
        /*
            java.lang.String r0 = "AppUtil"
            java.lang.String r1 = ""
            if (r7 == 0) goto Ld0
            boolean r2 = r7.exists()
            if (r2 != 0) goto Le
            goto Ld0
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
            com.tencent.smtt.utils.TbsLog.m7612i(r0, r6)     // Catch: java.lang.Throwable -> L77
            java.lang.String r6 = m7588a(r7)     // Catch: java.lang.Throwable -> L77
            if (r6 == 0) goto L7c
            java.lang.String r1 = "[AppUtil.getSignatureFromApk]  #2"
            com.tencent.smtt.utils.TbsLog.m7612i(r0, r1)     // Catch: java.lang.Throwable -> L77
            return r6
        L77:
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #3"
            com.tencent.smtt.utils.TbsLog.m7612i(r0, r6)
        L7c:
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #4"
            com.tencent.smtt.utils.TbsLog.m7612i(r0, r6)
            r6 = 0
            java.lang.String r6 = m7591a(r5, r7, r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "[AppUtil.getSignatureFromApk]  android api signature="
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            com.tencent.smtt.utils.TbsLog.m7612i(r0, r1)
            if (r6 != 0) goto Lb4
            java.lang.String r6 = m7588a(r7)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "[AppUtil.getSignatureFromApk]  java get signature="
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            com.tencent.smtt.utils.TbsLog.m7612i(r0, r1)
        Lb4:
            if (r6 != 0) goto Lcf
            r6 = 1
            java.lang.String r6 = m7591a(r5, r7, r6)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "[AppUtil.getSignatureFromApk]  android reflection signature="
            r5.append(r7)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.tencent.smtt.utils.TbsLog.m7612i(r0, r5)
        Lcf:
            return r6
        Ld0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C4876b.m7589a(android.content.Context, boolean, java.io.File):java.lang.String");
    }

    /* renamed from: a */
    public static String m7588a(File file) {
        try {
            JarFile jarFile = new JarFile(file);
            byte[] bArr = new byte[8192];
            String a = m7584a(m7585a(jarFile, jarFile.getJarEntry("AndroidManifest.xml"), bArr)[0].getEncoded());
            Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                JarEntry nextElement = entries.nextElement();
                String name = nextElement.getName();
                if (name != null) {
                    Certificate[] a2 = m7585a(jarFile, nextElement, bArr);
                    String a3 = a2 != null ? m7584a(a2[0].getEncoded()) : null;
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
    public static String m7587a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static String m7584a(byte[] bArr) {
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
    public static Certificate[] m7585a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) throws Exception {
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
    public static int m7582b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    public static String m7583b() {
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

    /* renamed from: b */
    public static void m7581b(Context context, String str) {
        Log.d("0816", "saveGuid guid is " + str);
        try {
            TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
            tbsDownloadConfig.commit();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public static String m7579c(Context context) {
        String str = "";
        try {
            str = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
        } catch (Exception unused) {
        }
        Log.d("0816", "getGuid guid is " + str);
        return str;
    }

    /* renamed from: c */
    public static boolean m7580c() {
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

    /* renamed from: d */
    public static String m7578d(Context context) {
        if (!TextUtils.isEmpty(f33759a)) {
            return f33759a;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: e */
    public static String m7577e(Context context) {
        if (!TextUtils.isEmpty(f33760b)) {
            return f33760b;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: f */
    public static String m7576f(Context context) {
        if (TextUtils.isEmpty(f33762d)) {
            if (Build.VERSION.SDK_INT < 23) {
                try {
                    WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                    WifiInfo connectionInfo = wifiManager == null ? null : wifiManager.getConnectionInfo();
                    f33762d = connectionInfo == null ? "" : connectionInfo.getMacAddress();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                f33762d = m7583b();
            }
        }
        return f33762d;
    }

    /* renamed from: g */
    public static String m7575g(Context context) {
        if (!TextUtils.isEmpty(f33763e)) {
            return f33763e;
        }
        try {
            f33763e = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f33763e;
    }
}

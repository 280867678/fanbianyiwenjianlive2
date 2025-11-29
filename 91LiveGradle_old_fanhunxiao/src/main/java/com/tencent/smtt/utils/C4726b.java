package com.tencent.smtt.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* renamed from: com.tencent.smtt.utils.b */
public class C4726b {

    /* renamed from: a */
    public static String f2742a = "";

    /* renamed from: b */
    public static String f2743b = "";

    /* renamed from: c */
    public static String f2744c = "";

    /* renamed from: d */
    public static String f2745d = "";

    /* renamed from: e */
    public static String f2746e = "";

    /* renamed from: a */
    public static String m2995a() {
        try {
            return new String(Build.MODEL.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
        } catch (Exception unused) {
            return Build.MODEL;
        }
    }

    /* renamed from: a */
    public static String m2996a(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002c A[Catch:{ Exception -> 0x0031 }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    private static String m2997a(Context context, File file) {
        Signature signature;
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 65);
            if (packageArchiveInfo != null) {
                if (packageArchiveInfo.signatures == null || packageArchiveInfo.signatures.length <= 0) {
                    TbsLog.m2980w("AppUtil", "[getSignatureFromApk] pkgInfo is not null BUT signatures is null!");
                } else {
                    signature = packageArchiveInfo.signatures[0];
                    if (signature == null) {
                        return signature.toCharsString();
                    }
                    return null;
                }
            }
            signature = null;
            if (signature == null) {
            }
        } catch (Exception unused) {
            TbsLog.m2975i("AppUtil", "getSign " + file + "failed");
            return null;
        }
    }

    /* renamed from: a */
    public static String m2998a(Context context, String str) {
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

    /* JADX WARNING: Removed duplicated region for block: B:37:0x006b A[Catch:{ all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    public static String m2999a(Context context, boolean z, File file) {
        String a;
        Throwable th;
        RandomAccessFile randomAccessFile;
        Exception e;
        if (file == null || !file.exists()) {
            return "";
        }
        if (z) {
            try {
                byte[] bArr = new byte[2];
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    randomAccessFile.read(bArr);
                    if (!new String(bArr).equalsIgnoreCase("PK")) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return "";
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                } catch (Exception e4) {
                    e = e4;
                    try {
                        e.printStackTrace();
                        randomAccessFile.close();
                        if (context.getApplicationContext().getPackageName().contains("com.jd.jrapp")) {
                        }
                        TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  #4");
                        a = m2997a(context, file);
                        TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  android api signature=" + a);
                        if (a != null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            randomAccessFile.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                        throw th;
                    }
                }
            } catch (Exception e6) {
                randomAccessFile = null;
                e = e6;
                e.printStackTrace();
                randomAccessFile.close();
                if (context.getApplicationContext().getPackageName().contains("com.jd.jrapp")) {
                }
                TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  #4");
                a = m2997a(context, file);
                TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  android api signature=" + a);
                if (a != null) {
                }
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile = null;
                randomAccessFile.close();
                throw th;
            }
        }
        try {
            if (context.getApplicationContext().getPackageName().contains("com.jd.jrapp")) {
                TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  #1");
                String a2 = m3000a(file);
                if (a2 != null) {
                    TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  #2");
                    return a2;
                }
            }
        } catch (Throwable unused) {
            TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  #3");
        }
        TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  #4");
        a = m2997a(context, file);
        TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  android api signature=" + a);
        if (a != null) {
            return a;
        }
        String a3 = m3000a(file);
        TbsLog.m2975i("AppUtil", "[AppUtil.getSignatureFromApk]  java get signature=" + a3);
        return a3;
    }

    /* renamed from: a */
    private static String m3000a(File file) {
        try {
            JarFile jarFile = new JarFile(file);
            byte[] bArr = new byte[8192];
            String a = m3002a(m3003a(jarFile, jarFile.getJarEntry("AndroidManifest.xml"), bArr)[0].getEncoded());
            Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                JarEntry nextElement = entries.nextElement();
                String name = nextElement.getName();
                if (name != null) {
                    Certificate[] a2 = m3003a(jarFile, nextElement, bArr);
                    String a3 = a2 != null ? m3002a(a2[0].getEncoded()) : null;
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
    private static String m3001a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    private static String m3002a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[(length * 2)];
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
    private static Certificate[] m3003a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) throws Exception {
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
    public static int m3004b(Context context) {
        return Build.VERSION.SDK_INT;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:4|5|6|(8:7|8|9|10|(1:12)(1:14)|13|15|16)|17|18|31) */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0064, code lost:
        if (r3 == null) goto L_0x0067;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0045 */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005f A[SYNTHETIC, Splitter:B:27:0x005f] */
    /* renamed from: b */
    public static String m3005b() {
        String str;
        InputStreamReader inputStreamReader;
        Throwable th;
        if (!TextUtils.isEmpty(f2744c)) {
            return f2744c;
        }
        BufferedReader bufferedReader = null;
        try {
            inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec("getprop ro.product.cpu.abi").getInputStream());
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                try {
                    str = m3001a(bufferedReader2.readLine().contains("x86") ? "i686" : System.getProperty("os.arch"));
                    bufferedReader2.close();
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    try {
                        str = m3001a(System.getProperty("os.arch"));
                        th.printStackTrace();
                        if (bufferedReader != null) {
                        }
                    } catch (Throwable th3) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                str = m3001a(System.getProperty("os.arch"));
                th.printStackTrace();
                if (bufferedReader != null) {
                }
            }
        } catch (Throwable th5) {
            th = th5;
            inputStreamReader = null;
            str = m3001a(System.getProperty("os.arch"));
            th.printStackTrace();
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused3) {
                }
            }
        }
        inputStreamReader.close();
        return str;
    }

    /* renamed from: b */
    public static void m3006b(Context context, String str) {
        Log.d("0816", "saveGuid guid is " + str);
        try {
            TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
            instance.commit();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public static String m3007c() {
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
    public static String m3008c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static int m3009d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: d */
    public static boolean m3010d() {
        Class<?> cls;
        Method declaredMethod;
        Object invoke;
        Method declaredMethod2;
        try {
            if (Build.VERSION.SDK_INT < 21 || (cls = Class.forName("dalvik.system.VMRuntime")) == null || (declaredMethod = cls.getDeclaredMethod("getRuntime", new Class[0])) == null || (invoke = declaredMethod.invoke(null, new Object[0])) == null || (declaredMethod2 = cls.getDeclaredMethod("is64Bit", new Class[0])) == null) {
                return false;
            }
            Object invoke2 = declaredMethod2.invoke(invoke, new Object[0]);
            if (invoke2 instanceof Boolean) {
                return ((Boolean) invoke2).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: e */
    public static String m3011e(Context context) {
        String str = "";
        try {
            str = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
        } catch (Exception unused) {
        }
        Log.d("0816", "getGuid guid is " + str);
        return str;
    }

    /* renamed from: f */
    public static String m3012f(Context context) {
        if (!TextUtils.isEmpty(f2742a)) {
            return f2742a;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception e) {
            TbsLog.m2977i(e);
            return "";
        }
    }

    /* renamed from: g */
    public static String m3013g(Context context) {
        if (!TextUtils.isEmpty(f2743b)) {
            return f2743b;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception e) {
            TbsLog.m2977i(e);
            return "";
        }
    }

    /* renamed from: h */
    public static String m3014h(Context context) {
        if (TextUtils.isEmpty(f2745d)) {
            if (Build.VERSION.SDK_INT < 23) {
                try {
                    WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                    WifiInfo connectionInfo = wifiManager == null ? null : wifiManager.getConnectionInfo();
                    f2745d = connectionInfo == null ? "" : connectionInfo.getMacAddress();
                } catch (Exception e) {
                    TbsLog.m2977i(e);
                }
            } else {
                f2745d = m3007c();
            }
        }
        return f2745d;
    }

    /* renamed from: i */
    public static String m3015i(Context context) {
        if (!TextUtils.isEmpty(f2746e)) {
            return f2746e;
        }
        try {
            f2746e = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f2746e;
    }
}

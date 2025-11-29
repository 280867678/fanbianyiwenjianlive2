package com.tencent.smtt.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.PointerIconCompat;
import com.tencent.smtt.sdk.C2601c;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.security.cert.Certificate;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* renamed from: com.tencent.smtt.utils.b */
/* loaded from: classes4.dex */
public class C2674b {

    /* renamed from: a */
    public static String f1975a = "";

    /* renamed from: b */
    public static String f1976b = "";

    /* renamed from: c */
    public static String f1977c = "";

    /* renamed from: d */
    public static String f1978d = "";

    /* renamed from: e */
    public static String f1979e = "";

    /* renamed from: f */
    public static String f1980f = "";

    /* renamed from: g */
    public static String f1981g = "";

    /* renamed from: h */
    public static boolean f1982h;

    /* renamed from: i */
    public static boolean f1983i;

    /* renamed from: j */
    public static boolean f1984j;

    /* renamed from: k */
    public static boolean f1985k;

    /* renamed from: l */
    public static boolean f1986l;

    /* renamed from: a */
    public static String m191a() {
        Throwable th;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        String str = "os.arch";
        if (!f1984j) {
            String str2 = null;
            try {
                inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec("getprop ro.product.cpu.abi").getInputStream());
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        str = m185a(bufferedReader.readLine().contains("x86") ? "i686" : System.getProperty(str));
                        if (TextUtils.isEmpty(str)) {
                            f1977c = str;
                        }
                        try {
                            bufferedReader.close();
                        } catch (IOException unused) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            str2 = m185a(System.getProperty(str));
                            th.printStackTrace();
                        } finally {
                            if (TextUtils.isEmpty(str2)) {
                                f1977c = str2;
                            }
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (inputStreamReader != null) {
                                try {
                                    inputStreamReader.close();
                                } catch (IOException unused3) {
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                inputStreamReader = null;
            }
            try {
            } catch (IOException unused4) {
                f1984j = true;
                return f1977c;
            }
        }
        return f1977c;
    }

    /* renamed from: a */
    public static String m190a(Context context) {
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
    public static java.lang.String m189a(android.content.Context r4, java.io.File r5) {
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
            com.tencent.smtt.utils.TbsLog.m208w(r0, r4)     // Catch: java.lang.Exception -> L2f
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
            com.tencent.smtt.utils.TbsLog.m215i(r0, r4)
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C2674b.m189a(android.content.Context, java.io.File):java.lang.String");
    }

    /* renamed from: a */
    public static String m188a(Context context, String str) {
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
    public static java.lang.String m187a(android.content.Context r5, boolean r6, java.io.File r7) {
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
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            java.lang.String r4 = "r"
            r3.<init>(r7, r4)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            r3.read(r2)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4b
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4b
            r6.<init>(r2)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4b
            java.lang.String r2 = "PK"
            boolean r6 = r6.equalsIgnoreCase(r2)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4b
            if (r6 != 0) goto L34
            r3.close()     // Catch: java.io.IOException -> L2f
            goto L33
        L2f:
            r5 = move-exception
            r5.printStackTrace()
        L33:
            return r1
        L34:
            r3.close()     // Catch: java.io.IOException -> L46
            goto L56
        L38:
            r6 = move-exception
            goto L3f
        L3a:
            r5 = move-exception
            goto L4d
        L3c:
            r1 = move-exception
            r3 = r6
            r6 = r1
        L3f:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L4b
            r3.close()     // Catch: java.io.IOException -> L46
            goto L56
        L46:
            r6 = move-exception
            r6.printStackTrace()
            goto L56
        L4b:
            r5 = move-exception
            r6 = r3
        L4d:
            r6.close()     // Catch: java.io.IOException -> L51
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
            com.tencent.smtt.utils.TbsLog.m215i(r0, r6)     // Catch: java.lang.Throwable -> L77
            java.lang.String r6 = m186a(r7)     // Catch: java.lang.Throwable -> L77
            if (r6 == 0) goto L7c
            java.lang.String r1 = "[AppUtil.getSignatureFromApk]  #2"
            com.tencent.smtt.utils.TbsLog.m215i(r0, r1)     // Catch: java.lang.Throwable -> L77
            return r6
        L77:
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #3"
            com.tencent.smtt.utils.TbsLog.m215i(r0, r6)
        L7c:
            java.lang.String r6 = "[AppUtil.getSignatureFromApk]  #4"
            com.tencent.smtt.utils.TbsLog.m215i(r0, r6)
            java.lang.String r5 = m189a(r5, r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r1 = "[AppUtil.getSignatureFromApk]  android api signature="
            r6.append(r1)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.smtt.utils.TbsLog.m215i(r0, r6)
            if (r5 != 0) goto Lb3
            java.lang.String r5 = m186a(r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "[AppUtil.getSignatureFromApk]  java get signature="
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.smtt.utils.TbsLog.m215i(r0, r6)
        Lb3:
            return r5
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C2674b.m187a(android.content.Context, boolean, java.io.File):java.lang.String");
    }

    /* renamed from: a */
    public static String m186a(File file) {
        try {
            JarFile jarFile = new JarFile(file);
            byte[] bArr = new byte[8192];
            String a = m183a(m184a(jarFile, jarFile.getJarEntry("AndroidManifest.xml"), bArr)[0].getEncoded());
            Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                JarEntry nextElement = entries.nextElement();
                String name = nextElement.getName();
                if (name != null) {
                    Certificate[] a2 = m184a(jarFile, nextElement, bArr);
                    String a3 = a2 != null ? m183a(a2[0].getEncoded()) : null;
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
    public static String m185a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static String m183a(byte[] bArr) {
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
    public static Certificate[] m184a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) throws Exception {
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
    public static int m181b(Context context) {
        return Build.VERSION.SDK_INT;
    }

    /* renamed from: b */
    public static void m180b(Context context, String str) {
        String str2 = "saveGuid guid is " + str;
        try {
            TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
            tbsDownloadConfig.commit();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static boolean m182b() {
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

    /* renamed from: c */
    public static String m179c(Context context) {
        if (!f1986l) {
            String d = C2717q.m40d(context);
            try {
                f1980f = new String(d.getBytes("UTF-8"), "ISO8859-1");
            } catch (Exception unused) {
                f1980f = d;
            }
            f1986l = true;
        }
        return f1980f;
    }

    /* renamed from: d */
    public static String m178d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static int m177e(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: f */
    public static String m176f(Context context) {
        String str = "";
        try {
            str = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_GUID, str);
        } catch (Exception unused) {
        }
        String str2 = "getGuid guid is " + str;
        return str;
    }

    /* renamed from: g */
    public static boolean m175g(final Context context) {
        boolean z = false;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("gi", false);
            r0 = "getImeiEnable is " + z;
            TbsLog.m215i("AppUtil", "getImeiEnable is " + z);
            C2601c.m680a().m677a(context, (Integer) 1001, new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.b.1
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("gi", true);
                    edit.commit();
                    TbsLog.m218e("TBSEmergency", "Execute command [1001](" + str + ")");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("AppUtil", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }

    /* renamed from: h */
    public static String m174h(Context context) {
        if (!QbSdk.isEnableSensitiveApi()) {
            TbsLog.m215i("AppUtil", "getImei isEnableSensitiveApi = false");
            return "";
        }
        if (!f1982h) {
            try {
                f1975a = m170l(context);
                String str = " getDeviceID is " + f1975a;
                if (TextUtils.isEmpty(f1975a)) {
                    f1975a = C2706j.m108a(context);
                    String str2 = " getSDKUID is " + f1975a;
                }
            } catch (Exception e) {
                TbsLog.m212i(e);
            }
            f1982h = true;
        }
        return f1975a;
    }

    /* renamed from: i */
    public static String m173i(Context context) {
        String str;
        if (!QbSdk.isEnableSensitiveApi()) {
            str = "getImsi isEnableSensitiveApi = false";
        } else if (!QbSdk.isEnableCanGetSubscriberId()) {
            str = "getImsi isEnableCanGetSubscriberId is false";
        } else {
            if (!f1983i) {
                try {
                    f1976b = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
                } catch (Exception e) {
                    TbsLog.m212i(e);
                }
                f1983i = true;
            }
            return f1976b;
        }
        TbsLog.m215i("AppUtil", str);
        return "";
    }

    /* renamed from: j */
    public static String m172j(Context context) {
        return "02:00:00:00:00:00";
    }

    /* renamed from: k */
    public static String m171k(Context context) {
        String str;
        if (!QbSdk.isEnableSensitiveApi()) {
            str = "getAndroidID isEnableSensitiveApi = false";
        } else if (!QbSdk.isEnableGetAndroidID()) {
            str = "getAndroidID isEnableGetAndroidID is false";
        } else if (!m168n(context)) {
            str = "getAndroidID isAndroidIDEnable is false";
        } else {
            if (!f1985k) {
                try {
                    f1979e = Settings.Secure.getString(context.getContentResolver(), "android_id");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                f1985k = true;
            }
            TbsLog.m215i("AppUtil", "getAndroidID mAndroidID is " + f1979e);
            return f1979e;
        }
        TbsLog.m215i("AppUtil", str);
        return "";
    }

    /* renamed from: l */
    public static String m170l(Context context) {
        try {
        } catch (Exception e) {
            TbsLog.m212i(e);
        }
        if (!QbSdk.isEnableGetDeviceID()) {
            TbsLog.m215i("AppUtil", "getDeviceID isEnableGetDeviceID is false");
            return "";
        } else if (!m169m(context)) {
            TbsLog.m215i("AppUtil", "getDeviceID isDeviceIDEnable is false");
            return "";
        } else {
            f1981g = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
            TbsLog.m215i("AppUtil", "getDeviceID mDeviceID is " + f1981g);
            return f1981g;
        }
    }

    /* renamed from: m */
    public static boolean m169m(final Context context) {
        boolean z = false;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("pdi", false);
            String str = "isDeviceIDEnable is " + z;
            TbsLog.m215i("AppUtil", "isDeviceIDEnable is " + z);
            C2601c a = C2601c.m680a();
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_WAIT), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.b.2
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("pdi", false);
                    edit.commit();
                    TbsLog.m218e("TBSEmergency", "Execute command [1004](" + str2 + ")");
                }
            });
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_ALIAS), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.b.3
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("pdi", true);
                    edit.commit();
                    TbsLog.m218e("TBSEmergency", "Execute command [1010](+extra+)");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("AppUtil", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }

    /* renamed from: n */
    public static boolean m168n(final Context context) {
        boolean z = false;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("gpai", false);
            String str = "isAndroidIDEnable is " + z;
            TbsLog.m215i("AppUtil", "isAndroidIDEnable is " + z);
            C2601c a = C2601c.m680a();
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_NO_DROP), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.b.4
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("gpai", false);
                    edit.commit();
                    TbsLog.m218e("TBSEmergency", "Execute command [1012](+extra+)");
                }
            });
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_COPY), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.b.5
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("gpai", true);
                    edit.commit();
                    TbsLog.m218e("TBSEmergency", "Execute command [1011](+extra+)");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("AppUtil", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }
}

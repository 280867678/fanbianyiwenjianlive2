package com.google.firebase.crashlytics.internal.common;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.Logger;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/* loaded from: classes2.dex */
public class CommonUtils {

    /* renamed from: a */
    public static final char[] f26872a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static long f26873b = -1;

    /* renamed from: c */
    public static final Comparator<File> f26874c = new Comparator<File>() { // from class: com.google.firebase.crashlytics.internal.common.CommonUtils.1
        /* renamed from: a */
        public int compare(File file, File file2) {
            return (int) (file.lastModified() - file2.lastModified());
        }
    };

    /* loaded from: classes2.dex */
    enum Architecture {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;
        

        /* renamed from: k */
        public static final Map<String, Architecture> f26885k = new HashMap(4);

        static {
            f26885k.put("armeabi-v7a", ARMV7);
            f26885k.put("armeabi", ARMV6);
            f26885k.put("arm64-v8a", ARM64);
            f26885k.put("x86", X86_32);
        }

        /* renamed from: c */
        public static Architecture m16453c() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                Logger.m16548a().m16546a("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            Architecture architecture = f26885k.get(str.toLowerCase(Locale.US));
            return architecture == null ? UNKNOWN : architecture;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        r2 = r3[1];
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m16481a(java.io.File r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "Failed to close system file reader."
            boolean r1 = r6.exists()
            r2 = 0
            if (r1 == 0) goto L5f
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            r4 = 1024(0x400, float:1.435E-42)
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
        L15:
            java.lang.String r3 = r1.readLine()     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5a
            if (r3 == 0) goto L36
            java.lang.String r4 = "\\s*:\\s*"
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5a
            r5 = 2
            java.lang.String[] r3 = r4.split(r3, r5)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5a
            int r4 = r3.length     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5a
            r5 = 1
            if (r4 <= r5) goto L15
            r4 = 0
            r4 = r3[r4]     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5a
            boolean r4 = r4.equals(r7)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5a
            if (r4 == 0) goto L15
            r6 = r3[r5]     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5a
            r2 = r6
        L36:
            m16482a(r1, r0)
            goto L5f
        L3a:
            r7 = move-exception
            goto L41
        L3c:
            r6 = move-exception
            r1 = r2
            goto L5b
        L3f:
            r7 = move-exception
            r1 = r2
        L41:
            com.google.firebase.crashlytics.internal.Logger r3 = com.google.firebase.crashlytics.internal.Logger.m16548a()     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r4.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r5 = "Error parsing "
            r4.append(r5)     // Catch: java.lang.Throwable -> L5a
            r4.append(r6)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Throwable -> L5a
            r3.m16543b(r6, r7)     // Catch: java.lang.Throwable -> L5a
            goto L36
        L5a:
            r6 = move-exception
        L5b:
            m16482a(r1, r0)
            throw r6
        L5f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.common.CommonUtils.m16481a(java.io.File, java.lang.String):java.lang.String");
    }

    /* renamed from: b */
    public static synchronized long m16470b() {
        long j;
        synchronized (CommonUtils.class) {
            if (f26873b == -1) {
                long j2 = 0;
                String a = m16481a(new File("/proc/meminfo"), "MemTotal");
                if (!TextUtils.isEmpty(a)) {
                    String upperCase = a.toUpperCase(Locale.US);
                    try {
                        if (upperCase.endsWith("KB")) {
                            j2 = m16474a(upperCase, "KB", 1024);
                        } else if (upperCase.endsWith("MB")) {
                            j2 = m16474a(upperCase, "MB", (int) SKWinNTUtils.MEM_TOP_DOWN);
                        } else if (upperCase.endsWith("GB")) {
                            j2 = m16474a(upperCase, "GB", (int) InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                        } else {
                            Logger a2 = Logger.m16548a();
                            a2.m16546a("Unexpected meminfo format while computing RAM: " + upperCase);
                        }
                    } catch (NumberFormatException e) {
                        Logger a3 = Logger.m16548a();
                        a3.m16543b("Unexpected meminfo format while computing RAM: " + upperCase, e);
                    }
                }
                f26873b = j2;
            }
            j = f26873b;
        }
        return j;
    }

    /* renamed from: c */
    public static String m16463c(String str) {
        return m16475a(str, "SHA-1");
    }

    /* renamed from: d */
    public static SharedPreferences m16462d(Context context) {
        return context.getSharedPreferences("com.crashlytics.prefs", 0);
    }

    /* renamed from: e */
    public static String m16461e(Context context) {
        int a = m16485a(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (a == 0) {
            a = m16485a(context, "com.crashlytics.android.build_id", "string");
        }
        if (a != 0) {
            return context.getResources().getString(a);
        }
        return null;
    }

    /* renamed from: f */
    public static boolean m16460f(Context context) {
        return !m16457i(context) && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null;
    }

    /* renamed from: g */
    public static String m16459g(Context context) {
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i <= 0) {
            return context.getPackageName();
        }
        try {
            return context.getResources().getResourcePackageName(i);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    /* renamed from: h */
    public static SharedPreferences m16458h(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    /* renamed from: i */
    public static boolean m16457i(Context context) {
        return "sdk".equals(Build.PRODUCT) || "google_sdk".equals(Build.PRODUCT) || Settings.Secure.getString(context.getContentResolver(), "android_id") == null;
    }

    /* renamed from: j */
    public static boolean m16456j(Context context) {
        boolean i = m16457i(context);
        String str = Build.TAGS;
        if ((!i && str != null && str.contains("test-keys")) || new File("/system/app/Superuser.apk").exists()) {
            return true;
        }
        return !i && new File("/system/xbin/su").exists();
    }

    /* renamed from: k */
    public static String m16455k(Context context) {
        int a = m16485a(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (a == 0) {
            return null;
        }
        String string = context.getResources().getString(a);
        Logger a2 = Logger.m16548a();
        a2.m16546a("Unity Editor version is: " + string);
        return string;
    }

    /* renamed from: c */
    public static boolean m16465c() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    /* renamed from: c */
    public static int m16464c(Context context) {
        int i = m16457i(context) ? 1 : 0;
        if (m16456j(context)) {
            i |= 2;
        }
        return m16465c() ? i | 4 : i;
    }

    /* renamed from: a */
    public static int m16489a() {
        return Architecture.m16453c().ordinal();
    }

    /* renamed from: a */
    public static long m16474a(String str, String str2, int i) {
        return Long.parseLong(str.split(str2)[0].trim()) * i;
    }

    /* renamed from: a */
    public static ActivityManager.RunningAppProcessInfo m16476a(String str, Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(ServiceManagerNative.ACTIVITY)).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    return runningAppProcessInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m16467b(InputStream inputStream) throws IOException {
        Scanner useDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return useDelimiter.hasNext() ? useDelimiter.next() : "";
    }

    /* renamed from: b */
    public static String m16468b(Context context, String str) {
        int a = m16485a(context, str, "string");
        return a > 0 ? context.getString(a) : "";
    }

    /* renamed from: a */
    public static String m16479a(InputStream inputStream) {
        return m16478a(inputStream, "SHA-1");
    }

    /* renamed from: a */
    public static String m16475a(String str, String str2) {
        return m16472a(str.getBytes(), str2);
    }

    /* renamed from: b */
    public static boolean m16466b(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: a */
    public static String m16478a(InputStream inputStream, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return m16473a(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, read);
            }
        } catch (Exception e) {
            Logger.m16548a().m16543b("Could not calculate hash for app icon.", e);
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    public static boolean m16469b(Context context) {
        if (!m16486a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    /* renamed from: a */
    public static String m16472a(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return m16473a(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            Logger a = Logger.m16548a();
            a.m16543b("Could not create hashing algorithm: " + str + ", returning empty string.", e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m16471a(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList();
        for (String str : strArr) {
            if (str != null) {
                arrayList.add(str.replace("-", "").toLowerCase(Locale.US));
            }
        }
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str2 : arrayList) {
            sb.append(str2);
        }
        String sb2 = sb.toString();
        if (sb2.length() > 0) {
            return m16463c(sb2);
        }
        return null;
    }

    /* renamed from: a */
    public static long m16487a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(ServiceManagerNative.ACTIVITY)).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    /* renamed from: a */
    public static long m16477a(String str) {
        StatFs statFs;
        long blockSize = new StatFs(str).getBlockSize();
        return (statFs.getBlockCount() * blockSize) - (blockSize * statFs.getAvailableBlocks());
    }

    /* renamed from: a */
    public static boolean m16484a(Context context, String str, boolean z) {
        Resources resources;
        if (!(context == null || (resources = context.getResources()) == null)) {
            int a = m16485a(context, str, "bool");
            if (a > 0) {
                return resources.getBoolean(a);
            }
            int a2 = m16485a(context, str, "string");
            if (a2 > 0) {
                return Boolean.parseBoolean(context.getString(a2));
            }
        }
        return z;
    }

    /* renamed from: a */
    public static int m16485a(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, m16459g(context));
    }

    /* renamed from: a */
    public static String m16473a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f26872a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static void m16482a(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Logger.m16548a().m16543b(str, e);
            }
        }
    }

    /* renamed from: a */
    public static void m16480a(Flushable flushable, String str) {
        if (flushable != null) {
            try {
                flushable.flush();
            } catch (IOException e) {
                Logger.m16548a().m16543b(str, e);
            }
        }
    }

    /* renamed from: a */
    public static String m16488a(int i) {
        if (i >= 0) {
            return String.format(Locale.US, "%1$10s", Integer.valueOf(i)).replace(' ', '0');
        }
        throw new IllegalArgumentException("value must be zero or greater");
    }

    /* renamed from: a */
    public static void m16483a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m16486a(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }
}

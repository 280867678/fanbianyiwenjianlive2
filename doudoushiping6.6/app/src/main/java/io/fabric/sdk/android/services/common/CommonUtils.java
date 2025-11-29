package io.fabric.sdk.android.services.common;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.utils.C16443b;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidKeyException;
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
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public class CommonUtils {

    /* renamed from: A */
    private static Boolean f55846A = null;

    /* renamed from: C */
    private static final long f55848C = -1;

    /* renamed from: a */
    public static final String f55850a = "SHA-1";

    /* renamed from: b */
    public static final String f55851b = "SHA-256";

    /* renamed from: c */
    public static final String f55852c = "google_sdk";

    /* renamed from: d */
    public static final String f55853d = "sdk";

    /* renamed from: e */
    static final String f55854e = "com.crashlytics.Trace";

    /* renamed from: f */
    static final boolean f55855f = false;

    /* renamed from: g */
    static final String f55856g = "io.fabric.android.build_id";

    /* renamed from: h */
    static final String f55857h = "com.crashlytics.android.build_id";

    /* renamed from: i */
    static final int f55858i = 1073741824;

    /* renamed from: j */
    static final int f55859j = 1048576;

    /* renamed from: k */
    static final int f55860k = 1024;

    /* renamed from: l */
    public static final int f55861l = 1;

    /* renamed from: m */
    public static final int f55862m = 2;

    /* renamed from: n */
    public static final int f55863n = 4;

    /* renamed from: o */
    public static final int f55864o = 8;

    /* renamed from: p */
    public static final int f55865p = 16;

    /* renamed from: q */
    public static final int f55866q = 32;

    /* renamed from: s */
    private static final String f55868s = "A";

    /* renamed from: t */
    private static final String f55869t = "D";

    /* renamed from: u */
    private static final String f55870u = "E";

    /* renamed from: v */
    private static final String f55871v = "I";

    /* renamed from: w */
    private static final String f55872w = "V";

    /* renamed from: x */
    private static final String f55873x = "W";

    /* renamed from: y */
    private static final String f55874y = "?";

    /* renamed from: z */
    private static final String f55875z = "com.crashlytics.prefs";

    /* renamed from: B */
    private static final char[] f55847B = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: D */
    private static long f55849D = -1;

    /* renamed from: r */
    public static final Comparator<File> f55867r = new Comparator<File>() { // from class: io.fabric.sdk.android.services.common.CommonUtils.1
        /* renamed from: a */
        public int compare(File file, File file2) {
            return (int) (file.lastModified() - file2.lastModified());
        }
    };

    /* renamed from: b */
    public static String m17894b(int i) {
        switch (i) {
            case 2:
                return "V";
            case 3:
                return "D";
            case 4:
                return f55871v;
            case 5:
                return "W";
            case 6:
                return "E";
            case 7:
                return "A";
            default:
                return f55874y;
        }
    }

    @Deprecated
    /* renamed from: e */
    public static boolean m17879e(Context context) {
        return false;
    }

    /* renamed from: a */
    public static SharedPreferences m17918a(Context context) {
        return context.getSharedPreferences(f55875z, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        r2 = r3[1];
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m17907a(java.io.File r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "Failed to close system file reader."
            boolean r1 = r7.exists()
            r2 = 0
            if (r1 == 0) goto L61
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            r4 = 1024(0x400, float:1.435E-42)
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
        L15:
            java.lang.String r3 = r1.readLine()     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5c
            if (r3 == 0) goto L36
            java.lang.String r4 = "\\s*:\\s*"
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5c
            r5 = 2
            java.lang.String[] r3 = r4.split(r3, r5)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5c
            int r4 = r3.length     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5c
            r5 = 1
            if (r4 <= r5) goto L15
            r4 = 0
            r4 = r3[r4]     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5c
            boolean r4 = r4.equals(r8)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5c
            if (r4 == 0) goto L15
            r7 = r3[r5]     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5c
            r2 = r7
        L36:
            m17908a(r1, r0)
            goto L61
        L3a:
            r8 = move-exception
            goto L41
        L3c:
            r7 = move-exception
            r1 = r2
            goto L5d
        L3f:
            r8 = move-exception
            r1 = r2
        L41:
            io.fabric.sdk.android.l r3 = io.fabric.sdk.android.C17558d.m18063i()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r4 = "Fabric"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5c
            r5.<init>()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r6 = "Error parsing "
            r5.append(r6)     // Catch: java.lang.Throwable -> L5c
            r5.append(r7)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r7 = r5.toString()     // Catch: java.lang.Throwable -> L5c
            r3.mo17992e(r4, r7, r8)     // Catch: java.lang.Throwable -> L5c
            goto L36
        L5c:
            r7 = move-exception
        L5d:
            m17908a(r1, r0)
            throw r7
        L61:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.fabric.sdk.android.services.common.CommonUtils.m17907a(java.io.File, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static int m17922a() {
        return Architecture.getValue().ordinal();
    }

    /* loaded from: classes.dex */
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
        

        /* renamed from: a */
        private static final Map<String, Architecture> f55876a = new HashMap(4);

        static {
            f55876a.put("armeabi-v7a", ARMV7);
            f55876a.put("armeabi", ARMV6);
            f55876a.put("arm64-v8a", ARM64);
            f55876a.put("x86", X86_32);
        }

        static Architecture getValue() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                C17558d.m18063i().mo18001a(C17558d.f55732a, "Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            Architecture architecture = f55876a.get(str.toLowerCase(Locale.US));
            return architecture == null ? UNKNOWN : architecture;
        }
    }

    /* renamed from: b */
    public static synchronized long m17895b() {
        long j;
        synchronized (CommonUtils.class) {
            if (f55849D == -1) {
                long j2 = 0;
                String a = m17907a(new File("/proc/meminfo"), "MemTotal");
                if (!TextUtils.isEmpty(a)) {
                    String upperCase = a.toUpperCase(Locale.US);
                    try {
                        if (upperCase.endsWith("KB")) {
                            j2 = m17899a(upperCase, "KB", 1024);
                        } else if (upperCase.endsWith("MB")) {
                            j2 = m17899a(upperCase, "MB", 1048576);
                        } else if (upperCase.endsWith("GB")) {
                            j2 = m17899a(upperCase, "GB", 1073741824);
                        } else {
                            AbstractC17571l i = C17558d.m18063i();
                            i.mo18001a(C17558d.f55732a, "Unexpected meminfo format while computing RAM: " + upperCase);
                        }
                    } catch (NumberFormatException e) {
                        AbstractC17571l i2 = C17558d.m18063i();
                        i2.mo17992e(C17558d.f55732a, "Unexpected meminfo format while computing RAM: " + upperCase, e);
                    }
                }
                f55849D = j2;
            }
            j = f55849D;
        }
        return j;
    }

    /* renamed from: a */
    static long m17899a(String str, String str2, int i) {
        return Long.parseLong(str.split(str2)[0].trim()) * i;
    }

    /* renamed from: a */
    public static ActivityManager.RunningAppProcessInfo m17901a(String str, Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    return runningAppProcessInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m17905a(InputStream inputStream) throws IOException {
        Scanner useDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return useDelimiter.hasNext() ? useDelimiter.next() : "";
    }

    /* renamed from: a */
    public static String m17902a(String str) {
        return m17880d(str, f55850a);
    }

    /* renamed from: b */
    public static String m17889b(String str) {
        return m17880d(str, f55851b);
    }

    /* renamed from: b */
    public static String m17890b(InputStream inputStream) {
        return m17903a(inputStream, f55850a);
    }

    /* renamed from: d */
    private static String m17880d(String str, String str2) {
        return m17897a(str.getBytes(), str2);
    }

    /* renamed from: a */
    private static String m17903a(InputStream inputStream, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return m17898a(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, read);
            }
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(C17558d.f55732a, "Could not calculate hash for app icon.", e);
            return "";
        }
    }

    /* renamed from: a */
    private static String m17897a(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return m17898a(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo17992e(C17558d.f55732a, "Could not create hashing algorithm: " + str + ", returning empty string.", e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m17896a(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList();
        for (String str : strArr) {
            if (str != null) {
                arrayList.add(str.replace(C16737c.f52603s, "").toLowerCase(Locale.US));
            }
        }
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str2 : arrayList) {
            sb.append(str2);
        }
        String sb2 = sb.toString();
        if (sb2.length() > 0) {
            return m17902a(sb2);
        }
        return null;
    }

    /* renamed from: b */
    public static long m17893b(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    /* renamed from: c */
    public static long m17884c(String str) {
        StatFs statFs;
        long blockSize = new StatFs(str).getBlockSize();
        return (statFs.getBlockCount() * blockSize) - (blockSize * statFs.getAvailableBlocks());
    }

    /* renamed from: c */
    public static Float m17886c(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return null;
        }
        return Float.valueOf(registerReceiver.getIntExtra("level", -1) / registerReceiver.getIntExtra("scale", -1));
    }

    /* renamed from: d */
    public static boolean m17882d(Context context) {
        return !m17876g(context) && ((SensorManager) context.getSystemService(C16041ao.f49848aa)).getDefaultSensor(8) != null;
    }

    /* renamed from: a */
    public static void m17914a(Context context, String str) {
        if (m17877f(context)) {
            C17558d.m18063i().mo18001a(C17558d.f55732a, str);
        }
    }

    /* renamed from: a */
    public static void m17912a(Context context, String str, Throwable th) {
        if (m17877f(context)) {
            C17558d.m18063i().mo17993e(C17558d.f55732a, str);
        }
    }

    /* renamed from: a */
    public static void m17916a(Context context, int i, String str, String str2) {
        if (m17877f(context)) {
            C17558d.m18063i().mo18004a(i, C17558d.f55732a, str2);
        }
    }

    /* renamed from: f */
    public static boolean m17877f(Context context) {
        if (f55846A == null) {
            f55846A = Boolean.valueOf(m17911a(context, f55854e, false));
        }
        return f55846A.booleanValue();
    }

    /* renamed from: a */
    public static boolean m17911a(Context context, String str, boolean z) {
        Resources resources;
        if (!(context == null || (resources = context.getResources()) == null)) {
            int a = m17913a(context, str, "bool");
            if (a > 0) {
                return resources.getBoolean(a);
            }
            int a2 = m17913a(context, str, "string");
            if (a2 > 0) {
                return Boolean.parseBoolean(context.getString(a2));
            }
        }
        return z;
    }

    /* renamed from: a */
    public static int m17913a(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, m17872k(context));
    }

    /* renamed from: g */
    public static boolean m17876g(Context context) {
        return f55853d.equals(Build.PRODUCT) || f55852c.equals(Build.PRODUCT) || Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a) == null;
    }

    /* renamed from: h */
    public static boolean m17875h(Context context) {
        boolean g = m17876g(context);
        String str = Build.TAGS;
        if ((!g && str != null && str.contains("test-keys")) || new File("/system/app/Superuser.apk").exists()) {
            return true;
        }
        return !g && new File("/system/xbin/su").exists();
    }

    /* renamed from: c */
    public static boolean m17887c() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    /* renamed from: i */
    public static int m17874i(Context context) {
        int i = m17876g(context) ? 1 : 0;
        if (m17875h(context)) {
            i |= 2;
        }
        return m17887c() ? i | 4 : i;
    }

    /* renamed from: a */
    public static int m17910a(Context context, boolean z) {
        Float c = m17886c(context);
        if (!z || c == null) {
            return 1;
        }
        if (c.floatValue() >= 99.0d) {
            return 3;
        }
        return ((double) c.floatValue()) < 99.0d ? 2 : 0;
    }

    @Deprecated
    /* renamed from: a */
    public static Cipher m17920a(int i, String str) throws InvalidKeyException {
        throw new InvalidKeyException("This method is deprecated");
    }

    /* renamed from: a */
    public static String m17898a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f55847B;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: d */
    public static byte[] m17881d(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    /* renamed from: j */
    public static boolean m17873j(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* renamed from: b */
    public static String m17891b(Context context, String str) {
        int a = m17913a(context, str, "string");
        return a > 0 ? context.getString(a) : "";
    }

    /* renamed from: a */
    public static void m17908a(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                C17558d.m18063i().mo17992e(C17558d.f55732a, str, e);
            }
        }
    }

    /* renamed from: a */
    public static void m17906a(Flushable flushable, String str) {
        if (flushable != null) {
            try {
                flushable.flush();
            } catch (IOException e) {
                C17558d.m18063i().mo17992e(C17558d.f55732a, str, e);
            }
        }
    }

    /* renamed from: e */
    public static boolean m17878e(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: a */
    public static String m17921a(int i) {
        if (i >= 0) {
            return String.format(Locale.US, "%1$10s", Integer.valueOf(i)).replace(' ', '0');
        }
        throw new IllegalArgumentException("value must be zero or greater");
    }

    /* renamed from: a */
    public static boolean m17900a(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str != null) {
            return str.equals(str2);
        }
        return false;
    }

    /* renamed from: k */
    public static String m17872k(Context context) {
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i > 0) {
            return context.getResources().getResourcePackageName(i);
        }
        return context.getPackageName();
    }

    /* renamed from: a */
    public static void m17904a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: l */
    public static String m17871l(Context context) {
        InputStream inputStream;
        Throwable th;
        Exception e;
        String str = null;
        try {
            inputStream = context.getResources().openRawResource(m17870m(context));
            try {
                try {
                    String b = m17890b(inputStream);
                    if (!m17878e(b)) {
                        str = b;
                    }
                    m17908a((Closeable) inputStream, "Failed to close icon input stream.");
                    return str;
                } catch (Exception e2) {
                    e = e2;
                    C17558d.m18063i().mo17992e(C17558d.f55732a, "Could not calculate hash for app icon.", e);
                    m17908a((Closeable) inputStream, "Failed to close icon input stream.");
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                m17908a((Closeable) inputStream, "Failed to close icon input stream.");
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            m17908a((Closeable) inputStream, "Failed to close icon input stream.");
            throw th;
        }
    }

    /* renamed from: m */
    public static int m17870m(Context context) {
        return context.getApplicationContext().getApplicationInfo().icon;
    }

    /* renamed from: n */
    public static String m17869n(Context context) {
        int a = m17913a(context, f55856g, "string");
        if (a == 0) {
            a = m17913a(context, f55857h, "string");
        }
        if (a == 0) {
            return null;
        }
        String string = context.getResources().getString(a);
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C17558d.f55732a, "Build ID is: " + string);
        return string;
    }

    /* renamed from: a */
    public static void m17909a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static boolean m17885c(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: a */
    public static void m17915a(Context context, View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: b */
    public static void m17892b(Context context, View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInputFromInputMethod(view.getWindowToken(), 0);
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    public static void m17917a(Context context, int i) {
        if (context instanceof Activity) {
            m17919a((Activity) context, i);
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    public static void m17919a(Activity activity, int i) {
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                activity.finishAffinity();
                return;
            }
            activity.setResult(i);
            activity.finish();
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: o */
    public static boolean m17868o(Context context) {
        if (!m17885c(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    /* renamed from: b */
    public static void m17888b(String str, String str2) {
        if (!C17558d.m18062j()) {
            C17558d.m18063i().mo17995d(str, str2);
            return;
        }
        throw new IllegalStateException(str2);
    }

    /* renamed from: c */
    public static void m17883c(String str, String str2) {
        if (!C17558d.m18062j()) {
            C17558d.m18063i().mo17995d(str, str2);
            return;
        }
        throw new IllegalArgumentException(str2);
    }
}

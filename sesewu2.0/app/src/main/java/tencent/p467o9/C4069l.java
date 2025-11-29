package tencent.p467o9;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Build;
import android.os.Debug;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import tencent.p374l9.Logger;

/* compiled from: CommonUtils.java */
/* renamed from: tencent.o9.l */
/* loaded from: classes.dex */
public class C4069l {

    /* renamed from: a */
    public static final char[] f16280a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static long f16281b = -1;

    /* compiled from: CommonUtils.java */
    /* renamed from: tencent.o9.l$a */
    /* loaded from: classes.dex */
    public enum EnumC4070a {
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
        public static final Map<String, EnumC4070a> f16292k;

        static {
            EnumC4070a aVar = X86_32;
            EnumC4070a aVar2 = ARMV6;
            EnumC4070a aVar3 = ARMV7;
            EnumC4070a aVar4 = ARM64;
            HashMap hashMap = new HashMap(4);
            f16292k = hashMap;
            hashMap.put("armeabi-v7a", aVar3);
            hashMap.put("armeabi", aVar2);
            hashMap.put("arm64-v8a", aVar4);
            hashMap.put("x86", aVar);
        }
    }

    /* renamed from: a */
    public static void m5407a(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                if (Logger.f13258a.m7188a(6)) {
                    Log.e("FirebaseCrashlytics", str, e);
                }
            }
        }
    }

    /* renamed from: b */
    public static long m5406b(String str, String str2, int i) {
        return Long.parseLong(str.split(str2)[0].trim()) * i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        r2 = r3[1];
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.BufferedReader] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m5405c(java.io.File r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "Failed to close system file reader."
            boolean r1 = r6.exists()
            r2 = 0
            if (r1 == 0) goto L5d
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            r4 = 1024(0x400, float:1.435E-42)
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
        L15:
            java.lang.String r3 = r1.readLine()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L57
            if (r3 == 0) goto L53
            java.lang.String r4 = "\\s*:\\s*"
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L57
            r5 = 2
            java.lang.String[] r3 = r4.split(r3, r5)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L57
            int r4 = r3.length     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L57
            r5 = 1
            if (r4 <= r5) goto L15
            r4 = 0
            r4 = r3[r4]     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L57
            boolean r4 = r4.equals(r7)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L57
            if (r4 == 0) goto L15
            r6 = r3[r5]     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L57
            r2 = r6
            goto L53
        L37:
            r7 = move-exception
            goto L3d
        L39:
            r6 = move-exception
            goto L59
        L3b:
            r7 = move-exception
            r1 = r2
        L3d:
            tencent.l9.f r3 = tencent.p374l9.Logger.f13258a     // Catch: java.lang.Throwable -> L57
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L57
            r4.<init>()     // Catch: java.lang.Throwable -> L57
            java.lang.String r5 = "Error parsing "
            r4.append(r5)     // Catch: java.lang.Throwable -> L57
            r4.append(r6)     // Catch: java.lang.Throwable -> L57
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Throwable -> L57
            r3.m7185d(r6, r7)     // Catch: java.lang.Throwable -> L57
        L53:
            m5407a(r1, r0)
            goto L5d
        L57:
            r6 = move-exception
            r2 = r1
        L59:
            m5407a(r2, r0)
            throw r6
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p467o9.C4069l.m5405c(java.io.File, java.lang.String):java.lang.String");
    }

    /* renamed from: d */
    public static int m5404d(Context context) {
        boolean z = true;
        int i = m5398j(context) ? 1 : 0;
        if (m5397k(context)) {
            i |= 2;
        }
        if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger()) {
            z = false;
        }
        return z ? i | 4 : i;
    }

    /* renamed from: e */
    public static String m5403e(Context context) {
        int f = m5402f(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (f == 0) {
            f = m5402f(context, "com.crashlytics.android.build_id", "string");
        }
        if (f != 0) {
            return context.getResources().getString(f);
        }
        return null;
    }

    /* renamed from: f */
    public static int m5402f(Context context, String str, String str2) {
        String packageName;
        Resources resources = context.getResources();
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i > 0) {
            try {
                packageName = context.getResources().getResourcePackageName(i);
                if ("android".equals(packageName)) {
                    packageName = context.getPackageName();
                }
            } catch (Resources.NotFoundException unused) {
                packageName = context.getPackageName();
            }
        } else {
            packageName = context.getPackageName();
        }
        return resources.getIdentifier(str, str2, packageName);
    }

    /* renamed from: g */
    public static SharedPreferences m5401g(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    /* renamed from: h */
    public static synchronized long m5400h() {
        long j;
        synchronized (C4069l.class) {
            if (f16281b == -1) {
                long j2 = 0;
                String c = m5405c(new File("/proc/meminfo"), "MemTotal");
                if (!TextUtils.isEmpty(c)) {
                    String upperCase = c.toUpperCase(Locale.US);
                    try {
                        if (upperCase.endsWith("KB")) {
                            j2 = m5406b(upperCase, "KB", 1024);
                        } else if (upperCase.endsWith("MB")) {
                            j2 = m5406b(upperCase, "MB", 1048576);
                        } else if (upperCase.endsWith("GB")) {
                            j2 = m5406b(upperCase, "GB", 1073741824);
                        } else {
                            Logger fVar = Logger.f13258a;
                            fVar.m7183f("Unexpected meminfo format while computing RAM: " + upperCase);
                        }
                    } catch (NumberFormatException e) {
                        Logger fVar2 = Logger.f13258a;
                        fVar2.m7185d("Unexpected meminfo format while computing RAM: " + upperCase, e);
                    }
                }
                f16281b = j2;
            }
            j = f16281b;
        }
        return j;
    }

    /* renamed from: i */
    public static String m5399i(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f16280a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: j */
    public static boolean m5398j(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (!Build.PRODUCT.contains("sdk")) {
            String str = Build.HARDWARE;
            if (!str.contains("goldfish") && !str.contains("ranchu") && string != null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public static boolean m5397k(Context context) {
        boolean j = m5398j(context);
        String str = Build.TAGS;
        if ((!j && str != null && str.contains("test-keys")) || new File("/system/app/Superuser.apk").exists()) {
            return true;
        }
        return !j && new File("/system/xbin/su").exists();
    }

    /* renamed from: l */
    public static String m5396l(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes);
            return m5399i(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            Logger fVar = Logger.f13258a;
            fVar.m7185d("Could not create hashing algorithm: SHA-1, returning empty string.", e);
            return "";
        }
    }

    /* renamed from: m */
    public static String m5395m(InputStream inputStream) {
        Scanner useDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return useDelimiter.hasNext() ? useDelimiter.next() : "";
    }
}

package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.alipay.sdk.util.g;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* compiled from: RomUtils.java */
/* loaded from: classes.dex */
public final class r0 {
    private static final String A = "ro.build.MiFavor_version";
    private static final String B = "ro.rom.version";
    private static final String C = "ro.build.rom.id";
    private static final String D = "unknown";
    private static final String u = "ro.build.version.emui";
    private static final String v = "ro.vivo.os.build.display.id";
    private static final String w = "ro.build.version.incremental";
    private static final String x = "ro.build.version.opporom";
    private static final String y = "ro.letv.release.version";
    private static final String z = "ro.build.uiversion";

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f3619a = {"huawei"};

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f3620b = {"vivo"};

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f3621c = {"xiaomi"};

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f3622d = {"oppo"};
    private static final String[] e = {"leeco", "letv"};
    private static final String[] f = {"360", "qiku"};
    private static final String[] g = {"zte"};
    private static final String[] h = {"oneplus"};
    private static final String[] i = {"nubia"};
    private static final String[] j = {"coolpad", "yulong"};
    private static final String[] k = {"lg", "lge"};
    private static final String[] l = {"google"};
    private static final String[] m = {"samsung"};
    private static final String[] n = {"meizu"};
    private static final String[] o = {"lenovo"};
    private static final String[] p = {"smartisan", "deltainno"};
    private static final String[] q = {"htc"};
    private static final String[] r = {"sony"};
    private static final String[] s = {"gionee", "amigo"};
    private static final String[] t = {"motorola"};
    private static a E = null;

    /* compiled from: RomUtils.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f3623a;

        /* renamed from: b  reason: collision with root package name */
        private String f3624b;

        public String toString() {
            return "RomInfo{name=" + this.f3623a + ", version=" + this.f3624b + g.f3195d;
        }

        public String b() {
            return this.f3624b;
        }

        public String a() {
            return this.f3623a;
        }
    }

    private r0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    private static boolean a(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    private static String b() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static a c() {
        a aVar = E;
        if (aVar != null) {
            return aVar;
        }
        E = new a();
        String a2 = a();
        String b2 = b();
        if (a(a2, b2, f3619a)) {
            E.f3623a = f3619a[0];
            String a3 = a(u);
            String[] split = a3.split("_");
            if (split.length > 1) {
                E.f3624b = split[1];
            } else {
                E.f3624b = a3;
            }
            return E;
        } else if (a(a2, b2, f3620b)) {
            E.f3623a = f3620b[0];
            E.f3624b = a(v);
            return E;
        } else if (a(a2, b2, f3621c)) {
            E.f3623a = f3621c[0];
            E.f3624b = a(w);
            return E;
        } else if (a(a2, b2, f3622d)) {
            E.f3623a = f3622d[0];
            E.f3624b = a(x);
            return E;
        } else if (a(a2, b2, e)) {
            E.f3623a = e[0];
            E.f3624b = a(y);
            return E;
        } else if (a(a2, b2, f)) {
            E.f3623a = f[0];
            E.f3624b = a(z);
            return E;
        } else if (a(a2, b2, g)) {
            E.f3623a = g[0];
            E.f3624b = a(A);
            return E;
        } else if (a(a2, b2, h)) {
            E.f3623a = h[0];
            E.f3624b = a(B);
            return E;
        } else if (a(a2, b2, i)) {
            E.f3623a = i[0];
            E.f3624b = a(C);
            return E;
        } else {
            if (a(a2, b2, j)) {
                E.f3623a = j[0];
            } else if (a(a2, b2, k)) {
                E.f3623a = k[0];
            } else if (a(a2, b2, l)) {
                E.f3623a = l[0];
            } else if (a(a2, b2, m)) {
                E.f3623a = m[0];
            } else if (a(a2, b2, n)) {
                E.f3623a = n[0];
            } else if (a(a2, b2, o)) {
                E.f3623a = o[0];
            } else if (a(a2, b2, p)) {
                E.f3623a = p[0];
            } else if (a(a2, b2, q)) {
                E.f3623a = q[0];
            } else if (a(a2, b2, r)) {
                E.f3623a = r[0];
            } else if (a(a2, b2, s)) {
                E.f3623a = s[0];
            } else if (a(a2, b2, t)) {
                E.f3623a = t[0];
            } else {
                E.f3623a = b2;
            }
            E.f3624b = a("");
            return E;
        }
    }

    public static boolean d() {
        return f[0].equals(c().f3623a);
    }

    public static boolean e() {
        return j[0].equals(c().f3623a);
    }

    public static boolean f() {
        return s[0].equals(c().f3623a);
    }

    public static boolean g() {
        return l[0].equals(c().f3623a);
    }

    public static boolean h() {
        return q[0].equals(c().f3623a);
    }

    public static boolean i() {
        return f3619a[0].equals(c().f3623a);
    }

    public static boolean j() {
        return e[0].equals(c().f3623a);
    }

    public static boolean k() {
        return o[0].equals(c().f3623a);
    }

    public static boolean l() {
        return k[0].equals(c().f3623a);
    }

    public static boolean m() {
        return n[0].equals(c().f3623a);
    }

    public static boolean n() {
        return t[0].equals(c().f3623a);
    }

    public static boolean o() {
        return i[0].equals(c().f3623a);
    }

    public static boolean p() {
        return h[0].equals(c().f3623a);
    }

    public static boolean q() {
        return f3622d[0].equals(c().f3623a);
    }

    public static boolean r() {
        return m[0].equals(c().f3623a);
    }

    public static boolean s() {
        return p[0].equals(c().f3623a);
    }

    public static boolean t() {
        return r[0].equals(c().f3623a);
    }

    public static boolean u() {
        return f3620b[0].equals(c().f3623a);
    }

    public static boolean v() {
        return f3621c[0].equals(c().f3623a);
    }

    public static boolean w() {
        return g[0].equals(c().f3623a);
    }

    private static String d(String str) {
        Throwable th;
        BufferedReader bufferedReader;
        String readLine;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                Runtime runtime = Runtime.getRuntime();
                bufferedReader = new BufferedReader(new InputStreamReader(runtime.exec("getprop " + str).getInputStream()), 1024);
            } catch (IOException unused) {
                return "";
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            readLine = bufferedReader.readLine();
        } catch (IOException unused3) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 == null) {
                return "";
            }
            bufferedReader2.close();
            return "";
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
        if (readLine != null) {
            try {
                bufferedReader.close();
            } catch (IOException unused5) {
            }
            return readLine;
        }
        bufferedReader.close();
        return "";
    }

    private static String e(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    private static String a() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    private static String b(String str) {
        String d2 = d(str);
        if (!TextUtils.isEmpty(d2)) {
            return d2;
        }
        String e2 = e(str);
        return (TextUtils.isEmpty(e2) && Build.VERSION.SDK_INT < 28) ? c(str) : e2;
    }

    private static String a(String str) {
        String b2 = !TextUtils.isEmpty(str) ? b(str) : "";
        if (TextUtils.isEmpty(b2) || b2.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    b2 = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(b2) ? "unknown" : b2;
    }

    private static String c(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }
}

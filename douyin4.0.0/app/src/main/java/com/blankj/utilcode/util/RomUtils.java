package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.alipay.sdk.util.C1705g;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* renamed from: com.blankj.utilcode.util.aq */
/* loaded from: classes.dex */
public final class RomUtils {

    /* renamed from: A */
    private static final String f12623A = "ro.build.MiFavor_version";

    /* renamed from: B */
    private static final String f12624B = "ro.rom.version";

    /* renamed from: C */
    private static final String f12625C = "ro.build.rom.id";

    /* renamed from: D */
    private static final String f12626D = "unknown";

    /* renamed from: u */
    private static final String f12648u = "ro.build.version.emui";

    /* renamed from: v */
    private static final String f12649v = "ro.vivo.os.build.display.id";

    /* renamed from: w */
    private static final String f12650w = "ro.build.version.incremental";

    /* renamed from: x */
    private static final String f12651x = "ro.build.version.opporom";

    /* renamed from: y */
    private static final String f12652y = "ro.letv.release.version";

    /* renamed from: z */
    private static final String f12653z = "ro.build.uiversion";

    /* renamed from: a */
    private static final String[] f12628a = {"huawei"};

    /* renamed from: b */
    private static final String[] f12629b = {"vivo"};

    /* renamed from: c */
    private static final String[] f12630c = {"xiaomi"};

    /* renamed from: d */
    private static final String[] f12631d = {"oppo"};

    /* renamed from: e */
    private static final String[] f12632e = {"leeco", "letv"};

    /* renamed from: f */
    private static final String[] f12633f = {"360", "qiku"};

    /* renamed from: g */
    private static final String[] f12634g = {"zte"};

    /* renamed from: h */
    private static final String[] f12635h = {"oneplus"};

    /* renamed from: i */
    private static final String[] f12636i = {"nubia"};

    /* renamed from: j */
    private static final String[] f12637j = {"coolpad", "yulong"};

    /* renamed from: k */
    private static final String[] f12638k = {"lg", "lge"};

    /* renamed from: l */
    private static final String[] f12639l = {"google"};

    /* renamed from: m */
    private static final String[] f12640m = {"samsung"};

    /* renamed from: n */
    private static final String[] f12641n = {"meizu"};

    /* renamed from: o */
    private static final String[] f12642o = {"lenovo"};

    /* renamed from: p */
    private static final String[] f12643p = {"smartisan"};

    /* renamed from: q */
    private static final String[] f12644q = {"htc"};

    /* renamed from: r */
    private static final String[] f12645r = {"sony"};

    /* renamed from: s */
    private static final String[] f12646s = {"gionee", "amigo"};

    /* renamed from: t */
    private static final String[] f12647t = {"motorola"};

    /* renamed from: E */
    private static C1929a f12627E = null;

    private RomUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m30533a() {
        return f12628a[0].equals(m30507u().f12654a);
    }

    /* renamed from: b */
    public static boolean m30530b() {
        return f12629b[0].equals(m30507u().f12654a);
    }

    /* renamed from: c */
    public static boolean m30528c() {
        return f12630c[0].equals(m30507u().f12654a);
    }

    /* renamed from: d */
    public static boolean m30526d() {
        return f12631d[0].equals(m30507u().f12654a);
    }

    /* renamed from: e */
    public static boolean m30524e() {
        return f12632e[0].equals(m30507u().f12654a);
    }

    /* renamed from: f */
    public static boolean m30522f() {
        return f12633f[0].equals(m30507u().f12654a);
    }

    /* renamed from: g */
    public static boolean m30521g() {
        return f12634g[0].equals(m30507u().f12654a);
    }

    /* renamed from: h */
    public static boolean m30520h() {
        return f12635h[0].equals(m30507u().f12654a);
    }

    /* renamed from: i */
    public static boolean m30519i() {
        return f12636i[0].equals(m30507u().f12654a);
    }

    /* renamed from: j */
    public static boolean m30518j() {
        return f12637j[0].equals(m30507u().f12654a);
    }

    /* renamed from: k */
    public static boolean m30517k() {
        return f12638k[0].equals(m30507u().f12654a);
    }

    /* renamed from: l */
    public static boolean m30516l() {
        return f12639l[0].equals(m30507u().f12654a);
    }

    /* renamed from: m */
    public static boolean m30515m() {
        return f12640m[0].equals(m30507u().f12654a);
    }

    /* renamed from: n */
    public static boolean m30514n() {
        return f12641n[0].equals(m30507u().f12654a);
    }

    /* renamed from: o */
    public static boolean m30513o() {
        return f12642o[0].equals(m30507u().f12654a);
    }

    /* renamed from: p */
    public static boolean m30512p() {
        return f12643p[0].equals(m30507u().f12654a);
    }

    /* renamed from: q */
    public static boolean m30511q() {
        return f12644q[0].equals(m30507u().f12654a);
    }

    /* renamed from: r */
    public static boolean m30510r() {
        return f12645r[0].equals(m30507u().f12654a);
    }

    /* renamed from: s */
    public static boolean m30509s() {
        return f12646s[0].equals(m30507u().f12654a);
    }

    /* renamed from: t */
    public static boolean m30508t() {
        return f12647t[0].equals(m30507u().f12654a);
    }

    /* renamed from: u */
    public static C1929a m30507u() {
        C1929a aVar = f12627E;
        if (aVar != null) {
            return aVar;
        }
        f12627E = new C1929a();
        String w = m30505w();
        String v = m30506v();
        if (m30531a(w, v, f12628a)) {
            f12627E.f12654a = f12628a[0];
            String a = m30532a(f12648u);
            String[] split = a.split("_");
            if (split.length > 1) {
                f12627E.f12655b = split[1];
            } else {
                f12627E.f12655b = a;
            }
            return f12627E;
        } else if (m30531a(w, v, f12629b)) {
            f12627E.f12654a = f12629b[0];
            f12627E.f12655b = m30532a(f12649v);
            return f12627E;
        } else if (m30531a(w, v, f12630c)) {
            f12627E.f12654a = f12630c[0];
            f12627E.f12655b = m30532a(f12650w);
            return f12627E;
        } else if (m30531a(w, v, f12631d)) {
            f12627E.f12654a = f12631d[0];
            f12627E.f12655b = m30532a(f12651x);
            return f12627E;
        } else if (m30531a(w, v, f12632e)) {
            f12627E.f12654a = f12632e[0];
            f12627E.f12655b = m30532a(f12652y);
            return f12627E;
        } else if (m30531a(w, v, f12633f)) {
            f12627E.f12654a = f12633f[0];
            f12627E.f12655b = m30532a(f12653z);
            return f12627E;
        } else if (m30531a(w, v, f12634g)) {
            f12627E.f12654a = f12634g[0];
            f12627E.f12655b = m30532a(f12623A);
            return f12627E;
        } else if (m30531a(w, v, f12635h)) {
            f12627E.f12654a = f12635h[0];
            f12627E.f12655b = m30532a(f12624B);
            return f12627E;
        } else if (m30531a(w, v, f12636i)) {
            f12627E.f12654a = f12636i[0];
            f12627E.f12655b = m30532a(f12625C);
            return f12627E;
        } else {
            if (m30531a(w, v, f12637j)) {
                f12627E.f12654a = f12637j[0];
            } else if (m30531a(w, v, f12638k)) {
                f12627E.f12654a = f12638k[0];
            } else if (m30531a(w, v, f12639l)) {
                f12627E.f12654a = f12639l[0];
            } else if (m30531a(w, v, f12640m)) {
                f12627E.f12654a = f12640m[0];
            } else if (m30531a(w, v, f12641n)) {
                f12627E.f12654a = f12641n[0];
            } else if (m30531a(w, v, f12642o)) {
                f12627E.f12654a = f12642o[0];
            } else if (m30531a(w, v, f12643p)) {
                f12627E.f12654a = f12643p[0];
            } else if (m30531a(w, v, f12644q)) {
                f12627E.f12654a = f12644q[0];
            } else if (m30531a(w, v, f12645r)) {
                f12627E.f12654a = f12645r[0];
            } else if (m30531a(w, v, f12646s)) {
                f12627E.f12654a = f12646s[0];
            } else if (m30531a(w, v, f12647t)) {
                f12627E.f12654a = f12647t[0];
            } else {
                f12627E.f12654a = v;
            }
            f12627E.f12655b = m30532a("");
            return f12627E;
        }
    }

    /* renamed from: a */
    private static boolean m30531a(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    private static String m30506v() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: w */
    private static String m30505w() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: a */
    private static String m30532a(String str) {
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            str2 = m30529b(str);
        }
        if (TextUtils.isEmpty(str2) || str2.equals("unknown")) {
            try {
                String str3 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str3)) {
                    str2 = str3.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(str2) ? "unknown" : str2;
    }

    /* renamed from: b */
    private static String m30529b(String str) {
        String c = m30527c(str);
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        String d = m30525d(str);
        return (TextUtils.isEmpty(d) && Build.VERSION.SDK_INT < 28) ? m30523e(str) : d;
    }

    /* renamed from: c */
    private static String m30527c(String str) {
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

    /* renamed from: d */
    private static String m30525d(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: e */
    private static String m30523e(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* compiled from: RomUtils.java */
    /* renamed from: com.blankj.utilcode.util.aq$a */
    /* loaded from: classes.dex */
    public static class C1929a {

        /* renamed from: a */
        private String f12654a;

        /* renamed from: b */
        private String f12655b;

        /* renamed from: a */
        public String m30504a() {
            return this.f12654a;
        }

        /* renamed from: b */
        public String m30501b() {
            return this.f12655b;
        }

        public String toString() {
            return "RomInfo{name=" + this.f12654a + ", version=" + this.f12655b + C1705g.f11538d;
        }
    }
}

package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.alipay.sdk.util.C1493g;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* renamed from: com.blankj.utilcode.util.am */
/* loaded from: classes.dex */
public final class RomUtils {

    /* renamed from: A */
    private static final String f10974A = "ro.build.MiFavor_version";

    /* renamed from: B */
    private static final String f10975B = "ro.rom.version";

    /* renamed from: C */
    private static final String f10976C = "ro.build.rom.id";

    /* renamed from: D */
    private static final String f10977D = "unknown";

    /* renamed from: u */
    private static final String f10999u = "ro.build.version.emui";

    /* renamed from: v */
    private static final String f11000v = "ro.vivo.os.build.display.id";

    /* renamed from: w */
    private static final String f11001w = "ro.build.version.incremental";

    /* renamed from: x */
    private static final String f11002x = "ro.build.version.opporom";

    /* renamed from: y */
    private static final String f11003y = "ro.letv.release.version";

    /* renamed from: z */
    private static final String f11004z = "ro.build.uiversion";

    /* renamed from: a */
    private static final String[] f10979a = {"huawei"};

    /* renamed from: b */
    private static final String[] f10980b = {"vivo"};

    /* renamed from: c */
    private static final String[] f10981c = {"xiaomi"};

    /* renamed from: d */
    private static final String[] f10982d = {"oppo"};

    /* renamed from: e */
    private static final String[] f10983e = {"leeco", "letv"};

    /* renamed from: f */
    private static final String[] f10984f = {"360", "qiku"};

    /* renamed from: g */
    private static final String[] f10985g = {"zte"};

    /* renamed from: h */
    private static final String[] f10986h = {"oneplus"};

    /* renamed from: i */
    private static final String[] f10987i = {"nubia"};

    /* renamed from: j */
    private static final String[] f10988j = {"coolpad", "yulong"};

    /* renamed from: k */
    private static final String[] f10989k = {"lg", "lge"};

    /* renamed from: l */
    private static final String[] f10990l = {"google"};

    /* renamed from: m */
    private static final String[] f10991m = {"samsung"};

    /* renamed from: n */
    private static final String[] f10992n = {"meizu"};

    /* renamed from: o */
    private static final String[] f10993o = {"lenovo"};

    /* renamed from: p */
    private static final String[] f10994p = {"smartisan"};

    /* renamed from: q */
    private static final String[] f10995q = {"htc"};

    /* renamed from: r */
    private static final String[] f10996r = {"sony"};

    /* renamed from: s */
    private static final String[] f10997s = {"gionee", "amigo"};

    /* renamed from: t */
    private static final String[] f10998t = {"motorola"};

    /* renamed from: E */
    private static C1682a f10978E = null;

    private RomUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m26969a() {
        return f10979a[0].equals(m26943u().f11005a);
    }

    /* renamed from: b */
    public static boolean m26966b() {
        return f10980b[0].equals(m26943u().f11005a);
    }

    /* renamed from: c */
    public static boolean m26964c() {
        return f10981c[0].equals(m26943u().f11005a);
    }

    /* renamed from: d */
    public static boolean m26962d() {
        return f10982d[0].equals(m26943u().f11005a);
    }

    /* renamed from: e */
    public static boolean m26960e() {
        return f10983e[0].equals(m26943u().f11005a);
    }

    /* renamed from: f */
    public static boolean m26958f() {
        return f10984f[0].equals(m26943u().f11005a);
    }

    /* renamed from: g */
    public static boolean m26957g() {
        return f10985g[0].equals(m26943u().f11005a);
    }

    /* renamed from: h */
    public static boolean m26956h() {
        return f10986h[0].equals(m26943u().f11005a);
    }

    /* renamed from: i */
    public static boolean m26955i() {
        return f10987i[0].equals(m26943u().f11005a);
    }

    /* renamed from: j */
    public static boolean m26954j() {
        return f10988j[0].equals(m26943u().f11005a);
    }

    /* renamed from: k */
    public static boolean m26953k() {
        return f10989k[0].equals(m26943u().f11005a);
    }

    /* renamed from: l */
    public static boolean m26952l() {
        return f10990l[0].equals(m26943u().f11005a);
    }

    /* renamed from: m */
    public static boolean m26951m() {
        return f10991m[0].equals(m26943u().f11005a);
    }

    /* renamed from: n */
    public static boolean m26950n() {
        return f10992n[0].equals(m26943u().f11005a);
    }

    /* renamed from: o */
    public static boolean m26949o() {
        return f10993o[0].equals(m26943u().f11005a);
    }

    /* renamed from: p */
    public static boolean m26948p() {
        return f10994p[0].equals(m26943u().f11005a);
    }

    /* renamed from: q */
    public static boolean m26947q() {
        return f10995q[0].equals(m26943u().f11005a);
    }

    /* renamed from: r */
    public static boolean m26946r() {
        return f10996r[0].equals(m26943u().f11005a);
    }

    /* renamed from: s */
    public static boolean m26945s() {
        return f10997s[0].equals(m26943u().f11005a);
    }

    /* renamed from: t */
    public static boolean m26944t() {
        return f10998t[0].equals(m26943u().f11005a);
    }

    /* renamed from: u */
    public static C1682a m26943u() {
        C1682a aVar = f10978E;
        if (aVar != null) {
            return aVar;
        }
        f10978E = new C1682a();
        String w = m26941w();
        String v = m26942v();
        if (m26967a(w, v, f10979a)) {
            f10978E.f11005a = f10979a[0];
            String a = m26968a(f10999u);
            String[] split = a.split("_");
            if (split.length > 1) {
                f10978E.f11006b = split[1];
            } else {
                f10978E.f11006b = a;
            }
            return f10978E;
        } else if (m26967a(w, v, f10980b)) {
            f10978E.f11005a = f10980b[0];
            f10978E.f11006b = m26968a(f11000v);
            return f10978E;
        } else if (m26967a(w, v, f10981c)) {
            f10978E.f11005a = f10981c[0];
            f10978E.f11006b = m26968a(f11001w);
            return f10978E;
        } else if (m26967a(w, v, f10982d)) {
            f10978E.f11005a = f10982d[0];
            f10978E.f11006b = m26968a(f11002x);
            return f10978E;
        } else if (m26967a(w, v, f10983e)) {
            f10978E.f11005a = f10983e[0];
            f10978E.f11006b = m26968a(f11003y);
            return f10978E;
        } else if (m26967a(w, v, f10984f)) {
            f10978E.f11005a = f10984f[0];
            f10978E.f11006b = m26968a(f11004z);
            return f10978E;
        } else if (m26967a(w, v, f10985g)) {
            f10978E.f11005a = f10985g[0];
            f10978E.f11006b = m26968a(f10974A);
            return f10978E;
        } else if (m26967a(w, v, f10986h)) {
            f10978E.f11005a = f10986h[0];
            f10978E.f11006b = m26968a(f10975B);
            return f10978E;
        } else if (m26967a(w, v, f10987i)) {
            f10978E.f11005a = f10987i[0];
            f10978E.f11006b = m26968a(f10976C);
            return f10978E;
        } else {
            if (m26967a(w, v, f10988j)) {
                f10978E.f11005a = f10988j[0];
            } else if (m26967a(w, v, f10989k)) {
                f10978E.f11005a = f10989k[0];
            } else if (m26967a(w, v, f10990l)) {
                f10978E.f11005a = f10990l[0];
            } else if (m26967a(w, v, f10991m)) {
                f10978E.f11005a = f10991m[0];
            } else if (m26967a(w, v, f10992n)) {
                f10978E.f11005a = f10992n[0];
            } else if (m26967a(w, v, f10993o)) {
                f10978E.f11005a = f10993o[0];
            } else if (m26967a(w, v, f10994p)) {
                f10978E.f11005a = f10994p[0];
            } else if (m26967a(w, v, f10995q)) {
                f10978E.f11005a = f10995q[0];
            } else if (m26967a(w, v, f10996r)) {
                f10978E.f11005a = f10996r[0];
            } else if (m26967a(w, v, f10997s)) {
                f10978E.f11005a = f10997s[0];
            } else if (m26967a(w, v, f10998t)) {
                f10978E.f11005a = f10998t[0];
            } else {
                f10978E.f11005a = v;
            }
            f10978E.f11006b = m26968a("");
            return f10978E;
        }
    }

    /* renamed from: a */
    private static boolean m26967a(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    private static String m26942v() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: w */
    private static String m26941w() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: a */
    private static String m26968a(String str) {
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            str2 = m26965b(str);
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
    private static String m26965b(String str) {
        String c = m26963c(str);
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        String d = m26961d(str);
        return (TextUtils.isEmpty(d) && Build.VERSION.SDK_INT < 28) ? m26959e(str) : d;
    }

    /* renamed from: c */
    private static String m26963c(String str) {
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
    private static String m26961d(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: e */
    private static String m26959e(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* compiled from: RomUtils.java */
    /* renamed from: com.blankj.utilcode.util.am$a */
    /* loaded from: classes.dex */
    public static class C1682a {

        /* renamed from: a */
        private String f11005a;

        /* renamed from: b */
        private String f11006b;

        /* renamed from: a */
        public String m26940a() {
            return this.f11005a;
        }

        /* renamed from: b */
        public String m26937b() {
            return this.f11006b;
        }

        public String toString() {
            return "RomInfo{name=" + this.f11005a + ", version=" + this.f11006b + C1493g.f10008d;
        }
    }
}

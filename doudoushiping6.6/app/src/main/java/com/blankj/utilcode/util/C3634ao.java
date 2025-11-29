package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.youdao.sdk.app.C17324e;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* renamed from: com.blankj.utilcode.util.ao */
/* loaded from: classes2.dex */
public final class C3634ao {

    /* renamed from: A */
    private static final String f10922A = "ro.build.MiFavor_version";

    /* renamed from: B */
    private static final String f10923B = "ro.rom.version";

    /* renamed from: C */
    private static final String f10924C = "ro.build.rom.id";

    /* renamed from: D */
    private static final String f10925D = "unknown";

    /* renamed from: u */
    private static final String f10947u = "ro.build.version.emui";

    /* renamed from: v */
    private static final String f10948v = "ro.vivo.os.build.display.id";

    /* renamed from: w */
    private static final String f10949w = "ro.build.version.incremental";

    /* renamed from: x */
    private static final String f10950x = "ro.build.version.opporom";

    /* renamed from: y */
    private static final String f10951y = "ro.letv.release.version";

    /* renamed from: z */
    private static final String f10952z = "ro.build.uiversion";

    /* renamed from: a */
    private static final String[] f10927a = {"huawei"};

    /* renamed from: b */
    private static final String[] f10928b = {"vivo"};

    /* renamed from: c */
    private static final String[] f10929c = {"xiaomi"};

    /* renamed from: d */
    private static final String[] f10930d = {C17324e.f55076a};

    /* renamed from: e */
    private static final String[] f10931e = {"leeco", "letv"};

    /* renamed from: f */
    private static final String[] f10932f = {"360", "qiku"};

    /* renamed from: g */
    private static final String[] f10933g = {"zte"};

    /* renamed from: h */
    private static final String[] f10934h = {"oneplus"};

    /* renamed from: i */
    private static final String[] f10935i = {"nubia"};

    /* renamed from: j */
    private static final String[] f10936j = {"coolpad", "yulong"};

    /* renamed from: k */
    private static final String[] f10937k = {"lg", "lge"};

    /* renamed from: l */
    private static final String[] f10938l = {"google"};

    /* renamed from: m */
    private static final String[] f10939m = {"samsung"};

    /* renamed from: n */
    private static final String[] f10940n = {"meizu"};

    /* renamed from: o */
    private static final String[] f10941o = {"lenovo"};

    /* renamed from: p */
    private static final String[] f10942p = {"smartisan"};

    /* renamed from: q */
    private static final String[] f10943q = {"htc"};

    /* renamed from: r */
    private static final String[] f10944r = {"sony"};

    /* renamed from: s */
    private static final String[] f10945s = {"gionee", "amigo"};

    /* renamed from: t */
    private static final String[] f10946t = {"motorola"};

    /* renamed from: E */
    private static C3635a f10926E = null;

    private C3634ao() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m59198a() {
        return f10927a[0].equals(m59172u().f10953a);
    }

    /* renamed from: b */
    public static boolean m59195b() {
        return f10928b[0].equals(m59172u().f10953a);
    }

    /* renamed from: c */
    public static boolean m59193c() {
        return f10929c[0].equals(m59172u().f10953a);
    }

    /* renamed from: d */
    public static boolean m59191d() {
        return f10930d[0].equals(m59172u().f10953a);
    }

    /* renamed from: e */
    public static boolean m59189e() {
        return f10931e[0].equals(m59172u().f10953a);
    }

    /* renamed from: f */
    public static boolean m59187f() {
        return f10932f[0].equals(m59172u().f10953a);
    }

    /* renamed from: g */
    public static boolean m59186g() {
        return f10933g[0].equals(m59172u().f10953a);
    }

    /* renamed from: h */
    public static boolean m59185h() {
        return f10934h[0].equals(m59172u().f10953a);
    }

    /* renamed from: i */
    public static boolean m59184i() {
        return f10935i[0].equals(m59172u().f10953a);
    }

    /* renamed from: j */
    public static boolean m59183j() {
        return f10936j[0].equals(m59172u().f10953a);
    }

    /* renamed from: k */
    public static boolean m59182k() {
        return f10937k[0].equals(m59172u().f10953a);
    }

    /* renamed from: l */
    public static boolean m59181l() {
        return f10938l[0].equals(m59172u().f10953a);
    }

    /* renamed from: m */
    public static boolean m59180m() {
        return f10939m[0].equals(m59172u().f10953a);
    }

    /* renamed from: n */
    public static boolean m59179n() {
        return f10940n[0].equals(m59172u().f10953a);
    }

    /* renamed from: o */
    public static boolean m59178o() {
        return f10941o[0].equals(m59172u().f10953a);
    }

    /* renamed from: p */
    public static boolean m59177p() {
        return f10942p[0].equals(m59172u().f10953a);
    }

    /* renamed from: q */
    public static boolean m59176q() {
        return f10943q[0].equals(m59172u().f10953a);
    }

    /* renamed from: r */
    public static boolean m59175r() {
        return f10944r[0].equals(m59172u().f10953a);
    }

    /* renamed from: s */
    public static boolean m59174s() {
        return f10945s[0].equals(m59172u().f10953a);
    }

    /* renamed from: t */
    public static boolean m59173t() {
        return f10946t[0].equals(m59172u().f10953a);
    }

    /* renamed from: u */
    public static C3635a m59172u() {
        C3635a aVar = f10926E;
        if (aVar != null) {
            return aVar;
        }
        f10926E = new C3635a();
        String w = m59170w();
        String v = m59171v();
        if (m59196a(w, v, f10927a)) {
            f10926E.f10953a = f10927a[0];
            String a = m59197a(f10947u);
            String[] split = a.split(AbstractC17582d.f55805a);
            if (split.length > 1) {
                f10926E.f10954b = split[1];
            } else {
                f10926E.f10954b = a;
            }
            return f10926E;
        } else if (m59196a(w, v, f10928b)) {
            f10926E.f10953a = f10928b[0];
            f10926E.f10954b = m59197a(f10948v);
            return f10926E;
        } else if (m59196a(w, v, f10929c)) {
            f10926E.f10953a = f10929c[0];
            f10926E.f10954b = m59197a(f10949w);
            return f10926E;
        } else if (m59196a(w, v, f10930d)) {
            f10926E.f10953a = f10930d[0];
            f10926E.f10954b = m59197a(f10950x);
            return f10926E;
        } else if (m59196a(w, v, f10931e)) {
            f10926E.f10953a = f10931e[0];
            f10926E.f10954b = m59197a(f10951y);
            return f10926E;
        } else if (m59196a(w, v, f10932f)) {
            f10926E.f10953a = f10932f[0];
            f10926E.f10954b = m59197a(f10952z);
            return f10926E;
        } else if (m59196a(w, v, f10933g)) {
            f10926E.f10953a = f10933g[0];
            f10926E.f10954b = m59197a(f10922A);
            return f10926E;
        } else if (m59196a(w, v, f10934h)) {
            f10926E.f10953a = f10934h[0];
            f10926E.f10954b = m59197a(f10923B);
            return f10926E;
        } else if (m59196a(w, v, f10935i)) {
            f10926E.f10953a = f10935i[0];
            f10926E.f10954b = m59197a(f10924C);
            return f10926E;
        } else {
            if (m59196a(w, v, f10936j)) {
                f10926E.f10953a = f10936j[0];
            } else if (m59196a(w, v, f10937k)) {
                f10926E.f10953a = f10937k[0];
            } else if (m59196a(w, v, f10938l)) {
                f10926E.f10953a = f10938l[0];
            } else if (m59196a(w, v, f10939m)) {
                f10926E.f10953a = f10939m[0];
            } else if (m59196a(w, v, f10940n)) {
                f10926E.f10953a = f10940n[0];
            } else if (m59196a(w, v, f10941o)) {
                f10926E.f10953a = f10941o[0];
            } else if (m59196a(w, v, f10942p)) {
                f10926E.f10953a = f10942p[0];
            } else if (m59196a(w, v, f10943q)) {
                f10926E.f10953a = f10943q[0];
            } else if (m59196a(w, v, f10944r)) {
                f10926E.f10953a = f10944r[0];
            } else if (m59196a(w, v, f10945s)) {
                f10926E.f10953a = f10945s[0];
            } else if (m59196a(w, v, f10946t)) {
                f10926E.f10953a = f10946t[0];
            } else {
                f10926E.f10953a = v;
            }
            f10926E.f10954b = m59197a("");
            return f10926E;
        }
    }

    /* renamed from: a */
    private static boolean m59196a(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    private static String m59171v() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: w */
    private static String m59170w() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: a */
    private static String m59197a(String str) {
        String b = !TextUtils.isEmpty(str) ? m59194b(str) : "";
        if (TextUtils.isEmpty(b) || b.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    b = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(b) ? "unknown" : b;
    }

    /* renamed from: b */
    private static String m59194b(String str) {
        String c = m59192c(str);
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        String d = m59190d(str);
        return (TextUtils.isEmpty(d) && Build.VERSION.SDK_INT < 28) ? m59188e(str) : d;
    }

    /* renamed from: c */
    private static String m59192c(String str) {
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
    private static String m59190d(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: e */
    private static String m59188e(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: com.blankj.utilcode.util.ao$a */
    /* loaded from: classes2.dex */
    public static class C3635a {

        /* renamed from: a */
        private String f10953a;

        /* renamed from: b */
        private String f10954b;

        /* renamed from: a */
        public String m59169a() {
            return this.f10953a;
        }

        /* renamed from: b */
        public String m59166b() {
            return this.f10954b;
        }

        public String toString() {
            return "RomInfo{name=" + this.f10953a + ", version=" + this.f10954b + C2794j.f5766d;
        }
    }
}

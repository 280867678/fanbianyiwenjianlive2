package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* renamed from: com.blankj.utilcode.util.r */
/* loaded from: classes.dex */
public final class C3491r {

    /* renamed from: a */
    private static final String[] f13968a = {"huawei"};

    /* renamed from: b */
    private static final String[] f13969b = {"vivo"};

    /* renamed from: c */
    private static final String[] f13970c = {"xiaomi"};

    /* renamed from: d */
    private static final String[] f13971d = {"oppo"};

    /* renamed from: e */
    private static final String[] f13972e = {"leeco", "letv"};

    /* renamed from: f */
    private static final String[] f13973f = {"360", "qiku"};

    /* renamed from: g */
    private static final String[] f13974g = {"zte"};

    /* renamed from: h */
    private static final String[] f13975h = {"oneplus"};

    /* renamed from: i */
    private static final String[] f13976i = {"nubia"};

    /* renamed from: j */
    private static final String[] f13977j = {"coolpad", "yulong"};

    /* renamed from: k */
    private static final String[] f13978k = {"lg", "lge"};

    /* renamed from: l */
    private static final String[] f13979l = {"google"};

    /* renamed from: m */
    private static final String[] f13980m = {"samsung"};

    /* renamed from: n */
    private static final String[] f13981n = {"meizu"};

    /* renamed from: o */
    private static final String[] f13982o = {"lenovo"};

    /* renamed from: p */
    private static final String[] f13983p = {"smartisan", "deltainno"};

    /* renamed from: q */
    private static final String[] f13984q = {"htc"};

    /* renamed from: r */
    private static final String[] f13985r = {"sony"};

    /* renamed from: s */
    private static final String[] f13986s = {"gionee", "amigo"};

    /* renamed from: t */
    private static final String[] f13987t = {"motorola"};

    /* renamed from: u */
    private static C3492a f13988u = null;

    /* renamed from: com.blankj.utilcode.util.r$a */
    /* loaded from: classes.dex */
    public static class C3492a {

        /* renamed from: a */
        private String f13989a;

        /* renamed from: b */
        private String f13990b;

        public String toString() {
            return "RomInfo{name=" + this.f13989a + ", version=" + this.f13990b + "}";
        }
    }

    /* renamed from: a */
    private static String m15150a() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: b */
    private static String m15149b() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: c */
    public static C3492a m15148c() {
        C3492a c3492a;
        C3492a c3492a2;
        String str;
        C3492a c3492a3 = f13988u;
        if (c3492a3 != null) {
            return c3492a3;
        }
        f13988u = new C3492a();
        String m15150a = m15150a();
        String m15149b = m15149b();
        String[] strArr = f13968a;
        if (m15142i(m15150a, m15149b, strArr)) {
            f13988u.f13989a = strArr[0];
            String m15147d = m15147d("ro.build.version.emui");
            String[] split = m15147d.split("_");
            if (split.length > 1) {
                f13988u.f13990b = split[1];
            } else {
                f13988u.f13990b = m15147d;
            }
            return f13988u;
        }
        String[] strArr2 = f13969b;
        if (m15142i(m15150a, m15149b, strArr2)) {
            f13988u.f13989a = strArr2[0];
            c3492a2 = f13988u;
            str = "ro.vivo.os.build.display.id";
        } else {
            String[] strArr3 = f13970c;
            if (m15142i(m15150a, m15149b, strArr3)) {
                f13988u.f13989a = strArr3[0];
                c3492a2 = f13988u;
                str = "ro.build.version.incremental";
            } else {
                String[] strArr4 = f13971d;
                if (m15142i(m15150a, m15149b, strArr4)) {
                    f13988u.f13989a = strArr4[0];
                    c3492a2 = f13988u;
                    str = "ro.build.version.opporom";
                } else {
                    String[] strArr5 = f13972e;
                    if (m15142i(m15150a, m15149b, strArr5)) {
                        f13988u.f13989a = strArr5[0];
                        c3492a2 = f13988u;
                        str = "ro.letv.release.version";
                    } else {
                        String[] strArr6 = f13973f;
                        if (m15142i(m15150a, m15149b, strArr6)) {
                            f13988u.f13989a = strArr6[0];
                            c3492a2 = f13988u;
                            str = "ro.build.uiversion";
                        } else {
                            String[] strArr7 = f13974g;
                            if (m15142i(m15150a, m15149b, strArr7)) {
                                f13988u.f13989a = strArr7[0];
                                c3492a2 = f13988u;
                                str = "ro.build.MiFavor_version";
                            } else {
                                String[] strArr8 = f13975h;
                                if (m15142i(m15150a, m15149b, strArr8)) {
                                    f13988u.f13989a = strArr8[0];
                                    c3492a2 = f13988u;
                                    str = "ro.rom.version";
                                } else {
                                    String[] strArr9 = f13976i;
                                    if (m15142i(m15150a, m15149b, strArr9)) {
                                        f13988u.f13989a = strArr9[0];
                                        c3492a2 = f13988u;
                                        str = "ro.build.rom.id";
                                    } else {
                                        String[] strArr10 = f13977j;
                                        if (m15142i(m15150a, m15149b, strArr10)) {
                                            c3492a = f13988u;
                                            m15149b = strArr10[0];
                                        } else {
                                            String[] strArr11 = f13978k;
                                            if (m15142i(m15150a, m15149b, strArr11)) {
                                                c3492a = f13988u;
                                                m15149b = strArr11[0];
                                            } else {
                                                String[] strArr12 = f13979l;
                                                if (m15142i(m15150a, m15149b, strArr12)) {
                                                    c3492a = f13988u;
                                                    m15149b = strArr12[0];
                                                } else {
                                                    String[] strArr13 = f13980m;
                                                    if (m15142i(m15150a, m15149b, strArr13)) {
                                                        c3492a = f13988u;
                                                        m15149b = strArr13[0];
                                                    } else {
                                                        String[] strArr14 = f13981n;
                                                        if (m15142i(m15150a, m15149b, strArr14)) {
                                                            c3492a = f13988u;
                                                            m15149b = strArr14[0];
                                                        } else {
                                                            String[] strArr15 = f13982o;
                                                            if (m15142i(m15150a, m15149b, strArr15)) {
                                                                c3492a = f13988u;
                                                                m15149b = strArr15[0];
                                                            } else {
                                                                String[] strArr16 = f13983p;
                                                                if (m15142i(m15150a, m15149b, strArr16)) {
                                                                    c3492a = f13988u;
                                                                    m15149b = strArr16[0];
                                                                } else {
                                                                    String[] strArr17 = f13984q;
                                                                    if (m15142i(m15150a, m15149b, strArr17)) {
                                                                        c3492a = f13988u;
                                                                        m15149b = strArr17[0];
                                                                    } else {
                                                                        String[] strArr18 = f13985r;
                                                                        if (m15142i(m15150a, m15149b, strArr18)) {
                                                                            c3492a = f13988u;
                                                                            m15149b = strArr18[0];
                                                                        } else {
                                                                            String[] strArr19 = f13986s;
                                                                            if (m15142i(m15150a, m15149b, strArr19)) {
                                                                                c3492a = f13988u;
                                                                                m15149b = strArr19[0];
                                                                            } else {
                                                                                String[] strArr20 = f13987t;
                                                                                if (m15142i(m15150a, m15149b, strArr20)) {
                                                                                    c3492a = f13988u;
                                                                                    m15149b = strArr20[0];
                                                                                } else {
                                                                                    c3492a = f13988u;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        c3492a.f13989a = m15149b;
                                        c3492a2 = f13988u;
                                        str = "";
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        c3492a2.f13990b = m15147d(str);
        return f13988u;
    }

    /* renamed from: d */
    private static String m15147d(String str) {
        String m15146e = !TextUtils.isEmpty(str) ? m15146e(str) : "";
        if (TextUtils.isEmpty(m15146e) || m15146e.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    m15146e = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(m15146e) ? "unknown" : m15146e;
    }

    /* renamed from: e */
    private static String m15146e(String str) {
        String m15144g = m15144g(str);
        if (!TextUtils.isEmpty(m15144g)) {
            return m15144g;
        }
        String m15143h = m15143h(str);
        return (TextUtils.isEmpty(m15143h) && Build.VERSION.SDK_INT < 28) ? m15145f(str) : m15143h;
    }

    /* renamed from: f */
    private static String m15145f(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: g */
    private static String m15144g(String str) {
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
        } catch (Throwable th) {
            th = th;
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
        } catch (Throwable th2) {
            th = th2;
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

    /* renamed from: h */
    private static String m15143h(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: i */
    private static boolean m15142i(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }
}

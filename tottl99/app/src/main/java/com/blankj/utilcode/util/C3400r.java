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
public final class C3400r {

    /* renamed from: a */
    private static final String[] f13789a = {"huawei"};

    /* renamed from: b */
    private static final String[] f13790b = {"vivo"};

    /* renamed from: c */
    private static final String[] f13791c = {"xiaomi"};

    /* renamed from: d */
    private static final String[] f13792d = {"oppo"};

    /* renamed from: e */
    private static final String[] f13793e = {"leeco", "letv"};

    /* renamed from: f */
    private static final String[] f13794f = {"360", "qiku"};

    /* renamed from: g */
    private static final String[] f13795g = {"zte"};

    /* renamed from: h */
    private static final String[] f13796h = {"oneplus"};

    /* renamed from: i */
    private static final String[] f13797i = {"nubia"};

    /* renamed from: j */
    private static final String[] f13798j = {"coolpad", "yulong"};

    /* renamed from: k */
    private static final String[] f13799k = {"lg", "lge"};

    /* renamed from: l */
    private static final String[] f13800l = {"google"};

    /* renamed from: m */
    private static final String[] f13801m = {"samsung"};

    /* renamed from: n */
    private static final String[] f13802n = {"meizu"};

    /* renamed from: o */
    private static final String[] f13803o = {"lenovo"};

    /* renamed from: p */
    private static final String[] f13804p = {"smartisan", "deltainno"};

    /* renamed from: q */
    private static final String[] f13805q = {"htc"};

    /* renamed from: r */
    private static final String[] f13806r = {"sony"};

    /* renamed from: s */
    private static final String[] f13807s = {"gionee", "amigo"};

    /* renamed from: t */
    private static final String[] f13808t = {"motorola"};

    /* renamed from: u */
    private static C3401a f13809u = null;

    /* renamed from: com.blankj.utilcode.util.r$a */
    /* loaded from: classes.dex */
    public static class C3401a {

        /* renamed from: a */
        private String f13810a;

        /* renamed from: b */
        private String f13811b;

        public String toString() {
            return "RomInfo{name=" + this.f13810a + ", version=" + this.f13811b + "}";
        }
    }

    /* renamed from: a */
    private static String m15587a() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: b */
    private static String m15588b() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: c */
    public static C3401a m15589c() {
        C3401a c3401a;
        C3401a c3401a2;
        String str;
        C3401a c3401a3 = f13809u;
        if (c3401a3 != null) {
            return c3401a3;
        }
        f13809u = new C3401a();
        String m15587a = m15587a();
        String m15588b = m15588b();
        String[] strArr = f13789a;
        if (m15595i(m15587a, m15588b, strArr)) {
            f13809u.f13810a = strArr[0];
            String m15590d = m15590d("ro.build.version.emui");
            String[] split = m15590d.split("_");
            if (split.length > 1) {
                f13809u.f13811b = split[1];
            } else {
                f13809u.f13811b = m15590d;
            }
            return f13809u;
        }
        String[] strArr2 = f13790b;
        if (m15595i(m15587a, m15588b, strArr2)) {
            f13809u.f13810a = strArr2[0];
            c3401a2 = f13809u;
            str = "ro.vivo.os.build.display.id";
        } else {
            String[] strArr3 = f13791c;
            if (m15595i(m15587a, m15588b, strArr3)) {
                f13809u.f13810a = strArr3[0];
                c3401a2 = f13809u;
                str = "ro.build.version.incremental";
            } else {
                String[] strArr4 = f13792d;
                if (m15595i(m15587a, m15588b, strArr4)) {
                    f13809u.f13810a = strArr4[0];
                    c3401a2 = f13809u;
                    str = "ro.build.version.opporom";
                } else {
                    String[] strArr5 = f13793e;
                    if (m15595i(m15587a, m15588b, strArr5)) {
                        f13809u.f13810a = strArr5[0];
                        c3401a2 = f13809u;
                        str = "ro.letv.release.version";
                    } else {
                        String[] strArr6 = f13794f;
                        if (m15595i(m15587a, m15588b, strArr6)) {
                            f13809u.f13810a = strArr6[0];
                            c3401a2 = f13809u;
                            str = "ro.build.uiversion";
                        } else {
                            String[] strArr7 = f13795g;
                            if (m15595i(m15587a, m15588b, strArr7)) {
                                f13809u.f13810a = strArr7[0];
                                c3401a2 = f13809u;
                                str = "ro.build.MiFavor_version";
                            } else {
                                String[] strArr8 = f13796h;
                                if (m15595i(m15587a, m15588b, strArr8)) {
                                    f13809u.f13810a = strArr8[0];
                                    c3401a2 = f13809u;
                                    str = "ro.rom.version";
                                } else {
                                    String[] strArr9 = f13797i;
                                    if (m15595i(m15587a, m15588b, strArr9)) {
                                        f13809u.f13810a = strArr9[0];
                                        c3401a2 = f13809u;
                                        str = "ro.build.rom.id";
                                    } else {
                                        String[] strArr10 = f13798j;
                                        if (m15595i(m15587a, m15588b, strArr10)) {
                                            c3401a = f13809u;
                                            m15588b = strArr10[0];
                                        } else {
                                            String[] strArr11 = f13799k;
                                            if (m15595i(m15587a, m15588b, strArr11)) {
                                                c3401a = f13809u;
                                                m15588b = strArr11[0];
                                            } else {
                                                String[] strArr12 = f13800l;
                                                if (m15595i(m15587a, m15588b, strArr12)) {
                                                    c3401a = f13809u;
                                                    m15588b = strArr12[0];
                                                } else {
                                                    String[] strArr13 = f13801m;
                                                    if (m15595i(m15587a, m15588b, strArr13)) {
                                                        c3401a = f13809u;
                                                        m15588b = strArr13[0];
                                                    } else {
                                                        String[] strArr14 = f13802n;
                                                        if (m15595i(m15587a, m15588b, strArr14)) {
                                                            c3401a = f13809u;
                                                            m15588b = strArr14[0];
                                                        } else {
                                                            String[] strArr15 = f13803o;
                                                            if (m15595i(m15587a, m15588b, strArr15)) {
                                                                c3401a = f13809u;
                                                                m15588b = strArr15[0];
                                                            } else {
                                                                String[] strArr16 = f13804p;
                                                                if (m15595i(m15587a, m15588b, strArr16)) {
                                                                    c3401a = f13809u;
                                                                    m15588b = strArr16[0];
                                                                } else {
                                                                    String[] strArr17 = f13805q;
                                                                    if (m15595i(m15587a, m15588b, strArr17)) {
                                                                        c3401a = f13809u;
                                                                        m15588b = strArr17[0];
                                                                    } else {
                                                                        String[] strArr18 = f13806r;
                                                                        if (m15595i(m15587a, m15588b, strArr18)) {
                                                                            c3401a = f13809u;
                                                                            m15588b = strArr18[0];
                                                                        } else {
                                                                            String[] strArr19 = f13807s;
                                                                            if (m15595i(m15587a, m15588b, strArr19)) {
                                                                                c3401a = f13809u;
                                                                                m15588b = strArr19[0];
                                                                            } else {
                                                                                String[] strArr20 = f13808t;
                                                                                if (m15595i(m15587a, m15588b, strArr20)) {
                                                                                    c3401a = f13809u;
                                                                                    m15588b = strArr20[0];
                                                                                } else {
                                                                                    c3401a = f13809u;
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
                                        c3401a.f13810a = m15588b;
                                        c3401a2 = f13809u;
                                        str = "";
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        c3401a2.f13811b = m15590d(str);
        return f13809u;
    }

    /* renamed from: d */
    private static String m15590d(String str) {
        String m15591e = !TextUtils.isEmpty(str) ? m15591e(str) : "";
        if (TextUtils.isEmpty(m15591e) || m15591e.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    m15591e = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(m15591e) ? "unknown" : m15591e;
    }

    /* renamed from: e */
    private static String m15591e(String str) {
        String m15593g = m15593g(str);
        if (!TextUtils.isEmpty(m15593g)) {
            return m15593g;
        }
        String m15594h = m15594h(str);
        return (TextUtils.isEmpty(m15594h) && Build.VERSION.SDK_INT < 28) ? m15592f(str) : m15594h;
    }

    /* renamed from: f */
    private static String m15592f(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: g */
    private static String m15593g(String str) {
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
    private static String m15594h(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: i */
    private static boolean m15595i(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }
}

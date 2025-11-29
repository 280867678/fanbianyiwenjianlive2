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
public final class C3418r {

    /* renamed from: a */
    private static final String[] f13795a = {"huawei"};

    /* renamed from: b */
    private static final String[] f13796b = {"vivo"};

    /* renamed from: c */
    private static final String[] f13797c = {"xiaomi"};

    /* renamed from: d */
    private static final String[] f13798d = {"oppo"};

    /* renamed from: e */
    private static final String[] f13799e = {"leeco", "letv"};

    /* renamed from: f */
    private static final String[] f13800f = {"360", "qiku"};

    /* renamed from: g */
    private static final String[] f13801g = {"zte"};

    /* renamed from: h */
    private static final String[] f13802h = {"oneplus"};

    /* renamed from: i */
    private static final String[] f13803i = {"nubia"};

    /* renamed from: j */
    private static final String[] f13804j = {"coolpad", "yulong"};

    /* renamed from: k */
    private static final String[] f13805k = {"lg", "lge"};

    /* renamed from: l */
    private static final String[] f13806l = {"google"};

    /* renamed from: m */
    private static final String[] f13807m = {"samsung"};

    /* renamed from: n */
    private static final String[] f13808n = {"meizu"};

    /* renamed from: o */
    private static final String[] f13809o = {"lenovo"};

    /* renamed from: p */
    private static final String[] f13810p = {"smartisan", "deltainno"};

    /* renamed from: q */
    private static final String[] f13811q = {"htc"};

    /* renamed from: r */
    private static final String[] f13812r = {"sony"};

    /* renamed from: s */
    private static final String[] f13813s = {"gionee", "amigo"};

    /* renamed from: t */
    private static final String[] f13814t = {"motorola"};

    /* renamed from: u */
    private static C3419a f13815u = null;

    /* renamed from: com.blankj.utilcode.util.r$a */
    /* loaded from: classes.dex */
    public static class C3419a {

        /* renamed from: a */
        private String f13816a;

        /* renamed from: b */
        private String f13817b;

        public String toString() {
            return "RomInfo{name=" + this.f13816a + ", version=" + this.f13817b + "}";
        }
    }

    /* renamed from: a */
    private static String m14239a() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: b */
    private static String m14238b() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: c */
    public static C3419a m14237c() {
        C3419a c3419a;
        C3419a c3419a2;
        String str;
        C3419a c3419a3 = f13815u;
        if (c3419a3 != null) {
            return c3419a3;
        }
        f13815u = new C3419a();
        String m14239a = m14239a();
        String m14238b = m14238b();
        String[] strArr = f13795a;
        if (m14231i(m14239a, m14238b, strArr)) {
            f13815u.f13816a = strArr[0];
            String m14236d = m14236d("ro.build.version.emui");
            String[] split = m14236d.split("_");
            if (split.length > 1) {
                f13815u.f13817b = split[1];
            } else {
                f13815u.f13817b = m14236d;
            }
            return f13815u;
        }
        String[] strArr2 = f13796b;
        if (m14231i(m14239a, m14238b, strArr2)) {
            f13815u.f13816a = strArr2[0];
            c3419a2 = f13815u;
            str = "ro.vivo.os.build.display.id";
        } else {
            String[] strArr3 = f13797c;
            if (m14231i(m14239a, m14238b, strArr3)) {
                f13815u.f13816a = strArr3[0];
                c3419a2 = f13815u;
                str = "ro.build.version.incremental";
            } else {
                String[] strArr4 = f13798d;
                if (m14231i(m14239a, m14238b, strArr4)) {
                    f13815u.f13816a = strArr4[0];
                    c3419a2 = f13815u;
                    str = "ro.build.version.opporom";
                } else {
                    String[] strArr5 = f13799e;
                    if (m14231i(m14239a, m14238b, strArr5)) {
                        f13815u.f13816a = strArr5[0];
                        c3419a2 = f13815u;
                        str = "ro.letv.release.version";
                    } else {
                        String[] strArr6 = f13800f;
                        if (m14231i(m14239a, m14238b, strArr6)) {
                            f13815u.f13816a = strArr6[0];
                            c3419a2 = f13815u;
                            str = "ro.build.uiversion";
                        } else {
                            String[] strArr7 = f13801g;
                            if (m14231i(m14239a, m14238b, strArr7)) {
                                f13815u.f13816a = strArr7[0];
                                c3419a2 = f13815u;
                                str = "ro.build.MiFavor_version";
                            } else {
                                String[] strArr8 = f13802h;
                                if (m14231i(m14239a, m14238b, strArr8)) {
                                    f13815u.f13816a = strArr8[0];
                                    c3419a2 = f13815u;
                                    str = "ro.rom.version";
                                } else {
                                    String[] strArr9 = f13803i;
                                    if (m14231i(m14239a, m14238b, strArr9)) {
                                        f13815u.f13816a = strArr9[0];
                                        c3419a2 = f13815u;
                                        str = "ro.build.rom.id";
                                    } else {
                                        String[] strArr10 = f13804j;
                                        if (m14231i(m14239a, m14238b, strArr10)) {
                                            c3419a = f13815u;
                                            m14238b = strArr10[0];
                                        } else {
                                            String[] strArr11 = f13805k;
                                            if (m14231i(m14239a, m14238b, strArr11)) {
                                                c3419a = f13815u;
                                                m14238b = strArr11[0];
                                            } else {
                                                String[] strArr12 = f13806l;
                                                if (m14231i(m14239a, m14238b, strArr12)) {
                                                    c3419a = f13815u;
                                                    m14238b = strArr12[0];
                                                } else {
                                                    String[] strArr13 = f13807m;
                                                    if (m14231i(m14239a, m14238b, strArr13)) {
                                                        c3419a = f13815u;
                                                        m14238b = strArr13[0];
                                                    } else {
                                                        String[] strArr14 = f13808n;
                                                        if (m14231i(m14239a, m14238b, strArr14)) {
                                                            c3419a = f13815u;
                                                            m14238b = strArr14[0];
                                                        } else {
                                                            String[] strArr15 = f13809o;
                                                            if (m14231i(m14239a, m14238b, strArr15)) {
                                                                c3419a = f13815u;
                                                                m14238b = strArr15[0];
                                                            } else {
                                                                String[] strArr16 = f13810p;
                                                                if (m14231i(m14239a, m14238b, strArr16)) {
                                                                    c3419a = f13815u;
                                                                    m14238b = strArr16[0];
                                                                } else {
                                                                    String[] strArr17 = f13811q;
                                                                    if (m14231i(m14239a, m14238b, strArr17)) {
                                                                        c3419a = f13815u;
                                                                        m14238b = strArr17[0];
                                                                    } else {
                                                                        String[] strArr18 = f13812r;
                                                                        if (m14231i(m14239a, m14238b, strArr18)) {
                                                                            c3419a = f13815u;
                                                                            m14238b = strArr18[0];
                                                                        } else {
                                                                            String[] strArr19 = f13813s;
                                                                            if (m14231i(m14239a, m14238b, strArr19)) {
                                                                                c3419a = f13815u;
                                                                                m14238b = strArr19[0];
                                                                            } else {
                                                                                String[] strArr20 = f13814t;
                                                                                if (m14231i(m14239a, m14238b, strArr20)) {
                                                                                    c3419a = f13815u;
                                                                                    m14238b = strArr20[0];
                                                                                } else {
                                                                                    c3419a = f13815u;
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
                                        c3419a.f13816a = m14238b;
                                        c3419a2 = f13815u;
                                        str = "";
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        c3419a2.f13817b = m14236d(str);
        return f13815u;
    }

    /* renamed from: d */
    private static String m14236d(String str) {
        String m14235e = !TextUtils.isEmpty(str) ? m14235e(str) : "";
        if (TextUtils.isEmpty(m14235e) || m14235e.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    m14235e = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(m14235e) ? "unknown" : m14235e;
    }

    /* renamed from: e */
    private static String m14235e(String str) {
        String m14233g = m14233g(str);
        if (!TextUtils.isEmpty(m14233g)) {
            return m14233g;
        }
        String m14232h = m14232h(str);
        return (TextUtils.isEmpty(m14232h) && Build.VERSION.SDK_INT < 28) ? m14234f(str) : m14232h;
    }

    /* renamed from: f */
    private static String m14234f(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: g */
    private static String m14233g(String str) {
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
    private static String m14232h(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: i */
    private static boolean m14231i(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }
}

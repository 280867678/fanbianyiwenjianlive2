package com.p381uc.crashsdk.p382a;

import android.os.Process;
import com.p381uc.crashsdk.C6392a;
import com.p381uc.crashsdk.C6402b;
import com.p381uc.crashsdk.C6405e;
import com.p381uc.crashsdk.C6411g;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Locale;

/* renamed from: com.uc.crashsdk.a.d */
/* loaded from: classes.dex */
public class C6396d {

    /* renamed from: a */
    static final /* synthetic */ boolean f23631a = true;

    /* renamed from: b */
    private static boolean f23632b = true;

    /* renamed from: d */
    private static boolean f23634d = false;

    /* renamed from: e */
    private static String f23635e = "hsdk";

    /* renamed from: f */
    private static String f23636f = "alid ";

    /* renamed from: g */
    private static String f23637g;

    /* renamed from: i */
    private static String f23639i;

    /* renamed from: c */
    private static final Object f23633c = new Object();

    /* renamed from: h */
    private static final Object f23638h = new Object();

    /* renamed from: a */
    private static StringBuilder m27586a(StringBuilder sb, String str, String str2) {
        if (sb.length() > 0) {
            sb.append("`");
        }
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb;
    }

    /* renamed from: a */
    public static void m27587a() {
        C6398f.m27602a(0, new RunnableC6397e(500), C6402b.m27699H() ? 900000L : 90000L);
    }

    /* renamed from: a */
    public static void m27588a(int i) {
        if (i != 500) {
            if (!f23631a) {
                throw new AssertionError();
            }
            return;
        }
        synchronized (f23633c) {
            f23637g = null;
            m27589a(!C6402b.m27697F());
            if (C6399g.m27626b(f23637g)) {
                C6400h.m27650a(f23637g);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083 A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m27589a(boolean z) {
        int i;
        boolean z2;
        String str;
        String str2;
        if (f23634d) {
            return false;
        }
        f23634d = !z;
        if ((C6392a.f23601b.equals("2.0") && C6402b.m27738c(536870912)) || !C6402b.m27692A()) {
            return false;
        }
        String m27752n = C6402b.m27752n();
        String m27569a = C6394b.m27569a(m27752n);
        String str3 = null;
        long j = 0;
        if (C6399g.m27626b(m27569a)) {
            String[] split = m27569a.split(" ", 4);
            if (split.length == 3) {
                str3 = split[0];
                j = C6399g.m27606a(split[1], false);
                i = (int) C6399g.m27606a(split[2], false);
                f23632b = true;
                if (System.currentTimeMillis() - j < 259200000) {
                    if (!"o".equals(str3)) {
                        if ("2".equals(str3)) {
                            f23632b = false;
                        } else if (SdkVersion.MINI_VERSION.equals(str3)) {
                            f23632b = false;
                        }
                    }
                    z2 = false;
                    if (z2 || z) {
                        return true;
                    }
                    if (i == Process.myPid()) {
                        return false;
                    }
                    f23637g = "per";
                    String m27595g = m27595g();
                    if (m27595g == null || !m27595g.contains("retcode=")) {
                        f23637g = m27595g == null ? "ner" : "ser";
                        return false;
                    }
                    if (m27595g.contains("retcode=0")) {
                        f23632b = true;
                        str = "o";
                        str2 = "aus";
                    } else {
                        f23632b = false;
                        if (SdkVersion.MINI_VERSION.equals(str3)) {
                            str = "2";
                            str2 = "auf2";
                        } else {
                            str = SdkVersion.MINI_VERSION;
                            str2 = "auf1";
                        }
                    }
                    f23637g = str2;
                    C6394b.m27571a(m27752n, String.format(Locale.US, "%s %d %d", str, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(Process.myPid())));
                    if (C6399g.m27626b(m27595g)) {
                        for (String str4 : m27595g.split("`", 30)) {
                            String[] split2 = str4.split("=", 2);
                            if (split2.length == 2) {
                                String trim = split2[0].trim();
                                String trim2 = split2[1].trim();
                                boolean z3 = C6399g.m27626b(trim2) && trim2.startsWith("http");
                                if ("logurl".equals(trim)) {
                                    if (z3) {
                                        C6405e.m27844b(trim2);
                                    }
                                } else if ("staturl".equals(trim)) {
                                    if (z3) {
                                        C6400h.m27661b(trim2);
                                    }
                                } else if ("policyurl".equals(trim)) {
                                    if (z3) {
                                        synchronized (f23638h) {
                                            f23639i = trim2;
                                            C6394b.m27571a(C6402b.m27748j(), trim2 + "\n");
                                        }
                                    } else {
                                        continue;
                                    }
                                } else if ("logpolicy".equals(trim)) {
                                    C6405e.m27853c(trim2);
                                }
                            }
                        }
                    }
                    return true;
                }
                z2 = true;
                if (z2) {
                }
                return true;
            }
        }
        i = 0;
        f23632b = true;
        if (System.currentTimeMillis() - j < 259200000) {
        }
        z2 = true;
        if (z2) {
        }
        return true;
    }

    /* renamed from: b */
    public static String m27590b() {
        try {
            return "inv" + f23636f + "cras" + f23635e;
        } catch (Throwable th) {
            C6399g.m27625b(th);
            return "";
        }
    }

    /* renamed from: c */
    public static void m27591c() {
        synchronized (f23638h) {
            f23639i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static byte[] m27592d() {
        return new byte[]{6, 0, 23, 8};
    }

    /* renamed from: e */
    public static boolean m27593e() {
        if (!C6405e.m27782F() && !C6402b.m27703L()) {
            m27589a(true);
            return f23632b;
        }
        return true;
    }

    /* renamed from: f */
    private static String m27594f() {
        String str = f23639i;
        if (C6399g.m27621a(str)) {
            synchronized (f23638h) {
                String str2 = "https://errlog.umeng.com";
                if (C6411g.m27967P()) {
                    str2 = "https://errlogos.umeng.com";
                }
                str = C6399g.m27609a(C6402b.m27748j(), str2 + "/api/crashsdk/validate", true);
                f23639i = str;
            }
        }
        return str;
    }

    /* renamed from: g */
    private static String m27595g() {
        byte[] bArr;
        String m27594f;
        byte[] m27579a;
        byte[] bArr2;
        StringBuilder sb = new StringBuilder();
        m27586a(sb, "platform", C6411g.m27994e());
        m27586a(sb, "pkgname", C6392a.f23600a);
        m27586a(sb, UMModuleRegister.PROCESS, C6405e.m27879h());
        m27586a(sb, "version", C6392a.m27530a());
        m27586a(sb, "cver", "3.3.1.1");
        m27586a(sb, "ctag", "release");
        m27586a(sb, "inter", C6411g.m27967P() ? "true" : "false");
        m27586a(sb, C6448am.f24061x, "android");
        String sb2 = sb.toString();
        byte[] bArr3 = new byte[16];
        C6395c.m27574a(bArr3, 0, C6400h.m27677j());
        C6395c.m27574a(bArr3, 4, C6395c.m27577a());
        C6395c.m27574a(bArr3, 8, m27592d());
        C6395c.m27574a(bArr3, 12, C6392a.m27551f());
        try {
            bArr = C6395c.m27582a(sb2.getBytes(), bArr3, true);
        } catch (Throwable th) {
            C6399g.m27616a(th);
            bArr = null;
        }
        if (bArr == null || (m27594f = m27594f()) == null || (m27579a = C6395c.m27579a(m27594f, bArr, false)) == null) {
            return null;
        }
        try {
            bArr2 = C6395c.m27582a(m27579a, bArr3, false);
        } catch (Throwable th2) {
            C6399g.m27616a(th2);
            bArr2 = null;
        }
        if (bArr2 == null) {
            return null;
        }
        return new String(bArr2);
    }
}

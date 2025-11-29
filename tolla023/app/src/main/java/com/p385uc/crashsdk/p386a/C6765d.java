package com.p385uc.crashsdk.p386a;

import android.os.Process;
import com.p385uc.crashsdk.C6761a;
import com.p385uc.crashsdk.C6771b;
import com.p385uc.crashsdk.C6774e;
import com.p385uc.crashsdk.C6780g;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Locale;

/* renamed from: com.uc.crashsdk.a.d */
/* loaded from: classes.dex */
public class C6765d {

    /* renamed from: a */
    static final /* synthetic */ boolean f26546a = true;

    /* renamed from: b */
    private static boolean f26547b = true;

    /* renamed from: d */
    private static boolean f26549d = false;

    /* renamed from: e */
    private static String f26550e = "hsdk";

    /* renamed from: f */
    private static String f26551f = "alid ";

    /* renamed from: g */
    private static String f26552g;

    /* renamed from: i */
    private static String f26554i;

    /* renamed from: c */
    private static final Object f26548c = new Object();

    /* renamed from: h */
    private static final Object f26553h = new Object();

    /* renamed from: a */
    private static StringBuilder m4645a(StringBuilder sb, String str, String str2) {
        if (sb.length() > 0) {
            sb.append("`");
        }
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb;
    }

    /* renamed from: a */
    public static void m4647a() {
        C6767f.m4633a(0, new RunnableC6766e(500), C6771b.m4534H() ? 900000L : 90000L);
    }

    /* renamed from: a */
    public static void m4646a(int i) {
        if (i != 500) {
            if (!f26546a) {
                throw new AssertionError();
            }
            return;
        }
        synchronized (f26548c) {
            f26552g = null;
            m4644a(!C6771b.m4536F());
            if (C6768g.m4608b(f26552g)) {
                C6769h.m4583a(f26552g);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083 A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m4644a(boolean z) {
        int i;
        boolean z2;
        String str;
        String str2;
        if (f26549d) {
            return false;
        }
        f26549d = !z;
        if ((C6761a.f26516b.equals("2.0") && C6771b.m4496c(536870912)) || !C6771b.m4541A()) {
            return false;
        }
        String m4481n = C6771b.m4481n();
        String m4664a = C6763b.m4664a(m4481n);
        String str3 = null;
        long j = 0;
        if (C6768g.m4608b(m4664a)) {
            String[] split = m4664a.split(" ", 4);
            if (split.length == 3) {
                str3 = split[0];
                j = C6768g.m4615a(split[1], false);
                i = (int) C6768g.m4615a(split[2], false);
                f26547b = true;
                if (System.currentTimeMillis() - j < 259200000) {
                    if (!"o".equals(str3)) {
                        if ("2".equals(str3)) {
                            f26547b = false;
                        } else if (SdkVersion.MINI_VERSION.equals(str3)) {
                            f26547b = false;
                        }
                    }
                    z2 = false;
                    if (z2 || z) {
                        return true;
                    }
                    if (i == Process.myPid()) {
                        return false;
                    }
                    f26552g = "per";
                    String m4638g = m4638g();
                    if (m4638g == null || !m4638g.contains("retcode=")) {
                        f26552g = m4638g == null ? "ner" : "ser";
                        return false;
                    }
                    if (m4638g.contains("retcode=0")) {
                        f26547b = true;
                        str = "o";
                        str2 = "aus";
                    } else {
                        f26547b = false;
                        if (SdkVersion.MINI_VERSION.equals(str3)) {
                            str = "2";
                            str2 = "auf2";
                        } else {
                            str = SdkVersion.MINI_VERSION;
                            str2 = "auf1";
                        }
                    }
                    f26552g = str2;
                    C6763b.m4663a(m4481n, String.format(Locale.US, "%s %d %d", str, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(Process.myPid())));
                    if (C6768g.m4608b(m4638g)) {
                        for (String str4 : m4638g.split("`", 30)) {
                            String[] split2 = str4.split("=", 2);
                            if (split2.length == 2) {
                                String trim = split2[0].trim();
                                String trim2 = split2[1].trim();
                                boolean z3 = C6768g.m4608b(trim2) && trim2.startsWith("http");
                                if ("logurl".equals(trim)) {
                                    if (z3) {
                                        C6774e.m4387b(trim2);
                                    }
                                } else if ("staturl".equals(trim)) {
                                    if (z3) {
                                        C6769h.m4571b(trim2);
                                    }
                                } else if ("policyurl".equals(trim)) {
                                    if (z3) {
                                        synchronized (f26553h) {
                                            f26554i = trim2;
                                            C6763b.m4663a(C6771b.m4485j(), trim2 + "\n");
                                        }
                                    } else {
                                        continue;
                                    }
                                } else if ("logpolicy".equals(trim)) {
                                    C6774e.m4378c(trim2);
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
        f26547b = true;
        if (System.currentTimeMillis() - j < 259200000) {
        }
        z2 = true;
        if (z2) {
        }
        return true;
    }

    /* renamed from: b */
    public static String m4643b() {
        try {
            return "inv" + f26551f + "cras" + f26550e;
        } catch (Throwable th) {
            C6768g.m4607b(th);
            return "";
        }
    }

    /* renamed from: c */
    public static void m4642c() {
        synchronized (f26553h) {
            f26554i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static byte[] m4641d() {
        return new byte[]{6, 0, 23, 8};
    }

    /* renamed from: e */
    public static boolean m4640e() {
        if (!C6774e.m4451F() && !C6771b.m4530L()) {
            m4644a(true);
            return f26547b;
        }
        return true;
    }

    /* renamed from: f */
    private static String m4639f() {
        String str = f26554i;
        if (C6768g.m4617a(str)) {
            synchronized (f26553h) {
                String str2 = "https://errlog.umeng.com";
                if (C6780g.m4266P()) {
                    str2 = "https://errlogos.umeng.com";
                }
                str = C6768g.m4616a(C6771b.m4485j(), str2 + "/api/crashsdk/validate", true);
                f26554i = str;
            }
        }
        return str;
    }

    /* renamed from: g */
    private static String m4638g() {
        byte[] bArr;
        String m4639f;
        byte[] m4656a;
        byte[] bArr2;
        StringBuilder sb = new StringBuilder();
        m4645a(sb, "platform", C6780g.m4239e());
        m4645a(sb, "pkgname", C6761a.f26515a);
        m4645a(sb, UMModuleRegister.PROCESS, C6774e.m4355h());
        m4645a(sb, "version", C6761a.m4707a());
        m4645a(sb, "cver", "3.3.1.1");
        m4645a(sb, "ctag", "release");
        m4645a(sb, "inter", C6780g.m4266P() ? "true" : "false");
        m4645a(sb, C6817am.f26980x, "android");
        String sb2 = sb.toString();
        byte[] bArr3 = new byte[16];
        C6764c.m4654a(bArr3, 0, C6769h.m4556j());
        C6764c.m4654a(bArr3, 4, C6764c.m4659a());
        C6764c.m4654a(bArr3, 8, m4641d());
        C6764c.m4654a(bArr3, 12, C6761a.m4682f());
        try {
            bArr = C6764c.m4651a(sb2.getBytes(), bArr3, true);
        } catch (Throwable th) {
            C6768g.m4613a(th);
            bArr = null;
        }
        if (bArr == null || (m4639f = m4639f()) == null || (m4656a = C6764c.m4656a(m4639f, bArr, false)) == null) {
            return null;
        }
        try {
            bArr2 = C6764c.m4651a(m4656a, bArr3, false);
        } catch (Throwable th2) {
            C6768g.m4613a(th2);
            bArr2 = null;
        }
        if (bArr2 == null) {
            return null;
        }
        return new String(bArr2);
    }
}

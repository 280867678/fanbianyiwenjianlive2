package com.p380uc.crashsdk.p381a;

import android.os.Process;
import com.p380uc.crashsdk.C6419a;
import com.p380uc.crashsdk.C6429b;
import com.p380uc.crashsdk.C6432e;
import com.p380uc.crashsdk.C6438g;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Locale;

/* renamed from: com.uc.crashsdk.a.d */
/* loaded from: classes.dex */
public class C6423d {

    /* renamed from: a */
    static final /* synthetic */ boolean f25788a = true;

    /* renamed from: b */
    private static boolean f25789b = true;

    /* renamed from: d */
    private static boolean f25791d = false;

    /* renamed from: e */
    private static String f25792e = "hsdk";

    /* renamed from: f */
    private static String f25793f = "alid ";

    /* renamed from: g */
    private static String f25794g;

    /* renamed from: i */
    private static String f25796i;

    /* renamed from: c */
    private static final Object f25790c = new Object();

    /* renamed from: h */
    private static final Object f25795h = new Object();

    /* renamed from: a */
    private static StringBuilder m4516a(StringBuilder sb, String str, String str2) {
        if (sb.length() > 0) {
            sb.append("`");
        }
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb;
    }

    /* renamed from: a */
    public static void m4518a() {
        C6425f.m4504a(0, new RunnableC6424e(500), C6429b.m4405H() ? 900000L : 90000L);
    }

    /* renamed from: a */
    public static void m4517a(int i) {
        if (i != 500) {
            if (!f25788a) {
                throw new AssertionError();
            }
            return;
        }
        synchronized (f25790c) {
            f25794g = null;
            m4515a(!C6429b.m4407F());
            if (C6426g.m4479b(f25794g)) {
                C6427h.m4454a(f25794g);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083 A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m4515a(boolean z) {
        int i;
        boolean z2;
        String str;
        String str2;
        if (f25791d) {
            return false;
        }
        f25791d = !z;
        if ((C6419a.f25758b.equals("2.0") && C6429b.m4367c(536870912)) || !C6429b.m4412A()) {
            return false;
        }
        String m4352n = C6429b.m4352n();
        String m4535a = C6421b.m4535a(m4352n);
        String str3 = null;
        long j = 0;
        if (C6426g.m4479b(m4535a)) {
            String[] split = m4535a.split(" ", 4);
            if (split.length == 3) {
                str3 = split[0];
                j = C6426g.m4486a(split[1], false);
                i = (int) C6426g.m4486a(split[2], false);
                f25789b = true;
                if (System.currentTimeMillis() - j < 259200000) {
                    if (!"o".equals(str3)) {
                        if ("2".equals(str3)) {
                            f25789b = false;
                        } else if (SdkVersion.MINI_VERSION.equals(str3)) {
                            f25789b = false;
                        }
                    }
                    z2 = false;
                    if (z2 || z) {
                        return true;
                    }
                    if (i == Process.myPid()) {
                        return false;
                    }
                    f25794g = "per";
                    String m4509g = m4509g();
                    if (m4509g == null || !m4509g.contains("retcode=")) {
                        f25794g = m4509g == null ? "ner" : "ser";
                        return false;
                    }
                    if (m4509g.contains("retcode=0")) {
                        f25789b = true;
                        str = "o";
                        str2 = "aus";
                    } else {
                        f25789b = false;
                        if (SdkVersion.MINI_VERSION.equals(str3)) {
                            str = "2";
                            str2 = "auf2";
                        } else {
                            str = SdkVersion.MINI_VERSION;
                            str2 = "auf1";
                        }
                    }
                    f25794g = str2;
                    C6421b.m4534a(m4352n, String.format(Locale.US, "%s %d %d", str, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(Process.myPid())));
                    if (C6426g.m4479b(m4509g)) {
                        for (String str4 : m4509g.split("`", 30)) {
                            String[] split2 = str4.split("=", 2);
                            if (split2.length == 2) {
                                String trim = split2[0].trim();
                                String trim2 = split2[1].trim();
                                boolean z3 = C6426g.m4479b(trim2) && trim2.startsWith("http");
                                if ("logurl".equals(trim)) {
                                    if (z3) {
                                        C6432e.m4258b(trim2);
                                    }
                                } else if ("staturl".equals(trim)) {
                                    if (z3) {
                                        C6427h.m4442b(trim2);
                                    }
                                } else if ("policyurl".equals(trim)) {
                                    if (z3) {
                                        synchronized (f25795h) {
                                            f25796i = trim2;
                                            C6421b.m4534a(C6429b.m4356j(), trim2 + "\n");
                                        }
                                    } else {
                                        continue;
                                    }
                                } else if ("logpolicy".equals(trim)) {
                                    C6432e.m4249c(trim2);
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
        f25789b = true;
        if (System.currentTimeMillis() - j < 259200000) {
        }
        z2 = true;
        if (z2) {
        }
        return true;
    }

    /* renamed from: b */
    public static String m4514b() {
        try {
            return "inv" + f25793f + "cras" + f25792e;
        } catch (Throwable th) {
            C6426g.m4478b(th);
            return "";
        }
    }

    /* renamed from: c */
    public static void m4513c() {
        synchronized (f25795h) {
            f25796i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static byte[] m4512d() {
        return new byte[]{6, 0, 23, 8};
    }

    /* renamed from: e */
    public static boolean m4511e() {
        if (!C6432e.m4322F() && !C6429b.m4401L()) {
            m4515a(true);
            return f25789b;
        }
        return true;
    }

    /* renamed from: f */
    private static String m4510f() {
        String str = f25796i;
        if (C6426g.m4488a(str)) {
            synchronized (f25795h) {
                String str2 = "https://errlog.umeng.com";
                if (C6438g.m4137P()) {
                    str2 = "https://errlogos.umeng.com";
                }
                str = C6426g.m4487a(C6429b.m4356j(), str2 + "/api/crashsdk/validate", true);
                f25796i = str;
            }
        }
        return str;
    }

    /* renamed from: g */
    private static String m4509g() {
        byte[] bArr;
        String m4510f;
        byte[] m4527a;
        byte[] bArr2;
        StringBuilder sb = new StringBuilder();
        m4516a(sb, "platform", C6438g.m4110e());
        m4516a(sb, "pkgname", C6419a.f25757a);
        m4516a(sb, UMModuleRegister.PROCESS, C6432e.m4226h());
        m4516a(sb, "version", C6419a.m4578a());
        m4516a(sb, "cver", "3.3.1.1");
        m4516a(sb, "ctag", "release");
        m4516a(sb, "inter", C6438g.m4137P() ? "true" : "false");
        m4516a(sb, C6475am.f26222x, "android");
        String sb2 = sb.toString();
        byte[] bArr3 = new byte[16];
        C6422c.m4525a(bArr3, 0, C6427h.m4427j());
        C6422c.m4525a(bArr3, 4, C6422c.m4530a());
        C6422c.m4525a(bArr3, 8, m4512d());
        C6422c.m4525a(bArr3, 12, C6419a.m4553f());
        try {
            bArr = C6422c.m4522a(sb2.getBytes(), bArr3, true);
        } catch (Throwable th) {
            C6426g.m4484a(th);
            bArr = null;
        }
        if (bArr == null || (m4510f = m4510f()) == null || (m4527a = C6422c.m4527a(m4510f, bArr, false)) == null) {
            return null;
        }
        try {
            bArr2 = C6422c.m4522a(m4527a, bArr3, false);
        } catch (Throwable th2) {
            C6426g.m4484a(th2);
            bArr2 = null;
        }
        if (bArr2 == null) {
            return null;
        }
        return new String(bArr2);
    }
}

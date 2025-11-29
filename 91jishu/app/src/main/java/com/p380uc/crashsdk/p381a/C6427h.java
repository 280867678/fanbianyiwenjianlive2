package com.p380uc.crashsdk.p381a;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.p380uc.crashsdk.C6419a;
import com.p380uc.crashsdk.C6429b;
import com.p380uc.crashsdk.C6432e;
import com.p380uc.crashsdk.C6438g;
import com.p380uc.crashsdk.JNIBridge;
import com.p380uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.a.h */
/* loaded from: classes.dex */
public class C6427h {

    /* renamed from: a */
    static final /* synthetic */ boolean f25819a = true;

    /* renamed from: b */
    private static final Object f25820b = new Object();

    /* renamed from: c */
    private static final Map<String, String> f25821c = new HashMap();

    /* renamed from: d */
    private static int f25822d = 0;

    /* renamed from: e */
    private static final Map<String, C6428a> f25823e = new HashMap();

    /* renamed from: f */
    private static final Object f25824f = new Object();

    /* renamed from: g */
    private static final Object f25825g = new Object();

    /* renamed from: h */
    private static final SparseArray<String> f25826h = new SparseArray<>();

    /* renamed from: i */
    private static boolean f25827i = false;

    /* renamed from: j */
    private static boolean f25828j = false;

    /* renamed from: k */
    private static final Object f25829k = new Object();

    /* renamed from: l */
    private static String f25830l = null;

    /* renamed from: com.uc.crashsdk.a.h$a */
    /* loaded from: classes.dex */
    public static class C6428a {

        /* renamed from: a */
        long f25831a = 0;

        /* renamed from: b */
        int f25832b = 0;

        /* renamed from: c */
        Map<String, String> f25833c = new HashMap();

        /* renamed from: d */
        private String f25834d;

        /* renamed from: e */
        private boolean f25835e;

        /* renamed from: f */
        private boolean f25836f;

        C6428a(String str, boolean z, boolean z2) {
            this.f25835e = false;
            this.f25836f = false;
            this.f25834d = str;
            this.f25835e = z;
            this.f25836f = z2;
        }

        /* renamed from: d */
        private long m4413d(String str) {
            return C6426g.m4486a(m4419a(str), true);
        }

        /* renamed from: a */
        final String m4419a(String str) {
            return this.f25833c.get(str);
        }

        /* renamed from: a */
        final String m4416a(boolean z, boolean z2, boolean z3) {
            String format;
            if (this.f25834d == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            if (z) {
                C6427h.m4439b(sb, "lt", "uc");
                C6427h.m4439b(sb, "pre", C6438g.m4110e());
                C6427h.m4439b(sb, "pkg", C6419a.f25757a);
                C6427h.m4439b(sb, "rom", Build.VERSION.RELEASE);
                C6427h.m4439b(sb, "brd", Build.BRAND);
                C6427h.m4439b(sb, "model", Build.MODEL);
                C6427h.m4450a(sb, "sdk", Build.VERSION.SDK_INT);
                C6427h.m4439b(sb, C6475am.f26221w, C6432e.m4241e());
                C6427h.m4439b(sb, "hdw", C6432e.m4236f());
                long m4422o = C6427h.m4422o();
                C6427h.m4450a(sb, "ram", m4422o);
                C6427h.m4439b(sb, "aram", C6427h.m4458a(m4422o));
                C6427h.m4439b(sb, "cver", "3.3.1.1");
                C6427h.m4439b(sb, "cseq", "210916105822");
                C6427h.m4439b(sb, "ctag", "release");
                C6427h.m4439b(sb, "aver", C6419a.m4578a());
                C6427h.m4439b(sb, "ver", C6438g.m4135R());
                C6427h.m4439b(sb, "sver", C6438g.m4134S());
                C6427h.m4439b(sb, "seq", C6438g.m4133T());
                C6427h.m4439b(sb, "grd", C6429b.m4412A() ? "fg" : "bg");
                C6427h.m4439b(sb, C6475am.f26222x, "android");
                C6427h.m4439b(sb, "dn", C6432e.m4206q());
                String m4127Z = C6438g.m4127Z();
                if (TextUtils.isEmpty(m4127Z)) {
                    m4127Z = C6432e.m4206q();
                }
                C6427h.m4439b(sb, "k_uid", m4127Z);
                String m4118aa = C6438g.m4118aa();
                if (!TextUtils.isEmpty(m4118aa)) {
                    C6427h.m4439b(sb, "k_channel", m4118aa);
                }
                sb.append("\n");
            }
            C6427h.m4439b(sb, "lt", this.f25834d);
            C6427h.m4448a(sb, this.f25833c);
            if (this.f25835e && !z2) {
                long j = this.f25831a;
                if (j != 0) {
                    C6427h.m4439b(sb, "up", String.valueOf(j));
                }
                if (z3) {
                    format = String.format(Locale.US, "%d", Integer.valueOf(Process.myPid()));
                } else {
                    int i = this.f25832b;
                    if (i != 0) {
                        format = String.format(Locale.US, "%d", Integer.valueOf(i));
                    }
                }
                C6427h.m4439b(sb, "pid", format);
            }
            sb.append("\n");
            return sb.toString();
        }

        /* renamed from: a */
        final void m4418a(String str, long j) {
            long m4413d = m4413d(str) + j;
            if (m4413d <= 100) {
                j = m4413d < 0 ? 0L : m4413d;
            }
            m4417a(str, String.valueOf(j));
        }

        /* renamed from: a */
        final void m4417a(String str, String str2) {
            this.f25833c.put(str, str2);
        }

        /* renamed from: a */
        final boolean m4420a(C6428a c6428a) {
            if (!this.f25836f) {
                C6420a.m4540a("crashsdk", String.format(Locale.US, "WaItem '%s' is not mergable!", this.f25834d), null);
                return false;
            }
            for (String str : c6428a.f25833c.keySet()) {
                if (!str.startsWith("c_")) {
                    long m4413d = c6428a.m4413d(str);
                    if (m4413d != 0) {
                        if (m4413d < 100) {
                            m4418a(str, m4413d);
                        }
                    }
                }
                m4417a(str, c6428a.m4419a(str));
            }
            return true;
        }

        /* renamed from: b */
        final String m4415b(String str) {
            String m4419a = m4419a(str);
            return m4419a == null ? "" : m4419a;
        }

        /* renamed from: c */
        final boolean m4414c(String str) {
            if (C6426g.m4488a(str)) {
                return false;
            }
            String str2 = null;
            long j = 0;
            HashMap hashMap = new HashMap();
            Map m4436c = C6427h.m4436c(str);
            int i = 0;
            for (String str3 : m4436c.keySet()) {
                String str4 = (String) m4436c.get(str3);
                if (str3.equals("lt")) {
                    str2 = str4;
                } else if (this.f25835e && str3.equals("up")) {
                    j = C6426g.m4486a(str4, true);
                } else if (!this.f25835e || !str3.equals("pid")) {
                    hashMap.put(str3, str4);
                } else {
                    i = (int) C6426g.m4486a(str4, true);
                }
            }
            String str5 = this.f25834d;
            if (str5 != null && !str5.equals(str2)) {
                return false;
            }
            this.f25831a = j;
            this.f25832b = i;
            this.f25834d = str2;
            this.f25833c = hashMap;
            return true;
        }
    }

    /* renamed from: a */
    static /* synthetic */ String m4458a(long j) {
        if (j < 524288) {
            return "512M";
        }
        return String.format(Locale.US, "%dG", Long.valueOf(((j / IjkMediaMeta.AV_CH_SIDE_RIGHT) + 512) / IjkMediaMeta.AV_CH_SIDE_RIGHT));
    }

    /* renamed from: a */
    private static StringBuilder m4455a(Iterable<C6428a> iterable, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        boolean z3 = true;
        for (C6428a c6428a : iterable) {
            if (z3) {
                sb.append(c6428a.m4416a(z, z, z2));
                z3 = false;
            } else {
                sb.append(c6428a.m4416a(false, z, z2));
            }
        }
        return sb;
    }

    /* renamed from: a */
    private static ArrayList<C6428a> m4456a(File file, String str, int i) {
        ArrayList<String> m4493a = C6426g.m4493a(file, i);
        ArrayList<C6428a> arrayList = new ArrayList<>();
        Iterator<String> it = m4493a.iterator();
        while (it.hasNext()) {
            C6428a c6428a = new C6428a(str, false, false);
            if (c6428a.m4414c(it.next())) {
                arrayList.add(c6428a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m4463a() {
        m4462a(0, C6429b.m4405H() ? 700000L : 70000L);
    }

    /* renamed from: a */
    private static void m4462a(int i, long j) {
        if (!C6429b.m4407F()) {
            return;
        }
        C6425f.m4504a(0, new RunnableC6424e(302, new Object[]{Integer.valueOf(i)}), j);
    }

    /* renamed from: a */
    private static void m4461a(int i, String str) {
        f25826h.put(i, str);
    }

    /* renamed from: a */
    private static void m4460a(int i, boolean z) {
        if (m4446a(z, "crash rate")) {
            return;
        }
        String str = C6438g.m4132U() + "cr.wa";
        C6429b.m4382a(f25820b, str, new RunnableC6424e(351, new Object[]{str, Integer.valueOf(i)}));
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
        if (r3 == false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca A[Catch: all -> 0x0132, TryCatch #0 {, blocks: (B:19:0x001d, B:21:0x0028, B:23:0x002c, B:24:0x0130, B:27:0x002e, B:29:0x0038, B:31:0x0040, B:32:0x0049, B:34:0x0076, B:36:0x007b, B:43:0x00a4, B:44:0x00ab, B:45:0x00be, B:47:0x00ca, B:51:0x0103, B:52:0x0116, B:53:0x00f9, B:57:0x00b6), top: B:18:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103 A[Catch: all -> 0x0132, TryCatch #0 {, blocks: (B:19:0x001d, B:21:0x0028, B:23:0x002c, B:24:0x0130, B:27:0x002e, B:29:0x0038, B:31:0x0040, B:32:0x0049, B:34:0x0076, B:36:0x007b, B:43:0x00a4, B:44:0x00ab, B:45:0x00be, B:47:0x00ca, B:51:0x0103, B:52:0x0116, B:53:0x00f9, B:57:0x00b6), top: B:18:0x001d }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4459a(int i, Object[] objArr) {
        String str;
        long j;
        boolean m4435c;
        boolean z;
        switch (i) {
            case 301:
                if (!f25819a && objArr == null) {
                    throw new AssertionError();
                }
                m4460a(((Integer) objArr[0]).intValue(), false);
                return;
            case 302:
                if (!f25819a && objArr == null) {
                    throw new AssertionError();
                }
                synchronized (f25820b) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    if (intValue == 0) {
                        if (!f25827i) {
                            f25827i = true;
                        }
                    }
                    if (!C6419a.f25758b.equals("2.0") || !C6429b.m4367c(268435456)) {
                        File file = new File(m4424m());
                        String m4476c = C6426g.m4476c(file);
                        C6428a c6428a = new C6428a("pv", true, true);
                        C6420a.m4541a("wa", "addPvStatImpl, read data: " + m4476c);
                        if (!C6426g.m4488a(m4476c)) {
                            c6428a.m4414c(m4476c);
                        }
                        if (intValue == 0) {
                            C6420a.m4541a("wa", String.format(Locale.US, "Last upload pid is %d", Integer.valueOf(c6428a.f25832b)));
                            if (c6428a.f25832b != Process.myPid()) {
                                z = false;
                                break;
                            } else {
                                z = true;
                                break;
                            }
                        }
                        if (intValue == 0) {
                            c6428a.m4418a("pv", 1L);
                            str = "fjv";
                        } else if (intValue == 1) {
                            str = "hpv";
                        } else {
                            if (intValue == 2) {
                                c6428a.m4418a("pv", 1L);
                                str = "npv";
                            }
                            String m4206q = C6432e.m4206q();
                            j = c6428a.f25831a;
                            if (j != 0) {
                                long currentTimeMillis = System.currentTimeMillis() - j;
                                C6420a.m4541a("wa", String.format(Locale.US, "Upload delta %d s, min interval: %d s", Long.valueOf(currentTimeMillis / 1000), 28800L));
                                if (currentTimeMillis < 28800000) {
                                    m4435c = false;
                                    if (m4435c) {
                                        c6428a.f25833c = new HashMap();
                                        c6428a.f25831a = System.currentTimeMillis();
                                        c6428a.f25832b = Process.myPid();
                                    }
                                    String m4416a = c6428a.m4416a(false, false, true);
                                    C6420a.m4541a("wa", "addPvStatImpl, save data: " + m4416a);
                                    C6426g.m4490a(file, m4416a);
                                }
                            }
                            m4435c = m4435c(m4206q, c6428a.m4416a(true, true, false));
                            if (m4435c) {
                            }
                            String m4416a2 = c6428a.m4416a(false, false, true);
                            C6420a.m4541a("wa", "addPvStatImpl, save data: " + m4416a2);
                            C6426g.m4490a(file, m4416a2);
                        }
                        c6428a.m4418a(str, 1L);
                        String m4206q2 = C6432e.m4206q();
                        j = c6428a.f25831a;
                        if (j != 0) {
                        }
                        m4435c = m4435c(m4206q2, c6428a.m4416a(true, true, false));
                        if (m4435c) {
                        }
                        String m4416a22 = c6428a.m4416a(false, false, true);
                        C6420a.m4541a("wa", "addPvStatImpl, save data: " + m4416a22);
                        C6426g.m4490a(file, m4416a22);
                    } else {
                        C6420a.m4541a("wa", "pv stat is disabled");
                    }
                }
                return;
            case 303:
                m4438b(false);
                return;
            default:
                if (!f25819a) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* renamed from: a */
    private static void m4457a(C6428a c6428a) {
        Map<String, String> map = f25821c;
        synchronized (map) {
            for (String str : map.keySet()) {
                c6428a.m4417a(str, f25821c.get(str));
            }
        }
    }

    /* renamed from: a */
    public static void m4454a(String str) {
        synchronized (f25820b) {
            File file = new File(m4424m());
            C6428a c6428a = new C6428a("pv", true, true);
            String m4476c = C6426g.m4476c(file);
            C6420a.m4541a("wa", "addAuthStat, read data: " + m4476c);
            if (!C6426g.m4488a(m4476c)) {
                c6428a.m4414c(m4476c);
            }
            c6428a.m4418a(str, 1L);
            c6428a.m4418a("aujv", 1L);
            String m4416a = c6428a.m4416a(false, false, false);
            C6420a.m4541a("wa", "addAuthStat, save data: " + m4416a);
            C6426g.m4490a(file, m4416a);
        }
    }

    /* renamed from: a */
    public static void m4453a(String str, int i, int i2) {
        if (!C6438g.m4138O()) {
            return;
        }
        synchronized (f25824f) {
            Map<String, C6428a> map = f25823e;
            C6428a c6428a = map.get(str);
            if (c6428a == null) {
                c6428a = new C6428a("cst", false, true);
                map.put(str, c6428a);
                m4457a(c6428a);
            }
            SparseArray<String> sparseArray = f25826h;
            synchronized (sparseArray) {
                if (sparseArray.size() == 0) {
                    m4461a(100, "pv");
                    m4461a(102, "hpv");
                    m4461a(1, "all");
                    m4461a(2, "afg");
                    m4461a(101, "abg");
                    m4461a(3, "jfg");
                    m4461a(4, "jbg");
                    m4461a(7, "nfg");
                    m4461a(8, "nbg");
                    m4461a(27, "nafg");
                    m4461a(28, "nabg");
                    m4461a(9, "nho");
                    m4461a(10, "uar");
                    m4461a(29, "ulm");
                    m4461a(30, "ukt");
                    m4461a(31, "uet");
                    m4461a(32, "urs");
                    m4461a(11, "ufg");
                    m4461a(12, "ubg");
                    m4461a(40, "anf");
                    m4461a(41, "anb");
                    m4461a(42, "ancf");
                    m4461a(43, "ancb");
                    m4461a(13, "lup");
                    m4461a(14, "luf");
                    m4461a(15, "lef");
                    m4461a(200, "ltf");
                    m4461a(16, "laf");
                    m4461a(22, "lac");
                    m4461a(23, "lau");
                    m4461a(17, "llf");
                    m4461a(18, "lul");
                    m4461a(19, "lub");
                    m4461a(20, "luc");
                    m4461a(21, "luu");
                    m4461a(24, "lzc");
                    m4461a((int) CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT, "lec");
                    m4461a(25, "lrc");
                    m4461a(26, "lss");
                }
            }
            String str2 = sparseArray.get(i);
            if (str2 == null) {
                C6420a.m4540a("crashsdk", "map key is not set with: " + i, null);
            }
            c6428a.m4417a("prc", str);
            if (str2 != null) {
                c6428a.m4417a(str2, String.valueOf(i2));
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m4450a(StringBuilder sb, String str, long j) {
        m4439b(sb, str, String.valueOf(j));
    }

    /* renamed from: a */
    static /* synthetic */ void m4448a(StringBuilder sb, Map map) {
        for (String str : map.keySet()) {
            m4439b(sb, str, (String) map.get(str));
        }
    }

    /* renamed from: a */
    public static void m4447a(boolean z) {
        m4460a(1, z);
    }

    /* renamed from: a */
    public static boolean m4452a(String str, String str2) {
        try {
            String str3 = "c_" + str.replaceAll("[^0-9a-zA-Z-_]", "-");
            String replaceAll = C6426g.m4488a(str2) ? "" : str2.replaceAll("[`=]", "-");
            Map<String, String> map = f25821c;
            synchronized (map) {
                if (map.get(str3) == null) {
                    int i = f25822d;
                    if (i >= 20) {
                        return false;
                    }
                    f25822d = i + 1;
                }
                map.put(str3, replaceAll);
                return true;
            }
        } catch (Throwable th) {
            C6426g.m4484a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m4451a(String str, String str2, boolean z, boolean z2) {
        if (!C6438g.m4138O()) {
            return false;
        }
        return C6429b.m4382a(f25825g, m4423n(), new RunnableC6424e(353, new Object[]{str, str2, Boolean.valueOf(z), Boolean.valueOf(z2)}));
    }

    /* renamed from: a */
    public static boolean m4446a(boolean z, String str) {
        if (!C6429b.f25877d || z || !JNIBridge.nativeIsCrashing()) {
            return false;
        }
        C6420a.m4538b("crashsdk", "Native is crashing, skip stat for " + str);
        return true;
    }

    /* renamed from: b */
    public static void m4445b() {
        m4462a(2, 0L);
    }

    /* renamed from: b */
    private static void m4444b(int i, long j) {
        if (!C6438g.m4138O()) {
            return;
        }
        C6425f.m4504a(1, new RunnableC6424e(301, new Object[]{Integer.valueOf(i)}), j);
    }

    /* renamed from: b */
    public static void m4442b(String str) {
        synchronized (f25829k) {
            f25830l = str;
            String m4355k = C6429b.m4355k();
            C6421b.m4534a(m4355k, str + "\n");
        }
    }

    /* renamed from: b */
    public static void m4439b(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        sb.append("`");
    }

    /* renamed from: b */
    public static void m4438b(boolean z) {
        if (m4446a(z, "crash detail upload")) {
            return;
        }
        String str = C6438g.m4132U() + "dt.wa";
        C6429b.m4382a(f25824f, str, new RunnableC6424e(352, new Object[]{str}));
        String m4423n = m4423n();
        C6429b.m4382a(f25825g, m4423n, new RunnableC6424e(354, new Object[]{m4423n}));
    }

    /* renamed from: b */
    public static boolean m4443b(int i, Object[] objArr) {
        switch (i) {
            case 351:
                if (!f25819a && objArr == null) {
                    throw new AssertionError();
                }
                String str = (String) objArr[0];
                int intValue = ((Integer) objArr[1]).intValue();
                if (intValue == 1) {
                    if (f25828j) {
                        return false;
                    }
                    f25828j = true;
                }
                if (!C6438g.m4129X()) {
                    C6420a.m4541a("wa", "disable crp stat log");
                    return false;
                }
                File file = new File(str);
                ArrayList<C6428a> m4456a = m4456a(file, "crp", 100);
                if (intValue != 4) {
                    C6428a c6428a = new C6428a("crp", false, false);
                    String str2 = SdkVersion.MINI_VERSION;
                    if (intValue == 1) {
                        c6428a.m4417a("et", String.valueOf(C6429b.m4404I()));
                        c6428a.m4417a("ete", String.valueOf(C6429b.m4403J()));
                    } else if (intValue == 3) {
                        c6428a.m4417a("et", str2);
                        c6428a.m4417a("ete", str2);
                    } else if (intValue == 2) {
                        c6428a.m4417a("hpv", str2);
                    }
                    c6428a.m4417a("prc", C6432e.m4226h());
                    if (!C6429b.m4407F()) {
                        str2 = "0";
                    }
                    c6428a.m4417a("imp", str2);
                    m4457a(c6428a);
                    m4456a.add(0, c6428a);
                }
                if (!m4456a.isEmpty()) {
                    boolean m4435c = m4435c(C6432e.m4206q(), m4455a((Iterable<C6428a>) m4456a, true, false).toString());
                    C6426g.m4480b(file);
                    if (!m4435c) {
                        C6426g.m4490a(file, m4455a((Iterable<C6428a>) m4456a, false, true).toString());
                    }
                }
                return true;
            case 352:
                if (!f25819a && objArr == null) {
                    throw new AssertionError();
                }
                return m4433d((String) objArr[0]);
            case 353:
                if (!f25819a && objArr == null) {
                    throw new AssertionError();
                }
                return m4440b((String) objArr[0], (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
            case 354:
                if (!f25819a && objArr == null) {
                    throw new AssertionError();
                }
                File file2 = new File((String) objArr[0]);
                boolean m4435c2 = m4435c(C6432e.m4206q(), m4455a((Iterable<C6428a>) m4456a(file2, "cst", 30), true, false).toString());
                if (m4435c2) {
                    C6426g.m4480b(file2);
                }
                return m4435c2;
            default:
                return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m4441b(String str, String str2) {
        boolean z;
        String sb;
        byte[] m4523a;
        if (C6426g.m4488a(str2)) {
            return true;
        }
        C6420a.m4541a("wa", "Reporting datas: " + str2);
        byte[] bytes = str2.getBytes();
        long currentTimeMillis = System.currentTimeMillis();
        String m4475c = C6426g.m4475c(C6438g.m4110e() + str + currentTimeMillis + "AppChk#2014");
        try {
            m4523a = C6422c.m4523a(bytes, m4475c.substring(m4475c.length() - 16, m4475c.length()).getBytes());
        } catch (Throwable th) {
            C6426g.m4484a(th);
        }
        if (m4523a != null) {
            bytes = m4523a;
            z = true;
            String substring = m4475c.substring(m4475c.length() - 8, m4475c.length());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(!C6438g.m4137P() ? "https://px-intl.ucweb.com" : "https://px.ucweb.com");
            sb2.append("/api/v1/crashtrack/upload?chk=");
            sb2.append(substring);
            sb2.append("&vno=");
            sb2.append(currentTimeMillis);
            sb2.append("&uuid=");
            sb2.append(str);
            sb2.append("&app=");
            sb2.append(C6438g.m4110e());
            if (z) {
                sb2.append("&enc=aes");
            }
            sb = sb2.toString();
            C6420a.m4541a("wa", "url: " + sb);
            if (sb != null) {
                return false;
            }
            byte[] m4527a = C6422c.m4527a(sb, bytes, true);
            if (m4527a == null) {
                C6420a.m4541a("wa", "px response is empty!");
                return false;
            }
            String str3 = new String(m4527a);
            C6420a.m4541a("wa", "px response: " + str3);
            return str3.contains("retcode=0");
        }
        z = false;
        String substring2 = m4475c.substring(m4475c.length() - 8, m4475c.length());
        StringBuilder sb22 = new StringBuilder();
        sb22.append(!C6438g.m4137P() ? "https://px-intl.ucweb.com" : "https://px.ucweb.com");
        sb22.append("/api/v1/crashtrack/upload?chk=");
        sb22.append(substring2);
        sb22.append("&vno=");
        sb22.append(currentTimeMillis);
        sb22.append("&uuid=");
        sb22.append(str);
        sb22.append("&app=");
        sb22.append(C6438g.m4110e());
        if (z) {
        }
        sb = sb22.toString();
        C6420a.m4541a("wa", "url: " + sb);
        if (sb != null) {
        }
    }

    /* renamed from: b */
    private static boolean m4440b(String str, String str2, boolean z, boolean z2) {
        C6428a c6428a;
        File file = new File(m4423n());
        ArrayList<C6428a> m4456a = m4456a(file, "cst", 30);
        String str3 = str + str2;
        Iterator<C6428a> it = m4456a.iterator();
        while (true) {
            if (!it.hasNext()) {
                c6428a = null;
                break;
            }
            c6428a = it.next();
            if (str3.equals(c6428a.m4415b("prc") + c6428a.m4415b("typ"))) {
                break;
            }
        }
        if (c6428a == null) {
            c6428a = new C6428a("cst", false, true);
            c6428a.m4417a("prc", str);
            c6428a.m4417a("typ", str2);
            m4457a(c6428a);
            m4456a.add(c6428a);
        }
        c6428a.m4418a("cnt", 1L);
        if (z) {
            c6428a.m4418a("lim", 1L);
        }
        if (z2) {
            c6428a.m4418a("syu", 1L);
        }
        return C6426g.m4490a(file, m4455a((Iterable<C6428a>) m4456a, false, false).toString());
    }

    /* renamed from: c */
    static /* synthetic */ Map m4436c(String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("`")) {
            if (str2.length() > 1) {
                String[] split2 = str2.split("=", 3);
                if (split2.length == 2) {
                    hashMap.put(split2[0], split2[1]);
                }
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    public static void m4437c() {
        m4462a(3, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0107 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m4435c(String str, String str2) {
        boolean z;
        String m4475c;
        String sb;
        byte[] m4527a;
        byte[] m4523a;
        if (C6426g.m4488a(str2)) {
            return true;
        }
        C6420a.m4541a("wa", "Reporting datas: " + str2);
        byte[] bytes = str2.getBytes();
        try {
            byte[] bArr = new byte[16];
            C6422c.m4525a(bArr, 0, C6422c.m4530a());
            C6422c.m4525a(bArr, 4, m4427j());
            C6422c.m4525a(bArr, 8, C6419a.m4553f());
            C6422c.m4525a(bArr, 12, C6423d.m4512d());
            m4523a = C6422c.m4523a(bytes, bArr);
        } catch (Throwable th) {
            C6426g.m4484a(th);
        }
        if (m4523a != null) {
            bytes = m4523a;
            z = true;
            if (str == null) {
                str = "unknown";
            }
            String str3 = !C6438g.m4137P() ? "4ea4e41a3993" : "28ef1713347d";
            String valueOf = String.valueOf(System.currentTimeMillis());
            m4475c = C6426g.m4475c(str3 + str + valueOf + "AppChk#2014");
            if (m4475c != null) {
                sb = null;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m4421p());
                sb2.append("?chk=");
                sb2.append(m4475c.substring(m4475c.length() - 8, m4475c.length()));
                sb2.append("&vno=");
                sb2.append(valueOf);
                sb2.append("&uuid=");
                sb2.append(str);
                sb2.append("&app=");
                sb2.append(str3);
                if (z) {
                    sb2.append("&enc=aes");
                }
                sb = sb2.toString();
            }
            C6420a.m4541a("wa", "url: " + sb);
            if (sb != null || (m4527a = C6422c.m4527a(sb, bytes, true)) == null) {
                return false;
            }
            String str4 = new String(m4527a);
            C6420a.m4541a("wa", "wa response: " + str4);
            return !str4.contains("retcode=0");
        }
        z = false;
        if (str == null) {
        }
        if (!C6438g.m4137P()) {
        }
        String valueOf2 = String.valueOf(System.currentTimeMillis());
        m4475c = C6426g.m4475c(str3 + str + valueOf2 + "AppChk#2014");
        if (m4475c != null) {
        }
        C6420a.m4541a("wa", "url: " + sb);
        if (sb != null) {
            return false;
        }
        String str42 = new String(m4527a);
        C6420a.m4541a("wa", "wa response: " + str42);
        if (!str42.contains("retcode=0")) {
        }
    }

    /* renamed from: d */
    public static void m4434d() {
        m4444b(2, 2000L);
        m4462a(1, 70000L);
    }

    /* renamed from: d */
    private static boolean m4433d(String str) {
        File file = new File(str);
        Iterator<C6428a> it = m4456a(file, "cst", 30).iterator();
        while (it.hasNext()) {
            C6428a next = it.next();
            String m4419a = next.m4419a("prc");
            if (!C6426g.m4488a(m4419a)) {
                Map<String, C6428a> map = f25823e;
                C6428a c6428a = map.get(m4419a);
                if (c6428a != null) {
                    c6428a.m4420a(next);
                } else {
                    map.put(m4419a, next);
                }
            }
        }
        Map<String, C6428a> map2 = f25823e;
        StringBuilder m4455a = m4455a((Iterable<C6428a>) map2.values(), true, false);
        boolean m4441b = C6438g.m4128Y() ? m4441b(C6432e.m4206q(), m4455a.toString()) : m4435c(C6432e.m4206q(), m4455a.toString());
        C6426g.m4480b(file);
        if (m4441b || C6426g.m4490a(file, m4455a((Iterable<C6428a>) map2.values(), false, true).toString())) {
            map2.clear();
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m4432e() {
        return f25828j;
    }

    /* renamed from: f */
    public static void m4431f() {
        m4444b(1, 2000L);
    }

    /* renamed from: g */
    public static void m4430g() {
        m4444b(3, 0L);
    }

    /* renamed from: h */
    public static void m4429h() {
        m4444b(4, 0L);
    }

    /* renamed from: i */
    public static void m4428i() {
        if (!C6438g.m4138O()) {
            return;
        }
        C6425f.m4505a(1, new RunnableC6424e(303));
    }

    /* renamed from: j */
    public static byte[] m4427j() {
        return new byte[]{Byte.MAX_VALUE, 100, 110, 31};
    }

    /* renamed from: k */
    public static void m4426k() {
        synchronized (f25829k) {
            f25830l = null;
        }
    }

    /* renamed from: m */
    private static String m4424m() {
        return C6438g.m4132U() + "pv.wa";
    }

    /* renamed from: n */
    private static String m4423n() {
        return C6438g.m4132U() + "cdt.wa";
    }

    /* renamed from: o */
    public static long m4422o() {
        Iterator<String> it = C6426g.m4493a(new File("/proc/meminfo"), 2).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (next.contains("MemTotal:")) {
                try {
                    return Long.parseLong(next.replaceAll("\\D+", ""));
                } catch (NumberFormatException e) {
                    C6426g.m4484a(e);
                }
            }
        }
        return 0L;
    }

    /* renamed from: p */
    private static String m4421p() {
        String str = f25830l;
        if (C6426g.m4488a(str)) {
            synchronized (f25829k) {
                String str2 = "https://errlog.umeng.com/api/crashsdk/logcollect";
                if (C6438g.m4137P()) {
                    str2 = "https://errlogos.umeng.com/api/crashsdk/logcollect";
                }
                str = C6426g.m4487a(C6429b.m4355k(), str2, true);
                f25830l = str;
            }
        }
        return str;
    }
}

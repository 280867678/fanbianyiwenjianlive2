package com.p381uc.crashsdk.p382a;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.p381uc.crashsdk.C6392a;
import com.p381uc.crashsdk.C6402b;
import com.p381uc.crashsdk.C6405e;
import com.p381uc.crashsdk.C6411g;
import com.p381uc.crashsdk.JNIBridge;
import com.p381uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.a.h */
/* loaded from: classes.dex */
public class C6400h {

    /* renamed from: a */
    static final /* synthetic */ boolean f23662a = true;

    /* renamed from: b */
    private static final Object f23663b = new Object();

    /* renamed from: c */
    private static final Map<String, String> f23664c = new HashMap();

    /* renamed from: d */
    private static int f23665d = 0;

    /* renamed from: e */
    private static final Map<String, C6401a> f23666e = new HashMap();

    /* renamed from: f */
    private static final Object f23667f = new Object();

    /* renamed from: g */
    private static final Object f23668g = new Object();

    /* renamed from: h */
    private static final SparseArray<String> f23669h = new SparseArray<>();

    /* renamed from: i */
    private static boolean f23670i = false;

    /* renamed from: j */
    private static boolean f23671j = false;

    /* renamed from: k */
    private static final Object f23672k = new Object();

    /* renamed from: l */
    private static String f23673l = null;

    /* renamed from: com.uc.crashsdk.a.h$a */
    /* loaded from: classes.dex */
    public static class C6401a {

        /* renamed from: a */
        long f23674a = 0;

        /* renamed from: b */
        int f23675b = 0;

        /* renamed from: c */
        Map<String, String> f23676c = new HashMap();

        /* renamed from: d */
        private String f23677d;

        /* renamed from: e */
        private boolean f23678e;

        /* renamed from: f */
        private boolean f23679f;

        C6401a(String str, boolean z, boolean z2) {
            this.f23678e = false;
            this.f23679f = false;
            this.f23677d = str;
            this.f23678e = z;
            this.f23679f = z2;
        }

        /* renamed from: d */
        private long m27684d(String str) {
            return C6399g.m27606a(mo23365a(str), true);
        }

        /* renamed from: a */
        final String mo23365a(String str) {
            return this.f23676c.get(str);
        }

        /* renamed from: a */
        final String mo23366a(boolean z, boolean z2, boolean z3) {
            String format;
            if (this.f23677d == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            if (z) {
                C6400h.m27662b(sb, "lt", "uc");
                C6400h.m27662b(sb, "pre", C6411g.m27994e());
                C6400h.m27662b(sb, "pkg", C6392a.f23600a);
                C6400h.m27662b(sb, "rom", Build.VERSION.RELEASE);
                C6400h.m27662b(sb, "brd", Build.BRAND);
                C6400h.m27662b(sb, "model", Build.MODEL);
                C6400h.m27652a(sb, "sdk", Build.VERSION.SDK_INT);
                C6400h.m27662b(sb, C6448am.f24060w, C6405e.m27864e());
                C6400h.m27662b(sb, "hdw", C6405e.m27869f());
                long m27682o = C6400h.m27682o();
                C6400h.m27652a(sb, "ram", m27682o);
                C6400h.m27662b(sb, "aram", C6400h.m27641a(m27682o));
                C6400h.m27662b(sb, "cver", "3.3.1.1");
                C6400h.m27662b(sb, "cseq", "210916105822");
                C6400h.m27662b(sb, "ctag", "release");
                C6400h.m27662b(sb, "aver", C6392a.m27530a());
                C6400h.m27662b(sb, "ver", C6411g.m27969R());
                C6400h.m27662b(sb, "sver", C6411g.m27970S());
                C6400h.m27662b(sb, "seq", C6411g.m27971T());
                C6400h.m27662b(sb, "grd", C6402b.m27692A() ? "fg" : "bg");
                C6400h.m27662b(sb, C6448am.f24061x, "android");
                C6400h.m27662b(sb, "dn", C6405e.m27897q());
                String m27977Z = C6411g.m27977Z();
                if (TextUtils.isEmpty(m27977Z)) {
                    m27977Z = C6405e.m27897q();
                }
                C6400h.m27662b(sb, "k_uid", m27977Z);
                String m27986aa = C6411g.m27986aa();
                if (!TextUtils.isEmpty(m27986aa)) {
                    C6400h.m27662b(sb, "k_channel", m27986aa);
                }
                sb.append("\n");
            }
            C6400h.m27662b(sb, "lt", this.f23677d);
            C6400h.m27654a(sb, this.f23676c);
            if (this.f23678e && !z2) {
                long j = this.f23674a;
                if (j != 0) {
                    C6400h.m27662b(sb, "up", String.valueOf(j));
                }
                if (z3) {
                    format = String.format(Locale.US, "%d", Integer.valueOf(Process.myPid()));
                } else {
                    int i = this.f23675b;
                    if (i != 0) {
                        format = String.format(Locale.US, "%d", Integer.valueOf(i));
                    }
                }
                C6400h.m27662b(sb, "pid", format);
            }
            sb.append("\n");
            return sb.toString();
        }

        /* renamed from: a */
        final void mo23367a(String str, long j) {
            long m27684d = m27684d(str) + j;
            if (m27684d <= 100) {
                j = m27684d < 0 ? 0L : m27684d;
            }
            mo23368a(str, String.valueOf(j));
        }

        /* renamed from: a */
        final void mo23368a(String str, String str2) {
            this.f23676c.put(str, str2);
        }

        /* renamed from: a */
        final boolean mo23369a(C6401a c6401a) {
            if (!this.f23679f) {
                C6393a.m27564a("crashsdk", String.format(Locale.US, "WaItem '%s' is not mergable!", this.f23677d), null);
                return false;
            }
            for (String str : c6401a.f23676c.keySet()) {
                if (!str.startsWith("c_")) {
                    long m27684d = c6401a.m27684d(str);
                    if (m27684d != 0) {
                        if (m27684d < 100) {
                            mo23367a(str, m27684d);
                        }
                    }
                }
                mo23368a(str, c6401a.mo23365a(str));
            }
            return true;
        }

        /* renamed from: b */
        final String mo23370b(String str) {
            String mo23365a = mo23365a(str);
            return mo23365a == null ? "" : mo23365a;
        }

        /* renamed from: c */
        final boolean mo23371c(String str) {
            if (C6399g.m27621a(str)) {
                return false;
            }
            String str2 = null;
            long j = 0;
            HashMap hashMap = new HashMap();
            Map m27667c = C6400h.m27667c(str);
            int i = 0;
            for (String str3 : m27667c.keySet()) {
                String str4 = (String) m27667c.get(str3);
                if (str3.equals("lt")) {
                    str2 = str4;
                } else if (this.f23678e && str3.equals("up")) {
                    j = C6399g.m27606a(str4, true);
                } else if (!this.f23678e || !str3.equals("pid")) {
                    hashMap.put(str3, str4);
                } else {
                    i = (int) C6399g.m27606a(str4, true);
                }
            }
            String str5 = this.f23677d;
            if (str5 != null && !str5.equals(str2)) {
                return false;
            }
            this.f23674a = j;
            this.f23675b = i;
            this.f23677d = str2;
            this.f23676c = hashMap;
            return true;
        }
    }

    /* renamed from: a */
    static /* synthetic */ String m27641a(long j) {
        if (j < 524288) {
            return "512M";
        }
        return String.format(Locale.US, "%dG", Long.valueOf(((j / IjkMediaMeta.AV_CH_SIDE_RIGHT) + 512) / IjkMediaMeta.AV_CH_SIDE_RIGHT));
    }

    /* renamed from: a */
    private static StringBuilder m27642a(Iterable<C6401a> iterable, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        boolean z3 = true;
        for (C6401a c6401a : iterable) {
            if (z3) {
                sb.append(c6401a.mo23366a(z, z, z2));
                z3 = false;
            } else {
                sb.append(c6401a.mo23366a(false, z, z2));
            }
        }
        return sb;
    }

    /* renamed from: a */
    private static ArrayList<C6401a> m27643a(File file, String str, int i) {
        ArrayList<String> m27611a = C6399g.m27611a(file, i);
        ArrayList<C6401a> arrayList = new ArrayList<>();
        Iterator<String> it = m27611a.iterator();
        while (it.hasNext()) {
            C6401a c6401a = new C6401a(str, false, false);
            if (c6401a.mo23371c(it.next())) {
                arrayList.add(c6401a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m27644a() {
        m27645a(0, C6402b.m27699H() ? 700000L : 70000L);
    }

    /* renamed from: a */
    private static void m27645a(int i, long j) {
        if (!C6402b.m27697F()) {
            return;
        }
        C6398f.m27602a(0, new RunnableC6397e(302, new Object[]{Integer.valueOf(i)}), j);
    }

    /* renamed from: a */
    private static void m27646a(int i, String str) {
        f23669h.put(i, str);
    }

    /* renamed from: a */
    private static void m27647a(int i, boolean z) {
        if (m27658a(z, "crash rate")) {
            return;
        }
        String str = C6411g.m27972U() + "cr.wa";
        C6402b.m27725a(f23663b, str, new RunnableC6397e(351, new Object[]{str, Integer.valueOf(i)}));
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
    public static void m27648a(int i, Object[] objArr) {
        String str;
        long j;
        boolean m27669c;
        boolean z;
        switch (i) {
            case 301:
                if (!f23662a && objArr == null) {
                    throw new AssertionError();
                }
                m27647a(((Integer) objArr[0]).intValue(), false);
                return;
            case 302:
                if (!f23662a && objArr == null) {
                    throw new AssertionError();
                }
                synchronized (f23663b) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    if (intValue == 0) {
                        if (!f23670i) {
                            f23670i = true;
                        }
                    }
                    if (!C6392a.f23601b.equals("2.0") || !C6402b.m27738c(268435456)) {
                        File file = new File(m27680m());
                        String m27628c = C6399g.m27628c(file);
                        C6401a c6401a = new C6401a("pv", true, true);
                        C6393a.m27563a("wa", "addPvStatImpl, read data: " + m27628c);
                        if (!C6399g.m27621a(m27628c)) {
                            c6401a.mo23371c(m27628c);
                        }
                        if (intValue == 0) {
                            C6393a.m27563a("wa", String.format(Locale.US, "Last upload pid is %d", Integer.valueOf(c6401a.f23675b)));
                            if (c6401a.f23675b != Process.myPid()) {
                                z = false;
                                break;
                            } else {
                                z = true;
                                break;
                            }
                        }
                        if (intValue == 0) {
                            c6401a.mo23367a("pv", 1L);
                            str = "fjv";
                        } else if (intValue == 1) {
                            str = "hpv";
                        } else {
                            if (intValue == 2) {
                                c6401a.mo23367a("pv", 1L);
                                str = "npv";
                            }
                            String m27897q = C6405e.m27897q();
                            j = c6401a.f23674a;
                            if (j != 0) {
                                long currentTimeMillis = System.currentTimeMillis() - j;
                                C6393a.m27563a("wa", String.format(Locale.US, "Upload delta %d s, min interval: %d s", Long.valueOf(currentTimeMillis / 1000), 28800L));
                                if (currentTimeMillis < 28800000) {
                                    m27669c = false;
                                    if (m27669c) {
                                        c6401a.f23676c = new HashMap();
                                        c6401a.f23674a = System.currentTimeMillis();
                                        c6401a.f23675b = Process.myPid();
                                    }
                                    String mo23366a = c6401a.mo23366a(false, false, true);
                                    C6393a.m27563a("wa", "addPvStatImpl, save data: " + mo23366a);
                                    C6399g.m27619a(file, mo23366a);
                                }
                            }
                            m27669c = m27669c(m27897q, c6401a.mo23366a(true, true, false));
                            if (m27669c) {
                            }
                            String mo23366a2 = c6401a.mo23366a(false, false, true);
                            C6393a.m27563a("wa", "addPvStatImpl, save data: " + mo23366a2);
                            C6399g.m27619a(file, mo23366a2);
                        }
                        c6401a.mo23367a(str, 1L);
                        String m27897q2 = C6405e.m27897q();
                        j = c6401a.f23674a;
                        if (j != 0) {
                        }
                        m27669c = m27669c(m27897q2, c6401a.mo23366a(true, true, false));
                        if (m27669c) {
                        }
                        String mo23366a22 = c6401a.mo23366a(false, false, true);
                        C6393a.m27563a("wa", "addPvStatImpl, save data: " + mo23366a22);
                        C6399g.m27619a(file, mo23366a22);
                    } else {
                        C6393a.m27563a("wa", "pv stat is disabled");
                    }
                }
                return;
            case 303:
                m27663b(false);
                return;
            default:
                if (!f23662a) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* renamed from: a */
    private static void m27649a(C6401a c6401a) {
        Map<String, String> map = f23664c;
        synchronized (map) {
            for (String str : map.keySet()) {
                c6401a.mo23368a(str, f23664c.get(str));
            }
        }
    }

    /* renamed from: a */
    public static void m27650a(String str) {
        synchronized (f23663b) {
            File file = new File(m27680m());
            C6401a c6401a = new C6401a("pv", true, true);
            String m27628c = C6399g.m27628c(file);
            C6393a.m27563a("wa", "addAuthStat, read data: " + m27628c);
            if (!C6399g.m27621a(m27628c)) {
                c6401a.mo23371c(m27628c);
            }
            c6401a.mo23367a(str, 1L);
            c6401a.mo23367a("aujv", 1L);
            String mo23366a = c6401a.mo23366a(false, false, false);
            C6393a.m27563a("wa", "addAuthStat, save data: " + mo23366a);
            C6399g.m27619a(file, mo23366a);
        }
    }

    /* renamed from: a */
    public static void m27651a(String str, int i, int i2) {
        if (!C6411g.m27966O()) {
            return;
        }
        synchronized (f23667f) {
            Map<String, C6401a> map = f23666e;
            C6401a c6401a = map.get(str);
            if (c6401a == null) {
                c6401a = new C6401a("cst", false, true);
                map.put(str, c6401a);
                m27649a(c6401a);
            }
            SparseArray<String> sparseArray = f23669h;
            synchronized (sparseArray) {
                if (sparseArray.size() == 0) {
                    m27646a(100, "pv");
                    m27646a(102, "hpv");
                    m27646a(1, "all");
                    m27646a(2, "afg");
                    m27646a(101, "abg");
                    m27646a(3, "jfg");
                    m27646a(4, "jbg");
                    m27646a(7, "nfg");
                    m27646a(8, "nbg");
                    m27646a(27, "nafg");
                    m27646a(28, "nabg");
                    m27646a(9, "nho");
                    m27646a(10, "uar");
                    m27646a(29, "ulm");
                    m27646a(30, "ukt");
                    m27646a(31, "uet");
                    m27646a(32, "urs");
                    m27646a(11, "ufg");
                    m27646a(12, "ubg");
                    m27646a(40, "anf");
                    m27646a(41, "anb");
                    m27646a(42, "ancf");
                    m27646a(43, "ancb");
                    m27646a(13, "lup");
                    m27646a(14, "luf");
                    m27646a(15, "lef");
                    m27646a(200, "ltf");
                    m27646a(16, "laf");
                    m27646a(22, "lac");
                    m27646a(23, "lau");
                    m27646a(17, "llf");
                    m27646a(18, "lul");
                    m27646a(19, "lub");
                    m27646a(20, "luc");
                    m27646a(21, "luu");
                    m27646a(24, "lzc");
                    m27646a((int) CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT, "lec");
                    m27646a(25, "lrc");
                    m27646a(26, "lss");
                }
            }
            String str2 = sparseArray.get(i);
            if (str2 == null) {
                C6393a.m27564a("crashsdk", "map key is not set with: " + i, null);
            }
            c6401a.mo23368a("prc", str);
            if (str2 != null) {
                c6401a.mo23368a(str2, String.valueOf(i2));
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27652a(StringBuilder sb, String str, long j) {
        m27662b(sb, str, String.valueOf(j));
    }

    /* renamed from: a */
    static /* synthetic */ void m27654a(StringBuilder sb, Map map) {
        for (String str : map.keySet()) {
            m27662b(sb, str, (String) map.get(str));
        }
    }

    /* renamed from: a */
    public static void m27655a(boolean z) {
        m27647a(1, z);
    }

    /* renamed from: a */
    public static boolean m27656a(String str, String str2) {
        try {
            String str3 = "c_" + str.replaceAll("[^0-9a-zA-Z-_]", "-");
            String replaceAll = C6399g.m27621a(str2) ? "" : str2.replaceAll("[`=]", "-");
            Map<String, String> map = f23664c;
            synchronized (map) {
                if (map.get(str3) == null) {
                    int i = f23665d;
                    if (i >= 20) {
                        return false;
                    }
                    f23665d = i + 1;
                }
                map.put(str3, replaceAll);
                return true;
            }
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m27657a(String str, String str2, boolean z, boolean z2) {
        if (!C6411g.m27966O()) {
            return false;
        }
        return C6402b.m27725a(f23668g, m27681n(), new RunnableC6397e(353, new Object[]{str, str2, Boolean.valueOf(z), Boolean.valueOf(z2)}));
    }

    /* renamed from: a */
    public static boolean m27658a(boolean z, String str) {
        if (!C6402b.f23720d || z || !JNIBridge.nativeIsCrashing()) {
            return false;
        }
        C6393a.m27566b("crashsdk", "Native is crashing, skip stat for " + str);
        return true;
    }

    /* renamed from: b */
    public static void m27659b() {
        m27645a(2, 0L);
    }

    /* renamed from: b */
    private static void m27660b(int i, long j) {
        if (!C6411g.m27966O()) {
            return;
        }
        C6398f.m27602a(1, new RunnableC6397e(301, new Object[]{Integer.valueOf(i)}), j);
    }

    /* renamed from: b */
    public static void m27661b(String str) {
        synchronized (f23672k) {
            f23673l = str;
            String m27749k = C6402b.m27749k();
            C6394b.m27571a(m27749k, str + "\n");
        }
    }

    /* renamed from: b */
    public static void m27662b(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        sb.append("`");
    }

    /* renamed from: b */
    public static void m27663b(boolean z) {
        if (m27658a(z, "crash detail upload")) {
            return;
        }
        String str = C6411g.m27972U() + "dt.wa";
        C6402b.m27725a(f23667f, str, new RunnableC6397e(352, new Object[]{str}));
        String m27681n = m27681n();
        C6402b.m27725a(f23668g, m27681n, new RunnableC6397e(354, new Object[]{m27681n}));
    }

    /* renamed from: b */
    public static boolean m27664b(int i, Object[] objArr) {
        switch (i) {
            case 351:
                if (!f23662a && objArr == null) {
                    throw new AssertionError();
                }
                String str = (String) objArr[0];
                int intValue = ((Integer) objArr[1]).intValue();
                if (intValue == 1) {
                    if (f23671j) {
                        return false;
                    }
                    f23671j = true;
                }
                if (!C6411g.m27975X()) {
                    C6393a.m27563a("wa", "disable crp stat log");
                    return false;
                }
                File file = new File(str);
                ArrayList<C6401a> m27643a = m27643a(file, "crp", 100);
                if (intValue != 4) {
                    C6401a c6401a = new C6401a("crp", false, false);
                    String str2 = SdkVersion.MINI_VERSION;
                    if (intValue == 1) {
                        c6401a.mo23368a("et", String.valueOf(C6402b.m27700I()));
                        c6401a.mo23368a("ete", String.valueOf(C6402b.m27701J()));
                    } else if (intValue == 3) {
                        c6401a.mo23368a("et", str2);
                        c6401a.mo23368a("ete", str2);
                    } else if (intValue == 2) {
                        c6401a.mo23368a("hpv", str2);
                    }
                    c6401a.mo23368a("prc", C6405e.m27879h());
                    if (!C6402b.m27697F()) {
                        str2 = "0";
                    }
                    c6401a.mo23368a("imp", str2);
                    m27649a(c6401a);
                    m27643a.add(0, c6401a);
                }
                if (!m27643a.isEmpty()) {
                    boolean m27669c = m27669c(C6405e.m27897q(), m27642a((Iterable<C6401a>) m27643a, true, false).toString());
                    C6399g.m27624b(file);
                    if (!m27669c) {
                        C6399g.m27619a(file, m27642a((Iterable<C6401a>) m27643a, false, true).toString());
                    }
                }
                return true;
            case 352:
                if (!f23662a && objArr == null) {
                    throw new AssertionError();
                }
                return m27671d((String) objArr[0]);
            case 353:
                if (!f23662a && objArr == null) {
                    throw new AssertionError();
                }
                return m27666b((String) objArr[0], (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
            case 354:
                if (!f23662a && objArr == null) {
                    throw new AssertionError();
                }
                File file2 = new File((String) objArr[0]);
                boolean m27669c2 = m27669c(C6405e.m27897q(), m27642a((Iterable<C6401a>) m27643a(file2, "cst", 30), true, false).toString());
                if (m27669c2) {
                    C6399g.m27624b(file2);
                }
                return m27669c2;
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
    private static boolean m27665b(String str, String str2) {
        boolean z;
        String sb;
        byte[] m27581a;
        if (C6399g.m27621a(str2)) {
            return true;
        }
        C6393a.m27563a("wa", "Reporting datas: " + str2);
        byte[] bytes = str2.getBytes();
        long currentTimeMillis = System.currentTimeMillis();
        String m27629c = C6399g.m27629c(C6411g.m27994e() + str + currentTimeMillis + "AppChk#2014");
        try {
            m27581a = C6395c.m27581a(bytes, m27629c.substring(m27629c.length() - 16, m27629c.length()).getBytes());
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        if (m27581a != null) {
            bytes = m27581a;
            z = true;
            String substring = m27629c.substring(m27629c.length() - 8, m27629c.length());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(!C6411g.m27967P() ? "https://px-intl.ucweb.com" : "https://px.ucweb.com");
            sb2.append("/api/v1/crashtrack/upload?chk=");
            sb2.append(substring);
            sb2.append("&vno=");
            sb2.append(currentTimeMillis);
            sb2.append("&uuid=");
            sb2.append(str);
            sb2.append("&app=");
            sb2.append(C6411g.m27994e());
            if (z) {
                sb2.append("&enc=aes");
            }
            sb = sb2.toString();
            C6393a.m27563a("wa", "url: " + sb);
            if (sb != null) {
                return false;
            }
            byte[] m27579a = C6395c.m27579a(sb, bytes, true);
            if (m27579a == null) {
                C6393a.m27563a("wa", "px response is empty!");
                return false;
            }
            String str3 = new String(m27579a);
            C6393a.m27563a("wa", "px response: " + str3);
            return str3.contains("retcode=0");
        }
        z = false;
        String substring2 = m27629c.substring(m27629c.length() - 8, m27629c.length());
        StringBuilder sb22 = new StringBuilder();
        sb22.append(!C6411g.m27967P() ? "https://px-intl.ucweb.com" : "https://px.ucweb.com");
        sb22.append("/api/v1/crashtrack/upload?chk=");
        sb22.append(substring2);
        sb22.append("&vno=");
        sb22.append(currentTimeMillis);
        sb22.append("&uuid=");
        sb22.append(str);
        sb22.append("&app=");
        sb22.append(C6411g.m27994e());
        if (z) {
        }
        sb = sb22.toString();
        C6393a.m27563a("wa", "url: " + sb);
        if (sb != null) {
        }
    }

    /* renamed from: b */
    private static boolean m27666b(String str, String str2, boolean z, boolean z2) {
        C6401a c6401a;
        File file = new File(m27681n());
        ArrayList<C6401a> m27643a = m27643a(file, "cst", 30);
        String str3 = str + str2;
        Iterator<C6401a> it = m27643a.iterator();
        while (true) {
            if (!it.hasNext()) {
                c6401a = null;
                break;
            }
            c6401a = it.next();
            if (str3.equals(c6401a.mo23370b("prc") + c6401a.mo23370b("typ"))) {
                break;
            }
        }
        if (c6401a == null) {
            c6401a = new C6401a("cst", false, true);
            c6401a.mo23368a("prc", str);
            c6401a.mo23368a("typ", str2);
            m27649a(c6401a);
            m27643a.add(c6401a);
        }
        c6401a.mo23367a("cnt", 1L);
        if (z) {
            c6401a.mo23367a("lim", 1L);
        }
        if (z2) {
            c6401a.mo23367a("syu", 1L);
        }
        return C6399g.m27619a(file, m27642a((Iterable<C6401a>) m27643a, false, false).toString());
    }

    /* renamed from: c */
    static /* synthetic */ Map m27667c(String str) {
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
    public static void m27668c() {
        m27645a(3, 0L);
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
    private static boolean m27669c(String str, String str2) {
        boolean z;
        String m27629c;
        String sb;
        byte[] m27579a;
        byte[] m27581a;
        if (C6399g.m27621a(str2)) {
            return true;
        }
        C6393a.m27563a("wa", "Reporting datas: " + str2);
        byte[] bytes = str2.getBytes();
        try {
            byte[] bArr = new byte[16];
            C6395c.m27574a(bArr, 0, C6395c.m27577a());
            C6395c.m27574a(bArr, 4, m27677j());
            C6395c.m27574a(bArr, 8, C6392a.m27551f());
            C6395c.m27574a(bArr, 12, C6396d.m27592d());
            m27581a = C6395c.m27581a(bytes, bArr);
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        if (m27581a != null) {
            bytes = m27581a;
            z = true;
            if (str == null) {
                str = "unknown";
            }
            String str3 = !C6411g.m27967P() ? "4ea4e41a3993" : "28ef1713347d";
            String valueOf = String.valueOf(System.currentTimeMillis());
            m27629c = C6399g.m27629c(str3 + str + valueOf + "AppChk#2014");
            if (m27629c != null) {
                sb = null;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m27683p());
                sb2.append("?chk=");
                sb2.append(m27629c.substring(m27629c.length() - 8, m27629c.length()));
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
            C6393a.m27563a("wa", "url: " + sb);
            if (sb != null || (m27579a = C6395c.m27579a(sb, bytes, true)) == null) {
                return false;
            }
            String str4 = new String(m27579a);
            C6393a.m27563a("wa", "wa response: " + str4);
            return !str4.contains("retcode=0");
        }
        z = false;
        if (str == null) {
        }
        if (!C6411g.m27967P()) {
        }
        String valueOf2 = String.valueOf(System.currentTimeMillis());
        m27629c = C6399g.m27629c(str3 + str + valueOf2 + "AppChk#2014");
        if (m27629c != null) {
        }
        C6393a.m27563a("wa", "url: " + sb);
        if (sb != null) {
            return false;
        }
        String str42 = new String(m27579a);
        C6393a.m27563a("wa", "wa response: " + str42);
        if (!str42.contains("retcode=0")) {
        }
    }

    /* renamed from: d */
    public static void m27670d() {
        m27660b(2, 2000L);
        m27645a(1, 70000L);
    }

    /* renamed from: d */
    private static boolean m27671d(String str) {
        File file = new File(str);
        Iterator<C6401a> it = m27643a(file, "cst", 30).iterator();
        while (it.hasNext()) {
            C6401a next = it.next();
            String mo23365a = next.mo23365a("prc");
            if (!C6399g.m27621a(mo23365a)) {
                Map<String, C6401a> map = f23666e;
                C6401a c6401a = map.get(mo23365a);
                if (c6401a != null) {
                    c6401a.mo23369a(next);
                } else {
                    map.put(mo23365a, next);
                }
            }
        }
        Map<String, C6401a> map2 = f23666e;
        StringBuilder m27642a = m27642a((Iterable<C6401a>) map2.values(), true, false);
        boolean m27665b = C6411g.m27976Y() ? m27665b(C6405e.m27897q(), m27642a.toString()) : m27669c(C6405e.m27897q(), m27642a.toString());
        C6399g.m27624b(file);
        if (m27665b || C6399g.m27619a(file, m27642a((Iterable<C6401a>) map2.values(), false, true).toString())) {
            map2.clear();
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m27672e() {
        return f23671j;
    }

    /* renamed from: f */
    public static void m27673f() {
        m27660b(1, 2000L);
    }

    /* renamed from: g */
    public static void m27674g() {
        m27660b(3, 0L);
    }

    /* renamed from: h */
    public static void m27675h() {
        m27660b(4, 0L);
    }

    /* renamed from: i */
    public static void m27676i() {
        if (!C6411g.m27966O()) {
            return;
        }
        C6398f.m27601a(1, new RunnableC6397e(303));
    }

    /* renamed from: j */
    public static byte[] m27677j() {
        return new byte[]{Byte.MAX_VALUE, 100, 110, 31};
    }

    /* renamed from: k */
    public static void m27678k() {
        synchronized (f23672k) {
            f23673l = null;
        }
    }

    /* renamed from: m */
    private static String m27680m() {
        return C6411g.m27972U() + "pv.wa";
    }

    /* renamed from: n */
    private static String m27681n() {
        return C6411g.m27972U() + "cdt.wa";
    }

    /* renamed from: o */
    public static long m27682o() {
        Iterator<String> it = C6399g.m27611a(new File("/proc/meminfo"), 2).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (next.contains("MemTotal:")) {
                try {
                    return Long.parseLong(next.replaceAll("\\D+", ""));
                } catch (NumberFormatException e) {
                    C6399g.m27616a(e);
                }
            }
        }
        return 0L;
    }

    /* renamed from: p */
    private static String m27683p() {
        String str = f23673l;
        if (C6399g.m27621a(str)) {
            synchronized (f23672k) {
                String str2 = "https://errlog.umeng.com/api/crashsdk/logcollect";
                if (C6411g.m27967P()) {
                    str2 = "https://errlogos.umeng.com/api/crashsdk/logcollect";
                }
                str = C6399g.m27609a(C6402b.m27749k(), str2, true);
                f23673l = str;
            }
        }
        return str;
    }
}

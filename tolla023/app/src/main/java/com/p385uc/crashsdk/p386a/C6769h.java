package com.p385uc.crashsdk.p386a;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.p385uc.crashsdk.C6761a;
import com.p385uc.crashsdk.C6771b;
import com.p385uc.crashsdk.C6774e;
import com.p385uc.crashsdk.C6780g;
import com.p385uc.crashsdk.JNIBridge;
import com.p385uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C6817am;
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
public class C6769h {

    /* renamed from: a */
    static final /* synthetic */ boolean f26577a = true;

    /* renamed from: b */
    private static final Object f26578b = new Object();

    /* renamed from: c */
    private static final Map<String, String> f26579c = new HashMap();

    /* renamed from: d */
    private static int f26580d = 0;

    /* renamed from: e */
    private static final Map<String, C6770a> f26581e = new HashMap();

    /* renamed from: f */
    private static final Object f26582f = new Object();

    /* renamed from: g */
    private static final Object f26583g = new Object();

    /* renamed from: h */
    private static final SparseArray<String> f26584h = new SparseArray<>();

    /* renamed from: i */
    private static boolean f26585i = false;

    /* renamed from: j */
    private static boolean f26586j = false;

    /* renamed from: k */
    private static final Object f26587k = new Object();

    /* renamed from: l */
    private static String f26588l = null;

    /* renamed from: com.uc.crashsdk.a.h$a */
    /* loaded from: classes.dex */
    public static class C6770a {

        /* renamed from: a */
        long f26589a = 0;

        /* renamed from: b */
        int f26590b = 0;

        /* renamed from: c */
        Map<String, String> f26591c = new HashMap();

        /* renamed from: d */
        private String f26592d;

        /* renamed from: e */
        private boolean f26593e;

        /* renamed from: f */
        private boolean f26594f;

        C6770a(String str, boolean z, boolean z2) {
            this.f26593e = false;
            this.f26594f = false;
            this.f26592d = str;
            this.f26593e = z;
            this.f26594f = z2;
        }

        /* renamed from: d */
        private long m4542d(String str) {
            return C6768g.m4615a(m4548a(str), true);
        }

        /* renamed from: a */
        final String m4548a(String str) {
            return this.f26591c.get(str);
        }

        /* renamed from: a */
        final String m4545a(boolean z, boolean z2, boolean z3) {
            String format;
            if (this.f26592d == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            if (z) {
                C6769h.m4568b(sb, "lt", "uc");
                C6769h.m4568b(sb, "pre", C6780g.m4239e());
                C6769h.m4568b(sb, "pkg", C6761a.f26515a);
                C6769h.m4568b(sb, "rom", Build.VERSION.RELEASE);
                C6769h.m4568b(sb, "brd", Build.BRAND);
                C6769h.m4568b(sb, "model", Build.MODEL);
                C6769h.m4579a(sb, "sdk", Build.VERSION.SDK_INT);
                C6769h.m4568b(sb, C6817am.f26979w, C6774e.m4370e());
                C6769h.m4568b(sb, "hdw", C6774e.m4365f());
                long m4551o = C6769h.m4551o();
                C6769h.m4579a(sb, "ram", m4551o);
                C6769h.m4568b(sb, "aram", C6769h.m4587a(m4551o));
                C6769h.m4568b(sb, "cver", "3.3.1.1");
                C6769h.m4568b(sb, "cseq", "210916105822");
                C6769h.m4568b(sb, "ctag", "release");
                C6769h.m4568b(sb, "aver", C6761a.m4707a());
                C6769h.m4568b(sb, "ver", C6780g.m4264R());
                C6769h.m4568b(sb, "sver", C6780g.m4263S());
                C6769h.m4568b(sb, "seq", C6780g.m4262T());
                C6769h.m4568b(sb, "grd", C6771b.m4541A() ? "fg" : "bg");
                C6769h.m4568b(sb, C6817am.f26980x, "android");
                C6769h.m4568b(sb, "dn", C6774e.m4335q());
                String m4256Z = C6780g.m4256Z();
                if (TextUtils.isEmpty(m4256Z)) {
                    m4256Z = C6774e.m4335q();
                }
                C6769h.m4568b(sb, "k_uid", m4256Z);
                String m4247aa = C6780g.m4247aa();
                if (!TextUtils.isEmpty(m4247aa)) {
                    C6769h.m4568b(sb, "k_channel", m4247aa);
                }
                sb.append("\n");
            }
            C6769h.m4568b(sb, "lt", this.f26592d);
            C6769h.m4577a(sb, this.f26591c);
            if (this.f26593e && !z2) {
                long j = this.f26589a;
                if (j != 0) {
                    C6769h.m4568b(sb, "up", String.valueOf(j));
                }
                if (z3) {
                    format = String.format(Locale.US, "%d", Integer.valueOf(Process.myPid()));
                } else {
                    int i = this.f26590b;
                    if (i != 0) {
                        format = String.format(Locale.US, "%d", Integer.valueOf(i));
                    }
                }
                C6769h.m4568b(sb, "pid", format);
            }
            sb.append("\n");
            return sb.toString();
        }

        /* renamed from: a */
        final void m4547a(String str, long j) {
            long m4542d = m4542d(str) + j;
            if (m4542d <= 100) {
                j = m4542d < 0 ? 0L : m4542d;
            }
            m4546a(str, String.valueOf(j));
        }

        /* renamed from: a */
        final void m4546a(String str, String str2) {
            this.f26591c.put(str, str2);
        }

        /* renamed from: a */
        final boolean m4549a(C6770a c6770a) {
            if (!this.f26594f) {
                C6762a.m4669a("crashsdk", String.format(Locale.US, "WaItem '%s' is not mergable!", this.f26592d), null);
                return false;
            }
            for (String str : c6770a.f26591c.keySet()) {
                if (!str.startsWith("c_")) {
                    long m4542d = c6770a.m4542d(str);
                    if (m4542d != 0) {
                        if (m4542d < 100) {
                            m4547a(str, m4542d);
                        }
                    }
                }
                m4546a(str, c6770a.m4548a(str));
            }
            return true;
        }

        /* renamed from: b */
        final String m4544b(String str) {
            String m4548a = m4548a(str);
            return m4548a == null ? "" : m4548a;
        }

        /* renamed from: c */
        final boolean m4543c(String str) {
            if (C6768g.m4617a(str)) {
                return false;
            }
            String str2 = null;
            long j = 0;
            HashMap hashMap = new HashMap();
            Map m4565c = C6769h.m4565c(str);
            int i = 0;
            for (String str3 : m4565c.keySet()) {
                String str4 = (String) m4565c.get(str3);
                if (str3.equals("lt")) {
                    str2 = str4;
                } else if (this.f26593e && str3.equals("up")) {
                    j = C6768g.m4615a(str4, true);
                } else if (!this.f26593e || !str3.equals("pid")) {
                    hashMap.put(str3, str4);
                } else {
                    i = (int) C6768g.m4615a(str4, true);
                }
            }
            String str5 = this.f26592d;
            if (str5 != null && !str5.equals(str2)) {
                return false;
            }
            this.f26589a = j;
            this.f26590b = i;
            this.f26592d = str2;
            this.f26591c = hashMap;
            return true;
        }
    }

    /* renamed from: a */
    static /* synthetic */ String m4587a(long j) {
        if (j < 524288) {
            return "512M";
        }
        return String.format(Locale.US, "%dG", Long.valueOf(((j / IjkMediaMeta.AV_CH_SIDE_RIGHT) + 512) / IjkMediaMeta.AV_CH_SIDE_RIGHT));
    }

    /* renamed from: a */
    private static StringBuilder m4584a(Iterable<C6770a> iterable, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        boolean z3 = true;
        for (C6770a c6770a : iterable) {
            if (z3) {
                sb.append(c6770a.m4545a(z, z, z2));
                z3 = false;
            } else {
                sb.append(c6770a.m4545a(false, z, z2));
            }
        }
        return sb;
    }

    /* renamed from: a */
    private static ArrayList<C6770a> m4585a(File file, String str, int i) {
        ArrayList<String> m4622a = C6768g.m4622a(file, i);
        ArrayList<C6770a> arrayList = new ArrayList<>();
        Iterator<String> it = m4622a.iterator();
        while (it.hasNext()) {
            C6770a c6770a = new C6770a(str, false, false);
            if (c6770a.m4543c(it.next())) {
                arrayList.add(c6770a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m4592a() {
        m4591a(0, C6771b.m4534H() ? 700000L : 70000L);
    }

    /* renamed from: a */
    private static void m4591a(int i, long j) {
        if (!C6771b.m4536F()) {
            return;
        }
        C6767f.m4633a(0, new RunnableC6766e(302, new Object[]{Integer.valueOf(i)}), j);
    }

    /* renamed from: a */
    private static void m4590a(int i, String str) {
        f26584h.put(i, str);
    }

    /* renamed from: a */
    private static void m4589a(int i, boolean z) {
        if (m4575a(z, "crash rate")) {
            return;
        }
        String str = C6780g.m4261U() + "cr.wa";
        C6771b.m4511a(f26578b, str, new RunnableC6766e(351, new Object[]{str, Integer.valueOf(i)}));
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
    public static void m4588a(int i, Object[] objArr) {
        String str;
        long j;
        boolean m4564c;
        boolean z;
        switch (i) {
            case 301:
                if (!f26577a && objArr == null) {
                    throw new AssertionError();
                }
                m4589a(((Integer) objArr[0]).intValue(), false);
                return;
            case 302:
                if (!f26577a && objArr == null) {
                    throw new AssertionError();
                }
                synchronized (f26578b) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    if (intValue == 0) {
                        if (!f26585i) {
                            f26585i = true;
                        }
                    }
                    if (!C6761a.f26516b.equals("2.0") || !C6771b.m4496c(268435456)) {
                        File file = new File(m4553m());
                        String m4605c = C6768g.m4605c(file);
                        C6770a c6770a = new C6770a("pv", true, true);
                        C6762a.m4670a("wa", "addPvStatImpl, read data: " + m4605c);
                        if (!C6768g.m4617a(m4605c)) {
                            c6770a.m4543c(m4605c);
                        }
                        if (intValue == 0) {
                            C6762a.m4670a("wa", String.format(Locale.US, "Last upload pid is %d", Integer.valueOf(c6770a.f26590b)));
                            if (c6770a.f26590b != Process.myPid()) {
                                z = false;
                                break;
                            } else {
                                z = true;
                                break;
                            }
                        }
                        if (intValue == 0) {
                            c6770a.m4547a("pv", 1L);
                            str = "fjv";
                        } else if (intValue == 1) {
                            str = "hpv";
                        } else {
                            if (intValue == 2) {
                                c6770a.m4547a("pv", 1L);
                                str = "npv";
                            }
                            String m4335q = C6774e.m4335q();
                            j = c6770a.f26589a;
                            if (j != 0) {
                                long currentTimeMillis = System.currentTimeMillis() - j;
                                C6762a.m4670a("wa", String.format(Locale.US, "Upload delta %d s, min interval: %d s", Long.valueOf(currentTimeMillis / 1000), 28800L));
                                if (currentTimeMillis < 28800000) {
                                    m4564c = false;
                                    if (m4564c) {
                                        c6770a.f26591c = new HashMap();
                                        c6770a.f26589a = System.currentTimeMillis();
                                        c6770a.f26590b = Process.myPid();
                                    }
                                    String m4545a = c6770a.m4545a(false, false, true);
                                    C6762a.m4670a("wa", "addPvStatImpl, save data: " + m4545a);
                                    C6768g.m4619a(file, m4545a);
                                }
                            }
                            m4564c = m4564c(m4335q, c6770a.m4545a(true, true, false));
                            if (m4564c) {
                            }
                            String m4545a2 = c6770a.m4545a(false, false, true);
                            C6762a.m4670a("wa", "addPvStatImpl, save data: " + m4545a2);
                            C6768g.m4619a(file, m4545a2);
                        }
                        c6770a.m4547a(str, 1L);
                        String m4335q2 = C6774e.m4335q();
                        j = c6770a.f26589a;
                        if (j != 0) {
                        }
                        m4564c = m4564c(m4335q2, c6770a.m4545a(true, true, false));
                        if (m4564c) {
                        }
                        String m4545a22 = c6770a.m4545a(false, false, true);
                        C6762a.m4670a("wa", "addPvStatImpl, save data: " + m4545a22);
                        C6768g.m4619a(file, m4545a22);
                    } else {
                        C6762a.m4670a("wa", "pv stat is disabled");
                    }
                }
                return;
            case 303:
                m4567b(false);
                return;
            default:
                if (!f26577a) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* renamed from: a */
    private static void m4586a(C6770a c6770a) {
        Map<String, String> map = f26579c;
        synchronized (map) {
            for (String str : map.keySet()) {
                c6770a.m4546a(str, f26579c.get(str));
            }
        }
    }

    /* renamed from: a */
    public static void m4583a(String str) {
        synchronized (f26578b) {
            File file = new File(m4553m());
            C6770a c6770a = new C6770a("pv", true, true);
            String m4605c = C6768g.m4605c(file);
            C6762a.m4670a("wa", "addAuthStat, read data: " + m4605c);
            if (!C6768g.m4617a(m4605c)) {
                c6770a.m4543c(m4605c);
            }
            c6770a.m4547a(str, 1L);
            c6770a.m4547a("aujv", 1L);
            String m4545a = c6770a.m4545a(false, false, false);
            C6762a.m4670a("wa", "addAuthStat, save data: " + m4545a);
            C6768g.m4619a(file, m4545a);
        }
    }

    /* renamed from: a */
    public static void m4582a(String str, int i, int i2) {
        if (!C6780g.m4267O()) {
            return;
        }
        synchronized (f26582f) {
            Map<String, C6770a> map = f26581e;
            C6770a c6770a = map.get(str);
            if (c6770a == null) {
                c6770a = new C6770a("cst", false, true);
                map.put(str, c6770a);
                m4586a(c6770a);
            }
            SparseArray<String> sparseArray = f26584h;
            synchronized (sparseArray) {
                if (sparseArray.size() == 0) {
                    m4590a(100, "pv");
                    m4590a(102, "hpv");
                    m4590a(1, "all");
                    m4590a(2, "afg");
                    m4590a(101, "abg");
                    m4590a(3, "jfg");
                    m4590a(4, "jbg");
                    m4590a(7, "nfg");
                    m4590a(8, "nbg");
                    m4590a(27, "nafg");
                    m4590a(28, "nabg");
                    m4590a(9, "nho");
                    m4590a(10, "uar");
                    m4590a(29, "ulm");
                    m4590a(30, "ukt");
                    m4590a(31, "uet");
                    m4590a(32, "urs");
                    m4590a(11, "ufg");
                    m4590a(12, "ubg");
                    m4590a(40, "anf");
                    m4590a(41, "anb");
                    m4590a(42, "ancf");
                    m4590a(43, "ancb");
                    m4590a(13, "lup");
                    m4590a(14, "luf");
                    m4590a(15, "lef");
                    m4590a(200, "ltf");
                    m4590a(16, "laf");
                    m4590a(22, "lac");
                    m4590a(23, "lau");
                    m4590a(17, "llf");
                    m4590a(18, "lul");
                    m4590a(19, "lub");
                    m4590a(20, "luc");
                    m4590a(21, "luu");
                    m4590a(24, "lzc");
                    m4590a((int) CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT, "lec");
                    m4590a(25, "lrc");
                    m4590a(26, "lss");
                }
            }
            String str2 = sparseArray.get(i);
            if (str2 == null) {
                C6762a.m4669a("crashsdk", "map key is not set with: " + i, null);
            }
            c6770a.m4546a("prc", str);
            if (str2 != null) {
                c6770a.m4546a(str2, String.valueOf(i2));
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m4579a(StringBuilder sb, String str, long j) {
        m4568b(sb, str, String.valueOf(j));
    }

    /* renamed from: a */
    static /* synthetic */ void m4577a(StringBuilder sb, Map map) {
        for (String str : map.keySet()) {
            m4568b(sb, str, (String) map.get(str));
        }
    }

    /* renamed from: a */
    public static void m4576a(boolean z) {
        m4589a(1, z);
    }

    /* renamed from: a */
    public static boolean m4581a(String str, String str2) {
        try {
            String str3 = "c_" + str.replaceAll("[^0-9a-zA-Z-_]", "-");
            String replaceAll = C6768g.m4617a(str2) ? "" : str2.replaceAll("[`=]", "-");
            Map<String, String> map = f26579c;
            synchronized (map) {
                if (map.get(str3) == null) {
                    int i = f26580d;
                    if (i >= 20) {
                        return false;
                    }
                    f26580d = i + 1;
                }
                map.put(str3, replaceAll);
                return true;
            }
        } catch (Throwable th) {
            C6768g.m4613a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m4580a(String str, String str2, boolean z, boolean z2) {
        if (!C6780g.m4267O()) {
            return false;
        }
        return C6771b.m4511a(f26583g, m4552n(), new RunnableC6766e(353, new Object[]{str, str2, Boolean.valueOf(z), Boolean.valueOf(z2)}));
    }

    /* renamed from: a */
    public static boolean m4575a(boolean z, String str) {
        if (!C6771b.f26635d || z || !JNIBridge.nativeIsCrashing()) {
            return false;
        }
        C6762a.m4667b("crashsdk", "Native is crashing, skip stat for " + str);
        return true;
    }

    /* renamed from: b */
    public static void m4574b() {
        m4591a(2, 0L);
    }

    /* renamed from: b */
    private static void m4573b(int i, long j) {
        if (!C6780g.m4267O()) {
            return;
        }
        C6767f.m4633a(1, new RunnableC6766e(301, new Object[]{Integer.valueOf(i)}), j);
    }

    /* renamed from: b */
    public static void m4571b(String str) {
        synchronized (f26587k) {
            f26588l = str;
            String m4484k = C6771b.m4484k();
            C6763b.m4663a(m4484k, str + "\n");
        }
    }

    /* renamed from: b */
    public static void m4568b(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        sb.append("`");
    }

    /* renamed from: b */
    public static void m4567b(boolean z) {
        if (m4575a(z, "crash detail upload")) {
            return;
        }
        String str = C6780g.m4261U() + "dt.wa";
        C6771b.m4511a(f26582f, str, new RunnableC6766e(352, new Object[]{str}));
        String m4552n = m4552n();
        C6771b.m4511a(f26583g, m4552n, new RunnableC6766e(354, new Object[]{m4552n}));
    }

    /* renamed from: b */
    public static boolean m4572b(int i, Object[] objArr) {
        switch (i) {
            case 351:
                if (!f26577a && objArr == null) {
                    throw new AssertionError();
                }
                String str = (String) objArr[0];
                int intValue = ((Integer) objArr[1]).intValue();
                if (intValue == 1) {
                    if (f26586j) {
                        return false;
                    }
                    f26586j = true;
                }
                if (!C6780g.m4258X()) {
                    C6762a.m4670a("wa", "disable crp stat log");
                    return false;
                }
                File file = new File(str);
                ArrayList<C6770a> m4585a = m4585a(file, "crp", 100);
                if (intValue != 4) {
                    C6770a c6770a = new C6770a("crp", false, false);
                    String str2 = SdkVersion.MINI_VERSION;
                    if (intValue == 1) {
                        c6770a.m4546a("et", String.valueOf(C6771b.m4533I()));
                        c6770a.m4546a("ete", String.valueOf(C6771b.m4532J()));
                    } else if (intValue == 3) {
                        c6770a.m4546a("et", str2);
                        c6770a.m4546a("ete", str2);
                    } else if (intValue == 2) {
                        c6770a.m4546a("hpv", str2);
                    }
                    c6770a.m4546a("prc", C6774e.m4355h());
                    if (!C6771b.m4536F()) {
                        str2 = "0";
                    }
                    c6770a.m4546a("imp", str2);
                    m4586a(c6770a);
                    m4585a.add(0, c6770a);
                }
                if (!m4585a.isEmpty()) {
                    boolean m4564c = m4564c(C6774e.m4335q(), m4584a((Iterable<C6770a>) m4585a, true, false).toString());
                    C6768g.m4609b(file);
                    if (!m4564c) {
                        C6768g.m4619a(file, m4584a((Iterable<C6770a>) m4585a, false, true).toString());
                    }
                }
                return true;
            case 352:
                if (!f26577a && objArr == null) {
                    throw new AssertionError();
                }
                return m4562d((String) objArr[0]);
            case 353:
                if (!f26577a && objArr == null) {
                    throw new AssertionError();
                }
                return m4569b((String) objArr[0], (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
            case 354:
                if (!f26577a && objArr == null) {
                    throw new AssertionError();
                }
                File file2 = new File((String) objArr[0]);
                boolean m4564c2 = m4564c(C6774e.m4335q(), m4584a((Iterable<C6770a>) m4585a(file2, "cst", 30), true, false).toString());
                if (m4564c2) {
                    C6768g.m4609b(file2);
                }
                return m4564c2;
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
    private static boolean m4570b(String str, String str2) {
        boolean z;
        String sb;
        byte[] m4652a;
        if (C6768g.m4617a(str2)) {
            return true;
        }
        C6762a.m4670a("wa", "Reporting datas: " + str2);
        byte[] bytes = str2.getBytes();
        long currentTimeMillis = System.currentTimeMillis();
        String m4604c = C6768g.m4604c(C6780g.m4239e() + str + currentTimeMillis + "AppChk#2014");
        try {
            m4652a = C6764c.m4652a(bytes, m4604c.substring(m4604c.length() - 16, m4604c.length()).getBytes());
        } catch (Throwable th) {
            C6768g.m4613a(th);
        }
        if (m4652a != null) {
            bytes = m4652a;
            z = true;
            String substring = m4604c.substring(m4604c.length() - 8, m4604c.length());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(!C6780g.m4266P() ? "https://px-intl.ucweb.com" : "https://px.ucweb.com");
            sb2.append("/api/v1/crashtrack/upload?chk=");
            sb2.append(substring);
            sb2.append("&vno=");
            sb2.append(currentTimeMillis);
            sb2.append("&uuid=");
            sb2.append(str);
            sb2.append("&app=");
            sb2.append(C6780g.m4239e());
            if (z) {
                sb2.append("&enc=aes");
            }
            sb = sb2.toString();
            C6762a.m4670a("wa", "url: " + sb);
            if (sb != null) {
                return false;
            }
            byte[] m4656a = C6764c.m4656a(sb, bytes, true);
            if (m4656a == null) {
                C6762a.m4670a("wa", "px response is empty!");
                return false;
            }
            String str3 = new String(m4656a);
            C6762a.m4670a("wa", "px response: " + str3);
            return str3.contains("retcode=0");
        }
        z = false;
        String substring2 = m4604c.substring(m4604c.length() - 8, m4604c.length());
        StringBuilder sb22 = new StringBuilder();
        sb22.append(!C6780g.m4266P() ? "https://px-intl.ucweb.com" : "https://px.ucweb.com");
        sb22.append("/api/v1/crashtrack/upload?chk=");
        sb22.append(substring2);
        sb22.append("&vno=");
        sb22.append(currentTimeMillis);
        sb22.append("&uuid=");
        sb22.append(str);
        sb22.append("&app=");
        sb22.append(C6780g.m4239e());
        if (z) {
        }
        sb = sb22.toString();
        C6762a.m4670a("wa", "url: " + sb);
        if (sb != null) {
        }
    }

    /* renamed from: b */
    private static boolean m4569b(String str, String str2, boolean z, boolean z2) {
        C6770a c6770a;
        File file = new File(m4552n());
        ArrayList<C6770a> m4585a = m4585a(file, "cst", 30);
        String str3 = str + str2;
        Iterator<C6770a> it = m4585a.iterator();
        while (true) {
            if (!it.hasNext()) {
                c6770a = null;
                break;
            }
            c6770a = it.next();
            if (str3.equals(c6770a.m4544b("prc") + c6770a.m4544b("typ"))) {
                break;
            }
        }
        if (c6770a == null) {
            c6770a = new C6770a("cst", false, true);
            c6770a.m4546a("prc", str);
            c6770a.m4546a("typ", str2);
            m4586a(c6770a);
            m4585a.add(c6770a);
        }
        c6770a.m4547a("cnt", 1L);
        if (z) {
            c6770a.m4547a("lim", 1L);
        }
        if (z2) {
            c6770a.m4547a("syu", 1L);
        }
        return C6768g.m4619a(file, m4584a((Iterable<C6770a>) m4585a, false, false).toString());
    }

    /* renamed from: c */
    static /* synthetic */ Map m4565c(String str) {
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
    public static void m4566c() {
        m4591a(3, 0L);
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
    private static boolean m4564c(String str, String str2) {
        boolean z;
        String m4604c;
        String sb;
        byte[] m4656a;
        byte[] m4652a;
        if (C6768g.m4617a(str2)) {
            return true;
        }
        C6762a.m4670a("wa", "Reporting datas: " + str2);
        byte[] bytes = str2.getBytes();
        try {
            byte[] bArr = new byte[16];
            C6764c.m4654a(bArr, 0, C6764c.m4659a());
            C6764c.m4654a(bArr, 4, m4556j());
            C6764c.m4654a(bArr, 8, C6761a.m4682f());
            C6764c.m4654a(bArr, 12, C6765d.m4641d());
            m4652a = C6764c.m4652a(bytes, bArr);
        } catch (Throwable th) {
            C6768g.m4613a(th);
        }
        if (m4652a != null) {
            bytes = m4652a;
            z = true;
            if (str == null) {
                str = "unknown";
            }
            String str3 = !C6780g.m4266P() ? "4ea4e41a3993" : "28ef1713347d";
            String valueOf = String.valueOf(System.currentTimeMillis());
            m4604c = C6768g.m4604c(str3 + str + valueOf + "AppChk#2014");
            if (m4604c != null) {
                sb = null;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m4550p());
                sb2.append("?chk=");
                sb2.append(m4604c.substring(m4604c.length() - 8, m4604c.length()));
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
            C6762a.m4670a("wa", "url: " + sb);
            if (sb != null || (m4656a = C6764c.m4656a(sb, bytes, true)) == null) {
                return false;
            }
            String str4 = new String(m4656a);
            C6762a.m4670a("wa", "wa response: " + str4);
            return !str4.contains("retcode=0");
        }
        z = false;
        if (str == null) {
        }
        if (!C6780g.m4266P()) {
        }
        String valueOf2 = String.valueOf(System.currentTimeMillis());
        m4604c = C6768g.m4604c(str3 + str + valueOf2 + "AppChk#2014");
        if (m4604c != null) {
        }
        C6762a.m4670a("wa", "url: " + sb);
        if (sb != null) {
            return false;
        }
        String str42 = new String(m4656a);
        C6762a.m4670a("wa", "wa response: " + str42);
        if (!str42.contains("retcode=0")) {
        }
    }

    /* renamed from: d */
    public static void m4563d() {
        m4573b(2, 2000L);
        m4591a(1, 70000L);
    }

    /* renamed from: d */
    private static boolean m4562d(String str) {
        File file = new File(str);
        Iterator<C6770a> it = m4585a(file, "cst", 30).iterator();
        while (it.hasNext()) {
            C6770a next = it.next();
            String m4548a = next.m4548a("prc");
            if (!C6768g.m4617a(m4548a)) {
                Map<String, C6770a> map = f26581e;
                C6770a c6770a = map.get(m4548a);
                if (c6770a != null) {
                    c6770a.m4549a(next);
                } else {
                    map.put(m4548a, next);
                }
            }
        }
        Map<String, C6770a> map2 = f26581e;
        StringBuilder m4584a = m4584a((Iterable<C6770a>) map2.values(), true, false);
        boolean m4570b = C6780g.m4257Y() ? m4570b(C6774e.m4335q(), m4584a.toString()) : m4564c(C6774e.m4335q(), m4584a.toString());
        C6768g.m4609b(file);
        if (m4570b || C6768g.m4619a(file, m4584a((Iterable<C6770a>) map2.values(), false, true).toString())) {
            map2.clear();
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m4561e() {
        return f26586j;
    }

    /* renamed from: f */
    public static void m4560f() {
        m4573b(1, 2000L);
    }

    /* renamed from: g */
    public static void m4559g() {
        m4573b(3, 0L);
    }

    /* renamed from: h */
    public static void m4558h() {
        m4573b(4, 0L);
    }

    /* renamed from: i */
    public static void m4557i() {
        if (!C6780g.m4267O()) {
            return;
        }
        C6767f.m4634a(1, new RunnableC6766e(303));
    }

    /* renamed from: j */
    public static byte[] m4556j() {
        return new byte[]{Byte.MAX_VALUE, 100, 110, 31};
    }

    /* renamed from: k */
    public static void m4555k() {
        synchronized (f26587k) {
            f26588l = null;
        }
    }

    /* renamed from: m */
    private static String m4553m() {
        return C6780g.m4261U() + "pv.wa";
    }

    /* renamed from: n */
    private static String m4552n() {
        return C6780g.m4261U() + "cdt.wa";
    }

    /* renamed from: o */
    public static long m4551o() {
        Iterator<String> it = C6768g.m4622a(new File("/proc/meminfo"), 2).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (next.contains("MemTotal:")) {
                try {
                    return Long.parseLong(next.replaceAll("\\D+", ""));
                } catch (NumberFormatException e) {
                    C6768g.m4613a(e);
                }
            }
        }
        return 0L;
    }

    /* renamed from: p */
    private static String m4550p() {
        String str = f26588l;
        if (C6768g.m4617a(str)) {
            synchronized (f26587k) {
                String str2 = "https://errlog.umeng.com/api/crashsdk/logcollect";
                if (C6780g.m4266P()) {
                    str2 = "https://errlogos.umeng.com/api/crashsdk/logcollect";
                }
                str = C6768g.m4616a(C6771b.m4484k(), str2, true);
                f26588l = str;
            }
        }
        return str;
    }
}

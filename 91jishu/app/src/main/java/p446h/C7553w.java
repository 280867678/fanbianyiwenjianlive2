package p446h;

import com.arialyy.aria.core.listener.ISchedulers;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p421f.p424c0.C7109f;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p425s.C7171m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7280a;
import p421f.p441z.C7283c;
import p421f.p441z.C7287f;
import p446h.p447i0.C7339a;
import p446h.p447i0.C7340b;
import p460i.C7584f;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.w */
/* loaded from: classes2.dex */
public final class C7553w {

    /* renamed from: c */
    private final boolean f30179c;

    /* renamed from: d */
    private final String f30180d;

    /* renamed from: e */
    private final String f30181e;

    /* renamed from: f */
    private final String f30182f;

    /* renamed from: g */
    private final String f30183g;

    /* renamed from: h */
    private final int f30184h;

    /* renamed from: i */
    private final List<String> f30185i;

    /* renamed from: j */
    private final List<String> f30186j;

    /* renamed from: k */
    private final String f30187k;

    /* renamed from: l */
    private final String f30188l;

    /* renamed from: b */
    public static final C7556b f30178b = new C7556b(null);

    /* renamed from: a */
    private static final char[] f30177a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: h.w$a */
    /* loaded from: classes2.dex */
    public static final class C7554a {

        /* renamed from: a */
        public static final C7555a f30189a = new C7555a(null);

        /* renamed from: b */
        private String f30190b;

        /* renamed from: e */
        private String f30193e;

        /* renamed from: g */
        private final List<String> f30195g;

        /* renamed from: h */
        private List<String> f30196h;

        /* renamed from: i */
        private String f30197i;

        /* renamed from: c */
        private String f30191c = "";

        /* renamed from: d */
        private String f30192d = "";

        /* renamed from: f */
        private int f30194f = -1;

        /* renamed from: h.w$a$a */
        /* loaded from: classes2.dex */
        public static final class C7555a {
            private C7555a() {
            }

            public /* synthetic */ C7555a(C7256g c7256g) {
                this();
            }

            /* renamed from: e */
            public final int m730e(String str, int i, int i2) {
                try {
                    int parseInt = Integer.parseInt(C7556b.m725b(C7553w.f30178b, str, i, i2, "", false, false, false, false, null, 248, null));
                    if (1 > parseInt || 65535 < parseInt) {
                        return -1;
                    }
                    return parseInt;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* renamed from: f */
            public final int m729f(String str, int i, int i2) {
                while (i < i2) {
                    char charAt = str.charAt(i);
                    if (charAt == ':') {
                        return i;
                    }
                    if (charAt == '[') {
                        do {
                            i++;
                            if (i < i2) {
                            }
                        } while (str.charAt(i) != ']');
                    }
                    i++;
                }
                return i2;
            }

            /* renamed from: g */
            public final int m728g(String str, int i, int i2) {
                if (i2 - i < 2) {
                    return -1;
                }
                char charAt = str.charAt(i);
                if ((C7261l.m1861g(charAt, 97) < 0 || C7261l.m1861g(charAt, 122) > 0) && (C7261l.m1861g(charAt, 65) < 0 || C7261l.m1861g(charAt, 90) > 0)) {
                    return -1;
                }
                while (true) {
                    i++;
                    if (i >= i2) {
                        return -1;
                    }
                    char charAt2 = str.charAt(i);
                    if ('a' > charAt2 || 'z' < charAt2) {
                        if ('A' > charAt2 || 'Z' < charAt2) {
                            if ('0' > charAt2 || '9' < charAt2) {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 != ':') {
                                        return -1;
                                    }
                                    return i;
                                }
                            }
                        }
                    }
                }
            }

            /* renamed from: h */
            public final int m727h(String str, int i, int i2) {
                int i3 = 0;
                while (i < i2) {
                    char charAt = str.charAt(i);
                    if (charAt != '\\' && charAt != '/') {
                        break;
                    }
                    i3++;
                    i++;
                }
                return i3;
            }
        }

        public C7554a() {
            ArrayList arrayList = new ArrayList();
            this.f30195g = arrayList;
            arrayList.add("");
        }

        /* renamed from: d */
        private final int m755d() {
            int i = this.f30194f;
            if (i != -1) {
                return i;
            }
            C7556b c7556b = C7553w.f30178b;
            String str = this.f30190b;
            C7261l.m1865c(str);
            return c7556b.m724c(str);
        }

        /* renamed from: h */
        private final boolean m751h(String str) {
            boolean m2145m;
            if (!C7261l.m1867a(str, ".")) {
                m2145m = C7122p.m2145m(str, "%2e", true);
                return m2145m;
            }
            return true;
        }

        /* renamed from: i */
        private final boolean m750i(String str) {
            boolean m2145m;
            boolean m2145m2;
            boolean m2145m3;
            if (!C7261l.m1867a(str, "..")) {
                m2145m = C7122p.m2145m(str, "%2e.", true);
                if (m2145m) {
                    return true;
                }
                m2145m2 = C7122p.m2145m(str, ".%2e", true);
                if (m2145m2) {
                    return true;
                }
                m2145m3 = C7122p.m2145m(str, "%2e%2e", true);
                return m2145m3;
            }
            return true;
        }

        /* renamed from: l */
        private final void m747l() {
            List<String> list = this.f30195g;
            if (!(list.remove(list.size() - 1).length() == 0) || !(!this.f30195g.isEmpty())) {
                this.f30195g.add("");
                return;
            }
            List<String> list2 = this.f30195g;
            list2.set(list2.size() - 1, "");
        }

        /* renamed from: n */
        private final void m745n(String str, int i, int i2, boolean z, boolean z2) {
            String m725b = C7556b.m725b(C7553w.f30178b, str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, false, null, 240, null);
            if (m751h(m725b)) {
                return;
            }
            if (m750i(m725b)) {
                m747l();
                return;
            }
            List<String> list = this.f30195g;
            if (list.get(list.size() - 1).length() == 0) {
                List<String> list2 = this.f30195g;
                list2.set(list2.size() - 1, m725b);
            } else {
                this.f30195g.add(m725b);
            }
            if (!z) {
                return;
            }
            this.f30195g.add("");
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:9:0x0029). Please submit an issue!!! */
        /* renamed from: p */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m743p(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                if (r12 != r13) goto L3
                return
            L3:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L1e
                r1 = 92
                if (r0 != r1) goto L13
                goto L1e
            L13:
                java.util.List<java.lang.String> r0 = r10.f30195g
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L29
            L1e:
                java.util.List<java.lang.String> r0 = r10.f30195g
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.f30195g
                r0.add(r2)
                goto L41
            L29:
                r6 = r12
                if (r6 >= r13) goto L44
                java.lang.String r12 = "/\\"
                int r12 = p446h.p447i0.C7340b.m1502n(r11, r12, r6, r13)
                if (r12 >= r13) goto L36
                r0 = 1
                goto L37
            L36:
                r0 = 0
            L37:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.m745n(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L29
            L41:
                int r12 = r12 + 1
                goto L29
            L44:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p446h.C7553w.C7554a.m743p(java.lang.String, int, int):void");
        }

        /* renamed from: a */
        public final C7554a m758a(String str, String str2) {
            C7261l.m1863e(str, "encodedName");
            if (this.f30196h == null) {
                this.f30196h = new ArrayList();
            }
            List<String> list = this.f30196h;
            C7261l.m1865c(list);
            C7556b c7556b = C7553w.f30178b;
            list.add(C7556b.m725b(c7556b, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            List<String> list2 = this.f30196h;
            C7261l.m1865c(list2);
            list2.add(str2 != null ? C7556b.m725b(c7556b, str2, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null) : null);
            return this;
        }

        /* renamed from: b */
        public final C7554a m757b(String str, String str2) {
            C7261l.m1863e(str, "name");
            if (this.f30196h == null) {
                this.f30196h = new ArrayList();
            }
            List<String> list = this.f30196h;
            C7261l.m1865c(list);
            C7556b c7556b = C7553w.f30178b;
            list.add(C7556b.m725b(c7556b, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List<String> list2 = this.f30196h;
            C7261l.m1865c(list2);
            list2.add(str2 != null ? C7556b.m725b(c7556b, str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return this;
        }

        /* renamed from: c */
        public final C7553w m756c() {
            int m1971p;
            ArrayList arrayList;
            int m1971p2;
            String str = this.f30190b;
            if (str != null) {
                C7556b c7556b = C7553w.f30178b;
                String m720g = C7556b.m720g(c7556b, this.f30191c, 0, 0, false, 7, null);
                String m720g2 = C7556b.m720g(c7556b, this.f30192d, 0, 0, false, 7, null);
                String str2 = this.f30193e;
                if (str2 == null) {
                    throw new IllegalStateException("host == null");
                }
                int m755d = m755d();
                List<String> list = this.f30195g;
                m1971p = C7171m.m1971p(list, 10);
                ArrayList arrayList2 = new ArrayList(m1971p);
                for (String str3 : list) {
                    arrayList2.add(C7556b.m720g(C7553w.f30178b, str3, 0, 0, false, 7, null));
                }
                List<String> list2 = this.f30196h;
                if (list2 != null) {
                    m1971p2 = C7171m.m1971p(list2, 10);
                    arrayList = new ArrayList(m1971p2);
                    for (String str4 : list2) {
                        arrayList.add(str4 != null ? C7556b.m720g(C7553w.f30178b, str4, 0, 0, true, 3, null) : null);
                    }
                } else {
                    arrayList = null;
                }
                String str5 = this.f30197i;
                return new C7553w(str, m720g, m720g2, str2, m755d, arrayList2, arrayList, str5 != null ? C7556b.m720g(C7553w.f30178b, str5, 0, 0, false, 7, null) : null, toString());
            }
            throw new IllegalStateException("scheme == null");
        }

        /* renamed from: e */
        public final C7554a m754e(String str) {
            List<String> list;
            if (str != null) {
                C7556b c7556b = C7553w.f30178b;
                String m725b = C7556b.m725b(c7556b, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
                if (m725b != null) {
                    list = c7556b.m718i(m725b);
                    this.f30196h = list;
                    return this;
                }
            }
            list = null;
            this.f30196h = list;
            return this;
        }

        /* renamed from: f */
        public final List<String> m753f() {
            return this.f30195g;
        }

        /* renamed from: g */
        public final C7554a m752g(String str) {
            C7261l.m1863e(str, "host");
            String m1538e = C7339a.m1538e(C7556b.m720g(C7553w.f30178b, str, 0, 0, false, 7, null));
            if (m1538e != null) {
                this.f30193e = m1538e;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        /* renamed from: j */
        public final C7554a m749j(C7553w c7553w, String str) {
            int m1502n;
            int i;
            int i2;
            String str2;
            int i3;
            String str3;
            int i4;
            boolean z;
            boolean z2;
            boolean m2135w;
            boolean m2135w2;
            C7261l.m1863e(str, "input");
            int m1492x = C7340b.m1492x(str, 0, 0, 3, null);
            int m1490z = C7340b.m1490z(str, m1492x, 0, 2, null);
            C7555a c7555a = f30189a;
            int m728g = c7555a.m728g(str, m1492x, m1490z);
            String str4 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            char c = 65535;
            if (m728g != -1) {
                m2135w = C7122p.m2135w(str, "https:", m1492x, true);
                if (m2135w) {
                    this.f30190b = "https";
                    m1492x += 6;
                } else {
                    m2135w2 = C7122p.m2135w(str, "http:", m1492x, true);
                    if (!m2135w2) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String substring = str.substring(0, m728g);
                        C7261l.m1864d(substring, str4);
                        sb.append(substring);
                        sb.append("'");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f30190b = "http";
                    m1492x += 5;
                }
            } else if (c7553w == null) {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            } else {
                this.f30190b = c7553w.m761r();
            }
            int m727h = c7555a.m727h(str, m1492x, m1490z);
            char c2 = '?';
            char c3 = '#';
            if (m727h >= 2 || c7553w == null || (!C7261l.m1867a(c7553w.m761r(), this.f30190b))) {
                int i5 = m1492x + m727h;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    m1502n = C7340b.m1502n(str, "@/\\?#", i5, m1490z);
                    char charAt = m1502n != m1490z ? str.charAt(m1502n) : (char) 65535;
                    if (charAt == c || charAt == c3 || charAt == '/' || charAt == '\\' || charAt == c2) {
                        break;
                    }
                    if (charAt != '@') {
                        str3 = str4;
                        i3 = m1490z;
                    } else {
                        if (!z3) {
                            int m1503m = C7340b.m1503m(str, ':', i5, m1502n);
                            C7556b c7556b = C7553w.f30178b;
                            i3 = m1490z;
                            String str5 = str4;
                            String m725b = C7556b.m725b(c7556b, str, i5, m1503m, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z4) {
                                m725b = this.f30191c + "%40" + m725b;
                            }
                            this.f30191c = m725b;
                            if (m1503m != m1502n) {
                                this.f30192d = C7556b.m725b(c7556b, str, m1503m + 1, m1502n, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z2 = true;
                            } else {
                                z2 = z3;
                            }
                            z3 = z2;
                            str3 = str5;
                            z = true;
                            i4 = m1502n;
                        } else {
                            i3 = m1490z;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f30192d);
                            sb2.append("%40");
                            str3 = str4;
                            i4 = m1502n;
                            sb2.append(C7556b.m725b(C7553w.f30178b, str, i5, m1502n, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f30192d = sb2.toString();
                            z = z4;
                        }
                        i5 = i4 + 1;
                        z4 = z;
                    }
                    str4 = str3;
                    m1490z = i3;
                    c3 = '#';
                    c2 = '?';
                    c = 65535;
                }
                String str6 = str4;
                i = m1490z;
                C7555a c7555a2 = f30189a;
                int m729f = c7555a2.m729f(str, i5, m1502n);
                int i6 = m729f + 1;
                if (i6 < m1502n) {
                    i2 = i5;
                    this.f30193e = C7339a.m1538e(C7556b.m720g(C7553w.f30178b, str, i5, m729f, false, 4, null));
                    int m730e = c7555a2.m730e(str, i6, m1502n);
                    this.f30194f = m730e;
                    if (!(m730e != -1)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String substring2 = str.substring(i6, m1502n);
                        C7261l.m1864d(substring2, str6);
                        sb3.append(substring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                    str2 = str6;
                } else {
                    i2 = i5;
                    str2 = str6;
                    C7556b c7556b2 = C7553w.f30178b;
                    this.f30193e = C7339a.m1538e(C7556b.m720g(c7556b2, str, i2, m729f, false, 4, null));
                    String str7 = this.f30190b;
                    C7261l.m1865c(str7);
                    this.f30194f = c7556b2.m724c(str7);
                }
                if (!(this.f30193e != null)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String substring3 = str.substring(i2, m729f);
                    C7261l.m1864d(substring3, str2);
                    sb4.append(substring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                m1492x = m1502n;
            } else {
                this.f30191c = c7553w.m772g();
                this.f30192d = c7553w.m776c();
                this.f30193e = c7553w.m770i();
                this.f30194f = c7553w.m765n();
                this.f30195g.clear();
                this.f30195g.addAll(c7553w.m774e());
                if (m1492x == m1490z || str.charAt(m1492x) == '#') {
                    m754e(c7553w.m773f());
                }
                i = m1490z;
            }
            int i7 = i;
            int m1502n2 = C7340b.m1502n(str, "?#", m1492x, i7);
            m743p(str, m1492x, m1502n2);
            if (m1502n2 < i7 && str.charAt(m1502n2) == '?') {
                int m1503m2 = C7340b.m1503m(str, '#', m1502n2, i7);
                C7556b c7556b3 = C7553w.f30178b;
                this.f30196h = c7556b3.m718i(C7556b.m725b(c7556b3, str, m1502n2 + 1, m1503m2, " \"'<>#", true, false, true, false, null, 208, null));
                m1502n2 = m1503m2;
            }
            if (m1502n2 < i7 && str.charAt(m1502n2) == '#') {
                this.f30197i = C7556b.m725b(C7553w.f30178b, str, m1502n2 + 1, i7, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        /* renamed from: k */
        public final C7554a m748k(String str) {
            C7261l.m1863e(str, "password");
            this.f30192d = C7556b.m725b(C7553w.f30178b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        /* renamed from: m */
        public final C7554a m746m(int i) {
            boolean z = true;
            if (1 > i || 65535 < i) {
                z = false;
            }
            if (z) {
                this.f30194f = i;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i).toString());
        }

        /* renamed from: o */
        public final C7554a m744o() {
            String str = this.f30193e;
            String str2 = null;
            this.f30193e = str != null ? new C7109f("[\"<>^`{|}]").m2189b(str, "") : null;
            int size = this.f30195g.size();
            for (int i = 0; i < size; i++) {
                List<String> list = this.f30195g;
                list.set(i, C7556b.m725b(C7553w.f30178b, list.get(i), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> list2 = this.f30196h;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str3 = list2.get(i2);
                    list2.set(i2, str3 != null ? C7556b.m725b(C7553w.f30178b, str3, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str4 = this.f30197i;
            if (str4 != null) {
                str2 = C7556b.m725b(C7553w.f30178b, str4, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, ISchedulers.SUB_STOP, null);
            }
            this.f30197i = str2;
            return this;
        }

        /* renamed from: q */
        public final C7554a m742q(String str) {
            boolean m2145m;
            boolean m2145m2;
            C7261l.m1863e(str, "scheme");
            String str2 = "http";
            m2145m = C7122p.m2145m(str, str2, true);
            if (!m2145m) {
                str2 = "https";
                m2145m2 = C7122p.m2145m(str, str2, true);
                if (!m2145m2) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
            }
            this.f30190b = str2;
            return this;
        }

        /* renamed from: r */
        public final void m741r(String str) {
            this.f30197i = str;
        }

        /* renamed from: s */
        public final void m740s(String str) {
            C7261l.m1863e(str, "<set-?>");
            this.f30192d = str;
        }

        /* renamed from: t */
        public final void m739t(String str) {
            C7261l.m1863e(str, "<set-?>");
            this.f30191c = str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
            if ((r6.f30192d.length() > 0) != false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
            if (r1 != r3.m724c(r2)) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            String str;
            boolean m2128D;
            StringBuilder sb = new StringBuilder();
            String str2 = this.f30190b;
            if (str2 != null) {
                sb.append(str2);
                str = "://";
            } else {
                str = "//";
            }
            sb.append(str);
            boolean z = true;
            if (!(this.f30191c.length() > 0)) {
            }
            sb.append(this.f30191c);
            if (this.f30192d.length() <= 0) {
                z = false;
            }
            if (z) {
                sb.append(':');
                sb.append(this.f30192d);
            }
            sb.append('@');
            String str3 = this.f30193e;
            if (str3 != null) {
                C7261l.m1865c(str3);
                m2128D = C7123q.m2128D(str3, ':', false, 2, null);
                if (m2128D) {
                    sb.append('[');
                    sb.append(this.f30193e);
                    sb.append(']');
                } else {
                    sb.append(this.f30193e);
                }
            }
            if (this.f30194f != -1 || this.f30190b != null) {
                int m755d = m755d();
                String str4 = this.f30190b;
                if (str4 != null) {
                    C7556b c7556b = C7553w.f30178b;
                    C7261l.m1865c(str4);
                }
                sb.append(':');
                sb.append(m755d);
            }
            C7556b c7556b2 = C7553w.f30178b;
            c7556b2.m719h(this.f30195g, sb);
            if (this.f30196h != null) {
                sb.append('?');
                List<String> list = this.f30196h;
                C7261l.m1865c(list);
                c7556b2.m717j(list, sb);
            }
            if (this.f30197i != null) {
                sb.append('#');
                sb.append(this.f30197i);
            }
            String sb2 = sb.toString();
            C7261l.m1864d(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }

        /* renamed from: u */
        public final void m738u(String str) {
            this.f30193e = str;
        }

        /* renamed from: v */
        public final void m737v(int i) {
            this.f30194f = i;
        }

        /* renamed from: w */
        public final void m736w(String str) {
            this.f30190b = str;
        }

        /* renamed from: x */
        public final C7554a m735x(String str) {
            C7261l.m1863e(str, "username");
            this.f30191c = C7556b.m725b(C7553w.f30178b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    /* renamed from: h.w$b */
    /* loaded from: classes2.dex */
    public static final class C7556b {
        private C7556b() {
        }

        public /* synthetic */ C7556b(C7256g c7256g) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ String m725b(C7556b c7556b, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            return c7556b.m726a(str, (i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? str.length() : i2, str2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? false : z4, (i3 & 128) != 0 ? null : charset);
        }

        /* renamed from: e */
        private final boolean m722e(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && C7340b.m1533E(str.charAt(i + 1)) != -1 && C7340b.m1533E(str.charAt(i3)) != -1;
        }

        /* renamed from: g */
        public static /* synthetic */ String m720g(C7556b c7556b, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return c7556b.m721f(str, i, i2, z);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
            if (m722e(r16, r5, r18) == false) goto L39;
         */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m716k(C7584f c7584f, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            boolean m2128D;
            int i3 = i;
            C7584f c7584f2 = null;
            while (i3 < i2) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                int codePointAt = str.codePointAt(i3);
                if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                    if (codePointAt != 43 || !z3) {
                        if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z4)) {
                            m2128D = C7123q.m2128D(str2, (char) codePointAt, false, 2, null);
                            if (!m2128D) {
                                if (codePointAt == 37) {
                                    if (z) {
                                        if (z2) {
                                        }
                                    }
                                }
                                c7584f.m608n0(codePointAt);
                                i3 += Character.charCount(codePointAt);
                            }
                        }
                        if (c7584f2 == null) {
                            c7584f2 = new C7584f();
                        }
                        if (charset == null || C7261l.m1867a(charset, StandardCharsets.UTF_8)) {
                            c7584f2.m608n0(codePointAt);
                        } else {
                            c7584f2.m612j0(str, i3, Character.charCount(codePointAt) + i3, charset);
                        }
                        while (!c7584f2.mo520h()) {
                            int readByte = c7584f2.readByte() & 255;
                            c7584f.writeByte(37);
                            c7584f.writeByte(C7553w.f30177a[(readByte >> 4) & 15]);
                            c7584f.writeByte(C7553w.f30177a[readByte & 15]);
                        }
                        i3 += Character.charCount(codePointAt);
                    } else {
                        c7584f.mo534m(z ? "+" : "%2B");
                    }
                }
                i3 += Character.charCount(codePointAt);
            }
        }

        /* renamed from: l */
        private final void m715l(C7584f c7584f, String str, int i, int i2, boolean z) {
            int i3;
            while (i < i2) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                int codePointAt = str.codePointAt(i);
                if (codePointAt != 37 || (i3 = i + 2) >= i2) {
                    if (codePointAt == 43 && z) {
                        c7584f.writeByte(32);
                        i++;
                    }
                    c7584f.m608n0(codePointAt);
                    i += Character.charCount(codePointAt);
                } else {
                    int m1533E = C7340b.m1533E(str.charAt(i + 1));
                    int m1533E2 = C7340b.m1533E(str.charAt(i3));
                    if (m1533E != -1 && m1533E2 != -1) {
                        c7584f.writeByte((m1533E << 4) + m1533E2);
                        i = Character.charCount(codePointAt) + i3;
                    }
                    c7584f.m608n0(codePointAt);
                    i += Character.charCount(codePointAt);
                }
            }
        }

        /* renamed from: a */
        public final String m726a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            boolean m2128D;
            C7261l.m1863e(str, "$this$canonicalize");
            C7261l.m1863e(str2, "encodeSet");
            int i3 = i;
            while (i3 < i2) {
                int codePointAt = str.codePointAt(i3);
                if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z4)) {
                    m2128D = C7123q.m2128D(str2, (char) codePointAt, false, 2, null);
                    if (!m2128D) {
                        if (codePointAt == 37) {
                            if (z) {
                                if (z2) {
                                    if (!m722e(str, i3, i2)) {
                                        C7584f c7584f = new C7584f();
                                        c7584f.m609m0(str, i, i3);
                                        m716k(c7584f, str, i3, i2, str2, z, z2, z3, z4, charset);
                                        return c7584f.m629P();
                                    }
                                    if (codePointAt != 43 && z3) {
                                        C7584f c7584f2 = new C7584f();
                                        c7584f2.m609m0(str, i, i3);
                                        m716k(c7584f2, str, i3, i2, str2, z, z2, z3, z4, charset);
                                        return c7584f2.m629P();
                                    }
                                    i3 += Character.charCount(codePointAt);
                                }
                            }
                        }
                        if (codePointAt != 43) {
                        }
                        i3 += Character.charCount(codePointAt);
                    }
                }
                C7584f c7584f22 = new C7584f();
                c7584f22.m609m0(str, i, i3);
                m716k(c7584f22, str, i3, i2, str2, z, z2, z3, z4, charset);
                return c7584f22.m629P();
            }
            String substring = str.substring(i, i2);
            C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        /* renamed from: c */
        public final int m724c(String str) {
            C7261l.m1863e(str, "scheme");
            int hashCode = str.hashCode();
            if (hashCode != 3213448) {
                if (hashCode == 99617003 && str.equals("https")) {
                    return 443;
                }
            } else if (str.equals("http")) {
                return 80;
            }
            return -1;
        }

        /* renamed from: d */
        public final C7553w m723d(String str) {
            C7261l.m1863e(str, "$this$toHttpUrl");
            return new C7554a().m749j(null, str).m756c();
        }

        /* renamed from: f */
        public final String m721f(String str, int i, int i2, boolean z) {
            C7261l.m1863e(str, "$this$percentDecode");
            for (int i3 = i; i3 < i2; i3++) {
                char charAt = str.charAt(i3);
                if (charAt == '%' || (charAt == '+' && z)) {
                    C7584f c7584f = new C7584f();
                    c7584f.m609m0(str, i, i3);
                    m715l(c7584f, str, i3, i2, z);
                    return c7584f.m629P();
                }
            }
            String substring = str.substring(i, i2);
            C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        /* renamed from: h */
        public final void m719h(List<String> list, StringBuilder sb) {
            C7261l.m1863e(list, "$this$toPathString");
            C7261l.m1863e(sb, "out");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append(list.get(i));
            }
        }

        /* renamed from: i */
        public final List<String> m718i(String str) {
            int m2117O;
            int m2117O2;
            String str2;
            C7261l.m1863e(str, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                m2117O = C7123q.m2117O(str, '&', i, false, 4, null);
                if (m2117O == -1) {
                    m2117O = str.length();
                }
                int i2 = m2117O;
                m2117O2 = C7123q.m2117O(str, '=', i, false, 4, null);
                if (m2117O2 == -1 || m2117O2 > i2) {
                    String substring = str.substring(i, i2);
                    C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    str2 = null;
                } else {
                    String substring2 = str.substring(i, m2117O2);
                    C7261l.m1864d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    str2 = str.substring(m2117O2 + 1, i2);
                    C7261l.m1864d(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(str2);
                i = i2 + 1;
            }
            return arrayList;
        }

        /* renamed from: j */
        public final void m717j(List<String> list, StringBuilder sb) {
            C7283c m1796h;
            C7280a m1797g;
            C7261l.m1863e(list, "$this$toQueryString");
            C7261l.m1863e(sb, "out");
            m1796h = C7287f.m1796h(0, list.size());
            m1797g = C7287f.m1797g(m1796h, 2);
            int m1820b = m1797g.m1820b();
            int m1819c = m1797g.m1819c();
            int m1818d = m1797g.m1818d();
            if (m1818d >= 0) {
                if (m1820b > m1819c) {
                    return;
                }
            } else if (m1820b < m1819c) {
                return;
            }
            while (true) {
                String str = list.get(m1820b);
                String str2 = list.get(m1820b + 1);
                if (m1820b > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (m1820b != m1819c) {
                    m1820b += m1818d;
                } else {
                    return;
                }
            }
        }
    }

    public C7553w(String str, String str2, String str3, String str4, int i, List<String> list, List<String> list2, String str5, String str6) {
        C7261l.m1863e(str, "scheme");
        C7261l.m1863e(str2, "username");
        C7261l.m1863e(str3, "password");
        C7261l.m1863e(str4, "host");
        C7261l.m1863e(list, "pathSegments");
        C7261l.m1863e(str6, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f30180d = str;
        this.f30181e = str2;
        this.f30182f = str3;
        this.f30183g = str4;
        this.f30184h = i;
        this.f30185i = list;
        this.f30186j = list2;
        this.f30187k = str5;
        this.f30188l = str6;
        this.f30179c = C7261l.m1867a(str, "https");
    }

    /* renamed from: h */
    public static final C7553w m771h(String str) {
        return f30178b.m723d(str);
    }

    /* renamed from: b */
    public final String m777b() {
        int m2117O;
        if (this.f30187k == null) {
            return null;
        }
        m2117O = C7123q.m2117O(this.f30188l, '#', 0, false, 6, null);
        String str = this.f30188l;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(m2117O + 1);
        C7261l.m1864d(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }

    /* renamed from: c */
    public final String m776c() {
        int m2117O;
        int m2117O2;
        if (this.f30182f.length() == 0) {
            return "";
        }
        m2117O = C7123q.m2117O(this.f30188l, ':', this.f30180d.length() + 3, false, 4, null);
        m2117O2 = C7123q.m2117O(this.f30188l, '@', 0, false, 6, null);
        String str = this.f30188l;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(m2117O + 1, m2117O2);
        C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: d */
    public final String m775d() {
        int m2117O;
        m2117O = C7123q.m2117O(this.f30188l, '/', this.f30180d.length() + 3, false, 4, null);
        String str = this.f30188l;
        int m1502n = C7340b.m1502n(str, "?#", m2117O, str.length());
        String str2 = this.f30188l;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(m2117O, m1502n);
        C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: e */
    public final List<String> m774e() {
        int m2117O;
        m2117O = C7123q.m2117O(this.f30188l, '/', this.f30180d.length() + 3, false, 4, null);
        String str = this.f30188l;
        int m1502n = C7340b.m1502n(str, "?#", m2117O, str.length());
        ArrayList arrayList = new ArrayList();
        while (m2117O < m1502n) {
            int i = m2117O + 1;
            int m1503m = C7340b.m1503m(this.f30188l, '/', i, m1502n);
            String str2 = this.f30188l;
            Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
            String substring = str2.substring(i, m1503m);
            C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(substring);
            m2117O = m1503m;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7553w) && C7261l.m1867a(((C7553w) obj).f30188l, this.f30188l);
    }

    /* renamed from: f */
    public final String m773f() {
        int m2117O;
        if (this.f30186j == null) {
            return null;
        }
        m2117O = C7123q.m2117O(this.f30188l, '?', 0, false, 6, null);
        int i = m2117O + 1;
        String str = this.f30188l;
        int m1503m = C7340b.m1503m(str, '#', i, str.length());
        String str2 = this.f30188l;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(i, m1503m);
        C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: g */
    public final String m772g() {
        if (this.f30181e.length() == 0) {
            return "";
        }
        int length = this.f30180d.length() + 3;
        String str = this.f30188l;
        int m1502n = C7340b.m1502n(str, ":@", length, str.length());
        String str2 = this.f30188l;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(length, m1502n);
        C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public int hashCode() {
        return this.f30188l.hashCode();
    }

    /* renamed from: i */
    public final String m770i() {
        return this.f30183g;
    }

    /* renamed from: j */
    public final boolean m769j() {
        return this.f30179c;
    }

    /* renamed from: k */
    public final C7554a m768k() {
        C7554a c7554a = new C7554a();
        c7554a.m736w(this.f30180d);
        c7554a.m739t(m772g());
        c7554a.m740s(m776c());
        c7554a.m738u(this.f30183g);
        c7554a.m737v(this.f30184h != f30178b.m724c(this.f30180d) ? this.f30184h : -1);
        c7554a.m753f().clear();
        c7554a.m753f().addAll(m774e());
        c7554a.m754e(m773f());
        c7554a.m741r(m777b());
        return c7554a;
    }

    /* renamed from: l */
    public final C7554a m767l(String str) {
        C7261l.m1863e(str, "link");
        try {
            return new C7554a().m749j(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public final List<String> m766m() {
        return this.f30185i;
    }

    /* renamed from: n */
    public final int m765n() {
        return this.f30184h;
    }

    /* renamed from: o */
    public final String m764o() {
        if (this.f30186j == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f30178b.m717j(this.f30186j, sb);
        return sb.toString();
    }

    /* renamed from: p */
    public final String m763p() {
        C7554a m767l = m767l("/...");
        C7261l.m1865c(m767l);
        return m767l.m735x("").m748k("").m756c().toString();
    }

    /* renamed from: q */
    public final C7553w m762q(String str) {
        C7261l.m1863e(str, "link");
        C7554a m767l = m767l(str);
        if (m767l != null) {
            return m767l.m756c();
        }
        return null;
    }

    /* renamed from: r */
    public final String m761r() {
        return this.f30180d;
    }

    /* renamed from: s */
    public final URI m760s() {
        String c7554a = m768k().m744o().toString();
        try {
            return new URI(c7554a);
        } catch (URISyntaxException e) {
            try {
                URI create = URI.create(new C7109f("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").m2189b(c7554a, ""));
                C7261l.m1864d(create, "try {\n        val stripp…e) // Unexpected!\n      }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: t */
    public final URL m759t() {
        try {
            return new URL(this.f30188l);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        return this.f30188l;
    }
}

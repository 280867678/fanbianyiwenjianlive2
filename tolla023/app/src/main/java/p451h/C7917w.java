package p451h;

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
import p426f.p429c0.C7451f;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p430s.C7513m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7623a;
import p426f.p446z.C7626c;
import p426f.p446z.C7630f;
import p451h.p452k0.C7686a;
import p451h.p452k0.C7687b;
import p466i.C7949f;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.w */
/* loaded from: classes2.dex */
public final class C7917w {

    /* renamed from: c */
    private final boolean f31041c;

    /* renamed from: d */
    private final String f31042d;

    /* renamed from: e */
    private final String f31043e;

    /* renamed from: f */
    private final String f31044f;

    /* renamed from: g */
    private final String f31045g;

    /* renamed from: h */
    private final int f31046h;

    /* renamed from: i */
    private final List<String> f31047i;

    /* renamed from: j */
    private final List<String> f31048j;

    /* renamed from: k */
    private final String f31049k;

    /* renamed from: l */
    private final String f31050l;

    /* renamed from: b */
    public static final C7920b f31040b = new C7920b(null);

    /* renamed from: a */
    private static final char[] f31039a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: h.w$a */
    /* loaded from: classes2.dex */
    public static final class C7918a {

        /* renamed from: a */
        public static final C7919a f31051a = new C7919a(null);

        /* renamed from: b */
        private String f31052b;

        /* renamed from: e */
        private String f31055e;

        /* renamed from: g */
        private final List<String> f31057g;

        /* renamed from: h */
        private List<String> f31058h;

        /* renamed from: i */
        private String f31059i;

        /* renamed from: c */
        private String f31053c = "";

        /* renamed from: d */
        private String f31054d = "";

        /* renamed from: f */
        private int f31056f = -1;

        /* renamed from: h.w$a$a */
        /* loaded from: classes2.dex */
        public static final class C7919a {
            private C7919a() {
            }

            public /* synthetic */ C7919a(C7598g c7598g) {
                this();
            }

            /* renamed from: e */
            public final int m778e(String str, int i, int i2) {
                try {
                    int parseInt = Integer.parseInt(C7920b.m773b(C7917w.f31040b, str, i, i2, "", false, false, false, false, null, 248, null));
                    if (1 > parseInt || 65535 < parseInt) {
                        return -1;
                    }
                    return parseInt;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* renamed from: f */
            public final int m777f(String str, int i, int i2) {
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
            public final int m776g(String str, int i, int i2) {
                if (i2 - i < 2) {
                    return -1;
                }
                char charAt = str.charAt(i);
                if ((C7603l.m1978g(charAt, 97) < 0 || C7603l.m1978g(charAt, 122) > 0) && (C7603l.m1978g(charAt, 65) < 0 || C7603l.m1978g(charAt, 90) > 0)) {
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
            public final int m775h(String str, int i, int i2) {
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

        public C7918a() {
            ArrayList arrayList = new ArrayList();
            this.f31057g = arrayList;
            arrayList.add("");
        }

        /* renamed from: d */
        private final int m803d() {
            int i = this.f31056f;
            if (i != -1) {
                return i;
            }
            C7920b c7920b = C7917w.f31040b;
            String str = this.f31052b;
            C7603l.m1982c(str);
            return c7920b.m772c(str);
        }

        /* renamed from: h */
        private final boolean m799h(String str) {
            boolean m2271m;
            if (!C7603l.m1984a(str, ".")) {
                m2271m = C7464p.m2271m(str, "%2e", true);
                return m2271m;
            }
            return true;
        }

        /* renamed from: i */
        private final boolean m798i(String str) {
            boolean m2271m;
            boolean m2271m2;
            boolean m2271m3;
            if (!C7603l.m1984a(str, "..")) {
                m2271m = C7464p.m2271m(str, "%2e.", true);
                if (m2271m) {
                    return true;
                }
                m2271m2 = C7464p.m2271m(str, ".%2e", true);
                if (m2271m2) {
                    return true;
                }
                m2271m3 = C7464p.m2271m(str, "%2e%2e", true);
                return m2271m3;
            }
            return true;
        }

        /* renamed from: l */
        private final void m795l() {
            List<String> list = this.f31057g;
            if (!(list.remove(list.size() - 1).length() == 0) || !(!this.f31057g.isEmpty())) {
                this.f31057g.add("");
                return;
            }
            List<String> list2 = this.f31057g;
            list2.set(list2.size() - 1, "");
        }

        /* renamed from: n */
        private final void m793n(String str, int i, int i2, boolean z, boolean z2) {
            String m773b = C7920b.m773b(C7917w.f31040b, str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, false, null, 240, null);
            if (m799h(m773b)) {
                return;
            }
            if (m798i(m773b)) {
                m795l();
                return;
            }
            List<String> list = this.f31057g;
            if (list.get(list.size() - 1).length() == 0) {
                List<String> list2 = this.f31057g;
                list2.set(list2.size() - 1, m773b);
            } else {
                this.f31057g.add(m773b);
            }
            if (!z) {
                return;
            }
            this.f31057g.add("");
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
        private final void m791p(java.lang.String r11, int r12, int r13) {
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
                java.util.List<java.lang.String> r0 = r10.f31057g
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L29
            L1e:
                java.util.List<java.lang.String> r0 = r10.f31057g
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.f31057g
                r0.add(r2)
                goto L41
            L29:
                r6 = r12
                if (r6 >= r13) goto L44
                java.lang.String r12 = "/\\"
                int r12 = p451h.p452k0.C7687b.m1604n(r11, r12, r6, r13)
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
                r4.m793n(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L29
            L41:
                int r12 = r12 + 1
                goto L29
            L44:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p451h.C7917w.C7918a.m791p(java.lang.String, int, int):void");
        }

        /* renamed from: a */
        public final C7918a m806a(String str, String str2) {
            C7603l.m1980e(str, "encodedName");
            if (this.f31058h == null) {
                this.f31058h = new ArrayList();
            }
            List<String> list = this.f31058h;
            C7603l.m1982c(list);
            C7920b c7920b = C7917w.f31040b;
            list.add(C7920b.m773b(c7920b, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            List<String> list2 = this.f31058h;
            C7603l.m1982c(list2);
            list2.add(str2 != null ? C7920b.m773b(c7920b, str2, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null) : null);
            return this;
        }

        /* renamed from: b */
        public final C7918a m805b(String str, String str2) {
            C7603l.m1980e(str, "name");
            if (this.f31058h == null) {
                this.f31058h = new ArrayList();
            }
            List<String> list = this.f31058h;
            C7603l.m1982c(list);
            C7920b c7920b = C7917w.f31040b;
            list.add(C7920b.m773b(c7920b, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List<String> list2 = this.f31058h;
            C7603l.m1982c(list2);
            list2.add(str2 != null ? C7920b.m773b(c7920b, str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return this;
        }

        /* renamed from: c */
        public final C7917w m804c() {
            int m2090q;
            ArrayList arrayList;
            int m2090q2;
            String str = this.f31052b;
            if (str != null) {
                C7920b c7920b = C7917w.f31040b;
                String m768g = C7920b.m768g(c7920b, this.f31053c, 0, 0, false, 7, null);
                String m768g2 = C7920b.m768g(c7920b, this.f31054d, 0, 0, false, 7, null);
                String str2 = this.f31055e;
                if (str2 == null) {
                    throw new IllegalStateException("host == null");
                }
                int m803d = m803d();
                List<String> list = this.f31057g;
                m2090q = C7513m.m2090q(list, 10);
                ArrayList arrayList2 = new ArrayList(m2090q);
                for (String str3 : list) {
                    arrayList2.add(C7920b.m768g(C7917w.f31040b, str3, 0, 0, false, 7, null));
                }
                List<String> list2 = this.f31058h;
                if (list2 != null) {
                    m2090q2 = C7513m.m2090q(list2, 10);
                    arrayList = new ArrayList(m2090q2);
                    for (String str4 : list2) {
                        arrayList.add(str4 != null ? C7920b.m768g(C7917w.f31040b, str4, 0, 0, true, 3, null) : null);
                    }
                } else {
                    arrayList = null;
                }
                String str5 = this.f31059i;
                return new C7917w(str, m768g, m768g2, str2, m803d, arrayList2, arrayList, str5 != null ? C7920b.m768g(C7917w.f31040b, str5, 0, 0, false, 7, null) : null, toString());
            }
            throw new IllegalStateException("scheme == null");
        }

        /* renamed from: e */
        public final C7918a m802e(String str) {
            List<String> list;
            if (str != null) {
                C7920b c7920b = C7917w.f31040b;
                String m773b = C7920b.m773b(c7920b, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
                if (m773b != null) {
                    list = c7920b.m766i(m773b);
                    this.f31058h = list;
                    return this;
                }
            }
            list = null;
            this.f31058h = list;
            return this;
        }

        /* renamed from: f */
        public final List<String> m801f() {
            return this.f31057g;
        }

        /* renamed from: g */
        public final C7918a m800g(String str) {
            C7603l.m1980e(str, "host");
            String m1642e = C7686a.m1642e(C7920b.m768g(C7917w.f31040b, str, 0, 0, false, 7, null));
            if (m1642e != null) {
                this.f31055e = m1642e;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        /* renamed from: j */
        public final C7918a m797j(C7917w c7917w, String str) {
            int m1604n;
            int i;
            int i2;
            String str2;
            int i3;
            String str3;
            int i4;
            boolean z;
            boolean z2;
            boolean m2260x;
            boolean m2260x2;
            C7603l.m1980e(str, "input");
            int m1594x = C7687b.m1594x(str, 0, 0, 3, null);
            int m1592z = C7687b.m1592z(str, m1594x, 0, 2, null);
            C7919a c7919a = f31051a;
            int m776g = c7919a.m776g(str, m1594x, m1592z);
            String str4 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            char c = 65535;
            if (m776g != -1) {
                m2260x = C7464p.m2260x(str, "https:", m1594x, true);
                if (m2260x) {
                    this.f31052b = "https";
                    m1594x += 6;
                } else {
                    m2260x2 = C7464p.m2260x(str, "http:", m1594x, true);
                    if (!m2260x2) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String substring = str.substring(0, m776g);
                        C7603l.m1981d(substring, str4);
                        sb.append(substring);
                        sb.append("'");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f31052b = "http";
                    m1594x += 5;
                }
            } else if (c7917w == null) {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            } else {
                this.f31052b = c7917w.m809r();
            }
            int m775h = c7919a.m775h(str, m1594x, m1592z);
            char c2 = '?';
            char c3 = '#';
            if (m775h >= 2 || c7917w == null || (!C7603l.m1984a(c7917w.m809r(), this.f31052b))) {
                int i5 = m1594x + m775h;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    m1604n = C7687b.m1604n(str, "@/\\?#", i5, m1592z);
                    char charAt = m1604n != m1592z ? str.charAt(m1604n) : (char) 65535;
                    if (charAt == c || charAt == c3 || charAt == '/' || charAt == '\\' || charAt == c2) {
                        break;
                    }
                    if (charAt != '@') {
                        str3 = str4;
                        i3 = m1592z;
                    } else {
                        if (!z3) {
                            int m1605m = C7687b.m1605m(str, ':', i5, m1604n);
                            C7920b c7920b = C7917w.f31040b;
                            i3 = m1592z;
                            String str5 = str4;
                            String m773b = C7920b.m773b(c7920b, str, i5, m1605m, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z4) {
                                m773b = this.f31053c + "%40" + m773b;
                            }
                            this.f31053c = m773b;
                            if (m1605m != m1604n) {
                                this.f31054d = C7920b.m773b(c7920b, str, m1605m + 1, m1604n, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z2 = true;
                            } else {
                                z2 = z3;
                            }
                            z3 = z2;
                            str3 = str5;
                            z = true;
                            i4 = m1604n;
                        } else {
                            i3 = m1592z;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f31054d);
                            sb2.append("%40");
                            str3 = str4;
                            i4 = m1604n;
                            sb2.append(C7920b.m773b(C7917w.f31040b, str, i5, m1604n, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f31054d = sb2.toString();
                            z = z4;
                        }
                        i5 = i4 + 1;
                        z4 = z;
                    }
                    str4 = str3;
                    m1592z = i3;
                    c3 = '#';
                    c2 = '?';
                    c = 65535;
                }
                String str6 = str4;
                i = m1592z;
                C7919a c7919a2 = f31051a;
                int m777f = c7919a2.m777f(str, i5, m1604n);
                int i6 = m777f + 1;
                if (i6 < m1604n) {
                    i2 = i5;
                    this.f31055e = C7686a.m1642e(C7920b.m768g(C7917w.f31040b, str, i5, m777f, false, 4, null));
                    int m778e = c7919a2.m778e(str, i6, m1604n);
                    this.f31056f = m778e;
                    if (!(m778e != -1)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String substring2 = str.substring(i6, m1604n);
                        C7603l.m1981d(substring2, str6);
                        sb3.append(substring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                    str2 = str6;
                } else {
                    i2 = i5;
                    str2 = str6;
                    C7920b c7920b2 = C7917w.f31040b;
                    this.f31055e = C7686a.m1642e(C7920b.m768g(c7920b2, str, i2, m777f, false, 4, null));
                    String str7 = this.f31052b;
                    C7603l.m1982c(str7);
                    this.f31056f = c7920b2.m772c(str7);
                }
                if (!(this.f31055e != null)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String substring3 = str.substring(i2, m777f);
                    C7603l.m1981d(substring3, str2);
                    sb4.append(substring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                m1594x = m1604n;
            } else {
                this.f31053c = c7917w.m820g();
                this.f31054d = c7917w.m824c();
                this.f31055e = c7917w.m818i();
                this.f31056f = c7917w.m813n();
                this.f31057g.clear();
                this.f31057g.addAll(c7917w.m822e());
                if (m1594x == m1592z || str.charAt(m1594x) == '#') {
                    m802e(c7917w.m821f());
                }
                i = m1592z;
            }
            int i7 = i;
            int m1604n2 = C7687b.m1604n(str, "?#", m1594x, i7);
            m791p(str, m1594x, m1604n2);
            if (m1604n2 < i7 && str.charAt(m1604n2) == '?') {
                int m1605m2 = C7687b.m1605m(str, '#', m1604n2, i7);
                C7920b c7920b3 = C7917w.f31040b;
                this.f31058h = c7920b3.m766i(C7920b.m773b(c7920b3, str, m1604n2 + 1, m1605m2, " \"'<>#", true, false, true, false, null, 208, null));
                m1604n2 = m1605m2;
            }
            if (m1604n2 < i7 && str.charAt(m1604n2) == '#') {
                this.f31059i = C7920b.m773b(C7917w.f31040b, str, m1604n2 + 1, i7, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        /* renamed from: k */
        public final C7918a m796k(String str) {
            C7603l.m1980e(str, "password");
            this.f31054d = C7920b.m773b(C7917w.f31040b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        /* renamed from: m */
        public final C7918a m794m(int i) {
            boolean z = true;
            if (1 > i || 65535 < i) {
                z = false;
            }
            if (z) {
                this.f31056f = i;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i).toString());
        }

        /* renamed from: o */
        public final C7918a m792o() {
            String str = this.f31055e;
            String str2 = null;
            this.f31055e = str != null ? new C7451f("[\"<>^`{|}]").m2318b(str, "") : null;
            int size = this.f31057g.size();
            for (int i = 0; i < size; i++) {
                List<String> list = this.f31057g;
                list.set(i, C7920b.m773b(C7917w.f31040b, list.get(i), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> list2 = this.f31058h;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str3 = list2.get(i2);
                    list2.set(i2, str3 != null ? C7920b.m773b(C7917w.f31040b, str3, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str4 = this.f31059i;
            if (str4 != null) {
                str2 = C7920b.m773b(C7917w.f31040b, str4, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, ISchedulers.SUB_STOP, null);
            }
            this.f31059i = str2;
            return this;
        }

        /* renamed from: q */
        public final C7918a m790q(String str) {
            boolean m2271m;
            boolean m2271m2;
            C7603l.m1980e(str, "scheme");
            String str2 = "http";
            m2271m = C7464p.m2271m(str, str2, true);
            if (!m2271m) {
                str2 = "https";
                m2271m2 = C7464p.m2271m(str, str2, true);
                if (!m2271m2) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
            }
            this.f31052b = str2;
            return this;
        }

        /* renamed from: r */
        public final void m789r(String str) {
            this.f31059i = str;
        }

        /* renamed from: s */
        public final void m788s(String str) {
            C7603l.m1980e(str, "<set-?>");
            this.f31054d = str;
        }

        /* renamed from: t */
        public final void m787t(String str) {
            C7603l.m1980e(str, "<set-?>");
            this.f31053c = str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
            if ((r6.f31054d.length() > 0) != false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
            if (r1 != r3.m772c(r2)) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            String str;
            boolean m2254E;
            StringBuilder sb = new StringBuilder();
            String str2 = this.f31052b;
            if (str2 != null) {
                sb.append(str2);
                str = "://";
            } else {
                str = "//";
            }
            sb.append(str);
            boolean z = true;
            if (!(this.f31053c.length() > 0)) {
            }
            sb.append(this.f31053c);
            if (this.f31054d.length() <= 0) {
                z = false;
            }
            if (z) {
                sb.append(':');
                sb.append(this.f31054d);
            }
            sb.append('@');
            String str3 = this.f31055e;
            if (str3 != null) {
                C7603l.m1982c(str3);
                m2254E = C7465q.m2254E(str3, ':', false, 2, null);
                if (m2254E) {
                    sb.append('[');
                    sb.append(this.f31055e);
                    sb.append(']');
                } else {
                    sb.append(this.f31055e);
                }
            }
            if (this.f31056f != -1 || this.f31052b != null) {
                int m803d = m803d();
                String str4 = this.f31052b;
                if (str4 != null) {
                    C7920b c7920b = C7917w.f31040b;
                    C7603l.m1982c(str4);
                }
                sb.append(':');
                sb.append(m803d);
            }
            C7920b c7920b2 = C7917w.f31040b;
            c7920b2.m767h(this.f31057g, sb);
            if (this.f31058h != null) {
                sb.append('?');
                List<String> list = this.f31058h;
                C7603l.m1982c(list);
                c7920b2.m765j(list, sb);
            }
            if (this.f31059i != null) {
                sb.append('#');
                sb.append(this.f31059i);
            }
            String sb2 = sb.toString();
            C7603l.m1981d(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }

        /* renamed from: u */
        public final void m786u(String str) {
            this.f31055e = str;
        }

        /* renamed from: v */
        public final void m785v(int i) {
            this.f31056f = i;
        }

        /* renamed from: w */
        public final void m784w(String str) {
            this.f31052b = str;
        }

        /* renamed from: x */
        public final C7918a m783x(String str) {
            C7603l.m1980e(str, "username");
            this.f31053c = C7920b.m773b(C7917w.f31040b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    /* renamed from: h.w$b */
    /* loaded from: classes2.dex */
    public static final class C7920b {
        private C7920b() {
        }

        public /* synthetic */ C7920b(C7598g c7598g) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ String m773b(C7920b c7920b, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            return c7920b.m774a(str, (i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? str.length() : i2, str2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? false : z4, (i3 & 128) != 0 ? null : charset);
        }

        /* renamed from: e */
        private final boolean m770e(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && C7687b.m1637E(str.charAt(i + 1)) != -1 && C7687b.m1637E(str.charAt(i3)) != -1;
        }

        /* renamed from: g */
        public static /* synthetic */ String m768g(C7920b c7920b, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return c7920b.m769f(str, i, i2, z);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
            if (m770e(r16, r5, r18) == false) goto L39;
         */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m764k(C7949f c7949f, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            boolean m2254E;
            int i3 = i;
            C7949f c7949f2 = null;
            while (i3 < i2) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                int codePointAt = str.codePointAt(i3);
                if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                    if (codePointAt != 43 || !z3) {
                        if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z4)) {
                            m2254E = C7465q.m2254E(str2, (char) codePointAt, false, 2, null);
                            if (!m2254E) {
                                if (codePointAt == 37) {
                                    if (z) {
                                        if (z2) {
                                        }
                                    }
                                }
                                c7949f.m649u0(codePointAt);
                                i3 += Character.charCount(codePointAt);
                            }
                        }
                        if (c7949f2 == null) {
                            c7949f2 = new C7949f();
                        }
                        if (charset == null || C7603l.m1984a(charset, StandardCharsets.UTF_8)) {
                            c7949f2.m649u0(codePointAt);
                        } else {
                            c7949f2.m653q0(str, i3, Character.charCount(codePointAt) + i3, charset);
                        }
                        while (!c7949f2.mo550i()) {
                            int readByte = c7949f2.readByte() & 255;
                            c7949f.writeByte(37);
                            c7949f.writeByte(C7917w.f31039a[(readByte >> 4) & 15]);
                            c7949f.writeByte(C7917w.f31039a[readByte & 15]);
                        }
                        i3 += Character.charCount(codePointAt);
                    } else {
                        c7949f.mo567o(z ? "+" : "%2B");
                    }
                }
                i3 += Character.charCount(codePointAt);
            }
        }

        /* renamed from: l */
        private final void m763l(C7949f c7949f, String str, int i, int i2, boolean z) {
            int i3;
            while (i < i2) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                int codePointAt = str.codePointAt(i);
                if (codePointAt != 37 || (i3 = i + 2) >= i2) {
                    if (codePointAt == 43 && z) {
                        c7949f.writeByte(32);
                        i++;
                    }
                    c7949f.m649u0(codePointAt);
                    i += Character.charCount(codePointAt);
                } else {
                    int m1637E = C7687b.m1637E(str.charAt(i + 1));
                    int m1637E2 = C7687b.m1637E(str.charAt(i3));
                    if (m1637E != -1 && m1637E2 != -1) {
                        c7949f.writeByte((m1637E << 4) + m1637E2);
                        i = Character.charCount(codePointAt) + i3;
                    }
                    c7949f.m649u0(codePointAt);
                    i += Character.charCount(codePointAt);
                }
            }
        }

        /* renamed from: a */
        public final String m774a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            boolean m2254E;
            C7603l.m1980e(str, "$this$canonicalize");
            C7603l.m1980e(str2, "encodeSet");
            int i3 = i;
            while (i3 < i2) {
                int codePointAt = str.codePointAt(i3);
                if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z4)) {
                    m2254E = C7465q.m2254E(str2, (char) codePointAt, false, 2, null);
                    if (!m2254E) {
                        if (codePointAt == 37) {
                            if (z) {
                                if (z2) {
                                    if (!m770e(str, i3, i2)) {
                                        C7949f c7949f = new C7949f();
                                        c7949f.m650t0(str, i, i3);
                                        m764k(c7949f, str, i3, i2, str2, z, z2, z3, z4, charset);
                                        return c7949f.m671a0();
                                    }
                                    if (codePointAt != 43 && z3) {
                                        C7949f c7949f2 = new C7949f();
                                        c7949f2.m650t0(str, i, i3);
                                        m764k(c7949f2, str, i3, i2, str2, z, z2, z3, z4, charset);
                                        return c7949f2.m671a0();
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
                C7949f c7949f22 = new C7949f();
                c7949f22.m650t0(str, i, i3);
                m764k(c7949f22, str, i3, i2, str2, z, z2, z3, z4, charset);
                return c7949f22.m671a0();
            }
            String substring = str.substring(i, i2);
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        /* renamed from: c */
        public final int m772c(String str) {
            C7603l.m1980e(str, "scheme");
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
        public final C7917w m771d(String str) {
            C7603l.m1980e(str, "$this$toHttpUrl");
            return new C7918a().m797j(null, str).m804c();
        }

        /* renamed from: f */
        public final String m769f(String str, int i, int i2, boolean z) {
            C7603l.m1980e(str, "$this$percentDecode");
            for (int i3 = i; i3 < i2; i3++) {
                char charAt = str.charAt(i3);
                if (charAt == '%' || (charAt == '+' && z)) {
                    C7949f c7949f = new C7949f();
                    c7949f.m650t0(str, i, i3);
                    m763l(c7949f, str, i3, i2, z);
                    return c7949f.m671a0();
                }
            }
            String substring = str.substring(i, i2);
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        /* renamed from: h */
        public final void m767h(List<String> list, StringBuilder sb) {
            C7603l.m1980e(list, "$this$toPathString");
            C7603l.m1980e(sb, "out");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append(list.get(i));
            }
        }

        /* renamed from: i */
        public final List<String> m766i(String str) {
            int m2243P;
            int m2243P2;
            String str2;
            C7603l.m1980e(str, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                m2243P = C7465q.m2243P(str, '&', i, false, 4, null);
                if (m2243P == -1) {
                    m2243P = str.length();
                }
                int i2 = m2243P;
                m2243P2 = C7465q.m2243P(str, '=', i, false, 4, null);
                if (m2243P2 == -1 || m2243P2 > i2) {
                    String substring = str.substring(i, i2);
                    C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    str2 = null;
                } else {
                    String substring2 = str.substring(i, m2243P2);
                    C7603l.m1981d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    str2 = str.substring(m2243P2 + 1, i2);
                    C7603l.m1981d(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(str2);
                i = i2 + 1;
            }
            return arrayList;
        }

        /* renamed from: j */
        public final void m765j(List<String> list, StringBuilder sb) {
            C7626c m1913h;
            C7623a m1914g;
            C7603l.m1980e(list, "$this$toQueryString");
            C7603l.m1980e(sb, "out");
            m1913h = C7630f.m1913h(0, list.size());
            m1914g = C7630f.m1914g(m1913h, 2);
            int m1937b = m1914g.m1937b();
            int m1936c = m1914g.m1936c();
            int m1935d = m1914g.m1935d();
            if (m1935d >= 0) {
                if (m1937b > m1936c) {
                    return;
                }
            } else if (m1937b < m1936c) {
                return;
            }
            while (true) {
                String str = list.get(m1937b);
                String str2 = list.get(m1937b + 1);
                if (m1937b > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (m1937b != m1936c) {
                    m1937b += m1935d;
                } else {
                    return;
                }
            }
        }
    }

    public C7917w(String str, String str2, String str3, String str4, int i, List<String> list, List<String> list2, String str5, String str6) {
        C7603l.m1980e(str, "scheme");
        C7603l.m1980e(str2, "username");
        C7603l.m1980e(str3, "password");
        C7603l.m1980e(str4, "host");
        C7603l.m1980e(list, "pathSegments");
        C7603l.m1980e(str6, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f31042d = str;
        this.f31043e = str2;
        this.f31044f = str3;
        this.f31045g = str4;
        this.f31046h = i;
        this.f31047i = list;
        this.f31048j = list2;
        this.f31049k = str5;
        this.f31050l = str6;
        this.f31041c = C7603l.m1984a(str, "https");
    }

    /* renamed from: h */
    public static final C7917w m819h(String str) {
        return f31040b.m771d(str);
    }

    /* renamed from: b */
    public final String m825b() {
        int m2243P;
        if (this.f31049k == null) {
            return null;
        }
        m2243P = C7465q.m2243P(this.f31050l, '#', 0, false, 6, null);
        String str = this.f31050l;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(m2243P + 1);
        C7603l.m1981d(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }

    /* renamed from: c */
    public final String m824c() {
        int m2243P;
        int m2243P2;
        if (this.f31044f.length() == 0) {
            return "";
        }
        m2243P = C7465q.m2243P(this.f31050l, ':', this.f31042d.length() + 3, false, 4, null);
        m2243P2 = C7465q.m2243P(this.f31050l, '@', 0, false, 6, null);
        String str = this.f31050l;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(m2243P + 1, m2243P2);
        C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: d */
    public final String m823d() {
        int m2243P;
        m2243P = C7465q.m2243P(this.f31050l, '/', this.f31042d.length() + 3, false, 4, null);
        String str = this.f31050l;
        int m1604n = C7687b.m1604n(str, "?#", m2243P, str.length());
        String str2 = this.f31050l;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(m2243P, m1604n);
        C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: e */
    public final List<String> m822e() {
        int m2243P;
        m2243P = C7465q.m2243P(this.f31050l, '/', this.f31042d.length() + 3, false, 4, null);
        String str = this.f31050l;
        int m1604n = C7687b.m1604n(str, "?#", m2243P, str.length());
        ArrayList arrayList = new ArrayList();
        while (m2243P < m1604n) {
            int i = m2243P + 1;
            int m1605m = C7687b.m1605m(this.f31050l, '/', i, m1604n);
            String str2 = this.f31050l;
            Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
            String substring = str2.substring(i, m1605m);
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(substring);
            m2243P = m1605m;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7917w) && C7603l.m1984a(((C7917w) obj).f31050l, this.f31050l);
    }

    /* renamed from: f */
    public final String m821f() {
        int m2243P;
        if (this.f31048j == null) {
            return null;
        }
        m2243P = C7465q.m2243P(this.f31050l, '?', 0, false, 6, null);
        int i = m2243P + 1;
        String str = this.f31050l;
        int m1605m = C7687b.m1605m(str, '#', i, str.length());
        String str2 = this.f31050l;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(i, m1605m);
        C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: g */
    public final String m820g() {
        if (this.f31043e.length() == 0) {
            return "";
        }
        int length = this.f31042d.length() + 3;
        String str = this.f31050l;
        int m1604n = C7687b.m1604n(str, ":@", length, str.length());
        String str2 = this.f31050l;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(length, m1604n);
        C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public int hashCode() {
        return this.f31050l.hashCode();
    }

    /* renamed from: i */
    public final String m818i() {
        return this.f31045g;
    }

    /* renamed from: j */
    public final boolean m817j() {
        return this.f31041c;
    }

    /* renamed from: k */
    public final C7918a m816k() {
        C7918a c7918a = new C7918a();
        c7918a.m784w(this.f31042d);
        c7918a.m787t(m820g());
        c7918a.m788s(m824c());
        c7918a.m786u(this.f31045g);
        c7918a.m785v(this.f31046h != f31040b.m772c(this.f31042d) ? this.f31046h : -1);
        c7918a.m801f().clear();
        c7918a.m801f().addAll(m822e());
        c7918a.m802e(m821f());
        c7918a.m789r(m825b());
        return c7918a;
    }

    /* renamed from: l */
    public final C7918a m815l(String str) {
        C7603l.m1980e(str, "link");
        try {
            return new C7918a().m797j(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public final List<String> m814m() {
        return this.f31047i;
    }

    /* renamed from: n */
    public final int m813n() {
        return this.f31046h;
    }

    /* renamed from: o */
    public final String m812o() {
        if (this.f31048j == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f31040b.m765j(this.f31048j, sb);
        return sb.toString();
    }

    /* renamed from: p */
    public final String m811p() {
        C7918a m815l = m815l("/...");
        C7603l.m1982c(m815l);
        return m815l.m783x("").m796k("").m804c().toString();
    }

    /* renamed from: q */
    public final C7917w m810q(String str) {
        C7603l.m1980e(str, "link");
        C7918a m815l = m815l(str);
        if (m815l != null) {
            return m815l.m804c();
        }
        return null;
    }

    /* renamed from: r */
    public final String m809r() {
        return this.f31042d;
    }

    /* renamed from: s */
    public final URI m808s() {
        String c7918a = m816k().m792o().toString();
        try {
            return new URI(c7918a);
        } catch (URISyntaxException e) {
            try {
                URI create = URI.create(new C7451f("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").m2318b(c7918a, ""));
                C7603l.m1981d(create, "try {\n        val stripp…e) // Unexpected!\n      }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: t */
    public final URL m807t() {
        try {
            return new URL(this.f31050l);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        return this.f31050l;
    }
}

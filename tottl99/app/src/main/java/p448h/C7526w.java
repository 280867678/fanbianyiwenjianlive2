package p448h;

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
import p423f.p426c0.C7082f;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p427s.C7144m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7253a;
import p423f.p443z.C7256c;
import p423f.p443z.C7260f;
import p448h.p449i0.C7312a;
import p448h.p449i0.C7313b;
import p462i.C7557f;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.w */
/* loaded from: classes2.dex */
public final class C7526w {

    /* renamed from: c */
    private final boolean f27330c;

    /* renamed from: d */
    private final String f27331d;

    /* renamed from: e */
    private final String f27332e;

    /* renamed from: f */
    private final String f27333f;

    /* renamed from: g */
    private final String f27334g;

    /* renamed from: h */
    private final int f27335h;

    /* renamed from: i */
    private final List<String> f27336i;

    /* renamed from: j */
    private final List<String> f27337j;

    /* renamed from: k */
    private final String f27338k;

    /* renamed from: l */
    private final String f27339l;

    /* renamed from: b */
    public static final C7529b f27329b = new C7529b(null);

    /* renamed from: a */
    private static final char[] f27328a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: h.w$a */
    /* loaded from: classes2.dex */
    public static final class C7527a {

        /* renamed from: a */
        public static final C7528a f27340a = new C7528a(null);

        /* renamed from: b */
        private String f27341b;

        /* renamed from: e */
        private String f27344e;

        /* renamed from: g */
        private final List<String> f27346g;

        /* renamed from: h */
        private List<String> f27347h;

        /* renamed from: i */
        private String f27348i;

        /* renamed from: c */
        private String f27342c = "";

        /* renamed from: d */
        private String f27343d = "";

        /* renamed from: f */
        private int f27345f = -1;

        /* renamed from: h.w$a$a */
        /* loaded from: classes2.dex */
        public static final class C7528a {
            private C7528a() {
            }

            public /* synthetic */ C7528a(C7229g c7229g) {
                this();
            }

            /* renamed from: e */
            public final int m31943e(String str, int i, int i2) {
                try {
                    int parseInt = Integer.parseInt(C7529b.m31947b(C7526w.f27329b, str, i, i2, "", false, false, false, false, null, 248, null));
                    if (1 > parseInt || 65535 < parseInt) {
                        return -1;
                    }
                    return parseInt;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* renamed from: f */
            public final int m31944f(String str, int i, int i2) {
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
            public final int m31945g(String str, int i, int i2) {
                if (i2 - i < 2) {
                    return -1;
                }
                char charAt = str.charAt(i);
                if ((C7234l.m30619g(charAt, 97) < 0 || C7234l.m30619g(charAt, 122) > 0) && (C7234l.m30619g(charAt, 65) < 0 || C7234l.m30619g(charAt, 90) > 0)) {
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
            public final int m31946h(String str, int i, int i2) {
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

        public C7527a() {
            ArrayList arrayList = new ArrayList();
            this.f27346g = arrayList;
            arrayList.add("");
        }

        /* renamed from: d */
        private final int m31915d() {
            int i = this.f27345f;
            if (i != -1) {
                return i;
            }
            C7529b c7529b = C7526w.f27329b;
            String str = this.f27341b;
            C7234l.m30615c(str);
            return c7529b.mo25926c(str);
        }

        /* renamed from: h */
        private final boolean m31916h(String str) {
            boolean m30315m;
            if (!C7234l.m30613a(str, ".")) {
                m30315m = C7095p.m30315m(str, "%2e", true);
                return m30315m;
            }
            return true;
        }

        /* renamed from: i */
        private final boolean m31917i(String str) {
            boolean m30315m;
            boolean m30315m2;
            boolean m30315m3;
            if (!C7234l.m30613a(str, "..")) {
                m30315m = C7095p.m30315m(str, "%2e.", true);
                if (m30315m) {
                    return true;
                }
                m30315m2 = C7095p.m30315m(str, ".%2e", true);
                if (m30315m2) {
                    return true;
                }
                m30315m3 = C7095p.m30315m(str, "%2e%2e", true);
                return m30315m3;
            }
            return true;
        }

        /* renamed from: l */
        private final void m31918l() {
            List<String> list = this.f27346g;
            if (!(list.remove(list.size() - 1).length() == 0) || !(!this.f27346g.isEmpty())) {
                this.f27346g.add("");
                return;
            }
            List<String> list2 = this.f27346g;
            list2.set(list2.size() - 1, "");
        }

        /* renamed from: n */
        private final void m31919n(String str, int i, int i2, boolean z, boolean z2) {
            String m31947b = C7529b.m31947b(C7526w.f27329b, str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, false, null, 240, null);
            if (m31916h(m31947b)) {
                return;
            }
            if (m31917i(m31947b)) {
                m31918l();
                return;
            }
            List<String> list = this.f27346g;
            if (list.get(list.size() - 1).length() == 0) {
                List<String> list2 = this.f27346g;
                list2.set(list2.size() - 1, m31947b);
            } else {
                this.f27346g.add(m31947b);
            }
            if (!z) {
                return;
            }
            this.f27346g.add("");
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
        private final void m31920p(java.lang.String r11, int r12, int r13) {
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
                java.util.List<java.lang.String> r0 = r10.f27346g
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L29
            L1e:
                java.util.List<java.lang.String> r0 = r10.f27346g
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.f27346g
                r0.add(r2)
                goto L41
            L29:
                r6 = r12
                if (r6 >= r13) goto L44
                java.lang.String r12 = "/\\"
                int r12 = p448h.p449i0.C7313b.m31012n(r11, r12, r6, r13)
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
                r4.m31919n(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L29
            L41:
                int r12 = r12 + 1
                goto L29
            L44:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p448h.C7526w.C7527a.m31920p(java.lang.String, int, int):void");
        }

        /* renamed from: a */
        public final C7527a mo25906a(String str, String str2) {
            C7234l.m30617e(str, "encodedName");
            if (this.f27347h == null) {
                this.f27347h = new ArrayList();
            }
            List<String> list = this.f27347h;
            C7234l.m30615c(list);
            C7529b c7529b = C7526w.f27329b;
            list.add(C7529b.m31947b(c7529b, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            List<String> list2 = this.f27347h;
            C7234l.m30615c(list2);
            list2.add(str2 != null ? C7529b.m31947b(c7529b, str2, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null) : null);
            return this;
        }

        /* renamed from: b */
        public final C7527a mo25907b(String str, String str2) {
            C7234l.m30617e(str, "name");
            if (this.f27347h == null) {
                this.f27347h = new ArrayList();
            }
            List<String> list = this.f27347h;
            C7234l.m30615c(list);
            C7529b c7529b = C7526w.f27329b;
            list.add(C7529b.m31947b(c7529b, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List<String> list2 = this.f27347h;
            C7234l.m30615c(list2);
            list2.add(str2 != null ? C7529b.m31947b(c7529b, str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return this;
        }

        /* renamed from: c */
        public final C7526w mo25908c() {
            int m30495p;
            ArrayList arrayList;
            int m30495p2;
            String str = this.f27341b;
            if (str != null) {
                C7529b c7529b = C7526w.f27329b;
                String m31949g = C7529b.m31949g(c7529b, this.f27342c, 0, 0, false, 7, null);
                String m31949g2 = C7529b.m31949g(c7529b, this.f27343d, 0, 0, false, 7, null);
                String str2 = this.f27344e;
                if (str2 == null) {
                    throw new IllegalStateException("host == null");
                }
                int m31915d = m31915d();
                List<String> list = this.f27346g;
                m30495p = C7144m.m30495p(list, 10);
                ArrayList arrayList2 = new ArrayList(m30495p);
                for (String str3 : list) {
                    arrayList2.add(C7529b.m31949g(C7526w.f27329b, str3, 0, 0, false, 7, null));
                }
                List<String> list2 = this.f27347h;
                if (list2 != null) {
                    m30495p2 = C7144m.m30495p(list2, 10);
                    arrayList = new ArrayList(m30495p2);
                    for (String str4 : list2) {
                        arrayList.add(str4 != null ? C7529b.m31949g(C7526w.f27329b, str4, 0, 0, true, 3, null) : null);
                    }
                } else {
                    arrayList = null;
                }
                String str5 = this.f27348i;
                return new C7526w(str, m31949g, m31949g2, str2, m31915d, arrayList2, arrayList, str5 != null ? C7529b.m31949g(C7526w.f27329b, str5, 0, 0, false, 7, null) : null, toString());
            }
            throw new IllegalStateException("scheme == null");
        }

        /* renamed from: e */
        public final C7527a mo25909e(String str) {
            List<String> list;
            if (str != null) {
                C7529b c7529b = C7526w.f27329b;
                String m31947b = C7529b.m31947b(c7529b, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
                if (m31947b != null) {
                    list = c7529b.mo25930i(m31947b);
                    this.f27347h = list;
                    return this;
                }
            }
            list = null;
            this.f27347h = list;
            return this;
        }

        /* renamed from: f */
        public final List<String> mo25910f() {
            return this.f27346g;
        }

        /* renamed from: g */
        public final C7527a mo25911g(String str) {
            C7234l.m30617e(str, "host");
            String m30976e = C7312a.m30976e(C7529b.m31949g(C7526w.f27329b, str, 0, 0, false, 7, null));
            if (m30976e != null) {
                this.f27344e = m30976e;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        /* renamed from: j */
        public final C7527a mo25912j(C7526w c7526w, String str) {
            int m31012n;
            int i;
            int i2;
            String str2;
            int i3;
            String str3;
            int i4;
            boolean z;
            boolean z2;
            boolean m30325w;
            boolean m30325w2;
            C7234l.m30617e(str, "input");
            int m31022x = C7313b.m31022x(str, 0, 0, 3, null);
            int m31024z = C7313b.m31024z(str, m31022x, 0, 2, null);
            C7528a c7528a = f27340a;
            int m31945g = c7528a.m31945g(str, m31022x, m31024z);
            String str4 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            char c = 65535;
            if (m31945g != -1) {
                m30325w = C7095p.m30325w(str, "https:", m31022x, true);
                if (m30325w) {
                    this.f27341b = "https";
                    m31022x += 6;
                } else {
                    m30325w2 = C7095p.m30325w(str, "http:", m31022x, true);
                    if (!m30325w2) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String substring = str.substring(0, m31945g);
                        C7234l.m30616d(substring, str4);
                        sb.append(substring);
                        sb.append("'");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f27341b = "http";
                    m31022x += 5;
                }
            } else if (c7526w == null) {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            } else {
                this.f27341b = c7526w.mo25902r();
            }
            int m31946h = c7528a.m31946h(str, m31022x, m31024z);
            char c2 = '?';
            char c3 = '#';
            if (m31946h >= 2 || c7526w == null || (!C7234l.m30613a(c7526w.mo25902r(), this.f27341b))) {
                int i5 = m31022x + m31946h;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    m31012n = C7313b.m31012n(str, "@/\\?#", i5, m31024z);
                    char charAt = m31012n != m31024z ? str.charAt(m31012n) : (char) 65535;
                    if (charAt == c || charAt == c3 || charAt == '/' || charAt == '\\' || charAt == c2) {
                        break;
                    }
                    if (charAt != '@') {
                        str3 = str4;
                        i3 = m31024z;
                    } else {
                        if (!z3) {
                            int m31011m = C7313b.m31011m(str, ':', i5, m31012n);
                            C7529b c7529b = C7526w.f27329b;
                            i3 = m31024z;
                            String str5 = str4;
                            String m31947b = C7529b.m31947b(c7529b, str, i5, m31011m, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z4) {
                                m31947b = this.f27342c + "%40" + m31947b;
                            }
                            this.f27342c = m31947b;
                            if (m31011m != m31012n) {
                                this.f27343d = C7529b.m31947b(c7529b, str, m31011m + 1, m31012n, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z2 = true;
                            } else {
                                z2 = z3;
                            }
                            z3 = z2;
                            str3 = str5;
                            z = true;
                            i4 = m31012n;
                        } else {
                            i3 = m31024z;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f27343d);
                            sb2.append("%40");
                            str3 = str4;
                            i4 = m31012n;
                            sb2.append(C7529b.m31947b(C7526w.f27329b, str, i5, m31012n, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f27343d = sb2.toString();
                            z = z4;
                        }
                        i5 = i4 + 1;
                        z4 = z;
                    }
                    str4 = str3;
                    m31024z = i3;
                    c3 = '#';
                    c2 = '?';
                    c = 65535;
                }
                String str6 = str4;
                i = m31024z;
                C7528a c7528a2 = f27340a;
                int m31944f = c7528a2.m31944f(str, i5, m31012n);
                int i6 = m31944f + 1;
                if (i6 < m31012n) {
                    i2 = i5;
                    this.f27344e = C7312a.m30976e(C7529b.m31949g(C7526w.f27329b, str, i5, m31944f, false, 4, null));
                    int m31943e = c7528a2.m31943e(str, i6, m31012n);
                    this.f27345f = m31943e;
                    if (!(m31943e != -1)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String substring2 = str.substring(i6, m31012n);
                        C7234l.m30616d(substring2, str6);
                        sb3.append(substring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                    str2 = str6;
                } else {
                    i2 = i5;
                    str2 = str6;
                    C7529b c7529b2 = C7526w.f27329b;
                    this.f27344e = C7312a.m30976e(C7529b.m31949g(c7529b2, str, i2, m31944f, false, 4, null));
                    String str7 = this.f27341b;
                    C7234l.m30615c(str7);
                    this.f27345f = c7529b2.mo25926c(str7);
                }
                if (!(this.f27344e != null)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String substring3 = str.substring(i2, m31944f);
                    C7234l.m30616d(substring3, str2);
                    sb4.append(substring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                m31022x = m31012n;
            } else {
                this.f27342c = c7526w.mo25891g();
                this.f27343d = c7526w.mo25886c();
                this.f27344e = c7526w.mo25893i();
                this.f27345f = c7526w.mo25898n();
                this.f27346g.clear();
                this.f27346g.addAll(c7526w.mo25888e());
                if (m31022x == m31024z || str.charAt(m31022x) == '#') {
                    mo25909e(c7526w.mo25890f());
                }
                i = m31024z;
            }
            int i7 = i;
            int m31012n2 = C7313b.m31012n(str, "?#", m31022x, i7);
            m31920p(str, m31022x, m31012n2);
            if (m31012n2 < i7 && str.charAt(m31012n2) == '?') {
                int m31011m2 = C7313b.m31011m(str, '#', m31012n2, i7);
                C7529b c7529b3 = C7526w.f27329b;
                this.f27347h = c7529b3.mo25930i(C7529b.m31947b(c7529b3, str, m31012n2 + 1, m31011m2, " \"'<>#", true, false, true, false, null, 208, null));
                m31012n2 = m31011m2;
            }
            if (m31012n2 < i7 && str.charAt(m31012n2) == '#') {
                this.f27348i = C7529b.m31947b(C7526w.f27329b, str, m31012n2 + 1, i7, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        /* renamed from: k */
        public final C7527a mo25913k(String str) {
            C7234l.m30617e(str, "password");
            this.f27343d = C7529b.m31947b(C7526w.f27329b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        /* renamed from: m */
        public final C7527a mo25914m(int i) {
            boolean z = true;
            if (1 > i || 65535 < i) {
                z = false;
            }
            if (z) {
                this.f27345f = i;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i).toString());
        }

        /* renamed from: o */
        public final C7527a mo25915o() {
            String str = this.f27344e;
            String str2 = null;
            this.f27344e = str != null ? new C7082f("[\"<>^`{|}]").mo24812b(str, "") : null;
            int size = this.f27346g.size();
            for (int i = 0; i < size; i++) {
                List<String> list = this.f27346g;
                list.set(i, C7529b.m31947b(C7526w.f27329b, list.get(i), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> list2 = this.f27347h;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str3 = list2.get(i2);
                    list2.set(i2, str3 != null ? C7529b.m31947b(C7526w.f27329b, str3, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str4 = this.f27348i;
            if (str4 != null) {
                str2 = C7529b.m31947b(C7526w.f27329b, str4, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, ISchedulers.SUB_STOP, null);
            }
            this.f27348i = str2;
            return this;
        }

        /* renamed from: q */
        public final C7527a mo25916q(String str) {
            boolean m30315m;
            boolean m30315m2;
            C7234l.m30617e(str, "scheme");
            String str2 = "http";
            m30315m = C7095p.m30315m(str, str2, true);
            if (!m30315m) {
                str2 = "https";
                m30315m2 = C7095p.m30315m(str, str2, true);
                if (!m30315m2) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
            }
            this.f27341b = str2;
            return this;
        }

        /* renamed from: r */
        public final void mo25917r(String str) {
            this.f27348i = str;
        }

        /* renamed from: s */
        public final void mo25918s(String str) {
            C7234l.m30617e(str, "<set-?>");
            this.f27343d = str;
        }

        /* renamed from: t */
        public final void mo25919t(String str) {
            C7234l.m30617e(str, "<set-?>");
            this.f27342c = str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
            if ((r6.f27343d.length() > 0) != false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
            if (r1 != r3.mo25926c(r2)) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            String str;
            boolean m30332D;
            StringBuilder sb = new StringBuilder();
            String str2 = this.f27341b;
            if (str2 != null) {
                sb.append(str2);
                str = "://";
            } else {
                str = "//";
            }
            sb.append(str);
            boolean z = true;
            if (!(this.f27342c.length() > 0)) {
            }
            sb.append(this.f27342c);
            if (this.f27343d.length() <= 0) {
                z = false;
            }
            if (z) {
                sb.append(':');
                sb.append(this.f27343d);
            }
            sb.append('@');
            String str3 = this.f27344e;
            if (str3 != null) {
                C7234l.m30615c(str3);
                m30332D = C7096q.m30332D(str3, ':', false, 2, null);
                if (m30332D) {
                    sb.append('[');
                    sb.append(this.f27344e);
                    sb.append(']');
                } else {
                    sb.append(this.f27344e);
                }
            }
            if (this.f27345f != -1 || this.f27341b != null) {
                int m31915d = m31915d();
                String str4 = this.f27341b;
                if (str4 != null) {
                    C7529b c7529b = C7526w.f27329b;
                    C7234l.m30615c(str4);
                }
                sb.append(':');
                sb.append(m31915d);
            }
            C7529b c7529b2 = C7526w.f27329b;
            c7529b2.mo25929h(this.f27346g, sb);
            if (this.f27347h != null) {
                sb.append('?');
                List<String> list = this.f27347h;
                C7234l.m30615c(list);
                c7529b2.mo25931j(list, sb);
            }
            if (this.f27348i != null) {
                sb.append('#');
                sb.append(this.f27348i);
            }
            String sb2 = sb.toString();
            C7234l.m30616d(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }

        /* renamed from: u */
        public final void mo25921u(String str) {
            this.f27344e = str;
        }

        /* renamed from: v */
        public final void mo25922v(int i) {
            this.f27345f = i;
        }

        /* renamed from: w */
        public final void mo25923w(String str) {
            this.f27341b = str;
        }

        /* renamed from: x */
        public final C7527a mo25924x(String str) {
            C7234l.m30617e(str, "username");
            this.f27342c = C7529b.m31947b(C7526w.f27329b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    /* renamed from: h.w$b */
    /* loaded from: classes2.dex */
    public static final class C7529b {
        private C7529b() {
        }

        public /* synthetic */ C7529b(C7229g c7229g) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ String m31947b(C7529b c7529b, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            return c7529b.mo25925a(str, (i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? str.length() : i2, str2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? false : z4, (i3 & 128) != 0 ? null : charset);
        }

        /* renamed from: e */
        private final boolean m31948e(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && C7313b.m30981E(str.charAt(i + 1)) != -1 && C7313b.m30981E(str.charAt(i3)) != -1;
        }

        /* renamed from: g */
        public static /* synthetic */ String m31949g(C7529b c7529b, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return c7529b.mo25928f(str, i, i2, z);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
            if (m31948e(r16, r5, r18) == false) goto L39;
         */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m31950k(C7557f c7557f, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            boolean m30332D;
            int i3 = i;
            C7557f c7557f2 = null;
            while (i3 < i2) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                int codePointAt = str.codePointAt(i3);
                if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                    if (codePointAt != 43 || !z3) {
                        if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z4)) {
                            m30332D = C7096q.m30332D(str2, (char) codePointAt, false, 2, null);
                            if (!m30332D) {
                                if (codePointAt == 37) {
                                    if (z) {
                                        if (z2) {
                                        }
                                    }
                                }
                                c7557f.mo26018n0(codePointAt);
                                i3 += Character.charCount(codePointAt);
                            }
                        }
                        if (c7557f2 == null) {
                            c7557f2 = new C7557f();
                        }
                        if (charset == null || C7234l.m30613a(charset, StandardCharsets.UTF_8)) {
                            c7557f2.mo26018n0(codePointAt);
                        } else {
                            c7557f2.mo26011j0(str, i3, Character.charCount(codePointAt) + i3, charset);
                        }
                        while (!c7557f2.mo26004h()) {
                            int readByte = c7557f2.readByte() & 255;
                            c7557f.writeByte(37);
                            c7557f.writeByte(C7526w.f27328a[(readByte >> 4) & 15]);
                            c7557f.writeByte(C7526w.f27328a[readByte & 15]);
                        }
                        i3 += Character.charCount(codePointAt);
                    } else {
                        c7557f.mo26015m(z ? "+" : "%2B");
                    }
                }
                i3 += Character.charCount(codePointAt);
            }
        }

        /* renamed from: l */
        private final void m31951l(C7557f c7557f, String str, int i, int i2, boolean z) {
            int i3;
            while (i < i2) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                int codePointAt = str.codePointAt(i);
                if (codePointAt != 37 || (i3 = i + 2) >= i2) {
                    if (codePointAt == 43 && z) {
                        c7557f.writeByte(32);
                        i++;
                    }
                    c7557f.mo26018n0(codePointAt);
                    i += Character.charCount(codePointAt);
                } else {
                    int m30981E = C7313b.m30981E(str.charAt(i + 1));
                    int m30981E2 = C7313b.m30981E(str.charAt(i3));
                    if (m30981E != -1 && m30981E2 != -1) {
                        c7557f.writeByte((m30981E << 4) + m30981E2);
                        i = Character.charCount(codePointAt) + i3;
                    }
                    c7557f.mo26018n0(codePointAt);
                    i += Character.charCount(codePointAt);
                }
            }
        }

        /* renamed from: a */
        public final String mo25925a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            boolean m30332D;
            C7234l.m30617e(str, "$this$canonicalize");
            C7234l.m30617e(str2, "encodeSet");
            int i3 = i;
            while (i3 < i2) {
                int codePointAt = str.codePointAt(i3);
                if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z4)) {
                    m30332D = C7096q.m30332D(str2, (char) codePointAt, false, 2, null);
                    if (!m30332D) {
                        if (codePointAt == 37) {
                            if (z) {
                                if (z2) {
                                    if (!m31948e(str, i3, i2)) {
                                        C7557f c7557f = new C7557f();
                                        c7557f.mo26016m0(str, i, i3);
                                        m31950k(c7557f, str, i3, i2, str2, z, z2, z3, z4, charset);
                                        return c7557f.mo25984P();
                                    }
                                    if (codePointAt != 43 && z3) {
                                        C7557f c7557f2 = new C7557f();
                                        c7557f2.mo26016m0(str, i, i3);
                                        m31950k(c7557f2, str, i3, i2, str2, z, z2, z3, z4, charset);
                                        return c7557f2.mo25984P();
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
                C7557f c7557f22 = new C7557f();
                c7557f22.mo26016m0(str, i, i3);
                m31950k(c7557f22, str, i3, i2, str2, z, z2, z3, z4, charset);
                return c7557f22.mo25984P();
            }
            String substring = str.substring(i, i2);
            C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        /* renamed from: c */
        public final int mo25926c(String str) {
            C7234l.m30617e(str, "scheme");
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
        public final C7526w mo25927d(String str) {
            C7234l.m30617e(str, "$this$toHttpUrl");
            return new C7527a().mo25912j(null, str).mo25908c();
        }

        /* renamed from: f */
        public final String mo25928f(String str, int i, int i2, boolean z) {
            C7234l.m30617e(str, "$this$percentDecode");
            for (int i3 = i; i3 < i2; i3++) {
                char charAt = str.charAt(i3);
                if (charAt == '%' || (charAt == '+' && z)) {
                    C7557f c7557f = new C7557f();
                    c7557f.mo26016m0(str, i, i3);
                    m31951l(c7557f, str, i3, i2, z);
                    return c7557f.mo25984P();
                }
            }
            String substring = str.substring(i, i2);
            C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        /* renamed from: h */
        public final void mo25929h(List<String> list, StringBuilder sb) {
            C7234l.m30617e(list, "$this$toPathString");
            C7234l.m30617e(sb, "out");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append(list.get(i));
            }
        }

        /* renamed from: i */
        public final List<String> mo25930i(String str) {
            int m30343O;
            int m30343O2;
            String str2;
            C7234l.m30617e(str, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                m30343O = C7096q.m30343O(str, '&', i, false, 4, null);
                if (m30343O == -1) {
                    m30343O = str.length();
                }
                int i2 = m30343O;
                m30343O2 = C7096q.m30343O(str, '=', i, false, 4, null);
                if (m30343O2 == -1 || m30343O2 > i2) {
                    String substring = str.substring(i, i2);
                    C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    str2 = null;
                } else {
                    String substring2 = str.substring(i, m30343O2);
                    C7234l.m30616d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    str2 = str.substring(m30343O2 + 1, i2);
                    C7234l.m30616d(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(str2);
                i = i2 + 1;
            }
            return arrayList;
        }

        /* renamed from: j */
        public final void mo25931j(List<String> list, StringBuilder sb) {
            C7256c m30694h;
            C7253a m30693g;
            C7234l.m30617e(list, "$this$toQueryString");
            C7234l.m30617e(sb, "out");
            m30694h = C7260f.m30694h(0, list.size());
            m30693g = C7260f.m30693g(m30694h, 2);
            int mo25046b = m30693g.mo25046b();
            int mo25047c = m30693g.mo25047c();
            int mo25048d = m30693g.mo25048d();
            if (mo25048d >= 0) {
                if (mo25046b > mo25047c) {
                    return;
                }
            } else if (mo25046b < mo25047c) {
                return;
            }
            while (true) {
                String str = list.get(mo25046b);
                String str2 = list.get(mo25046b + 1);
                if (mo25046b > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (mo25046b != mo25047c) {
                    mo25046b += mo25048d;
                } else {
                    return;
                }
            }
        }
    }

    public C7526w(String str, String str2, String str3, String str4, int i, List<String> list, List<String> list2, String str5, String str6) {
        C7234l.m30617e(str, "scheme");
        C7234l.m30617e(str2, "username");
        C7234l.m30617e(str3, "password");
        C7234l.m30617e(str4, "host");
        C7234l.m30617e(list, "pathSegments");
        C7234l.m30617e(str6, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.f27331d = str;
        this.f27332e = str2;
        this.f27333f = str3;
        this.f27334g = str4;
        this.f27335h = i;
        this.f27336i = list;
        this.f27337j = list2;
        this.f27338k = str5;
        this.f27339l = str6;
        this.f27330c = C7234l.m30613a(str, "https");
    }

    /* renamed from: h */
    public static final C7526w m31896h(String str) {
        return f27329b.mo25927d(str);
    }

    /* renamed from: b */
    public final String mo25885b() {
        int m30343O;
        if (this.f27338k == null) {
            return null;
        }
        m30343O = C7096q.m30343O(this.f27339l, '#', 0, false, 6, null);
        String str = this.f27339l;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(m30343O + 1);
        C7234l.m30616d(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }

    /* renamed from: c */
    public final String mo25886c() {
        int m30343O;
        int m30343O2;
        if (this.f27333f.length() == 0) {
            return "";
        }
        m30343O = C7096q.m30343O(this.f27339l, ':', this.f27331d.length() + 3, false, 4, null);
        m30343O2 = C7096q.m30343O(this.f27339l, '@', 0, false, 6, null);
        String str = this.f27339l;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(m30343O + 1, m30343O2);
        C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: d */
    public final String mo25887d() {
        int m30343O;
        m30343O = C7096q.m30343O(this.f27339l, '/', this.f27331d.length() + 3, false, 4, null);
        String str = this.f27339l;
        int m31012n = C7313b.m31012n(str, "?#", m30343O, str.length());
        String str2 = this.f27339l;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(m30343O, m31012n);
        C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: e */
    public final List<String> mo25888e() {
        int m30343O;
        m30343O = C7096q.m30343O(this.f27339l, '/', this.f27331d.length() + 3, false, 4, null);
        String str = this.f27339l;
        int m31012n = C7313b.m31012n(str, "?#", m30343O, str.length());
        ArrayList arrayList = new ArrayList();
        while (m30343O < m31012n) {
            int i = m30343O + 1;
            int m31011m = C7313b.m31011m(this.f27339l, '/', i, m31012n);
            String str2 = this.f27339l;
            Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
            String substring = str2.substring(i, m31011m);
            C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(substring);
            m30343O = m31011m;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7526w) && C7234l.m30613a(((C7526w) obj).f27339l, this.f27339l);
    }

    /* renamed from: f */
    public final String mo25890f() {
        int m30343O;
        if (this.f27337j == null) {
            return null;
        }
        m30343O = C7096q.m30343O(this.f27339l, '?', 0, false, 6, null);
        int i = m30343O + 1;
        String str = this.f27339l;
        int m31011m = C7313b.m31011m(str, '#', i, str.length());
        String str2 = this.f27339l;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(i, m31011m);
        C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: g */
    public final String mo25891g() {
        if (this.f27332e.length() == 0) {
            return "";
        }
        int length = this.f27331d.length() + 3;
        String str = this.f27339l;
        int m31012n = C7313b.m31012n(str, ":@", length, str.length());
        String str2 = this.f27339l;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String substring = str2.substring(length, m31012n);
        C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public int hashCode() {
        return this.f27339l.hashCode();
    }

    /* renamed from: i */
    public final String mo25893i() {
        return this.f27334g;
    }

    /* renamed from: j */
    public final boolean mo25894j() {
        return this.f27330c;
    }

    /* renamed from: k */
    public final C7527a mo25895k() {
        C7527a c7527a = new C7527a();
        c7527a.mo25923w(this.f27331d);
        c7527a.mo25919t(mo25891g());
        c7527a.mo25918s(mo25886c());
        c7527a.mo25921u(this.f27334g);
        c7527a.mo25922v(this.f27335h != f27329b.mo25926c(this.f27331d) ? this.f27335h : -1);
        c7527a.mo25910f().clear();
        c7527a.mo25910f().addAll(mo25888e());
        c7527a.mo25909e(mo25890f());
        c7527a.mo25917r(mo25885b());
        return c7527a;
    }

    /* renamed from: l */
    public final C7527a mo25896l(String str) {
        C7234l.m30617e(str, "link");
        try {
            return new C7527a().mo25912j(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public final List<String> mo25897m() {
        return this.f27336i;
    }

    /* renamed from: n */
    public final int mo25898n() {
        return this.f27335h;
    }

    /* renamed from: o */
    public final String mo25899o() {
        if (this.f27337j == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f27329b.mo25931j(this.f27337j, sb);
        return sb.toString();
    }

    /* renamed from: p */
    public final String mo25900p() {
        C7527a mo25896l = mo25896l("/...");
        C7234l.m30615c(mo25896l);
        return mo25896l.mo25924x("").mo25913k("").mo25908c().toString();
    }

    /* renamed from: q */
    public final C7526w mo25901q(String str) {
        C7234l.m30617e(str, "link");
        C7527a mo25896l = mo25896l(str);
        if (mo25896l != null) {
            return mo25896l.mo25908c();
        }
        return null;
    }

    /* renamed from: r */
    public final String mo25902r() {
        return this.f27331d;
    }

    /* renamed from: s */
    public final URI mo25903s() {
        String c7527a = mo25895k().mo25915o().toString();
        try {
            return new URI(c7527a);
        } catch (URISyntaxException e) {
            try {
                URI create = URI.create(new C7082f("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").mo24812b(c7527a, ""));
                C7234l.m30616d(create, "try {\n        val stripp…e) // Unexpected!\n      }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: t */
    public final URL mo25904t() {
        try {
            return new URL(this.f27339l);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        return this.f27339l;
    }
}

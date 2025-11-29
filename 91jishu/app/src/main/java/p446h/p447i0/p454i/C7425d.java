package p446h.p447i0.p454i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p421f.p425s.C7163g;
import p421f.p425s.C7178t;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;
import p460i.AbstractC7570b0;
import p460i.AbstractC7588h;
import p460i.C7584f;
import p460i.C7589i;
import p460i.C7597p;

/* renamed from: h.i0.i.d */
/* loaded from: classes2.dex */
public final class C7425d {

    /* renamed from: a */
    private static final C7423c[] f29843a;

    /* renamed from: b */
    private static final Map<C7589i, Integer> f29844b;

    /* renamed from: c */
    public static final C7425d f29845c;

    /* renamed from: h.i0.i.d$a */
    /* loaded from: classes2.dex */
    public static final class C7426a {

        /* renamed from: a */
        private final List<C7423c> f29846a;

        /* renamed from: b */
        private final AbstractC7588h f29847b;

        /* renamed from: c */
        public C7423c[] f29848c;

        /* renamed from: d */
        private int f29849d;

        /* renamed from: e */
        public int f29850e;

        /* renamed from: f */
        public int f29851f;

        /* renamed from: g */
        private final int f29852g;

        /* renamed from: h */
        private int f29853h;

        public C7426a(AbstractC7570b0 abstractC7570b0, int i, int i2) {
            C7261l.m1863e(abstractC7570b0, "source");
            this.f29852g = i;
            this.f29853h = i2;
            this.f29846a = new ArrayList();
            this.f29847b = C7597p.m568d(abstractC7570b0);
            C7423c[] c7423cArr = new C7423c[8];
            this.f29848c = c7423cArr;
            this.f29849d = c7423cArr.length - 1;
        }

        public /* synthetic */ C7426a(AbstractC7570b0 abstractC7570b0, int i, int i2, int i3, C7256g c7256g) {
            this(abstractC7570b0, i, (i3 & 4) != 0 ? i : i2);
        }

        /* renamed from: a */
        private final void m1180a() {
            int i = this.f29853h;
            int i2 = this.f29851f;
            if (i < i2) {
                if (i == 0) {
                    m1179b();
                } else {
                    m1177d(i2 - i);
                }
            }
        }

        /* renamed from: b */
        private final void m1179b() {
            C7163g.m2029g(this.f29848c, null, 0, 0, 6, null);
            this.f29849d = this.f29848c.length - 1;
            this.f29850e = 0;
            this.f29851f = 0;
        }

        /* renamed from: c */
        private final int m1178c(int i) {
            return this.f29849d + 1 + i;
        }

        /* renamed from: d */
        private final int m1177d(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f29848c.length;
                while (true) {
                    length--;
                    i2 = this.f29849d;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C7423c c7423c = this.f29848c[length];
                    C7261l.m1865c(c7423c);
                    int i4 = c7423c.f29840h;
                    i -= i4;
                    this.f29851f -= i4;
                    this.f29850e--;
                    i3++;
                }
                C7423c[] c7423cArr = this.f29848c;
                System.arraycopy(c7423cArr, i2 + 1, c7423cArr, i2 + 1 + i3, this.f29850e);
                this.f29849d += i3;
            }
            return i3;
        }

        /* renamed from: f */
        private final C7589i m1175f(int i) {
            C7423c c7423c;
            if (!m1173h(i)) {
                int m1178c = m1178c(i - C7425d.f29845c.m1182c().length);
                if (m1178c >= 0) {
                    C7423c[] c7423cArr = this.f29848c;
                    if (m1178c < c7423cArr.length) {
                        c7423c = c7423cArr[m1178c];
                        C7261l.m1865c(c7423c);
                    }
                }
                throw new IOException("Header index too large " + (i + 1));
            }
            c7423c = C7425d.f29845c.m1182c()[i];
            return c7423c.f29841i;
        }

        /* renamed from: g */
        private final void m1174g(int i, C7423c c7423c) {
            this.f29846a.add(c7423c);
            int i2 = c7423c.f29840h;
            if (i != -1) {
                C7423c c7423c2 = this.f29848c[m1178c(i)];
                C7261l.m1865c(c7423c2);
                i2 -= c7423c2.f29840h;
            }
            int i3 = this.f29853h;
            if (i2 > i3) {
                m1179b();
                return;
            }
            int m1177d = m1177d((this.f29851f + i2) - i3);
            if (i == -1) {
                int i4 = this.f29850e + 1;
                C7423c[] c7423cArr = this.f29848c;
                if (i4 > c7423cArr.length) {
                    C7423c[] c7423cArr2 = new C7423c[c7423cArr.length * 2];
                    System.arraycopy(c7423cArr, 0, c7423cArr2, c7423cArr.length, c7423cArr.length);
                    this.f29849d = this.f29848c.length - 1;
                    this.f29848c = c7423cArr2;
                }
                int i5 = this.f29849d;
                this.f29849d = i5 - 1;
                this.f29848c[i5] = c7423c;
                this.f29850e++;
            } else {
                this.f29848c[i + m1178c(i) + m1177d] = c7423c;
            }
            this.f29851f += i2;
        }

        /* renamed from: h */
        private final boolean m1173h(int i) {
            return i >= 0 && i <= C7425d.f29845c.m1182c().length - 1;
        }

        /* renamed from: i */
        private final int m1172i() {
            return C7340b.m1514b(this.f29847b.readByte(), 255);
        }

        /* renamed from: l */
        private final void m1169l(int i) {
            if (m1173h(i)) {
                this.f29846a.add(C7425d.f29845c.m1182c()[i]);
                return;
            }
            int m1178c = m1178c(i - C7425d.f29845c.m1182c().length);
            if (m1178c >= 0) {
                C7423c[] c7423cArr = this.f29848c;
                if (m1178c < c7423cArr.length) {
                    List<C7423c> list = this.f29846a;
                    C7423c c7423c = c7423cArr[m1178c];
                    C7261l.m1865c(c7423c);
                    list.add(c7423c);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: n */
        private final void m1167n(int i) {
            m1174g(-1, new C7423c(m1175f(i), m1171j()));
        }

        /* renamed from: o */
        private final void m1166o() {
            m1174g(-1, new C7423c(C7425d.f29845c.m1184a(m1171j()), m1171j()));
        }

        /* renamed from: p */
        private final void m1165p(int i) {
            this.f29846a.add(new C7423c(m1175f(i), m1171j()));
        }

        /* renamed from: q */
        private final void m1164q() {
            this.f29846a.add(new C7423c(C7425d.f29845c.m1184a(m1171j()), m1171j()));
        }

        /* renamed from: e */
        public final List<C7423c> m1176e() {
            List<C7423c> m1958J;
            m1958J = C7178t.m1958J(this.f29846a);
            this.f29846a.clear();
            return m1958J;
        }

        /* renamed from: j */
        public final C7589i m1171j() {
            int m1172i = m1172i();
            boolean z = (m1172i & 128) == 128;
            long m1168m = m1168m(m1172i, 127);
            if (z) {
                C7584f c7584f = new C7584f();
                C7461k.f30037d.m979b(this.f29847b, m1168m, c7584f);
                return c7584f.mo515r();
            }
            return this.f29847b.mo526a(m1168m);
        }

        /* renamed from: k */
        public final void m1170k() {
            while (!this.f29847b.mo520h()) {
                int m1514b = C7340b.m1514b(this.f29847b.readByte(), 255);
                if (m1514b == 128) {
                    throw new IOException("index == 0");
                }
                if ((m1514b & 128) == 128) {
                    m1169l(m1168m(m1514b, 127) - 1);
                } else if (m1514b == 64) {
                    m1166o();
                } else if ((m1514b & 64) == 64) {
                    m1167n(m1168m(m1514b, 63) - 1);
                } else if ((m1514b & 32) == 32) {
                    int m1168m = m1168m(m1514b, 31);
                    this.f29853h = m1168m;
                    if (m1168m < 0 || m1168m > this.f29852g) {
                        throw new IOException("Invalid dynamic table size update " + this.f29853h);
                    }
                    m1180a();
                } else if (m1514b == 16 || m1514b == 0) {
                    m1164q();
                } else {
                    m1165p(m1168m(m1514b, 15) - 1);
                }
            }
        }

        /* renamed from: m */
        public final int m1168m(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int m1172i = m1172i();
                if ((m1172i & 128) == 0) {
                    return i2 + (m1172i << i4);
                }
                i2 += (m1172i & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* renamed from: h.i0.i.d$b */
    /* loaded from: classes2.dex */
    public static final class C7427b {

        /* renamed from: a */
        private int f29854a;

        /* renamed from: b */
        private boolean f29855b;

        /* renamed from: c */
        public int f29856c;

        /* renamed from: d */
        public C7423c[] f29857d;

        /* renamed from: e */
        private int f29858e;

        /* renamed from: f */
        public int f29859f;

        /* renamed from: g */
        public int f29860g;

        /* renamed from: h */
        public int f29861h;

        /* renamed from: i */
        private final boolean f29862i;

        /* renamed from: j */
        private final C7584f f29863j;

        public C7427b(int i, boolean z, C7584f c7584f) {
            C7261l.m1863e(c7584f, "out");
            this.f29861h = i;
            this.f29862i = z;
            this.f29863j = c7584f;
            this.f29854a = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f29856c = i;
            C7423c[] c7423cArr = new C7423c[8];
            this.f29857d = c7423cArr;
            this.f29858e = c7423cArr.length - 1;
        }

        public /* synthetic */ C7427b(int i, boolean z, C7584f c7584f, int i2, C7256g c7256g) {
            this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, c7584f);
        }

        /* renamed from: a */
        private final void m1163a() {
            int i = this.f29856c;
            int i2 = this.f29860g;
            if (i < i2) {
                if (i == 0) {
                    m1162b();
                } else {
                    m1161c(i2 - i);
                }
            }
        }

        /* renamed from: b */
        private final void m1162b() {
            C7163g.m2029g(this.f29857d, null, 0, 0, 6, null);
            this.f29858e = this.f29857d.length - 1;
            this.f29859f = 0;
            this.f29860g = 0;
        }

        /* renamed from: c */
        private final int m1161c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f29857d.length;
                while (true) {
                    length--;
                    i2 = this.f29858e;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C7423c c7423c = this.f29857d[length];
                    C7261l.m1865c(c7423c);
                    i -= c7423c.f29840h;
                    int i4 = this.f29860g;
                    C7423c c7423c2 = this.f29857d[length];
                    C7261l.m1865c(c7423c2);
                    this.f29860g = i4 - c7423c2.f29840h;
                    this.f29859f--;
                    i3++;
                }
                C7423c[] c7423cArr = this.f29857d;
                System.arraycopy(c7423cArr, i2 + 1, c7423cArr, i2 + 1 + i3, this.f29859f);
                C7423c[] c7423cArr2 = this.f29857d;
                int i5 = this.f29858e;
                Arrays.fill(c7423cArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.f29858e += i3;
            }
            return i3;
        }

        /* renamed from: d */
        private final void m1160d(C7423c c7423c) {
            int i = c7423c.f29840h;
            int i2 = this.f29856c;
            if (i > i2) {
                m1162b();
                return;
            }
            m1161c((this.f29860g + i) - i2);
            int i3 = this.f29859f + 1;
            C7423c[] c7423cArr = this.f29857d;
            if (i3 > c7423cArr.length) {
                C7423c[] c7423cArr2 = new C7423c[c7423cArr.length * 2];
                System.arraycopy(c7423cArr, 0, c7423cArr2, c7423cArr.length, c7423cArr.length);
                this.f29858e = this.f29857d.length - 1;
                this.f29857d = c7423cArr2;
            }
            int i4 = this.f29858e;
            this.f29858e = i4 - 1;
            this.f29857d[i4] = c7423c;
            this.f29859f++;
            this.f29860g += i;
        }

        /* renamed from: e */
        public final void m1159e(int i) {
            this.f29861h = i;
            int min = Math.min(i, 16384);
            int i2 = this.f29856c;
            if (i2 == min) {
                return;
            }
            if (min < i2) {
                this.f29854a = Math.min(this.f29854a, min);
            }
            this.f29855b = true;
            this.f29856c = min;
            m1163a();
        }

        /* renamed from: f */
        public final void m1158f(C7589i c7589i) {
            int m597s;
            int i;
            C7261l.m1863e(c7589i, "data");
            if (this.f29862i) {
                C7461k c7461k = C7461k.f30037d;
                if (c7461k.m977d(c7589i) < c7589i.m597s()) {
                    C7584f c7584f = new C7584f();
                    c7461k.m978c(c7589i, c7584f);
                    c7589i = c7584f.mo515r();
                    m597s = c7589i.m597s();
                    i = 128;
                    m1156h(m597s, 127, i);
                    this.f29863j.mo531u(c7589i);
                }
            }
            m597s = c7589i.m597s();
            i = 0;
            m1156h(m597s, 127, i);
            this.f29863j.mo531u(c7589i);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m1157g(List<C7423c> list) {
            int i;
            int i2;
            C7261l.m1863e(list, "headerBlock");
            if (this.f29855b) {
                int i3 = this.f29854a;
                if (i3 < this.f29856c) {
                    m1156h(i3, 31, 32);
                }
                this.f29855b = false;
                this.f29854a = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                m1156h(this.f29856c, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C7423c c7423c = list.get(i4);
                C7589i mo490u = c7423c.f29841i.mo490u();
                C7589i c7589i = c7423c.f29842j;
                C7425d c7425d = C7425d.f29845c;
                Integer num = c7425d.m1183b().get(mo490u);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (2 <= i2 && 7 >= i2) {
                        if (C7261l.m1867a(c7425d.m1182c()[i2 - 1].f29842j, c7589i)) {
                            i = i2;
                        } else if (C7261l.m1867a(c7425d.m1182c()[i2].f29842j, c7589i)) {
                            i2++;
                            i = i2;
                        }
                        if (i2 == -1) {
                            int i5 = this.f29858e + 1;
                            int length = this.f29857d.length;
                            while (true) {
                                if (i5 >= length) {
                                    break;
                                }
                                C7423c c7423c2 = this.f29857d[i5];
                                C7261l.m1865c(c7423c2);
                                if (C7261l.m1867a(c7423c2.f29841i, mo490u)) {
                                    C7423c c7423c3 = this.f29857d[i5];
                                    C7261l.m1865c(c7423c3);
                                    if (C7261l.m1867a(c7423c3.f29842j, c7589i)) {
                                        i2 = C7425d.f29845c.m1182c().length + (i5 - this.f29858e);
                                        break;
                                    } else if (i == -1) {
                                        i = (i5 - this.f29858e) + C7425d.f29845c.m1182c().length;
                                    }
                                }
                                i5++;
                            }
                        }
                        if (i2 == -1) {
                            m1156h(i2, 127, 128);
                        } else {
                            if (i == -1) {
                                this.f29863j.writeByte(64);
                                m1158f(mo490u);
                            } else if (!mo490u.m596t(C7423c.f29833a) || !(!C7261l.m1867a(C7423c.f29838f, mo490u))) {
                                m1156h(i, 63, 64);
                            } else {
                                m1156h(i, 15, 0);
                                m1158f(c7589i);
                            }
                            m1158f(c7589i);
                            m1160d(c7423c);
                        }
                    }
                    i = i2;
                } else {
                    i = -1;
                }
                i2 = -1;
                if (i2 == -1) {
                }
                if (i2 == -1) {
                }
            }
        }

        /* renamed from: h */
        public final void m1156h(int i, int i2, int i3) {
            int i4;
            C7584f c7584f;
            if (i < i2) {
                c7584f = this.f29863j;
                i4 = i | i3;
            } else {
                this.f29863j.writeByte(i3 | i2);
                i4 = i - i2;
                while (i4 >= 128) {
                    this.f29863j.writeByte(128 | (i4 & 127));
                    i4 >>>= 7;
                }
                c7584f = this.f29863j;
            }
            c7584f.writeByte(i4);
        }
    }

    static {
        C7425d c7425d = new C7425d();
        f29845c = c7425d;
        C7589i c7589i = C7423c.f29835c;
        C7589i c7589i2 = C7423c.f29836d;
        C7589i c7589i3 = C7423c.f29837e;
        C7589i c7589i4 = C7423c.f29834b;
        f29843a = new C7423c[]{new C7423c(C7423c.f29838f, ""), new C7423c(c7589i, "GET"), new C7423c(c7589i, "POST"), new C7423c(c7589i2, "/"), new C7423c(c7589i2, "/index.html"), new C7423c(c7589i3, "http"), new C7423c(c7589i3, "https"), new C7423c(c7589i4, "200"), new C7423c(c7589i4, "204"), new C7423c(c7589i4, "206"), new C7423c(c7589i4, "304"), new C7423c(c7589i4, "400"), new C7423c(c7589i4, "404"), new C7423c(c7589i4, "500"), new C7423c("accept-charset", ""), new C7423c("accept-encoding", "gzip, deflate"), new C7423c("accept-language", ""), new C7423c("accept-ranges", ""), new C7423c("accept", ""), new C7423c("access-control-allow-origin", ""), new C7423c("age", ""), new C7423c("allow", ""), new C7423c("authorization", ""), new C7423c("cache-control", ""), new C7423c("content-disposition", ""), new C7423c("content-encoding", ""), new C7423c("content-language", ""), new C7423c("content-length", ""), new C7423c("content-location", ""), new C7423c("content-range", ""), new C7423c("content-type", ""), new C7423c("cookie", ""), new C7423c("date", ""), new C7423c("etag", ""), new C7423c("expect", ""), new C7423c("expires", ""), new C7423c("from", ""), new C7423c("host", ""), new C7423c("if-match", ""), new C7423c("if-modified-since", ""), new C7423c("if-none-match", ""), new C7423c("if-range", ""), new C7423c("if-unmodified-since", ""), new C7423c("last-modified", ""), new C7423c("link", ""), new C7423c("location", ""), new C7423c("max-forwards", ""), new C7423c("proxy-authenticate", ""), new C7423c("proxy-authorization", ""), new C7423c("range", ""), new C7423c("referer", ""), new C7423c("refresh", ""), new C7423c("retry-after", ""), new C7423c("server", ""), new C7423c("set-cookie", ""), new C7423c("strict-transport-security", ""), new C7423c("transfer-encoding", ""), new C7423c("user-agent", ""), new C7423c("vary", ""), new C7423c("via", ""), new C7423c("www-authenticate", "")};
        f29844b = c7425d.m1181d();
    }

    private C7425d() {
    }

    /* renamed from: d */
    private final Map<C7589i, Integer> m1181d() {
        C7423c[] c7423cArr = f29843a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c7423cArr.length);
        int length = c7423cArr.length;
        for (int i = 0; i < length; i++) {
            C7423c[] c7423cArr2 = f29843a;
            if (!linkedHashMap.containsKey(c7423cArr2[i].f29841i)) {
                linkedHashMap.put(c7423cArr2[i].f29841i, Integer.valueOf(i));
            }
        }
        Map<C7589i, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C7261l.m1864d(unmodifiableMap, "Collections.unmodifiableMap(result)");
        return unmodifiableMap;
    }

    /* renamed from: a */
    public final C7589i m1184a(C7589i c7589i) {
        C7261l.m1863e(c7589i, "name");
        int m597s = c7589i.m597s();
        for (int i = 0; i < m597s; i++) {
            byte b = (byte) 65;
            byte b2 = (byte) 90;
            byte m606d = c7589i.m606d(i);
            if (b <= m606d && b2 >= m606d) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + c7589i.m595v());
            }
        }
        return c7589i;
    }

    /* renamed from: b */
    public final Map<C7589i, Integer> m1183b() {
        return f29844b;
    }

    /* renamed from: c */
    public final C7423c[] m1182c() {
        return f29843a;
    }
}

package p451h.p452k0.p459i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p426f.p430s.C7505g;
import p426f.p430s.C7520t;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;
import p466i.AbstractC7936c0;
import p466i.AbstractC7954h;
import p466i.C7949f;
import p466i.C7955i;
import p466i.C7964q;

/* renamed from: h.k0.i.d */
/* loaded from: classes2.dex */
public final class C7773d {

    /* renamed from: a */
    private static final C7771c[] f30606a;

    /* renamed from: b */
    private static final Map<C7955i, Integer> f30607b;

    /* renamed from: c */
    public static final C7773d f30608c;

    /* renamed from: h.k0.i.d$a */
    /* loaded from: classes2.dex */
    public static final class C7774a {

        /* renamed from: a */
        private final List<C7771c> f30609a;

        /* renamed from: b */
        private final AbstractC7954h f30610b;

        /* renamed from: c */
        public C7771c[] f30611c;

        /* renamed from: d */
        private int f30612d;

        /* renamed from: e */
        public int f30613e;

        /* renamed from: f */
        public int f30614f;

        /* renamed from: g */
        private final int f30615g;

        /* renamed from: h */
        private int f30616h;

        public C7774a(AbstractC7936c0 abstractC7936c0, int i, int i2) {
            C7603l.m1980e(abstractC7936c0, "source");
            this.f30615g = i;
            this.f30616h = i2;
            this.f30609a = new ArrayList();
            this.f30610b = C7964q.m603d(abstractC7936c0);
            C7771c[] c7771cArr = new C7771c[8];
            this.f30611c = c7771cArr;
            this.f30612d = c7771cArr.length - 1;
        }

        public /* synthetic */ C7774a(AbstractC7936c0 abstractC7936c0, int i, int i2, int i3, C7598g c7598g) {
            this(abstractC7936c0, i, (i3 & 4) != 0 ? i : i2);
        }

        /* renamed from: a */
        private final void m1279a() {
            int i = this.f30616h;
            int i2 = this.f30614f;
            if (i < i2) {
                if (i == 0) {
                    m1278b();
                } else {
                    m1276d(i2 - i);
                }
            }
        }

        /* renamed from: b */
        private final void m1278b() {
            C7505g.m2153g(this.f30611c, null, 0, 0, 6, null);
            this.f30612d = this.f30611c.length - 1;
            this.f30613e = 0;
            this.f30614f = 0;
        }

        /* renamed from: c */
        private final int m1277c(int i) {
            return this.f30612d + 1 + i;
        }

        /* renamed from: d */
        private final int m1276d(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f30611c.length;
                while (true) {
                    length--;
                    i2 = this.f30612d;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C7771c c7771c = this.f30611c[length];
                    C7603l.m1982c(c7771c);
                    int i4 = c7771c.f30603h;
                    i -= i4;
                    this.f30614f -= i4;
                    this.f30613e--;
                    i3++;
                }
                C7771c[] c7771cArr = this.f30611c;
                System.arraycopy(c7771cArr, i2 + 1, c7771cArr, i2 + 1 + i3, this.f30613e);
                this.f30612d += i3;
            }
            return i3;
        }

        /* renamed from: f */
        private final C7955i m1274f(int i) {
            C7771c c7771c;
            if (!m1272h(i)) {
                int m1277c = m1277c(i - C7773d.f30608c.m1281c().length);
                if (m1277c >= 0) {
                    C7771c[] c7771cArr = this.f30611c;
                    if (m1277c < c7771cArr.length) {
                        c7771c = c7771cArr[m1277c];
                        C7603l.m1982c(c7771c);
                    }
                }
                throw new IOException("Header index too large " + (i + 1));
            }
            c7771c = C7773d.f30608c.m1281c()[i];
            return c7771c.f30604i;
        }

        /* renamed from: g */
        private final void m1273g(int i, C7771c c7771c) {
            this.f30609a.add(c7771c);
            int i2 = c7771c.f30603h;
            if (i != -1) {
                C7771c c7771c2 = this.f30611c[m1277c(i)];
                C7603l.m1982c(c7771c2);
                i2 -= c7771c2.f30603h;
            }
            int i3 = this.f30616h;
            if (i2 > i3) {
                m1278b();
                return;
            }
            int m1276d = m1276d((this.f30614f + i2) - i3);
            if (i == -1) {
                int i4 = this.f30613e + 1;
                C7771c[] c7771cArr = this.f30611c;
                if (i4 > c7771cArr.length) {
                    C7771c[] c7771cArr2 = new C7771c[c7771cArr.length * 2];
                    System.arraycopy(c7771cArr, 0, c7771cArr2, c7771cArr.length, c7771cArr.length);
                    this.f30612d = this.f30611c.length - 1;
                    this.f30611c = c7771cArr2;
                }
                int i5 = this.f30612d;
                this.f30612d = i5 - 1;
                this.f30611c[i5] = c7771c;
                this.f30613e++;
            } else {
                this.f30611c[i + m1277c(i) + m1276d] = c7771c;
            }
            this.f30614f += i2;
        }

        /* renamed from: h */
        private final boolean m1272h(int i) {
            return i >= 0 && i <= C7773d.f30608c.m1281c().length - 1;
        }

        /* renamed from: i */
        private final int m1271i() {
            return C7687b.m1616b(this.f30610b.readByte(), 255);
        }

        /* renamed from: l */
        private final void m1268l(int i) {
            if (m1272h(i)) {
                this.f30609a.add(C7773d.f30608c.m1281c()[i]);
                return;
            }
            int m1277c = m1277c(i - C7773d.f30608c.m1281c().length);
            if (m1277c >= 0) {
                C7771c[] c7771cArr = this.f30611c;
                if (m1277c < c7771cArr.length) {
                    List<C7771c> list = this.f30609a;
                    C7771c c7771c = c7771cArr[m1277c];
                    C7603l.m1982c(c7771c);
                    list.add(c7771c);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: n */
        private final void m1266n(int i) {
            m1273g(-1, new C7771c(m1274f(i), m1270j()));
        }

        /* renamed from: o */
        private final void m1265o() {
            m1273g(-1, new C7771c(C7773d.f30608c.m1283a(m1270j()), m1270j()));
        }

        /* renamed from: p */
        private final void m1264p(int i) {
            this.f30609a.add(new C7771c(m1274f(i), m1270j()));
        }

        /* renamed from: q */
        private final void m1263q() {
            this.f30609a.add(new C7771c(C7773d.f30608c.m1283a(m1270j()), m1270j()));
        }

        /* renamed from: e */
        public final List<C7771c> m1275e() {
            List<C7771c> m2073M;
            m2073M = C7520t.m2073M(this.f30609a);
            this.f30609a.clear();
            return m2073M;
        }

        /* renamed from: j */
        public final C7955i m1270j() {
            int m1271i = m1271i();
            boolean z = (m1271i & 128) == 128;
            long m1267m = m1267m(m1271i, 127);
            if (z) {
                C7949f c7949f = new C7949f();
                C7809k.f30800d.m1079b(this.f30610b, m1267m, c7949f);
                return c7949f.mo544t();
            }
            return this.f30610b.mo556a(m1267m);
        }

        /* renamed from: k */
        public final void m1269k() {
            while (!this.f30610b.mo550i()) {
                int m1616b = C7687b.m1616b(this.f30610b.readByte(), 255);
                if (m1616b == 128) {
                    throw new IOException("index == 0");
                }
                if ((m1616b & 128) == 128) {
                    m1268l(m1267m(m1616b, 127) - 1);
                } else if (m1616b == 64) {
                    m1265o();
                } else if ((m1616b & 64) == 64) {
                    m1266n(m1267m(m1616b, 63) - 1);
                } else if ((m1616b & 32) == 32) {
                    int m1267m = m1267m(m1616b, 31);
                    this.f30616h = m1267m;
                    if (m1267m < 0 || m1267m > this.f30615g) {
                        throw new IOException("Invalid dynamic table size update " + this.f30616h);
                    }
                    m1279a();
                } else if (m1616b == 16 || m1616b == 0) {
                    m1263q();
                } else {
                    m1264p(m1267m(m1616b, 15) - 1);
                }
            }
        }

        /* renamed from: m */
        public final int m1267m(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int m1271i = m1271i();
                if ((m1271i & 128) == 0) {
                    return i2 + (m1271i << i4);
                }
                i2 += (m1271i & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* renamed from: h.k0.i.d$b */
    /* loaded from: classes2.dex */
    public static final class C7775b {

        /* renamed from: a */
        private int f30617a;

        /* renamed from: b */
        private boolean f30618b;

        /* renamed from: c */
        public int f30619c;

        /* renamed from: d */
        public C7771c[] f30620d;

        /* renamed from: e */
        private int f30621e;

        /* renamed from: f */
        public int f30622f;

        /* renamed from: g */
        public int f30623g;

        /* renamed from: h */
        public int f30624h;

        /* renamed from: i */
        private final boolean f30625i;

        /* renamed from: j */
        private final C7949f f30626j;

        public C7775b(int i, boolean z, C7949f c7949f) {
            C7603l.m1980e(c7949f, "out");
            this.f30624h = i;
            this.f30625i = z;
            this.f30626j = c7949f;
            this.f30617a = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f30619c = i;
            C7771c[] c7771cArr = new C7771c[8];
            this.f30620d = c7771cArr;
            this.f30621e = c7771cArr.length - 1;
        }

        public /* synthetic */ C7775b(int i, boolean z, C7949f c7949f, int i2, C7598g c7598g) {
            this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, c7949f);
        }

        /* renamed from: a */
        private final void m1262a() {
            int i = this.f30619c;
            int i2 = this.f30623g;
            if (i < i2) {
                if (i == 0) {
                    m1261b();
                } else {
                    m1260c(i2 - i);
                }
            }
        }

        /* renamed from: b */
        private final void m1261b() {
            C7505g.m2153g(this.f30620d, null, 0, 0, 6, null);
            this.f30621e = this.f30620d.length - 1;
            this.f30622f = 0;
            this.f30623g = 0;
        }

        /* renamed from: c */
        private final int m1260c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f30620d.length;
                while (true) {
                    length--;
                    i2 = this.f30621e;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C7771c c7771c = this.f30620d[length];
                    C7603l.m1982c(c7771c);
                    i -= c7771c.f30603h;
                    int i4 = this.f30623g;
                    C7771c c7771c2 = this.f30620d[length];
                    C7603l.m1982c(c7771c2);
                    this.f30623g = i4 - c7771c2.f30603h;
                    this.f30622f--;
                    i3++;
                }
                C7771c[] c7771cArr = this.f30620d;
                System.arraycopy(c7771cArr, i2 + 1, c7771cArr, i2 + 1 + i3, this.f30622f);
                C7771c[] c7771cArr2 = this.f30620d;
                int i5 = this.f30621e;
                Arrays.fill(c7771cArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.f30621e += i3;
            }
            return i3;
        }

        /* renamed from: d */
        private final void m1259d(C7771c c7771c) {
            int i = c7771c.f30603h;
            int i2 = this.f30619c;
            if (i > i2) {
                m1261b();
                return;
            }
            m1260c((this.f30623g + i) - i2);
            int i3 = this.f30622f + 1;
            C7771c[] c7771cArr = this.f30620d;
            if (i3 > c7771cArr.length) {
                C7771c[] c7771cArr2 = new C7771c[c7771cArr.length * 2];
                System.arraycopy(c7771cArr, 0, c7771cArr2, c7771cArr.length, c7771cArr.length);
                this.f30621e = this.f30620d.length - 1;
                this.f30620d = c7771cArr2;
            }
            int i4 = this.f30621e;
            this.f30621e = i4 - 1;
            this.f30620d[i4] = c7771c;
            this.f30622f++;
            this.f30623g += i;
        }

        /* renamed from: e */
        public final void m1258e(int i) {
            this.f30624h = i;
            int min = Math.min(i, 16384);
            int i2 = this.f30619c;
            if (i2 == min) {
                return;
            }
            if (min < i2) {
                this.f30617a = Math.min(this.f30617a, min);
            }
            this.f30618b = true;
            this.f30619c = min;
            m1262a();
        }

        /* renamed from: f */
        public final void m1257f(C7955i c7955i) {
            int m635s;
            int i;
            C7603l.m1980e(c7955i, "data");
            if (this.f30625i) {
                C7809k c7809k = C7809k.f30800d;
                if (c7809k.m1077d(c7955i) < c7955i.m635s()) {
                    C7949f c7949f = new C7949f();
                    c7809k.m1078c(c7955i, c7949f);
                    c7955i = c7949f.mo544t();
                    m635s = c7955i.m635s();
                    i = 128;
                    m1255h(m635s, 127, i);
                    this.f30626j.mo563w(c7955i);
                }
            }
            m635s = c7955i.m635s();
            i = 0;
            m1255h(m635s, 127, i);
            this.f30626j.mo563w(c7955i);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m1256g(List<C7771c> list) {
            int i;
            int i2;
            C7603l.m1980e(list, "headerBlock");
            if (this.f30618b) {
                int i3 = this.f30617a;
                if (i3 < this.f30619c) {
                    m1255h(i3, 31, 32);
                }
                this.f30618b = false;
                this.f30617a = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                m1255h(this.f30619c, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C7771c c7771c = list.get(i4);
                C7955i mo520u = c7771c.f30604i.mo520u();
                C7955i c7955i = c7771c.f30605j;
                C7773d c7773d = C7773d.f30608c;
                Integer num = c7773d.m1282b().get(mo520u);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (2 <= i2 && 7 >= i2) {
                        if (C7603l.m1984a(c7773d.m1281c()[i2 - 1].f30605j, c7955i)) {
                            i = i2;
                        } else if (C7603l.m1984a(c7773d.m1281c()[i2].f30605j, c7955i)) {
                            i2++;
                            i = i2;
                        }
                        if (i2 == -1) {
                            int i5 = this.f30621e + 1;
                            int length = this.f30620d.length;
                            while (true) {
                                if (i5 >= length) {
                                    break;
                                }
                                C7771c c7771c2 = this.f30620d[i5];
                                C7603l.m1982c(c7771c2);
                                if (C7603l.m1984a(c7771c2.f30604i, mo520u)) {
                                    C7771c c7771c3 = this.f30620d[i5];
                                    C7603l.m1982c(c7771c3);
                                    if (C7603l.m1984a(c7771c3.f30605j, c7955i)) {
                                        i2 = C7773d.f30608c.m1281c().length + (i5 - this.f30621e);
                                        break;
                                    } else if (i == -1) {
                                        i = (i5 - this.f30621e) + C7773d.f30608c.m1281c().length;
                                    }
                                }
                                i5++;
                            }
                        }
                        if (i2 == -1) {
                            m1255h(i2, 127, 128);
                        } else {
                            if (i == -1) {
                                this.f30626j.writeByte(64);
                                m1257f(mo520u);
                            } else if (!mo520u.m634t(C7771c.f30596a) || !(!C7603l.m1984a(C7771c.f30601f, mo520u))) {
                                m1255h(i, 63, 64);
                            } else {
                                m1255h(i, 15, 0);
                                m1257f(c7955i);
                            }
                            m1257f(c7955i);
                            m1259d(c7771c);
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
        public final void m1255h(int i, int i2, int i3) {
            int i4;
            C7949f c7949f;
            if (i < i2) {
                c7949f = this.f30626j;
                i4 = i | i3;
            } else {
                this.f30626j.writeByte(i3 | i2);
                i4 = i - i2;
                while (i4 >= 128) {
                    this.f30626j.writeByte(128 | (i4 & 127));
                    i4 >>>= 7;
                }
                c7949f = this.f30626j;
            }
            c7949f.writeByte(i4);
        }
    }

    static {
        C7773d c7773d = new C7773d();
        f30608c = c7773d;
        C7955i c7955i = C7771c.f30598c;
        C7955i c7955i2 = C7771c.f30599d;
        C7955i c7955i3 = C7771c.f30600e;
        C7955i c7955i4 = C7771c.f30597b;
        f30606a = new C7771c[]{new C7771c(C7771c.f30601f, ""), new C7771c(c7955i, "GET"), new C7771c(c7955i, "POST"), new C7771c(c7955i2, "/"), new C7771c(c7955i2, "/index.html"), new C7771c(c7955i3, "http"), new C7771c(c7955i3, "https"), new C7771c(c7955i4, "200"), new C7771c(c7955i4, "204"), new C7771c(c7955i4, "206"), new C7771c(c7955i4, "304"), new C7771c(c7955i4, "400"), new C7771c(c7955i4, "404"), new C7771c(c7955i4, "500"), new C7771c("accept-charset", ""), new C7771c("accept-encoding", "gzip, deflate"), new C7771c("accept-language", ""), new C7771c("accept-ranges", ""), new C7771c("accept", ""), new C7771c("access-control-allow-origin", ""), new C7771c("age", ""), new C7771c("allow", ""), new C7771c("authorization", ""), new C7771c("cache-control", ""), new C7771c("content-disposition", ""), new C7771c("content-encoding", ""), new C7771c("content-language", ""), new C7771c("content-length", ""), new C7771c("content-location", ""), new C7771c("content-range", ""), new C7771c("content-type", ""), new C7771c("cookie", ""), new C7771c("date", ""), new C7771c("etag", ""), new C7771c("expect", ""), new C7771c("expires", ""), new C7771c("from", ""), new C7771c("host", ""), new C7771c("if-match", ""), new C7771c("if-modified-since", ""), new C7771c("if-none-match", ""), new C7771c("if-range", ""), new C7771c("if-unmodified-since", ""), new C7771c("last-modified", ""), new C7771c("link", ""), new C7771c("location", ""), new C7771c("max-forwards", ""), new C7771c("proxy-authenticate", ""), new C7771c("proxy-authorization", ""), new C7771c("range", ""), new C7771c("referer", ""), new C7771c("refresh", ""), new C7771c("retry-after", ""), new C7771c("server", ""), new C7771c("set-cookie", ""), new C7771c("strict-transport-security", ""), new C7771c("transfer-encoding", ""), new C7771c("user-agent", ""), new C7771c("vary", ""), new C7771c("via", ""), new C7771c("www-authenticate", "")};
        f30607b = c7773d.m1280d();
    }

    private C7773d() {
    }

    /* renamed from: d */
    private final Map<C7955i, Integer> m1280d() {
        C7771c[] c7771cArr = f30606a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c7771cArr.length);
        int length = c7771cArr.length;
        for (int i = 0; i < length; i++) {
            C7771c[] c7771cArr2 = f30606a;
            if (!linkedHashMap.containsKey(c7771cArr2[i].f30604i)) {
                linkedHashMap.put(c7771cArr2[i].f30604i, Integer.valueOf(i));
            }
        }
        Map<C7955i, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C7603l.m1981d(unmodifiableMap, "Collections.unmodifiableMap(result)");
        return unmodifiableMap;
    }

    /* renamed from: a */
    public final C7955i m1283a(C7955i c7955i) {
        C7603l.m1980e(c7955i, "name");
        int m635s = c7955i.m635s();
        for (int i = 0; i < m635s; i++) {
            byte b = (byte) 65;
            byte b2 = (byte) 90;
            byte m644d = c7955i.m644d(i);
            if (b <= m644d && b2 >= m644d) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + c7955i.m633v());
            }
        }
        return c7955i;
    }

    /* renamed from: b */
    public final Map<C7955i, Integer> m1282b() {
        return f30607b;
    }

    /* renamed from: c */
    public final C7771c[] m1281c() {
        return f30606a;
    }
}

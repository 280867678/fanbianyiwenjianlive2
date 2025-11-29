package p063c.p120j.p121a.p122a.p131i2.p138k0;

import android.util.Pair;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.video.C4685j;
import com.google.android.exoplayer2.video.C4688l;
import com.google.android.exoplayer2.video.C4694o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1717e0;
import p063c.p120j.p121a.p122a.p124c2.C1728k;
import p063c.p120j.p121a.p122a.p124c2.C1732l;
import p063c.p120j.p121a.p122a.p124c2.C1735m;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p131i2.C2080u;
import p063c.p120j.p121a.p122a.p131i2.p138k0.AbstractC1957e;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1968h;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p150n.C2189b;
import p063c.p120j.p121a.p122a.p144k2.p150n.C2197e;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2482i;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import p063c.p120j.p184b.p185a.AbstractC2667e;
import p063c.p120j.p184b.p186b.AbstractC2758q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.k0.f */
/* loaded from: classes.dex */
public final class C1960f {

    /* renamed from: a */
    private static final byte[] f8370a = C2500p0.m18391j0("OpusHead");

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.k0.f$a */
    /* loaded from: classes.dex */
    public static final class C1961a {

        /* renamed from: a */
        public final int f8371a;

        /* renamed from: b */
        public int f8372b;

        /* renamed from: c */
        public int f8373c;

        /* renamed from: d */
        public long f8374d;

        /* renamed from: e */
        private final boolean f8375e;

        /* renamed from: f */
        private final C2461b0 f8376f;

        /* renamed from: g */
        private final C2461b0 f8377g;

        /* renamed from: h */
        private int f8378h;

        /* renamed from: i */
        private int f8379i;

        public C1961a(C2461b0 c2461b0, C2461b0 c2461b02, boolean z) {
            this.f8377g = c2461b0;
            this.f8376f = c2461b02;
            this.f8375e = z;
            c2461b02.m18616P(12);
            this.f8371a = c2461b02.m18624H();
            c2461b0.m18616P(12);
            this.f8379i = c2461b0.m18624H();
            C2469f.m18565g(c2461b0.m18601n() != 1 ? false : true, "first_chunk must be 1");
            this.f8372b = -1;
        }

        /* renamed from: a */
        public boolean m20320a() {
            int i = this.f8372b + 1;
            this.f8372b = i;
            if (i == this.f8371a) {
                return false;
            }
            this.f8374d = this.f8375e ? this.f8376f.m18623I() : this.f8376f.m18626F();
            if (this.f8372b == this.f8378h) {
                this.f8373c = this.f8377g.m18624H();
                this.f8377g.m18615Q(4);
                int i2 = this.f8379i - 1;
                this.f8379i = i2;
                this.f8378h = i2 > 0 ? this.f8377g.m18624H() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.k0.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC1962b {
        /* renamed from: a */
        int mo20319a();

        /* renamed from: b */
        int mo20318b();

        /* renamed from: c */
        int mo20317c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.k0.f$c */
    /* loaded from: classes.dex */
    public static final class C1963c {

        /* renamed from: a */
        public final C1983p[] f8380a;

        /* renamed from: b */
        public C2545v0 f8381b;

        /* renamed from: c */
        public int f8382c;

        /* renamed from: d */
        public int f8383d = 0;

        public C1963c(int i) {
            this.f8380a = new C1983p[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.a.i2.k0.f$d */
    /* loaded from: classes.dex */
    public static final class C1964d implements AbstractC1962b {

        /* renamed from: a */
        private final int f8384a;

        /* renamed from: b */
        private final int f8385b;

        /* renamed from: c */
        private final C2461b0 f8386c;

        public C1964d(AbstractC1957e.C1959b c1959b, C2545v0 c2545v0) {
            C2461b0 c2461b0 = c1959b.f8369b;
            this.f8386c = c2461b0;
            c2461b0.m18616P(12);
            int m18624H = c2461b0.m18624H();
            if ("audio/raw".equals(c2545v0.f10696l)) {
                int m18409a0 = C2500p0.m18409a0(c2545v0.f10679A, c2545v0.f10709y);
                if (m18624H == 0 || m18624H % m18409a0 != 0) {
                    StringBuilder sb = new StringBuilder(88);
                    sb.append("Audio sample size mismatch. stsd sample size: ");
                    sb.append(m18409a0);
                    sb.append(", stsz sample size: ");
                    sb.append(m18624H);
                    C2509u.m18303h("AtomParsers", sb.toString());
                    m18624H = m18409a0;
                }
            }
            this.f8384a = m18624H == 0 ? -1 : m18624H;
            this.f8385b = c2461b0.m18624H();
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p138k0.C1960f.AbstractC1962b
        /* renamed from: a */
        public int mo20319a() {
            return this.f8384a;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p138k0.C1960f.AbstractC1962b
        /* renamed from: b */
        public int mo20318b() {
            return this.f8385b;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p138k0.C1960f.AbstractC1962b
        /* renamed from: c */
        public int mo20317c() {
            int i = this.f8384a;
            return i == -1 ? this.f8386c.m18624H() : i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.a.i2.k0.f$e */
    /* loaded from: classes.dex */
    public static final class C1965e implements AbstractC1962b {

        /* renamed from: a */
        private final C2461b0 f8387a;

        /* renamed from: b */
        private final int f8388b;

        /* renamed from: c */
        private final int f8389c;

        /* renamed from: d */
        private int f8390d;

        /* renamed from: e */
        private int f8391e;

        public C1965e(AbstractC1957e.C1959b c1959b) {
            C2461b0 c2461b0 = c1959b.f8369b;
            this.f8387a = c2461b0;
            c2461b0.m18616P(12);
            this.f8389c = c2461b0.m18624H() & 255;
            this.f8388b = c2461b0.m18624H();
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p138k0.C1960f.AbstractC1962b
        /* renamed from: a */
        public int mo20319a() {
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p138k0.C1960f.AbstractC1962b
        /* renamed from: b */
        public int mo20318b() {
            return this.f8388b;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p138k0.C1960f.AbstractC1962b
        /* renamed from: c */
        public int mo20317c() {
            int i = this.f8389c;
            if (i == 8) {
                return this.f8387a.m18628D();
            }
            if (i == 16) {
                return this.f8387a.m18622J();
            }
            int i2 = this.f8390d;
            this.f8390d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f8391e & 15;
            }
            int m18628D = this.f8387a.m18628D();
            this.f8391e = m18628D;
            return (m18628D & 240) >> 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.k0.f$f */
    /* loaded from: classes.dex */
    public static final class C1966f {

        /* renamed from: a */
        private final int f8392a;

        /* renamed from: b */
        private final long f8393b;

        /* renamed from: c */
        private final int f8394c;

        public C1966f(int i, long j, int i2) {
            this.f8392a = i;
            this.f8393b = j;
            this.f8394c = i2;
        }
    }

    /* renamed from: A */
    public static Pair<C2134a, C2134a> m20349A(AbstractC1957e.C1959b c1959b) {
        C2461b0 c2461b0 = c1959b.f8369b;
        c2461b0.m18616P(8);
        C2134a c2134a = null;
        C2134a c2134a2 = null;
        while (c2461b0.m18614a() >= 8) {
            int m18610e = c2461b0.m18610e();
            int m18601n = c2461b0.m18601n();
            int m18601n2 = c2461b0.m18601n();
            if (m18601n2 == 1835365473) {
                c2461b0.m18616P(m18610e);
                c2134a = m20348B(c2461b0, m18610e + m18601n);
            } else if (m18601n2 == 1936553057) {
                c2461b0.m18616P(m18610e);
                c2134a2 = m20327t(c2461b0, m18610e + m18601n);
            }
            c2461b0.m18616P(m18610e + m18601n);
        }
        return Pair.create(c2134a, c2134a2);
    }

    /* renamed from: B */
    private static C2134a m20348B(C2461b0 c2461b0, int i) {
        c2461b0.m18615Q(8);
        m20343d(c2461b0);
        while (c2461b0.m18610e() < i) {
            int m18610e = c2461b0.m18610e();
            int m18601n = c2461b0.m18601n();
            if (c2461b0.m18601n() == 1768715124) {
                c2461b0.m18616P(m18610e);
                return m20336k(c2461b0, m18610e + m18601n);
            }
            c2461b0.m18616P(m18610e + m18601n);
        }
        return null;
    }

    /* renamed from: C */
    private static void m20347C(C2461b0 c2461b0, int i, int i2, int i3, int i4, int i5, C1860t c1860t, C1963c c1963c, int i6) {
        C1860t c1860t2;
        List<byte[]> list;
        String str;
        List<byte[]> list2;
        String str2;
        String str3;
        int i7 = i2;
        int i8 = i3;
        C1860t c1860t3 = c1860t;
        c2461b0.m18616P(i7 + 8 + 8);
        c2461b0.m18615Q(16);
        int m18622J = c2461b0.m18622J();
        int m18622J2 = c2461b0.m18622J();
        c2461b0.m18615Q(50);
        int m18610e = c2461b0.m18610e();
        String str4 = null;
        int i9 = i;
        if (i9 == 1701733238) {
            Pair<Integer, C1983p> m20329r = m20329r(c2461b0, i7, i8);
            if (m20329r != null) {
                i9 = ((Integer) m20329r.first).intValue();
                c1860t3 = c1860t3 == null ? null : c1860t3.m20665D(((C1983p) m20329r.second).f8510b);
                c1963c.f8380a[i6] = (C1983p) m20329r.second;
            }
            c2461b0.m18616P(m18610e);
        }
        List<byte[]> list3 = null;
        String str5 = i9 == 1831958048 ? "video/mpeg" : null;
        int i10 = -1;
        float f = 1.0f;
        boolean z = false;
        byte[] bArr = null;
        while (true) {
            if (m18610e - i7 >= i8) {
                c1860t2 = c1860t3;
                list = list3;
                break;
            }
            c2461b0.m18616P(m18610e);
            int m18610e2 = c2461b0.m18610e();
            c1860t2 = c1860t3;
            int m18601n = c2461b0.m18601n();
            if (m18601n == 0) {
                list = list3;
                if (c2461b0.m18610e() - i7 == i8) {
                    break;
                }
            } else {
                list = list3;
            }
            C2469f.m18565g(m18601n > 0, "childAtomSize should be positive");
            int m18601n2 = c2461b0.m18601n();
            if (m18601n2 == 1635148611) {
                C2469f.m18566f(str5 == null);
                c2461b0.m18616P(m18610e2 + 8);
                C4685j m11828b = C4685j.m11828b(c2461b0);
                list2 = m11828b.f17865a;
                c1963c.f8382c = m11828b.f17866b;
                if (!z) {
                    f = m11828b.f17869e;
                }
                str2 = m11828b.f17870f;
                str3 = "video/avc";
            } else if (m18601n2 == 1752589123) {
                C2469f.m18566f(str5 == null);
                c2461b0.m18616P(m18610e2 + 8);
                C4694o m11803a = C4694o.m11803a(c2461b0);
                list2 = m11803a.f17903a;
                c1963c.f8382c = m11803a.f17904b;
                str2 = m11803a.f17905c;
                str3 = "video/hevc";
            } else {
                if (m18601n2 == 1685480259 || m18601n2 == 1685485123) {
                    C4688l m11825a = C4688l.m11825a(c2461b0);
                    if (m11825a != null) {
                        str4 = m11825a.f17878c;
                        str5 = "video/dolby-vision";
                    }
                } else {
                    if (m18601n2 == 1987076931) {
                        C2469f.m18566f(str5 == null);
                        str = i9 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    } else if (m18601n2 == 1635135811) {
                        C2469f.m18566f(str5 == null);
                        str = "video/av01";
                    } else if (m18601n2 == 1681012275) {
                        C2469f.m18566f(str5 == null);
                        str = "video/3gpp";
                    } else {
                        if (m18601n2 == 1702061171) {
                            C2469f.m18566f(str5 == null);
                            Pair<String, byte[]> m20339h = m20339h(c2461b0, m18610e2);
                            String str6 = (String) m20339h.first;
                            byte[] bArr2 = (byte[]) m20339h.second;
                            list3 = bArr2 != null ? AbstractC2758q.m17205q(bArr2) : list;
                            str5 = str6;
                        } else if (m18601n2 == 1885434736) {
                            list3 = list;
                            f = m20331p(c2461b0, m18610e2);
                            z = true;
                        } else if (m18601n2 == 1937126244) {
                            list3 = list;
                            bArr = m20330q(c2461b0, m18610e2, m18601n);
                        } else if (m18601n2 == 1936995172) {
                            int m18628D = c2461b0.m18628D();
                            c2461b0.m18615Q(3);
                            if (m18628D == 0) {
                                int m18628D2 = c2461b0.m18628D();
                                if (m18628D2 == 0) {
                                    list3 = list;
                                    i10 = 0;
                                } else if (m18628D2 == 1) {
                                    list3 = list;
                                    i10 = 1;
                                } else if (m18628D2 == 2) {
                                    list3 = list;
                                    i10 = 2;
                                } else if (m18628D2 == 3) {
                                    list3 = list;
                                    i10 = 3;
                                }
                            }
                        }
                        m18610e += m18601n;
                        i7 = i2;
                        i8 = i3;
                        c1860t3 = c1860t2;
                    }
                    list3 = list;
                    str5 = str;
                    m18610e += m18601n;
                    i7 = i2;
                    i8 = i3;
                    c1860t3 = c1860t2;
                }
                list3 = list;
                m18610e += m18601n;
                i7 = i2;
                i8 = i3;
                c1860t3 = c1860t2;
            }
            list3 = list2;
            str5 = str3;
            str4 = str2;
            m18610e += m18601n;
            i7 = i2;
            i8 = i3;
            c1860t3 = c1860t2;
        }
        if (str5 == null) {
            return;
        }
        c1963c.f8381b = new C2545v0.C2547b().m18032R(i4).m18014e0(str5).m18041I(str4).m18004j0(m18622J).m18033Q(m18622J2).m18022a0(f).m18016d0(i5).m18020b0(bArr).m18008h0(i10).m18030T(list).m18038L(c1860t2).m18045E();
    }

    /* renamed from: a */
    private static boolean m20346a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[C2500p0.m18378q(4, 0, length)] && jArr[C2500p0.m18378q(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    /* renamed from: b */
    private static int m20345b(C2461b0 c2461b0, int i, int i2) {
        int m18610e = c2461b0.m18610e();
        while (m18610e - i < i2) {
            c2461b0.m18616P(m18610e);
            int m18601n = c2461b0.m18601n();
            C2469f.m18565g(m18601n > 0, "childAtomSize should be positive");
            if (c2461b0.m18601n() == 1702061171) {
                return m18610e;
            }
            m18610e += m18601n;
        }
        return -1;
    }

    /* renamed from: c */
    private static int m20344c(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    /* renamed from: d */
    public static void m20343d(C2461b0 c2461b0) {
        int m18610e = c2461b0.m18610e();
        c2461b0.m18615Q(4);
        if (c2461b0.m18601n() != 1751411826) {
            m18610e += 4;
        }
        c2461b0.m18616P(m18610e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0136  */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m20342e(C2461b0 c2461b0, int i, int i2, int i3, int i4, String str, boolean z, C1860t c1860t, C1963c c1963c, int i5) {
        int i6;
        int i7;
        int i8;
        C1860t c1860t2;
        int i9;
        int i10;
        C2545v0 m18045E;
        int i11 = i2;
        int i12 = i3;
        c2461b0.m18616P(i11 + 8 + 8);
        if (z) {
            i6 = c2461b0.m18622J();
            c2461b0.m18615Q(6);
        } else {
            c2461b0.m18615Q(8);
            i6 = 0;
        }
        boolean z2 = true;
        if (i6 == 0 || i6 == 1) {
            int m18622J = c2461b0.m18622J();
            c2461b0.m18615Q(6);
            int m18627E = c2461b0.m18627E();
            if (i6 == 1) {
                c2461b0.m18615Q(16);
            }
            i7 = m18627E;
            i8 = m18622J;
        } else if (i6 != 2) {
            return;
        } else {
            c2461b0.m18615Q(16);
            i7 = (int) Math.round(c2461b0.m18603l());
            i8 = c2461b0.m18624H();
            c2461b0.m18615Q(20);
        }
        int m18610e = c2461b0.m18610e();
        int i13 = i;
        if (i13 == 1701733217) {
            Pair<Integer, C1983p> m20329r = m20329r(c2461b0, i11, i12);
            if (m20329r != null) {
                i13 = ((Integer) m20329r.first).intValue();
                c1860t2 = c1860t == null ? null : c1860t.m20665D(((C1983p) m20329r.second).f8510b);
                c1963c.f8380a[i5] = (C1983p) m20329r.second;
            } else {
                c1860t2 = c1860t;
            }
            c2461b0.m18616P(m18610e);
        } else {
            c1860t2 = c1860t;
        }
        String str2 = "audio/raw";
        if (i13 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i13 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i13 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i13 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i13 == 1685353320 || i13 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (i13 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i13 == 1935764850) {
            str2 = "audio/3gpp";
        } else if (i13 != 1935767394) {
            if (i13 == 1819304813 || i13 == 1936684916) {
                i9 = 2;
            } else if (i13 == 1953984371) {
                i9 = 268435456;
            } else if (i13 == 778924082 || i13 == 778924083) {
                str2 = "audio/mpeg";
            } else if (i13 == 1634492771) {
                str2 = "audio/alac";
            } else if (i13 == 1634492791) {
                str2 = "audio/g711-alaw";
            } else if (i13 == 1970037111) {
                str2 = "audio/g711-mlaw";
            } else if (i13 == 1332770163) {
                str2 = "audio/opus";
            } else if (i13 == 1716281667) {
                str2 = "audio/flac";
            } else {
                i9 = -1;
                str2 = null;
            }
            String str3 = str2;
            String str4 = null;
            AbstractC2758q abstractC2758q = null;
            while (m18610e - i11 < i12) {
                c2461b0.m18616P(m18610e);
                int m18601n = c2461b0.m18601n();
                if (m18601n <= 0) {
                    z2 = false;
                }
                C2469f.m18565g(z2, "childAtomSize should be positive");
                int m18601n2 = c2461b0.m18601n();
                if (m18601n2 == 1702061171) {
                    z2 = true;
                    i10 = 1702061171;
                } else if (!z || m18601n2 != 2002876005) {
                    if (m18601n2 == 1684103987) {
                        c2461b0.m18616P(m18610e + 8);
                        m18045E = C1732l.m21108c(c2461b0, Integer.toString(i4), str, c1860t2);
                    } else if (m18601n2 == 1684366131) {
                        c2461b0.m18616P(m18610e + 8);
                        m18045E = C1732l.m21104g(c2461b0, Integer.toString(i4), str, c1860t2);
                    } else if (m18601n2 == 1684103988) {
                        c2461b0.m18616P(m18610e + 8);
                        m18045E = C1735m.m21100b(c2461b0, Integer.toString(i4), str, c1860t2);
                    } else if (m18601n2 == 1684305011) {
                        m18045E = new C2545v0.C2547b().m18032R(i4).m18014e0(str3).m18042H(i8).m18012f0(i7).m18038L(c1860t2).m18028V(str).m18045E();
                    } else {
                        if (m18601n2 == 1682927731) {
                            int i14 = m18601n - 8;
                            byte[] bArr = f8370a;
                            byte[] copyOf = Arrays.copyOf(bArr, bArr.length + i14);
                            c2461b0.m18616P(m18610e + 8);
                            c2461b0.m18605j(copyOf, bArr.length, i14);
                            abstractC2758q = C1717e0.m21164a(copyOf);
                            z2 = true;
                        } else if (m18601n2 == 1684425825) {
                            int i15 = m18601n - 12;
                            byte[] bArr2 = new byte[i15 + 4];
                            bArr2[0] = 102;
                            z2 = true;
                            bArr2[1] = 76;
                            bArr2[2] = 97;
                            bArr2[3] = 67;
                            c2461b0.m18616P(m18610e + 12);
                            c2461b0.m18605j(bArr2, 4, i15);
                            abstractC2758q = AbstractC2758q.m17205q(bArr2);
                        } else {
                            z2 = true;
                            if (m18601n2 == 1634492771) {
                                int i16 = m18601n - 12;
                                byte[] bArr3 = new byte[i16];
                                c2461b0.m18616P(m18610e + 12);
                                c2461b0.m18605j(bArr3, 0, i16);
                                Pair<Integer, Integer> m18527g = C2482i.m18527g(bArr3);
                                i7 = ((Integer) m18527g.first).intValue();
                                int intValue = ((Integer) m18527g.second).intValue();
                                abstractC2758q = AbstractC2758q.m17205q(bArr3);
                                i8 = intValue;
                            }
                        }
                        m18610e += m18601n;
                        i11 = i2;
                        i12 = i3;
                    }
                    c1963c.f8381b = m18045E;
                    z2 = true;
                    m18610e += m18601n;
                    i11 = i2;
                    i12 = i3;
                } else {
                    i10 = 1702061171;
                    z2 = true;
                }
                int m20345b = m18601n2 == i10 ? m18610e : m20345b(c2461b0, m18610e, m18601n);
                if (m20345b != -1) {
                    Pair<String, byte[]> m20339h = m20339h(c2461b0, m20345b);
                    str3 = (String) m20339h.first;
                    byte[] bArr4 = (byte[]) m20339h.second;
                    if (bArr4 != null) {
                        if ("audio/mp4a-latm".equals(str3)) {
                            C1728k.C1730b m21113g = C1728k.m21113g(bArr4);
                            i7 = m21113g.f7516a;
                            i8 = m21113g.f7517b;
                            str4 = m21113g.f7518c;
                        }
                        abstractC2758q = AbstractC2758q.m17205q(bArr4);
                    }
                }
                m18610e += m18601n;
                i11 = i2;
                i12 = i3;
            }
            if (c1963c.f8381b == null || str3 == null) {
            }
            c1963c.f8381b = new C2545v0.C2547b().m18032R(i4).m18014e0(str3).m18041I(str4).m18042H(i8).m18012f0(i7).m18025Y(i9).m18030T(abstractC2758q).m18038L(c1860t2).m18028V(str).m18045E();
            return;
        } else {
            str2 = "audio/amr-wb";
        }
        i9 = -1;
        String str32 = str2;
        String str42 = null;
        AbstractC2758q abstractC2758q2 = null;
        while (m18610e - i11 < i12) {
        }
        if (c1963c.f8381b == null) {
        }
    }

    /* renamed from: f */
    static Pair<Integer, C1983p> m20341f(C2461b0 c2461b0, int i, int i2) {
        int i3 = i + 8;
        boolean z = false;
        String str = null;
        Integer num = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            c2461b0.m18616P(i3);
            int m18601n = c2461b0.m18601n();
            int m18601n2 = c2461b0.m18601n();
            if (m18601n2 == 1718775137) {
                num = Integer.valueOf(c2461b0.m18601n());
            } else if (m18601n2 == 1935894637) {
                c2461b0.m18615Q(4);
                str = c2461b0.m18631A(4);
            } else if (m18601n2 == 1935894633) {
                i4 = i3;
                i5 = m18601n;
            }
            i3 += m18601n;
        }
        if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
            C2469f.m18563i(num, "frma atom is mandatory");
            if (i4 != -1) {
                z = true;
            }
            C2469f.m18565g(z, "schi atom is mandatory");
            return Pair.create(num, (C1983p) C2469f.m18563i(m20328s(c2461b0, i4, i5, str), "tenc atom is mandatory"));
        }
        return null;
    }

    /* renamed from: g */
    private static Pair<long[], long[]> m20340g(AbstractC1957e.C1958a c1958a) {
        AbstractC1957e.C1959b m20350g = c1958a.m20350g(1701606260);
        if (m20350g == null) {
            return null;
        }
        C2461b0 c2461b0 = m20350g.f8369b;
        c2461b0.m18616P(8);
        int m20354c = AbstractC1957e.m20354c(c2461b0.m18601n());
        int m18624H = c2461b0.m18624H();
        long[] jArr = new long[m18624H];
        long[] jArr2 = new long[m18624H];
        for (int i = 0; i < m18624H; i++) {
            jArr[i] = m20354c == 1 ? c2461b0.m18623I() : c2461b0.m18626F();
            jArr2[i] = m20354c == 1 ? c2461b0.m18592w() : c2461b0.m18601n();
            if (c2461b0.m18589z() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            c2461b0.m18615Q(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: h */
    private static Pair<String, byte[]> m20339h(C2461b0 c2461b0, int i) {
        c2461b0.m18616P(i + 8 + 4);
        c2461b0.m18615Q(1);
        m20338i(c2461b0);
        c2461b0.m18615Q(2);
        int m18628D = c2461b0.m18628D();
        if ((m18628D & 128) != 0) {
            c2461b0.m18615Q(2);
        }
        if ((m18628D & 64) != 0) {
            c2461b0.m18615Q(c2461b0.m18622J());
        }
        if ((m18628D & 32) != 0) {
            c2461b0.m18615Q(2);
        }
        c2461b0.m18615Q(1);
        m20338i(c2461b0);
        String m18287h = C2512x.m18287h(c2461b0.m18628D());
        if ("audio/mpeg".equals(m18287h) || "audio/vnd.dts".equals(m18287h) || "audio/vnd.dts.hd".equals(m18287h)) {
            return Pair.create(m18287h, null);
        }
        c2461b0.m18615Q(12);
        c2461b0.m18615Q(1);
        int m20338i = m20338i(c2461b0);
        byte[] bArr = new byte[m20338i];
        c2461b0.m18605j(bArr, 0, m20338i);
        return Pair.create(m18287h, bArr);
    }

    /* renamed from: i */
    private static int m20338i(C2461b0 c2461b0) {
        int m18628D = c2461b0.m18628D();
        int i = m18628D & 127;
        while ((m18628D & 128) == 128) {
            m18628D = c2461b0.m18628D();
            i = (i << 7) | (m18628D & 127);
        }
        return i;
    }

    /* renamed from: j */
    private static int m20337j(C2461b0 c2461b0) {
        c2461b0.m18616P(16);
        return c2461b0.m18601n();
    }

    /* renamed from: k */
    private static C2134a m20336k(C2461b0 c2461b0, int i) {
        c2461b0.m18615Q(8);
        ArrayList arrayList = new ArrayList();
        while (c2461b0.m18610e() < i) {
            C2134a.AbstractC2136b m20259c = C1974j.m20259c(c2461b0);
            if (m20259c != null) {
                arrayList.add(m20259c);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C2134a(arrayList);
    }

    /* renamed from: l */
    private static Pair<Long, String> m20335l(C2461b0 c2461b0) {
        int i = 8;
        c2461b0.m18616P(8);
        int m20354c = AbstractC1957e.m20354c(c2461b0.m18601n());
        c2461b0.m18615Q(m20354c == 0 ? 8 : 16);
        long m18626F = c2461b0.m18626F();
        if (m20354c == 0) {
            i = 4;
        }
        c2461b0.m18615Q(i);
        int m18622J = c2461b0.m18622J();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((m18622J >> 10) & 31) + 96));
        sb.append((char) (((m18622J >> 5) & 31) + 96));
        sb.append((char) ((m18622J & 31) + 96));
        return Pair.create(Long.valueOf(m18626F), sb.toString());
    }

    /* renamed from: m */
    public static C2134a m20334m(AbstractC1957e.C1958a c1958a) {
        AbstractC1957e.C1959b m20350g = c1958a.m20350g(1751411826);
        AbstractC1957e.C1959b m20350g2 = c1958a.m20350g(1801812339);
        AbstractC1957e.C1959b m20350g3 = c1958a.m20350g(1768715124);
        if (m20350g == null || m20350g2 == null || m20350g3 == null || m20337j(m20350g.f8369b) != 1835299937) {
            return null;
        }
        C2461b0 c2461b0 = m20350g2.f8369b;
        c2461b0.m18616P(12);
        int m18601n = c2461b0.m18601n();
        String[] strArr = new String[m18601n];
        for (int i = 0; i < m18601n; i++) {
            int m18601n2 = c2461b0.m18601n();
            c2461b0.m18615Q(4);
            strArr[i] = c2461b0.m18631A(m18601n2 - 8);
        }
        C2461b0 c2461b02 = m20350g3.f8369b;
        c2461b02.m18616P(8);
        ArrayList arrayList = new ArrayList();
        while (c2461b02.m18614a() > 8) {
            int m18610e = c2461b02.m18610e();
            int m18601n3 = c2461b02.m18601n();
            int m18601n4 = c2461b02.m18601n() - 1;
            if (m18601n4 < 0 || m18601n4 >= m18601n) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(m18601n4);
                C2509u.m18303h("AtomParsers", sb.toString());
            } else {
                C2189b m20256f = C1974j.m20256f(c2461b02, m18610e + m18601n3, strArr[m18601n4]);
                if (m20256f != null) {
                    arrayList.add(m20256f);
                }
            }
            c2461b02.m18616P(m18610e + m18601n3);
        }
        if (!arrayList.isEmpty()) {
            return new C2134a(arrayList);
        }
        return null;
    }

    /* renamed from: n */
    private static void m20333n(C2461b0 c2461b0, int i, int i2, int i3, C1963c c1963c) {
        c2461b0.m18616P(i2 + 8 + 8);
        if (i == 1835365492) {
            c2461b0.m18591x();
            String m18591x = c2461b0.m18591x();
            if (m18591x == null) {
                return;
            }
            c1963c.f8381b = new C2545v0.C2547b().m18032R(i3).m18014e0(m18591x).m18045E();
        }
    }

    /* renamed from: o */
    private static long m20332o(C2461b0 c2461b0) {
        int i = 8;
        c2461b0.m18616P(8);
        if (AbstractC1957e.m20354c(c2461b0.m18601n()) != 0) {
            i = 16;
        }
        c2461b0.m18615Q(i);
        return c2461b0.m18626F();
    }

    /* renamed from: p */
    private static float m20331p(C2461b0 c2461b0, int i) {
        c2461b0.m18616P(i + 8);
        return c2461b0.m18624H() / c2461b0.m18624H();
    }

    /* renamed from: q */
    private static byte[] m20330q(C2461b0 c2461b0, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            c2461b0.m18616P(i3);
            int m18601n = c2461b0.m18601n();
            if (c2461b0.m18601n() == 1886547818) {
                return Arrays.copyOfRange(c2461b0.m18611d(), i3, m18601n + i3);
            }
            i3 += m18601n;
        }
        return null;
    }

    /* renamed from: r */
    private static Pair<Integer, C1983p> m20329r(C2461b0 c2461b0, int i, int i2) {
        Pair<Integer, C1983p> m20341f;
        int m18610e = c2461b0.m18610e();
        while (m18610e - i < i2) {
            c2461b0.m18616P(m18610e);
            int m18601n = c2461b0.m18601n();
            C2469f.m18565g(m18601n > 0, "childAtomSize should be positive");
            if (c2461b0.m18601n() == 1936289382 && (m20341f = m20341f(c2461b0, m18610e, m18601n)) != null) {
                return m20341f;
            }
            m18610e += m18601n;
        }
        return null;
    }

    /* renamed from: s */
    private static C1983p m20328s(C2461b0 c2461b0, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i < i2) {
                c2461b0.m18616P(i5);
                int m18601n = c2461b0.m18601n();
                if (c2461b0.m18601n() == 1952804451) {
                    int m20354c = AbstractC1957e.m20354c(c2461b0.m18601n());
                    c2461b0.m18615Q(1);
                    if (m20354c == 0) {
                        c2461b0.m18615Q(1);
                        i4 = 0;
                        i3 = 0;
                    } else {
                        int m18628D = c2461b0.m18628D();
                        i3 = m18628D & 15;
                        i4 = (m18628D & 240) >> 4;
                    }
                    boolean z = c2461b0.m18628D() == 1;
                    int m18628D2 = c2461b0.m18628D();
                    byte[] bArr2 = new byte[16];
                    c2461b0.m18605j(bArr2, 0, 16);
                    if (z && m18628D2 == 0) {
                        int m18628D3 = c2461b0.m18628D();
                        bArr = new byte[m18628D3];
                        c2461b0.m18605j(bArr, 0, m18628D3);
                    }
                    return new C1983p(z, str, m18628D2, bArr2, i4, i3, bArr);
                }
                i5 += m18601n;
            } else {
                return null;
            }
        }
    }

    /* renamed from: t */
    private static C2134a m20327t(C2461b0 c2461b0, int i) {
        c2461b0.m18615Q(12);
        while (c2461b0.m18610e() < i) {
            int m18610e = c2461b0.m18610e();
            int m18601n = c2461b0.m18601n();
            if (c2461b0.m18601n() == 1935766900) {
                if (m18601n < 14) {
                    return null;
                }
                c2461b0.m18615Q(5);
                int m18628D = c2461b0.m18628D();
                if (m18628D != 12 && m18628D != 13) {
                    return null;
                }
                float f = m18628D == 12 ? 240.0f : 120.0f;
                c2461b0.m18615Q(1);
                return new C2134a(new C2197e(f, c2461b0.m18628D()));
            }
            c2461b0.m18616P(m18610e + m18601n);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x043a A[EDGE_INSN: B:97:0x043a->B:98:0x043a ?: BREAK  , SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C1985r m20326u(C1982o c1982o, AbstractC1957e.C1958a c1958a, C2080u c2080u) {
        AbstractC1962b c1965e;
        boolean z;
        int i;
        int i2;
        int i3;
        int mo20319a;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        C1982o c1982o2;
        int i10;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i11;
        int i12;
        long j;
        int[] iArr2;
        int i13;
        int i14;
        long[] jArr3;
        int i15;
        int[] iArr3;
        long j2;
        long[] jArr4;
        long[] jArr5;
        int i16;
        long[] jArr6;
        int i17;
        boolean z4;
        int[] iArr4;
        int i18;
        int[] iArr5;
        int[] iArr6;
        long[] jArr7;
        int[] iArr7;
        int i19;
        long[] jArr8;
        AbstractC1957e.C1959b m20350g = c1958a.m20350g(1937011578);
        if (m20350g != null) {
            c1965e = new C1964d(m20350g, c1982o.f8503f);
        } else {
            AbstractC1957e.C1959b m20350g2 = c1958a.m20350g(1937013298);
            if (m20350g2 == null) {
                throw new C1876h1("Track has no sample table size information");
            }
            c1965e = new C1965e(m20350g2);
        }
        int mo20318b = c1965e.mo20318b();
        if (mo20318b == 0) {
            return new C1985r(c1982o, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        AbstractC1957e.C1959b m20350g3 = c1958a.m20350g(1937007471);
        if (m20350g3 == null) {
            m20350g3 = (AbstractC1957e.C1959b) C2469f.m18567e(c1958a.m20350g(1668232756));
            z = true;
        } else {
            z = false;
        }
        C2461b0 c2461b0 = m20350g3.f8369b;
        C2461b0 c2461b02 = ((AbstractC1957e.C1959b) C2469f.m18567e(c1958a.m20350g(1937011555))).f8369b;
        C2461b0 c2461b03 = ((AbstractC1957e.C1959b) C2469f.m18567e(c1958a.m20350g(1937011827))).f8369b;
        AbstractC1957e.C1959b m20350g4 = c1958a.m20350g(1937011571);
        C2461b0 c2461b04 = m20350g4 != null ? m20350g4.f8369b : null;
        AbstractC1957e.C1959b m20350g5 = c1958a.m20350g(1668576371);
        C2461b0 c2461b05 = m20350g5 != null ? m20350g5.f8369b : null;
        C1961a c1961a = new C1961a(c2461b02, c2461b0, z);
        c2461b03.m18616P(12);
        int m18624H = c2461b03.m18624H() - 1;
        int m18624H2 = c2461b03.m18624H();
        int m18624H3 = c2461b03.m18624H();
        if (c2461b05 != null) {
            c2461b05.m18616P(12);
            i = c2461b05.m18624H();
        } else {
            i = 0;
        }
        if (c2461b04 != null) {
            c2461b04.m18616P(12);
            i2 = c2461b04.m18624H();
            if (i2 > 0) {
                i3 = c2461b04.m18624H() - 1;
                mo20319a = c1965e.mo20319a();
                String str = c1982o.f8503f.f10696l;
                if (mo20319a == -1 && (("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && m18624H == 0 && i == 0 && i2 == 0)) {
                    i4 = m18624H;
                    i5 = m18624H2;
                    z2 = true;
                } else {
                    i4 = m18624H;
                    i5 = m18624H2;
                    z2 = false;
                }
                if (!z2) {
                    int i20 = c1961a.f8371a;
                    long[] jArr9 = new long[i20];
                    int[] iArr8 = new int[i20];
                    while (c1961a.m20320a()) {
                        int i21 = c1961a.f8372b;
                        jArr9[i21] = c1961a.f8374d;
                        iArr8[i21] = c1961a.f8373c;
                    }
                    C1968h.C1970b m20313a = C1968h.m20313a(mo20319a, jArr9, iArr8, m18624H3);
                    long[] jArr10 = m20313a.f8399a;
                    int[] iArr9 = m20313a.f8400b;
                    i11 = m20313a.f8401c;
                    long[] jArr11 = m20313a.f8402d;
                    int[] iArr10 = m20313a.f8403e;
                    long j3 = m20313a.f8404f;
                    i12 = mo20318b;
                    jArr = jArr10;
                    iArr = iArr9;
                    jArr2 = jArr11;
                    iArr2 = iArr10;
                    j = j3;
                    c1982o2 = c1982o;
                } else {
                    long[] jArr12 = new long[mo20318b];
                    int[] iArr11 = new int[mo20318b];
                    long[] jArr13 = new long[mo20318b];
                    int[] iArr12 = new int[mo20318b];
                    int i22 = i3;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    long j4 = 0;
                    long j5 = 0;
                    int i28 = i;
                    int i29 = m18624H3;
                    int i30 = i5;
                    while (true) {
                        if (i23 >= mo20318b) {
                            i6 = i30;
                            i7 = i25;
                            i8 = i26;
                            break;
                        }
                        long j6 = j5;
                        int i31 = i26;
                        boolean z5 = true;
                        while (i31 == 0) {
                            z5 = c1961a.m20320a();
                            if (!z5) {
                                break;
                            }
                            int i32 = i30;
                            long j7 = c1961a.f8374d;
                            i31 = c1961a.f8373c;
                            j6 = j7;
                            i30 = i32;
                            i29 = i29;
                            mo20318b = mo20318b;
                        }
                        int i33 = mo20318b;
                        i6 = i30;
                        int i34 = i29;
                        if (!z5) {
                            C2509u.m18303h("AtomParsers", "Unexpected end of chunk data");
                            jArr12 = Arrays.copyOf(jArr12, i23);
                            iArr11 = Arrays.copyOf(iArr11, i23);
                            jArr13 = Arrays.copyOf(jArr13, i23);
                            iArr12 = Arrays.copyOf(iArr12, i23);
                            mo20318b = i23;
                            i7 = i25;
                            i8 = i31;
                            break;
                        }
                        if (c2461b05 != null) {
                            while (i27 == 0 && i28 > 0) {
                                i27 = c2461b05.m18624H();
                                i25 = c2461b05.m18601n();
                                i28--;
                            }
                            i27--;
                        }
                        int i35 = i25;
                        jArr12[i23] = j6;
                        iArr11[i23] = c1965e.mo20317c();
                        if (iArr11[i23] > i24) {
                            i24 = iArr11[i23];
                        }
                        jArr13[i23] = j4 + i35;
                        iArr12[i23] = c2461b04 == null ? 1 : 0;
                        if (i23 == i22) {
                            iArr12[i23] = 1;
                            i2--;
                            if (i2 > 0) {
                                i22 = ((C2461b0) C2469f.m18567e(c2461b04)).m18624H() - 1;
                            }
                        }
                        int i36 = i22;
                        j4 += i34;
                        int i37 = i6 - 1;
                        if (i37 != 0 || i4 <= 0) {
                            i13 = i34;
                            i14 = i4;
                        } else {
                            i37 = c2461b03.m18624H();
                            i13 = c2461b03.m18601n();
                            i14 = i4 - 1;
                        }
                        int i38 = i37;
                        i26 = i31 - 1;
                        i23++;
                        j5 = j6 + iArr11[i23];
                        i22 = i36;
                        i29 = i13;
                        mo20318b = i33;
                        i25 = i35;
                        int i39 = i14;
                        i30 = i38;
                        i4 = i39;
                    }
                    long j8 = j4 + i7;
                    if (c2461b05 != null) {
                        while (i28 > 0) {
                            if (c2461b05.m18624H() != 0) {
                                z3 = false;
                                break;
                            }
                            c2461b05.m18601n();
                            i28--;
                        }
                    }
                    z3 = true;
                    if (i2 == 0 && i6 == 0 && i8 == 0 && i4 == 0) {
                        i9 = i27;
                        if (i9 == 0 && z3) {
                            c1982o2 = c1982o;
                            i10 = mo20318b;
                            jArr = jArr12;
                            iArr = iArr11;
                            jArr2 = jArr13;
                            i11 = i24;
                            i12 = i10;
                            j = j8;
                            iArr2 = iArr12;
                        }
                    } else {
                        i9 = i27;
                    }
                    c1982o2 = c1982o;
                    int i40 = c1982o2.f8498a;
                    String str2 = !z3 ? ", ctts invalid" : "";
                    i10 = mo20318b;
                    StringBuilder sb = new StringBuilder(str2.length() + 262);
                    sb.append("Inconsistent stbl box for track ");
                    sb.append(i40);
                    sb.append(": remainingSynchronizationSamples ");
                    sb.append(i2);
                    sb.append(", remainingSamplesAtTimestampDelta ");
                    sb.append(i6);
                    sb.append(", remainingSamplesInChunk ");
                    sb.append(i8);
                    sb.append(", remainingTimestampDeltaChanges ");
                    sb.append(i4);
                    sb.append(", remainingSamplesAtTimestampOffset ");
                    sb.append(i9);
                    sb.append(str2);
                    C2509u.m18303h("AtomParsers", sb.toString());
                    jArr = jArr12;
                    iArr = iArr11;
                    jArr2 = jArr13;
                    i11 = i24;
                    i12 = i10;
                    j = j8;
                    iArr2 = iArr12;
                }
                long m18445I0 = C2500p0.m18445I0(j, 1000000L, c1982o2.f8500c);
                jArr3 = c1982o2.f8505h;
                if (jArr3 != null) {
                    C2500p0.m18441K0(jArr2, 1000000L, c1982o2.f8500c);
                    return new C1985r(c1982o, jArr, iArr, i11, jArr2, iArr2, m18445I0);
                }
                if (jArr3.length == 1 && c1982o2.f8499b == 1 && jArr2.length >= 2) {
                    long j9 = ((long[]) C2469f.m18567e(c1982o2.f8506i))[0];
                    long m18445I02 = j9 + C2500p0.m18445I0(c1982o2.f8505h[0], c1982o2.f8500c, c1982o2.f8501d);
                    i15 = i12;
                    if (m20346a(jArr2, j, j9, m18445I02)) {
                        long m18445I03 = C2500p0.m18445I0(j9 - jArr2[0], c1982o2.f8503f.f10710z, c1982o2.f8500c);
                        iArr3 = iArr2;
                        j2 = j;
                        long m18445I04 = C2500p0.m18445I0(j - m18445I02, c1982o2.f8503f.f10710z, c1982o2.f8500c);
                        if ((m18445I03 != 0 || m18445I04 != 0) && m18445I03 <= 2147483647L && m18445I04 <= 2147483647L) {
                            c2080u.f9048b = (int) m18445I03;
                            c2080u.f9049c = (int) m18445I04;
                            C2500p0.m18441K0(jArr2, 1000000L, c1982o2.f8500c);
                            return new C1985r(c1982o, jArr, iArr, i11, jArr2, iArr3, C2500p0.m18445I0(c1982o2.f8505h[0], 1000000L, c1982o2.f8501d));
                        }
                        jArr4 = c1982o2.f8505h;
                        if (jArr4.length != 1 && jArr4[0] == 0) {
                            long j10 = ((long[]) C2469f.m18567e(c1982o2.f8506i))[0];
                            for (int i41 = 0; i41 < jArr2.length; i41++) {
                                jArr2[i41] = C2500p0.m18445I0(jArr2[i41] - j10, 1000000L, c1982o2.f8500c);
                            }
                            return new C1985r(c1982o, jArr, iArr, i11, jArr2, iArr3, C2500p0.m18445I0(j2 - j10, 1000000L, c1982o2.f8500c));
                        }
                        boolean z6 = c1982o2.f8499b != 1;
                        int[] iArr13 = new int[jArr4.length];
                        int[] iArr14 = new int[jArr4.length];
                        jArr5 = (long[]) C2469f.m18567e(c1982o2.f8506i);
                        i16 = 0;
                        boolean z7 = false;
                        int i42 = 0;
                        int i43 = 0;
                        while (true) {
                            jArr6 = c1982o2.f8505h;
                            if (i16 < jArr6.length) {
                                break;
                            }
                            long j11 = jArr5[i16];
                            if (j11 != -1) {
                                long j12 = jArr6[i16];
                                i19 = i11;
                                jArr8 = jArr5;
                                jArr7 = jArr;
                                iArr7 = iArr;
                                long m18445I05 = C2500p0.m18445I0(j12, c1982o2.f8500c, c1982o2.f8501d);
                                iArr13[i16] = C2500p0.m18396h(jArr2, j11, true, true);
                                iArr14[i16] = C2500p0.m18404d(jArr2, j11 + m18445I05, z6, false);
                                while (iArr13[i16] < iArr14[i16] && (iArr3[iArr13[i16]] & 1) == 0) {
                                    iArr13[i16] = iArr13[i16] + 1;
                                }
                                i42 += iArr14[i16] - iArr13[i16];
                                z7 = (i43 != iArr13[i16]) | z7;
                                i43 = iArr14[i16];
                            } else {
                                jArr7 = jArr;
                                iArr7 = iArr;
                                i19 = i11;
                                jArr8 = jArr5;
                            }
                            i16++;
                            jArr5 = jArr8;
                            i11 = i19;
                            jArr = jArr7;
                            iArr = iArr7;
                        }
                        long[] jArr14 = jArr;
                        int[] iArr15 = iArr;
                        int i44 = i11;
                        i17 = 0;
                        z4 = z7 | (i42 == i15);
                        long[] jArr15 = !z4 ? new long[i42] : jArr14;
                        int[] iArr16 = !z4 ? new int[i42] : iArr15;
                        if (z4) {
                            i44 = 0;
                        }
                        int[] iArr17 = !z4 ? new int[i42] : iArr3;
                        long[] jArr16 = new long[i42];
                        int i45 = 0;
                        long j13 = 0;
                        while (i17 < c1982o2.f8505h.length) {
                            long j14 = c1982o2.f8506i[i17];
                            int i46 = iArr13[i17];
                            int i47 = iArr14[i17];
                            int[] iArr18 = iArr14;
                            if (z4) {
                                int i48 = i47 - i46;
                                iArr4 = iArr13;
                                System.arraycopy(jArr14, i46, jArr15, i45, i48);
                                iArr5 = iArr15;
                                System.arraycopy(iArr5, i46, iArr16, i45, i48);
                                i18 = i44;
                                iArr6 = iArr3;
                                System.arraycopy(iArr6, i46, iArr17, i45, i48);
                            } else {
                                iArr4 = iArr13;
                                i18 = i44;
                                iArr5 = iArr15;
                                iArr6 = iArr3;
                            }
                            int i49 = i18;
                            while (i46 < i47) {
                                int[] iArr19 = iArr5;
                                int i50 = i17;
                                long[] jArr17 = jArr2;
                                long[] jArr18 = jArr15;
                                long j15 = j13;
                                jArr16[i45] = C2500p0.m18445I0(j13, 1000000L, c1982o2.f8501d) + C2500p0.m18445I0(Math.max(0L, jArr2[i46] - j14), 1000000L, c1982o2.f8500c);
                                if (z4 && iArr16[i45] > i49) {
                                    i49 = iArr19[i46];
                                }
                                i45++;
                                i46++;
                                i17 = i50;
                                j13 = j15;
                                jArr2 = jArr17;
                                iArr5 = iArr19;
                                jArr15 = jArr18;
                            }
                            int[] iArr20 = iArr5;
                            int i51 = i17;
                            j13 += c1982o2.f8505h[i51];
                            i17 = i51 + 1;
                            iArr3 = iArr6;
                            jArr2 = jArr2;
                            iArr13 = iArr4;
                            iArr15 = iArr20;
                            jArr15 = jArr15;
                            i44 = i49;
                            iArr14 = iArr18;
                        }
                        return new C1985r(c1982o, jArr15, iArr16, i44, jArr16, iArr17, C2500p0.m18445I0(j13, 1000000L, c1982o2.f8501d));
                    }
                } else {
                    i15 = i12;
                }
                iArr3 = iArr2;
                j2 = j;
                jArr4 = c1982o2.f8505h;
                if (jArr4.length != 1) {
                }
                if (c1982o2.f8499b != 1) {
                }
                int[] iArr132 = new int[jArr4.length];
                int[] iArr142 = new int[jArr4.length];
                jArr5 = (long[]) C2469f.m18567e(c1982o2.f8506i);
                i16 = 0;
                boolean z72 = false;
                int i422 = 0;
                int i432 = 0;
                while (true) {
                    jArr6 = c1982o2.f8505h;
                    if (i16 < jArr6.length) {
                    }
                    i16++;
                    jArr5 = jArr8;
                    i11 = i19;
                    jArr = jArr7;
                    iArr = iArr7;
                }
                long[] jArr142 = jArr;
                int[] iArr152 = iArr;
                int i442 = i11;
                i17 = 0;
                z4 = z72 | (i422 == i15);
                if (!z4) {
                }
                if (!z4) {
                }
                if (z4) {
                }
                if (!z4) {
                }
                long[] jArr162 = new long[i422];
                int i452 = 0;
                long j132 = 0;
                while (i17 < c1982o2.f8505h.length) {
                }
                return new C1985r(c1982o, jArr15, iArr16, i442, jArr162, iArr17, C2500p0.m18445I0(j132, 1000000L, c1982o2.f8501d));
            }
            c2461b04 = null;
        } else {
            i2 = 0;
        }
        i3 = -1;
        mo20319a = c1965e.mo20319a();
        String str3 = c1982o.f8503f.f10696l;
        if (mo20319a == -1) {
        }
        i4 = m18624H;
        i5 = m18624H2;
        z2 = false;
        if (!z2) {
        }
        long m18445I06 = C2500p0.m18445I0(j, 1000000L, c1982o2.f8500c);
        jArr3 = c1982o2.f8505h;
        if (jArr3 != null) {
        }
    }

    /* renamed from: v */
    private static C1963c m20325v(C2461b0 c2461b0, int i, int i2, String str, C1860t c1860t, boolean z) {
        int i3;
        c2461b0.m18616P(12);
        int m18601n = c2461b0.m18601n();
        C1963c c1963c = new C1963c(m18601n);
        for (int i4 = 0; i4 < m18601n; i4++) {
            int m18610e = c2461b0.m18610e();
            int m18601n2 = c2461b0.m18601n();
            C2469f.m18565g(m18601n2 > 0, "childAtomSize should be positive");
            int m18601n3 = c2461b0.m18601n();
            if (m18601n3 == 1635148593 || m18601n3 == 1635148595 || m18601n3 == 1701733238 || m18601n3 == 1831958048 || m18601n3 == 1836070006 || m18601n3 == 1752589105 || m18601n3 == 1751479857 || m18601n3 == 1932670515 || m18601n3 == 1987063864 || m18601n3 == 1987063865 || m18601n3 == 1635135537 || m18601n3 == 1685479798 || m18601n3 == 1685479729 || m18601n3 == 1685481573 || m18601n3 == 1685481521) {
                i3 = m18610e;
                m20347C(c2461b0, m18601n3, i3, m18601n2, i, i2, c1860t, c1963c, i4);
            } else if (m18601n3 == 1836069985 || m18601n3 == 1701733217 || m18601n3 == 1633889587 || m18601n3 == 1700998451 || m18601n3 == 1633889588 || m18601n3 == 1685353315 || m18601n3 == 1685353317 || m18601n3 == 1685353320 || m18601n3 == 1685353324 || m18601n3 == 1935764850 || m18601n3 == 1935767394 || m18601n3 == 1819304813 || m18601n3 == 1936684916 || m18601n3 == 1953984371 || m18601n3 == 778924082 || m18601n3 == 778924083 || m18601n3 == 1634492771 || m18601n3 == 1634492791 || m18601n3 == 1970037111 || m18601n3 == 1332770163 || m18601n3 == 1716281667) {
                i3 = m18610e;
                m20342e(c2461b0, m18601n3, m18610e, m18601n2, i, str, z, c1860t, c1963c, i4);
            } else {
                if (m18601n3 == 1414810956 || m18601n3 == 1954034535 || m18601n3 == 2004251764 || m18601n3 == 1937010800 || m18601n3 == 1664495672) {
                    m20324w(c2461b0, m18601n3, m18610e, m18601n2, i, str, c1963c);
                } else if (m18601n3 == 1835365492) {
                    m20333n(c2461b0, m18601n3, m18610e, i, c1963c);
                } else if (m18601n3 == 1667329389) {
                    c1963c.f8381b = new C2545v0.C2547b().m18032R(i).m18014e0("application/x-camera-motion").m18045E();
                }
                i3 = m18610e;
            }
            c2461b0.m18616P(i3 + m18601n2);
        }
        return c1963c;
    }

    /* renamed from: w */
    private static void m20324w(C2461b0 c2461b0, int i, int i2, int i3, int i4, String str, C1963c c1963c) {
        c2461b0.m18616P(i2 + 8 + 8);
        String str2 = "application/ttml+xml";
        AbstractC2758q abstractC2758q = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = (i3 - 8) - 8;
                byte[] bArr = new byte[i5];
                c2461b0.m18605j(bArr, 0, i5);
                abstractC2758q = AbstractC2758q.m17205q(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else if (i != 1664495672) {
                throw new IllegalStateException();
            } else {
                c1963c.f8383d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        c1963c.f8381b = new C2545v0.C2547b().m18032R(i4).m18014e0(str2).m18028V(str).m18006i0(j).m18030T(abstractC2758q).m18045E();
    }

    /* renamed from: x */
    private static C1966f m20323x(C2461b0 c2461b0) {
        boolean z;
        int i = 8;
        c2461b0.m18616P(8);
        int m20354c = AbstractC1957e.m20354c(c2461b0.m18601n());
        c2461b0.m18615Q(m20354c == 0 ? 8 : 16);
        int m18601n = c2461b0.m18601n();
        c2461b0.m18615Q(4);
        int m18610e = c2461b0.m18610e();
        if (m20354c == 0) {
            i = 4;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            } else if (c2461b0.m18611d()[m18610e + i3] != -1) {
                z = false;
                break;
            } else {
                i3++;
            }
        }
        long j = -9223372036854775807L;
        if (z) {
            c2461b0.m18615Q(i);
        } else {
            long m18626F = m20354c == 0 ? c2461b0.m18626F() : c2461b0.m18623I();
            if (m18626F != 0) {
                j = m18626F;
            }
        }
        c2461b0.m18615Q(16);
        int m18601n2 = c2461b0.m18601n();
        int m18601n3 = c2461b0.m18601n();
        c2461b0.m18615Q(4);
        int m18601n4 = c2461b0.m18601n();
        int m18601n5 = c2461b0.m18601n();
        if (m18601n2 == 0 && m18601n3 == 65536 && m18601n4 == -65536 && m18601n5 == 0) {
            i2 = 90;
        } else if (m18601n2 == 0 && m18601n3 == -65536 && m18601n4 == 65536 && m18601n5 == 0) {
            i2 = SubsamplingScaleImageView.ORIENTATION_270;
        } else if (m18601n2 == -65536 && m18601n3 == 0 && m18601n4 == 0 && m18601n5 == -65536) {
            i2 = 180;
        }
        return new C1966f(m18601n, j, i2);
    }

    /* renamed from: y */
    private static C1982o m20322y(AbstractC1957e.C1958a c1958a, AbstractC1957e.C1959b c1959b, long j, C1860t c1860t, boolean z, boolean z2) {
        AbstractC1957e.C1959b c1959b2;
        long j2;
        long[] jArr;
        long[] jArr2;
        AbstractC1957e.C1958a m20351f;
        Pair<long[], long[]> m20340g;
        AbstractC1957e.C1958a c1958a2 = (AbstractC1957e.C1958a) C2469f.m18567e(c1958a.m20351f(1835297121));
        int m20344c = m20344c(m20337j(((AbstractC1957e.C1959b) C2469f.m18567e(c1958a2.m20350g(1751411826))).f8369b));
        if (m20344c == -1) {
            return null;
        }
        C1966f m20323x = m20323x(((AbstractC1957e.C1959b) C2469f.m18567e(c1958a.m20350g(1953196132))).f8369b);
        long j3 = -9223372036854775807L;
        if (j == -9223372036854775807L) {
            c1959b2 = c1959b;
            j2 = m20323x.f8393b;
        } else {
            c1959b2 = c1959b;
            j2 = j;
        }
        long m20332o = m20332o(c1959b2.f8369b);
        if (j2 != -9223372036854775807L) {
            j3 = C2500p0.m18445I0(j2, 1000000L, m20332o);
        }
        long j4 = j3;
        Pair<Long, String> m20335l = m20335l(((AbstractC1957e.C1959b) C2469f.m18567e(c1958a2.m20350g(1835296868))).f8369b);
        C1963c m20325v = m20325v(((AbstractC1957e.C1959b) C2469f.m18567e(((AbstractC1957e.C1958a) C2469f.m18567e(((AbstractC1957e.C1958a) C2469f.m18567e(c1958a2.m20351f(1835626086))).m20351f(1937007212))).m20350g(1937011556))).f8369b, m20323x.f8392a, m20323x.f8394c, (String) m20335l.second, c1860t, z2);
        if (z || (m20351f = c1958a.m20351f(1701082227)) == null || (m20340g = m20340g(m20351f)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            jArr2 = (long[]) m20340g.second;
            jArr = (long[]) m20340g.first;
        }
        if (m20325v.f8381b != null) {
            return new C1982o(m20323x.f8392a, m20344c, ((Long) m20335l.first).longValue(), m20332o, j4, m20325v.f8381b, m20325v.f8383d, m20325v.f8380a, m20325v.f8382c, jArr, jArr2);
        }
        return null;
    }

    /* renamed from: z */
    public static List<C1985r> m20321z(AbstractC1957e.C1958a c1958a, C2080u c2080u, long j, C1860t c1860t, boolean z, boolean z2, AbstractC2667e<C1982o, C1982o> abstractC2667e) {
        C1982o apply;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c1958a.f8368d.size(); i++) {
            AbstractC1957e.C1958a c1958a2 = c1958a.f8368d.get(i);
            if (c1958a2.f8365a == 1953653099 && (apply = abstractC2667e.apply(m20322y(c1958a2, (AbstractC1957e.C1959b) C2469f.m18567e(c1958a.m20350g(1836476516)), j, c1860t, z, z2))) != null) {
                arrayList.add(m20326u(apply, (AbstractC1957e.C1958a) C2469f.m18567e(((AbstractC1957e.C1958a) C2469f.m18567e(((AbstractC1957e.C1958a) C2469f.m18567e(c1958a2.m20351f(1835297121))).m20351f(1835626086))).m20351f(1937007212)), c2080u));
            }
        }
        return arrayList;
    }
}

package p063c.p118i.p119a.p120a.p129i2.p136k0;

import android.util.Pair;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.video.C4612j;
import com.google.android.exoplayer2.video.C4615l;
import com.google.android.exoplayer2.video.C4621o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1693e0;
import p063c.p118i.p119a.p120a.p122c2.C1704k;
import p063c.p118i.p119a.p120a.p122c2.C1708l;
import p063c.p118i.p119a.p120a.p122c2.C1711m;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p129i2.C2056u;
import p063c.p118i.p119a.p120a.p129i2.p136k0.AbstractC1933e;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1944h;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2165b;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2173e;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2458i;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import p063c.p118i.p182b.p183a.AbstractC2643e;
import p063c.p118i.p182b.p184b.AbstractC2734q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.k0.f */
/* loaded from: classes.dex */
public final class C1936f {

    /* renamed from: a */
    private static final byte[] f8342a = C2476p0.m17384j0("OpusHead");

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.f$a */
    /* loaded from: classes.dex */
    public static final class C1937a {

        /* renamed from: a */
        public final int f8343a;

        /* renamed from: b */
        public int f8344b;

        /* renamed from: c */
        public int f8345c;

        /* renamed from: d */
        public long f8346d;

        /* renamed from: e */
        private final boolean f8347e;

        /* renamed from: f */
        private final C2437b0 f8348f;

        /* renamed from: g */
        private final C2437b0 f8349g;

        /* renamed from: h */
        private int f8350h;

        /* renamed from: i */
        private int f8351i;

        public C1937a(C2437b0 c2437b0, C2437b0 c2437b02, boolean z) {
            this.f8349g = c2437b0;
            this.f8348f = c2437b02;
            this.f8347e = z;
            c2437b02.m17609P(12);
            this.f8343a = c2437b02.m17617H();
            c2437b0.m17609P(12);
            this.f8351i = c2437b0.m17617H();
            C2445f.m17558g(c2437b0.m17594n() != 1 ? false : true, "first_chunk must be 1");
            this.f8344b = -1;
        }

        /* renamed from: a */
        public boolean m19313a() {
            int i = this.f8344b + 1;
            this.f8344b = i;
            if (i == this.f8343a) {
                return false;
            }
            this.f8346d = this.f8347e ? this.f8348f.m17616I() : this.f8348f.m17619F();
            if (this.f8344b == this.f8350h) {
                this.f8345c = this.f8349g.m17617H();
                this.f8349g.m17608Q(4);
                int i2 = this.f8351i - 1;
                this.f8351i = i2;
                this.f8350h = i2 > 0 ? this.f8349g.m17617H() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC1938b {
        /* renamed from: a */
        int mo19312a();

        /* renamed from: b */
        int mo19311b();

        /* renamed from: c */
        int mo19310c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.f$c */
    /* loaded from: classes.dex */
    public static final class C1939c {

        /* renamed from: a */
        public final C1959p[] f8352a;

        /* renamed from: b */
        public C2521v0 f8353b;

        /* renamed from: c */
        public int f8354c;

        /* renamed from: d */
        public int f8355d = 0;

        public C1939c(int i) {
            this.f8352a = new C1959p[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.i2.k0.f$d */
    /* loaded from: classes.dex */
    public static final class C1940d implements AbstractC1938b {

        /* renamed from: a */
        private final int f8356a;

        /* renamed from: b */
        private final int f8357b;

        /* renamed from: c */
        private final C2437b0 f8358c;

        public C1940d(AbstractC1933e.C1935b c1935b, C2521v0 c2521v0) {
            C2437b0 c2437b0 = c1935b.f8341b;
            this.f8358c = c2437b0;
            c2437b0.m17609P(12);
            int m17617H = c2437b0.m17617H();
            if ("audio/raw".equals(c2521v0.f10668l)) {
                int m17402a0 = C2476p0.m17402a0(c2521v0.f10651A, c2521v0.f10681y);
                if (m17617H == 0 || m17617H % m17402a0 != 0) {
                    StringBuilder sb = new StringBuilder(88);
                    sb.append("Audio sample size mismatch. stsd sample size: ");
                    sb.append(m17402a0);
                    sb.append(", stsz sample size: ");
                    sb.append(m17617H);
                    C2485u.m17296h("AtomParsers", sb.toString());
                    m17617H = m17402a0;
                }
            }
            this.f8356a = m17617H == 0 ? -1 : m17617H;
            this.f8357b = c2437b0.m17617H();
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1936f.AbstractC1938b
        /* renamed from: a */
        public int mo19312a() {
            return this.f8356a;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1936f.AbstractC1938b
        /* renamed from: b */
        public int mo19311b() {
            return this.f8357b;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1936f.AbstractC1938b
        /* renamed from: c */
        public int mo19310c() {
            int i = this.f8356a;
            return i == -1 ? this.f8358c.m17617H() : i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.i2.k0.f$e */
    /* loaded from: classes.dex */
    public static final class C1941e implements AbstractC1938b {

        /* renamed from: a */
        private final C2437b0 f8359a;

        /* renamed from: b */
        private final int f8360b;

        /* renamed from: c */
        private final int f8361c;

        /* renamed from: d */
        private int f8362d;

        /* renamed from: e */
        private int f8363e;

        public C1941e(AbstractC1933e.C1935b c1935b) {
            C2437b0 c2437b0 = c1935b.f8341b;
            this.f8359a = c2437b0;
            c2437b0.m17609P(12);
            this.f8361c = c2437b0.m17617H() & 255;
            this.f8360b = c2437b0.m17617H();
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1936f.AbstractC1938b
        /* renamed from: a */
        public int mo19312a() {
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1936f.AbstractC1938b
        /* renamed from: b */
        public int mo19311b() {
            return this.f8360b;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1936f.AbstractC1938b
        /* renamed from: c */
        public int mo19310c() {
            int i = this.f8361c;
            if (i == 8) {
                return this.f8359a.m17621D();
            }
            if (i == 16) {
                return this.f8359a.m17615J();
            }
            int i2 = this.f8362d;
            this.f8362d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f8363e & 15;
            }
            int m17621D = this.f8359a.m17621D();
            this.f8363e = m17621D;
            return (m17621D & 240) >> 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.f$f */
    /* loaded from: classes.dex */
    public static final class C1942f {

        /* renamed from: a */
        private final int f8364a;

        /* renamed from: b */
        private final long f8365b;

        /* renamed from: c */
        private final int f8366c;

        public C1942f(int i, long j, int i2) {
            this.f8364a = i;
            this.f8365b = j;
            this.f8366c = i2;
        }
    }

    /* renamed from: A */
    public static Pair<C2110a, C2110a> m19342A(AbstractC1933e.C1935b c1935b) {
        C2437b0 c2437b0 = c1935b.f8341b;
        c2437b0.m17609P(8);
        C2110a c2110a = null;
        C2110a c2110a2 = null;
        while (c2437b0.m17607a() >= 8) {
            int m17603e = c2437b0.m17603e();
            int m17594n = c2437b0.m17594n();
            int m17594n2 = c2437b0.m17594n();
            if (m17594n2 == 1835365473) {
                c2437b0.m17609P(m17603e);
                c2110a = m19341B(c2437b0, m17603e + m17594n);
            } else if (m17594n2 == 1936553057) {
                c2437b0.m17609P(m17603e);
                c2110a2 = m19320t(c2437b0, m17603e + m17594n);
            }
            c2437b0.m17609P(m17603e + m17594n);
        }
        return Pair.create(c2110a, c2110a2);
    }

    /* renamed from: B */
    private static C2110a m19341B(C2437b0 c2437b0, int i) {
        c2437b0.m17608Q(8);
        m19336d(c2437b0);
        while (c2437b0.m17603e() < i) {
            int m17603e = c2437b0.m17603e();
            int m17594n = c2437b0.m17594n();
            if (c2437b0.m17594n() == 1768715124) {
                c2437b0.m17609P(m17603e);
                return m19329k(c2437b0, m17603e + m17594n);
            }
            c2437b0.m17609P(m17603e + m17594n);
        }
        return null;
    }

    /* renamed from: C */
    private static void m19340C(C2437b0 c2437b0, int i, int i2, int i3, int i4, int i5, C1836t c1836t, C1939c c1939c, int i6) {
        C1836t c1836t2;
        List<byte[]> list;
        String str;
        List<byte[]> list2;
        String str2;
        String str3;
        int i7 = i2;
        int i8 = i3;
        C1836t c1836t3 = c1836t;
        c2437b0.m17609P(i7 + 8 + 8);
        c2437b0.m17608Q(16);
        int m17615J = c2437b0.m17615J();
        int m17615J2 = c2437b0.m17615J();
        c2437b0.m17608Q(50);
        int m17603e = c2437b0.m17603e();
        String str4 = null;
        int i9 = i;
        if (i9 == 1701733238) {
            Pair<Integer, C1959p> m19322r = m19322r(c2437b0, i7, i8);
            if (m19322r != null) {
                i9 = ((Integer) m19322r.first).intValue();
                c1836t3 = c1836t3 == null ? null : c1836t3.m19658D(((C1959p) m19322r.second).f8482b);
                c1939c.f8352a[i6] = (C1959p) m19322r.second;
            }
            c2437b0.m17609P(m17603e);
        }
        List<byte[]> list3 = null;
        String str5 = i9 == 1831958048 ? "video/mpeg" : null;
        int i10 = -1;
        float f = 1.0f;
        boolean z = false;
        byte[] bArr = null;
        while (true) {
            if (m17603e - i7 >= i8) {
                c1836t2 = c1836t3;
                list = list3;
                break;
            }
            c2437b0.m17609P(m17603e);
            int m17603e2 = c2437b0.m17603e();
            c1836t2 = c1836t3;
            int m17594n = c2437b0.m17594n();
            if (m17594n == 0) {
                list = list3;
                if (c2437b0.m17603e() - i7 == i8) {
                    break;
                }
            } else {
                list = list3;
            }
            C2445f.m17558g(m17594n > 0, "childAtomSize should be positive");
            int m17594n2 = c2437b0.m17594n();
            if (m17594n2 == 1635148611) {
                C2445f.m17559f(str5 == null);
                c2437b0.m17609P(m17603e2 + 8);
                C4612j m10918b = C4612j.m10918b(c2437b0);
                list2 = m10918b.f17692a;
                c1939c.f8354c = m10918b.f17693b;
                if (!z) {
                    f = m10918b.f17696e;
                }
                str2 = m10918b.f17697f;
                str3 = "video/avc";
            } else if (m17594n2 == 1752589123) {
                C2445f.m17559f(str5 == null);
                c2437b0.m17609P(m17603e2 + 8);
                C4621o m10893a = C4621o.m10893a(c2437b0);
                list2 = m10893a.f17730a;
                c1939c.f8354c = m10893a.f17731b;
                str2 = m10893a.f17732c;
                str3 = "video/hevc";
            } else {
                if (m17594n2 == 1685480259 || m17594n2 == 1685485123) {
                    C4615l m10915a = C4615l.m10915a(c2437b0);
                    if (m10915a != null) {
                        str4 = m10915a.f17705c;
                        str5 = "video/dolby-vision";
                    }
                } else {
                    if (m17594n2 == 1987076931) {
                        C2445f.m17559f(str5 == null);
                        str = i9 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    } else if (m17594n2 == 1635135811) {
                        C2445f.m17559f(str5 == null);
                        str = "video/av01";
                    } else if (m17594n2 == 1681012275) {
                        C2445f.m17559f(str5 == null);
                        str = "video/3gpp";
                    } else {
                        if (m17594n2 == 1702061171) {
                            C2445f.m17559f(str5 == null);
                            Pair<String, byte[]> m19332h = m19332h(c2437b0, m17603e2);
                            String str6 = (String) m19332h.first;
                            byte[] bArr2 = (byte[]) m19332h.second;
                            list3 = bArr2 != null ? AbstractC2734q.m16198q(bArr2) : list;
                            str5 = str6;
                        } else if (m17594n2 == 1885434736) {
                            list3 = list;
                            f = m19324p(c2437b0, m17603e2);
                            z = true;
                        } else if (m17594n2 == 1937126244) {
                            list3 = list;
                            bArr = m19323q(c2437b0, m17603e2, m17594n);
                        } else if (m17594n2 == 1936995172) {
                            int m17621D = c2437b0.m17621D();
                            c2437b0.m17608Q(3);
                            if (m17621D == 0) {
                                int m17621D2 = c2437b0.m17621D();
                                if (m17621D2 == 0) {
                                    list3 = list;
                                    i10 = 0;
                                } else if (m17621D2 == 1) {
                                    list3 = list;
                                    i10 = 1;
                                } else if (m17621D2 == 2) {
                                    list3 = list;
                                    i10 = 2;
                                } else if (m17621D2 == 3) {
                                    list3 = list;
                                    i10 = 3;
                                }
                            }
                        }
                        m17603e += m17594n;
                        i7 = i2;
                        i8 = i3;
                        c1836t3 = c1836t2;
                    }
                    list3 = list;
                    str5 = str;
                    m17603e += m17594n;
                    i7 = i2;
                    i8 = i3;
                    c1836t3 = c1836t2;
                }
                list3 = list;
                m17603e += m17594n;
                i7 = i2;
                i8 = i3;
                c1836t3 = c1836t2;
            }
            list3 = list2;
            str5 = str3;
            str4 = str2;
            m17603e += m17594n;
            i7 = i2;
            i8 = i3;
            c1836t3 = c1836t2;
        }
        if (str5 == null) {
            return;
        }
        c1939c.f8353b = new C2521v0.C2523b().m17025R(i4).m17007e0(str5).m17034I(str4).m16997j0(m17615J).m17026Q(m17615J2).m17015a0(f).m17009d0(i5).m17013b0(bArr).m17001h0(i10).m17023T(list).m17031L(c1836t2).m17038E();
    }

    /* renamed from: a */
    private static boolean m19339a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[C2476p0.m17371q(4, 0, length)] && jArr[C2476p0.m17371q(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    /* renamed from: b */
    private static int m19338b(C2437b0 c2437b0, int i, int i2) {
        int m17603e = c2437b0.m17603e();
        while (m17603e - i < i2) {
            c2437b0.m17609P(m17603e);
            int m17594n = c2437b0.m17594n();
            C2445f.m17558g(m17594n > 0, "childAtomSize should be positive");
            if (c2437b0.m17594n() == 1702061171) {
                return m17603e;
            }
            m17603e += m17594n;
        }
        return -1;
    }

    /* renamed from: c */
    private static int m19337c(int i) {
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
    public static void m19336d(C2437b0 c2437b0) {
        int m17603e = c2437b0.m17603e();
        c2437b0.m17608Q(4);
        if (c2437b0.m17594n() != 1751411826) {
            m17603e += 4;
        }
        c2437b0.m17609P(m17603e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0136  */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m19335e(C2437b0 c2437b0, int i, int i2, int i3, int i4, String str, boolean z, C1836t c1836t, C1939c c1939c, int i5) {
        int i6;
        int i7;
        int i8;
        C1836t c1836t2;
        int i9;
        int i10;
        C2521v0 m17038E;
        int i11 = i2;
        int i12 = i3;
        c2437b0.m17609P(i11 + 8 + 8);
        if (z) {
            i6 = c2437b0.m17615J();
            c2437b0.m17608Q(6);
        } else {
            c2437b0.m17608Q(8);
            i6 = 0;
        }
        boolean z2 = true;
        if (i6 == 0 || i6 == 1) {
            int m17615J = c2437b0.m17615J();
            c2437b0.m17608Q(6);
            int m17620E = c2437b0.m17620E();
            if (i6 == 1) {
                c2437b0.m17608Q(16);
            }
            i7 = m17620E;
            i8 = m17615J;
        } else if (i6 != 2) {
            return;
        } else {
            c2437b0.m17608Q(16);
            i7 = (int) Math.round(c2437b0.m17596l());
            i8 = c2437b0.m17617H();
            c2437b0.m17608Q(20);
        }
        int m17603e = c2437b0.m17603e();
        int i13 = i;
        if (i13 == 1701733217) {
            Pair<Integer, C1959p> m19322r = m19322r(c2437b0, i11, i12);
            if (m19322r != null) {
                i13 = ((Integer) m19322r.first).intValue();
                c1836t2 = c1836t == null ? null : c1836t.m19658D(((C1959p) m19322r.second).f8482b);
                c1939c.f8352a[i5] = (C1959p) m19322r.second;
            } else {
                c1836t2 = c1836t;
            }
            c2437b0.m17609P(m17603e);
        } else {
            c1836t2 = c1836t;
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
            AbstractC2734q abstractC2734q = null;
            while (m17603e - i11 < i12) {
                c2437b0.m17609P(m17603e);
                int m17594n = c2437b0.m17594n();
                if (m17594n <= 0) {
                    z2 = false;
                }
                C2445f.m17558g(z2, "childAtomSize should be positive");
                int m17594n2 = c2437b0.m17594n();
                if (m17594n2 == 1702061171) {
                    z2 = true;
                    i10 = 1702061171;
                } else if (!z || m17594n2 != 2002876005) {
                    if (m17594n2 == 1684103987) {
                        c2437b0.m17609P(m17603e + 8);
                        m17038E = C1708l.m20101c(c2437b0, Integer.toString(i4), str, c1836t2);
                    } else if (m17594n2 == 1684366131) {
                        c2437b0.m17609P(m17603e + 8);
                        m17038E = C1708l.m20097g(c2437b0, Integer.toString(i4), str, c1836t2);
                    } else if (m17594n2 == 1684103988) {
                        c2437b0.m17609P(m17603e + 8);
                        m17038E = C1711m.m20093b(c2437b0, Integer.toString(i4), str, c1836t2);
                    } else if (m17594n2 == 1684305011) {
                        m17038E = new C2521v0.C2523b().m17025R(i4).m17007e0(str3).m17035H(i8).m17005f0(i7).m17031L(c1836t2).m17021V(str).m17038E();
                    } else {
                        if (m17594n2 == 1682927731) {
                            int i14 = m17594n - 8;
                            byte[] bArr = f8342a;
                            byte[] copyOf = Arrays.copyOf(bArr, bArr.length + i14);
                            c2437b0.m17609P(m17603e + 8);
                            c2437b0.m17598j(copyOf, bArr.length, i14);
                            abstractC2734q = C1693e0.m20157a(copyOf);
                            z2 = true;
                        } else if (m17594n2 == 1684425825) {
                            int i15 = m17594n - 12;
                            byte[] bArr2 = new byte[i15 + 4];
                            bArr2[0] = 102;
                            z2 = true;
                            bArr2[1] = 76;
                            bArr2[2] = 97;
                            bArr2[3] = 67;
                            c2437b0.m17609P(m17603e + 12);
                            c2437b0.m17598j(bArr2, 4, i15);
                            abstractC2734q = AbstractC2734q.m16198q(bArr2);
                        } else {
                            z2 = true;
                            if (m17594n2 == 1634492771) {
                                int i16 = m17594n - 12;
                                byte[] bArr3 = new byte[i16];
                                c2437b0.m17609P(m17603e + 12);
                                c2437b0.m17598j(bArr3, 0, i16);
                                Pair<Integer, Integer> m17520g = C2458i.m17520g(bArr3);
                                i7 = ((Integer) m17520g.first).intValue();
                                int intValue = ((Integer) m17520g.second).intValue();
                                abstractC2734q = AbstractC2734q.m16198q(bArr3);
                                i8 = intValue;
                            }
                        }
                        m17603e += m17594n;
                        i11 = i2;
                        i12 = i3;
                    }
                    c1939c.f8353b = m17038E;
                    z2 = true;
                    m17603e += m17594n;
                    i11 = i2;
                    i12 = i3;
                } else {
                    i10 = 1702061171;
                    z2 = true;
                }
                int m19338b = m17594n2 == i10 ? m17603e : m19338b(c2437b0, m17603e, m17594n);
                if (m19338b != -1) {
                    Pair<String, byte[]> m19332h = m19332h(c2437b0, m19338b);
                    str3 = (String) m19332h.first;
                    byte[] bArr4 = (byte[]) m19332h.second;
                    if (bArr4 != null) {
                        if ("audio/mp4a-latm".equals(str3)) {
                            C1704k.C1706b m20106g = C1704k.m20106g(bArr4);
                            i7 = m20106g.f7488a;
                            i8 = m20106g.f7489b;
                            str4 = m20106g.f7490c;
                        }
                        abstractC2734q = AbstractC2734q.m16198q(bArr4);
                    }
                }
                m17603e += m17594n;
                i11 = i2;
                i12 = i3;
            }
            if (c1939c.f8353b == null || str3 == null) {
            }
            c1939c.f8353b = new C2521v0.C2523b().m17025R(i4).m17007e0(str3).m17034I(str4).m17035H(i8).m17005f0(i7).m17018Y(i9).m17023T(abstractC2734q).m17031L(c1836t2).m17021V(str).m17038E();
            return;
        } else {
            str2 = "audio/amr-wb";
        }
        i9 = -1;
        String str32 = str2;
        String str42 = null;
        AbstractC2734q abstractC2734q2 = null;
        while (m17603e - i11 < i12) {
        }
        if (c1939c.f8353b == null) {
        }
    }

    /* renamed from: f */
    static Pair<Integer, C1959p> m19334f(C2437b0 c2437b0, int i, int i2) {
        int i3 = i + 8;
        boolean z = false;
        String str = null;
        Integer num = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            c2437b0.m17609P(i3);
            int m17594n = c2437b0.m17594n();
            int m17594n2 = c2437b0.m17594n();
            if (m17594n2 == 1718775137) {
                num = Integer.valueOf(c2437b0.m17594n());
            } else if (m17594n2 == 1935894637) {
                c2437b0.m17608Q(4);
                str = c2437b0.m17624A(4);
            } else if (m17594n2 == 1935894633) {
                i4 = i3;
                i5 = m17594n;
            }
            i3 += m17594n;
        }
        if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
            C2445f.m17556i(num, "frma atom is mandatory");
            if (i4 != -1) {
                z = true;
            }
            C2445f.m17558g(z, "schi atom is mandatory");
            return Pair.create(num, (C1959p) C2445f.m17556i(m19321s(c2437b0, i4, i5, str), "tenc atom is mandatory"));
        }
        return null;
    }

    /* renamed from: g */
    private static Pair<long[], long[]> m19333g(AbstractC1933e.C1934a c1934a) {
        AbstractC1933e.C1935b m19343g = c1934a.m19343g(1701606260);
        if (m19343g == null) {
            return null;
        }
        C2437b0 c2437b0 = m19343g.f8341b;
        c2437b0.m17609P(8);
        int m19347c = AbstractC1933e.m19347c(c2437b0.m17594n());
        int m17617H = c2437b0.m17617H();
        long[] jArr = new long[m17617H];
        long[] jArr2 = new long[m17617H];
        for (int i = 0; i < m17617H; i++) {
            jArr[i] = m19347c == 1 ? c2437b0.m17616I() : c2437b0.m17619F();
            jArr2[i] = m19347c == 1 ? c2437b0.m17585w() : c2437b0.m17594n();
            if (c2437b0.m17582z() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            c2437b0.m17608Q(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: h */
    private static Pair<String, byte[]> m19332h(C2437b0 c2437b0, int i) {
        c2437b0.m17609P(i + 8 + 4);
        c2437b0.m17608Q(1);
        m19331i(c2437b0);
        c2437b0.m17608Q(2);
        int m17621D = c2437b0.m17621D();
        if ((m17621D & 128) != 0) {
            c2437b0.m17608Q(2);
        }
        if ((m17621D & 64) != 0) {
            c2437b0.m17608Q(c2437b0.m17615J());
        }
        if ((m17621D & 32) != 0) {
            c2437b0.m17608Q(2);
        }
        c2437b0.m17608Q(1);
        m19331i(c2437b0);
        String m17280h = C2488x.m17280h(c2437b0.m17621D());
        if ("audio/mpeg".equals(m17280h) || "audio/vnd.dts".equals(m17280h) || "audio/vnd.dts.hd".equals(m17280h)) {
            return Pair.create(m17280h, null);
        }
        c2437b0.m17608Q(12);
        c2437b0.m17608Q(1);
        int m19331i = m19331i(c2437b0);
        byte[] bArr = new byte[m19331i];
        c2437b0.m17598j(bArr, 0, m19331i);
        return Pair.create(m17280h, bArr);
    }

    /* renamed from: i */
    private static int m19331i(C2437b0 c2437b0) {
        int m17621D = c2437b0.m17621D();
        int i = m17621D & 127;
        while ((m17621D & 128) == 128) {
            m17621D = c2437b0.m17621D();
            i = (i << 7) | (m17621D & 127);
        }
        return i;
    }

    /* renamed from: j */
    private static int m19330j(C2437b0 c2437b0) {
        c2437b0.m17609P(16);
        return c2437b0.m17594n();
    }

    /* renamed from: k */
    private static C2110a m19329k(C2437b0 c2437b0, int i) {
        c2437b0.m17608Q(8);
        ArrayList arrayList = new ArrayList();
        while (c2437b0.m17603e() < i) {
            C2110a.AbstractC2112b m19252c = C1950j.m19252c(c2437b0);
            if (m19252c != null) {
                arrayList.add(m19252c);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C2110a(arrayList);
    }

    /* renamed from: l */
    private static Pair<Long, String> m19328l(C2437b0 c2437b0) {
        int i = 8;
        c2437b0.m17609P(8);
        int m19347c = AbstractC1933e.m19347c(c2437b0.m17594n());
        c2437b0.m17608Q(m19347c == 0 ? 8 : 16);
        long m17619F = c2437b0.m17619F();
        if (m19347c == 0) {
            i = 4;
        }
        c2437b0.m17608Q(i);
        int m17615J = c2437b0.m17615J();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((m17615J >> 10) & 31) + 96));
        sb.append((char) (((m17615J >> 5) & 31) + 96));
        sb.append((char) ((m17615J & 31) + 96));
        return Pair.create(Long.valueOf(m17619F), sb.toString());
    }

    /* renamed from: m */
    public static C2110a m19327m(AbstractC1933e.C1934a c1934a) {
        AbstractC1933e.C1935b m19343g = c1934a.m19343g(1751411826);
        AbstractC1933e.C1935b m19343g2 = c1934a.m19343g(1801812339);
        AbstractC1933e.C1935b m19343g3 = c1934a.m19343g(1768715124);
        if (m19343g == null || m19343g2 == null || m19343g3 == null || m19330j(m19343g.f8341b) != 1835299937) {
            return null;
        }
        C2437b0 c2437b0 = m19343g2.f8341b;
        c2437b0.m17609P(12);
        int m17594n = c2437b0.m17594n();
        String[] strArr = new String[m17594n];
        for (int i = 0; i < m17594n; i++) {
            int m17594n2 = c2437b0.m17594n();
            c2437b0.m17608Q(4);
            strArr[i] = c2437b0.m17624A(m17594n2 - 8);
        }
        C2437b0 c2437b02 = m19343g3.f8341b;
        c2437b02.m17609P(8);
        ArrayList arrayList = new ArrayList();
        while (c2437b02.m17607a() > 8) {
            int m17603e = c2437b02.m17603e();
            int m17594n3 = c2437b02.m17594n();
            int m17594n4 = c2437b02.m17594n() - 1;
            if (m17594n4 < 0 || m17594n4 >= m17594n) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(m17594n4);
                C2485u.m17296h("AtomParsers", sb.toString());
            } else {
                C2165b m19249f = C1950j.m19249f(c2437b02, m17603e + m17594n3, strArr[m17594n4]);
                if (m19249f != null) {
                    arrayList.add(m19249f);
                }
            }
            c2437b02.m17609P(m17603e + m17594n3);
        }
        if (!arrayList.isEmpty()) {
            return new C2110a(arrayList);
        }
        return null;
    }

    /* renamed from: n */
    private static void m19326n(C2437b0 c2437b0, int i, int i2, int i3, C1939c c1939c) {
        c2437b0.m17609P(i2 + 8 + 8);
        if (i == 1835365492) {
            c2437b0.m17584x();
            String m17584x = c2437b0.m17584x();
            if (m17584x == null) {
                return;
            }
            c1939c.f8353b = new C2521v0.C2523b().m17025R(i3).m17007e0(m17584x).m17038E();
        }
    }

    /* renamed from: o */
    private static long m19325o(C2437b0 c2437b0) {
        int i = 8;
        c2437b0.m17609P(8);
        if (AbstractC1933e.m19347c(c2437b0.m17594n()) != 0) {
            i = 16;
        }
        c2437b0.m17608Q(i);
        return c2437b0.m17619F();
    }

    /* renamed from: p */
    private static float m19324p(C2437b0 c2437b0, int i) {
        c2437b0.m17609P(i + 8);
        return c2437b0.m17617H() / c2437b0.m17617H();
    }

    /* renamed from: q */
    private static byte[] m19323q(C2437b0 c2437b0, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            c2437b0.m17609P(i3);
            int m17594n = c2437b0.m17594n();
            if (c2437b0.m17594n() == 1886547818) {
                return Arrays.copyOfRange(c2437b0.m17604d(), i3, m17594n + i3);
            }
            i3 += m17594n;
        }
        return null;
    }

    /* renamed from: r */
    private static Pair<Integer, C1959p> m19322r(C2437b0 c2437b0, int i, int i2) {
        Pair<Integer, C1959p> m19334f;
        int m17603e = c2437b0.m17603e();
        while (m17603e - i < i2) {
            c2437b0.m17609P(m17603e);
            int m17594n = c2437b0.m17594n();
            C2445f.m17558g(m17594n > 0, "childAtomSize should be positive");
            if (c2437b0.m17594n() == 1936289382 && (m19334f = m19334f(c2437b0, m17603e, m17594n)) != null) {
                return m19334f;
            }
            m17603e += m17594n;
        }
        return null;
    }

    /* renamed from: s */
    private static C1959p m19321s(C2437b0 c2437b0, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i < i2) {
                c2437b0.m17609P(i5);
                int m17594n = c2437b0.m17594n();
                if (c2437b0.m17594n() == 1952804451) {
                    int m19347c = AbstractC1933e.m19347c(c2437b0.m17594n());
                    c2437b0.m17608Q(1);
                    if (m19347c == 0) {
                        c2437b0.m17608Q(1);
                        i4 = 0;
                        i3 = 0;
                    } else {
                        int m17621D = c2437b0.m17621D();
                        i3 = m17621D & 15;
                        i4 = (m17621D & 240) >> 4;
                    }
                    boolean z = c2437b0.m17621D() == 1;
                    int m17621D2 = c2437b0.m17621D();
                    byte[] bArr2 = new byte[16];
                    c2437b0.m17598j(bArr2, 0, 16);
                    if (z && m17621D2 == 0) {
                        int m17621D3 = c2437b0.m17621D();
                        bArr = new byte[m17621D3];
                        c2437b0.m17598j(bArr, 0, m17621D3);
                    }
                    return new C1959p(z, str, m17621D2, bArr2, i4, i3, bArr);
                }
                i5 += m17594n;
            } else {
                return null;
            }
        }
    }

    /* renamed from: t */
    private static C2110a m19320t(C2437b0 c2437b0, int i) {
        c2437b0.m17608Q(12);
        while (c2437b0.m17603e() < i) {
            int m17603e = c2437b0.m17603e();
            int m17594n = c2437b0.m17594n();
            if (c2437b0.m17594n() == 1935766900) {
                if (m17594n < 14) {
                    return null;
                }
                c2437b0.m17608Q(5);
                int m17621D = c2437b0.m17621D();
                if (m17621D != 12 && m17621D != 13) {
                    return null;
                }
                float f = m17621D == 12 ? 240.0f : 120.0f;
                c2437b0.m17608Q(1);
                return new C2110a(new C2173e(f, c2437b0.m17621D()));
            }
            c2437b0.m17609P(m17603e + m17594n);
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
    private static C1961r m19319u(C1958o c1958o, AbstractC1933e.C1934a c1934a, C2056u c2056u) {
        AbstractC1938b c1941e;
        boolean z;
        int i;
        int i2;
        int i3;
        int mo19312a;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        C1958o c1958o2;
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
        AbstractC1933e.C1935b m19343g = c1934a.m19343g(1937011578);
        if (m19343g != null) {
            c1941e = new C1940d(m19343g, c1958o.f8475f);
        } else {
            AbstractC1933e.C1935b m19343g2 = c1934a.m19343g(1937013298);
            if (m19343g2 == null) {
                throw new C1852h1("Track has no sample table size information");
            }
            c1941e = new C1941e(m19343g2);
        }
        int mo19311b = c1941e.mo19311b();
        if (mo19311b == 0) {
            return new C1961r(c1958o, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        AbstractC1933e.C1935b m19343g3 = c1934a.m19343g(1937007471);
        if (m19343g3 == null) {
            m19343g3 = (AbstractC1933e.C1935b) C2445f.m17560e(c1934a.m19343g(1668232756));
            z = true;
        } else {
            z = false;
        }
        C2437b0 c2437b0 = m19343g3.f8341b;
        C2437b0 c2437b02 = ((AbstractC1933e.C1935b) C2445f.m17560e(c1934a.m19343g(1937011555))).f8341b;
        C2437b0 c2437b03 = ((AbstractC1933e.C1935b) C2445f.m17560e(c1934a.m19343g(1937011827))).f8341b;
        AbstractC1933e.C1935b m19343g4 = c1934a.m19343g(1937011571);
        C2437b0 c2437b04 = m19343g4 != null ? m19343g4.f8341b : null;
        AbstractC1933e.C1935b m19343g5 = c1934a.m19343g(1668576371);
        C2437b0 c2437b05 = m19343g5 != null ? m19343g5.f8341b : null;
        C1937a c1937a = new C1937a(c2437b02, c2437b0, z);
        c2437b03.m17609P(12);
        int m17617H = c2437b03.m17617H() - 1;
        int m17617H2 = c2437b03.m17617H();
        int m17617H3 = c2437b03.m17617H();
        if (c2437b05 != null) {
            c2437b05.m17609P(12);
            i = c2437b05.m17617H();
        } else {
            i = 0;
        }
        if (c2437b04 != null) {
            c2437b04.m17609P(12);
            i2 = c2437b04.m17617H();
            if (i2 > 0) {
                i3 = c2437b04.m17617H() - 1;
                mo19312a = c1941e.mo19312a();
                String str = c1958o.f8475f.f10668l;
                if (mo19312a == -1 && (("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && m17617H == 0 && i == 0 && i2 == 0)) {
                    i4 = m17617H;
                    i5 = m17617H2;
                    z2 = true;
                } else {
                    i4 = m17617H;
                    i5 = m17617H2;
                    z2 = false;
                }
                if (!z2) {
                    int i20 = c1937a.f8343a;
                    long[] jArr9 = new long[i20];
                    int[] iArr8 = new int[i20];
                    while (c1937a.m19313a()) {
                        int i21 = c1937a.f8344b;
                        jArr9[i21] = c1937a.f8346d;
                        iArr8[i21] = c1937a.f8345c;
                    }
                    C1944h.C1946b m19306a = C1944h.m19306a(mo19312a, jArr9, iArr8, m17617H3);
                    long[] jArr10 = m19306a.f8371a;
                    int[] iArr9 = m19306a.f8372b;
                    i11 = m19306a.f8373c;
                    long[] jArr11 = m19306a.f8374d;
                    int[] iArr10 = m19306a.f8375e;
                    long j3 = m19306a.f8376f;
                    i12 = mo19311b;
                    jArr = jArr10;
                    iArr = iArr9;
                    jArr2 = jArr11;
                    iArr2 = iArr10;
                    j = j3;
                    c1958o2 = c1958o;
                } else {
                    long[] jArr12 = new long[mo19311b];
                    int[] iArr11 = new int[mo19311b];
                    long[] jArr13 = new long[mo19311b];
                    int[] iArr12 = new int[mo19311b];
                    int i22 = i3;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    long j4 = 0;
                    long j5 = 0;
                    int i28 = i;
                    int i29 = m17617H3;
                    int i30 = i5;
                    while (true) {
                        if (i23 >= mo19311b) {
                            i6 = i30;
                            i7 = i25;
                            i8 = i26;
                            break;
                        }
                        long j6 = j5;
                        int i31 = i26;
                        boolean z5 = true;
                        while (i31 == 0) {
                            z5 = c1937a.m19313a();
                            if (!z5) {
                                break;
                            }
                            int i32 = i30;
                            long j7 = c1937a.f8346d;
                            i31 = c1937a.f8345c;
                            j6 = j7;
                            i30 = i32;
                            i29 = i29;
                            mo19311b = mo19311b;
                        }
                        int i33 = mo19311b;
                        i6 = i30;
                        int i34 = i29;
                        if (!z5) {
                            C2485u.m17296h("AtomParsers", "Unexpected end of chunk data");
                            jArr12 = Arrays.copyOf(jArr12, i23);
                            iArr11 = Arrays.copyOf(iArr11, i23);
                            jArr13 = Arrays.copyOf(jArr13, i23);
                            iArr12 = Arrays.copyOf(iArr12, i23);
                            mo19311b = i23;
                            i7 = i25;
                            i8 = i31;
                            break;
                        }
                        if (c2437b05 != null) {
                            while (i27 == 0 && i28 > 0) {
                                i27 = c2437b05.m17617H();
                                i25 = c2437b05.m17594n();
                                i28--;
                            }
                            i27--;
                        }
                        int i35 = i25;
                        jArr12[i23] = j6;
                        iArr11[i23] = c1941e.mo19310c();
                        if (iArr11[i23] > i24) {
                            i24 = iArr11[i23];
                        }
                        jArr13[i23] = j4 + i35;
                        iArr12[i23] = c2437b04 == null ? 1 : 0;
                        if (i23 == i22) {
                            iArr12[i23] = 1;
                            i2--;
                            if (i2 > 0) {
                                i22 = ((C2437b0) C2445f.m17560e(c2437b04)).m17617H() - 1;
                            }
                        }
                        int i36 = i22;
                        j4 += i34;
                        int i37 = i6 - 1;
                        if (i37 != 0 || i4 <= 0) {
                            i13 = i34;
                            i14 = i4;
                        } else {
                            i37 = c2437b03.m17617H();
                            i13 = c2437b03.m17594n();
                            i14 = i4 - 1;
                        }
                        int i38 = i37;
                        i26 = i31 - 1;
                        i23++;
                        j5 = j6 + iArr11[i23];
                        i22 = i36;
                        i29 = i13;
                        mo19311b = i33;
                        i25 = i35;
                        int i39 = i14;
                        i30 = i38;
                        i4 = i39;
                    }
                    long j8 = j4 + i7;
                    if (c2437b05 != null) {
                        while (i28 > 0) {
                            if (c2437b05.m17617H() != 0) {
                                z3 = false;
                                break;
                            }
                            c2437b05.m17594n();
                            i28--;
                        }
                    }
                    z3 = true;
                    if (i2 == 0 && i6 == 0 && i8 == 0 && i4 == 0) {
                        i9 = i27;
                        if (i9 == 0 && z3) {
                            c1958o2 = c1958o;
                            i10 = mo19311b;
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
                    c1958o2 = c1958o;
                    int i40 = c1958o2.f8470a;
                    String str2 = !z3 ? ", ctts invalid" : "";
                    i10 = mo19311b;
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
                    C2485u.m17296h("AtomParsers", sb.toString());
                    jArr = jArr12;
                    iArr = iArr11;
                    jArr2 = jArr13;
                    i11 = i24;
                    i12 = i10;
                    j = j8;
                    iArr2 = iArr12;
                }
                long m17438I0 = C2476p0.m17438I0(j, 1000000L, c1958o2.f8472c);
                jArr3 = c1958o2.f8477h;
                if (jArr3 != null) {
                    C2476p0.m17434K0(jArr2, 1000000L, c1958o2.f8472c);
                    return new C1961r(c1958o, jArr, iArr, i11, jArr2, iArr2, m17438I0);
                }
                if (jArr3.length == 1 && c1958o2.f8471b == 1 && jArr2.length >= 2) {
                    long j9 = ((long[]) C2445f.m17560e(c1958o2.f8478i))[0];
                    long m17438I02 = j9 + C2476p0.m17438I0(c1958o2.f8477h[0], c1958o2.f8472c, c1958o2.f8473d);
                    i15 = i12;
                    if (m19339a(jArr2, j, j9, m17438I02)) {
                        long m17438I03 = C2476p0.m17438I0(j9 - jArr2[0], c1958o2.f8475f.f10682z, c1958o2.f8472c);
                        iArr3 = iArr2;
                        j2 = j;
                        long m17438I04 = C2476p0.m17438I0(j - m17438I02, c1958o2.f8475f.f10682z, c1958o2.f8472c);
                        if ((m17438I03 != 0 || m17438I04 != 0) && m17438I03 <= 2147483647L && m17438I04 <= 2147483647L) {
                            c2056u.f9020b = (int) m17438I03;
                            c2056u.f9021c = (int) m17438I04;
                            C2476p0.m17434K0(jArr2, 1000000L, c1958o2.f8472c);
                            return new C1961r(c1958o, jArr, iArr, i11, jArr2, iArr3, C2476p0.m17438I0(c1958o2.f8477h[0], 1000000L, c1958o2.f8473d));
                        }
                        jArr4 = c1958o2.f8477h;
                        if (jArr4.length != 1 && jArr4[0] == 0) {
                            long j10 = ((long[]) C2445f.m17560e(c1958o2.f8478i))[0];
                            for (int i41 = 0; i41 < jArr2.length; i41++) {
                                jArr2[i41] = C2476p0.m17438I0(jArr2[i41] - j10, 1000000L, c1958o2.f8472c);
                            }
                            return new C1961r(c1958o, jArr, iArr, i11, jArr2, iArr3, C2476p0.m17438I0(j2 - j10, 1000000L, c1958o2.f8472c));
                        }
                        boolean z6 = c1958o2.f8471b != 1;
                        int[] iArr13 = new int[jArr4.length];
                        int[] iArr14 = new int[jArr4.length];
                        jArr5 = (long[]) C2445f.m17560e(c1958o2.f8478i);
                        i16 = 0;
                        boolean z7 = false;
                        int i42 = 0;
                        int i43 = 0;
                        while (true) {
                            jArr6 = c1958o2.f8477h;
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
                                long m17438I05 = C2476p0.m17438I0(j12, c1958o2.f8472c, c1958o2.f8473d);
                                iArr13[i16] = C2476p0.m17389h(jArr2, j11, true, true);
                                iArr14[i16] = C2476p0.m17397d(jArr2, j11 + m17438I05, z6, false);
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
                        while (i17 < c1958o2.f8477h.length) {
                            long j14 = c1958o2.f8478i[i17];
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
                                jArr16[i45] = C2476p0.m17438I0(j13, 1000000L, c1958o2.f8473d) + C2476p0.m17438I0(Math.max(0L, jArr2[i46] - j14), 1000000L, c1958o2.f8472c);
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
                            j13 += c1958o2.f8477h[i51];
                            i17 = i51 + 1;
                            iArr3 = iArr6;
                            jArr2 = jArr2;
                            iArr13 = iArr4;
                            iArr15 = iArr20;
                            jArr15 = jArr15;
                            i44 = i49;
                            iArr14 = iArr18;
                        }
                        return new C1961r(c1958o, jArr15, iArr16, i44, jArr16, iArr17, C2476p0.m17438I0(j13, 1000000L, c1958o2.f8473d));
                    }
                } else {
                    i15 = i12;
                }
                iArr3 = iArr2;
                j2 = j;
                jArr4 = c1958o2.f8477h;
                if (jArr4.length != 1) {
                }
                if (c1958o2.f8471b != 1) {
                }
                int[] iArr132 = new int[jArr4.length];
                int[] iArr142 = new int[jArr4.length];
                jArr5 = (long[]) C2445f.m17560e(c1958o2.f8478i);
                i16 = 0;
                boolean z72 = false;
                int i422 = 0;
                int i432 = 0;
                while (true) {
                    jArr6 = c1958o2.f8477h;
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
                while (i17 < c1958o2.f8477h.length) {
                }
                return new C1961r(c1958o, jArr15, iArr16, i442, jArr162, iArr17, C2476p0.m17438I0(j132, 1000000L, c1958o2.f8473d));
            }
            c2437b04 = null;
        } else {
            i2 = 0;
        }
        i3 = -1;
        mo19312a = c1941e.mo19312a();
        String str3 = c1958o.f8475f.f10668l;
        if (mo19312a == -1) {
        }
        i4 = m17617H;
        i5 = m17617H2;
        z2 = false;
        if (!z2) {
        }
        long m17438I06 = C2476p0.m17438I0(j, 1000000L, c1958o2.f8472c);
        jArr3 = c1958o2.f8477h;
        if (jArr3 != null) {
        }
    }

    /* renamed from: v */
    private static C1939c m19318v(C2437b0 c2437b0, int i, int i2, String str, C1836t c1836t, boolean z) {
        int i3;
        c2437b0.m17609P(12);
        int m17594n = c2437b0.m17594n();
        C1939c c1939c = new C1939c(m17594n);
        for (int i4 = 0; i4 < m17594n; i4++) {
            int m17603e = c2437b0.m17603e();
            int m17594n2 = c2437b0.m17594n();
            C2445f.m17558g(m17594n2 > 0, "childAtomSize should be positive");
            int m17594n3 = c2437b0.m17594n();
            if (m17594n3 == 1635148593 || m17594n3 == 1635148595 || m17594n3 == 1701733238 || m17594n3 == 1831958048 || m17594n3 == 1836070006 || m17594n3 == 1752589105 || m17594n3 == 1751479857 || m17594n3 == 1932670515 || m17594n3 == 1987063864 || m17594n3 == 1987063865 || m17594n3 == 1635135537 || m17594n3 == 1685479798 || m17594n3 == 1685479729 || m17594n3 == 1685481573 || m17594n3 == 1685481521) {
                i3 = m17603e;
                m19340C(c2437b0, m17594n3, i3, m17594n2, i, i2, c1836t, c1939c, i4);
            } else if (m17594n3 == 1836069985 || m17594n3 == 1701733217 || m17594n3 == 1633889587 || m17594n3 == 1700998451 || m17594n3 == 1633889588 || m17594n3 == 1685353315 || m17594n3 == 1685353317 || m17594n3 == 1685353320 || m17594n3 == 1685353324 || m17594n3 == 1935764850 || m17594n3 == 1935767394 || m17594n3 == 1819304813 || m17594n3 == 1936684916 || m17594n3 == 1953984371 || m17594n3 == 778924082 || m17594n3 == 778924083 || m17594n3 == 1634492771 || m17594n3 == 1634492791 || m17594n3 == 1970037111 || m17594n3 == 1332770163 || m17594n3 == 1716281667) {
                i3 = m17603e;
                m19335e(c2437b0, m17594n3, m17603e, m17594n2, i, str, z, c1836t, c1939c, i4);
            } else {
                if (m17594n3 == 1414810956 || m17594n3 == 1954034535 || m17594n3 == 2004251764 || m17594n3 == 1937010800 || m17594n3 == 1664495672) {
                    m19317w(c2437b0, m17594n3, m17603e, m17594n2, i, str, c1939c);
                } else if (m17594n3 == 1835365492) {
                    m19326n(c2437b0, m17594n3, m17603e, i, c1939c);
                } else if (m17594n3 == 1667329389) {
                    c1939c.f8353b = new C2521v0.C2523b().m17025R(i).m17007e0("application/x-camera-motion").m17038E();
                }
                i3 = m17603e;
            }
            c2437b0.m17609P(i3 + m17594n2);
        }
        return c1939c;
    }

    /* renamed from: w */
    private static void m19317w(C2437b0 c2437b0, int i, int i2, int i3, int i4, String str, C1939c c1939c) {
        c2437b0.m17609P(i2 + 8 + 8);
        String str2 = "application/ttml+xml";
        AbstractC2734q abstractC2734q = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = (i3 - 8) - 8;
                byte[] bArr = new byte[i5];
                c2437b0.m17598j(bArr, 0, i5);
                abstractC2734q = AbstractC2734q.m16198q(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else if (i != 1664495672) {
                throw new IllegalStateException();
            } else {
                c1939c.f8355d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        c1939c.f8353b = new C2521v0.C2523b().m17025R(i4).m17007e0(str2).m17021V(str).m16999i0(j).m17023T(abstractC2734q).m17038E();
    }

    /* renamed from: x */
    private static C1942f m19316x(C2437b0 c2437b0) {
        boolean z;
        int i = 8;
        c2437b0.m17609P(8);
        int m19347c = AbstractC1933e.m19347c(c2437b0.m17594n());
        c2437b0.m17608Q(m19347c == 0 ? 8 : 16);
        int m17594n = c2437b0.m17594n();
        c2437b0.m17608Q(4);
        int m17603e = c2437b0.m17603e();
        if (m19347c == 0) {
            i = 4;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            } else if (c2437b0.m17604d()[m17603e + i3] != -1) {
                z = false;
                break;
            } else {
                i3++;
            }
        }
        long j = -9223372036854775807L;
        if (z) {
            c2437b0.m17608Q(i);
        } else {
            long m17619F = m19347c == 0 ? c2437b0.m17619F() : c2437b0.m17616I();
            if (m17619F != 0) {
                j = m17619F;
            }
        }
        c2437b0.m17608Q(16);
        int m17594n2 = c2437b0.m17594n();
        int m17594n3 = c2437b0.m17594n();
        c2437b0.m17608Q(4);
        int m17594n4 = c2437b0.m17594n();
        int m17594n5 = c2437b0.m17594n();
        if (m17594n2 == 0 && m17594n3 == 65536 && m17594n4 == -65536 && m17594n5 == 0) {
            i2 = 90;
        } else if (m17594n2 == 0 && m17594n3 == -65536 && m17594n4 == 65536 && m17594n5 == 0) {
            i2 = SubsamplingScaleImageView.ORIENTATION_270;
        } else if (m17594n2 == -65536 && m17594n3 == 0 && m17594n4 == 0 && m17594n5 == -65536) {
            i2 = 180;
        }
        return new C1942f(m17594n, j, i2);
    }

    /* renamed from: y */
    private static C1958o m19315y(AbstractC1933e.C1934a c1934a, AbstractC1933e.C1935b c1935b, long j, C1836t c1836t, boolean z, boolean z2) {
        AbstractC1933e.C1935b c1935b2;
        long j2;
        long[] jArr;
        long[] jArr2;
        AbstractC1933e.C1934a m19344f;
        Pair<long[], long[]> m19333g;
        AbstractC1933e.C1934a c1934a2 = (AbstractC1933e.C1934a) C2445f.m17560e(c1934a.m19344f(1835297121));
        int m19337c = m19337c(m19330j(((AbstractC1933e.C1935b) C2445f.m17560e(c1934a2.m19343g(1751411826))).f8341b));
        if (m19337c == -1) {
            return null;
        }
        C1942f m19316x = m19316x(((AbstractC1933e.C1935b) C2445f.m17560e(c1934a.m19343g(1953196132))).f8341b);
        long j3 = -9223372036854775807L;
        if (j == -9223372036854775807L) {
            c1935b2 = c1935b;
            j2 = m19316x.f8365b;
        } else {
            c1935b2 = c1935b;
            j2 = j;
        }
        long m19325o = m19325o(c1935b2.f8341b);
        if (j2 != -9223372036854775807L) {
            j3 = C2476p0.m17438I0(j2, 1000000L, m19325o);
        }
        long j4 = j3;
        Pair<Long, String> m19328l = m19328l(((AbstractC1933e.C1935b) C2445f.m17560e(c1934a2.m19343g(1835296868))).f8341b);
        C1939c m19318v = m19318v(((AbstractC1933e.C1935b) C2445f.m17560e(((AbstractC1933e.C1934a) C2445f.m17560e(((AbstractC1933e.C1934a) C2445f.m17560e(c1934a2.m19344f(1835626086))).m19344f(1937007212))).m19343g(1937011556))).f8341b, m19316x.f8364a, m19316x.f8366c, (String) m19328l.second, c1836t, z2);
        if (z || (m19344f = c1934a.m19344f(1701082227)) == null || (m19333g = m19333g(m19344f)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            jArr2 = (long[]) m19333g.second;
            jArr = (long[]) m19333g.first;
        }
        if (m19318v.f8353b != null) {
            return new C1958o(m19316x.f8364a, m19337c, ((Long) m19328l.first).longValue(), m19325o, j4, m19318v.f8353b, m19318v.f8355d, m19318v.f8352a, m19318v.f8354c, jArr, jArr2);
        }
        return null;
    }

    /* renamed from: z */
    public static List<C1961r> m19314z(AbstractC1933e.C1934a c1934a, C2056u c2056u, long j, C1836t c1836t, boolean z, boolean z2, AbstractC2643e<C1958o, C1958o> abstractC2643e) {
        C1958o apply;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c1934a.f8340d.size(); i++) {
            AbstractC1933e.C1934a c1934a2 = c1934a.f8340d.get(i);
            if (c1934a2.f8337a == 1953653099 && (apply = abstractC2643e.apply(m19315y(c1934a2, (AbstractC1933e.C1935b) C2445f.m17560e(c1934a.m19343g(1836476516)), j, c1836t, z, z2))) != null) {
                arrayList.add(m19319u(apply, (AbstractC1933e.C1934a) C2445f.m17560e(((AbstractC1933e.C1934a) C2445f.m17560e(((AbstractC1933e.C1934a) C2445f.m17560e(c1934a2.m19344f(1835297121))).m19344f(1835626086))).m19344f(1937007212)), c2056u));
            }
        }
        return arrayList;
    }
}

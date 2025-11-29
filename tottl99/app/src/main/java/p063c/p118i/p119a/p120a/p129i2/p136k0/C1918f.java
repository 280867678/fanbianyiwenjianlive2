package p063c.p118i.p119a.p120a.p129i2.p136k0;

import android.util.Pair;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.video.C4590j;
import com.google.android.exoplayer2.video.C4593l;
import com.google.android.exoplayer2.video.C4599o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1675e0;
import p063c.p118i.p119a.p120a.p122c2.C1686k;
import p063c.p118i.p119a.p120a.p122c2.C1690l;
import p063c.p118i.p119a.p120a.p122c2.C1693m;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p129i2.C2038u;
import p063c.p118i.p119a.p120a.p129i2.p136k0.AbstractC1915e;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1926h;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2147b;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2155e;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2440i;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p063c.p118i.p182b.p183a.AbstractC2625e;
import p063c.p118i.p182b.p184b.AbstractC2716q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.k0.f */
/* loaded from: classes.dex */
public final class C1918f {

    /* renamed from: a */
    private static final byte[] f8336a = C2458p0.m11965j0("OpusHead");

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.f$a */
    /* loaded from: classes.dex */
    public static final class C1919a {

        /* renamed from: a */
        public final int f8337a;

        /* renamed from: b */
        public int f8338b;

        /* renamed from: c */
        public int f8339c;

        /* renamed from: d */
        public long f8340d;

        /* renamed from: e */
        private final boolean f8341e;

        /* renamed from: f */
        private final C2419b0 f8342f;

        /* renamed from: g */
        private final C2419b0 f8343g;

        /* renamed from: h */
        private int f8344h;

        /* renamed from: i */
        private int f8345i;

        public C1919a(C2419b0 c2419b0, C2419b0 c2419b02, boolean z) {
            this.f8343g = c2419b0;
            this.f8342f = c2419b02;
            this.f8341e = z;
            c2419b02.mo8865P(12);
            this.f8337a = c2419b02.mo8857H();
            c2419b0.mo8865P(12);
            this.f8345i = c2419b0.mo8857H();
            C2427f.m11768g(c2419b0.mo8880n() != 1 ? false : true, "first_chunk must be 1");
            this.f8338b = -1;
        }

        /* renamed from: a */
        public boolean mo7711a() {
            int i = this.f8338b + 1;
            this.f8338b = i;
            if (i == this.f8337a) {
                return false;
            }
            this.f8340d = this.f8341e ? this.f8342f.mo8858I() : this.f8342f.mo8855F();
            if (this.f8338b == this.f8344h) {
                this.f8339c = this.f8343g.mo8857H();
                this.f8343g.mo8866Q(4);
                int i2 = this.f8345i - 1;
                this.f8345i = i2;
                this.f8344h = i2 > 0 ? this.f8343g.mo8857H() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC1920b {
        /* renamed from: a */
        int mo7712a();

        /* renamed from: b */
        int mo7713b();

        /* renamed from: c */
        int mo7714c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.f$c */
    /* loaded from: classes.dex */
    public static final class C1921c {

        /* renamed from: a */
        public final C1941p[] f8346a;

        /* renamed from: b */
        public C2503v0 f8347b;

        /* renamed from: c */
        public int f8348c;

        /* renamed from: d */
        public int f8349d = 0;

        public C1921c(int i) {
            this.f8346a = new C1941p[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.i2.k0.f$d */
    /* loaded from: classes.dex */
    public static final class C1922d implements AbstractC1920b {

        /* renamed from: a */
        private final int f8350a;

        /* renamed from: b */
        private final int f8351b;

        /* renamed from: c */
        private final C2419b0 f8352c;

        public C1922d(AbstractC1915e.C1917b c1917b, C2503v0 c2503v0) {
            C2419b0 c2419b0 = c1917b.f8335b;
            this.f8352c = c2419b0;
            c2419b0.mo8865P(12);
            int mo8857H = c2419b0.mo8857H();
            if ("audio/raw".equals(c2503v0.f10662l)) {
                int m11947a0 = C2458p0.m11947a0(c2503v0.f10645A, c2503v0.f10675y);
                if (mo8857H == 0 || mo8857H % m11947a0 != 0) {
                    StringBuilder sb = new StringBuilder(88);
                    sb.append("Audio sample size mismatch. stsd sample size: ");
                    sb.append(m11947a0);
                    sb.append(", stsz sample size: ");
                    sb.append(mo8857H);
                    C2467u.m12054h("AtomParsers", sb.toString());
                    mo8857H = m11947a0;
                }
            }
            this.f8350a = mo8857H == 0 ? -1 : mo8857H;
            this.f8351b = c2419b0.mo8857H();
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1918f.AbstractC1920b
        /* renamed from: a */
        public int mo7712a() {
            return this.f8350a;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1918f.AbstractC1920b
        /* renamed from: b */
        public int mo7713b() {
            return this.f8351b;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1918f.AbstractC1920b
        /* renamed from: c */
        public int mo7714c() {
            int i = this.f8350a;
            return i == -1 ? this.f8352c.mo8857H() : i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.i2.k0.f$e */
    /* loaded from: classes.dex */
    public static final class C1923e implements AbstractC1920b {

        /* renamed from: a */
        private final C2419b0 f8353a;

        /* renamed from: b */
        private final int f8354b;

        /* renamed from: c */
        private final int f8355c;

        /* renamed from: d */
        private int f8356d;

        /* renamed from: e */
        private int f8357e;

        public C1923e(AbstractC1915e.C1917b c1917b) {
            C2419b0 c2419b0 = c1917b.f8335b;
            this.f8353a = c2419b0;
            c2419b0.mo8865P(12);
            this.f8355c = c2419b0.mo8857H() & 255;
            this.f8354b = c2419b0.mo8857H();
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1918f.AbstractC1920b
        /* renamed from: a */
        public int mo7712a() {
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1918f.AbstractC1920b
        /* renamed from: b */
        public int mo7713b() {
            return this.f8354b;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.C1918f.AbstractC1920b
        /* renamed from: c */
        public int mo7714c() {
            int i = this.f8355c;
            if (i == 8) {
                return this.f8353a.mo8853D();
            }
            if (i == 16) {
                return this.f8353a.mo8859J();
            }
            int i2 = this.f8356d;
            this.f8356d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f8357e & 15;
            }
            int mo8853D = this.f8353a.mo8853D();
            this.f8357e = mo8853D;
            return (mo8853D & 240) >> 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.f$f */
    /* loaded from: classes.dex */
    public static final class C1924f {

        /* renamed from: a */
        private final int f8358a;

        /* renamed from: b */
        private final long f8359b;

        /* renamed from: c */
        private final int f8360c;

        public C1924f(int i, long j, int i2) {
            this.f8358a = i;
            this.f8359b = j;
            this.f8360c = i2;
        }
    }

    /* renamed from: A */
    public static Pair<C2092a, C2092a> m9218A(AbstractC1915e.C1917b c1917b) {
        C2419b0 c2419b0 = c1917b.f8335b;
        c2419b0.mo8865P(8);
        C2092a c2092a = null;
        C2092a c2092a2 = null;
        while (c2419b0.mo8867a() >= 8) {
            int mo8871e = c2419b0.mo8871e();
            int mo8880n = c2419b0.mo8880n();
            int mo8880n2 = c2419b0.mo8880n();
            if (mo8880n2 == 1835365473) {
                c2419b0.mo8865P(mo8871e);
                c2092a = m9219B(c2419b0, mo8871e + mo8880n);
            } else if (mo8880n2 == 1936553057) {
                c2419b0.mo8865P(mo8871e);
                c2092a2 = m9240t(c2419b0, mo8871e + mo8880n);
            }
            c2419b0.mo8865P(mo8871e + mo8880n);
        }
        return Pair.create(c2092a, c2092a2);
    }

    /* renamed from: B */
    private static C2092a m9219B(C2419b0 c2419b0, int i) {
        c2419b0.mo8866Q(8);
        m9224d(c2419b0);
        while (c2419b0.mo8871e() < i) {
            int mo8871e = c2419b0.mo8871e();
            int mo8880n = c2419b0.mo8880n();
            if (c2419b0.mo8880n() == 1768715124) {
                c2419b0.mo8865P(mo8871e);
                return m9231k(c2419b0, mo8871e + mo8880n);
            }
            c2419b0.mo8865P(mo8871e + mo8880n);
        }
        return null;
    }

    /* renamed from: C */
    private static void m9220C(C2419b0 c2419b0, int i, int i2, int i3, int i4, int i5, C1818t c1818t, C1921c c1921c, int i6) {
        C1818t c1818t2;
        List<byte[]> list;
        String str;
        List<byte[]> list2;
        String str2;
        String str3;
        int i7 = i2;
        int i8 = i3;
        C1818t c1818t3 = c1818t;
        c2419b0.mo8865P(i7 + 8 + 8);
        c2419b0.mo8866Q(16);
        int mo8859J = c2419b0.mo8859J();
        int mo8859J2 = c2419b0.mo8859J();
        c2419b0.mo8866Q(50);
        int mo8871e = c2419b0.mo8871e();
        String str4 = null;
        int i9 = i;
        if (i9 == 1701733238) {
            Pair<Integer, C1941p> m9238r = m9238r(c2419b0, i7, i8);
            if (m9238r != null) {
                i9 = ((Integer) m9238r.first).intValue();
                c1818t3 = c1818t3 == null ? null : c1818t3.mo7520D(((C1941p) m9238r.second).f8476b);
                c1921c.f8346a[i6] = (C1941p) m9238r.second;
            }
            c2419b0.mo8865P(mo8871e);
        }
        List<byte[]> list3 = null;
        String str5 = i9 == 1831958048 ? "video/mpeg" : null;
        int i10 = -1;
        float f = 1.0f;
        boolean z = false;
        byte[] bArr = null;
        while (true) {
            if (mo8871e - i7 >= i8) {
                c1818t2 = c1818t3;
                list = list3;
                break;
            }
            c2419b0.mo8865P(mo8871e);
            int mo8871e2 = c2419b0.mo8871e();
            c1818t2 = c1818t3;
            int mo8880n = c2419b0.mo8880n();
            if (mo8880n == 0) {
                list = list3;
                if (c2419b0.mo8871e() - i7 == i8) {
                    break;
                }
            } else {
                list = list3;
            }
            C2427f.m11768g(mo8880n > 0, "childAtomSize should be positive");
            int mo8880n2 = c2419b0.mo8880n();
            if (mo8880n2 == 1635148611) {
                C2427f.m11767f(str5 == null);
                c2419b0.mo8865P(mo8871e2 + 8);
                C4590j m19864b = C4590j.m19864b(c2419b0);
                list2 = m19864b.f17679a;
                c1921c.f8348c = m19864b.f17680b;
                if (!z) {
                    f = m19864b.f17683e;
                }
                str2 = m19864b.f17684f;
                str3 = "video/avc";
            } else if (mo8880n2 == 1752589123) {
                C2427f.m11767f(str5 == null);
                c2419b0.mo8865P(mo8871e2 + 8);
                C4599o m19889a = C4599o.m19889a(c2419b0);
                list2 = m19889a.f17717a;
                c1921c.f8348c = m19889a.f17718b;
                str2 = m19889a.f17719c;
                str3 = "video/hevc";
            } else {
                if (mo8880n2 == 1685480259 || mo8880n2 == 1685485123) {
                    C4593l m19867a = C4593l.m19867a(c2419b0);
                    if (m19867a != null) {
                        str4 = m19867a.f17692c;
                        str5 = "video/dolby-vision";
                    }
                } else {
                    if (mo8880n2 == 1987076931) {
                        C2427f.m11767f(str5 == null);
                        str = i9 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    } else if (mo8880n2 == 1635135811) {
                        C2427f.m11767f(str5 == null);
                        str = "video/av01";
                    } else if (mo8880n2 == 1681012275) {
                        C2427f.m11767f(str5 == null);
                        str = "video/3gpp";
                    } else {
                        if (mo8880n2 == 1702061171) {
                            C2427f.m11767f(str5 == null);
                            Pair<String, byte[]> m9228h = m9228h(c2419b0, mo8871e2);
                            String str6 = (String) m9228h.first;
                            byte[] bArr2 = (byte[]) m9228h.second;
                            list3 = bArr2 != null ? AbstractC2716q.m13329q(bArr2) : list;
                            str5 = str6;
                        } else if (mo8880n2 == 1885434736) {
                            list3 = list;
                            f = m9236p(c2419b0, mo8871e2);
                            z = true;
                        } else if (mo8880n2 == 1937126244) {
                            list3 = list;
                            bArr = m9237q(c2419b0, mo8871e2, mo8880n);
                        } else if (mo8880n2 == 1936995172) {
                            int mo8853D = c2419b0.mo8853D();
                            c2419b0.mo8866Q(3);
                            if (mo8853D == 0) {
                                int mo8853D2 = c2419b0.mo8853D();
                                if (mo8853D2 == 0) {
                                    list3 = list;
                                    i10 = 0;
                                } else if (mo8853D2 == 1) {
                                    list3 = list;
                                    i10 = 1;
                                } else if (mo8853D2 == 2) {
                                    list3 = list;
                                    i10 = 2;
                                } else if (mo8853D2 == 3) {
                                    list3 = list;
                                    i10 = 3;
                                }
                            }
                        }
                        mo8871e += mo8880n;
                        i7 = i2;
                        i8 = i3;
                        c1818t3 = c1818t2;
                    }
                    list3 = list;
                    str5 = str;
                    mo8871e += mo8880n;
                    i7 = i2;
                    i8 = i3;
                    c1818t3 = c1818t2;
                }
                list3 = list;
                mo8871e += mo8880n;
                i7 = i2;
                i8 = i3;
                c1818t3 = c1818t2;
            }
            list3 = list2;
            str5 = str3;
            str4 = str2;
            mo8871e += mo8880n;
            i7 = i2;
            i8 = i3;
            c1818t3 = c1818t2;
        }
        if (str5 == null) {
            return;
        }
        c1921c.f8347b = new C2503v0.C2505b().mo9063R(i4).mo9076e0(str5).mo9054I(str4).mo9081j0(mo8859J).mo9062Q(mo8859J2).mo9072a0(f).mo9075d0(i5).mo9073b0(bArr).mo9079h0(i10).mo9065T(list).mo9057L(c1818t2).mo9050E();
    }

    /* renamed from: a */
    private static boolean m9221a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[C2458p0.m11978q(4, 0, length)] && jArr[C2458p0.m11978q(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    /* renamed from: b */
    private static int m9222b(C2419b0 c2419b0, int i, int i2) {
        int mo8871e = c2419b0.mo8871e();
        while (mo8871e - i < i2) {
            c2419b0.mo8865P(mo8871e);
            int mo8880n = c2419b0.mo8880n();
            C2427f.m11768g(mo8880n > 0, "childAtomSize should be positive");
            if (c2419b0.mo8880n() == 1702061171) {
                return mo8871e;
            }
            mo8871e += mo8880n;
        }
        return -1;
    }

    /* renamed from: c */
    private static int m9223c(int i) {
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
    public static void m9224d(C2419b0 c2419b0) {
        int mo8871e = c2419b0.mo8871e();
        c2419b0.mo8866Q(4);
        if (c2419b0.mo8880n() != 1751411826) {
            mo8871e += 4;
        }
        c2419b0.mo8865P(mo8871e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0136  */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m9225e(C2419b0 c2419b0, int i, int i2, int i3, int i4, String str, boolean z, C1818t c1818t, C1921c c1921c, int i5) {
        int i6;
        int i7;
        int i8;
        C1818t c1818t2;
        int i9;
        int i10;
        C2503v0 mo9050E;
        int i11 = i2;
        int i12 = i3;
        c2419b0.mo8865P(i11 + 8 + 8);
        if (z) {
            i6 = c2419b0.mo8859J();
            c2419b0.mo8866Q(6);
        } else {
            c2419b0.mo8866Q(8);
            i6 = 0;
        }
        boolean z2 = true;
        if (i6 == 0 || i6 == 1) {
            int mo8859J = c2419b0.mo8859J();
            c2419b0.mo8866Q(6);
            int mo8854E = c2419b0.mo8854E();
            if (i6 == 1) {
                c2419b0.mo8866Q(16);
            }
            i7 = mo8854E;
            i8 = mo8859J;
        } else if (i6 != 2) {
            return;
        } else {
            c2419b0.mo8866Q(16);
            i7 = (int) Math.round(c2419b0.mo8878l());
            i8 = c2419b0.mo8857H();
            c2419b0.mo8866Q(20);
        }
        int mo8871e = c2419b0.mo8871e();
        int i13 = i;
        if (i13 == 1701733217) {
            Pair<Integer, C1941p> m9238r = m9238r(c2419b0, i11, i12);
            if (m9238r != null) {
                i13 = ((Integer) m9238r.first).intValue();
                c1818t2 = c1818t == null ? null : c1818t.mo7520D(((C1941p) m9238r.second).f8476b);
                c1921c.f8346a[i5] = (C1941p) m9238r.second;
            } else {
                c1818t2 = c1818t;
            }
            c2419b0.mo8865P(mo8871e);
        } else {
            c1818t2 = c1818t;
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
            AbstractC2716q abstractC2716q = null;
            while (mo8871e - i11 < i12) {
                c2419b0.mo8865P(mo8871e);
                int mo8880n = c2419b0.mo8880n();
                if (mo8880n <= 0) {
                    z2 = false;
                }
                C2427f.m11768g(z2, "childAtomSize should be positive");
                int mo8880n2 = c2419b0.mo8880n();
                if (mo8880n2 == 1702061171) {
                    z2 = true;
                    i10 = 1702061171;
                } else if (!z || mo8880n2 != 2002876005) {
                    if (mo8880n2 == 1684103987) {
                        c2419b0.mo8865P(mo8871e + 8);
                        mo9050E = C1690l.m8133c(c2419b0, Integer.toString(i4), str, c1818t2);
                    } else if (mo8880n2 == 1684366131) {
                        c2419b0.mo8865P(mo8871e + 8);
                        mo9050E = C1690l.m8137g(c2419b0, Integer.toString(i4), str, c1818t2);
                    } else if (mo8880n2 == 1684103988) {
                        c2419b0.mo8865P(mo8871e + 8);
                        mo9050E = C1693m.m8141b(c2419b0, Integer.toString(i4), str, c1818t2);
                    } else if (mo8880n2 == 1684305011) {
                        mo9050E = new C2503v0.C2505b().mo9063R(i4).mo9076e0(str3).mo9053H(i8).mo9077f0(i7).mo9057L(c1818t2).mo9067V(str).mo9050E();
                    } else {
                        if (mo8880n2 == 1682927731) {
                            int i14 = mo8880n - 8;
                            byte[] bArr = f8336a;
                            byte[] copyOf = Arrays.copyOf(bArr, bArr.length + i14);
                            c2419b0.mo8865P(mo8871e + 8);
                            c2419b0.mo8876j(copyOf, bArr.length, i14);
                            abstractC2716q = C1675e0.m8056a(copyOf);
                            z2 = true;
                        } else if (mo8880n2 == 1684425825) {
                            int i15 = mo8880n - 12;
                            byte[] bArr2 = new byte[i15 + 4];
                            bArr2[0] = 102;
                            z2 = true;
                            bArr2[1] = 76;
                            bArr2[2] = 97;
                            bArr2[3] = 67;
                            c2419b0.mo8865P(mo8871e + 12);
                            c2419b0.mo8876j(bArr2, 4, i15);
                            abstractC2716q = AbstractC2716q.m13329q(bArr2);
                        } else {
                            z2 = true;
                            if (mo8880n2 == 1634492771) {
                                int i16 = mo8880n - 12;
                                byte[] bArr3 = new byte[i16];
                                c2419b0.mo8865P(mo8871e + 12);
                                c2419b0.mo8876j(bArr3, 0, i16);
                                Pair<Integer, Integer> m11816g = C2440i.m11816g(bArr3);
                                i7 = ((Integer) m11816g.first).intValue();
                                int intValue = ((Integer) m11816g.second).intValue();
                                abstractC2716q = AbstractC2716q.m13329q(bArr3);
                                i8 = intValue;
                            }
                        }
                        mo8871e += mo8880n;
                        i11 = i2;
                        i12 = i3;
                    }
                    c1921c.f8347b = mo9050E;
                    z2 = true;
                    mo8871e += mo8880n;
                    i11 = i2;
                    i12 = i3;
                } else {
                    i10 = 1702061171;
                    z2 = true;
                }
                int m9222b = mo8880n2 == i10 ? mo8871e : m9222b(c2419b0, mo8871e, mo8880n);
                if (m9222b != -1) {
                    Pair<String, byte[]> m9228h = m9228h(c2419b0, m9222b);
                    str3 = (String) m9228h.first;
                    byte[] bArr4 = (byte[]) m9228h.second;
                    if (bArr4 != null) {
                        if ("audio/mp4a-latm".equals(str3)) {
                            C1686k.C1688b m8128g = C1686k.m8128g(bArr4);
                            i7 = m8128g.f7482a;
                            i8 = m8128g.f7483b;
                            str4 = m8128g.f7484c;
                        }
                        abstractC2716q = AbstractC2716q.m13329q(bArr4);
                    }
                }
                mo8871e += mo8880n;
                i11 = i2;
                i12 = i3;
            }
            if (c1921c.f8347b == null || str3 == null) {
            }
            c1921c.f8347b = new C2503v0.C2505b().mo9063R(i4).mo9076e0(str3).mo9054I(str4).mo9053H(i8).mo9077f0(i7).mo9070Y(i9).mo9065T(abstractC2716q).mo9057L(c1818t2).mo9067V(str).mo9050E();
            return;
        } else {
            str2 = "audio/amr-wb";
        }
        i9 = -1;
        String str32 = str2;
        String str42 = null;
        AbstractC2716q abstractC2716q2 = null;
        while (mo8871e - i11 < i12) {
        }
        if (c1921c.f8347b == null) {
        }
    }

    /* renamed from: f */
    static Pair<Integer, C1941p> m9226f(C2419b0 c2419b0, int i, int i2) {
        int i3 = i + 8;
        boolean z = false;
        String str = null;
        Integer num = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            c2419b0.mo8865P(i3);
            int mo8880n = c2419b0.mo8880n();
            int mo8880n2 = c2419b0.mo8880n();
            if (mo8880n2 == 1718775137) {
                num = Integer.valueOf(c2419b0.mo8880n());
            } else if (mo8880n2 == 1935894637) {
                c2419b0.mo8866Q(4);
                str = c2419b0.mo8850A(4);
            } else if (mo8880n2 == 1935894633) {
                i4 = i3;
                i5 = mo8880n;
            }
            i3 += mo8880n;
        }
        if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
            C2427f.m11770i(num, "frma atom is mandatory");
            if (i4 != -1) {
                z = true;
            }
            C2427f.m11768g(z, "schi atom is mandatory");
            return Pair.create(num, (C1941p) C2427f.m11770i(m9239s(c2419b0, i4, i5, str), "tenc atom is mandatory"));
        }
        return null;
    }

    /* renamed from: g */
    private static Pair<long[], long[]> m9227g(AbstractC1915e.C1916a c1916a) {
        AbstractC1915e.C1917b mo7710g = c1916a.mo7710g(1701606260);
        if (mo7710g == null) {
            return null;
        }
        C2419b0 c2419b0 = mo7710g.f8335b;
        c2419b0.mo8865P(8);
        int m9213c = AbstractC1915e.m9213c(c2419b0.mo8880n());
        int mo8857H = c2419b0.mo8857H();
        long[] jArr = new long[mo8857H];
        long[] jArr2 = new long[mo8857H];
        for (int i = 0; i < mo8857H; i++) {
            jArr[i] = m9213c == 1 ? c2419b0.mo8858I() : c2419b0.mo8855F();
            jArr2[i] = m9213c == 1 ? c2419b0.mo8889w() : c2419b0.mo8880n();
            if (c2419b0.mo8892z() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            c2419b0.mo8866Q(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: h */
    private static Pair<String, byte[]> m9228h(C2419b0 c2419b0, int i) {
        c2419b0.mo8865P(i + 8 + 4);
        c2419b0.mo8866Q(1);
        m9229i(c2419b0);
        c2419b0.mo8866Q(2);
        int mo8853D = c2419b0.mo8853D();
        if ((mo8853D & 128) != 0) {
            c2419b0.mo8866Q(2);
        }
        if ((mo8853D & 64) != 0) {
            c2419b0.mo8866Q(c2419b0.mo8859J());
        }
        if ((mo8853D & 32) != 0) {
            c2419b0.mo8866Q(2);
        }
        c2419b0.mo8866Q(1);
        m9229i(c2419b0);
        String m12070h = C2470x.m12070h(c2419b0.mo8853D());
        if ("audio/mpeg".equals(m12070h) || "audio/vnd.dts".equals(m12070h) || "audio/vnd.dts.hd".equals(m12070h)) {
            return Pair.create(m12070h, null);
        }
        c2419b0.mo8866Q(12);
        c2419b0.mo8866Q(1);
        int m9229i = m9229i(c2419b0);
        byte[] bArr = new byte[m9229i];
        c2419b0.mo8876j(bArr, 0, m9229i);
        return Pair.create(m12070h, bArr);
    }

    /* renamed from: i */
    private static int m9229i(C2419b0 c2419b0) {
        int mo8853D = c2419b0.mo8853D();
        int i = mo8853D & 127;
        while ((mo8853D & 128) == 128) {
            mo8853D = c2419b0.mo8853D();
            i = (i << 7) | (mo8853D & 127);
        }
        return i;
    }

    /* renamed from: j */
    private static int m9230j(C2419b0 c2419b0) {
        c2419b0.mo8865P(16);
        return c2419b0.mo8880n();
    }

    /* renamed from: k */
    private static C2092a m9231k(C2419b0 c2419b0, int i) {
        c2419b0.mo8866Q(8);
        ArrayList arrayList = new ArrayList();
        while (c2419b0.mo8871e() < i) {
            C2092a.AbstractC2094b m9318c = C1932j.m9318c(c2419b0);
            if (m9318c != null) {
                arrayList.add(m9318c);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C2092a(arrayList);
    }

    /* renamed from: l */
    private static Pair<Long, String> m9232l(C2419b0 c2419b0) {
        int i = 8;
        c2419b0.mo8865P(8);
        int m9213c = AbstractC1915e.m9213c(c2419b0.mo8880n());
        c2419b0.mo8866Q(m9213c == 0 ? 8 : 16);
        long mo8855F = c2419b0.mo8855F();
        if (m9213c == 0) {
            i = 4;
        }
        c2419b0.mo8866Q(i);
        int mo8859J = c2419b0.mo8859J();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((mo8859J >> 10) & 31) + 96));
        sb.append((char) (((mo8859J >> 5) & 31) + 96));
        sb.append((char) ((mo8859J & 31) + 96));
        return Pair.create(Long.valueOf(mo8855F), sb.toString());
    }

    /* renamed from: m */
    public static C2092a m9233m(AbstractC1915e.C1916a c1916a) {
        AbstractC1915e.C1917b mo7710g = c1916a.mo7710g(1751411826);
        AbstractC1915e.C1917b mo7710g2 = c1916a.mo7710g(1801812339);
        AbstractC1915e.C1917b mo7710g3 = c1916a.mo7710g(1768715124);
        if (mo7710g == null || mo7710g2 == null || mo7710g3 == null || m9230j(mo7710g.f8335b) != 1835299937) {
            return null;
        }
        C2419b0 c2419b0 = mo7710g2.f8335b;
        c2419b0.mo8865P(12);
        int mo8880n = c2419b0.mo8880n();
        String[] strArr = new String[mo8880n];
        for (int i = 0; i < mo8880n; i++) {
            int mo8880n2 = c2419b0.mo8880n();
            c2419b0.mo8866Q(4);
            strArr[i] = c2419b0.mo8850A(mo8880n2 - 8);
        }
        C2419b0 c2419b02 = mo7710g3.f8335b;
        c2419b02.mo8865P(8);
        ArrayList arrayList = new ArrayList();
        while (c2419b02.mo8867a() > 8) {
            int mo8871e = c2419b02.mo8871e();
            int mo8880n3 = c2419b02.mo8880n();
            int mo8880n4 = c2419b02.mo8880n() - 1;
            if (mo8880n4 < 0 || mo8880n4 >= mo8880n) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(mo8880n4);
                C2467u.m12054h("AtomParsers", sb.toString());
            } else {
                C2147b m9321f = C1932j.m9321f(c2419b02, mo8871e + mo8880n3, strArr[mo8880n4]);
                if (m9321f != null) {
                    arrayList.add(m9321f);
                }
            }
            c2419b02.mo8865P(mo8871e + mo8880n3);
        }
        if (!arrayList.isEmpty()) {
            return new C2092a(arrayList);
        }
        return null;
    }

    /* renamed from: n */
    private static void m9234n(C2419b0 c2419b0, int i, int i2, int i3, C1921c c1921c) {
        c2419b0.mo8865P(i2 + 8 + 8);
        if (i == 1835365492) {
            c2419b0.mo8890x();
            String mo8890x = c2419b0.mo8890x();
            if (mo8890x == null) {
                return;
            }
            c1921c.f8347b = new C2503v0.C2505b().mo9063R(i3).mo9076e0(mo8890x).mo9050E();
        }
    }

    /* renamed from: o */
    private static long m9235o(C2419b0 c2419b0) {
        int i = 8;
        c2419b0.mo8865P(8);
        if (AbstractC1915e.m9213c(c2419b0.mo8880n()) != 0) {
            i = 16;
        }
        c2419b0.mo8866Q(i);
        return c2419b0.mo8855F();
    }

    /* renamed from: p */
    private static float m9236p(C2419b0 c2419b0, int i) {
        c2419b0.mo8865P(i + 8);
        return c2419b0.mo8857H() / c2419b0.mo8857H();
    }

    /* renamed from: q */
    private static byte[] m9237q(C2419b0 c2419b0, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            c2419b0.mo8865P(i3);
            int mo8880n = c2419b0.mo8880n();
            if (c2419b0.mo8880n() == 1886547818) {
                return Arrays.copyOfRange(c2419b0.mo8870d(), i3, mo8880n + i3);
            }
            i3 += mo8880n;
        }
        return null;
    }

    /* renamed from: r */
    private static Pair<Integer, C1941p> m9238r(C2419b0 c2419b0, int i, int i2) {
        Pair<Integer, C1941p> m9226f;
        int mo8871e = c2419b0.mo8871e();
        while (mo8871e - i < i2) {
            c2419b0.mo8865P(mo8871e);
            int mo8880n = c2419b0.mo8880n();
            C2427f.m11768g(mo8880n > 0, "childAtomSize should be positive");
            if (c2419b0.mo8880n() == 1936289382 && (m9226f = m9226f(c2419b0, mo8871e, mo8880n)) != null) {
                return m9226f;
            }
            mo8871e += mo8880n;
        }
        return null;
    }

    /* renamed from: s */
    private static C1941p m9239s(C2419b0 c2419b0, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i < i2) {
                c2419b0.mo8865P(i5);
                int mo8880n = c2419b0.mo8880n();
                if (c2419b0.mo8880n() == 1952804451) {
                    int m9213c = AbstractC1915e.m9213c(c2419b0.mo8880n());
                    c2419b0.mo8866Q(1);
                    if (m9213c == 0) {
                        c2419b0.mo8866Q(1);
                        i4 = 0;
                        i3 = 0;
                    } else {
                        int mo8853D = c2419b0.mo8853D();
                        i3 = mo8853D & 15;
                        i4 = (mo8853D & 240) >> 4;
                    }
                    boolean z = c2419b0.mo8853D() == 1;
                    int mo8853D2 = c2419b0.mo8853D();
                    byte[] bArr2 = new byte[16];
                    c2419b0.mo8876j(bArr2, 0, 16);
                    if (z && mo8853D2 == 0) {
                        int mo8853D3 = c2419b0.mo8853D();
                        bArr = new byte[mo8853D3];
                        c2419b0.mo8876j(bArr, 0, mo8853D3);
                    }
                    return new C1941p(z, str, mo8853D2, bArr2, i4, i3, bArr);
                }
                i5 += mo8880n;
            } else {
                return null;
            }
        }
    }

    /* renamed from: t */
    private static C2092a m9240t(C2419b0 c2419b0, int i) {
        c2419b0.mo8866Q(12);
        while (c2419b0.mo8871e() < i) {
            int mo8871e = c2419b0.mo8871e();
            int mo8880n = c2419b0.mo8880n();
            if (c2419b0.mo8880n() == 1935766900) {
                if (mo8880n < 14) {
                    return null;
                }
                c2419b0.mo8866Q(5);
                int mo8853D = c2419b0.mo8853D();
                if (mo8853D != 12 && mo8853D != 13) {
                    return null;
                }
                float f = mo8853D == 12 ? 240.0f : 120.0f;
                c2419b0.mo8866Q(1);
                return new C2092a(new C2155e(f, c2419b0.mo8853D()));
            }
            c2419b0.mo8865P(mo8871e + mo8880n);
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
    private static C1943r m9241u(C1940o c1940o, AbstractC1915e.C1916a c1916a, C2038u c2038u) {
        AbstractC1920b c1923e;
        boolean z;
        int i;
        int i2;
        int i3;
        int mo7712a;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        C1940o c1940o2;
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
        AbstractC1915e.C1917b mo7710g = c1916a.mo7710g(1937011578);
        if (mo7710g != null) {
            c1923e = new C1922d(mo7710g, c1940o.f8469f);
        } else {
            AbstractC1915e.C1917b mo7710g2 = c1916a.mo7710g(1937013298);
            if (mo7710g2 == null) {
                throw new C1834h1("Track has no sample table size information");
            }
            c1923e = new C1923e(mo7710g2);
        }
        int mo7713b = c1923e.mo7713b();
        if (mo7713b == 0) {
            return new C1943r(c1940o, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        AbstractC1915e.C1917b mo7710g3 = c1916a.mo7710g(1937007471);
        if (mo7710g3 == null) {
            mo7710g3 = (AbstractC1915e.C1917b) C2427f.m11766e(c1916a.mo7710g(1668232756));
            z = true;
        } else {
            z = false;
        }
        C2419b0 c2419b0 = mo7710g3.f8335b;
        C2419b0 c2419b02 = ((AbstractC1915e.C1917b) C2427f.m11766e(c1916a.mo7710g(1937011555))).f8335b;
        C2419b0 c2419b03 = ((AbstractC1915e.C1917b) C2427f.m11766e(c1916a.mo7710g(1937011827))).f8335b;
        AbstractC1915e.C1917b mo7710g4 = c1916a.mo7710g(1937011571);
        C2419b0 c2419b04 = mo7710g4 != null ? mo7710g4.f8335b : null;
        AbstractC1915e.C1917b mo7710g5 = c1916a.mo7710g(1668576371);
        C2419b0 c2419b05 = mo7710g5 != null ? mo7710g5.f8335b : null;
        C1919a c1919a = new C1919a(c2419b02, c2419b0, z);
        c2419b03.mo8865P(12);
        int mo8857H = c2419b03.mo8857H() - 1;
        int mo8857H2 = c2419b03.mo8857H();
        int mo8857H3 = c2419b03.mo8857H();
        if (c2419b05 != null) {
            c2419b05.mo8865P(12);
            i = c2419b05.mo8857H();
        } else {
            i = 0;
        }
        if (c2419b04 != null) {
            c2419b04.mo8865P(12);
            i2 = c2419b04.mo8857H();
            if (i2 > 0) {
                i3 = c2419b04.mo8857H() - 1;
                mo7712a = c1923e.mo7712a();
                String str = c1940o.f8469f.f10662l;
                if (mo7712a == -1 && (("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && mo8857H == 0 && i == 0 && i2 == 0)) {
                    i4 = mo8857H;
                    i5 = mo8857H2;
                    z2 = true;
                } else {
                    i4 = mo8857H;
                    i5 = mo8857H2;
                    z2 = false;
                }
                if (!z2) {
                    int i20 = c1919a.f8337a;
                    long[] jArr9 = new long[i20];
                    int[] iArr8 = new int[i20];
                    while (c1919a.mo7711a()) {
                        int i21 = c1919a.f8338b;
                        jArr9[i21] = c1919a.f8340d;
                        iArr8[i21] = c1919a.f8339c;
                    }
                    C1926h.C1928b m9260a = C1926h.m9260a(mo7712a, jArr9, iArr8, mo8857H3);
                    long[] jArr10 = m9260a.f8365a;
                    int[] iArr9 = m9260a.f8366b;
                    i11 = m9260a.f8367c;
                    long[] jArr11 = m9260a.f8368d;
                    int[] iArr10 = m9260a.f8369e;
                    long j3 = m9260a.f8370f;
                    i12 = mo7713b;
                    jArr = jArr10;
                    iArr = iArr9;
                    jArr2 = jArr11;
                    iArr2 = iArr10;
                    j = j3;
                    c1940o2 = c1940o;
                } else {
                    long[] jArr12 = new long[mo7713b];
                    int[] iArr11 = new int[mo7713b];
                    long[] jArr13 = new long[mo7713b];
                    int[] iArr12 = new int[mo7713b];
                    int i22 = i3;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    long j4 = 0;
                    long j5 = 0;
                    int i28 = i;
                    int i29 = mo8857H3;
                    int i30 = i5;
                    while (true) {
                        if (i23 >= mo7713b) {
                            i6 = i30;
                            i7 = i25;
                            i8 = i26;
                            break;
                        }
                        long j6 = j5;
                        int i31 = i26;
                        boolean z5 = true;
                        while (i31 == 0) {
                            z5 = c1919a.mo7711a();
                            if (!z5) {
                                break;
                            }
                            int i32 = i30;
                            long j7 = c1919a.f8340d;
                            i31 = c1919a.f8339c;
                            j6 = j7;
                            i30 = i32;
                            i29 = i29;
                            mo7713b = mo7713b;
                        }
                        int i33 = mo7713b;
                        i6 = i30;
                        int i34 = i29;
                        if (!z5) {
                            C2467u.m12054h("AtomParsers", "Unexpected end of chunk data");
                            jArr12 = Arrays.copyOf(jArr12, i23);
                            iArr11 = Arrays.copyOf(iArr11, i23);
                            jArr13 = Arrays.copyOf(jArr13, i23);
                            iArr12 = Arrays.copyOf(iArr12, i23);
                            mo7713b = i23;
                            i7 = i25;
                            i8 = i31;
                            break;
                        }
                        if (c2419b05 != null) {
                            while (i27 == 0 && i28 > 0) {
                                i27 = c2419b05.mo8857H();
                                i25 = c2419b05.mo8880n();
                                i28--;
                            }
                            i27--;
                        }
                        int i35 = i25;
                        jArr12[i23] = j6;
                        iArr11[i23] = c1923e.mo7714c();
                        if (iArr11[i23] > i24) {
                            i24 = iArr11[i23];
                        }
                        jArr13[i23] = j4 + i35;
                        iArr12[i23] = c2419b04 == null ? 1 : 0;
                        if (i23 == i22) {
                            iArr12[i23] = 1;
                            i2--;
                            if (i2 > 0) {
                                i22 = ((C2419b0) C2427f.m11766e(c2419b04)).mo8857H() - 1;
                            }
                        }
                        int i36 = i22;
                        j4 += i34;
                        int i37 = i6 - 1;
                        if (i37 != 0 || i4 <= 0) {
                            i13 = i34;
                            i14 = i4;
                        } else {
                            i37 = c2419b03.mo8857H();
                            i13 = c2419b03.mo8880n();
                            i14 = i4 - 1;
                        }
                        int i38 = i37;
                        i26 = i31 - 1;
                        i23++;
                        j5 = j6 + iArr11[i23];
                        i22 = i36;
                        i29 = i13;
                        mo7713b = i33;
                        i25 = i35;
                        int i39 = i14;
                        i30 = i38;
                        i4 = i39;
                    }
                    long j8 = j4 + i7;
                    if (c2419b05 != null) {
                        while (i28 > 0) {
                            if (c2419b05.mo8857H() != 0) {
                                z3 = false;
                                break;
                            }
                            c2419b05.mo8880n();
                            i28--;
                        }
                    }
                    z3 = true;
                    if (i2 == 0 && i6 == 0 && i8 == 0 && i4 == 0) {
                        i9 = i27;
                        if (i9 == 0 && z3) {
                            c1940o2 = c1940o;
                            i10 = mo7713b;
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
                    c1940o2 = c1940o;
                    int i40 = c1940o2.f8464a;
                    String str2 = !z3 ? ", ctts invalid" : "";
                    i10 = mo7713b;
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
                    C2467u.m12054h("AtomParsers", sb.toString());
                    jArr = jArr12;
                    iArr = iArr11;
                    jArr2 = jArr13;
                    i11 = i24;
                    i12 = i10;
                    j = j8;
                    iArr2 = iArr12;
                }
                long m11911I0 = C2458p0.m11911I0(j, 1000000L, c1940o2.f8466c);
                jArr3 = c1940o2.f8471h;
                if (jArr3 != null) {
                    C2458p0.m11915K0(jArr2, 1000000L, c1940o2.f8466c);
                    return new C1943r(c1940o, jArr, iArr, i11, jArr2, iArr2, m11911I0);
                }
                if (jArr3.length == 1 && c1940o2.f8465b == 1 && jArr2.length >= 2) {
                    long j9 = ((long[]) C2427f.m11766e(c1940o2.f8472i))[0];
                    long m11911I02 = j9 + C2458p0.m11911I0(c1940o2.f8471h[0], c1940o2.f8466c, c1940o2.f8467d);
                    i15 = i12;
                    if (m9221a(jArr2, j, j9, m11911I02)) {
                        long m11911I03 = C2458p0.m11911I0(j9 - jArr2[0], c1940o2.f8469f.f10676z, c1940o2.f8466c);
                        iArr3 = iArr2;
                        j2 = j;
                        long m11911I04 = C2458p0.m11911I0(j - m11911I02, c1940o2.f8469f.f10676z, c1940o2.f8466c);
                        if ((m11911I03 != 0 || m11911I04 != 0) && m11911I03 <= 2147483647L && m11911I04 <= 2147483647L) {
                            c2038u.f9014b = (int) m11911I03;
                            c2038u.f9015c = (int) m11911I04;
                            C2458p0.m11915K0(jArr2, 1000000L, c1940o2.f8466c);
                            return new C1943r(c1940o, jArr, iArr, i11, jArr2, iArr3, C2458p0.m11911I0(c1940o2.f8471h[0], 1000000L, c1940o2.f8467d));
                        }
                        jArr4 = c1940o2.f8471h;
                        if (jArr4.length != 1 && jArr4[0] == 0) {
                            long j10 = ((long[]) C2427f.m11766e(c1940o2.f8472i))[0];
                            for (int i41 = 0; i41 < jArr2.length; i41++) {
                                jArr2[i41] = C2458p0.m11911I0(jArr2[i41] - j10, 1000000L, c1940o2.f8466c);
                            }
                            return new C1943r(c1940o, jArr, iArr, i11, jArr2, iArr3, C2458p0.m11911I0(j2 - j10, 1000000L, c1940o2.f8466c));
                        }
                        boolean z6 = c1940o2.f8465b != 1;
                        int[] iArr13 = new int[jArr4.length];
                        int[] iArr14 = new int[jArr4.length];
                        jArr5 = (long[]) C2427f.m11766e(c1940o2.f8472i);
                        i16 = 0;
                        boolean z7 = false;
                        int i42 = 0;
                        int i43 = 0;
                        while (true) {
                            jArr6 = c1940o2.f8471h;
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
                                long m11911I05 = C2458p0.m11911I0(j12, c1940o2.f8466c, c1940o2.f8467d);
                                iArr13[i16] = C2458p0.m11960h(jArr2, j11, true, true);
                                iArr14[i16] = C2458p0.m11952d(jArr2, j11 + m11911I05, z6, false);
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
                        while (i17 < c1940o2.f8471h.length) {
                            long j14 = c1940o2.f8472i[i17];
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
                                jArr16[i45] = C2458p0.m11911I0(j13, 1000000L, c1940o2.f8467d) + C2458p0.m11911I0(Math.max(0L, jArr2[i46] - j14), 1000000L, c1940o2.f8466c);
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
                            j13 += c1940o2.f8471h[i51];
                            i17 = i51 + 1;
                            iArr3 = iArr6;
                            jArr2 = jArr2;
                            iArr13 = iArr4;
                            iArr15 = iArr20;
                            jArr15 = jArr15;
                            i44 = i49;
                            iArr14 = iArr18;
                        }
                        return new C1943r(c1940o, jArr15, iArr16, i44, jArr16, iArr17, C2458p0.m11911I0(j13, 1000000L, c1940o2.f8467d));
                    }
                } else {
                    i15 = i12;
                }
                iArr3 = iArr2;
                j2 = j;
                jArr4 = c1940o2.f8471h;
                if (jArr4.length != 1) {
                }
                if (c1940o2.f8465b != 1) {
                }
                int[] iArr132 = new int[jArr4.length];
                int[] iArr142 = new int[jArr4.length];
                jArr5 = (long[]) C2427f.m11766e(c1940o2.f8472i);
                i16 = 0;
                boolean z72 = false;
                int i422 = 0;
                int i432 = 0;
                while (true) {
                    jArr6 = c1940o2.f8471h;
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
                while (i17 < c1940o2.f8471h.length) {
                }
                return new C1943r(c1940o, jArr15, iArr16, i442, jArr162, iArr17, C2458p0.m11911I0(j132, 1000000L, c1940o2.f8467d));
            }
            c2419b04 = null;
        } else {
            i2 = 0;
        }
        i3 = -1;
        mo7712a = c1923e.mo7712a();
        String str3 = c1940o.f8469f.f10662l;
        if (mo7712a == -1) {
        }
        i4 = mo8857H;
        i5 = mo8857H2;
        z2 = false;
        if (!z2) {
        }
        long m11911I06 = C2458p0.m11911I0(j, 1000000L, c1940o2.f8466c);
        jArr3 = c1940o2.f8471h;
        if (jArr3 != null) {
        }
    }

    /* renamed from: v */
    private static C1921c m9242v(C2419b0 c2419b0, int i, int i2, String str, C1818t c1818t, boolean z) {
        int i3;
        c2419b0.mo8865P(12);
        int mo8880n = c2419b0.mo8880n();
        C1921c c1921c = new C1921c(mo8880n);
        for (int i4 = 0; i4 < mo8880n; i4++) {
            int mo8871e = c2419b0.mo8871e();
            int mo8880n2 = c2419b0.mo8880n();
            C2427f.m11768g(mo8880n2 > 0, "childAtomSize should be positive");
            int mo8880n3 = c2419b0.mo8880n();
            if (mo8880n3 == 1635148593 || mo8880n3 == 1635148595 || mo8880n3 == 1701733238 || mo8880n3 == 1831958048 || mo8880n3 == 1836070006 || mo8880n3 == 1752589105 || mo8880n3 == 1751479857 || mo8880n3 == 1932670515 || mo8880n3 == 1987063864 || mo8880n3 == 1987063865 || mo8880n3 == 1635135537 || mo8880n3 == 1685479798 || mo8880n3 == 1685479729 || mo8880n3 == 1685481573 || mo8880n3 == 1685481521) {
                i3 = mo8871e;
                m9220C(c2419b0, mo8880n3, i3, mo8880n2, i, i2, c1818t, c1921c, i4);
            } else if (mo8880n3 == 1836069985 || mo8880n3 == 1701733217 || mo8880n3 == 1633889587 || mo8880n3 == 1700998451 || mo8880n3 == 1633889588 || mo8880n3 == 1685353315 || mo8880n3 == 1685353317 || mo8880n3 == 1685353320 || mo8880n3 == 1685353324 || mo8880n3 == 1935764850 || mo8880n3 == 1935767394 || mo8880n3 == 1819304813 || mo8880n3 == 1936684916 || mo8880n3 == 1953984371 || mo8880n3 == 778924082 || mo8880n3 == 778924083 || mo8880n3 == 1634492771 || mo8880n3 == 1634492791 || mo8880n3 == 1970037111 || mo8880n3 == 1332770163 || mo8880n3 == 1716281667) {
                i3 = mo8871e;
                m9225e(c2419b0, mo8880n3, mo8871e, mo8880n2, i, str, z, c1818t, c1921c, i4);
            } else {
                if (mo8880n3 == 1414810956 || mo8880n3 == 1954034535 || mo8880n3 == 2004251764 || mo8880n3 == 1937010800 || mo8880n3 == 1664495672) {
                    m9243w(c2419b0, mo8880n3, mo8871e, mo8880n2, i, str, c1921c);
                } else if (mo8880n3 == 1835365492) {
                    m9234n(c2419b0, mo8880n3, mo8871e, i, c1921c);
                } else if (mo8880n3 == 1667329389) {
                    c1921c.f8347b = new C2503v0.C2505b().mo9063R(i).mo9076e0("application/x-camera-motion").mo9050E();
                }
                i3 = mo8871e;
            }
            c2419b0.mo8865P(i3 + mo8880n2);
        }
        return c1921c;
    }

    /* renamed from: w */
    private static void m9243w(C2419b0 c2419b0, int i, int i2, int i3, int i4, String str, C1921c c1921c) {
        c2419b0.mo8865P(i2 + 8 + 8);
        String str2 = "application/ttml+xml";
        AbstractC2716q abstractC2716q = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = (i3 - 8) - 8;
                byte[] bArr = new byte[i5];
                c2419b0.mo8876j(bArr, 0, i5);
                abstractC2716q = AbstractC2716q.m13329q(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else if (i != 1664495672) {
                throw new IllegalStateException();
            } else {
                c1921c.f8349d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        c1921c.f8347b = new C2503v0.C2505b().mo9063R(i4).mo9076e0(str2).mo9067V(str).mo9080i0(j).mo9065T(abstractC2716q).mo9050E();
    }

    /* renamed from: x */
    private static C1924f m9244x(C2419b0 c2419b0) {
        boolean z;
        int i = 8;
        c2419b0.mo8865P(8);
        int m9213c = AbstractC1915e.m9213c(c2419b0.mo8880n());
        c2419b0.mo8866Q(m9213c == 0 ? 8 : 16);
        int mo8880n = c2419b0.mo8880n();
        c2419b0.mo8866Q(4);
        int mo8871e = c2419b0.mo8871e();
        if (m9213c == 0) {
            i = 4;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            } else if (c2419b0.mo8870d()[mo8871e + i3] != -1) {
                z = false;
                break;
            } else {
                i3++;
            }
        }
        long j = -9223372036854775807L;
        if (z) {
            c2419b0.mo8866Q(i);
        } else {
            long mo8855F = m9213c == 0 ? c2419b0.mo8855F() : c2419b0.mo8858I();
            if (mo8855F != 0) {
                j = mo8855F;
            }
        }
        c2419b0.mo8866Q(16);
        int mo8880n2 = c2419b0.mo8880n();
        int mo8880n3 = c2419b0.mo8880n();
        c2419b0.mo8866Q(4);
        int mo8880n4 = c2419b0.mo8880n();
        int mo8880n5 = c2419b0.mo8880n();
        if (mo8880n2 == 0 && mo8880n3 == 65536 && mo8880n4 == -65536 && mo8880n5 == 0) {
            i2 = 90;
        } else if (mo8880n2 == 0 && mo8880n3 == -65536 && mo8880n4 == 65536 && mo8880n5 == 0) {
            i2 = SubsamplingScaleImageView.ORIENTATION_270;
        } else if (mo8880n2 == -65536 && mo8880n3 == 0 && mo8880n4 == 0 && mo8880n5 == -65536) {
            i2 = 180;
        }
        return new C1924f(mo8880n, j, i2);
    }

    /* renamed from: y */
    private static C1940o m9245y(AbstractC1915e.C1916a c1916a, AbstractC1915e.C1917b c1917b, long j, C1818t c1818t, boolean z, boolean z2) {
        AbstractC1915e.C1917b c1917b2;
        long j2;
        long[] jArr;
        long[] jArr2;
        AbstractC1915e.C1916a mo7709f;
        Pair<long[], long[]> m9227g;
        AbstractC1915e.C1916a c1916a2 = (AbstractC1915e.C1916a) C2427f.m11766e(c1916a.mo7709f(1835297121));
        int m9223c = m9223c(m9230j(((AbstractC1915e.C1917b) C2427f.m11766e(c1916a2.mo7710g(1751411826))).f8335b));
        if (m9223c == -1) {
            return null;
        }
        C1924f m9244x = m9244x(((AbstractC1915e.C1917b) C2427f.m11766e(c1916a.mo7710g(1953196132))).f8335b);
        long j3 = -9223372036854775807L;
        if (j == -9223372036854775807L) {
            c1917b2 = c1917b;
            j2 = m9244x.f8359b;
        } else {
            c1917b2 = c1917b;
            j2 = j;
        }
        long m9235o = m9235o(c1917b2.f8335b);
        if (j2 != -9223372036854775807L) {
            j3 = C2458p0.m11911I0(j2, 1000000L, m9235o);
        }
        long j4 = j3;
        Pair<Long, String> m9232l = m9232l(((AbstractC1915e.C1917b) C2427f.m11766e(c1916a2.mo7710g(1835296868))).f8335b);
        C1921c m9242v = m9242v(((AbstractC1915e.C1917b) C2427f.m11766e(((AbstractC1915e.C1916a) C2427f.m11766e(((AbstractC1915e.C1916a) C2427f.m11766e(c1916a2.mo7709f(1835626086))).mo7709f(1937007212))).mo7710g(1937011556))).f8335b, m9244x.f8358a, m9244x.f8360c, (String) m9232l.second, c1818t, z2);
        if (z || (mo7709f = c1916a.mo7709f(1701082227)) == null || (m9227g = m9227g(mo7709f)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            jArr2 = (long[]) m9227g.second;
            jArr = (long[]) m9227g.first;
        }
        if (m9242v.f8347b != null) {
            return new C1940o(m9244x.f8358a, m9223c, ((Long) m9232l.first).longValue(), m9235o, j4, m9242v.f8347b, m9242v.f8349d, m9242v.f8346a, m9242v.f8348c, jArr, jArr2);
        }
        return null;
    }

    /* renamed from: z */
    public static List<C1943r> m9246z(AbstractC1915e.C1916a c1916a, C2038u c2038u, long j, C1818t c1818t, boolean z, boolean z2, AbstractC2625e<C1940o, C1940o> abstractC2625e) {
        C1940o apply;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c1916a.f8334d.size(); i++) {
            AbstractC1915e.C1916a c1916a2 = c1916a.f8334d.get(i);
            if (c1916a2.f8331a == 1953653099 && (apply = abstractC2625e.apply(m9245y(c1916a2, (AbstractC1915e.C1917b) C2427f.m11766e(c1916a.mo7710g(1836476516)), j, c1818t, z, z2))) != null) {
                arrayList.add(m9241u(apply, (AbstractC1915e.C1916a) C2427f.m11766e(((AbstractC1915e.C1916a) C2427f.m11766e(((AbstractC1915e.C1916a) C2427f.m11766e(c1916a2.mo7709f(1835297121))).mo7709f(1835626086))).mo7709f(1937007212)), c2038u));
            }
        }
        return arrayList;
    }
}

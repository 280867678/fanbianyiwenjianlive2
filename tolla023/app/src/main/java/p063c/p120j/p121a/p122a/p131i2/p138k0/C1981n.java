package p063c.p120j.p121a.p122a.p131i2.p138k0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.i2.k0.n */
/* loaded from: classes.dex */
final class C1981n {

    /* renamed from: a */
    private static final int[] f8497a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: a */
    private static boolean m20211a(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : f8497a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m20210b(AbstractC1952k abstractC1952k) {
        return m20209c(abstractC1952k, true, false);
    }

    /* renamed from: c */
    private static boolean m20209c(AbstractC1952k abstractC1952k, boolean z, boolean z2) {
        boolean z3;
        long mo19906b = abstractC1952k.mo19906b();
        long j = IjkMediaMeta.AV_CH_TOP_FRONT_LEFT;
        long j2 = -1;
        int i = (mo19906b > (-1L) ? 1 : (mo19906b == (-1L) ? 0 : -1));
        if (i != 0 && mo19906b <= IjkMediaMeta.AV_CH_TOP_FRONT_LEFT) {
            j = mo19906b;
        }
        int i2 = (int) j;
        C2461b0 c2461b0 = new C2461b0(64);
        boolean z4 = false;
        int i3 = 0;
        boolean z5 = false;
        while (i3 < i2) {
            c2461b0.m18620L(8);
            byte[] m18611d = c2461b0.m18611d();
            int i4 = z4 ? 1 : 0;
            int i5 = z4 ? 1 : 0;
            int i6 = z4 ? 1 : 0;
            int i7 = z4 ? 1 : 0;
            if (!abstractC1952k.mo19904e(m18611d, i4, 8, true)) {
                break;
            }
            long m18626F = c2461b0.m18626F();
            int m18601n = c2461b0.m18601n();
            int i8 = 16;
            if (m18626F == 1) {
                abstractC1952k.mo19896o(c2461b0.m18611d(), 8, 8);
                c2461b0.m18617O(16);
                m18626F = c2461b0.m18592w();
            } else {
                if (m18626F == 0) {
                    long mo19906b2 = abstractC1952k.mo19906b();
                    if (mo19906b2 != j2) {
                        m18626F = (mo19906b2 - abstractC1952k.mo19903f()) + 8;
                    }
                }
                i8 = 8;
            }
            long j3 = i8;
            if (m18626F < j3) {
                return z4;
            }
            i3 += i8;
            if (m18601n == 1836019574) {
                i2 += (int) m18626F;
                if (i != 0 && i2 > mo19906b) {
                    i2 = (int) mo19906b;
                }
                j2 = -1;
            } else if (m18601n == 1836019558 || m18601n == 1836475768) {
                z3 = true;
                break;
            } else {
                long j4 = mo19906b;
                if ((i3 + m18626F) - j3 >= i2) {
                    break;
                }
                int i9 = (int) (m18626F - j3);
                i3 += i9;
                if (m18601n == 1718909296) {
                    if (i9 < 8) {
                        return false;
                    }
                    c2461b0.m18620L(i9);
                    abstractC1952k.mo19896o(c2461b0.m18611d(), 0, i9);
                    int i10 = i9 / 4;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= i10) {
                            break;
                        }
                        if (i11 == 1) {
                            c2461b0.m18615Q(4);
                        } else if (m20211a(c2461b0.m18601n(), z2)) {
                            z5 = true;
                            break;
                        }
                        i11++;
                    }
                    if (!z5) {
                        return false;
                    }
                } else if (i9 != 0) {
                    abstractC1952k.mo19902g(i9);
                }
                mo19906b = j4;
                j2 = -1;
                z4 = false;
            }
        }
        z3 = false;
        return z5 && z == z3;
    }

    /* renamed from: d */
    public static boolean m20208d(AbstractC1952k abstractC1952k, boolean z) {
        return m20209c(abstractC1952k, false, z);
    }
}

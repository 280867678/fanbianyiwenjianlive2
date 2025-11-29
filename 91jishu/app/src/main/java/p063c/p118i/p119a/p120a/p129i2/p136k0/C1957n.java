package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.k0.n */
/* loaded from: classes.dex */
final class C1957n {

    /* renamed from: a */
    private static final int[] f8469a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: a */
    private static boolean m19204a(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : f8469a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m19203b(AbstractC1928k abstractC1928k) {
        return m19202c(abstractC1928k, true, false);
    }

    /* renamed from: c */
    private static boolean m19202c(AbstractC1928k abstractC1928k, boolean z, boolean z2) {
        boolean z3;
        long mo18899b = abstractC1928k.mo18899b();
        long j = IjkMediaMeta.AV_CH_TOP_FRONT_LEFT;
        long j2 = -1;
        int i = (mo18899b > (-1L) ? 1 : (mo18899b == (-1L) ? 0 : -1));
        if (i != 0 && mo18899b <= IjkMediaMeta.AV_CH_TOP_FRONT_LEFT) {
            j = mo18899b;
        }
        int i2 = (int) j;
        C2437b0 c2437b0 = new C2437b0(64);
        boolean z4 = false;
        int i3 = 0;
        boolean z5 = false;
        while (i3 < i2) {
            c2437b0.m17613L(8);
            byte[] m17604d = c2437b0.m17604d();
            int i4 = z4 ? 1 : 0;
            int i5 = z4 ? 1 : 0;
            int i6 = z4 ? 1 : 0;
            int i7 = z4 ? 1 : 0;
            if (!abstractC1928k.mo18897e(m17604d, i4, 8, true)) {
                break;
            }
            long m17619F = c2437b0.m17619F();
            int m17594n = c2437b0.m17594n();
            int i8 = 16;
            if (m17619F == 1) {
                abstractC1928k.mo18889o(c2437b0.m17604d(), 8, 8);
                c2437b0.m17610O(16);
                m17619F = c2437b0.m17585w();
            } else {
                if (m17619F == 0) {
                    long mo18899b2 = abstractC1928k.mo18899b();
                    if (mo18899b2 != j2) {
                        m17619F = (mo18899b2 - abstractC1928k.mo18896f()) + 8;
                    }
                }
                i8 = 8;
            }
            long j3 = i8;
            if (m17619F < j3) {
                return z4;
            }
            i3 += i8;
            if (m17594n == 1836019574) {
                i2 += (int) m17619F;
                if (i != 0 && i2 > mo18899b) {
                    i2 = (int) mo18899b;
                }
                j2 = -1;
            } else if (m17594n == 1836019558 || m17594n == 1836475768) {
                z3 = true;
                break;
            } else {
                long j4 = mo18899b;
                if ((i3 + m17619F) - j3 >= i2) {
                    break;
                }
                int i9 = (int) (m17619F - j3);
                i3 += i9;
                if (m17594n == 1718909296) {
                    if (i9 < 8) {
                        return false;
                    }
                    c2437b0.m17613L(i9);
                    abstractC1928k.mo18889o(c2437b0.m17604d(), 0, i9);
                    int i10 = i9 / 4;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= i10) {
                            break;
                        }
                        if (i11 == 1) {
                            c2437b0.m17608Q(4);
                        } else if (m19204a(c2437b0.m17594n(), z2)) {
                            z5 = true;
                            break;
                        }
                        i11++;
                    }
                    if (!z5) {
                        return false;
                    }
                } else if (i9 != 0) {
                    abstractC1928k.mo18895g(i9);
                }
                mo18899b = j4;
                j2 = -1;
                z4 = false;
            }
        }
        z3 = false;
        return z5 && z == z3;
    }

    /* renamed from: d */
    public static boolean m19201d(AbstractC1928k abstractC1928k, boolean z) {
        return m19202c(abstractC1928k, false, z);
    }
}

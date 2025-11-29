package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.k0.n */
/* loaded from: classes.dex */
final class C1939n {

    /* renamed from: a */
    private static final int[] f8463a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: a */
    private static boolean m9373a(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : f8463a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m9374b(AbstractC1910k abstractC1910k) {
        return m9375c(abstractC1910k, true, false);
    }

    /* renamed from: c */
    private static boolean m9375c(AbstractC1910k abstractC1910k, boolean z, boolean z2) {
        boolean z3;
        long mo7642b = abstractC1910k.mo7642b();
        long j = IjkMediaMeta.AV_CH_TOP_FRONT_LEFT;
        long j2 = -1;
        int i = (mo7642b > (-1L) ? 1 : (mo7642b == (-1L) ? 0 : -1));
        if (i != 0 && mo7642b <= IjkMediaMeta.AV_CH_TOP_FRONT_LEFT) {
            j = mo7642b;
        }
        int i2 = (int) j;
        C2419b0 c2419b0 = new C2419b0(64);
        boolean z4 = false;
        int i3 = 0;
        boolean z5 = false;
        while (i3 < i2) {
            c2419b0.mo8861L(8);
            byte[] mo8870d = c2419b0.mo8870d();
            int i4 = z4 ? 1 : 0;
            int i5 = z4 ? 1 : 0;
            int i6 = z4 ? 1 : 0;
            int i7 = z4 ? 1 : 0;
            if (!abstractC1910k.mo7644e(mo8870d, i4, 8, true)) {
                break;
            }
            long mo8855F = c2419b0.mo8855F();
            int mo8880n = c2419b0.mo8880n();
            int i8 = 16;
            if (mo8855F == 1) {
                abstractC1910k.mo7653o(c2419b0.mo8870d(), 8, 8);
                c2419b0.mo8864O(16);
                mo8855F = c2419b0.mo8889w();
            } else {
                if (mo8855F == 0) {
                    long mo7642b2 = abstractC1910k.mo7642b();
                    if (mo7642b2 != j2) {
                        mo8855F = (mo7642b2 - abstractC1910k.mo7645f()) + 8;
                    }
                }
                i8 = 8;
            }
            long j3 = i8;
            if (mo8855F < j3) {
                return z4;
            }
            i3 += i8;
            if (mo8880n == 1836019574) {
                i2 += (int) mo8855F;
                if (i != 0 && i2 > mo7642b) {
                    i2 = (int) mo7642b;
                }
                j2 = -1;
            } else if (mo8880n == 1836019558 || mo8880n == 1836475768) {
                z3 = true;
                break;
            } else {
                long j4 = mo7642b;
                if ((i3 + mo8855F) - j3 >= i2) {
                    break;
                }
                int i9 = (int) (mo8855F - j3);
                i3 += i9;
                if (mo8880n == 1718909296) {
                    if (i9 < 8) {
                        return false;
                    }
                    c2419b0.mo8861L(i9);
                    abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, i9);
                    int i10 = i9 / 4;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= i10) {
                            break;
                        }
                        if (i11 == 1) {
                            c2419b0.mo8866Q(4);
                        } else if (m9373a(c2419b0.mo8880n(), z2)) {
                            z5 = true;
                            break;
                        }
                        i11++;
                    }
                    if (!z5) {
                        return false;
                    }
                } else if (i9 != 0) {
                    abstractC1910k.mo7646g(i9);
                }
                mo7642b = j4;
                j2 = -1;
                z4 = false;
            }
        }
        z3 = false;
        return z5 && z == z3;
    }

    /* renamed from: d */
    public static boolean m9376d(AbstractC1910k abstractC1910k, boolean z) {
        return m9375c(abstractC1910k, false, z);
    }
}

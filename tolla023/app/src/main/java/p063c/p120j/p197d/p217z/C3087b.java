package p063c.p120j.p197d.p217z;

import java.util.Map;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2960f;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p217z.p218c.EnumC3102f;
import p063c.p120j.p197d.p217z.p220e.C3119b;
import p063c.p120j.p197d.p217z.p220e.C3120c;
import p063c.p120j.p197d.p217z.p220e.C3124f;

/* renamed from: c.j.d.z.b */
/* loaded from: classes.dex */
public final class C3087b {
    /* renamed from: b */
    private static C2982b m16221b(C3124f c3124f, int i, int i2, int i3) {
        C3119b m16079a = c3124f.m16079a();
        if (m16079a != null) {
            int m16131e = m16079a.m16131e();
            int m16132d = m16079a.m16132d();
            int i4 = i3 << 1;
            int i5 = m16131e + i4;
            int i6 = i4 + m16132d;
            int max = Math.max(i, i5);
            int max2 = Math.max(i2, i6);
            int min = Math.min(max / i5, max2 / i6);
            int i7 = (max - (m16131e * min)) / 2;
            int i8 = (max2 - (m16132d * min)) / 2;
            C2982b c2982b = new C2982b(max, max2);
            int i9 = 0;
            while (i9 < m16132d) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < m16131e) {
                    if (m16079a.m16134b(i11, i9) == 1) {
                        c2982b.m16673m(i10, i8, min, min);
                    }
                    i11++;
                    i10 += min;
                }
                i9++;
                i8 += min;
            }
            return c2982b;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public C2982b m16222a(String str, EnumC2955a enumC2955a, int i, int i2, Map<EnumC2960f, ?> map) {
        if (!str.isEmpty()) {
            if (enumC2955a != EnumC2955a.QR_CODE) {
                throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(enumC2955a)));
            }
            if (i < 0 || i2 < 0) {
                throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
            }
            EnumC3102f enumC3102f = EnumC3102f.L;
            int i3 = 4;
            if (map != null) {
                EnumC2960f enumC2960f = EnumC2960f.ERROR_CORRECTION;
                if (map.containsKey(enumC2960f)) {
                    enumC3102f = EnumC3102f.valueOf(map.get(enumC2960f).toString());
                }
                EnumC2960f enumC2960f2 = EnumC2960f.MARGIN;
                if (map.containsKey(enumC2960f2)) {
                    i3 = Integer.parseInt(map.get(enumC2960f2).toString());
                }
            }
            return m16221b(C3120c.m16115n(str, enumC3102f, map), i, i2, i3);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}

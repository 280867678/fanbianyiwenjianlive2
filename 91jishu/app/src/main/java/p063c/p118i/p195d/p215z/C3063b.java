package p063c.p118i.p195d.p215z;

import java.util.Map;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2936f;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p215z.p216c.EnumC3078f;
import p063c.p118i.p195d.p215z.p218e.C3095b;
import p063c.p118i.p195d.p215z.p218e.C3096c;
import p063c.p118i.p195d.p215z.p218e.C3100f;

/* renamed from: c.i.d.z.b */
/* loaded from: classes.dex */
public final class C3063b {
    /* renamed from: b */
    private static C2958b m15214b(C3100f c3100f, int i, int i2, int i3) {
        C3095b m15072a = c3100f.m15072a();
        if (m15072a != null) {
            int m15124e = m15072a.m15124e();
            int m15125d = m15072a.m15125d();
            int i4 = i3 << 1;
            int i5 = m15124e + i4;
            int i6 = i4 + m15125d;
            int max = Math.max(i, i5);
            int max2 = Math.max(i2, i6);
            int min = Math.min(max / i5, max2 / i6);
            int i7 = (max - (m15124e * min)) / 2;
            int i8 = (max2 - (m15125d * min)) / 2;
            C2958b c2958b = new C2958b(max, max2);
            int i9 = 0;
            while (i9 < m15125d) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < m15124e) {
                    if (m15072a.m15127b(i11, i9) == 1) {
                        c2958b.m15666n(i10, i8, min, min);
                    }
                    i11++;
                    i10 += min;
                }
                i9++;
                i8 += min;
            }
            return c2958b;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public C2958b m15215a(String str, EnumC2931a enumC2931a, int i, int i2, Map<EnumC2936f, ?> map) {
        if (!str.isEmpty()) {
            if (enumC2931a != EnumC2931a.QR_CODE) {
                throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(enumC2931a)));
            }
            if (i < 0 || i2 < 0) {
                throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
            }
            EnumC3078f enumC3078f = EnumC3078f.L;
            int i3 = 4;
            if (map != null) {
                EnumC2936f enumC2936f = EnumC2936f.ERROR_CORRECTION;
                if (map.containsKey(enumC2936f)) {
                    enumC3078f = EnumC3078f.valueOf(map.get(enumC2936f).toString());
                }
                EnumC2936f enumC2936f2 = EnumC2936f.MARGIN;
                if (map.containsKey(enumC2936f2)) {
                    i3 = Integer.parseInt(map.get(enumC2936f2).toString());
                }
            }
            return m15214b(C3096c.m15108n(str, enumC3078f, map), i, i2, i3);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}

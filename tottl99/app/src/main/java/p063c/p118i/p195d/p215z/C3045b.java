package p063c.p118i.p195d.p215z;

import java.util.Map;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2918f;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p215z.p216c.EnumC3060f;
import p063c.p118i.p195d.p215z.p218e.C3077b;
import p063c.p118i.p195d.p215z.p218e.C3078c;
import p063c.p118i.p195d.p215z.p218e.C3082f;

/* renamed from: c.i.d.z.b */
/* loaded from: classes.dex */
public final class C3045b {
    /* renamed from: b */
    private static C2940b m14544b(C3082f c3082f, int i, int i2, int i3) {
        C3077b mo10503a = c3082f.mo10503a();
        if (mo10503a != null) {
            int mo10499e = mo10503a.mo10499e();
            int mo10498d = mo10503a.mo10498d();
            int i4 = i3 << 1;
            int i5 = mo10499e + i4;
            int i6 = i4 + mo10498d;
            int max = Math.max(i, i5);
            int max2 = Math.max(i2, i6);
            int min = Math.min(max / i5, max2 / i6);
            int i7 = (max - (mo10499e * min)) / 2;
            int i8 = (max2 - (mo10498d * min)) / 2;
            C2940b c2940b = new C2940b(max, max2);
            int i9 = 0;
            while (i9 < mo10498d) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < mo10499e) {
                    if (mo10503a.mo10496b(i11, i9) == 1) {
                        c2940b.mo10200n(i10, i8, min, min);
                    }
                    i11++;
                    i10 += min;
                }
                i9++;
                i8 += min;
            }
            return c2940b;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public C2940b mo10438a(String str, EnumC2913a enumC2913a, int i, int i2, Map<EnumC2918f, ?> map) {
        if (!str.isEmpty()) {
            if (enumC2913a != EnumC2913a.QR_CODE) {
                throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(enumC2913a)));
            }
            if (i < 0 || i2 < 0) {
                throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
            }
            EnumC3060f enumC3060f = EnumC3060f.L;
            int i3 = 4;
            if (map != null) {
                EnumC2918f enumC2918f = EnumC2918f.ERROR_CORRECTION;
                if (map.containsKey(enumC2918f)) {
                    enumC3060f = EnumC3060f.valueOf(map.get(enumC2918f).toString());
                }
                EnumC2918f enumC2918f2 = EnumC2918f.MARGIN;
                if (map.containsKey(enumC2918f2)) {
                    i3 = Integer.parseInt(map.get(enumC2918f2).toString());
                }
            }
            return m14544b(C3078c.m14651n(str, enumC3060f, map), i, i2, i3);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}

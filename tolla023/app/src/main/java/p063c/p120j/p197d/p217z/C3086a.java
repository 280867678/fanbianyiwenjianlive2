package p063c.p120j.p197d.p217z;

import java.util.List;
import java.util.Map;
import p063c.p120j.p197d.AbstractC2967m;
import p063c.p120j.p197d.C2957c;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.EnumC2970p;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.C2985e;
import p063c.p120j.p197d.p201u.C2987g;
import p063c.p120j.p197d.p217z.p218c.C3101e;
import p063c.p120j.p197d.p217z.p218c.C3105i;
import p063c.p120j.p197d.p217z.p219d.C3111c;

/* renamed from: c.j.d.z.a */
/* loaded from: classes.dex */
public class C3086a implements AbstractC2967m {

    /* renamed from: a */
    private static final C2971q[] f12809a = new C2971q[0];

    /* renamed from: b */
    private final C3101e f12810b = new C3101e();

    /* renamed from: b */
    private static C2982b m16224b(C2982b c2982b) {
        int[] m16677i = c2982b.m16677i();
        int[] m16681e = c2982b.m16681e();
        if (m16677i == null || m16681e == null) {
            throw C2964j.m16756a();
        }
        float m16223c = m16223c(m16677i, c2982b);
        int i = m16677i[1];
        int i2 = m16681e[1];
        int i3 = m16677i[0];
        int i4 = m16681e[0];
        if (i3 >= i4 || i >= i2) {
            throw C2964j.m16756a();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= c2982b.m16676j()) {
            throw C2964j.m16756a();
        }
        int round = Math.round(((i4 - i3) + 1) / m16223c);
        int round2 = Math.round((i5 + 1) / m16223c);
        if (round <= 0 || round2 <= 0) {
            throw C2964j.m16756a();
        }
        if (round2 != round) {
            throw C2964j.m16756a();
        }
        int i6 = (int) (m16223c / 2.0f);
        int i7 = i + i6;
        int i8 = i3 + i6;
        int i9 = (((int) ((round - 1) * m16223c)) + i8) - i4;
        if (i9 > 0) {
            if (i9 > i6) {
                throw C2964j.m16756a();
            }
            i8 -= i9;
        }
        int i10 = (((int) ((round2 - 1) * m16223c)) + i7) - i2;
        if (i10 > 0) {
            if (i10 > i6) {
                throw C2964j.m16756a();
            }
            i7 -= i10;
        }
        C2982b c2982b2 = new C2982b(round, round2);
        for (int i11 = 0; i11 < round2; i11++) {
            int i12 = ((int) (i11 * m16223c)) + i7;
            for (int i13 = 0; i13 < round; i13++) {
                if (c2982b.m16682d(((int) (i13 * m16223c)) + i8, i12)) {
                    c2982b2.m16674l(i13, i11);
                }
            }
        }
        return c2982b2;
    }

    /* renamed from: c */
    private static float m16223c(int[] iArr, C2982b c2982b) {
        int m16679g = c2982b.m16679g();
        int m16676j = c2982b.m16676j();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < m16676j && i2 < m16679g) {
            if (z != c2982b.m16682d(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i == m16676j || i2 == m16679g) {
            throw C2964j.m16756a();
        }
        return (i - iArr[0]) / 7.0f;
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    /* renamed from: a */
    public final C2969o mo16225a(C2957c c2957c, Map<EnumC2959e, ?> map) {
        C2971q[] m16652b;
        C2985e c2985e;
        if (map == null || !map.containsKey(EnumC2959e.PURE_BARCODE)) {
            C2987g m16166e = new C3111c(c2957c.m16772a()).m16166e(map);
            C2985e m16201b = this.f12810b.m16201b(m16166e.m16653a(), map);
            m16652b = m16166e.m16652b();
            c2985e = m16201b;
        } else {
            c2985e = this.f12810b.m16201b(m16224b(c2957c.m16772a()), map);
            m16652b = f12809a;
        }
        if (c2985e.m16663d() instanceof C3105i) {
            ((C3105i) c2985e.m16663d()).m16194a(m16652b);
        }
        C2969o c2969o = new C2969o(c2985e.m16659h(), c2985e.m16662e(), m16652b, EnumC2955a.QR_CODE);
        List<byte[]> m16666a = c2985e.m16666a();
        if (m16666a != null) {
            c2969o.m16745h(EnumC2970p.BYTE_SEGMENTS, m16666a);
        }
        String m16665b = c2985e.m16665b();
        if (m16665b != null) {
            c2969o.m16745h(EnumC2970p.ERROR_CORRECTION_LEVEL, m16665b);
        }
        if (c2985e.m16658i()) {
            c2969o.m16745h(EnumC2970p.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(c2985e.m16660g()));
            c2969o.m16745h(EnumC2970p.STRUCTURED_APPEND_PARITY, Integer.valueOf(c2985e.m16661f()));
        }
        return c2969o;
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    public void reset() {
    }
}

package p063c.p120j.p197d.p204v;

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
import p063c.p120j.p197d.p204v.p205b.C3006d;
import p063c.p120j.p197d.p204v.p206c.C3011a;

/* renamed from: c.j.d.v.a */
/* loaded from: classes.dex */
public final class C3000a implements AbstractC2967m {

    /* renamed from: a */
    private static final C2971q[] f12599a = new C2971q[0];

    /* renamed from: b */
    private final C3006d f12600b = new C3006d();

    /* renamed from: b */
    private static C2982b m16597b(C2982b c2982b) {
        int[] m16677i = c2982b.m16677i();
        int[] m16681e = c2982b.m16681e();
        if (m16677i == null || m16681e == null) {
            throw C2964j.m16756a();
        }
        int m16596c = m16596c(m16677i, c2982b);
        int i = m16677i[1];
        int i2 = m16681e[1];
        int i3 = m16677i[0];
        int i4 = ((m16681e[0] - i3) + 1) / m16596c;
        int i5 = ((i2 - i) + 1) / m16596c;
        if (i4 <= 0 || i5 <= 0) {
            throw C2964j.m16756a();
        }
        int i6 = m16596c / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        C2982b c2982b2 = new C2982b(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * m16596c) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (c2982b.m16682d((i11 * m16596c) + i8, i10)) {
                    c2982b2.m16674l(i11, i9);
                }
            }
        }
        return c2982b2;
    }

    /* renamed from: c */
    private static int m16596c(int[] iArr, C2982b c2982b) {
        int m16676j = c2982b.m16676j();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < m16676j && c2982b.m16682d(i, i2)) {
            i++;
        }
        if (i != m16676j) {
            int i3 = i - iArr[0];
            if (i3 == 0) {
                throw C2964j.m16756a();
            }
            return i3;
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    /* renamed from: a */
    public C2969o mo16225a(C2957c c2957c, Map<EnumC2959e, ?> map) {
        C2971q[] m16652b;
        C2985e c2985e;
        if (map == null || !map.containsKey(EnumC2959e.PURE_BARCODE)) {
            C2987g m16556c = new C3011a(c2957c.m16772a()).m16556c();
            C2985e m16572b = this.f12600b.m16572b(m16556c.m16653a());
            m16652b = m16556c.m16652b();
            c2985e = m16572b;
        } else {
            c2985e = this.f12600b.m16572b(m16597b(c2957c.m16772a()));
            m16652b = f12599a;
        }
        C2969o c2969o = new C2969o(c2985e.m16659h(), c2985e.m16662e(), m16652b, EnumC2955a.DATA_MATRIX);
        List<byte[]> m16666a = c2985e.m16666a();
        if (m16666a != null) {
            c2969o.m16745h(EnumC2970p.BYTE_SEGMENTS, m16666a);
        }
        String m16665b = c2985e.m16665b();
        if (m16665b != null) {
            c2969o.m16745h(EnumC2970p.ERROR_CORRECTION_LEVEL, m16665b);
        }
        return c2969o;
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    public void reset() {
    }
}

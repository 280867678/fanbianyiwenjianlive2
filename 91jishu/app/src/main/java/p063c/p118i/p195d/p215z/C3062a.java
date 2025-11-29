package p063c.p118i.p195d.p215z;

import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2943m;
import p063c.p118i.p195d.C2933c;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.EnumC2946p;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.C2961e;
import p063c.p118i.p195d.p199u.C2963g;
import p063c.p118i.p195d.p215z.p216c.C3077e;
import p063c.p118i.p195d.p215z.p216c.C3081i;
import p063c.p118i.p195d.p215z.p217d.C3087c;

/* renamed from: c.i.d.z.a */
/* loaded from: classes.dex */
public class C3062a implements AbstractC2943m {

    /* renamed from: a */
    private static final C2947q[] f12781a = new C2947q[0];

    /* renamed from: b */
    private final C3077e f12782b = new C3077e();

    /* renamed from: b */
    private static C2958b m15217b(C2958b c2958b) {
        int[] m15670i = c2958b.m15670i();
        int[] m15674e = c2958b.m15674e();
        if (m15670i == null || m15674e == null) {
            throw C2940j.m15749a();
        }
        float m15216c = m15216c(m15670i, c2958b);
        int i = m15670i[1];
        int i2 = m15674e[1];
        int i3 = m15670i[0];
        int i4 = m15674e[0];
        if (i3 >= i4 || i >= i2) {
            throw C2940j.m15749a();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= c2958b.m15669j()) {
            throw C2940j.m15749a();
        }
        int round = Math.round(((i4 - i3) + 1) / m15216c);
        int round2 = Math.round((i5 + 1) / m15216c);
        if (round <= 0 || round2 <= 0) {
            throw C2940j.m15749a();
        }
        if (round2 != round) {
            throw C2940j.m15749a();
        }
        int i6 = (int) (m15216c / 2.0f);
        int i7 = i + i6;
        int i8 = i3 + i6;
        int i9 = (((int) ((round - 1) * m15216c)) + i8) - i4;
        if (i9 > 0) {
            if (i9 > i6) {
                throw C2940j.m15749a();
            }
            i8 -= i9;
        }
        int i10 = (((int) ((round2 - 1) * m15216c)) + i7) - i2;
        if (i10 > 0) {
            if (i10 > i6) {
                throw C2940j.m15749a();
            }
            i7 -= i10;
        }
        C2958b c2958b2 = new C2958b(round, round2);
        for (int i11 = 0; i11 < round2; i11++) {
            int i12 = ((int) (i11 * m15216c)) + i7;
            for (int i13 = 0; i13 < round; i13++) {
                if (c2958b.m15675d(((int) (i13 * m15216c)) + i8, i12)) {
                    c2958b2.m15667m(i13, i11);
                }
            }
        }
        return c2958b2;
    }

    /* renamed from: c */
    private static float m15216c(int[] iArr, C2958b c2958b) {
        int m15672g = c2958b.m15672g();
        int m15669j = c2958b.m15669j();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < m15669j && i2 < m15672g) {
            if (z != c2958b.m15675d(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i == m15669j || i2 == m15672g) {
            throw C2940j.m15749a();
        }
        return (i - iArr[0]) / 7.0f;
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    /* renamed from: a */
    public final C2945o mo15218a(C2933c c2933c, Map<EnumC2935e, ?> map) {
        C2947q[] m15645b;
        C2961e c2961e;
        if (map == null || !map.containsKey(EnumC2935e.PURE_BARCODE)) {
            C2963g m15159e = new C3087c(c2933c.m15765a()).m15159e(map);
            C2961e m15194b = this.f12782b.m15194b(m15159e.m15646a(), map);
            m15645b = m15159e.m15645b();
            c2961e = m15194b;
        } else {
            c2961e = this.f12782b.m15194b(m15217b(c2933c.m15765a()), map);
            m15645b = f12781a;
        }
        if (c2961e.m15656d() instanceof C3081i) {
            ((C3081i) c2961e.m15656d()).m15187a(m15645b);
        }
        C2945o c2945o = new C2945o(c2961e.m15652h(), c2961e.m15655e(), m15645b, EnumC2931a.QR_CODE);
        List<byte[]> m15659a = c2961e.m15659a();
        if (m15659a != null) {
            c2945o.m15738h(EnumC2946p.BYTE_SEGMENTS, m15659a);
        }
        String m15658b = c2961e.m15658b();
        if (m15658b != null) {
            c2945o.m15738h(EnumC2946p.ERROR_CORRECTION_LEVEL, m15658b);
        }
        if (c2961e.m15651i()) {
            c2945o.m15738h(EnumC2946p.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(c2961e.m15653g()));
            c2945o.m15738h(EnumC2946p.STRUCTURED_APPEND_PARITY, Integer.valueOf(c2961e.m15654f()));
        }
        return c2945o;
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    public void reset() {
    }
}

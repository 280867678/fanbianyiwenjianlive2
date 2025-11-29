package p063c.p118i.p195d.p202v;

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
import p063c.p118i.p195d.p202v.p203b.C2982d;
import p063c.p118i.p195d.p202v.p204c.C2987a;

/* renamed from: c.i.d.v.a */
/* loaded from: classes.dex */
public final class C2976a implements AbstractC2943m {

    /* renamed from: a */
    private static final C2947q[] f12571a = new C2947q[0];

    /* renamed from: b */
    private final C2982d f12572b = new C2982d();

    /* renamed from: b */
    private static C2958b m15590b(C2958b c2958b) {
        int[] m15670i = c2958b.m15670i();
        int[] m15674e = c2958b.m15674e();
        if (m15670i == null || m15674e == null) {
            throw C2940j.m15749a();
        }
        int m15589c = m15589c(m15670i, c2958b);
        int i = m15670i[1];
        int i2 = m15674e[1];
        int i3 = m15670i[0];
        int i4 = ((m15674e[0] - i3) + 1) / m15589c;
        int i5 = ((i2 - i) + 1) / m15589c;
        if (i4 <= 0 || i5 <= 0) {
            throw C2940j.m15749a();
        }
        int i6 = m15589c / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        C2958b c2958b2 = new C2958b(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * m15589c) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (c2958b.m15675d((i11 * m15589c) + i8, i10)) {
                    c2958b2.m15667m(i11, i9);
                }
            }
        }
        return c2958b2;
    }

    /* renamed from: c */
    private static int m15589c(int[] iArr, C2958b c2958b) {
        int m15669j = c2958b.m15669j();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < m15669j && c2958b.m15675d(i, i2)) {
            i++;
        }
        if (i != m15669j) {
            int i3 = i - iArr[0];
            if (i3 == 0) {
                throw C2940j.m15749a();
            }
            return i3;
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    /* renamed from: a */
    public C2945o mo15218a(C2933c c2933c, Map<EnumC2935e, ?> map) {
        C2947q[] m15645b;
        C2961e c2961e;
        if (map == null || !map.containsKey(EnumC2935e.PURE_BARCODE)) {
            C2963g m15549c = new C2987a(c2933c.m15765a()).m15549c();
            C2961e m15565b = this.f12572b.m15565b(m15549c.m15646a());
            m15645b = m15549c.m15645b();
            c2961e = m15565b;
        } else {
            c2961e = this.f12572b.m15565b(m15590b(c2933c.m15765a()));
            m15645b = f12571a;
        }
        C2945o c2945o = new C2945o(c2961e.m15652h(), c2961e.m15655e(), m15645b, EnumC2931a.DATA_MATRIX);
        List<byte[]> m15659a = c2961e.m15659a();
        if (m15659a != null) {
            c2945o.m15738h(EnumC2946p.BYTE_SEGMENTS, m15659a);
        }
        String m15658b = c2961e.m15658b();
        if (m15658b != null) {
            c2945o.m15738h(EnumC2946p.ERROR_CORRECTION_LEVEL, m15658b);
        }
        return c2945o;
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    public void reset() {
    }
}

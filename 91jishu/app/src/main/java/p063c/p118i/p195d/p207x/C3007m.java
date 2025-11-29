package p063c.p118i.p195d.p207x;

import java.util.EnumMap;
import java.util.Map;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2946p;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.m */
/* loaded from: classes.dex */
public final class C3007m {

    /* renamed from: a */
    private final int[] f12638a = new int[4];

    /* renamed from: b */
    private final StringBuilder f12639b = new StringBuilder();

    /* renamed from: a */
    private int m15492a(C2957a c2957a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12638a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m15687k = c2957a.m15687k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 2 && i < m15687k; i3++) {
            int m15481i = AbstractC3010p.m15481i(c2957a, iArr2, i, AbstractC3010p.f12650e);
            sb.append((char) ((m15481i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m15481i >= 10) {
                i2 |= 1 << (1 - i3);
            }
            if (i3 != 1) {
                i = c2957a.m15688j(c2957a.m15689i(i));
            }
        }
        if (sb.length() == 2) {
            if (Integer.parseInt(sb.toString()) % 4 != i2) {
                throw C2940j.m15749a();
            }
            return i;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: c */
    private static Map<EnumC2946p, Object> m15490c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(EnumC2946p.class);
        enumMap.put((EnumMap) EnumC2946p.ISSUE_NUMBER, (EnumC2946p) Integer.valueOf(str));
        return enumMap;
    }

    /* renamed from: b */
    public C2945o m15491b(int i, C2957a c2957a, int[] iArr) {
        StringBuilder sb = this.f12639b;
        sb.setLength(0);
        int m15492a = m15492a(c2957a, iArr, sb);
        String sb2 = sb.toString();
        Map<EnumC2946p, Object> m15490c = m15490c(sb2);
        float f = i;
        C2945o c2945o = new C2945o(sb2, null, new C2947q[]{new C2947q((iArr[0] + iArr[1]) / 2.0f, f), new C2947q(m15492a, f)}, EnumC2931a.UPC_EAN_EXTENSION);
        if (m15490c != null) {
            c2945o.m15739g(m15490c);
        }
        return c2945o;
    }
}

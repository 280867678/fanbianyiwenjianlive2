package p063c.p120j.p197d.p209x;

import java.util.EnumMap;
import java.util.Map;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2970p;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.m */
/* loaded from: classes.dex */
public final class C3031m {

    /* renamed from: a */
    private final int[] f12666a = new int[4];

    /* renamed from: b */
    private final StringBuilder f12667b = new StringBuilder();

    /* renamed from: a */
    private int m16499a(C2981a c2981a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12666a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m16694k = c2981a.m16694k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 2 && i < m16694k; i3++) {
            int m16488i = AbstractC3034p.m16488i(c2981a, iArr2, i, AbstractC3034p.f12678e);
            sb.append((char) ((m16488i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m16488i >= 10) {
                i2 |= 1 << (1 - i3);
            }
            if (i3 != 1) {
                i = c2981a.m16695j(c2981a.m16696i(i));
            }
        }
        if (sb.length() == 2) {
            if (Integer.parseInt(sb.toString()) % 4 != i2) {
                throw C2964j.m16756a();
            }
            return i;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: c */
    private static Map<EnumC2970p, Object> m16497c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(EnumC2970p.class);
        enumMap.put((EnumMap) EnumC2970p.ISSUE_NUMBER, (EnumC2970p) Integer.valueOf(str));
        return enumMap;
    }

    /* renamed from: b */
    public C2969o m16498b(int i, C2981a c2981a, int[] iArr) {
        StringBuilder sb = this.f12667b;
        sb.setLength(0);
        int m16499a = m16499a(c2981a, iArr, sb);
        String sb2 = sb.toString();
        Map<EnumC2970p, Object> m16497c = m16497c(sb2);
        float f = i;
        C2969o c2969o = new C2969o(sb2, null, new C2971q[]{new C2971q((iArr[0] + iArr[1]) / 2.0f, f), new C2971q(m16499a, f)}, EnumC2955a.UPC_EAN_EXTENSION);
        if (m16497c != null) {
            c2969o.m16746g(m16497c);
        }
        return c2969o;
    }
}

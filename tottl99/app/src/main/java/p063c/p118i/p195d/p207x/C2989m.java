package p063c.p118i.p195d.p207x;

import java.util.EnumMap;
import java.util.Map;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2928p;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.m */
/* loaded from: classes.dex */
public final class C2989m {

    /* renamed from: a */
    private final int[] f12632a = new int[4];

    /* renamed from: b */
    private final StringBuilder f12633b = new StringBuilder();

    /* renamed from: a */
    private int m14248a(C2939a c2939a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12632a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int mo10177k = c2939a.mo10177k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 2 && i < mo10177k; i3++) {
            int m14259i = AbstractC2992p.m14259i(c2939a, iArr2, i, AbstractC2992p.f12644e);
            sb.append((char) ((m14259i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m14259i >= 10) {
                i2 |= 1 << (1 - i3);
            }
            if (i3 != 1) {
                i = c2939a.mo10176j(c2939a.mo10175i(i));
            }
        }
        if (sb.length() == 2) {
            if (Integer.parseInt(sb.toString()) % 4 != i2) {
                throw C2922j.m13963a();
            }
            return i;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: c */
    private static Map<EnumC2928p, Object> m14249c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(EnumC2928p.class);
        enumMap.put((EnumMap) EnumC2928p.ISSUE_NUMBER, (EnumC2928p) Integer.valueOf(str));
        return enumMap;
    }

    /* renamed from: b */
    public C2927o mo10284b(int i, C2939a c2939a, int[] iArr) {
        StringBuilder sb = this.f12633b;
        sb.setLength(0);
        int m14248a = m14248a(c2939a, iArr, sb);
        String sb2 = sb.toString();
        Map<EnumC2928p, Object> m14249c = m14249c(sb2);
        float f = i;
        C2927o c2927o = new C2927o(sb2, null, new C2929q[]{new C2929q((iArr[0] + iArr[1]) / 2.0f, f), new C2929q(m14248a, f)}, EnumC2913a.UPC_EAN_EXTENSION);
        if (m14249c != null) {
            c2927o.mo10147g(m14249c);
        }
        return c2927o;
    }
}

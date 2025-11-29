package p063c.p118i.p195d.p207x;

import java.util.EnumMap;
import java.util.Map;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2946p;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.n */
/* loaded from: classes.dex */
public final class C3008n {

    /* renamed from: a */
    private static final int[] f12640a = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* renamed from: b */
    private final int[] f12641b = new int[4];

    /* renamed from: c */
    private final StringBuilder f12642c = new StringBuilder();

    /* renamed from: a */
    private int m15489a(C2957a c2957a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12641b;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m15687k = c2957a.m15687k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 5 && i < m15687k; i3++) {
            int m15481i = AbstractC3010p.m15481i(c2957a, iArr2, i, AbstractC3010p.f12650e);
            sb.append((char) ((m15481i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m15481i >= 10) {
                i2 |= 1 << (4 - i3);
            }
            if (i3 != 4) {
                i = c2957a.m15688j(c2957a.m15689i(i));
            }
        }
        if (sb.length() == 5) {
            if (m15486d(sb.toString()) != m15487c(i2)) {
                throw C2940j.m15749a();
            }
            return i;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: c */
    private static int m15487c(int i) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f12640a[i2]) {
                return i2;
            }
        }
        throw C2940j.m15749a();
    }

    /* renamed from: d */
    private static int m15486d(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 2; i2 >= 0; i2 -= 2) {
            i += charSequence.charAt(i2) - '0';
        }
        int i3 = i * 3;
        for (int i4 = length - 1; i4 >= 0; i4 -= 2) {
            i3 += charSequence.charAt(i4) - '0';
        }
        return (i3 * 3) % 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
        if (r5.equals("90000") == false) goto L9;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m15485e(String str) {
        char c = 0;
        char charAt = str.charAt(0);
        String str2 = "";
        if (charAt == '0') {
            str2 = "£";
        } else if (charAt == '5') {
            str2 = "$";
        } else if (charAt == '9') {
            switch (str.hashCode()) {
                case 54118329:
                    break;
                case 54395376:
                    if (str.equals("99990")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 54395377:
                    if (str.equals("99991")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return null;
                case 1:
                    return "Used";
                case 2:
                    return "0.00";
            }
        }
        int parseInt = Integer.parseInt(str.substring(1));
        String valueOf = String.valueOf(parseInt / 100);
        int i = parseInt % 100;
        String concat = i < 10 ? "0".concat(String.valueOf(i)) : String.valueOf(i);
        return str2 + valueOf + '.' + concat;
    }

    /* renamed from: f */
    private static Map<EnumC2946p, Object> m15484f(String str) {
        String m15485e;
        if (str.length() == 5 && (m15485e = m15485e(str)) != null) {
            EnumMap enumMap = new EnumMap(EnumC2946p.class);
            enumMap.put((EnumMap) EnumC2946p.SUGGESTED_PRICE, (EnumC2946p) m15485e);
            return enumMap;
        }
        return null;
    }

    /* renamed from: b */
    public C2945o m15488b(int i, C2957a c2957a, int[] iArr) {
        StringBuilder sb = this.f12642c;
        sb.setLength(0);
        int m15489a = m15489a(c2957a, iArr, sb);
        String sb2 = sb.toString();
        Map<EnumC2946p, Object> m15484f = m15484f(sb2);
        float f = i;
        C2945o c2945o = new C2945o(sb2, null, new C2947q[]{new C2947q((iArr[0] + iArr[1]) / 2.0f, f), new C2947q(m15489a, f)}, EnumC2931a.UPC_EAN_EXTENSION);
        if (m15484f != null) {
            c2945o.m15739g(m15484f);
        }
        return c2945o;
    }
}

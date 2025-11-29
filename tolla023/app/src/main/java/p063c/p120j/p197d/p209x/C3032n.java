package p063c.p120j.p197d.p209x;

import java.util.EnumMap;
import java.util.Map;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2970p;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.n */
/* loaded from: classes.dex */
public final class C3032n {

    /* renamed from: a */
    private static final int[] f12668a = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* renamed from: b */
    private final int[] f12669b = new int[4];

    /* renamed from: c */
    private final StringBuilder f12670c = new StringBuilder();

    /* renamed from: a */
    private int m16496a(C2981a c2981a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12669b;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m16694k = c2981a.m16694k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 5 && i < m16694k; i3++) {
            int m16488i = AbstractC3034p.m16488i(c2981a, iArr2, i, AbstractC3034p.f12678e);
            sb.append((char) ((m16488i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m16488i >= 10) {
                i2 |= 1 << (4 - i3);
            }
            if (i3 != 4) {
                i = c2981a.m16695j(c2981a.m16696i(i));
            }
        }
        if (sb.length() == 5) {
            if (m16493d(sb.toString()) != m16494c(i2)) {
                throw C2964j.m16756a();
            }
            return i;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: c */
    private static int m16494c(int i) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f12668a[i2]) {
                return i2;
            }
        }
        throw C2964j.m16756a();
    }

    /* renamed from: d */
    private static int m16493d(CharSequence charSequence) {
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
    private static String m16492e(String str) {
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
    private static Map<EnumC2970p, Object> m16491f(String str) {
        String m16492e;
        if (str.length() == 5 && (m16492e = m16492e(str)) != null) {
            EnumMap enumMap = new EnumMap(EnumC2970p.class);
            enumMap.put((EnumMap) EnumC2970p.SUGGESTED_PRICE, (EnumC2970p) m16492e);
            return enumMap;
        }
        return null;
    }

    /* renamed from: b */
    public C2969o m16495b(int i, C2981a c2981a, int[] iArr) {
        StringBuilder sb = this.f12670c;
        sb.setLength(0);
        int m16496a = m16496a(c2981a, iArr, sb);
        String sb2 = sb.toString();
        Map<EnumC2970p, Object> m16491f = m16491f(sb2);
        float f = i;
        C2969o c2969o = new C2969o(sb2, null, new C2971q[]{new C2971q((iArr[0] + iArr[1]) / 2.0f, f), new C2971q(m16496a, f)}, EnumC2955a.UPC_EAN_EXTENSION);
        if (m16491f != null) {
            c2969o.m16746g(m16491f);
        }
        return c2969o;
    }
}

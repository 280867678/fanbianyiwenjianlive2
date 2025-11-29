package p063c.p118i.p195d.p207x;

import java.util.EnumMap;
import java.util.Map;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2928p;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.n */
/* loaded from: classes.dex */
public final class C2990n {

    /* renamed from: a */
    private static final int[] f12634a = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* renamed from: b */
    private final int[] f12635b = new int[4];

    /* renamed from: c */
    private final StringBuilder f12636c = new StringBuilder();

    /* renamed from: a */
    private int m14251a(C2939a c2939a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12635b;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int mo10177k = c2939a.mo10177k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 5 && i < mo10177k; i3++) {
            int m14259i = AbstractC2992p.m14259i(c2939a, iArr2, i, AbstractC2992p.f12644e);
            sb.append((char) ((m14259i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m14259i >= 10) {
                i2 |= 1 << (4 - i3);
            }
            if (i3 != 4) {
                i = c2939a.mo10176j(c2939a.mo10175i(i));
            }
        }
        if (sb.length() == 5) {
            if (m14253d(sb.toString()) != m14252c(i2)) {
                throw C2922j.m13963a();
            }
            return i;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: c */
    private static int m14252c(int i) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f12634a[i2]) {
                return i2;
            }
        }
        throw C2922j.m13963a();
    }

    /* renamed from: d */
    private static int m14253d(CharSequence charSequence) {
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
    private static String m14254e(String str) {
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
    private static Map<EnumC2928p, Object> m14255f(String str) {
        String m14254e;
        if (str.length() == 5 && (m14254e = m14254e(str)) != null) {
            EnumMap enumMap = new EnumMap(EnumC2928p.class);
            enumMap.put((EnumMap) EnumC2928p.SUGGESTED_PRICE, (EnumC2928p) m14254e);
            return enumMap;
        }
        return null;
    }

    /* renamed from: b */
    public C2927o mo10285b(int i, C2939a c2939a, int[] iArr) {
        StringBuilder sb = this.f12636c;
        sb.setLength(0);
        int m14251a = m14251a(c2939a, iArr, sb);
        String sb2 = sb.toString();
        Map<EnumC2928p, Object> m14255f = m14255f(sb2);
        float f = i;
        C2927o c2927o = new C2927o(sb2, null, new C2929q[]{new C2929q((iArr[0] + iArr[1]) / 2.0f, f), new C2929q(m14251a, f)}, EnumC2913a.UPC_EAN_EXTENSION);
        if (m14255f != null) {
            c2927o.mo10147g(m14255f);
        }
        return c2927o;
    }
}

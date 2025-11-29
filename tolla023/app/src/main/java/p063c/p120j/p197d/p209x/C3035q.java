package p063c.p120j.p197d.p209x;

import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.q */
/* loaded from: classes.dex */
public final class C3035q extends AbstractC3034p {

    /* renamed from: i */
    private static final int[] f12682i = {1, 1, 1, 1, 1, 1};

    /* renamed from: j */
    static final int[][] f12683j = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* renamed from: k */
    private final int[] f12684k = new int[4];

    /* renamed from: r */
    public static String m16478r(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb = new StringBuilder(12);
        sb.append(str.charAt(0));
        char c = cArr[5];
        switch (c) {
            case '0':
            case '1':
            case '2':
                sb.append(cArr, 0, 2);
                sb.append(c);
                sb.append("0000");
                sb.append(cArr, 2, 3);
                break;
            case '3':
                sb.append(cArr, 0, 3);
                sb.append("00000");
                sb.append(cArr, 3, 2);
                break;
            case '4':
                sb.append(cArr, 0, 4);
                sb.append("00000");
                sb.append(cArr[4]);
                break;
            default:
                sb.append(cArr, 0, 5);
                sb.append("0000");
                sb.append(c);
                break;
        }
        if (str.length() >= 8) {
            sb.append(str.charAt(7));
        }
        return sb.toString();
    }

    /* renamed from: s */
    private static void m16477s(StringBuilder sb, int i) {
        for (int i2 = 0; i2 <= 1; i2++) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (i == f12683j[i2][i3]) {
                    sb.insert(0, (char) (i2 + 48));
                    sb.append((char) (i3 + 48));
                    return;
                }
            }
        }
        throw C2964j.m16756a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: g */
    public boolean mo16482g(String str) {
        return super.mo16482g(m16478r(str));
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: j */
    protected int[] mo16481j(C2981a c2981a, int i) {
        return AbstractC3034p.m16486m(c2981a, i, true, f12682i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: k */
    public int mo16480k(C2981a c2981a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12684k;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m16694k = c2981a.m16694k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < m16694k; i3++) {
            int m16488i = AbstractC3034p.m16488i(c2981a, iArr2, i, AbstractC3034p.f12678e);
            sb.append((char) ((m16488i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m16488i >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        m16477s(sb, i2);
        return i;
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: p */
    EnumC2955a mo16479p() {
        return EnumC2955a.UPC_E;
    }
}

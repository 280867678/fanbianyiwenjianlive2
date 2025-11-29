package p063c.p118i.p195d.p207x;

import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.q */
/* loaded from: classes.dex */
public final class C3011q extends AbstractC3010p {

    /* renamed from: i */
    private static final int[] f12654i = {1, 1, 1, 1, 1, 1};

    /* renamed from: j */
    static final int[][] f12655j = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* renamed from: k */
    private final int[] f12656k = new int[4];

    /* renamed from: r */
    public static String m15471r(String str) {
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
    private static void m15470s(StringBuilder sb, int i) {
        for (int i2 = 0; i2 <= 1; i2++) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (i == f12655j[i2][i3]) {
                    sb.insert(0, (char) (i2 + 48));
                    sb.append((char) (i3 + 48));
                    return;
                }
            }
        }
        throw C2940j.m15749a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: g */
    public boolean mo15475g(String str) {
        return super.mo15475g(m15471r(str));
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: j */
    protected int[] mo15474j(C2957a c2957a, int i) {
        return AbstractC3010p.m15479m(c2957a, i, true, f12654i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: k */
    public int mo15473k(C2957a c2957a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12656k;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m15687k = c2957a.m15687k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < m15687k; i3++) {
            int m15481i = AbstractC3010p.m15481i(c2957a, iArr2, i, AbstractC3010p.f12650e);
            sb.append((char) ((m15481i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m15481i >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        m15470s(sb, i2);
        return i;
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: p */
    EnumC2931a mo15472p() {
        return EnumC2931a.UPC_E;
    }
}

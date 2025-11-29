package p063c.p118i.p195d.p207x;

import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.q */
/* loaded from: classes.dex */
public final class C2993q extends AbstractC2992p {

    /* renamed from: i */
    private static final int[] f12648i = {1, 1, 1, 1, 1, 1};

    /* renamed from: j */
    static final int[][] f12649j = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* renamed from: k */
    private final int[] f12650k = new int[4];

    /* renamed from: r */
    public static String m14270r(String str) {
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
    private static void m14271s(StringBuilder sb, int i) {
        for (int i2 = 0; i2 <= 1; i2++) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (i == f12649j[i2][i3]) {
                    sb.insert(0, (char) (i2 + 48));
                    sb.append((char) (i3 + 48));
                    return;
                }
            }
        }
        throw C2922j.m13963a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: g */
    public boolean mo10287g(String str) {
        return super.mo10287g(m14270r(str));
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: j */
    protected int[] mo10288j(C2939a c2939a, int i) {
        return AbstractC2992p.m14260m(c2939a, i, true, f12648i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: k */
    public int mo10280k(C2939a c2939a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12650k;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int mo10177k = c2939a.mo10177k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < mo10177k; i3++) {
            int m14259i = AbstractC2992p.m14259i(c2939a, iArr2, i, AbstractC2992p.f12644e);
            sb.append((char) ((m14259i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m14259i >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        m14271s(sb, i2);
        return i;
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: p */
    EnumC2913a mo10281p() {
        return EnumC2913a.UPC_E;
    }
}

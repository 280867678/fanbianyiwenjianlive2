package tencent.p774y6;

/* renamed from: tencent.y6.i */
/* loaded from: classes.dex */
public final class CodecSpecificDataUtil {

    /* renamed from: a */
    public static final byte[] f26322a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final String[] f26323b = {"", "A", "B", "C"};

    /* renamed from: a */
    public static String m681a(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    /* renamed from: b */
    public static String m680b(ParsableNalUnitBitArray c0Var) {
        c0Var.m694k(24);
        int e = c0Var.m700e(2);
        boolean d = c0Var.m701d();
        int e2 = c0Var.m700e(5);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            if (c0Var.m701d()) {
                i |= 1 << i2;
            }
        }
        int i3 = 6;
        int[] iArr = new int[6];
        for (int i4 = 0; i4 < 6; i4++) {
            iArr[i4] = c0Var.m700e(8);
        }
        int e3 = c0Var.m700e(8);
        Object[] objArr = new Object[5];
        objArr[0] = f26323b[e];
        objArr[1] = Integer.valueOf(e2);
        objArr[2] = Integer.valueOf(i);
        objArr[3] = Character.valueOf(d ? 'H' : 'L');
        objArr[4] = Integer.valueOf(e3);
        StringBuilder sb = new StringBuilder(C6958m0.m615n("hvc1.%s%d.%X.%c%d", objArr));
        while (i3 > 0) {
            int i5 = i3 - 1;
            if (iArr[i5] != 0) {
                break;
            }
            i3 = i5;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i6])));
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static boolean m679c(byte[] bArr, int i) {
        if (bArr.length - i <= f26322a.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f26322a;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }
}

package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.Map;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.s.g */
/* loaded from: classes.dex */
public class Code93Writer extends OneDimensionalCodeWriter {
    @Override // p067e.p170j.p222b.p235s.OneDimensionalCodeWriter, p067e.p170j.p222b.Writer
    /* renamed from: a */
    public BitMatrix mo5271a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_93) {
            return super.mo5271a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // p067e.p170j.p222b.p235s.OneDimensionalCodeWriter
    /* renamed from: a */
    public boolean[] mo5481a(String str) {
        int length = str.length();
        if (length <= 80) {
            int[] iArr = new int[9];
            m5499a(Code93Reader.f16861d[47], iArr);
            boolean[] zArr = new boolean[((str.length() + 2 + 2) * 9) + 1];
            int a = m5497a(zArr, 0, iArr);
            for (int i = 0; i < length; i++) {
                m5499a(Code93Reader.f16861d["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i))], iArr);
                a += m5497a(zArr, a, iArr);
            }
            int a2 = m5498a(str, 20);
            m5499a(Code93Reader.f16861d[a2], iArr);
            int a3 = a + m5497a(zArr, a, iArr);
            m5499a(Code93Reader.f16861d[m5498a(str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(a2), 15)], iArr);
            int a4 = a3 + m5497a(zArr, a3, iArr);
            m5499a(Code93Reader.f16861d[47], iArr);
            zArr[a4 + m5497a(zArr, a4, iArr)] = true;
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
    }

    /* renamed from: a */
    public static void m5499a(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) == 0) {
                i3 = 0;
            }
            iArr[i2] = i3;
        }
    }

    /* renamed from: a */
    public static int m5497a(boolean[] zArr, int i, int[] iArr) {
        int i2 = i;
        for (int i3 : iArr) {
            i2++;
            zArr[i2] = i3 != 0;
        }
        return 9;
    }

    /* renamed from: a */
    public static int m5498a(String str, int i) {
        int i2 = 0;
        int i3 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            i2 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i3;
            i3++;
            if (i3 > i) {
                i3 = 1;
            }
        }
        return i2 % 47;
    }
}

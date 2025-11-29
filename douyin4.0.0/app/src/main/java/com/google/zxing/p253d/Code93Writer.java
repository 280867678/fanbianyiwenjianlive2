package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.d.h */
/* loaded from: classes2.dex */
public class Code93Writer extends OneDimensionalCodeWriter {
    @Override // com.google.zxing.p253d.OneDimensionalCodeWriter, com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14989a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_93) {
            return super.mo14989a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.p253d.OneDimensionalCodeWriter
    /* renamed from: a */
    public boolean[] mo15443a(String str) {
        int length = str.length();
        if (length <= 80) {
            int[] iArr = new int[9];
            m15462a(Code93Reader.f26117b[47], iArr);
            boolean[] zArr = new boolean[((str.length() + 2 + 2) * 9) + 1];
            int a = m15460a(zArr, 0, iArr);
            for (int i = 0; i < length; i++) {
                m15462a(Code93Reader.f26117b["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i))], iArr);
                a += m15460a(zArr, a, iArr);
            }
            int a2 = m15461a(str, 20);
            m15462a(Code93Reader.f26117b[a2], iArr);
            int a3 = a + m15460a(zArr, a, iArr);
            m15462a(Code93Reader.f26117b[m15461a(str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(a2), 15)], iArr);
            int a4 = a3 + m15460a(zArr, a3, iArr);
            m15462a(Code93Reader.f26117b[47], iArr);
            zArr[a4 + m15460a(zArr, a4, iArr)] = true;
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
    }

    /* renamed from: a */
    private static void m15462a(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) == 0) {
                i3 = 0;
            }
            iArr[i2] = i3;
        }
    }

    @Deprecated
    /* renamed from: a */
    protected static int m15459a(boolean[] zArr, int i, int[] iArr, boolean z) {
        return m15460a(zArr, i, iArr);
    }

    /* renamed from: a */
    private static int m15460a(boolean[] zArr, int i, int[] iArr) {
        int i2 = i;
        for (int i3 : iArr) {
            i2++;
            zArr[i2] = i3 != 0;
        }
        return 9;
    }

    /* renamed from: a */
    private static int m15461a(String str, int i) {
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

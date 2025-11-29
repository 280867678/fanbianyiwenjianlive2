package com.google.zxing.p233d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* renamed from: com.google.zxing.d.aa */
/* loaded from: classes.dex */
public final class UPCEReader extends UPCEANReader {

    /* renamed from: h */
    private final int[] f24040h = new int[4];

    /* renamed from: g */
    private static final int[] f24039g = {1, 1, 1, 1, 1, 1};

    /* renamed from: a */
    static final int[][] f24038a = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.p233d.UPCEANReader
    /* renamed from: a */
    public int mo12837a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f24040h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int a = aVar.m13137a();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 6 && i < a) {
            int a2 = m12838a(aVar, iArr2, i, f24135f);
            sb.append((char) ((a2 % 10) + 48));
            int i4 = i;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            if (a2 >= 10) {
                i3 = (1 << (5 - i2)) | i3;
            }
            i2++;
            i = i4;
        }
        m12895a(sb, i3);
        return i;
    }

    @Override // com.google.zxing.p233d.UPCEANReader
    /* renamed from: a */
    protected int[] mo12841a(BitArray aVar, int i) throws NotFoundException {
        return m12840a(aVar, i, true, f24039g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.p233d.UPCEANReader
    /* renamed from: a */
    public boolean mo12835a(String str) throws FormatException {
        return super.mo12835a(m12894b(str));
    }

    /* renamed from: a */
    private static void m12895a(StringBuilder sb, int i) throws NotFoundException {
        for (int i2 = 0; i2 <= 1; i2++) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (i == f24038a[i2][i3]) {
                    sb.insert(0, (char) (i2 + 48));
                    sb.append((char) (i3 + 48));
                    return;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.p233d.UPCEANReader
    /* renamed from: b */
    BarcodeFormat mo12834b() {
        return BarcodeFormat.UPC_E;
    }

    /* renamed from: b */
    public static String m12894b(String str) {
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
}

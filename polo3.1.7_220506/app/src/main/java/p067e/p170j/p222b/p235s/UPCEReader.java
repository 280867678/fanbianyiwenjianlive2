package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.z */
/* loaded from: classes.dex */
public final class UPCEReader extends UPCEANReader {

    /* renamed from: j */
    public static final int[] f16898j = {1, 1, 1, 1, 1, 1};

    /* renamed from: k */
    public static final int[][] f16899k = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* renamed from: i */
    public final int[] f16900i = new int[4];

    /* renamed from: b */
    public static String m5453b(String str) {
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

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public int mo5456a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f16900i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int c = aVar.m5830c();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 6 && i < c) {
            int a = UPCEANReader.m5462a(aVar, iArr2, i, UPCEANReader.f16894h);
            sb.append((char) ((a % 10) + 48));
            int i4 = i;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            if (a >= 10) {
                i3 = (1 << (5 - i2)) | i3;
            }
            i2++;
            i = i4;
        }
        m5454a(sb, i3);
        return i;
    }

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public int[] mo5457a(BitArray aVar, int i) throws NotFoundException {
        return UPCEANReader.m5464a(aVar, i, true, f16898j);
    }

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public boolean mo5455a(String str) throws FormatException {
        return super.mo5455a(m5453b(str));
    }

    /* renamed from: a */
    public static void m5454a(StringBuilder sb, int i) throws NotFoundException {
        for (int i2 = 0; i2 <= 1; i2++) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (i == f16899k[i2][i3]) {
                    sb.insert(0, (char) (i2 + 48));
                    sb.append((char) (i3 + 48));
                    return;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public BarcodeFormat mo5458a() {
        return BarcodeFormat.UPC_E;
    }
}

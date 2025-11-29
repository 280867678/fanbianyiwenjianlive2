package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.v */
/* loaded from: classes.dex */
public final class UPCEANExtension5Support {

    /* renamed from: c */
    public static final int[] f16884c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* renamed from: a */
    public final int[] f16885a = new int[4];

    /* renamed from: b */
    public final StringBuilder f16886b = new StringBuilder();

    /* renamed from: b */
    public static Map<ResultMetadataType, Object> m5469b(String str) {
        String a;
        if (str.length() != 5 || (a = m5470a(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.SUGGESTED_PRICE, (ResultMetadataType) a);
        return enumMap;
    }

    /* renamed from: a */
    public Result m5473a(int i, BitArray aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.f16886b;
        sb.setLength(0);
        int a = m5472a(aVar, iArr, sb);
        String sb2 = sb.toString();
        Map<ResultMetadataType, Object> b = m5469b(sb2);
        float f = i;
        Result jVar = new Result(sb2, null, new ResultPoint[]{new ResultPoint((iArr[0] + iArr[1]) / 2.0f, f), new ResultPoint(a, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (b != null) {
            jVar.m5914a(b);
        }
        return jVar;
    }

    /* renamed from: a */
    public final int m5472a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f16885a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int c = aVar.m5830c();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 5 && i < c) {
            int a = UPCEANReader.m5462a(aVar, iArr2, i, UPCEANReader.f16894h);
            sb.append((char) ((a % 10) + 48));
            int i4 = i;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            if (a >= 10) {
                i3 |= 1 << (4 - i2);
            }
            i = i2 != 4 ? aVar.m5827d(aVar.m5829c(i4)) : i4;
            i2++;
        }
        if (sb.length() == 5) {
            if (m5471a((CharSequence) sb.toString()) == m5474a(i3)) {
                return i;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static int m5471a(CharSequence charSequence) {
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

    /* renamed from: a */
    public static int m5474a(int i) throws NotFoundException {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f16884c[i2]) {
                return i2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        if (r6.equals("90000") != false) goto L_0x003d;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m5470a(String str) {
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
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 54395377:
                    if (str.equals("99991")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                return null;
            }
            if (c == 1) {
                return "0.00";
            }
            if (c == 2) {
                return "Used";
            }
        }
        int parseInt = Integer.parseInt(str.substring(1));
        String valueOf = String.valueOf(parseInt / 100);
        int i = parseInt % 100;
        String concat = i < 10 ? "0".concat(String.valueOf(i)) : String.valueOf(i);
        return str2 + valueOf + '.' + concat;
    }
}

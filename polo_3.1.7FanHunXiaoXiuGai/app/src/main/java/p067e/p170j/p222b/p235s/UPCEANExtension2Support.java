package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.u */
/* loaded from: classes.dex */
public final class UPCEANExtension2Support {

    /* renamed from: a */
    public final int[] f16882a = new int[4];

    /* renamed from: b */
    public final StringBuilder f16883b = new StringBuilder();

    /* renamed from: a */
    public Result m5477a(int i, BitArray aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.f16883b;
        sb.setLength(0);
        int a = m5476a(aVar, iArr, sb);
        String sb2 = sb.toString();
        Map<ResultMetadataType, Object> a2 = m5475a(sb2);
        float f = i;
        Result jVar = new Result(sb2, null, new ResultPoint[]{new ResultPoint((iArr[0] + iArr[1]) / 2.0f, f), new ResultPoint(a, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (a2 != null) {
            jVar.m5914a(a2);
        }
        return jVar;
    }

    /* renamed from: a */
    public final int m5476a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f16882a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int c = aVar.m5830c();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 2 && i < c) {
            int a = UPCEANReader.m5462a(aVar, iArr2, i, UPCEANReader.f16894h);
            sb.append((char) ((a % 10) + 48));
            int i4 = i;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            if (a >= 10) {
                i3 = (1 << (1 - i2)) | i3;
            }
            i = i2 != 1 ? aVar.m5827d(aVar.m5829c(i4)) : i4;
            i2++;
        }
        if (sb.length() != 2) {
            throw NotFoundException.getNotFoundInstance();
        } else if (Integer.parseInt(sb.toString()) % 4 == i3) {
            return i;
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: a */
    public static Map<ResultMetadataType, Object> m5475a(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.ISSUE_NUMBER, (ResultMetadataType) Integer.valueOf(str));
        return enumMap;
    }
}

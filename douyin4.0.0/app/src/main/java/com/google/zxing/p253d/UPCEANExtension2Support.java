package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.v */
/* loaded from: classes2.dex */
public final class UPCEANExtension2Support {

    /* renamed from: a */
    private final int[] f26148a = new int[4];

    /* renamed from: b */
    private final StringBuilder f26149b = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Result m15439a(int i, BitArray aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.f26149b;
        sb.setLength(0);
        int a = m15438a(aVar, iArr, sb);
        String sb2 = sb.toString();
        Map<ResultMetadataType, Object> a2 = m15437a(sb2);
        float f = i;
        Result kVar = new Result(sb2, null, new ResultPoint[]{new ResultPoint((iArr[0] + iArr[1]) / 2.0f, f), new ResultPoint(a, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (a2 != null) {
            kVar.m15261a(a2);
        }
        return kVar;
    }

    /* renamed from: a */
    private int m15438a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f26148a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int a = aVar.m15722a();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 2 && i < a) {
            int a2 = UPCEANReader.m15423a(aVar, iArr2, i, UPCEANReader.f26161f);
            sb.append((char) ((a2 % 10) + 48));
            int i4 = i;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            if (a2 >= 10) {
                i3 = (1 << (1 - i2)) | i3;
            }
            i = i2 != 1 ? aVar.m15705e(aVar.m15707d(i4)) : i4;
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
    private static Map<ResultMetadataType, Object> m15437a(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.ISSUE_NUMBER, (ResultMetadataType) Integer.valueOf(str));
        return enumMap;
    }
}

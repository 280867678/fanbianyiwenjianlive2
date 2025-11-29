package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.C7057a;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.oned.u */
/* loaded from: classes4.dex */
public final class C7166u {

    /* renamed from: a */
    private final int[] f23587a = new int[4];

    /* renamed from: b */
    private final StringBuilder f23588b = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7107k m46379a(int i, C7057a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.f23588b;
        sb.setLength(0);
        int a = m46378a(aVar, iArr, sb);
        String sb2 = sb.toString();
        Map<ResultMetadataType, Object> a2 = m46377a(sb2);
        float f = i;
        C7107k kVar = new C7107k(sb2, null, new C7108l[]{new C7108l((iArr[0] + iArr[1]) / 2.0f, f), new C7108l(a, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (a2 != null) {
            kVar.m46553a(a2);
        }
        return kVar;
    }

    /* renamed from: a */
    private int m46378a(C7057a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f23587a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int a = aVar.m46826a();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 2 && i < a) {
            int a2 = AbstractC7169x.m46364a(aVar, iArr2, i, AbstractC7169x.f23600f);
            sb.append((char) ((a2 % 10) + 48));
            int i4 = i;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            if (a2 >= 10) {
                i3 = (1 << (1 - i2)) | i3;
            }
            i = i2 != 1 ? aVar.m46809e(aVar.m46811d(i4)) : i4;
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
    private static Map<ResultMetadataType, Object> m46377a(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.ISSUE_NUMBER, (ResultMetadataType) Integer.valueOf(str));
        return enumMap;
    }
}

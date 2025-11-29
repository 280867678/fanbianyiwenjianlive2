package com.ss.android.socialbase.downloader.impls;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.h;

/* compiled from: DefaultChunkAdjustCalculator.java */
/* loaded from: classes.dex */
public class b implements h {
    /* renamed from: ٌٍٍٍٍٍٍََََُُُِّٜٖٜٖٕٟٖٛٔٓٔ٘ٔٙٝٚٓٛ٘ٛٗٝٞٓ  reason: not valid java name and contains not printable characters */
    private static int m5092(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1832002657;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍٍَََُُُُِِِْْْٟٟٖٟٟٞٝٚٔٛٛٗٓٚٛٓٞٛٓٝ  reason: not valid java name and contains not printable characters */
    private static String m5093(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54492));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1153));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56618));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.h
    public int a(int i2, d.k.a.d.a.g.h hVar) {
        if (hVar.ordinal() <= d.k.a.d.a.g.h.MODERATE.ordinal()) {
            return 1;
        }
        return hVar == d.k.a.d.a.g.h.GOOD ? i2 - 1 : i2;
    }
}

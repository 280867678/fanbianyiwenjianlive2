package com.ss.android.socialbase.downloader.impls;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.r;

/* compiled from: DefaultRetryDelayTimeCalculator.java */
/* loaded from: classes.dex */
public class j implements r {
    /* renamed from: ًًًٌٌٍٍٍٍٍٍٍََُِِّّْٜٖٜٖٟٟٟٝٚٝٞٗٝٛٔٛٓٙٚٛ  reason: not valid java name and contains not printable characters */
    private static String m5118(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26246));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4236));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4727));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍُِِّّْْْٜٜٟٕٜٟٚٛ٘ٙٙٔٚٚٗٗٗ٘ٓٓٝٞٓٓٗ٘ٔٝ  reason: not valid java name and contains not printable characters */
    private static int m5119(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1851179993);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.r
    public long a(int i2, int i3) {
        if (i2 == 1) {
            return 3000L;
        }
        if (i2 == 2) {
            return 15000L;
        }
        if (i2 == 3) {
            return 30000L;
        }
        return i2 > 3 ? 300000L : 0L;
    }
}

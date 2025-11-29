package com.ss.android.socialbase.downloader.impls;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.i;

/* compiled from: DefaultChunkCntCalculator.java */
/* loaded from: classes.dex */
public class c implements i {
    /* renamed from: ًًًًًٌٍُُُِّّّْٖٜٟٖٟٖٖٕٓٓٛٔٗٗٗ٘ٛٚٛٗٞٓٝٙٚ  reason: not valid java name and contains not printable characters */
    private static int m5094(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2082411645);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍٍََُُُُّّْٜٜٖٜٖٕٟٟٜٖٟ٘٘ٚٚ٘ٓٗٗٙٝٞٚٙ  reason: not valid java name and contains not printable characters */
    private static String m5095(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37914));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48484));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4989));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public int a(long j2) {
        if (j2 < 10485760) {
            return 1;
        }
        if (j2 < 52428800) {
            return 2;
        }
        return j2 < 104857600 ? 3 : 4;
    }
}

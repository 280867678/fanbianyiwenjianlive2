package com.ss.android.socialbase.downloader.d;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DownloadOnlyWifiException.java */
/* loaded from: classes.dex */
public class d extends g {
    public d() {
        super(1013, m4982("\uebcf쇡\uf4d1ﾑ\uebc7쇡\uf4c7ﾛ\ueb8b쇡\uf4c8ﾓ\uebd2솮\uf4d1ﾖ\uebcd쇧").intern());
    }

    /* renamed from: ًٌٌٌٍٍٍَُِِّّْْْٜٕٟٖٖٜٕٜٕٕٕٖٟٔٙٔٝٗٓٚٚٞ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m4982(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 60331));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49550));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62630));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍََُُُُِّّّّْْٖٟٟٟٖٟٗٝٞٙٗٛٚٓٛٝ٘ٙٛٗٗٛ  reason: not valid java name and contains not printable characters */
    private static int m4983(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-952620869);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}

package com.ss.android.socialbase.downloader.d;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DownloadRecommendSizeOverflowException.java */
/* loaded from: classes.dex */
public class f extends g {

    /* renamed from: c  reason: collision with root package name */
    private final long f5846c;

    /* renamed from: d  reason: collision with root package name */
    private final long f5847d;

    public f(long j2, long j3) {
        super(1024, String.format(m4986("뙂\uda69\uf6aeﾜ뙔\uda39\uf6a6ﾌ똑\uda77\uf6a0ﾋ똑\uda7c\uf6a1ﾐ뙄\uda7e\uf6a7\uffdf뙃\uda7c\uf6beﾊ뙘\uda6b\uf6aaﾛ똑\uda6a\uf6bfﾞ뙒\uda7c\uf6efﾖ뙂\uda39\uf6f5\uffdf똔\uda6a\uf6efﾝ뙄\uda6d\uf6efﾍ뙔\uda7a\uf6a0ﾒ뙜\uda7c\uf6a1ﾛ뙢\uda70\uf6b5ﾚ똑\uda6a\uf6bfﾞ뙒\uda7c\uf6efﾖ뙂\uda39\uf6f5ￚ뙂").intern(), String.valueOf(j3), String.valueOf(j2)));
        this.f5846c = j2;
        this.f5847d = j3;
    }

    /* renamed from: ًٌٌٌٌَُِِِّّّْْْْٕٕٜٖٖٜٖٜٟ٘ٓٗٔ٘ٙٝٙ٘ٔٚٔٚٔ  reason: not valid java name and contains not printable characters */
    private static String m4986(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46641));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55833));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63183));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍَُّّْٖٕٜٖٜٖٖٖٞٓٙٔٙ٘٘ٗٚٛٞٙٙٙٔٚٙٗٙٚٞ  reason: not valid java name and contains not printable characters */
    private static int m4987(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-165254464);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}

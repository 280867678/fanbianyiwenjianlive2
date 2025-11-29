package com.bytedance.sdk.openadsdk;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface TTAppDownloadListener {
    /* renamed from: ًٌٌٌٌٌٍٍٍَُُِّّّْْٟٖٕٕٖٓٓٚٝٛٔٔٙٞٝٓٙ٘ٛ٘٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m839(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4368));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1661));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52575));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌَُُُِِِِّْٖٟٕٖٜٜٖٖٕٙٝٔٗٗٙٞٓٞٗٙٔٚٛ  reason: not valid java name and contains not printable characters */
    private static int m840(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-352845119);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void onDownloadActive(long j2, long j3, String str, String str2);

    void onDownloadFailed(long j2, long j3, String str, String str2);

    void onDownloadFinished(long j2, String str, String str2);

    void onDownloadPaused(long j2, long j3, String str, String str2);

    void onIdle();

    void onInstalled(String str, String str2);
}

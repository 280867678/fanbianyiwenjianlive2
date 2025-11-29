package com.duoduo.media;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: PlayState.java */
/* loaded from: classes.dex */
public enum j {
    STOPPED,
    PAUSED,
    PLAYING,
    BUFFERING,
    PREPARING,
    PREPARED,
    TRACK_END,
    SEEKING,
    CACHE_COMPLETED,
    ERROR,
    COMPLETED;

    /* renamed from: ًًًٌٌٌٌٌَُِّّْْْٜٟٜٖٜٗٙٙٞٚٝٛٔٗٓٓٓٚٗٚٔٛٗٝ  reason: not valid java name and contains not printable characters */
    private static int m2959(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-663279917);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌَََُِِِِّْٟٖٟٟٟٟٜٜٟٗٔٔٗ٘ٗٓٞٝٔٞٓٔٗٗٚٓ  reason: not valid java name and contains not printable characters */
    private static String m2960(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3670));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13386));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60029));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}

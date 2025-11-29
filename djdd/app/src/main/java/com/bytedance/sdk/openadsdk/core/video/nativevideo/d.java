package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import com.bytedance.sdk.openadsdk.core.widget.e;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: INewMediaCallback.java */
/* loaded from: classes.dex */
public interface d extends a {
    /* renamed from: ًًًًٌٌٍََُُِِِْْٕٜٜٖٕٓ٘ٞٗٝٞٔٝٗٙٓٝٙٛٙٛٓٝٙ  reason: not valid java name and contains not printable characters */
    private static String m1627(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39487));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17687));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62265));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٌٌٌٌٍََُِِّّّّْْْْٟٝٛٞٞٓٔٔٔٙٙٛٗ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m1628(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1243165923;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a(e.a aVar, String str);
}

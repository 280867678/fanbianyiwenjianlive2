package com.heytap.mcssdk.c;

import android.content.Context;
import android.content.Intent;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface d {
    /* renamed from: ٌٌٌٌٍَُِِّّّْْْٕٕٜٜٟٕٖٕ٘ٗٚٚٔٔ٘ٛٝٗٙٔٚٝٚٗ٘  reason: not valid java name and contains not printable characters */
    private static String m4339(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11111));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46621));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8491));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍِِِِِّْٕٟٖٟٕٜٜٟٜٛ٘ٛٓٔٗٙٔٓٗٚٓٛ٘ٛٙٚٗ  reason: not valid java name and contains not printable characters */
    private static int m4340(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1436703026;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    com.heytap.mcssdk.n.d a(Context context, int i2, Intent intent);
}

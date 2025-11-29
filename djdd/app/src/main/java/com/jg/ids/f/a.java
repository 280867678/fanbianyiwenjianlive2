package com.jg.ids.f;

import android.os.IInterface;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface a extends IInterface {
    /* renamed from: ٌٍُُُُِّّْْْٕٟٟٜٖٕٜٖٟٖٟٝٙٙٝٞٓٔٚٓٗٔٓٛٞ٘ٗٞ  reason: not valid java name and contains not printable characters */
    private static int m4501(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-845483509);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌَََُُِّّّٟٖٟٕٕٕٕٟٜٟٞٗٙٝ٘ٗ٘ٝٙٚٗٙٔٛٞٓ٘ٛٓٙ  reason: not valid java name and contains not printable characters */
    private static String m4502(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8344));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55202));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25633));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    String a();

    String a(String str);

    String b(String str);
}

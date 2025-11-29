package com.github.mjdev.libaums.d;

import com.github.mjdev.libaums.d.e.a;
import com.github.mjdev.libaums.g.c;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: BlockDeviceDriverFactory.java */
/* loaded from: classes.dex */
public class b {
    public static a a(c cVar) {
        return new a(cVar);
    }

    /* renamed from: ًًٌٌَََُُُِِِّّّّْْٖٕٖٖٕٖٖٕٕ٘ٙٛ٘ٛٞٙٞٝٚٗٓ  reason: not valid java name and contains not printable characters */
    private static int m4217(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2115315166);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍَُُُِِّْٜٜٜٜٟٟٖ٘ٗٔٓٝٙٗٓٙٞ٘ٞٗٞٝٗٝٞ٘  reason: not valid java name and contains not printable characters */
    private static String m4218(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49049));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27152));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8132));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}

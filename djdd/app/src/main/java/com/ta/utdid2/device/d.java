package com.ta.utdid2.device;

import com.pgl.sys.ces.out.ISdkLite;
import com.ta.utdid2.a.a.a;
import com.ta.utdid2.a.a.b;

/* loaded from: classes.dex */
public class d {
    /* renamed from: ًًٌٌٌٌٍَُّّّٟٟٟٕٟٖٖٖٕٔٔٔٙٚٓٙٓٗٔٔٝٔٔٙٝٓٝٚ  reason: not valid java name and contains not printable characters */
    private static String m5214(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35919));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47740));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38069));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍَُُُِِِِِّّْْٟٕٜٟٜٗٙٚٝٔٞٔٔٞٛٚٝٗٛٗٗٙ  reason: not valid java name and contains not printable characters */
    private static int m5215(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 326610215;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String c(byte[] bArr) {
        return a.a(b.encodeToString(bArr, 2));
    }

    public String d(String str) {
        return a.b(str);
    }

    public String c(String str) {
        return a.a(str);
    }
}

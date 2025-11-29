package com.ta.utdid2.device;

import com.pgl.sys.ces.out.ISdkLite;
import com.ta.utdid2.a.a.a;
import com.ta.utdid2.a.a.b;
import com.ta.utdid2.a.a.g;

/* loaded from: classes.dex */
public class e {
    /* renamed from: ًًٌٍِِِّْْٟٟٟٙٔٔٓٗٔٛٙٛٗٛٝٙٞ٘ٞٛٓٔٞ٘ٙٙٗٔٛٝ  reason: not valid java name and contains not printable characters */
    private static int m5216(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1208169313;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌٍٍٍٍٍََُِِِّْْٕٜٕٕٕٟٚٗٓٚ٘ٓٛ٘ٚٛٙ٘ٔٝ  reason: not valid java name and contains not printable characters */
    private static String m5217(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57479));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35646));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42145));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String d(String str) {
        return a.b(str);
    }

    public String e(String str) {
        String b2 = a.b(str);
        if (!g.m5181a(b2)) {
            try {
                return new String(b.decode(b2, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}

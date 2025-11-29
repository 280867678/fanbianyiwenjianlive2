package com.yanzhenjie.permission.k.h;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.a;
import com.yanzhenjie.permission.g;

/* compiled from: ListenerRequest.java */
/* loaded from: classes.dex */
public interface f {
    /* renamed from: ًًٍٍََُِّّّْْْْْٖٟٜٕٟٜٜٛٗٓ٘ٗٛٚ٘ٙٗ٘ٝٗٓٔٗٙ  reason: not valid java name and contains not printable characters */
    private static String m5518(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 650));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54372));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10316));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍَِِِّّْْٜٖٜٜٜٖٕٟٗٝٝ٘٘٘ٗٛٝٗٔ٘ٔ٘٘ٙٓٗ٘ٗٚٛٗ  reason: not valid java name and contains not printable characters */
    private static int m5519(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 301600687;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    f a(a<Void> aVar);

    f a(g<Void> gVar);

    f b(a<Void> aVar);

    void start();
}

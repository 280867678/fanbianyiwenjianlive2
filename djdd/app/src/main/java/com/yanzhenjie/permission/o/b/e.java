package com.yanzhenjie.permission.o.b;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.o.a;
import com.yanzhenjie.permission.p.d;

/* compiled from: MWriteRequestFactory.java */
/* loaded from: classes.dex */
public class e implements a.AbstractC0160a {
    /* renamed from: ًًٍٍَُُُِِّّّْْْٜٕٟٜٕٟٕٔٙٙ٘٘ٛٙٙٔٚٝٔٛٔٛٞ٘  reason: not valid java name and contains not printable characters */
    private static String m5588(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32312));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14143));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17723));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًَُُِِّّّّّْْْٖٜٜٕٞٚ٘ٛٔ٘ٔٙٗٓٚٝٔ٘ٓٛٛ٘ٓٞٙٗ  reason: not valid java name and contains not printable characters */
    private static int m5589(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1407005368;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.o.a.AbstractC0160a
    public f a(d dVar) {
        return new d(dVar);
    }
}

package com.yanzhenjie.permission.l;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.j.b;
import com.yanzhenjie.permission.m.f;

/* compiled from: Option.java */
/* loaded from: classes.dex */
public interface a {
    /* renamed from: ًٌٌٌٍَُِِّٜٟٜٖٜٕٖٜٝٛٛ٘ٗٛٓٚٔٓٞٔٚٞ٘ٔٛٛ٘٘ٙ٘  reason: not valid java name and contains not printable characters */
    private static int m5522(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1092716426;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍَََُُُُُِِّٕٖٕٕٜٖٟٜٙٞٝٝٛٚٔ٘ٚٝٗٛٛٚٗ  reason: not valid java name and contains not printable characters */
    private static String m5523(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45760));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27715));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8429));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    com.yanzhenjie.permission.o.a a();

    f b();

    com.yanzhenjie.permission.k.i.a c();

    com.yanzhenjie.permission.n.h.a d();

    b e();
}

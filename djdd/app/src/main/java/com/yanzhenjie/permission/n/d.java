package com.yanzhenjie.permission.n;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.n.g;

/* compiled from: MRequestFactory.java */
/* loaded from: classes.dex */
public class d implements g.a {
    /* renamed from: ُُِِِّّّّْْْْٜٕٜٖٞٓٚٝٚٓ٘ٞٗٚٝٚٗٔٗٚٝ٘ٝ٘ٔٓٝ  reason: not valid java name and contains not printable characters */
    private static String m5554(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4253));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38623));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47285));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌُِّّْْٟٖٕٖٕٜٜٜٜٟٚٚٝٚٝٙٔٞٙٝٝٚٗٙٓٓٛ٘ٛٛ  reason: not valid java name and contains not printable characters */
    private static int m5555(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 32566928;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.n.g.a
    public f a(com.yanzhenjie.permission.p.d dVar) {
        return new c(dVar);
    }
}

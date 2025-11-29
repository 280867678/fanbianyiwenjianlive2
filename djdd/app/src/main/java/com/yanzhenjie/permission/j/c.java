package com.yanzhenjie.permission.j;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.p.d;

/* compiled from: NRequest.java */
/* loaded from: classes.dex */
class c extends a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public c(d dVar) {
        super(dVar);
    }

    /* renamed from: ًًٌٌٍُُِِّّْْْْْٕٟٕٕٜٟٜٜٟٖٞٓٚٚٓ٘ٞٗٛٝٝٝ٘٘  reason: not valid java name and contains not printable characters */
    private static String m5478(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63140));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5959));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42095));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٌٍٍََُِّْْٜٕٖٖٟٕٓٞٗٝ٘٘ٓٙٔٞٗٝٚٞ٘ٙٙ  reason: not valid java name and contains not printable characters */
    private static int m5479(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1068932070);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.j.b
    public void start() {
        c();
        d();
    }
}

package com.yanzhenjie.permission.k.h;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.h;
import com.yanzhenjie.permission.p.d;

/* compiled from: J1Request.java */
/* loaded from: classes.dex */
class b extends a implements h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b(d dVar) {
        super(dVar);
    }

    /* renamed from: ًٌٌٍَََُُُُُُِِّّّّٟٕٟ٘ٓ٘ٗ٘ٔٙ٘ٓٗٗٗٞٚٛٚٓٓ  reason: not valid java name and contains not printable characters */
    private static int m5510(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1304579257;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍُُِِِّّّّّْْْْٜٖٜٜٖٜٟٞٔٛٞٔٓٛٚٛٝٔٛٙٞ٘ٞٗ  reason: not valid java name and contains not printable characters */
    private static String m5511(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27488));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38555));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31655));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.h
    public void V() {
    }

    @Override // com.yanzhenjie.permission.h
    public void cancel() {
    }

    @Override // com.yanzhenjie.permission.k.h.f
    public void start() {
        c();
    }
}

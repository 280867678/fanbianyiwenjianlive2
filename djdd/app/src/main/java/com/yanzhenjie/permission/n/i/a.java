package com.yanzhenjie.permission.n.i;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.p.d;

/* compiled from: AllRequest.java */
/* loaded from: classes.dex */
public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private d f6210a;

    public a(d dVar) {
        this.f6210a = dVar;
    }

    /* renamed from: ٌٌٌٍَِِّّْْْْٖٕٖٖٟٕٟٖٛٓٛٞٚٙٔٞٛٛٗٔٛٗٔ٘ٙٛ٘  reason: not valid java name and contains not printable characters */
    private static String m5568(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33619));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37256));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52639));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍََُُُُّّّٖٜٕٟٖٜٜٛٓٛٓٓٚ٘ٓٞٝٝٛٛٓٙٝٓٔٗ  reason: not valid java name and contains not printable characters */
    private static int m5569(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1753895630;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.n.i.c
    public void a(int i2) {
        new b(this.f6210a).a(i2);
    }
}

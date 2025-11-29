package com.duoduo.mobads.gdt.g;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: GdtLoginType.java */
/* loaded from: classes.dex */
public enum c {
    Unknow(0),
    WeiXin(1),
    QQ(2);
    

    /* renamed from: a  reason: collision with root package name */
    private int f4074a;

    c(int i2) {
        this.f4074a = i2;
        ordinal();
    }

    /* renamed from: ًٍٍَََُُُّّّْٜٟٕٖٟٕٖٕٓ٘ٓٚٛٛٔٛٞ٘ٓٝٙٔٞٛٗٗٓ  reason: not valid java name and contains not printable characters */
    private static int m3029(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-822674647);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍََُُِّّّْْٟٜٖٚٚ٘ٗٗٓ٘ٚٙٙٓ٘ٛ٘ٛٚ٘ٔٚٔ٘  reason: not valid java name and contains not printable characters */
    private static String m3030(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49470));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51201));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16862));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public final int a() {
        return this.f4074a;
    }
}

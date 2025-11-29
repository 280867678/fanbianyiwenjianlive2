package com.duoduo.mobads.gdt;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: GdtVideoOption.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public b f4053a = b.WIFI;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4054b = true;

    /* renamed from: ًًًٌٌٌٌٌٍَُّٟٜٜٕٜٜٕٜٖٕ٘ٞٗٙٞٓٝٚٓٚٞٛٝٝٝٗٝٚ  reason: not valid java name and contains not printable characters */
    private static String m3017(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24144));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49666));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4147));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍََِِِِّّْْٖٕٜٖٖٜٖٜٞٞ٘ٝٓٓٚٚٝٚٞٛٔٙٔ٘  reason: not valid java name and contains not printable characters */
    private static int m3018(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1717966994;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public e a(b bVar) {
        this.f4053a = bVar;
        return this;
    }

    public e a(boolean z) {
        this.f4054b = z;
        return this;
    }
}

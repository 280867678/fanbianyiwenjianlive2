package com.bytedance.sdk.openadsdk.core.i;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TplInfo.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public String f2284a;

    /* renamed from: b  reason: collision with root package name */
    public String f2285b;

    /* renamed from: c  reason: collision with root package name */
    public String f2286c;

    private m() {
    }

    public static m a() {
        return new m();
    }

    /* renamed from: ًًٌٍٍٍََََُِِّْْٖٕٖٕٖٟٔٗٞٝٞٙٞٚٝٞٔٗٚٛ٘ٝٔٙ  reason: not valid java name and contains not printable characters */
    private static String m1435(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56652));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34592));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52315));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍَََِِِْْْٕٕٜٜٜٜٖٖٕٓٝٙٝ٘ٞٞٙٓٛٚٗٓٙ٘ٙٓ  reason: not valid java name and contains not printable characters */
    private static int m1436(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1016214464);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public m b(String str) {
        this.f2285b = str;
        return this;
    }

    public m c(String str) {
        this.f2286c = str;
        return this;
    }

    public m a(String str) {
        this.f2284a = str;
        return this;
    }
}

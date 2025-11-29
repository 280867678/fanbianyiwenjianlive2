package com.bytedance.sdk.openadsdk.core.i;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ProcessPushModel.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public String f2249a;

    /* renamed from: b  reason: collision with root package name */
    public String f2250b;

    /* renamed from: c  reason: collision with root package name */
    public String f2251c;

    /* renamed from: d  reason: collision with root package name */
    public int f2252d = 3600000;

    /* renamed from: ًًًٍٍٍٍََََِِّّْٟٜٕٟٖٛٚٞٚٓ٘ٞٔٞٔ٘ٓٞٗٞٛ٘٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m1413(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-944922103);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍٍَََُُُِِّّْْْٟٜٕٕٖٖٜٖٔٗٝ٘ٙٝٙٝٔٚٝ  reason: not valid java name and contains not printable characters */
    private static String m1414(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10807));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62184));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23069));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}

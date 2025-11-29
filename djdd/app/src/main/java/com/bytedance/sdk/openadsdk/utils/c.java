package com.bytedance.sdk.openadsdk.utils;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: AdLocation.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final float f3496a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3497b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(float f2, float f3) {
        this.f3496a = f2;
        this.f3497b = f3;
    }

    /* renamed from: ًٌٍٍٍَُِِّٟٖٕٜٜٜٕٖٖٕٟٜٙ٘ٙٙٗٝ٘ٗٝٔٗٔٞٞٔٛٙٔ  reason: not valid java name and contains not printable characters */
    private static int m2441(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1473082455;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٌٍَََُِِْْْٜٕٖٖٜٖٖٟٗٛٚٔٔٓٓٓٗٗٗٓٛ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m2442(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26460));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53279));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26410));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}

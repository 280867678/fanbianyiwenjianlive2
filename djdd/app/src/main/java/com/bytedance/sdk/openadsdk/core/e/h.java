package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DownloadModel.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f2045a;

    /* renamed from: b  reason: collision with root package name */
    private final k f2046b;

    public h(k kVar, String str) {
        this.f2046b = kVar;
        this.f2045a = str;
    }

    /* renamed from: ًًًًٍَََُُُُِِِّّّْْْٜٜٕٕٟٓٚٙٙٙٓٞٚٔٚٞ٘٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m1311(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42881));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25083));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28780));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍَُِّّّّْْْْٖٟٕٕٕٖٕٞٗٝٞٔٓٝ٘ٗٝ٘ٞٛٗٞٛ  reason: not valid java name and contains not printable characters */
    private static int m1312(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1584831438);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}

package com.bytedance.sdk.openadsdk;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TTLocation {

    /* renamed from: a  reason: collision with root package name */
    private double f1562a;

    /* renamed from: b  reason: collision with root package name */
    private double f1563b;

    public TTLocation(double d2, double d3) {
        this.f1562a = 0.0d;
        this.f1563b = 0.0d;
        this.f1562a = d2;
        this.f1563b = d3;
    }

    /* renamed from: ًًًًٌٌٍََُُِِّْٖٕٖٟٔٚٛ٘٘ٙٛٔٞ٘ٚٝٛ٘ٝٛٝٞٛ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m879(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 151816490;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌَِِِِّْْٟٖٟٟٟٕٟٖٝٝٛٞٓٙٛٛٔٔٝٚٔٔٙٓٛٚ  reason: not valid java name and contains not printable characters */
    private static String m880(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45322));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14279));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64388));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public double getLatitude() {
        return this.f1562a;
    }

    public double getLongitude() {
        return this.f1563b;
    }

    public void setLatitude(double d2) {
        this.f1562a = d2;
    }

    public void setLongitude(double d2) {
        this.f1563b = d2;
    }
}

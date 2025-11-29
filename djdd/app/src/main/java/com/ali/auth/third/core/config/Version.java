package com.ali.auth.third.core.config;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class Version {

    /* renamed from: a  reason: collision with root package name */
    private int f929a;

    /* renamed from: b  reason: collision with root package name */
    private int f930b;

    /* renamed from: c  reason: collision with root package name */
    private int f931c;

    public Version(int i2, int i3, int i4) {
        this.f929a = i2;
        this.f930b = i3;
        this.f931c = i4;
    }

    /* renamed from: ًًًًٌٌٌٍََُُِْْْْْٕٟٕٟٜٜٟٕٖٕٜٖٖٕ٘ٞٚٚ٘ٔٔٙ  reason: not valid java name and contains not printable characters */
    private static String m32(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34998));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5292));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25098));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍََََُُّّّٖٖٖٜٟٖٖٕٖٟٝٗٞٗٞ٘ٚٞٙٙٗٙٗٓ  reason: not valid java name and contains not printable characters */
    private static int m33(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1062007434;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f929a);
        String intern = m32("袘").intern();
        sb.append(intern);
        sb.append(this.f930b);
        sb.append(intern);
        sb.append(this.f931c);
        return sb.toString();
    }
}

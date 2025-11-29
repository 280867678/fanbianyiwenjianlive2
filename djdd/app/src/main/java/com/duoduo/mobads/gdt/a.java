package com.duoduo.mobads.gdt;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: GdtAdSize.java */
/* loaded from: classes.dex */
public class a {
    public static final int AUTO_HEIGHT = -2;
    public static final int FULL_WIDTH = -1;

    /* renamed from: a  reason: collision with root package name */
    private int f4048a;

    /* renamed from: b  reason: collision with root package name */
    private int f4049b;

    public a(int i2, int i3) {
        this.f4048a = i2;
        this.f4049b = i3;
    }

    /* renamed from: ًًًًٌٌٌٌٍٍََُُُِّّّْْٟٜٕٖٟٕٖٟٜٓٙ٘ٗٝٗ٘ٔٓٚ  reason: not valid java name and contains not printable characters */
    private static String m3003(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16255));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25154));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53372));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍََُُُِِِّّّٕٟٕٖٕٜٜٟ٘ٗٙٔٞٙٔٞٙ٘ٚ٘ٚٞٚٙٛٙ  reason: not valid java name and contains not printable characters */
    private static int m3004(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1092926967);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public int a() {
        return this.f4049b;
    }

    public int b() {
        return this.f4048a;
    }
}

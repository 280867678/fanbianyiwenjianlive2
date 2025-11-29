package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: VerifyData.java */
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private int f2119a;

    /* renamed from: b  reason: collision with root package name */
    private int f2120b;

    /* renamed from: c  reason: collision with root package name */
    private int f2121c;

    /* renamed from: d  reason: collision with root package name */
    private String f2122d;

    /* renamed from: ًٍٍٍَََُُُِّْْْْٟٜٟٖٖٖٜٗٙٙ٘ٚٛٙٚٗٞٚٓٝٞ٘ٞٛ  reason: not valid java name and contains not printable characters */
    private static String m1337(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46157));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42246));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2302));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٍٍٍََِّْٟٟٖٕٟٜٜٞٓٙٞٞٗٗٔٞٙٝٓٙٔٝٙٓٗ٘  reason: not valid java name and contains not printable characters */
    private static int m1338(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 517450574;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(int i2) {
        this.f2119a = i2;
    }

    public void b(int i2) {
        this.f2120b = i2;
    }

    public void c(int i2) {
        this.f2121c = i2;
    }

    public int a() {
        return this.f2121c;
    }

    public String b() {
        return this.f2122d;
    }

    public void a(String str) {
        this.f2122d = str;
    }
}

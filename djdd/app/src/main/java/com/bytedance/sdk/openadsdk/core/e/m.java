package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: RenderInfo.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private boolean f2094a;

    /* renamed from: b  reason: collision with root package name */
    private double f2095b;

    /* renamed from: c  reason: collision with root package name */
    private double f2096c;

    /* renamed from: d  reason: collision with root package name */
    private double f2097d;

    /* renamed from: e  reason: collision with root package name */
    private double f2098e;

    /* renamed from: f  reason: collision with root package name */
    private double f2099f;

    /* renamed from: g  reason: collision with root package name */
    private double f2100g;

    /* renamed from: h  reason: collision with root package name */
    private String f2101h;

    /* renamed from: i  reason: collision with root package name */
    private int f2102i;

    /* renamed from: ًًٍٍُُُُِّْْْْْٟٖٖٖٖٕٖٕٜٜٖٗٛٚٚٛٓٗٓٞٓٚٛٝٛ  reason: not valid java name and contains not printable characters */
    private static String m1327(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30066));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1830));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29277));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍَََََُُُِِِِّّْٕٕٜٝٛٙٛٚٙٔٝٞٚٙٚٗٔٞٛ  reason: not valid java name and contains not printable characters */
    private static int m1328(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1797735026);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public boolean a() {
        return this.f2094a;
    }

    public double b() {
        return this.f2095b;
    }

    public double c() {
        return this.f2096c;
    }

    public double d() {
        return this.f2097d;
    }

    public double e() {
        return this.f2098e;
    }

    public double f() {
        return this.f2099f;
    }

    public double g() {
        return this.f2100g;
    }

    public int h() {
        return this.f2102i;
    }

    public void a(boolean z) {
        this.f2094a = z;
    }

    public void b(double d2) {
        this.f2096c = d2;
    }

    public void c(double d2) {
        this.f2097d = d2;
    }

    public void d(double d2) {
        this.f2098e = d2;
    }

    public void e(double d2) {
        this.f2099f = d2;
    }

    public void f(double d2) {
        this.f2100g = d2;
    }

    public void a(double d2) {
        this.f2095b = d2;
    }

    public void a(String str) {
        this.f2101h = str;
    }

    public void a(int i2) {
        this.f2102i = i2;
    }
}

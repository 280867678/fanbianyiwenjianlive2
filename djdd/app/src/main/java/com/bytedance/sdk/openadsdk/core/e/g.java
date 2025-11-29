package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DownConfig.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private int f2039a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f2040b = 1;

    /* renamed from: c  reason: collision with root package name */
    private int f2041c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f2042d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f2043e = -1;

    /* renamed from: f  reason: collision with root package name */
    private int f2044f = 1;

    /* renamed from: ًًًًٌٌٍٍَُِِْْْٖٖٕٟٜٟٝٔٔٙٛٝٗٓٝ٘ٗٗٓ٘ٛٙٓٗٓ  reason: not valid java name and contains not printable characters */
    private static int m1309(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 548430990;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍَََُُُُِِّّْْْْٟٜٕٖٖٟٝٗٝٓ٘ٗٓ٘ٙٓٚ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m1310(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64191));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60331));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63861));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int a() {
        return this.f2044f;
    }

    public int b() {
        return this.f2043e;
    }

    public boolean c() {
        return d() == 1;
    }

    public int d() {
        return this.f2039a;
    }

    public int e() {
        return this.f2040b;
    }

    public int f() {
        return this.f2041c;
    }

    public int g() {
        return this.f2042d;
    }

    public void a(int i2) {
        this.f2044f = i2;
    }

    public void b(int i2) {
        this.f2043e = i2;
    }

    public void c(int i2) {
        this.f2039a = i2;
    }

    public void d(int i2) {
        this.f2040b = i2;
    }

    public void e(int i2) {
        this.f2041c = i2;
    }

    public void f(int i2) {
        this.f2042d = i2;
    }
}

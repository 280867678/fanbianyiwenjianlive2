package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TmplDiffModel.java */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private String f2113a;

    /* renamed from: b  reason: collision with root package name */
    private String f2114b;

    /* renamed from: c  reason: collision with root package name */
    private String f2115c;

    /* renamed from: d  reason: collision with root package name */
    private String f2116d;

    /* renamed from: e  reason: collision with root package name */
    private String f2117e;

    /* renamed from: f  reason: collision with root package name */
    private String f2118f;

    /* renamed from: ًًٌٍٍٍََُُِّْٖٜٖٖٖٓٛٛٞٔٓٝٓٚٚٓٗٙ٘ٙٓٛٙٚٔٚٛ  reason: not valid java name and contains not printable characters */
    private static int m1335(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 165264908;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍََُُُُِِِٟٜٕٖٕٟٜٜٕٕٖٜ٘ٝٛٞٝٛٚٝٔٚٚٙٓٔٙ  reason: not valid java name and contains not printable characters */
    private static String m1336(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46851));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42243));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25955));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a() {
        return this.f2113a;
    }

    public String b() {
        return this.f2114b;
    }

    public String c() {
        return this.f2115c;
    }

    public String d() {
        return this.f2116d;
    }

    public String e() {
        return this.f2117e;
    }

    public String f() {
        return this.f2118f;
    }

    public p a(String str) {
        this.f2113a = str;
        return this;
    }

    public p b(String str) {
        this.f2114b = str;
        return this;
    }

    public p c(String str) {
        this.f2115c = str;
        return this;
    }

    public p d(String str) {
        this.f2116d = str;
        return this;
    }

    public p e(String str) {
        this.f2117e = str;
        return this;
    }

    public p f(String str) {
        this.f2118f = str;
        return this;
    }
}

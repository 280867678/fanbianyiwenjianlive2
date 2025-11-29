package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DeepLink.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private String f2036a;

    /* renamed from: b  reason: collision with root package name */
    private String f2037b;

    /* renamed from: c  reason: collision with root package name */
    private int f2038c;

    /* renamed from: ًًٍََََُُُُِِِّْْْٟٜٜٟٟٟٟٓٝٔٔٗٛٙٓٞٚٙٓٚٗ٘  reason: not valid java name and contains not printable characters */
    private static int m1307(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1841832310);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍََِِّّّّْْٟٖٟٜٕٜٖٖٟٖٜٚٙٞٚٝٞ٘ٞٝٓٓٝٓ٘  reason: not valid java name and contains not printable characters */
    private static String m1308(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44849));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30473));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46336));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a() {
        return this.f2036a;
    }

    public String b() {
        return this.f2037b;
    }

    public int c() {
        return this.f2038c;
    }

    public void a(String str) {
        this.f2036a = str;
    }

    public void b(String str) {
        this.f2037b = str;
    }

    public void a(int i2) {
        this.f2038c = i2;
    }
}

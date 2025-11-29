package com.bytedance.sdk.openadsdk.h.b;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: VideoHttpHeaderInfo.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f3186a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3187b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3188c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3189d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3190e;

    public a(String str, String str2, int i2, int i3, String str3) {
        this.f3186a = str;
        this.f3187b = str2;
        this.f3188c = i2;
        this.f3189d = i3;
        this.f3190e = str3;
    }

    /* renamed from: ٌٌٍٍَُُِّْْْٖٕٜٜٟٜٕٙٝٔٛٙٙٓٚ٘٘ٝٔٔٙٞٔٗ٘ٓ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m2151(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2077237905;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍَََُِْْٕٕٕٟٟٕٗٝٙٔ٘ٗ٘٘ٛٝٙٗ٘ٓ٘ٞٙٙٙٚٞٓ  reason: not valid java name and contains not printable characters */
    private static String m2152(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37083));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65148));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54745));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}

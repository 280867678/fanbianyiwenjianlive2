package com.bytedance.sdk.openadsdk;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TTImage {

    /* renamed from: a  reason: collision with root package name */
    private int f1559a;

    /* renamed from: b  reason: collision with root package name */
    private int f1560b;

    /* renamed from: c  reason: collision with root package name */
    private String f1561c;

    public TTImage(int i2, int i3, String str) {
        this.f1559a = i2;
        this.f1560b = i3;
        this.f1561c = str;
    }

    /* renamed from: ًٌٌٍََُُُِِِّْْٕٟٟٟٕٖٟٕٞٛٙٙٙٓٙٛٝٚٔٗٓٛٞٗٗ  reason: not valid java name and contains not printable characters */
    private static String m873(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30241));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3013));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60280));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٍٍٍِِٜٕٖٜٟٟٖٖٜٟٚٔٞٓٓٛٙ٘ٙٔٛٙٛٚٓٝ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m874(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 627478584;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public int getHeight() {
        return this.f1559a;
    }

    public String getImageUrl() {
        return this.f1561c;
    }

    public int getWidth() {
        return this.f1560b;
    }

    public boolean isValid() {
        String str;
        return this.f1559a > 0 && this.f1560b > 0 && (str = this.f1561c) != null && str.length() > 0;
    }
}

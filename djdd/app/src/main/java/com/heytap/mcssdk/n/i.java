package com.heytap.mcssdk.n;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private String f5360a;

    /* renamed from: b  reason: collision with root package name */
    private String f5361b;

    /* renamed from: ًًٌََُُُِّّّْْٜٖٟٕٖٜٖٕٖٟٚٔٓٚ٘ٗٛٗٗٙٝٓٔٝٚٚ  reason: not valid java name and contains not printable characters */
    private static int m4389(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1023905788);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍَََُِّّْٟٜٜٖٟٝٗٔٚٓٛٔٛٗٗٛٝٛٗٝٞ٘ٗٔٗٗٞ  reason: not valid java name and contains not printable characters */
    private static String m4390(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64660));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58339));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22418));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a() {
        return this.f5361b;
    }

    public void a(String str) {
        this.f5361b = str;
    }

    public String b() {
        return this.f5360a;
    }

    public void b(String str) {
        this.f5360a = str;
    }

    public String toString() {
        return m4390("ﳇ\ue396埰ﾌﳷ\ue391埻ﾝﳱ\ue3b1執ﾌﳡ\ue38f埦ﾄﳹ\ue3b0埧ﾝﳧ\ue380埠ﾖﳶ\ue386埛ﾛﲩ\ue3c4").intern() + this.f5360a + '\'' + m4390("ﲸ\ue3c3埿ﾼﳻ\ue38d埦ﾚﳺ\ue397垯\uffd8").intern() + this.f5361b + "'}";
    }
}

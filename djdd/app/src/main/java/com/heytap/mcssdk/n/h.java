package com.heytap.mcssdk.n;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class h extends d {

    /* renamed from: d  reason: collision with root package name */
    private String f5356d;

    /* renamed from: e  reason: collision with root package name */
    private String f5357e;

    /* renamed from: f  reason: collision with root package name */
    private String f5358f;

    /* renamed from: g  reason: collision with root package name */
    private String f5359g;

    /* renamed from: ًٌٌٍَُِِِِْٖٖٕٖٕٖٕٖٜٖٜٔٔٝٞٝٓٓٔٛٓٗٙ٘ٙٙ٘ٞٗ  reason: not valid java name and contains not printable characters */
    private static String m4387(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25037));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40488));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31483));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍَََُّّْْٖٜٜٕٟٖٖٖٟٟٝٚٞٞٗٚٔٙٔٔٗٛٓ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m4388(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1570742057;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void c(String str) {
        this.f5359g = str;
    }

    @Override // com.heytap.mcssdk.n.d
    public int d() {
        return d.MESSAGE_SPT_DATA;
    }

    public void d(String str) {
        this.f5357e = str;
    }

    public String e() {
        return this.f5359g;
    }

    public void e(String str) {
        this.f5358f = str;
    }

    public String f() {
        return this.f5357e;
    }

    public void f(String str) {
        this.f5356d = str;
    }

    public String g() {
        return this.f5358f;
    }

    public String h() {
        return this.f5356d;
    }

    public String toString() {
        return m4387("憞鹘窏ﾻ憬鹜窚ﾲ憨鹛窈ﾞ憪鹍窀ﾒ憊鹄窔ﾝ憬鹄窲ﾻ懰鸏").intern() + this.f5356d + '\'' + m4387("懡鸈窖ﾼ憢鹆窏ﾚ憣鹜竆\uffd8").intern() + this.f5357e + '\'' + m4387("懡鸈窖ﾻ憨鹛窘ﾍ憤鹘窏ﾖ憢鹆竆\uffd8").intern() + this.f5358f + '\'' + m4387("懡鸈窖ﾾ憽鹘窲ﾻ懰鸏").intern() + this.f5359g + "'}";
    }
}

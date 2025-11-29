package com.jg.ids.meizu;

import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public String f5489a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f5490b = 0;

    /* renamed from: c  reason: collision with root package name */
    public long f5491c = System.currentTimeMillis() + t.T_MS_DAY;

    /* renamed from: ًٍٍٍََُُُِِِّٜٕٖٕٖٟٟٖٚٙٝٓٓٔٞ٘ٞ٘ٞٚ٘ٝٓٙٙٓٗ  reason: not valid java name and contains not printable characters */
    private static String m4531(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56135));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23753));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64324));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًَََُُُُُُُِِِِّّْْٖٕٖٕٟٗٓٔٝٔٓٛٛٝٝٝٚ٘ٚٔٛ  reason: not valid java name and contains not printable characters */
    private static int m4532(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1347143468);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public d(String str, int i2) {
    }

    public final String toString() {
        return m4531("\udb11岨ﬨﾊ\udb22岍ﬥﾋ\udb26岲גּﾞ\udb2b岼ﬡￂ\udb60").intern() + this.f5489a + '\'' + m4531("\udb6b峩ﬧﾐ\udb23岬ﭹ").intern() + this.f5490b + m4531("\udb6b峩ﬡﾇ\udb37岠זּﾚ\udb23峴").intern() + this.f5491c + '}';
    }
}

package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ClickArea.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2008a = true;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2009b = true;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2010c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2011d = true;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2012e = true;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2013f = true;

    /* renamed from: ًًٌٍٍٍََِّّْْْٜٖٖٜٟٟٕٜٟٟ٘٘ٗٛٙٓٞٓ٘ٛ٘ٔٞٚٙٗ  reason: not valid java name and contains not printable characters */
    private static int m1299(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1808586399;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍََََُِِِّّّْٜٕٟٖٟٜٕٖٖٖٖٟٝٔٞ٘ٙٝٚٚٗٚٝٓ  reason: not valid java name and contains not printable characters */
    private static String m1300(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56805));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29736));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46403));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String toString() {
        return m1300("\udda6瑄딪ﾜ\udd8e瑩딱ﾚ\udd84瑓딠ﾓ\udd8c瑋딨ﾪ\udd95瑘딦ﾍ\udda6瑇딭ﾋ\udd80瑆딷ﾾ\udd97瑍딢ￂ").intern() + this.f2008a + m1300("\uddc9琈딠ﾓ\udd8c瑋딨ﾪ\udd95瑘딦ﾍ\uddab瑇딭ﾼ\udd8a瑆딷ﾚ\udd8b瑜딂ﾍ\udd80瑉땾").intern() + this.f2009b + m1300("\uddc9琈딠ﾓ\udd8c瑋딨ﾳ\udd8a瑟딦ﾍ\udda6瑇딭ﾋ\udd80瑆딷ﾾ\udd97瑍딢ￂ").intern() + this.f2010c + m1300("\uddc9琈딠ﾓ\udd8c瑋딨ﾳ\udd8a瑟딦ﾍ\uddab瑇딭ﾼ\udd8a瑆딷ﾚ\udd8b瑜딂ﾍ\udd80瑉땾").intern() + this.f2011d + m1300("\uddc9琈딠ﾓ\udd8c瑋딨ﾽ\udd90瑜딷ﾐ\udd8b瑩딱ﾚ\udd84琕").intern() + this.f2012e + m1300("\uddc9琈딠ﾓ\udd8c瑋딨ﾩ\udd8c瑌딦ﾐ\udda4瑚딦ﾞ\uddd8").intern() + this.f2013f + '}';
    }
}

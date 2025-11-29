package com.jg.ids;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public enum j {
    l(-1, m4517("\uf14c䕟둲ﾊ\uf149䕁둮ﾍ\uf14d").intern()),
    f5473a(0, m4517("\uf171䕤둀ﾨ\uf17c䕸").intern()),
    f5474b(1, m4517("\uf161䕘둠ﾐ\uf154䕘").intern()),
    f5475c(2, m4517("\uf14f䕘둷ﾐ").intern()),
    f5476d(3, m4517("\uf156䕁둱ﾐ").intern()),
    f5477e(4, m4517("\uf154䕞둵ﾐ\uf14b䕞둭ﾞ").intern()),
    f5478f(5, m4517("\uf155䕔둯ﾐ\uf14f䕞").intern()),
    f5479g(6, m4517("\uf158䕂둴ﾌ").intern()),
    f5480h(7, m4517("\uf14a䕐둬ﾌ\uf14c䕟둦").intern()),
    f5481i(8, m4517("\uf154䕔둨ﾅ\uf14c").intern()),
    f5482j(9, m4517("\uf158䕝둱ﾌ").intern()),
    f5483k(10, m4517("\uf157䕄둣ﾖ\uf158").intern());
    
    private String m;

    /* renamed from: ًٍٍََُُُُُِِِِّّّْٕٜٖٟٕٖٝٙٚٚ٘ٗٙٔٝٚٝٚٚٚٓٞ  reason: not valid java name and contains not printable characters */
    private static String m4517(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61753));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17713));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46081));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًُُُُّْْْْْْٖٜٜٖٟٟٕٟٞٞٗٛٓٙٝ٘ٓ٘ٗٚٚٚٝٝٗٙٚٔ  reason: not valid java name and contains not printable characters */
    private static int m4518(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1050755505;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    j(int i2, String str) {
        this.m = str;
    }

    public static j a(String str) {
        j[] values;
        if (TextUtils.isEmpty(str)) {
            return l;
        }
        for (j jVar : values()) {
            if (jVar.m.equalsIgnoreCase(str)) {
                return jVar;
            }
        }
        return l;
    }
}

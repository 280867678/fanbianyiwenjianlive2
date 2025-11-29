package com.duoduo.ui.widgets.lrcview;

import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Locale;

/* compiled from: LrcUtils.java */
/* loaded from: classes.dex */
public class b {
    public static String a(long j2) {
        int i2 = (int) ((j2 / 1000) % 60);
        Locale locale = Locale.getDefault();
        Object[] objArr = {Integer.valueOf((int) (j2 / t.T_MS_MINUTE))};
        String intern = m3800("뚥夯䋮ﾛ").intern();
        String format = String.format(locale, intern, objArr);
        String format2 = String.format(Locale.getDefault(), intern, Integer.valueOf(i2));
        return format + m3800("뚺").intern() + format2;
    }

    /* renamed from: ًًًَُُِْْْٖٖٟٕٟٟٟٞٚٚٝٗٔٓٚٝٞٗٛٛٚٞٞٔٔٚ٘ٔٔٓ  reason: not valid java name and contains not printable characters */
    private static int m3799(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1146397324;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍٍََِّْٟٖٕٕٕٟٕٕٕٕٕٕٕٞٓٙٔٔٞٙٗٗٚٗ٘ٞٓ٘ٝٚ  reason: not valid java name and contains not printable characters */
    private static String m3800(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46720));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 22815));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17116));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}

package com.ss.android.socialbase.appdownloader;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DevicesUtils.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f5809a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f5810b;

    public static boolean a() {
        if (!f5810b) {
            try {
                if (Class.forName(m4945("\u20ff\u1ca8뜘ﾖ\u20bc\u1cae뜞\uffd1⃐\u1cb4뜄ﾓ\u20f6").intern()) != null) {
                    f5809a = true;
                }
            } catch (Exception unused) {
            }
            f5810b = true;
        }
        return f5809a;
    }

    /* renamed from: ًًٌٌٌٌٍٍَُُِِِِِٟٖٕٕٖٟٟٖٞٝٝ٘ٔ٘ٛٙٝٔٛٔٔٝٗٞ  reason: not valid java name and contains not printable characters */
    private static int m4944(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-39413770);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍٍَُُُُِّْٕٕٟٜٜٜٕٕٖٟٙٔٞٓٓٞٝٞٛ٘ٗٙٔٚٝ  reason: not valid java name and contains not printable characters */
    private static String m4945(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8338));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7361));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46957));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}

package com.ss.android.socialbase.downloader.impls;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.l;
import d.k.a.d.a.i.d;

/* compiled from: DefaultIdGenerator.java */
/* loaded from: classes.dex */
public class i implements l {
    /* renamed from: ًًًٌٌٌٍٍٍٍٍَََِّْْٖٖٕٕٖٟٜٟٔٚٛٛٚٓٓٙ٘ٓٛٓٗٓ  reason: not valid java name and contains not printable characters */
    private static String m5116(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25799));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65125));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55421));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍٍَََُُُِِِّْْٟٟٕٕٟٕٕٚٚٝٚٗٓٔٙٚ٘ٔٔٔٓٞ  reason: not valid java name and contains not printable characters */
    private static int m5117(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 522864961;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.l
    public int a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        String c2 = d.c(String.format(m5116("擢︖\ud822ￚ撴").intern(), str, str2));
        if (TextUtils.isEmpty(c2)) {
            return 0;
        }
        return c2.hashCode();
    }
}

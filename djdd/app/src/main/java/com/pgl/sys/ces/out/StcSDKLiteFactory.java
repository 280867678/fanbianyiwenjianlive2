package com.pgl.sys.ces.out;

import android.content.Context;
import com.pgl.sys.ces.b;

/* loaded from: classes.dex */
public class StcSDKLiteFactory {

    /* renamed from: a  reason: collision with root package name */
    private static ISdkLite f5561a;

    public static ISdkLite getInstance() {
        return f5561a;
    }

    @Deprecated
    public static ISdkLite getSDK(Context context, String str) {
        if (f5561a == null) {
            synchronized (StcSDKLiteFactory.class) {
                if (f5561a == null) {
                    f5561a = b.a(context, str, ISdkLite.REGION_UNSET);
                }
            }
        }
        return f5561a;
    }

    public static ISdkLite getSDK(Context context, String str, int i2) {
        if (f5561a == null) {
            synchronized (StcSDKLiteFactory.class) {
                if (f5561a == null) {
                    f5561a = b.a(context, str, i2);
                }
            }
        }
        return f5561a;
    }

    /* renamed from: ًٍَََِّّّّْْْْْٜٟٜٕٟٜٕٟٝٔٞٗٗٓٔٝ٘ٝٙ٘ٞٛٛ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m4617(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41233));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 812));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42632));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍََُُُُّّّْٖٜٖٟٟٟٕٟٟٕٗٓٚٛٚٚٝٙٔٚٝٔٗٞٛٙ  reason: not valid java name and contains not printable characters */
    private static int m4618(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 454805738;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}

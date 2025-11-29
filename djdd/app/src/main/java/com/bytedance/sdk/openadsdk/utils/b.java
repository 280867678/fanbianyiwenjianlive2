package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.Intent;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ActivityUtil.java */
/* loaded from: classes.dex */
public class b {

    /* compiled from: ActivityUtil.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٍٍٍََُُِِّّّْْْٕٕٜٕٕٕٕٖٖٟٓٙٛ٘ٞٗٗٝٞٗٚ٘ٓ  reason: not valid java name and contains not printable characters */
        private static int m2439(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1679073939);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍُُُِِِِّّْٜٟٟٟٖٟٗٗٓٓ٘ٞٓٞٙٓٓ٘٘ٞٞٙٗٔٔٞ  reason: not valid java name and contains not printable characters */
        private static String m2440(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42819));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4063));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52429));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void a(Throwable th);
    }

    public static void a(Context context, Intent intent, a aVar) {
        if (context != null && intent != null) {
            try {
                context.startActivity(intent);
                if (aVar != null) {
                    aVar.a();
                }
            } catch (Throwable th) {
                if (aVar != null) {
                    aVar.a(th);
                }
            }
        }
    }

    /* renamed from: ًٌٌٌٌٍٍٍٍََِِّّْْٕٟٜٟٜٜٖٕٝٗٔٓٛٝٞٗٛٚٗٝٞٙ٘  reason: not valid java name and contains not printable characters */
    private static int m2437(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1348978842);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍٍٍٍَََََِِّْْْْٖٜٜٕٟٜٟٓٔ٘ٗٝٔٓٓٛ٘٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m2438(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10994));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18696));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 24587));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}

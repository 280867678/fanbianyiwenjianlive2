package com.qihoo.util;

import android.content.Context;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class QHDialog {
    /* renamed from: ًٌٌٌٌٌٍٍٍٍٍٍَُُِِْْْْٖٜٟٜٕٜٕٓٚٔٗٝٔٚٞٔٚٗٔ  reason: not valid java name and contains not printable characters */
    private static int m4624(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1068893363;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍََُِّْْْْٖٟٕٖٕٜٜٞ٘ٓٔٛٛٛٔٚٝٓ٘ٛٞٞٗٙٞ  reason: not valid java name and contains not printable characters */
    private static String m4625(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33026));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51776));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63951));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void showDialog(Context context, String str) {
        Thread thread = new Thread(new RunnableC0121(context, str));
        synchronized (thread) {
            try {
                thread.start();
                if (Build.VERSION.SDK_INT >= 19) {
                    thread.wait();
                } else {
                    Thread.sleep(3000L);
                }
            } catch (InterruptedException e2) {
            }
        }
    }
}

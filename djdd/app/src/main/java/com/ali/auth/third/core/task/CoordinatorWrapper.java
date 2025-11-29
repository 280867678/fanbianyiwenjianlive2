package com.ali.auth.third.core.task;

import android.annotation.TargetApi;
import android.os.AsyncTask;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class CoordinatorWrapper<Params> {
    /* renamed from: ًًًٌٌَُِِِِْْٖٖٖٜٕٜٕٜٜٟٟٟٟٚٚٓٙٔٗٔٗٝٝٓٔ٘٘  reason: not valid java name and contains not printable characters */
    private static int m180(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 780860615;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍٍٍِِِِِِّّّّْْْٜٜٖٜٜٝٔٗ٘ٔٝٚٛٞٙٝٞٓٝٔٝٞ  reason: not valid java name and contains not printable characters */
    private static String m181(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18719));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7691));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18371));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void execute(AsyncTask asyncTask, Params... paramsArr) {
        if (asyncTask != null) {
            try {
                asyncTask.execute(paramsArr);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @TargetApi(11)
    public void execute(Runnable runnable) {
        if (runnable != null) {
            Coordinator.execute(runnable);
        }
    }
}

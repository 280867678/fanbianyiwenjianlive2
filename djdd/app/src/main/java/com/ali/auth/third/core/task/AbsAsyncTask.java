package com.ali.auth.third.core.task;

import android.os.AsyncTask;
import com.ali.auth.third.core.trace.SDKLogger;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public abstract class AbsAsyncTask<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    /* renamed from: ًًًًًًٌٌٌٌَِِْْْٜٖٟٔ٘ٛٛٓ٘ٚٗٙٚٚ٘ٛٓٝٗٗٗٞٓٗ  reason: not valid java name and contains not printable characters */
    private static int m164(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-724197557);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍٍٍَََِِّّّْْْٟٜٟٖٜٜٕٖٖٙٓٗٓٝٛٓٝٗٓٞٚٛٓٛ  reason: not valid java name and contains not printable characters */
    private static String m165(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64476));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38732));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47528));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected abstract Result asyncExecute(Params... paramsArr);

    protected abstract void doFinally();

    @Override // android.os.AsyncTask
    protected Result doInBackground(Params... paramsArr) {
        try {
            return asyncExecute(paramsArr);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                SDKLogger.e(m165("﮷霩맚ﾑ﮹霠").intern(), th.getMessage(), th);
                doWhenException(th);
                doFinally();
                return null;
            } finally {
                doFinally();
            }
        }
    }

    protected abstract void doWhenException(Throwable th);
}

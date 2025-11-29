package com.ali.auth.third.core.task;

import android.app.Activity;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public abstract class TaskWithDialog<Params, Progress, Result> extends AbsAsyncTask<Params, Progress, Result> {
    protected Activity activity;

    public TaskWithDialog(Activity activity) {
        this.activity = activity;
    }

    /* renamed from: ًًٌٍٍٍَََُّّّّْْْْْٜٖٕٖٕٖٜٟٜٗ٘ٚٛٙٛٞٗٛٗ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m182(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29435));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11513));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8978));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍٍَََُِِّّْْْْْْْْٟٟٖٕٕٕٚٔٞٛٗٙٔٗٝٗٚٛ  reason: not valid java name and contains not printable characters */
    private static int m183(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 852693053;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doFinally() {
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
    }
}

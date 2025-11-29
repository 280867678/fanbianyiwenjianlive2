package com.jg.bh.c;

import android.content.Context;
import android.os.AsyncTask;
import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

@QVMProtect
/* loaded from: classes.dex */
public final class d extends AsyncTask<Context, Void, Context> {
    static {
        StubApp.interface11(11130);
    }

    private native Context a(Context... contextArr);

    private native String a(Context context);

    private static native String a(String str);

    private native String a(byte[] bArr);

    public static native boolean a(Context context, String str);

    private static native boolean b(String str);

    /* renamed from: ًًٌٌٌٍُُُُِِِِِّْٜٕٕٕٕٖٜٖٕٖٟٚٙٝٝٗٔٙٙ٘ٚٙٔ  reason: not valid java name and contains not printable characters */
    private static int m4439(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-382754067);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَُُُُُِّْْٟٟٖٖٖٖٟٜ٘ٚٗ٘ٞٝٚ٘ٙٞٚٚٗٔٞٚ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m4440(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35477));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2659));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32867));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.os.AsyncTask
    protected final native /* synthetic */ Context doInBackground(Context[] contextArr);

    @Override // android.os.AsyncTask
    protected final native /* synthetic */ void onPostExecute(Context context);
}

package com.qihoo.util;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Looper;
import com.pgl.sys.ces.out.ISdkLite;

/* renamed from: com.qihoo.util.ᵢˋ  reason: contains not printable characters */
/* loaded from: classes.dex */
final class RunnableC0121 implements Runnable {

    /* renamed from: ᵢˋ  reason: contains not printable characters */
    private /* synthetic */ Context f7;

    /* renamed from: ᵢˎ  reason: contains not printable characters */
    private /* synthetic */ String f8;

    /* renamed from: ًًٍٍٍٍََُِِِّْٖٕٜٜٕٟٔٝٙٛٓٝٙٝٙٙٗٓٓٝٗٞٓٔٓٔ  reason: not valid java name and contains not printable characters */
    private static int m4626(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2101954414);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍُُِِِّّّْْٟٖٜٟٕٕٔٛٙٛٛٚٗٝٝٚٚٗٞٔ٘ٛٓٛٞٚٞ  reason: not valid java name and contains not printable characters */
    private static String m4627(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12525));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14755));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42079));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC0121(Context context, String str) {
        this.f7 = context;
        this.f8 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper.prepare();
        AlertDialog create = new AlertDialog.Builder(this.f7).setMessage(this.f8).setCancelable(false).setPositiveButton(m4627("䢃戹").intern(), new DialogInterface$OnClickListenerC0122(this)).create();
        create.getWindow().setType(2005);
        create.show();
        Looper.loop();
    }
}

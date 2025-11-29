package com.qihoo.util;

import android.content.DialogInterface;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;

/* renamed from: com.qihoo.util.ᵢˎ  reason: contains not printable characters */
/* loaded from: classes.dex */
final class DialogInterface$OnClickListenerC0122 implements DialogInterface.OnClickListener {
    /* renamed from: ٍٍََُْْْٜٖٟٕٜٜٕٟٔٝٔٞٔٝٗٛٚ٘ٝٝٚ٘ٔ٘ٗٗٗٛٚٙ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m4628(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1424104370;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍََُُُُُِِّّّّّٜٕٜٖٜٕ٘ٝٚٔٛٞٗٝٞٝٔٚٓٚٛ٘  reason: not valid java name and contains not printable characters */
    private static String m4629(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 136));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49532));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43510));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC0122(RunnableC0121 r1) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        Thread currentThread = Thread.currentThread();
        synchronized (currentThread) {
            if (Build.VERSION.SDK_INT >= 19) {
                currentThread.notify();
            }
        }
    }
}

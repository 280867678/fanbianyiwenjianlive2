package com.bytedance.embedapplog.collector;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.embedapplog.b.e;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class Collector extends BroadcastReceiver {
    /* renamed from: ًًًًًًٌٌٍٍٍٍٍٍَََُُّّْْْْْٕٜٖٕٗٛٓٗٙٞٚٓٚٔ  reason: not valid java name and contains not printable characters */
    private static int m663(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2134770698;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍََُُُِْْٟٜٕٜٖٖٟٖٖٛٗٞٔٙٙٗ٘ٚٙٞٚٓٞٛٚٗٔ  reason: not valid java name and contains not printable characters */
    private static String m664(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42417));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41307));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18149));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String[] stringArrayExtra = intent.getStringArrayExtra(m664("ꗴꄖ䚧ﾺꗵꄄ䚮ﾠꗵꄚ䚱ﾾ").intern());
        if (stringArrayExtra == null || stringArrayExtra.length <= 0) {
            h.a(null);
        } else {
            e.a(stringArrayExtra);
        }
    }
}

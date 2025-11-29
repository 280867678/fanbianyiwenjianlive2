package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import a.b.a.s0;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: InsertAdDialog.java */
/* loaded from: classes.dex */
public class l extends Dialog {
    public l(@g0 Context context, @s0 int i2) {
        super(context, i2);
    }

    /* renamed from: ًًٌٍَُُّّْْٜٜٖٟٟٖٟٜٟٖٓٚٙٗٗٙٙٙٗٙٚٗٚٝٝٗٙٓٓ  reason: not valid java name and contains not printable characters */
    private static int m1447(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2003024490;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍَُُِِْْٟٕٖٜٟٕٖٚٓ٘ٓ٘ٞٓٛ٘ٓٓٝٔٚٓٞٚٓٓٚٞ  reason: not valid java name and contains not printable characters */
    private static String m1448(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54903));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36649));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39018));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
    }
}

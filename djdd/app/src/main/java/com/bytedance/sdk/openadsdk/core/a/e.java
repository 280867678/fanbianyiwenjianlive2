package com.bytedance.sdk.openadsdk.core.a;

import a.b.a.g0;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: RewardBarClickListener.java */
/* loaded from: classes.dex */
public abstract class e extends a {
    public e(@g0 Context context, @g0 k kVar, @g0 String str, int i2) {
        super(context, kVar, str, i2);
    }

    /* renamed from: ٍٍُُِِِِّّْْٕٖٟٕٕٕٗٚٗٙٛٚٓ٘ٗ٘٘٘ٝٚ٘ٝٞٚٓٔٝٙ  reason: not valid java name and contains not printable characters */
    private static int m1249(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 493109934;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٍٍٍٍٍَُِِِْْٟٜٟٟٕٜٕٜ٘ٛ٘ٗٙٓٓٔٗٔٓٗٚ  reason: not valid java name and contains not printable characters */
    private static String m1250(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57409));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35429));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19332));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.a.a, com.bytedance.sdk.openadsdk.core.a.b, com.bytedance.sdk.openadsdk.core.a.c
    public void a(View view, int i2, int i3, int i4, int i5) {
        a_(view, i2, i3, i4, i5);
        super.a(view, i2, i3, i4, i5);
    }

    protected abstract void a_(View view, int i2, int i3, int i4, int i5);
}

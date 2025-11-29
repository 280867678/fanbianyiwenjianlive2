package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.k;
import com.bytedance.sdk.openadsdk.core.u;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.pgl.sys.ces.out.ISdkLite;

@Deprecated
/* loaded from: classes.dex */
public class TTAdManagerFactory {

    /* renamed from: a  reason: collision with root package name */
    private static final TTAdManager f1549a = new u();

    private TTAdManagerFactory() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TTAdManager a() {
        return f1549a;
    }

    public static TTAdManager getInstance(Context context) {
        return getInstance(context, false);
    }

    /* renamed from: ًًًًًٌٌٍَُُِِّّْْٕٕٜٟٖٖٚٔٝٞٛٛٝٔٙٙٔٔٚٓٛٓٙ  reason: not valid java name and contains not printable characters */
    private static String m813(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57371));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55586));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9710));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍََُُُِِِّّّْْٜٖٟٟٔٞٙٛٝٞٓٝٙٝٙٛ٘ٗٞٚٛٙٞ٘  reason: not valid java name and contains not printable characters */
    private static int m814(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-684845550);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static TTAdManager getInstance(Context context, boolean z) {
        if (z) {
            b.a();
        }
        k.a(context);
        return f1549a;
    }
}

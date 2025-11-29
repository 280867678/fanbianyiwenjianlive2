package com.bytedance.sdk.openadsdk.i;

import com.bytedance.sdk.openadsdk.multipro.c.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: TrackAdUrlImpl4MultiProcess.java */
/* loaded from: classes.dex */
public class c implements a {
    /* renamed from: ًًًٌٍٍٍَََُُِِِِِٜٕٜٕٖٖٜٚٓٓٝٙٗٓ٘ٝٔ٘ٗ٘ٗٙٗ  reason: not valid java name and contains not printable characters */
    private static String m2281(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34528));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 21510));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2024));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٍَُُِِْٟٜٖٕٖٟٖٜٔٞٛٓ٘٘٘ٚٞ٘ٓٛٙ٘ٔٓٗٛ  reason: not valid java name and contains not printable characters */
    private static int m2282(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1668283923);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(String str, List<String> list, boolean z) {
        a.a(str, list, z);
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(String str) {
        a.b(str);
    }
}

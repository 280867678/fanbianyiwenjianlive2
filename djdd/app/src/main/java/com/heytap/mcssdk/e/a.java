package com.heytap.mcssdk.e;

import android.content.Context;
import com.heytap.mcssdk.n.d;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class a implements c {
    /* renamed from: ًًًٌٌٍٍََُُِِِْٜٟٖٖٜٕٝٞٞٞٙٓٝٔٗٗٛٙٓٔٞٓٛٔٙ  reason: not valid java name and contains not printable characters */
    private static int m4345(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-922932048);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍٍَُُُِّّْٖٟٕٖٜٝٝٚٚٝٛٚٝٝ٘ٙٗٚٝ٘ٝٓٝٔ  reason: not valid java name and contains not printable characters */
    private static String m4346(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36172));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36286));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2683));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.heytap.mcssdk.e.c
    public final void a(Context context, d dVar, com.heytap.mcssdk.h.a aVar) {
        if (dVar != null && dVar.d() == 4098) {
            com.heytap.mcssdk.n.a aVar2 = (com.heytap.mcssdk.n.a) dVar;
            if (aVar != null) {
                aVar.a(context, aVar2);
            }
        }
    }
}

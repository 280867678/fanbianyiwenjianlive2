package com.heytap.mcssdk.e;

import android.content.Context;
import com.heytap.mcssdk.h.a;
import com.heytap.mcssdk.n.d;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class b implements c {
    /* renamed from: ًٌٍَََِّّّّّّْْْْٟٖٖٟٖٖٝٝٝٙٗٞٙٛٔٙٛٔٓٚٙٔٚ  reason: not valid java name and contains not printable characters */
    private static String m4347(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3657));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13352));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59932));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍََََُُُُُِّّْٟٕٖٜٟٖٟٛٝٓٞٗ٘٘٘ٛٙٙٔٞٝ  reason: not valid java name and contains not printable characters */
    private static int m4348(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1636451996;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.heytap.mcssdk.e.c
    public final void a(Context context, d dVar, a aVar) {
        if (dVar != null && dVar.d() == 4105) {
            com.heytap.mcssdk.n.b bVar = (com.heytap.mcssdk.n.b) dVar;
            if (aVar != null) {
                aVar.a(context, bVar);
            }
        }
    }
}

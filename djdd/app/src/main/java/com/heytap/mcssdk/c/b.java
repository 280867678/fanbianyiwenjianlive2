package com.heytap.mcssdk.c;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.n.d;
import com.heytap.mcssdk.o.a;
import com.heytap.mcssdk.o.e;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class b extends c {
    /* renamed from: ًٌٍََََُِّْْٕٕٕٕٟٟٜٔٞٗٛٝ٘ٗٝ٘ٓٙٚٚٛٞٓٗ٘٘ٓٛ  reason: not valid java name and contains not printable characters */
    private static int m4335(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-652298326);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍَُُِِِّْْْْٟٕٜٜٖٖٖٔٓٙٛٛٛٗٞٞٙٞٛٔ٘ٚٔ  reason: not valid java name and contains not printable characters */
    private static String m4336(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39555));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9713));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34113));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.heytap.mcssdk.c.d
    public final d a(Context context, int i2, Intent intent) {
        if (4105 == i2) {
            return a(intent);
        }
        return null;
    }

    @Override // com.heytap.mcssdk.c.c
    public final d a(Intent intent) {
        try {
            com.heytap.mcssdk.n.b bVar = new com.heytap.mcssdk.n.b();
            bVar.c(Integer.parseInt(a.a(intent.getStringExtra(m4336("髠▞蔬ﾒ髢▟蔥").intern()))));
            bVar.d(Integer.parseInt(a.a(intent.getStringExtra(m4336("髠▞蔥ﾚ").intern()))));
            bVar.e(a.a(intent.getStringExtra(m4336("髠▞蔯ﾋ髦▟蔵").intern())));
            bVar.c(a.a(intent.getStringExtra(m4336("髢▁蔱ﾴ髦█").intern())));
            bVar.d(a.a(intent.getStringExtra(m4336("髢▁蔱ﾬ髦▒蔳ﾚ髷").intern())));
            bVar.a(a.a(intent.getStringExtra(m4336("髢▁蔱ﾯ髢▒蔪ﾞ髤▔").intern())));
            e.a(m4336("髌▟蔉ﾞ髭▕蔭ﾚ髊▟蔵ﾚ髭▅蕬ﾒ髦▂蔲ﾞ髤▔蕻").intern() + bVar.toString());
            return bVar;
        } catch (Exception e2) {
            e.a(m4336("髌▟蔉ﾞ髭▕蔭ﾚ髊▟蔵ﾚ髭▅蕬ￒ").intern() + e2.getMessage());
            return null;
        }
    }
}

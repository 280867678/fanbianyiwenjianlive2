package com.heytap.mcssdk.c;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.a;
import com.heytap.mcssdk.n.d;
import com.heytap.mcssdk.n.h;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class e extends c {
    /* renamed from: ًًًًًٌٍٍٍٍٍَََََُّّّْٕٟٖٟٟٖٖٞٞٓٓٚٞٛٗٗٛٓ٘  reason: not valid java name and contains not printable characters */
    private static String m4341(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33166));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42171));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41798));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٍٍَََُُِِِِّّّٕٖٕٕٟٖٛٙٙٝٔ٘ٔٝٚٝٓٓٔٛ  reason: not valid java name and contains not printable characters */
    private static int m4342(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1395906083;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.heytap.mcssdk.c.d
    public final d a(Context context, int i2, Intent intent) {
        if (4103 != i2) {
            return null;
        }
        d a2 = a(intent);
        a.a(context, (h) a2, m4341("臾\ua4ceꌵﾗ臑\ua4cfꌴﾞ臠\ua4c8ꌫﾖ臺").intern());
        return a2;
    }

    @Override // com.heytap.mcssdk.c.c
    public final d a(Intent intent) {
        try {
            h hVar = new h();
            hVar.a(Integer.parseInt(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4341("臣ꓞꌵﾌ臯ꓜꌣﾶ臊").intern()))));
            hVar.b(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4341("臺ꓚꌵﾔ臇꓿").intern())));
            hVar.a(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4341("臯\ua4cbꌶﾯ臯ꓘꌭﾞ臩ꓞ").intern())));
            hVar.d(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4341("臭ꓔꌨﾋ臫ꓕꌲ").intern())));
            hVar.e(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4341("自ꓞꌵﾜ臼ꓒꌶﾋ臧ꓔꌨ").intern())));
            hVar.c(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4341("臯\ua4cbꌶﾶ臊").intern())));
            hVar.f(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4341("臩ꓗꌩﾝ臯ꓗꌏﾻ").intern())));
            return hVar;
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.a(m4341("臁ꓕꌎﾞ臠ꓟꌪﾚ臇ꓕꌲﾚ臠\ua4cfꍫￒ").intern() + e2.getMessage());
            return null;
        }
    }
}

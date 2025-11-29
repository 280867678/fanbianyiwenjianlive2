package com.heytap.mcssdk.c;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.n.d;
import com.heytap.mcssdk.o.e;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class a extends c {
    /* renamed from: ًًٌٌٍٍََِِِِّّّْْْٕٕٕٟٖٔٔٝٝٝ٘ٔٔٗٓ٘ٙٞٓٓٞٝ  reason: not valid java name and contains not printable characters */
    private static int m4333(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1666989509;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٍَََُُِِِّْٜٕٕٖٟٟٖٛٙ٘ٔٚٓٚٚٔ٘ٔٙٙ٘٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m4334(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48170));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9442));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40162));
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
        if (4098 != i2) {
            return null;
        }
        d a2 = a(intent);
        com.heytap.mcssdk.a.a(context, (com.heytap.mcssdk.n.a) a2, m4334("뱚⒗鲑ﾗ뱵⒖鲐ﾞ뱄⒑鲏ﾖ뱞").intern());
        return a2;
    }

    @Override // com.heytap.mcssdk.c.c
    public final d a(Intent intent) {
        try {
            com.heytap.mcssdk.n.a aVar = new com.heytap.mcssdk.n.a();
            aVar.a(Integer.parseInt(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱇⒇鲑ﾌ뱋⒅鲇ﾶ뱮").intern()))));
            aVar.b(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱞⒃鲑ﾔ뱣⒦").intern())));
            aVar.a(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱋⒒鲒ﾯ뱋⒁鲉ﾞ뱍⒇").intern())));
            aVar.c(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱉⒍鲌ﾋ뱏⒌鲖").intern())));
            aVar.c(Integer.parseInt(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱈⒃鲎ﾞ뱄⒁鲇ﾫ뱃⒏鲇").intern()))));
            aVar.b(Long.parseLong(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱙⒖鲃ﾍ뱞⒦鲃ﾋ뱏").intern()))));
            aVar.a(Long.parseLong(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱏⒌鲆ﾻ뱋⒖鲇").intern()))));
            aVar.e(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱞⒋鲏ﾚ뱸⒃鲌ﾘ뱏⒑").intern())));
            aVar.f(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱞⒋鲖ﾓ뱏").intern())));
            aVar.d(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱘⒗鲎ﾚ").intern())));
            aVar.e(Integer.parseInt(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱌⒍鲐ﾜ뱏⒆鲦ﾚ뱆⒋鲔ﾚ뱘⒛").intern()))));
            aVar.d(Integer.parseInt(com.heytap.mcssdk.o.a.a(intent.getStringExtra(m4334("뱎⒋鲑ﾋ뱃⒌鲁ﾋ뱨⒛鲁ﾐ뱄⒖鲇ﾑ뱞").intern()))));
            e.a(m4334("뱥⒌鲪ﾞ뱄⒆鲎ﾚ뱣⒌鲖ﾚ뱄⒖鳏ﾒ뱏⒑鲑ﾞ뱍⒇鳘").intern() + aVar.toString());
            return aVar;
        } catch (Exception e2) {
            e.a(m4334("뱥⒌鲪ﾞ뱄⒆鲎ﾚ뱣⒌鲖ﾚ뱄⒖鳏ￒ").intern() + e2.getMessage());
            return null;
        }
    }
}

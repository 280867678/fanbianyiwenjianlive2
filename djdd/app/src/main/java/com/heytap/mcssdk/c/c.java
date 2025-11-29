package com.heytap.mcssdk.c;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.n.d;
import com.heytap.mcssdk.o.a;
import com.heytap.mcssdk.o.e;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class c implements d {
    public static List<d> a(Context context, Intent intent) {
        d a2;
        if (intent == null) {
            return null;
        }
        int i2 = d.MESSAGE_BASE;
        try {
            i2 = Integer.parseInt(a.a(intent.getStringExtra(m4337("凷じ\uf21fﾚ").intern())));
        } catch (Exception e2) {
            e.b(m4337("凎い\uf21cﾌ凢う\uf20aﾯ凢こ\uf21cﾚ凱「\uf242ﾘ処さ\uf222ﾚ凰げ\uf20eﾘ処っ\uf216ﾶ凭さ\uf20aﾑ凷「\uf242ﾺ击あ\uf20aﾏ凷え\uf200ﾑ冹").intern() + e2.getMessage());
        }
        e.a(m4337("凎い\uf21cﾌ凢う\uf20aﾯ凢こ\uf21cﾚ凱「\uf242ﾘ処さ\uf222ﾚ凰げ\uf20eﾘ処っ\uf216ﾶ凭さ\uf20aﾑ凷「\uf242ﾋ出け\uf20aￅ").intern() + i2);
        ArrayList arrayList = new ArrayList();
        for (d dVar : com.heytap.mcssdk.a.w().n()) {
            if (!(dVar == null || (a2 = dVar.a(context, i2, intent)) == null)) {
                arrayList.add(a2);
            }
        }
        return arrayList;
    }

    /* renamed from: ًًٍٍََُُِِِِّّّّْْٕٖٕٟٟٟٕٕٞٙٞ٘ٓٚٛٚٝٛٞٛٚٗ  reason: not valid java name and contains not printable characters */
    private static String m4337(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20867));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12321));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62063));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍٍٍََُُِّٖٜٖٕٟٜٕٖٟٕٓٔٗٚٔ٘٘ٙٗٚ٘٘ٝٛ٘  reason: not valid java name and contains not printable characters */
    private static int m4338(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 608541397;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public abstract d a(Intent intent);
}

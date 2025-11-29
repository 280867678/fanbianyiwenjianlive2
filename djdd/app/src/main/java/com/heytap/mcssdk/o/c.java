package com.heytap.mcssdk.o;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.a;
import com.heytap.mcssdk.n.b;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5363a = "type";

    /* renamed from: ًًٌٍَََُُُِّّْٜٕٖٕٖٟٙٗٓٛٛ٘ٙٛٔٔٚٗٛ٘٘ٝٗٝٔٗ  reason: not valid java name and contains not printable characters */
    private static String m4395(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8630));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37120));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59486));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍٍٍََُِِّّْْٜٕٖٟٖٜٖٕٛٓٝٝٝٙٓٝ٘ٗٔٞٚٞ٘ٙٓ٘  reason: not valid java name and contains not printable characters */
    private static int m4396(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-379071426);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(Context context, String str) {
        try {
            Intent intent = new Intent();
            intent.setAction(a.c(context));
            intent.setPackage(a.a(context));
            intent.putExtra(m4395("⇗酰\ue82eﾯ⇗酣\ue835ﾞ⇑酥").intern(), context.getPackageName());
            intent.putExtra(m4395("⇛酥\ue82dﾌ⇗酧\ue83bﾶ⇲").intern(), str);
            intent.putExtra(m4395("⇂酹\ue82eﾚ").intern(), b.COMMAND_SEND_INSTANT_ACK);
            context.startService(intent);
        } catch (Exception e2) {
            e.b(m4395("⇅酴\ue83fﾋ⇟酳\ue82aﾖ⇕配\ue83bﾌ⇅酡\ue839ﾚ↛鄭\ue81bﾇ⇕酥\ue82eﾋ⇟酯\ue830").intern() + e2.getMessage());
        }
    }
}

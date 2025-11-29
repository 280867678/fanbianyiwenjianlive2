package com.bytedance.sdk.openadsdk.core.h;

import android.content.Context;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;

/* compiled from: PlayableEvent.java */
/* loaded from: classes.dex */
public class b {
    public static void a(Context context, k kVar) {
        d.r(context, kVar, m1390("휦\ue5adꒃﾆ휷\ue5a3\ua48eﾚ휉\ue5b1꒐ﾚ휺\ue5aeꒃﾛ").intern(), m1390("휦\ue5b3ꒇﾓ휹\ue5a0ꒆﾠ휥\ue5b5ꒃﾍ휢").intern(), null);
    }

    /* renamed from: ًًًٍٍََُّّّّْْْٖٜٖٟٟٜٖٟٜٙٗ٘ٔٞٗٞٔٝٛٛٞٔٔٔٞ  reason: not valid java name and contains not printable characters */
    private static int m1389(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 731053358;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍََُُّّّّْٟٕٟٖٜٕٟٕٞٙ٘ٔٔٛٝٞٔٞ٘ٓٓٔٚٞٞ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m1390(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 55126));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58817));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42210));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(Context context, k kVar, long j2, long j3) {
        HashMap hashMap = new HashMap();
        hashMap.put(m1390("휺\ue5aeꒃﾛ휬\ue5a8꒒ﾠ휥\ue5b4ꒁﾜ휳\ue5b2꒑ﾠ휢\ue5a8\ua48fﾚ").intern(), Long.valueOf(j2));
        hashMap.put(m1390("휣\ue5af꒘ﾖ휦\ue59e꒑ﾊ휵\ue5a2ꒇﾌ휥\ue59e꒖ﾖ휻\ue5a4").intern(), Long.valueOf(j3));
        d.r(context, kVar, m1390("휦\ue5adꒃﾆ휷\ue5a3\ua48eﾚ휉\ue5b1꒐ﾚ휺\ue5aeꒃﾛ").intern(), m1390("휦\ue5b3ꒇﾓ휹\ue5a0ꒆﾠ휥\ue5b4ꒁﾜ휳\ue5b2꒑").intern(), hashMap);
    }

    public static void a(Context context, k kVar, int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(m1390("휳\ue5b3꒐ﾐ휤\ue59eꒁﾐ휲\ue5a4").intern(), Integer.valueOf(i2));
        hashMap.put(m1390("휳\ue5b3꒐ﾐ휤\ue59e꒐ﾚ휷\ue5b2\ua48dﾑ").intern(), str);
        d.r(context, kVar, m1390("휦\ue5adꒃﾆ휷\ue5a3\ua48eﾚ휉\ue5b1꒐ﾚ휺\ue5aeꒃﾛ").intern(), m1390("휦\ue5b3ꒇﾓ휹\ue5a0ꒆﾠ휰\ue5a0ꒋﾓ").intern(), hashMap);
    }
}

package com.bytedance.sdk.openadsdk.core.c;

import android.content.Context;
import com.bytedance.sdk.openadsdk.g.e;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.h;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FrequentCallEventHelper.java */
/* loaded from: classes.dex */
public class c {
    public static void a(Context context, String str, long j2) {
        new h(1, m1281("▿\ue3faⳉﾏ▤\ue3b4Ⲓ\uffd0▾\ue3a0Ⳏﾑ▤\ue3fdⳙﾔ◹\ue3edⳒﾒ◸\ue3efⳍﾖ◸\ue3efⳙ\uffd0▢\ue3e0Ⳕﾐ▹\ue3a1Ⳏﾛ▼\ue3a1Ⳏﾋ▶\ue3faⳎ\uffd0").intern(), a(str, j2), null).setRetryPolicy(e.b().a(10000)).build(e.a(context).d());
    }

    /* renamed from: ًٌٍٍُُُُِِّّْْْٖٕٕٖٖٖٕٜٞٗٙٞ٘ٔٓٛٙٚٝٞٞٚ٘ٝٗ  reason: not valid java name and contains not printable characters */
    private static String m1281(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9687));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58254));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11453));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍََِّّّْْٟٜٜٟٜٟٟٜٟٟٕٙٗٝٛٛٞٛٗٝٙٙٗٔٙٞٗ  reason: not valid java name and contains not printable characters */
    private static int m1282(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 192796726;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static JSONObject a(String str, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1281("▣\ue3f7ⳍﾚ").intern(), m1281("▸\ue3f8Ⳙﾍ█\ue3e8ⳏﾚ▦").intern());
            jSONObject.put(m1281("▥\ue3e7ⳉ").intern(), str);
            jSONObject.put(m1281("▶\ue3eaⳢﾌ△\ue3e5Ⳣﾉ▲\ue3fcⳎﾖ▸\ue3e0").intern(), m1281("◥\ue3a0Ⲋ\uffd1◢\ue3a0ⲉ").intern());
            jSONObject.put(m1281("▣\ue3e7Ⳑﾚ▤\ue3faⳜﾒ▧").intern(), j2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}

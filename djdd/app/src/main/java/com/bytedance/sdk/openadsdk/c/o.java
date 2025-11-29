package com.bytedance.sdk.openadsdk.c;

import com.bytedance.sdk.openadsdk.c.g;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.f.b.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: StatsEventThread.java */
/* loaded from: classes.dex */
public class o extends g<c.a> {
    private com.bytedance.sdk.openadsdk.core.o<a> l = n.f();

    public o(String str, String str2, e eVar, com.bytedance.sdk.openadsdk.core.o oVar, g.b bVar, g.a aVar) {
        super(str, str2, eVar, oVar, bVar, aVar);
    }

    /* renamed from: ٌٌٍٍٍٍَََُِِِّْْْٟٜٕٖٟٕٓٝٛٚٚٗٙٙٔٙٝٛٞٔٔٛٝ  reason: not valid java name and contains not printable characters */
    private static String m1133(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12449));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52512));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64632));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٍٍََِِِّٟٜٕٕٕٕٟٜٜٕٟٝٓٝ٘ٚ٘ٞٚٔٛٔ٘ٚ٘  reason: not valid java name and contains not printable characters */
    private static int m1134(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1696131943);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.c.g
    public h a(List<c.a> list) {
        if (this.l == null) {
            this.l = n.f();
        }
        if (list == null || list.size() == 0 || !j.a()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (c.a aVar : list) {
                jSONArray.put(aVar.f3071b);
            }
            jSONObject.put(m1133("ヒ쵔ﰙﾋヒ쵿ﰔﾖヒ쵔").intern(), jSONArray);
        } catch (Exception unused) {
        }
        return this.l.a(jSONObject);
    }
}

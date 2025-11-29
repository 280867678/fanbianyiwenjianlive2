package com.bytedance.sdk.openadsdk.f.a;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: DnsTimeLog.java */
/* loaded from: classes.dex */
public class a extends d<a> {

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f3049a = new JSONObject();

    /* renamed from: ًًًًٌٌٍٍََََُِِِّّّْٜٜٜٕٕٜٖٟٕٓٝٞٛٓٔٞٓٛ٘٘  reason: not valid java name and contains not printable characters */
    private static String m2055(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14619));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48387));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64150));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍٍٍَُُِِّّّْٟٖٖٕٜٙٓٛ٘ٓ٘ٝٗٛٞٔٗٔٙٚٔٓٓٙٚ  reason: not valid java name and contains not printable characters */
    private static int m2056(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1680342763;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public a a(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            try {
                this.f3049a.put(str, obj);
            } catch (Throwable unused) {
            }
        }
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.f.a.d, com.bytedance.sdk.openadsdk.f.a.b
    public JSONObject a() {
        JSONObject jSONObject;
        String intern = m2055("㥾뵵\ufaf3ﾑ㥯뵜\ufaf3ﾇ㥯뵱\ufaf7").intern();
        JSONObject a2 = super.a();
        try {
            String optString = a2.optString(intern, null);
            if (TextUtils.isEmpty(optString)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(optString);
            }
            jSONObject.put(m2055("㥿뵭\ufae5ﾠ㥲뵭\ufaf0ﾐ").intern(), this.f3049a);
            a2.put(intern, jSONObject.toString());
        } catch (Exception unused) {
        }
        return a2;
    }
}

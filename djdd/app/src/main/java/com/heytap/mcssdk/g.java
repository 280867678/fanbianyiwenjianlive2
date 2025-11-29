package com.heytap.mcssdk;

import android.content.Context;
import com.heytap.mcssdk.h.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
interface g {
    /* renamed from: ًًًًًٍٍَُُُُُِِِْْٖٖٕٜٜٕٖٜٓٓٚٗٛٛٗٔٔٓٓٓٞٗ  reason: not valid java name and contains not printable characters */
    private static int m4355(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1449950672;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍٍَُِِّّْْٖٟٖٕٖٕٖٚٙ٘ٚٛٚٞٛ٘ٝٝٙٝٝٞٙٝ  reason: not valid java name and contains not printable characters */
    private static String m4356(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57262));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13505));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18349));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Deprecated
    void a(int i2, JSONObject jSONObject);

    void a(Context context, String str, String str2, JSONObject jSONObject, c cVar);

    @Deprecated
    void a(String str, JSONObject jSONObject);

    void a(List<Integer> list, int i2, int i3, int i4, int i5, JSONObject jSONObject);

    void a(List<String> list, JSONObject jSONObject);

    void a(JSONObject jSONObject);

    void b(String str, JSONObject jSONObject);

    @Deprecated
    void b(List<String> list, JSONObject jSONObject);

    @Deprecated
    void b(JSONObject jSONObject);

    void c(List<String> list, JSONObject jSONObject);

    void c(JSONObject jSONObject);

    void d(List<String> list, JSONObject jSONObject);

    void d(JSONObject jSONObject);

    @Deprecated
    void e(List<String> list, JSONObject jSONObject);

    void e(JSONObject jSONObject);

    @Deprecated
    void f(List<String> list, JSONObject jSONObject);

    void f(JSONObject jSONObject);

    void g(JSONObject jSONObject);

    void h(JSONObject jSONObject);

    void i(JSONObject jSONObject);

    void j(JSONObject jSONObject);

    void k(JSONObject jSONObject);
}

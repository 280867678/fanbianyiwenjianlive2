package com.duoduo.data.model;

import com.duoduo.util.NetworkStateUtil;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.h.j;
import d.e.b.h.k;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MV.java */
/* loaded from: classes.dex */
public class m extends r {
    public String M;
    public String N;
    public String O;
    public int P;
    public int Q;

    public static List<m> a(String str, int i2) {
        JSONObject jSONObject;
        String intern = m2587("ඦ䜖냣ﾈඏ䜜냩ﾊ\u0dbe䜋").intern();
        String intern2 = m2587("\u0db2䜖냡ﾫම䜊냫ﾝ\u0dbe䜞냯ﾓ").intern();
        String intern3 = m2587("ඤ䜗냳ﾒ\u0db2䜑냧ﾖ\u0dbc").intern();
        String intern4 = m2587("ඤ䜖냲ﾓඵ").intern();
        String intern5 = m2587("ච䜓냧ﾆඏ䜓냯ﾑර").intern();
        String intern6 = m2587("ඦ䜖냢ﾚ\u0dbf䜌").intern();
        ArrayList arrayList = new ArrayList();
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (!jSONObject.has(intern6)) {
            return arrayList;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(intern6);
        if (jSONArray.length() < 1) {
            return arrayList;
        }
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
            m mVar = new m();
            mVar.Q = 2;
            mVar.M = jSONObject2.getString(m2587("\u0dbc䜖냨ﾔ").intern());
            if (jSONObject2.has(intern5)) {
                mVar.M = jSONObject2.getString(intern5);
            }
            if (jSONObject2.has(intern4)) {
                mVar.f3688b = jSONObject2.getString(intern4);
            }
            if (jSONObject2.has(intern3)) {
                mVar.N = jSONObject2.getString(intern3);
            }
            if (jSONObject2.has(intern2) && NetworkStateUtil.o()) {
                mVar.N = jSONObject2.getString(intern2);
            }
            if (jSONObject2.has(intern)) {
                mVar.f3697k = Integer.parseInt(jSONObject2.getString(intern));
            }
            mVar.J = jSONObject2.optInt(m2587("ඓ䜞냨ﾬම䜞냴ﾚ").intern());
            arrayList.add(mVar);
            if (arrayList.size() >= i2) {
                break;
            }
        }
        return arrayList;
    }

    public static List<m> c(JSONObject jSONObject) {
        try {
            List<m> a2 = j.a(jSONObject, m2587("ග䜖냵ﾋ").intern(), k.Network);
            if (a2 == null) {
                return null;
            }
            if (a2.size() > 0) {
                return a2;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: ًًًٌٌٍٍَُُْْٕٟٟٜٖٜٟٜٟٜٖٕٚٚٔٔٝٞٞٛٙ٘ٞٔٝٔٚٚ  reason: not valid java name and contains not printable characters */
    private static String m2587(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3536));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18303));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45190));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍٍُُُِِّّْْْْٕٕٟٜٜٛٝٝٗٙٗٞٛٔٞٚٛٚ  reason: not valid java name and contains not printable characters */
    private static int m2588(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-210226330);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.data.model.r
    public String f() {
        if (this.f3697k < 10000) {
            return "" + this.f3697k;
        }
        return (this.f3697k / 10000) + m2587("䏗").intern();
    }
}

package com.bytedance.sdk.openadsdk.core.i;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DnsInfo.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    String f2239a;

    /* renamed from: b  reason: collision with root package name */
    HashMap<String, d> f2240b = new HashMap<>();

    private c() {
    }

    public static c a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            c cVar = new c();
            cVar.a(jSONObject.optString(m1405("⫟蕉炓").intern()));
            JSONArray optJSONArray = jSONObject.optJSONArray(m1405("⫘蕎炐").intern());
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    d a2 = d.a(optJSONArray.getJSONObject(i2));
                    cVar.b().put(a2.a(), a2);
                }
            } else {
                d a3 = d.a(jSONObject);
                cVar.b().put(a3.a(), a3);
            }
            return cVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ًًٌٌٌٌٌٍٍََََّّّْٜٜٖٖٜٟٕٟٜٚٔٓٔٝٔٞٞ٘ٚٛٙٞٗ  reason: not valid java name and contains not printable characters */
    private static String m1405(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10940));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34080));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28899));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍٍٍَُّّْٕٟٜٖٜٜٜٟٟٕٚٝٞٓٙٝٞٓٛ٘ٚٝ٘ٙٔ  reason: not valid java name and contains not printable characters */
    private static int m1406(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1617512706;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public HashMap<String, d> b() {
        return this.f2240b;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1405("⫟蕉炓").intern(), a());
            JSONArray jSONArray = new JSONArray();
            if (b() != null) {
                for (Map.Entry<String, d> entry : b().entrySet()) {
                    jSONArray.put(entry.getValue().h());
                }
            }
            jSONObject.put(m1405("⫘蕎炐").intern(), jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String a() {
        return this.f2239a;
    }

    public void a(String str) {
        this.f2239a = str;
    }
}

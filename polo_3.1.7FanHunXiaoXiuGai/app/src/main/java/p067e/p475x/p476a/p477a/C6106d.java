package p067e.p475x.p476a.p477a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: e.x.a.a.d */
/* loaded from: classes2.dex */
public class C6106d {
    /* renamed from: a */
    public static String m824a(JSONObject jSONObject, String str, String str2) {
        return (jSONObject != null && !jSONObject.isNull(str)) ? jSONObject.getString(str) : str2;
    }

    /* renamed from: b */
    public static List<String> m823b(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || jSONObject.isNull(str)) {
            return arrayList;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(String.valueOf(jSONArray.get(i)));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static int m825a(JSONObject jSONObject, String str, int i) {
        return (jSONObject != null && !jSONObject.isNull(str)) ? jSONObject.getInt(str) : i;
    }

    /* renamed from: a */
    public static JSONObject m826a(JSONObject jSONObject, String str) {
        if (jSONObject != null && !jSONObject.isNull(str)) {
            return jSONObject.getJSONObject(str);
        }
        return null;
    }
}

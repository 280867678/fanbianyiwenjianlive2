package e.x.a.a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class d {
    public static String a(JSONObject jSONObject, String str, String str2) {
        return (jSONObject != null && !jSONObject.isNull(str)) ? jSONObject.getString(str) : str2;
    }

    public static List<String> b(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || jSONObject.isNull(str)) {
            return arrayList;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            arrayList.add(String.valueOf(jSONArray.get(i2)));
        }
        return arrayList;
    }

    public static int a(JSONObject jSONObject, String str, int i2) {
        return (jSONObject != null && !jSONObject.isNull(str)) ? jSONObject.getInt(str) : i2;
    }

    public static JSONObject a(JSONObject jSONObject, String str) {
        if (jSONObject != null && !jSONObject.isNull(str)) {
            return jSONObject.getJSONObject(str);
        }
        return null;
    }
}

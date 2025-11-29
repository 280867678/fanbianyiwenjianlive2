package d.e.b.h;

import com.duoduo.util.t0.c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsonListParser.java */
/* loaded from: classes.dex */
public class j {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T, V extends i<T>> List<T> a(JSONObject jSONObject, String str, V v, c<T> cVar) {
        JSONArray jSONArray;
        ArrayList arrayList = new ArrayList();
        try {
            jSONArray = jSONObject.getJSONArray(str);
        } catch (JSONException unused) {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                Object parse = v.parse(jSONArray.getJSONObject(i2));
                if (parse != null && (cVar == 0 || cVar.a(parse))) {
                    arrayList.add(parse);
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }

    public static <T, V extends i<T>> List<T> a(JSONObject jSONObject, String str, V v) {
        return a(jSONObject, str, v, null);
    }

    public static <T, V extends i<T>> JSONObject a(List<T> list, V v) {
        JSONArray jSONArray = new JSONArray();
        for (T t : list) {
            JSONObject a2 = v.a(t);
            if (a2 != null) {
                jSONArray.put(a2);
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("List", jSONArray);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}

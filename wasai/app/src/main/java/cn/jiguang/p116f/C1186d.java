package cn.jiguang.p116f;

import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.f.d */
/* loaded from: classes.dex */
public class C1186d {
    /* renamed from: a */
    public static String m19444a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "null";
        }
        try {
            return jSONObject.toString(2);
        } catch (JSONException unused) {
            return jSONObject.toString();
        }
    }

    /* renamed from: a */
    public static JSONObject m19443a(JSONObject jSONObject, Set<String> set) {
        JSONObject jSONObject2 = new JSONObject();
        if (set != null && !set.isEmpty()) {
            for (String str : set) {
                try {
                    jSONObject2.put(str, jSONObject.opt(str));
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject2;
    }

    /* renamed from: a */
    public static void m19442a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject2.length() != 0 && jSONObject != null) {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    jSONObject.put(next, jSONObject2.get(next));
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* renamed from: b */
    public static int m19441b(JSONObject jSONObject) {
        if (!(jSONObject == null || jSONObject.length() == 0)) {
            try {
                return C1189g.m19409j(jSONObject.toString()).length;
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* renamed from: c */
    public static boolean m19440c(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }
}

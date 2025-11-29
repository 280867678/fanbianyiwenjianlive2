package d.e.d;

import com.duoduo.data.model.q;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import d.e.b.e.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TabItem.java */
/* loaded from: classes.dex */
public class n0 implements Serializable {
    public static final String KEY_CHANNEL_STATE = "CHANNEL_STATE_V3";

    /* renamed from: d  reason: collision with root package name */
    private static final long f8968d = 1;

    /* renamed from: a  reason: collision with root package name */
    public String f8969a;

    /* renamed from: b  reason: collision with root package name */
    public q f8970b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f8971c;

    public n0(String str, q qVar) {
        this.f8969a = str;
        this.f8970b = qVar;
    }

    public static List<n0> a(String str) {
        if (k0.e(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                boolean optBoolean = jSONObject.optBoolean("Selected");
                JSONObject optJSONObject = jSONObject.optJSONObject("Parameter");
                String optString = jSONObject.optString(c.NAME);
                arrayList.add(new n0(optBoolean, optString, new q(q.b.valueOf(optJSONObject.optString("FragType")), q.c.valueOf(optJSONObject.optString("Type")), q.c.valueOf(optJSONObject.optString("SubType")), optJSONObject.optInt("ID"), optString)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.f8969a.equals(((n0) obj).f8969a);
    }

    public n0(boolean z, String str, q qVar) {
        this.f8971c = z;
        this.f8969a = str;
        this.f8970b = qVar;
    }

    public static void a(boolean z, List<n0> list) {
        boolean z2;
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < list.size(); i2++) {
                n0 n0Var = list.get(i2);
                q qVar = n0Var.f8970b;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("FragType", qVar.f3677a.toString());
                jSONObject2.put("Type", qVar.f3678b.toString());
                jSONObject2.put("SubType", qVar.f3679c.toString());
                jSONObject2.put("ID", qVar.f3681e);
                jSONObject.put(c.NAME, n0Var.f8969a);
                if (!z && !n0Var.f8971c) {
                    z2 = false;
                    jSONObject.put("Selected", z2);
                    jSONObject.put("Parameter", jSONObject2);
                    jSONArray.put(jSONObject);
                }
                z2 = true;
                jSONObject.put("Selected", z2);
                jSONObject.put("Parameter", jSONObject2);
                jSONArray.put(jSONObject);
            }
            f0.b(KEY_CHANNEL_STATE, jSONArray.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

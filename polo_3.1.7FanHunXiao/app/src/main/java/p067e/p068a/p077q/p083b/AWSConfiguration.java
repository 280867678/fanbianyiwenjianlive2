package p067e.p068a.p077q.p083b;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: e.a.q.b.a */
/* loaded from: classes.dex */
public class AWSConfiguration {

    /* renamed from: a */
    public JSONObject f11876a;

    /* renamed from: b */
    public String f11877b;

    public AWSConfiguration(JSONObject jSONObject) {
        this(jSONObject, "Default");
    }

    /* renamed from: a */
    public JSONObject m10763a(String str) {
        try {
            JSONObject jSONObject = this.f11876a.getJSONObject(str);
            if (jSONObject.has(this.f11877b)) {
                jSONObject = jSONObject.getJSONObject(this.f11877b);
            }
            return new JSONObject(jSONObject.toString());
        } catch (JSONException unused) {
            return null;
        }
    }

    public String toString() {
        return this.f11876a.toString();
    }

    public AWSConfiguration(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            this.f11877b = str;
            this.f11876a = jSONObject;
            return;
        }
        throw new IllegalArgumentException("JSONObject cannot be null.");
    }

    /* renamed from: a */
    public String m10764a() {
        try {
            return this.f11876a.getString("UserAgent");
        } catch (JSONException unused) {
            return "";
        }
    }
}

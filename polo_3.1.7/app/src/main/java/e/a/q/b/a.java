package e.a.q.b;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AWSConfiguration.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f7656a;

    /* renamed from: b  reason: collision with root package name */
    public String f7657b;

    public a(JSONObject jSONObject) {
        this(jSONObject, "Default");
    }

    public JSONObject a(String str) {
        try {
            JSONObject jSONObject = this.f7656a.getJSONObject(str);
            if (jSONObject.has(this.f7657b)) {
                jSONObject = jSONObject.getJSONObject(this.f7657b);
            }
            return new JSONObject(jSONObject.toString());
        } catch (JSONException unused) {
            return null;
        }
    }

    public String toString() {
        return this.f7656a.toString();
    }

    public a(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            this.f7657b = str;
            this.f7656a = jSONObject;
            return;
        }
        throw new IllegalArgumentException("JSONObject cannot be null.");
    }

    public String a() {
        try {
            return this.f7656a.getString("UserAgent");
        } catch (JSONException unused) {
            return "";
        }
    }
}

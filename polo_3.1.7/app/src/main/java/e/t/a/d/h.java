package e.t.a.d;

import java.util.LinkedHashMap;
import org.json.JSONObject;

/* compiled from: PropertyBuilder.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap<String, Object> f11755a = new LinkedHashMap<>();

    public static h b() {
        return new h();
    }

    public h a(String str, Object obj) {
        this.f11755a.put(str, obj);
        return this;
    }

    public JSONObject a() {
        this.f11755a.remove(null);
        if (this.f11755a.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : this.f11755a.keySet()) {
            try {
                jSONObject.put(str, this.f11755a.get(str));
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }
}

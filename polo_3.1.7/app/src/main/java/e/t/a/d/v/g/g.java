package e.t.a.d.v.g;

import android.content.SharedPreferences;
import e.t.a.d.v.g.d;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PersistentSuperProperties.java */
/* loaded from: classes2.dex */
public class g extends d<JSONObject> {

    /* compiled from: PersistentSuperProperties.java */
    /* loaded from: classes2.dex */
    public class a implements d.a<JSONObject> {
        public String a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = create();
            }
            return jSONObject.toString();
        }

        @Override // e.t.a.d.v.g.d.a
        public JSONObject create() {
            return new JSONObject();
        }

        @Override // e.t.a.d.v.g.d.a
        public JSONObject load(String str) {
            try {
                return new JSONObject(str);
            } catch (JSONException unused) {
                return new JSONObject();
            }
        }
    }

    public g(Future<SharedPreferences> future) {
        super(future, "super_properties", new a());
    }
}

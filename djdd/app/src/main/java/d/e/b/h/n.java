package d.e.b.h;

import com.duoduo.data.model.s;
import d.e.b.e.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SongMenuParser.java */
/* loaded from: classes.dex */
public class n implements i<s> {

    /* renamed from: a  reason: collision with root package name */
    private static n f8086a = new n();

    private n() {
    }

    public JSONObject a(s sVar) {
        return null;
    }

    public static n a() {
        return f8086a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public s parse(JSONObject jSONObject) throws JSONException {
        s sVar = new s();
        sVar.f3704g = jSONObject.optString("Desc");
        sVar.f3700c = jSONObject.optString("Cover");
        sVar.f3701d = jSONObject.optString(c.NAME);
        sVar.f3703f = jSONObject.optString("UserIcon");
        sVar.f3702e = jSONObject.optString("User");
        sVar.f3705h = jSONObject.optInt("UserId");
        sVar.f3707j = jSONObject.optInt("Id");
        sVar.f3706i = jSONObject.optInt("Count");
        return sVar;
    }
}

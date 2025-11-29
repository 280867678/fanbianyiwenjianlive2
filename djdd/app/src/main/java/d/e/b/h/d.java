package d.e.b.h;

import com.duoduo.data.model.e;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ChatParser.java */
/* loaded from: classes.dex */
public class d implements i<e> {

    /* renamed from: a  reason: collision with root package name */
    private static d f8079a = new d();

    private d() {
    }

    public JSONObject a(e eVar) {
        return null;
    }

    public static d a() {
        return f8079a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public e parse(JSONObject jSONObject) throws JSONException {
        e eVar = new e();
        eVar.f3612a = jSONObject.getInt("Uid");
        eVar.f3613b = jSONObject.getString("Time");
        eVar.f3614c = jSONObject.getString("Msg");
        return eVar;
    }
}

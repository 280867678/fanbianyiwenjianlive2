package d.e.b.h;

import com.duoduo.data.model.d;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ChannelParser.java */
/* loaded from: classes.dex */
public class c implements i<d> {

    /* renamed from: a  reason: collision with root package name */
    private static c f8078a = new c();

    private c() {
    }

    public JSONObject a(d dVar) {
        return null;
    }

    public static c a() {
        return f8078a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public d parse(JSONObject jSONObject) throws JSONException {
        d dVar = new d();
        dVar.f3607a = jSONObject.getInt("Id");
        dVar.f3608b = jSONObject.getString(d.e.b.e.c.NAME);
        dVar.f3609c = jSONObject.getString("Cover");
        dVar.f3611e = jSONObject.getString("MiniName");
        return dVar;
    }
}

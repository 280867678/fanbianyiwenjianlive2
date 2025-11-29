package d.e.b.h;

import com.duoduo.data.model.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CategoryParser.java */
/* loaded from: classes.dex */
public class b implements i<c> {

    /* renamed from: a  reason: collision with root package name */
    private static b f8077a = new b();

    private b() {
    }

    public JSONObject a(c cVar) {
        return null;
    }

    public static b a() {
        return f8077a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public c parse(JSONObject jSONObject) throws JSONException {
        c cVar = new c();
        cVar.f3605a = jSONObject.getInt("Id");
        cVar.f3606b = jSONObject.getString(d.e.b.e.c.NAME);
        return cVar;
    }
}

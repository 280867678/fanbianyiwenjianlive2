package d.e.b.h;

import com.duoduo.data.model.g;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CoverParser.java */
/* loaded from: classes.dex */
public class f implements i<g> {

    /* renamed from: a  reason: collision with root package name */
    private static f f8081a = new f();

    private f() {
    }

    public JSONObject a(g gVar) {
        return null;
    }

    public static f a() {
        return f8081a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public g parse(JSONObject jSONObject) throws JSONException {
        g gVar = new g();
        gVar.f3627a = jSONObject.getInt("Id");
        gVar.f3628b = jSONObject.getInt("MaxSize");
        return gVar;
    }
}

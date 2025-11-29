package d.e.b.h;

import com.duoduo.data.model.p;
import d.e.b.e.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RankParser.java */
/* loaded from: classes.dex */
public class m implements i<p> {

    /* renamed from: a  reason: collision with root package name */
    private static m f8085a = new m();

    private m() {
    }

    public JSONObject a(p pVar) {
        return null;
    }

    public static m a() {
        return f8085a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public p parse(JSONObject jSONObject) throws JSONException {
        p pVar = new p();
        pVar.f3667a = jSONObject.getInt("Id");
        pVar.f3668b = jSONObject.getString(c.NAME);
        pVar.f3669c = jSONObject.getString("Cover");
        if (jSONObject.has("Update")) {
            pVar.f3671e = jSONObject.getString("Update");
        }
        if (jSONObject.has("UpdateTime")) {
            pVar.f3671e = jSONObject.getString("UpdateTime");
        }
        if (jSONObject.has("Info")) {
            pVar.f3673g = jSONObject.getString("Info");
        }
        if (jSONObject.has("PlCntAll")) {
            pVar.f3674h = jSONObject.getInt("PlCntAll");
        }
        if (jSONObject.has("BigCover") && !"null".equals(jSONObject.getString("BigCover"))) {
            pVar.f3670d = jSONObject.getString("BigCover");
        }
        pVar.f3672f = j.a(jSONObject, "Songs", o.Network);
        return pVar;
    }
}

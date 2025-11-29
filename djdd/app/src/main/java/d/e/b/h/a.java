package d.e.b.h;

import d.e.b.e.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AlbumParser.java */
/* loaded from: classes.dex */
public class a implements i<com.duoduo.data.model.a> {

    /* renamed from: a  reason: collision with root package name */
    private static a f8076a = new a();

    private a() {
    }

    public JSONObject a(com.duoduo.data.model.a aVar) {
        return null;
    }

    public static a a() {
        return f8076a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public com.duoduo.data.model.a parse(JSONObject jSONObject) throws JSONException {
        com.duoduo.data.model.a aVar = new com.duoduo.data.model.a();
        aVar.f3588a = jSONObject.optInt("Id");
        aVar.f3589b = jSONObject.optString(c.NAME);
        aVar.f3591d = jSONObject.optString("Cover");
        aVar.f3594g = jSONObject.optString("Update");
        aVar.f3596i = jSONObject.optString("Summary");
        aVar.f3597j = jSONObject.optInt("PlCntAll");
        aVar.f3592e = jSONObject.optInt("Status");
        aVar.f3598k = jSONObject.optInt("Price");
        aVar.l = jSONObject.optInt("VipPrice");
        aVar.f3593f = jSONObject.optString("BigCover");
        aVar.f3590c = jSONObject.optString("Artist");
        aVar.f3595h = j.a(jSONObject, "Songs", o.Network);
        return aVar;
    }
}

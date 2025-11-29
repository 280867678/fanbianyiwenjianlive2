package d.e.b.h;

import com.duoduo.data.model.u;
import d.e.b.e.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: USBGoodsParser.java */
/* loaded from: classes.dex */
public class p implements i<u> {

    /* renamed from: a  reason: collision with root package name */
    private static p f8088a = new p();

    private p() {
    }

    public JSONObject a(u uVar) {
        return null;
    }

    public static p a() {
        return f8088a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public u parse(JSONObject jSONObject) throws JSONException {
        u uVar = new u();
        uVar.f3714d = jSONObject.optString("Cover");
        uVar.f3711a = jSONObject.optInt("Id");
        uVar.f3715e = jSONObject.optString(c.NAME);
        uVar.f3716f = jSONObject.optDouble("Price");
        uVar.f3712b = jSONObject.optString("ProductId");
        uVar.f3713c = jSONObject.optString("Url");
        return uVar;
    }
}

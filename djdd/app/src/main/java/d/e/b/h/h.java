package d.e.b.h;

import com.duoduo.data.model.i;
import com.duoduo.util.s;
import d.e.b.e.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GoodsParser.java */
/* loaded from: classes.dex */
public class h implements i<i> {

    /* renamed from: a  reason: collision with root package name */
    private static h f8082a = new h();

    private h() {
    }

    public JSONObject a(i iVar) {
        return null;
    }

    public static h a() {
        return f8082a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public i parse(JSONObject jSONObject) throws JSONException {
        i iVar = new i();
        iVar.f3642a = s.a(jSONObject, "Id", 0);
        iVar.f3643b = s.g(jSONObject, c.NAME);
        iVar.f3645d = s.a(jSONObject, "Price", 0);
        iVar.f3644c = s.a(jSONObject, "OPrice", 0);
        iVar.f3648g = s.a(jSONObject, "Inventory", 0);
        iVar.f3647f = s.a(jSONObject, "Duration", 0);
        iVar.f3646e = s.a(jSONObject, "CoinCnt", 0);
        iVar.f3649h = s.a(jSONObject, "Vip", 0);
        iVar.f3650i = s.g(jSONObject, "Desc");
        iVar.f3651j = s.g(jSONObject, "Title");
        iVar.f3652k = s.g(jSONObject, "Type");
        iVar.l = s.g(jSONObject, "Cover");
        iVar.m = s.g(jSONObject, "Info");
        iVar.n = s.a(jSONObject, "Cnt", 0);
        return iVar;
    }
}

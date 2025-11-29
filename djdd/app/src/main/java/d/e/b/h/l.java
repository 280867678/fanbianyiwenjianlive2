package d.e.b.h;

import com.duoduo.data.model.n;
import com.duoduo.util.s;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MessageParser.java */
/* loaded from: classes.dex */
public class l implements i<n> {

    /* renamed from: a  reason: collision with root package name */
    private static l f8084a = new l();

    private l() {
    }

    public JSONObject a(n nVar) {
        return null;
    }

    public static l a() {
        return f8084a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public n parse(JSONObject jSONObject) throws JSONException {
        n nVar = new n();
        nVar.f3656a = jSONObject.getInt("Id");
        nVar.f3659d = jSONObject.getInt("Type");
        nVar.f3657b = jSONObject.getString("Msg");
        nVar.f3658c = jSONObject.getString("Time");
        nVar.f3660e = s.a(jSONObject, "TUid", 0);
        nVar.f3661f = s.a(jSONObject, "TUser", (String) null);
        nVar.f3662g = s.a(jSONObject, "TUserIcon", (String) null);
        nVar.f3663h = s.a(jSONObject, "FUid", 0);
        nVar.f3664i = s.a(jSONObject, "FUser", (String) null);
        nVar.f3665j = s.a(jSONObject, "FUserIcon", (String) null);
        nVar.l = s.a(jSONObject, "OType", 0);
        nVar.m = s.a(jSONObject, "OId", 0);
        nVar.n = s.a(jSONObject, "OName", (String) null);
        return nVar;
    }
}

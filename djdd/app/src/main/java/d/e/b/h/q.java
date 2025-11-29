package d.e.b.h;

import com.duoduo.data.model.v;
import com.duoduo.util.s;
import d.e.b.e.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UserParser.java */
/* loaded from: classes.dex */
public class q implements i<v> {

    /* renamed from: a  reason: collision with root package name */
    private static q f8089a = new q();

    private q() {
    }

    public JSONObject a(v vVar) {
        return null;
    }

    public static q a() {
        return f8089a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public v parse(JSONObject jSONObject) throws JSONException {
        v vVar = new v();
        vVar.f3717a = s.a(jSONObject, "Id", 0);
        vVar.f3718b = s.a(jSONObject, "OpenId", "");
        vVar.f3721e = s.a(jSONObject, "Honor", 0);
        vVar.f3720d = s.a(jSONObject, c.NAME, (String) null);
        vVar.f3722f = s.a(jSONObject, "Gender", 1);
        vVar.f3723g = s.a(jSONObject, "IconUrl", (String) null);
        vVar.f3719c = s.a(jSONObject, "Session", (String) null);
        vVar.f3724h = s.a(jSONObject, "Platform", (String) null);
        vVar.f3725i = s.a(jSONObject, "Priority", 0);
        vVar.f3726j = s.a(jSONObject, "UploadLeft", 0);
        vVar.f3727k = s.a(jSONObject, "UploadLeftV", 0);
        vVar.m = s.a(jSONObject, "FansCnt", 0);
        vVar.n = s.a(jSONObject, "FollowerCnt", 0);
        vVar.o = s.a(jSONObject, "CmtCnt", 0);
        vVar.p = s.a(jSONObject, "SongCnt", 0);
        vVar.q = s.a(jSONObject, "Birthday", (String) null);
        vVar.r = s.a(jSONObject, "Intro", (String) null);
        vVar.t = s.a(jSONObject, "IsFollow", -1);
        vVar.v = s.a(jSONObject, "Vip", 0);
        vVar.w = s.a(jSONObject, "VipTime", "");
        vVar.y = s.a(jSONObject, "Flower", 0);
        vVar.x = s.a(jSONObject, "Coin", 0);
        vVar.B = s.a(jSONObject, "RFlower", 0);
        vVar.z = s.a(jSONObject, "RCoin", 0);
        vVar.A = s.a(jSONObject, "WrCoin", 0);
        vVar.D = s.g(jSONObject, "RegTime");
        vVar.E = s.a(jSONObject, "SuperUser", 0);
        vVar.F = s.a(jSONObject, "Phone", (String) null);
        vVar.I = s.a(jSONObject, "PhoneVerify", 0);
        vVar.u = s.a(jSONObject, "MaxUploadSize", 0);
        return vVar;
    }
}

package d.e.b.h;

import com.duoduo.data.model.f;
import com.duoduo.util.s;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CommentParser.java */
/* loaded from: classes.dex */
public class e implements i<f> {

    /* renamed from: a  reason: collision with root package name */
    private static e f8080a = new e();

    private e() {
    }

    public JSONObject a(f fVar) {
        return null;
    }

    public static e a() {
        return f8080a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public f parse(JSONObject jSONObject) throws JSONException {
        f fVar = new f();
        fVar.f3616a = jSONObject.getInt("Id");
        fVar.f3619d = jSONObject.getInt("SongId");
        fVar.f3620e = jSONObject.getInt("Zan");
        fVar.f3617b = jSONObject.getString("Content");
        fVar.f3618c = jSONObject.getString("Time");
        fVar.f3623h = jSONObject.getInt("UserId");
        fVar.f3625j = jSONObject.getString("User");
        fVar.l = jSONObject.optString("Area");
        fVar.f3624i = jSONObject.optInt("Vip");
        fVar.f3626k = s.a(jSONObject, "UserIcon", (String) null);
        fVar.f3622g = s.a(jSONObject, "Type", 0);
        fVar.f3621f = s.a(jSONObject, "ST", 0);
        fVar.n = s.a(jSONObject, "Top", 0);
        if (jSONObject.has("Reply")) {
            f fVar2 = new f();
            JSONObject jSONObject2 = jSONObject.getJSONObject("Reply");
            fVar2.f3616a = jSONObject2.getInt("Id");
            fVar2.f3617b = jSONObject2.getString("Content");
            fVar2.f3623h = jSONObject2.getInt("UserId");
            fVar2.f3625j = jSONObject2.getString("User");
            fVar.m = fVar2;
        }
        return fVar;
    }
}

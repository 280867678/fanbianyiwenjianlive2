package d.e.b.h;

import com.duoduo.data.model.r;
import com.duoduo.util.k0;
import d.e.b.e.c;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* compiled from: SongParser.java */
/* loaded from: classes.dex */
public abstract class o extends Enum<o> implements i<r> {
    public static final o Network = new a("Network", 0);
    public static final o Local = new o("Local", 1) { // from class: d.e.b.h.o.b
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.o
        public JSONObject a(r rVar) {
            HashMap hashMap = new HashMap();
            hashMap.put("rid", String.valueOf(rVar.f3687a));
            hashMap.put("name", rVar.f3688b);
            hashMap.put("duration", String.valueOf(rVar.f3695i));
            hashMap.put("filepath", rVar.F);
            return new JSONObject(hashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.o, d.e.b.h.i
        public r parse(JSONObject jSONObject) throws JSONException {
            r rVar = new r();
            rVar.f3688b = jSONObject.getString("name");
            String string = jSONObject.getString("duration");
            if (!k0.e(string)) {
                rVar.f3695i = Integer.parseInt(string);
            }
            rVar.f3687a = jSONObject.getInt("rid");
            rVar.F = jSONObject.getString("filepath");
            return rVar;
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ o[] f8087a = {Network, Local};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: SongParser.java */
    /* loaded from: classes.dex */
    static class a extends o {
        a(String str, int i2) {
            super(str, i2, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.o
        public JSONObject a(r rVar) {
            return null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.o, d.e.b.h.i
        public r parse(JSONObject jSONObject) throws JSONException {
            r rVar = new r();
            rVar.f3687a = jSONObject.getInt("Id");
            rVar.f3688b = jSONObject.getString(c.NAME).trim();
            if (jSONObject.has("Artist")) {
                rVar.f3689c = jSONObject.getString("Artist");
            }
            if (jSONObject.has("UserId")) {
                rVar.f3690d = jSONObject.getInt("UserId");
            }
            if (jSONObject.has("User")) {
                rVar.f3691e = jSONObject.getString("User");
            }
            if (jSONObject.has("UserIcon")) {
                rVar.f3692f = jSONObject.getString("UserIcon");
            }
            rVar.f3695i = jSONObject.getInt("Duration");
            if (jSONObject.has("Bitrate")) {
                rVar.p = jSONObject.getInt("Bitrate");
            }
            int i2 = rVar.p;
            if (i2 == 0) {
                i2 = 64;
            }
            rVar.p = i2;
            if (jSONObject.has("PlCntAll")) {
                rVar.f3697k = jSONObject.getInt("PlCntAll");
            }
            if (jSONObject.has("DlCntAll")) {
                rVar.l = jSONObject.getInt("DlCntAll");
            }
            if (jSONObject.has("FavCntAll")) {
                rVar.m = jSONObject.getInt("FavCntAll");
            }
            if (jSONObject.has("CmtCntAll")) {
                rVar.n = jSONObject.getInt("CmtCntAll");
            }
            if (jSONObject.has("FxCntAll")) {
                rVar.o = jSONObject.getInt("FxCntAll");
            }
            if (jSONObject.has("New")) {
                rVar.y = jSONObject.getInt("New");
            }
            if (jSONObject.has("Size")) {
                rVar.f3696j = jSONObject.getInt("Size");
            }
            if (jSONObject.has("Path")) {
                String string = jSONObject.getString("Path");
                if (d.e.b.a.IsEncrypt) {
                    rVar.q = com.duoduo.util.s0.c.e(string);
                } else {
                    rVar.q = string;
                }
                if (rVar.q == null) {
                    com.duoduo.util.v0.a.a("SongParser", rVar.f3688b);
                }
            }
            if (jSONObject.has("Cover")) {
                rVar.r = jSONObject.getString("Cover");
            }
            if (jSONObject.has("ChId")) {
                rVar.f3693g = jSONObject.getInt("ChId");
            }
            if (jSONObject.has("ChName")) {
                rVar.f3694h = jSONObject.getString("ChName");
            }
            if (jSONObject.has("Desc")) {
                rVar.s = jSONObject.getString("Desc");
            }
            if (jSONObject.has("Formats")) {
                rVar.x = com.duoduo.data.model.b.a(jSONObject.getJSONArray("Formats"));
            } else {
                rVar.a();
            }
            rVar.t = jSONObject.optInt("CRType");
            rVar.u = jSONObject.optInt("Lyric", -2);
            rVar.v = jSONObject.optInt("MaxQ");
            rVar.G = jSONObject.optString("Cid");
            rVar.w = jSONObject.optInt("FansCnt");
            rVar.J = jSONObject.optInt("CanShare");
            return rVar;
        }
    }

    private o(String str, int i2) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f8087a.clone();
    }

    public abstract JSONObject a(r rVar);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public abstract r parse(JSONObject jSONObject) throws JSONException;

    /* synthetic */ o(String str, int i2, a aVar) {
        this(str, i2);
    }
}

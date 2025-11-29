package d.e.b.h;

import com.duoduo.data.model.m;
import com.duoduo.util.k0;
import d.e.b.e.c;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* compiled from: MVParser.java */
/* loaded from: classes.dex */
public abstract class k extends Enum<k> implements i<m> {
    public static final k Network = new a("Network", 0);
    public static final k Local = new k("Local", 1) { // from class: d.e.b.h.k.b
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.k
        public JSONObject a(m mVar) {
            HashMap hashMap = new HashMap();
            hashMap.put("rid", String.valueOf(mVar.f3687a));
            hashMap.put("name", mVar.f3688b);
            hashMap.put("duration", String.valueOf(mVar.f3695i));
            hashMap.put("filepath", mVar.F);
            return new JSONObject(hashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.k, d.e.b.h.i
        public m parse(JSONObject jSONObject) throws JSONException {
            m mVar = new m();
            mVar.f3688b = jSONObject.getString("name");
            String string = jSONObject.getString("duration");
            if (!k0.e(string)) {
                mVar.f3695i = Integer.parseInt(string);
            }
            mVar.f3687a = jSONObject.getInt("rid");
            mVar.F = jSONObject.getString("filepath");
            return mVar;
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ k[] f8083a = {Network, Local};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: MVParser.java */
    /* loaded from: classes.dex */
    static class a extends k {
        a(String str, int i2) {
            super(str, i2, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.k
        public JSONObject a(m mVar) {
            return null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.k, d.e.b.h.i
        public m parse(JSONObject jSONObject) throws JSONException {
            m mVar = new m();
            mVar.f3687a = jSONObject.getInt("Id");
            mVar.f3688b = jSONObject.getString(c.NAME).trim();
            mVar.f3695i = jSONObject.getInt("Duration");
            if (jSONObject.has("PlCntAll")) {
                mVar.f3697k = jSONObject.getInt("PlCntAll");
            }
            if (jSONObject.has("New")) {
                mVar.y = jSONObject.getInt("New");
            }
            if (jSONObject.has("Src")) {
                mVar.Q = jSONObject.getInt("Src");
            }
            if (jSONObject.has("BigCover") && !"null".equals(jSONObject.getString("BigCover"))) {
                mVar.O = jSONObject.getString("BigCover");
            }
            mVar.N = jSONObject.getString("Cover");
            mVar.M = jSONObject.getString("MVUrl");
            if (jSONObject.has("CanDownload")) {
                mVar.P = jSONObject.getInt("CanDownload");
            } else {
                mVar.P = 1;
            }
            return mVar;
        }
    }

    private k(String str, int i2) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f8083a.clone();
    }

    public abstract JSONObject a(m mVar);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public abstract m parse(JSONObject jSONObject) throws JSONException;

    /* synthetic */ k(String str, int i2, a aVar) {
        this(str, i2);
    }
}

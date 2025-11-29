package c.a.b.h.f;

import android.content.Context;
import c.a.b.h.b;
import c.a.b.h.e;
import c.a.b.i.a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d extends e {
    public static final String t = "log_v";

    @Override // c.a.b.h.e
    protected String a(a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // c.a.b.h.e
    protected Map<String, String> a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(e.f2628c, String.valueOf(z));
        hashMap.put(e.f, "application/octet-stream");
        hashMap.put(e.i, "CBC");
        return hashMap;
    }

    @Override // c.a.b.h.e
    protected JSONObject a() throws JSONException {
        return null;
    }

    @Override // c.a.b.h.e
    protected String c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(e.k, "/sdk/log");
        hashMap.put(e.l, "1.0.0");
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put(t, "1.0");
        return a(hashMap, hashMap2);
    }

    @Override // c.a.b.h.e
    public b a(a aVar, Context context, String str) throws Throwable {
        return a(aVar, context, str, c.a.b.c.a.f2580c, true);
    }
}

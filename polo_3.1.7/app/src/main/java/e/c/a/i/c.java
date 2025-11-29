package e.c.a.i;

import com.lzy.okgo.cache.CacheEntity;
import e.f.a.d.e;
import e.f.a.d.w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HttpParamUtil.java */
/* loaded from: classes.dex */
public class c {
    public static String a(String str) throws JSONException {
        long currentTimeMillis = System.currentTimeMillis();
        String b2 = e.b("ljhlksslgkjfhlksuo8472rju6p2od03", str);
        String a2 = a(b2, currentTimeMillis);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timestamp", currentTimeMillis);
        jSONObject.put(CacheEntity.DATA, b2);
        jSONObject.put("sign", a2);
        return jSONObject.toString();
    }

    public static String a(String str, long j) {
        return w.a(e.a("data=" + str + "&timestamp=" + j + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
    }
}

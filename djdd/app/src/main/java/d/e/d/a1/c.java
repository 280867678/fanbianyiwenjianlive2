package d.e.d.a1;

import com.ali.auth.third.core.model.Constants;
import com.duoduo.data.model.r;
import com.duoduo.data.model.v;
import com.duoduo.util.k0;
import d.e.b.g.q;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CmccJsonUtils.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8234a = "CmccJsonUtils";

    private c() {
    }

    public static String a(String str, r rVar) {
        v vVar = q.k().f8059c;
        if (vVar != null && !k0.e(vVar.F)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("phone", vVar.F);
                jSONObject.put("vipState", vVar.H);
                jSONObject.put("cailingState", vVar.G);
                if (rVar != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("artist", rVar.f3689c);
                    jSONObject2.put("valid", rVar.H);
                    jSONObject2.put("name", rVar.f3688b);
                    jSONObject2.put("cid", rVar.G);
                    jSONObject.put("ringInfo", jSONObject2);
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(Constants.WEB_ACTION, str);
                jSONObject3.put("data", jSONObject);
                return jSONObject3.toString();
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }
}

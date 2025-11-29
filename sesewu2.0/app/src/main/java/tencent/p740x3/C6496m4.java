package tencent.p740x3;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: tencent.x3.m4 */
/* loaded from: classes.dex */
public final class C6496m4 extends AbstractC6601t6 {

    /* renamed from: b */
    public final Map<String, Map<String, String>> f24420b;

    public C6496m4(Map<String, Map<String, String>> map) {
        this.f24420b = new HashMap(map);
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        Map<String, Map<String, String>> map = this.f24420b;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, Map<String, String>> entry : map.entrySet()) {
                for (Map.Entry<String, String> entry2 : entry.getValue().entrySet()) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(entry2.getKey(), entry2.getValue());
                    jSONObject2 = jSONObject3;
                }
                jSONObject.put(entry.getKey(), jSONObject2);
            }
        }
        a.put("fl.session.property", jSONObject);
        return a;
    }
}

package tencent.p740x3;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: tencent.x3.m6 */
/* loaded from: classes.dex */
public final class C6498m6 extends AbstractC6601t6 {

    /* renamed from: b */
    public final Map<EnumC6490m, String> f24421b;

    /* renamed from: c */
    public final boolean f24422c;

    public C6498m6(Map<EnumC6490m, String> map, boolean z) {
        this.f24421b = new HashMap(map);
        this.f24422c = z;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<EnumC6490m, String> entry : this.f24421b.entrySet()) {
            jSONObject.put(entry.getKey().name(), entry.getValue());
        }
        a.put("fl.reported.id", jSONObject);
        a.put("fl.ad.tracking", this.f24422c);
        return a;
    }
}

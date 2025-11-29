package tencent.p740x3;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: tencent.x3.z5 */
/* loaded from: classes.dex */
public final class C6681z5 extends AbstractC6601t6 {

    /* renamed from: b */
    public final String f24905b;

    /* renamed from: c */
    public final List<String> f24906c;

    public C6681z5(String str, List<String> list) {
        this.f24905b = str;
        this.f24906c = list;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        JSONArray jSONArray = new JSONArray();
        for (String str : this.f24906c) {
            jSONArray.put(str);
        }
        a.put("fl.launch.options.key", this.f24905b);
        a.put("fl.launch.options.values", jSONArray);
        return a;
    }
}

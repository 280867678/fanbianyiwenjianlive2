package tencent.p740x3;

import java.util.Map;
import org.json.JSONObject;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.f6 */
/* loaded from: classes.dex */
public final class C6412f6 extends AbstractC6601t6 {

    /* renamed from: b */
    public final String f24233b = null;

    /* renamed from: c */
    public final Map<String, String> f24234c;

    public C6412f6(String str, Map<String, String> map) {
        this.f24234c = map;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        JSONObject f = C5708a.m2897f(this.f24234c);
        a.put("fl.origin.attribute.name", this.f24233b);
        a.put("fl.origin.attribute.parameters", f);
        return a;
    }
}

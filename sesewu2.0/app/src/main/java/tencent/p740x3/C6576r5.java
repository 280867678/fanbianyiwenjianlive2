package tencent.p740x3;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.r5 */
/* loaded from: classes.dex */
public final class C6576r5 extends AbstractC6601t6 {

    /* renamed from: b */
    public final Map<String, String> f24608b;

    public C6576r5(Map<String, String> map) {
        this.f24608b = new HashMap(map);
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.device.properties", C5708a.m2897f(this.f24608b));
        return a;
    }
}

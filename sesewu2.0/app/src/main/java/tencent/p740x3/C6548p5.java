package tencent.p740x3;

import java.util.Map;
import org.json.JSONObject;

/* renamed from: tencent.x3.p5 */
/* loaded from: classes.dex */
public final class C6548p5 extends AbstractC6601t6 {
    public C6548p5(boolean z, Map<String, String> map) {
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.consent.isGdprScope", false);
        a.put("fl.consent.strings", new JSONObject());
        return a;
    }
}

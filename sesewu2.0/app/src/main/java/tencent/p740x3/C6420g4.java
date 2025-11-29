package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.g4 */
/* loaded from: classes.dex */
public final class C6420g4 extends AbstractC6601t6 {

    /* renamed from: b */
    public final int f24245b;

    public C6420g4(int i) {
        this.f24245b = i;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.error.count", this.f24245b);
        return a;
    }
}

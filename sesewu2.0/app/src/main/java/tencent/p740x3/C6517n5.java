package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.n5 */
/* loaded from: classes.dex */
public final class C6517n5 extends AbstractC6601t6 {

    /* renamed from: b */
    public final boolean f24473b;

    public C6517n5(boolean z) {
        this.f24473b = z;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.ccpa.optout", this.f24473b);
        return a;
    }
}

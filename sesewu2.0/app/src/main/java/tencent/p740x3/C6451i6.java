package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.i6 */
/* loaded from: classes.dex */
public final class C6451i6 extends AbstractC6601t6 {

    /* renamed from: b */
    public final boolean f24322b;

    public C6451i6(boolean z) {
        this.f24322b = z;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.report.previous.success", this.f24322b);
        return a;
    }
}

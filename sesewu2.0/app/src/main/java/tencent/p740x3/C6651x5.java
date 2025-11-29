package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.x5 */
/* loaded from: classes.dex */
public final class C6651x5 extends AbstractC6601t6 {

    /* renamed from: b */
    public final long f24818b;

    public C6651x5(long j) {
        this.f24818b = j;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.frame.log.counter", this.f24818b);
        return a;
    }
}

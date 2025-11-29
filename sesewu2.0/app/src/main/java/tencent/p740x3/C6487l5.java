package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.l5 */
/* loaded from: classes.dex */
public final class C6487l5 extends AbstractC6601t6 {

    /* renamed from: b */
    public final int f24388b;

    /* renamed from: c */
    public final int f24389c;

    public C6487l5(int i, int i2) {
        EnumC6489l7 l7Var = EnumC6489l7.UNKNOWN;
        this.f24389c = i < 0 ? l7Var.f24394d : i;
        this.f24388b = i2 < 0 ? l7Var.f24394d : i2;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.app.current.state", this.f24388b);
        a.put("fl.app.previous.state", this.f24389c);
        return a;
    }
}

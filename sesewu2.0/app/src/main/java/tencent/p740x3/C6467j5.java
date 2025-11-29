package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.j5 */
/* loaded from: classes.dex */
public final class C6467j5 extends AbstractC6601t6 {

    /* renamed from: b */
    public final int f24351b;

    public C6467j5(int i) {
        this.f24351b = i < 0 ? 0 : i;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.app.orientation", this.f24351b);
        return a;
    }
}

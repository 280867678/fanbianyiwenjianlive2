package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.a4 */
/* loaded from: classes.dex */
public final class C6340a4 extends AbstractC6601t6 {

    /* renamed from: b */
    public final int f24120b;

    /* renamed from: c */
    public final boolean f24121c;

    public C6340a4(int i, boolean z) {
        this.f24120b = i;
        this.f24121c = z;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.event.count", this.f24120b);
        a.put("fl.event.set.complete", this.f24121c);
        return a;
    }
}

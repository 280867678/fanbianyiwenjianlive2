package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.v5 */
/* loaded from: classes.dex */
public final class C6625v5 extends AbstractC6601t6 {

    /* renamed from: b */
    public int f24719b;

    /* renamed from: c */
    public String f24720c;

    public C6625v5(int i, String str) {
        this.f24719b = 0;
        this.f24720c = "Unknown";
        this.f24719b = i;
        this.f24720c = str;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.flush.frame.code", this.f24719b);
        a.put("fl.flush.frame.reason", this.f24720c);
        return a;
    }
}

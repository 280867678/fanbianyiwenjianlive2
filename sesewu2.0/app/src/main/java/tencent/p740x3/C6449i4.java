package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.i4 */
/* loaded from: classes.dex */
public final class C6449i4 extends AbstractC6601t6 {

    /* renamed from: b */
    public final EnumC6524o0 f24315b;

    /* renamed from: c */
    public final long f24316c;

    /* renamed from: d */
    public final long f24317d;

    /* renamed from: e */
    public final long f24318e;

    /* renamed from: f */
    public final EnumC6504n0 f24319f;

    /* renamed from: g */
    public final boolean f24320g;

    public C6449i4(C6445i0 i0Var) {
        this.f24315b = i0Var.f24307a;
        this.f24316c = i0Var.f24308b;
        this.f24317d = i0Var.f24309c;
        this.f24318e = i0Var.f24310d;
        this.f24319f = i0Var.f24311e;
        this.f24320g = i0Var.f24312f;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.session.timestamp", this.f24316c);
        a.put("fl.initial.timestamp", this.f24317d);
        a.put("fl.continue.session.millis", this.f24318e);
        a.put("fl.session.state", this.f24315b.f24488d);
        a.put("fl.session.event", this.f24319f.name());
        a.put("fl.session.manual", this.f24320g);
        return a;
    }
}

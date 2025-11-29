package tencent.p740x3;

import org.json.JSONObject;
import tencent.p740x3.C6372d;

/* renamed from: tencent.x3.q6 */
/* loaded from: classes.dex */
public final class C6560q6 extends AbstractC6601t6 {

    /* renamed from: b */
    public final String f24559b;

    /* renamed from: c */
    public final int f24560c;

    /* renamed from: d */
    public final boolean f24561d;

    /* renamed from: e */
    public final C6372d.EnumC6377d f24562e;

    public C6560q6(String str, int i, boolean z, C6372d.EnumC6377d dVar) {
        this.f24559b = str;
        this.f24560c = i;
        this.f24561d = z;
        this.f24562e = dVar;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.agent.version", 330);
        a.put("fl.agent.platform", 3);
        a.put("fl.apikey", this.f24559b);
        a.put("fl.agent.report.key", this.f24560c);
        a.put("fl.background.session.metrics", this.f24561d);
        a.put("fl.play.service.availability", this.f24562e.f24182i);
        return a;
    }
}

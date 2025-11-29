package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.o6 */
/* loaded from: classes.dex */
public final class C6532o6 extends AbstractC6601t6 {

    /* renamed from: b */
    public final long f24494b;

    /* renamed from: c */
    public final long f24495c;

    /* renamed from: d */
    public final long f24496d;

    /* renamed from: e */
    public final int f24497e;

    public C6532o6(long j, long j2, long j3, int i) {
        this.f24494b = j;
        this.f24495c = j2;
        this.f24496d = j3;
        this.f24497e = i;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.session.id", this.f24494b);
        a.put("fl.session.elapsed.start.time", this.f24495c);
        long j = this.f24496d;
        if (j >= this.f24495c) {
            a.put("fl.session.elapsed.end.time", j);
        }
        a.put("fl.session.id.current.state", this.f24497e);
        return a;
    }
}

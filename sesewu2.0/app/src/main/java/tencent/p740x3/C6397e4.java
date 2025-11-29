package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.e4 */
/* loaded from: classes.dex */
public final class C6397e4 extends AbstractC6601t6 {

    /* renamed from: b */
    public final int f24210b;

    /* renamed from: c */
    public final String f24211c;

    /* renamed from: d */
    public final String f24212d;

    /* renamed from: e */
    public final String f24213e;

    /* renamed from: f */
    public final String f24214f;

    /* renamed from: g */
    public final String f24215g;

    /* renamed from: h */
    public final String f24216h;

    /* renamed from: i */
    public final int f24217i;

    public C6397e4(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2) {
        this.f24658a = 2;
        this.f24210b = i < 0 ? -1 : i;
        this.f24211c = str;
        this.f24212d = str2;
        this.f24213e = str3;
        this.f24214f = str4;
        this.f24215g = str5;
        this.f24216h = str6;
        this.f24217i = i2;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.network.status", this.f24210b);
        String str = this.f24211c;
        if (str != null) {
            a.put("fl.cellular.name", str);
            a.put("fl.cellular.operator", this.f24212d);
            a.put("fl.cellular.sim.operator", this.f24213e);
            a.put("fl.cellular.sim.id", this.f24214f);
            a.put("fl.cellular.sim.name", this.f24215g);
            a.put("fl.cellular.band", this.f24216h);
            a.put("fl.cellular.signal.strength", this.f24217i);
        }
        return a;
    }
}

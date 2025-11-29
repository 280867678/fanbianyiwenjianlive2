package d.l.b.a;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c extends d {

    /* renamed from: k  reason: collision with root package name */
    private static final long f10006k = -1;

    /* renamed from: h  reason: collision with root package name */
    public int f10007h;

    /* renamed from: i  reason: collision with root package name */
    public long f10008i = -1;

    /* renamed from: j  reason: collision with root package name */
    public long f10009j = -1;

    public static c d() {
        return new c();
    }

    @Override // d.l.b.a.d
    public JSONObject b() {
        try {
            JSONObject b2 = super.b();
            if (b2 == null) {
                return null;
            }
            b2.put("code", this.f10007h);
            b2.put("perfCounts", this.f10008i);
            b2.put("perfLatencies", this.f10009j);
            return b2;
        } catch (JSONException e2) {
            d.l.a.a.a.c.a(e2);
            return null;
        }
    }

    @Override // d.l.b.a.d
    public String c() {
        return super.c();
    }
}

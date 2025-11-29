package d.l.b.a;

import d.l.a.a.a.c;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b extends d {

    /* renamed from: h  reason: collision with root package name */
    public String f10002h;

    /* renamed from: i  reason: collision with root package name */
    public int f10003i;

    /* renamed from: j  reason: collision with root package name */
    public long f10004j;

    /* renamed from: k  reason: collision with root package name */
    public String f10005k;

    public static b d() {
        return new b();
    }

    @Override // d.l.b.a.d
    public JSONObject b() {
        try {
            JSONObject b2 = super.b();
            if (b2 == null) {
                return null;
            }
            b2.put("eventId", this.f10002h);
            b2.put("eventType", this.f10003i);
            b2.put("eventTime", this.f10004j);
            b2.put("eventContent", this.f10005k);
            return b2;
        } catch (JSONException e2) {
            c.a(e2);
            return null;
        }
    }

    @Override // d.l.b.a.d
    public String c() {
        return super.c();
    }
}

package d.l.b.a;

import d.l.a.a.a.c;
import d.l.c.g0;
import d.l.c.z8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public int f10010a;

    /* renamed from: b  reason: collision with root package name */
    public String f10011b;

    /* renamed from: c  reason: collision with root package name */
    public int f10012c;

    /* renamed from: d  reason: collision with root package name */
    private String f10013d = g0.a();

    /* renamed from: e  reason: collision with root package name */
    private String f10014e = z8.m6015a();

    /* renamed from: f  reason: collision with root package name */
    private String f10015f;

    /* renamed from: g  reason: collision with root package name */
    private String f10016g;

    public String a() {
        return this.f10015f;
    }

    public void a(String str) {
        this.f10015f = str;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("production", this.f10010a);
            jSONObject.put("reportType", this.f10012c);
            jSONObject.put("clientInterfaceId", this.f10011b);
            jSONObject.put("os", this.f10013d);
            jSONObject.put("miuiVersion", this.f10014e);
            jSONObject.put("pkgName", this.f10015f);
            jSONObject.put("sdkVersion", this.f10016g);
            return jSONObject;
        } catch (JSONException e2) {
            c.a(e2);
            return null;
        }
    }

    public void b(String str) {
        this.f10016g = str;
    }

    public String c() {
        JSONObject b2 = b();
        return b2 == null ? "" : b2.toString();
    }
}

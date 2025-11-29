package d.c.b.a.b;

import a.b.a.h0;
import d.c.b.a.d.b;
import d.c.b.a.e.m;
import d.c.b.a.e.p;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsonObjectRequest.java */
/* loaded from: classes.dex */
public class f extends g<JSONObject> {
    public f(int i2, String str, @h0 JSONObject jSONObject, @h0 p.a<JSONObject> aVar) {
        this(i2, str, jSONObject == null ? null : jSONObject.toString(), aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.b.g, d.c.b.a.e.c
    public p<JSONObject> a(m mVar) {
        try {
            return p.a(new JSONObject(new String(mVar.f7446b, b.a(mVar.f7447c, "utf-8"))), b.a(mVar));
        } catch (UnsupportedEncodingException e2) {
            return p.a(new d.c.b.a.f.f(e2));
        } catch (JSONException e3) {
            return p.a(new d.c.b.a.f.f(e3));
        }
    }

    public f(int i2, String str, @h0 String str2, @h0 p.a<JSONObject> aVar) {
        super(i2, str, str2, aVar);
    }
}

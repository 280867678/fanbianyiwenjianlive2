package d.c.b.a.b;

import a.b.a.h0;
import d.c.b.a.d.b;
import d.c.b.a.e.m;
import d.c.b.a.e.p;
import d.c.b.a.f.f;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* compiled from: JsonStringRequest.java */
/* loaded from: classes.dex */
public class h extends g<String> {
    public h(int i2, String str, @h0 JSONObject jSONObject, @h0 p.a<String> aVar) {
        super(i2, str, jSONObject == null ? null : jSONObject.toString(), aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.b.g, d.c.b.a.e.c
    public p<String> a(m mVar) {
        try {
            return p.a(new String(mVar.f7446b, b.a(mVar.f7447c, "utf-8")), b.a(mVar));
        } catch (UnsupportedEncodingException e2) {
            return p.a(new f(e2));
        }
    }
}

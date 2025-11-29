package c.a.b.h.f;

import android.content.Context;
import c.a.b.g.a;
import c.a.b.h.b;
import c.a.b.i.a;
import com.lzy.okgo.model.HttpHeaders;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e extends c.a.b.h.e {
    @Override // c.a.b.h.e
    protected String a(a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // c.a.b.h.e
    protected Map<String, String> a(boolean z, String str) {
        return new HashMap();
    }

    @Override // c.a.b.h.e
    protected JSONObject a() {
        return null;
    }

    @Override // c.a.b.h.e
    public b a(a aVar, Context context, String str) throws Throwable {
        com.alipay.sdk.util.e.b(c.a.b.c.a.x, "mdap post");
        byte[] a2 = c.a.b.e.b.a(str.getBytes(Charset.forName("UTF-8")));
        HashMap hashMap = new HashMap();
        hashMap.put("utdId", c.a.b.i.b.d().c());
        hashMap.put("logHeader", "RAW");
        hashMap.put("bizCode", "alipaysdk");
        hashMap.put("productId", "alipaysdk_android");
        hashMap.put(HttpHeaders.HEAD_KEY_CONTENT_ENCODING, "Gzip");
        hashMap.put("productVersion", "15.7.7");
        a.b a3 = c.a.b.g.a.a(context, new a.C0091a(c.a.b.c.a.f2581d, hashMap, a2));
        com.alipay.sdk.util.e.b(c.a.b.c.a.x, "mdap got " + a3);
        if (a3 != null) {
            boolean a4 = c.a.b.h.e.a(a3);
            try {
                byte[] bArr = a3.f2621c;
                if (a4) {
                    bArr = c.a.b.e.b.b(bArr);
                }
                return new b("", new String(bArr, Charset.forName("UTF-8")));
            } catch (Exception e) {
                com.alipay.sdk.util.e.a(e);
                return null;
            }
        } else {
            throw new RuntimeException("Response is null");
        }
    }
}

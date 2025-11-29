package com.alipay.sdk.p112f.p113a;

import android.content.Context;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p109c.C1453b;
import com.alipay.sdk.p111e.C1459a;
import com.alipay.sdk.p112f.AbstractC1472e;
import com.alipay.sdk.p112f.C1469b;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.util.C1487e;
import com.lzy.okgo.model.HttpHeaders;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.a.e */
/* loaded from: classes.dex */
public class C1467e extends AbstractC1472e {
    @Override // com.alipay.sdk.p112f.AbstractC1472e
    /* renamed from: a */
    protected String mo28794a(C1473a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.p112f.AbstractC1472e
    /* renamed from: a */
    protected JSONObject mo28801a() {
        return null;
    }

    @Override // com.alipay.sdk.p112f.AbstractC1472e
    /* renamed from: a */
    protected Map<String, String> mo28790a(boolean z, String str) {
        return new HashMap();
    }

    @Override // com.alipay.sdk.p112f.AbstractC1472e
    /* renamed from: a */
    public C1469b mo28797a(C1473a aVar, Context context, String str) throws Throwable {
        C1487e.m28688b(C1422a.f9587x, "mdap post");
        byte[] a = C1453b.m28837a(str.getBytes(Charset.forName("UTF-8")));
        HashMap hashMap = new HashMap();
        hashMap.put("utdId", C1475b.m28768a().m28763e());
        hashMap.put("logHeader", "RAW");
        hashMap.put("bizCode", "alipaysdk");
        hashMap.put("productId", "alipaysdk_android");
        hashMap.put(HttpHeaders.HEAD_KEY_CONTENT_ENCODING, "Gzip");
        hashMap.put("productVersion", "15.7.7");
        C1459a.C1461b a2 = C1459a.m28824a(context, new C1459a.C1460a(C1422a.f9567d, hashMap, a));
        C1487e.m28688b(C1422a.f9587x, "mdap got " + a2);
        if (a2 != null) {
            boolean a3 = m28800a(a2);
            try {
                byte[] bArr = a2.f9880c;
                if (a3) {
                    bArr = C1453b.m28836b(bArr);
                }
                return new C1469b("", new String(bArr, Charset.forName("UTF-8")));
            } catch (Exception e) {
                C1487e.m28689a(e);
                return null;
            }
        } else {
            throw new RuntimeException("Response is null");
        }
    }
}

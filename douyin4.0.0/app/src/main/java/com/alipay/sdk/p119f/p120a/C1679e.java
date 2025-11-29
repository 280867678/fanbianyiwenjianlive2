package com.alipay.sdk.p119f.p120a;

import android.content.Context;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p116c.C1665b;
import com.alipay.sdk.p118e.C1671a;
import com.alipay.sdk.p119f.AbstractC1684e;
import com.alipay.sdk.p119f.C1681b;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.util.C1699e;
import com.lzy.okgo.model.HttpHeaders;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.a.e */
/* loaded from: classes.dex */
public class C1679e extends AbstractC1684e {
    @Override // com.alipay.sdk.p119f.AbstractC1684e
    /* renamed from: a */
    protected String mo32638a(C1685a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.p119f.AbstractC1684e
    /* renamed from: a */
    protected JSONObject mo32645a() {
        return null;
    }

    @Override // com.alipay.sdk.p119f.AbstractC1684e
    /* renamed from: a */
    protected Map<String, String> mo32634a(boolean z, String str) {
        return new HashMap();
    }

    @Override // com.alipay.sdk.p119f.AbstractC1684e
    /* renamed from: a */
    public C1681b mo32641a(C1685a aVar, Context context, String str) throws Throwable {
        C1699e.m32532b(C1634a.f11117x, "mdap post");
        byte[] a = C1665b.m32681a(str.getBytes(Charset.forName("UTF-8")));
        HashMap hashMap = new HashMap();
        hashMap.put("utdId", C1687b.m32612a().m32607e());
        hashMap.put("logHeader", "RAW");
        hashMap.put("bizCode", "alipaysdk");
        hashMap.put("productId", "alipaysdk_android");
        hashMap.put(HttpHeaders.HEAD_KEY_CONTENT_ENCODING, "Gzip");
        hashMap.put("productVersion", "15.7.7");
        C1671a.C1673b a2 = C1671a.m32668a(context, new C1671a.C1672a(C1634a.f11097d, hashMap, a));
        C1699e.m32532b(C1634a.f11117x, "mdap got " + a2);
        if (a2 != null) {
            boolean a3 = m32644a(a2);
            try {
                byte[] bArr = a2.f11410c;
                if (a3) {
                    bArr = C1665b.m32680b(bArr);
                }
                return new C1681b("", new String(bArr, Charset.forName("UTF-8")));
            } catch (Exception e) {
                C1699e.m32533a(e);
                return null;
            }
        } else {
            throw new RuntimeException("Response is null");
        }
    }
}

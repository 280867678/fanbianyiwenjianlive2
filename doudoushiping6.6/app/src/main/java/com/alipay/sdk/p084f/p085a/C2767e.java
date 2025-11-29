package com.alipay.sdk.p084f.p085a;

import android.content.Context;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p081c.C2753c;
import com.alipay.sdk.p083e.C2759a;
import com.alipay.sdk.p084f.AbstractC2772e;
import com.alipay.sdk.p084f.C2769b;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.util.C2788e;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.a.e */
/* loaded from: classes2.dex */
public class C2767e extends AbstractC2772e {
    @Override // com.alipay.sdk.p084f.AbstractC2772e
    /* renamed from: a */
    protected String mo66686a(C2773a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.p084f.AbstractC2772e
    /* renamed from: a */
    protected JSONObject mo66693a() {
        return null;
    }

    @Override // com.alipay.sdk.p084f.AbstractC2772e
    /* renamed from: a */
    protected Map<String, String> mo66682a(boolean z, String str) {
        return new HashMap();
    }

    @Override // com.alipay.sdk.p084f.AbstractC2772e
    /* renamed from: a */
    public C2769b mo66689a(C2773a aVar, Context context, String str) throws Throwable {
        C2788e.m66576b(C2719a.f5359x, "mdap post");
        byte[] a = C2753c.m66729a(str.getBytes(Charset.forName("UTF-8")));
        HashMap hashMap = new HashMap();
        hashMap.put("utdId", C2775b.m66662a().m66657e());
        hashMap.put("logHeader", "RAW");
        hashMap.put("bizCode", "alipaysdk");
        hashMap.put("productId", "alipaysdk_android");
        hashMap.put("Content-Encoding", "Gzip");
        hashMap.put("productVersion", "15.7.4");
        C2759a.C2761b a2 = C2759a.m66716a(context, new C2759a.C2760a(C2719a.f5339d, hashMap, a));
        C2788e.m66576b(C2719a.f5359x, "mdap got " + a2);
        if (a2 != null) {
            boolean a3 = m66692a(a2);
            try {
                byte[] bArr = a2.f5636c;
                if (a3) {
                    bArr = C2753c.m66728b(bArr);
                }
                return new C2769b("", new String(bArr, Charset.forName("UTF-8")));
            } catch (Exception e) {
                C2788e.m66577a(e);
                return null;
            }
        } else {
            throw new RuntimeException("Response is null");
        }
    }
}

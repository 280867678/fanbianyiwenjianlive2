package com.alipay.sdk.packet.impl;

import android.content.Context;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.encrypt.C1011c;
import com.alipay.sdk.net.C1015a;
import com.alipay.sdk.packet.AbstractC1022e;
import com.alipay.sdk.packet.C1019b;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.util.C1040c;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.e */
/* loaded from: classes.dex */
public class C1027e extends AbstractC1022e {
    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    protected String mo2242a(C1031a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    protected JSONObject mo2240a() {
        return null;
    }

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    protected Map<String, String> mo2241a(boolean z, String str) {
        return new HashMap();
    }

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    public C1019b mo2243a(C1031a aVar, Context context, String str) throws Throwable {
        C1040c.m2157b(C1001a.f431x, "mdap post");
        byte[] a = C1011c.m2286a(str.getBytes(Charset.forName("UTF-8")));
        HashMap hashMap = new HashMap();
        hashMap.put("utdId", C1033b.m2214a().m2209e());
        hashMap.put("logHeader", "RAW");
        hashMap.put("bizCode", "alipaysdk");
        hashMap.put("productId", "alipaysdk_android");
        hashMap.put("Content-Encoding", "Gzip");
        hashMap.put("productVersion", "15.7.4");
        C1015a.C1017b a2 = C1015a.m2276a(context, new C1015a.C1016a(C1001a.f411d, hashMap, a));
        C1040c.m2157b(C1001a.f431x, "mdap got " + a2);
        if (a2 != null) {
            boolean a3 = AbstractC1022e.m2253a(a2);
            try {
                byte[] bArr = a2.f526c;
                if (a3) {
                    bArr = C1011c.m2285b(bArr);
                }
                return new C1019b("", new String(bArr, Charset.forName("UTF-8")));
            } catch (Exception e) {
                C1040c.m2158a(e);
                return null;
            }
        } else {
            throw new RuntimeException("Response is null");
        }
    }
}

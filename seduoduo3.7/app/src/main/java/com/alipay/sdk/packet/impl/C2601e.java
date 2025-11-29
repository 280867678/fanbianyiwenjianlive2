package com.alipay.sdk.packet.impl;

import android.content.Context;
import com.alipay.sdk.encrypt.C2585b;
import com.alipay.sdk.net.C2589a;
import com.alipay.sdk.packet.AbstractC2596e;
import com.alipay.sdk.packet.C2593b;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.sys.C2607b;
import com.alipay.sdk.util.C2613c;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.e */
/* loaded from: classes.dex */
public class C2601e extends AbstractC2596e {
    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: a */
    public String mo35532a(C2605a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: a */
    public Map<String, String> mo35531a(boolean z, String str) {
        return new HashMap();
    }

    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: a */
    public JSONObject mo35530a() {
        return null;
    }

    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: a */
    public C2593b mo35533a(C2605a aVar, Context context, String str) throws Throwable {
        C2613c.m35465b("mspl", "mdap post");
        byte[] a = C2585b.m35577a(str.getBytes(Charset.forName("UTF-8")));
        HashMap hashMap = new HashMap();
        hashMap.put("utdId", C2607b.m35503a().m35498e());
        hashMap.put("logHeader", "RAW");
        hashMap.put("bizCode", "alipaysdk");
        hashMap.put("productId", "alipaysdk_android");
        hashMap.put("Content-Encoding", "Gzip");
        hashMap.put("productVersion", "15.7.6");
        C2589a.C2591b a2 = C2589a.m35566a(context, new C2589a.C2590a("https://loggw-exsdk.alipay.com/loggw/logUpload.do", hashMap, a));
        C2613c.m35465b("mspl", "mdap got " + a2);
        if (a2 != null) {
            boolean a3 = AbstractC2596e.m35543a(a2);
            try {
                byte[] bArr = a2.f8885c;
                if (a3) {
                    bArr = C2585b.m35576b(bArr);
                }
                return new C2593b("", new String(bArr, Charset.forName("UTF-8")));
            } catch (Exception e) {
                C2613c.m35466a(e);
                return null;
            }
        } else {
            throw new RuntimeException("Response is null");
        }
    }
}

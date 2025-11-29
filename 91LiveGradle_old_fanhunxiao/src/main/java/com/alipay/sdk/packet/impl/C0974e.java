package com.alipay.sdk.packet.impl;

import android.content.Context;
import com.alipay.sdk.encrypt.C0959c;
import com.alipay.sdk.net.C0963a;
import com.alipay.sdk.packet.AbstractC0970e;
import com.alipay.sdk.packet.C0967b;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.sys.C0980b;
import com.alipay.sdk.util.C0986c;
import com.bumptech.glide.load.Key;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.e */
public class C0974e extends AbstractC0970e {
    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: a */
    public String mo12703a(C0978a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: a */
    public JSONObject mo12706a() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: a */
    public Map<String, String> mo12705a(boolean z, String str) {
        return new HashMap();
    }

    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: a */
    public C0967b mo12700a(C0978a aVar, Context context, String str) throws Throwable {
        C0986c.m1319b("mspl", "mdap post");
        byte[] a = C0959c.m1191a(str.getBytes(Charset.forName(Key.STRING_CHARSET_NAME)));
        HashMap hashMap = new HashMap();
        hashMap.put("utdId", C0980b.m1275a().mo12717e());
        hashMap.put("logHeader", "RAW");
        hashMap.put("bizCode", "alipaysdk");
        hashMap.put("productId", "alipaysdk_android");
        hashMap.put("Content-Encoding", "Gzip");
        hashMap.put("productVersion", "15.7.4");
        C0963a.C0965b a2 = C0963a.m1200a(context, new C0963a.C0964a("https://loggw-exsdk.alipay.com/loggw/logUpload.do", hashMap, a));
        C0986c.m1319b("mspl", "mdap got " + a2);
        if (a2 != null) {
            boolean a3 = AbstractC0970e.m1226a(a2);
            try {
                byte[] bArr = a2.f1007c;
                if (a3) {
                    bArr = C0959c.m1192b(bArr);
                }
                return new C0967b("", new String(bArr, Charset.forName(Key.STRING_CHARSET_NAME)));
            } catch (Exception e) {
                C0986c.m1317a(e);
                return null;
            }
        } else {
            throw new RuntimeException("Response is null");
        }
    }
}

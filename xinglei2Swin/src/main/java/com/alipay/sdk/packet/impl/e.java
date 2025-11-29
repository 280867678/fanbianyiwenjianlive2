package com.alipay.sdk.packet.impl;

import android.content.Context;
import com.alipay.sdk.packet.b;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.c;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class e extends com.alipay.sdk.packet.e {
    protected String a(a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    protected JSONObject a() {
        return null;
    }

    protected Map<String, String> a(boolean z, String str) {
        return new HashMap();
    }

    public b a(a aVar, Context context, String str) throws Throwable {
        aVar = com.alipay.sdk.cons.a.x;
        c.b(aVar, "mdap post");
        String str2 = "UTF-8";
        str = com.alipay.sdk.encrypt.c.a(str.getBytes(Charset.forName(str2)));
        Map hashMap = new HashMap();
        hashMap.put("utdId", com.alipay.sdk.sys.b.a().e());
        hashMap.put("logHeader", "RAW");
        hashMap.put("bizCode", "alipaysdk");
        hashMap.put("productId", "alipaysdk_android");
        hashMap.put("Content-Encoding", "Gzip");
        hashMap.put("productVersion", "15.7.4");
        com.alipay.sdk.net.a.b a = com.alipay.sdk.net.a.a(context, new com.alipay.sdk.net.a.a(com.alipay.sdk.cons.a.d, hashMap, str));
        str = new StringBuilder();
        str.append("mdap got ");
        str.append(a);
        c.b(aVar, str.toString());
        if (a != null) {
            aVar = com.alipay.sdk.packet.e.a(a);
            try {
                context = a.c;
                if (aVar != null) {
                    context = com.alipay.sdk.encrypt.c.b(context);
                }
                return new b("", new String(context, Charset.forName(str2)));
            } catch (Throwable e) {
                c.a(e);
                return null;
            }
        }
        throw new RuntimeException("Response is null");
    }
}

package com.alipay.sdk.p205f.p206a;

import android.content.Context;
import com.alipay.sdk.p205f.AbstractC1911d;
import com.alipay.sdk.p205f.C1909b;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.a.c */
/* loaded from: classes.dex */
public final class C1907c extends AbstractC1911d {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.alipay.sdk.p205f.AbstractC1911d
    /* renamed from: a */
    public final String mo16422a(String str, JSONObject jSONObject) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.alipay.sdk.p205f.AbstractC1911d
    /* renamed from: a */
    public final JSONObject mo16427a() throws JSONException {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.alipay.sdk.p205f.AbstractC1911d
    /* renamed from: a */
    public final List<Header> mo16419a(boolean z, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicHeader("msp-gzip", String.valueOf(z)));
        arrayList.add(new BasicHeader("content-type", COSRequestHeaderKey.APPLICATION_OCTET_STREAM));
        arrayList.add(new BasicHeader("des-mode", "CBC"));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.alipay.sdk.p205f.AbstractC1911d
    /* renamed from: c */
    public final String mo16417c() throws JSONException {
        HashMap hashMap = new HashMap();
        hashMap.put("api_name", "/sdk/log");
        hashMap.put("api_version", "1.0.0");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("log_v", "1.0");
        return m16421a(hashMap, hashMap2);
    }

    @Override // com.alipay.sdk.p205f.AbstractC1911d
    /* renamed from: a */
    public final C1909b mo16426a(Context context, String str) throws Throwable {
        return m16425a(context, str, "https://mcgw.alipay.com/sdklog.do", true);
    }
}

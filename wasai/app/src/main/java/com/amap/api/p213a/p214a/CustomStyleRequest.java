package com.amap.api.p213a.p214a;

import android.content.Context;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.amap.api.a.a.da */
/* loaded from: classes.dex */
public class CustomStyleRequest extends AbstractBasicHandler<String, C2018a> {

    /* renamed from: h */
    private String f9257h;

    /* compiled from: CustomStyleRequest.java */
    /* renamed from: com.amap.api.a.a.da$a */
    /* loaded from: classes.dex */
    public static class C2018a {

        /* renamed from: a */
        public byte[] f9258a;

        /* renamed from: b */
        public int f9259b = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C2018a mo14724c(String str) throws AMapException {
        return null;
    }

    public CustomStyleRequest(Context context, String str) {
        super(context, str);
        this.f9741g = "/map/styles";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C2018a mo15107b(byte[] bArr) throws AMapException {
        C2018a aVar = new C2018a();
        aVar.f9258a = bArr;
        return aVar;
    }

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        SDKInfo e = C2044en.m15376e();
        String b = e != null ? e.m14909b() : null;
        Hashtable hashtable = new Hashtable(16);
        hashtable.put(HttpConstants.Header.USER_AGENT, ConfigableConst.f10687c);
        hashtable.put("Accept-Encoding", "gzip");
        hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", b, "3dmap"));
        hashtable.put("x-INFO", ClientInfo.m15025a(this.f9740f));
        hashtable.put("key", AppInfo.m15053f(this.f9740f));
        hashtable.put("logversion", "2.1");
        return hashtable;
    }

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", AppInfo.m15053f(this.f9740f));
        hashtable.put("output", "bin");
        hashtable.put("styleid", this.f9257h);
        String a = ClientInfo.m15026a();
        String a2 = ClientInfo.m15022a(this.f9740f, a, C2109gm.m14870c(hashtable));
        hashtable.put("ts", a);
        hashtable.put("scode", a2);
        return hashtable;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public String getURL() {
        return "http://restapi.amap.com/v4" + this.f9741g;
    }

    /* renamed from: b */
    public void m15649b(String str) {
        this.f9257h = str;
    }
}

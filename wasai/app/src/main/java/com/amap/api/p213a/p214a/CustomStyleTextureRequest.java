package com.amap.api.p213a.p214a;

import android.content.Context;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.amap.api.a.a.dc */
/* loaded from: classes.dex */
public class CustomStyleTextureRequest extends AbstractBasicHandler<String, C2019a> {

    /* compiled from: CustomStyleTextureRequest.java */
    /* renamed from: com.amap.api.a.a.dc$a */
    /* loaded from: classes.dex */
    public static class C2019a {

        /* renamed from: a */
        public byte[] f9263a;

        /* renamed from: b */
        public int f9264b = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C2019a mo14724c(String str) throws AMapException {
        return null;
    }

    /* renamed from: a */
    public void m15645a(String str) {
        this.f9741g = str;
    }

    public CustomStyleTextureRequest(Context context, String str) {
        super(context, str);
        this.f9741g = "/map/styles";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C2019a mo15107b(byte[] bArr) throws AMapException {
        C2019a aVar = new C2019a();
        aVar.f9263a = bArr;
        return aVar;
    }

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        SDKInfo e = C2044en.m15376e();
        String b = e != null ? e.m14909b() : null;
        HashMap hashMap = new HashMap(16);
        hashMap.put(HttpConstants.Header.USER_AGENT, ConfigableConst.f10687c);
        hashMap.put("Accept-Encoding", "gzip");
        hashMap.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", b, "3dmap"));
        hashMap.put("x-INFO", ClientInfo.m15025a(this.f9740f));
        hashMap.put("key", AppInfo.m15053f(this.f9740f));
        hashMap.put("logversion", "2.1");
        return hashMap;
    }

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        HashMap hashMap = new HashMap(16);
        hashMap.put("key", AppInfo.m15053f(this.f9740f));
        hashMap.put("output", "bin");
        String a = ClientInfo.m15026a();
        String a2 = ClientInfo.m15022a(this.f9740f, a, C2109gm.m14870c(hashMap));
        hashMap.put("ts", a);
        hashMap.put("scode", a2);
        return hashMap;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public String getURL() {
        return this.f9741g;
    }
}

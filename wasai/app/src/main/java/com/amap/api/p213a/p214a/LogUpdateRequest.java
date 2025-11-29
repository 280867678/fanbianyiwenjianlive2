package com.amap.api.p213a.p214a;

import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.amap.api.a.a.gy */
/* loaded from: classes.dex */
public class LogUpdateRequest extends AbstractC2158ja {

    /* renamed from: d */
    private byte[] f10000d;

    /* renamed from: e */
    private String f10001e;

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        return null;
    }

    public LogUpdateRequest(byte[] bArr, String str) {
        this.f10001e = "1";
        this.f10000d = (byte[]) bArr.clone();
        this.f10001e = str;
    }

    /* renamed from: a */
    private String m14821a() {
        byte[] a = C2109gm.m14882a(ConstConfig.f9980b);
        byte[] bArr = new byte[a.length + 50];
        System.arraycopy(this.f10000d, 0, bArr, 0, 50);
        System.arraycopy(a, 0, bArr, 50, a.length);
        return MD5.m14933a(bArr);
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpConstants.Header.CONTENT_TYPE, "application/zip");
        hashMap.put(HttpConstants.Header.CONTENT_LENGTH, String.valueOf(this.f10000d.length));
        return hashMap;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public String getURL() {
        return String.format(C2109gm.m14871c(ConstConfig.f9981c), "1", this.f10001e, "1", "open", m14821a());
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public byte[] getEntityBytes() {
        return this.f10000d;
    }
}

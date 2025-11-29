package com.amap.api.p213a.p214a;

import java.util.Map;

/* renamed from: com.amap.api.a.a.iu */
/* loaded from: classes.dex */
public class ADIURequest extends AbstractC2158ja {

    /* renamed from: d */
    private byte[] f10281d;

    /* renamed from: e */
    private Map<String, String> f10282e;

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        return null;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public String getURL() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    public ADIURequest(byte[] bArr, Map<String, String> map) {
        this.f10281d = bArr;
        this.f10282e = map;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        return this.f10282e;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public byte[] getEntityBytes() {
        return this.f10281d;
    }
}

package com.amap.api.p213a.p214a;

import com.tencent.qcloud.core.http.HttpConstants;
import java.util.Hashtable;
import java.util.Map;

/* renamed from: com.amap.api.a.a.bj */
/* loaded from: classes.dex */
public class OfflineDownloadRequest extends AbstractAMapRequest {

    /* renamed from: d */
    private String f8754d;

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        return null;
    }

    public OfflineDownloadRequest(String str) {
        this.f8754d = str;
    }

    @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        Hashtable hashtable = new Hashtable(32);
        hashtable.put(HttpConstants.Header.USER_AGENT, "MAC=channel:amapapi");
        return hashtable;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public String getURL() {
        return this.f8754d;
    }
}

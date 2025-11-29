package com.amap.api.p213a.p214a;

import java.util.Map;

/* renamed from: com.amap.api.a.a.ig */
/* loaded from: classes.dex */
public final class SoDownloadRequest extends AbstractC2158ja {

    /* renamed from: d */
    private SoDownloadItem f10164d;

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public final Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public final Map<String, String> getRequestHead() {
        return null;
    }

    public SoDownloadRequest(SoDownloadItem idVar) {
        this.f10164d = idVar;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public final String getURL() {
        SoDownloadItem idVar = this.f10164d;
        return idVar == null ? "" : idVar.m14573a();
    }
}

package com.amap.api.p213a.p214a;

import java.util.Map;

/* renamed from: com.amap.api.a.a.hp */
/* loaded from: classes.dex */
class DexDownLoadRequest extends AbstractC2158ja {

    /* renamed from: d */
    private DexDownloadItem f10089d;

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DexDownLoadRequest(DexDownloadItem hmVar) {
        this.f10089d = hmVar;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public String getURL() {
        return this.f10089d.m14710a();
    }
}

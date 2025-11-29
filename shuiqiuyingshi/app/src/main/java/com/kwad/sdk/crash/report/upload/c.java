package com.kwad.sdk.crash.report.upload;

import com.kwad.components.offline.api.core.api.INet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class c extends com.kwad.sdk.core.network.b {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, String> f3590a;

    public c(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        this.f3590a = hashMap;
        hashMap.put("did", str);
        hashMap.put("sid", str2);
        hashMap.put("fileExtend", str3);
        hashMap.put("bizType", "5");
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseHeader() {
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.g
    public final Map<String, String> getBodyMap() {
        return this.f3590a;
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.g
    public final String getUrl() {
        return "https://" + com.kwad.sdk.core.network.idc.a.a().a(INet.HostType.ULOG, "ulog-sdk.gifshow.com") + "/rest/log/sdk/file/token";
    }
}

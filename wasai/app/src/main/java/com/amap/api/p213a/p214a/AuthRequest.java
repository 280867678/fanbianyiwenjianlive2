package com.amap.api.p213a.p214a;

import java.util.HashMap;
import java.util.Map;

@Deprecated
/* renamed from: com.amap.api.a.a.gn */
/* loaded from: classes.dex */
class AuthRequest extends AbstractC2158ja {

    /* renamed from: e */
    private String f9976e;

    /* renamed from: d */
    private Map<String, String> f9975d = new HashMap();

    /* renamed from: f */
    private Map<String, String> f9977f = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14857a(Map<String, String> map) {
        this.f9975d.clear();
        this.f9975d.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14858a(String str) {
        this.f9976e = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14856b(Map<String, String> map) {
        this.f9977f.clear();
        this.f9977f.putAll(map);
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public String getURL() {
        return this.f9976e;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        return this.f9975d;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        return this.f9977f;
    }
}

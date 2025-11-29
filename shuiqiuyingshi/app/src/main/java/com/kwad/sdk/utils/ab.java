package com.kwad.sdk.utils;

import java.util.Map;

/* loaded from: classes6.dex */
public final class ab {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, com.kwad.sdk.core.webview.a> f3701a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, com.kwad.sdk.core.webview.kwai.c> f3702b;

    public final com.kwad.sdk.core.webview.a a(String str) {
        return this.f3701a.get(str);
    }

    public final void a() {
        for (com.kwad.sdk.core.webview.a aVar : this.f3701a.values()) {
            aVar.j();
        }
        this.f3701a.clear();
        this.f3702b.clear();
    }

    public final void a(String str, com.kwad.sdk.core.webview.a aVar) {
        this.f3701a.put(str, aVar);
    }

    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.f3702b.put(str, cVar);
    }

    public final com.kwad.sdk.core.webview.kwai.c b(String str) {
        return this.f3702b.get(str);
    }
}

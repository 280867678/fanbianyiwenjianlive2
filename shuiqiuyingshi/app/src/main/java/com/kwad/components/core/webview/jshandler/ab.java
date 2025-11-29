package com.kwad.components.core.webview.jshandler;

/* loaded from: classes6.dex */
public final class ab implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.core.webview.kwai.c f2844a;

    /* loaded from: classes6.dex */
    public static class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public int f2845a;

        public a(int i) {
            this.f2845a = i;
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "rewardTaskStatus";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.f2844a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z) {
        if (this.f2844a != null) {
            this.f2844a.a(new a(z));
            return;
        }
        com.kwad.sdk.core.d.b.a("WebCardRewardTaskStatusHandler", "notifyTaskStatus , status:" + (z ? 1 : 0));
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}

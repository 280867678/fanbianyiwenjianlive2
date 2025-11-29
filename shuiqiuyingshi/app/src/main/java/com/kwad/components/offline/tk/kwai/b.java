package com.kwad.components.offline.tk.kwai;

import com.kwad.components.offline.api.tk.jsbridge.IOfflineCompoBridgeHandler;
import com.kwad.components.offline.api.tk.jsbridge.IOfflineCompoCallBackFunction;
import com.kwad.sdk.utils.aj;

/* loaded from: classes6.dex */
public final class b implements IOfflineCompoBridgeHandler {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwad.sdk.core.webview.kwai.a f3030a;

    public b(com.kwad.sdk.core.webview.kwai.a aVar) {
        aj.a(aVar);
        this.f3030a = aVar;
    }

    @Override // com.kwad.components.offline.api.tk.jsbridge.IOfflineCompoBridgeHandler
    public final String getKey() {
        return this.f3030a.a();
    }

    @Override // com.kwad.components.offline.api.tk.jsbridge.IOfflineCompoBridgeHandler
    public final void handleJsCall(String str, IOfflineCompoCallBackFunction iOfflineCompoCallBackFunction) {
        this.f3030a.a(str, new a(iOfflineCompoCallBackFunction));
    }

    @Override // com.kwad.components.offline.api.tk.jsbridge.IOfflineCompoBridgeHandler
    public final void onDestroy() {
        this.f3030a.b();
    }
}

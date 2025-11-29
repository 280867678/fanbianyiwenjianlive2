package com.kwad.components.offline.tk.kwai;

import android.view.View;
import com.kwad.components.offline.api.tk.IOfflineCompoTachikomaView;
import com.kwad.sdk.components.g;
import com.kwad.sdk.utils.aj;

/* loaded from: classes6.dex */
public final class c implements g {

    /* renamed from: a  reason: collision with root package name */
    private final IOfflineCompoTachikomaView f3031a;

    public c(IOfflineCompoTachikomaView iOfflineCompoTachikomaView) {
        aj.a(iOfflineCompoTachikomaView);
        this.f3031a = iOfflineCompoTachikomaView;
    }

    @Override // com.kwad.sdk.components.g
    public final View a() {
        return this.f3031a.getView();
    }

    @Override // com.kwad.sdk.components.g
    public final void a(com.kwad.sdk.core.webview.kwai.a aVar) {
        if (aVar == null) {
            return;
        }
        this.f3031a.registerJsBridge(new b(aVar));
    }

    @Override // com.kwad.sdk.components.g
    public final void a(String str, String str2) {
        this.f3031a.execute(str, str2);
    }

    @Override // com.kwad.sdk.components.g
    public final void b() {
        this.f3031a.onDestroy();
    }
}

package com.kwad.components.ad.splashscreen.d;

import android.view.View;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.utils.ba;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.core.widget.kwai.b {
    public c(View view, int i) {
        super(view, 70);
    }

    @Override // com.kwad.components.core.widget.kwai.b, com.kwad.components.core.widget.kwai.a
    public final boolean a() {
        if (ba.a(KsAdSDKImpl.get().getApiVersion(), "3.3.22.2")) {
            com.kwad.sdk.core.lifecycle.a.c();
            return com.kwad.sdk.core.lifecycle.a.d() && super.a();
        }
        return super.a();
    }
}

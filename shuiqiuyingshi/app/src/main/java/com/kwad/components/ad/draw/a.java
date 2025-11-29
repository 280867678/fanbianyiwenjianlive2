package com.kwad.components.ad.draw;

import android.content.Context;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.SdkConfig;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.components.d implements com.kwad.components.ad.a.b {
    @Override // com.kwad.components.ad.a.b
    public final void a(KsScene ksScene, KsLoadManager.DrawAdListener drawAdListener) {
        d.a(ksScene, drawAdListener);
    }

    @Override // com.kwad.sdk.components.a
    public Class getComponentsType() {
        return com.kwad.components.ad.a.b.class;
    }

    @Override // com.kwad.sdk.components.a
    public void init(Context context, SdkConfig sdkConfig) {
    }
}

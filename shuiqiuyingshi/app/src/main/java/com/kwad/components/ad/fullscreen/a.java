package com.kwad.components.ad.fullscreen;

import android.content.Context;
import com.kwad.components.ad.a.g;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.SdkConfig;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.components.d implements com.kwad.components.ad.a.d {
    @Override // com.kwad.components.ad.a.d
    public final void a(KsScene ksScene, KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener) {
        c.a(ksScene, fullScreenVideoAdListener);
    }

    @Override // com.kwad.sdk.components.a
    public Class getComponentsType() {
        return com.kwad.components.ad.a.d.class;
    }

    @Override // com.kwad.sdk.components.a
    public void init(Context context, SdkConfig sdkConfig) {
    }

    @Override // com.kwad.sdk.components.d, com.kwad.sdk.components.a
    public int priority() {
        com.kwad.sdk.components.a a2 = com.kwad.sdk.components.c.a(g.class);
        if (a2 != null) {
            return a2.priority() + 1;
        }
        return 1;
    }
}

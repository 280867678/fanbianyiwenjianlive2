package com.kwad.components.ad.reward;

import android.content.Context;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.SdkConfig;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.components.d implements com.kwad.components.ad.a.g {
    @Override // com.kwad.components.ad.a.g
    public final void a() {
        c.a().b();
    }

    @Override // com.kwad.components.ad.a.g
    public final void a(KsScene ksScene, KsLoadManager.RewardVideoAdListener rewardVideoAdListener) {
        g.a(ksScene, rewardVideoAdListener);
    }

    @Override // com.kwad.sdk.components.a
    public Class getComponentsType() {
        return com.kwad.components.ad.a.g.class;
    }

    @Override // com.kwad.sdk.components.a
    public void init(Context context, SdkConfig sdkConfig) {
    }
}

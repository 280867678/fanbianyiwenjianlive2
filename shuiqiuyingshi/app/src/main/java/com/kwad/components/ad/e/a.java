package com.kwad.components.ad.e;

import android.content.Context;
import com.kwad.components.ad.a.f;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.SdkConfig;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.components.d implements f {
    @Override // com.kwad.components.ad.a.f
    public final void a(KsScene ksScene, KsLoadManager.NativeAdListener nativeAdListener) {
        b.a(ksScene, nativeAdListener);
    }

    @Override // com.kwad.components.ad.a.f
    public final void a(String str, KsLoadManager.NativeAdListener nativeAdListener) {
        b.a(str, nativeAdListener);
    }

    @Override // com.kwad.sdk.components.a
    public Class getComponentsType() {
        return f.class;
    }

    @Override // com.kwad.sdk.components.a
    public void init(Context context, SdkConfig sdkConfig) {
    }
}

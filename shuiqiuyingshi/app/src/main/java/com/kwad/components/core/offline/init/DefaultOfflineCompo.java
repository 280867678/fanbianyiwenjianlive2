package com.kwad.components.core.offline.init;

import android.content.Context;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.components.d;
import com.kwad.sdk.utils.aj;

/* loaded from: classes6.dex */
public abstract class DefaultOfflineCompo extends d implements IOfflineCompo {
    private final IOfflineCompo mOfflineComponents;

    public DefaultOfflineCompo(IOfflineCompo iOfflineCompo) {
        aj.a(iOfflineCompo);
        this.mOfflineComponents = iOfflineCompo;
    }

    @Override // com.kwad.sdk.components.a
    public void init(Context context, SdkConfig sdkConfig) {
        this.mOfflineComponents.init(context, sdkConfig);
    }

    @Override // com.kwad.sdk.components.d, com.kwad.sdk.components.a
    public int priority() {
        return this.mOfflineComponents.priority();
    }
}

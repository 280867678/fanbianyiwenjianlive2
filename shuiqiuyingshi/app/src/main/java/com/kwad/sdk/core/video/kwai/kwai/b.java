package com.kwad.sdk.core.video.kwai.kwai;

import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.kwai.d;
import java.util.List;
import org.fourthline.cling.model.UserConstants;

/* loaded from: classes6.dex */
public final class b extends com.kwad.sdk.core.network.b {
    public b(List<c> list) {
        putBody("actionList", list);
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseBody() {
        putBody("protocolVersion", UserConstants.PRODUCT_TOKEN_VERSION);
        putBody("SDKVersion", BuildConfig.VERSION_NAME);
        putBody("SDKVersionCode", BuildConfig.VERSION_CODE);
        putBody("sdkApiVersion", ((d) ServiceProvider.a(d.class)).e());
        putBody("sdkApiVersionCode", ((d) ServiceProvider.a(d.class)).f());
        putBody("sdkType", 1);
        putBody("appInfo", com.kwad.sdk.core.request.model.a.a());
        putBody("deviceInfo", com.kwad.sdk.core.request.model.b.a(false));
        putBody("networkInfo", com.kwad.sdk.core.request.model.d.a());
        putBody("geoInfo", com.kwad.sdk.core.request.model.c.a());
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseHeader() {
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.g
    public final String getUrl() {
        return com.kwad.sdk.b.i();
    }
}

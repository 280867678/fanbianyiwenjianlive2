package com.kwad.components.ad.reward.presenter;

import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class g {
    public static boolean a(com.kwad.components.ad.reward.l lVar) {
        AdTemplate adTemplate = lVar.g;
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        return (!com.kwad.sdk.core.response.a.a.ar(i) || lVar.l == null || !lVar.l.d()) && !com.kwad.sdk.core.response.a.b.o(adTemplate) && !com.kwad.components.ad.reward.kwai.b.d(i) && !adTemplate.mXiaomiAppStoreDetailViewOpen && com.kwad.sdk.core.response.a.a.I(i) && com.kwad.sdk.core.response.a.a.x(i);
    }
}

package com.kwad.components.ad.reward;

import android.content.Context;
import com.kwad.components.core.page.DownloadLandPageActivity;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class o {
    public static void a(l lVar) {
        AdTemplate adTemplate = lVar.g;
        Context context = lVar.M;
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        if ((!com.kwad.sdk.core.response.a.a.ar(i) || lVar.l == null || !lVar.l.d()) && !com.kwad.sdk.core.response.a.b.o(adTemplate) && !com.kwad.components.ad.reward.kwai.b.d(i) && !adTemplate.mXiaomiAppStoreDetailViewOpen && com.kwad.sdk.core.response.a.a.I(i) && com.kwad.sdk.core.response.a.a.x(i) && !adTemplate.hasEnterAdWebViewLandPageActivity) {
            lVar.g.hasEnterAdWebViewLandPageActivity = true;
            DownloadLandPageActivity.launch(context, adTemplate, true);
        }
    }
}

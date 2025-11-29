package com.kwad.components.ad.draw;

import android.text.TextUtils;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.core.j.kwai.a;
import com.kwad.components.core.l.m;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.network.f;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.az;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d {
    public static void a(KsScene ksScene, final KsLoadManager.DrawAdListener drawAdListener) {
        boolean a2 = m.a().a(ksScene, "loadDrawAd");
        ksScene.setAdStyle(6);
        KsAdLoadManager.a();
        KsAdLoadManager.a(new a.C0283a().a(new com.kwad.components.core.j.kwai.b(ksScene)).b(a2).a(new com.kwad.components.core.j.c() { // from class: com.kwad.components.ad.draw.d.1
            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(final int i, final String str) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.draw.d.1.1
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.a("KsAdDrawLoadManager", "loadDrawAd onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                        drawAdListener.onError(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(AdResultData adResultData) {
                final ArrayList arrayList = new ArrayList();
                for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
                    if (adTemplate != null && !TextUtils.isEmpty(com.kwad.sdk.core.response.a.a.b(com.kwad.sdk.core.response.a.d.i(adTemplate)))) {
                        arrayList.add(new c(adTemplate));
                    }
                }
                if (!arrayList.isEmpty()) {
                    az.a(new Runnable() { // from class: com.kwad.components.ad.draw.d.1.2
                        {
                            AnonymousClass1.this = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            drawAdListener.onDrawAdLoad(arrayList);
                        }
                    });
                    return;
                }
                int i = f.f.p;
                a(i, f.f.q + "(无视频资源)");
            }
        }).a());
    }
}

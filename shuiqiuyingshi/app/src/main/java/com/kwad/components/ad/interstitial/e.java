package com.kwad.components.ad.interstitial;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.core.j.kwai.a;
import com.kwad.components.core.l.m;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.components.core.video.f;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.az;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class e {
    public static void a(final KsScene ksScene, final KsLoadManager.InterstitialAdListener interstitialAdListener) {
        boolean a2 = m.a().a(ksScene, "loadInterstitialAd");
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        ksScene.setAdStyle(13);
        KsAdLoadManager.a();
        KsAdLoadManager.a(new a.C0283a().a(new com.kwad.components.core.j.kwai.b(ksScene)).b(a2).a(new com.kwad.components.core.j.c() { // from class: com.kwad.components.ad.interstitial.e.1
            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(final int i, final String str) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.interstitial.e.1.1
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.e("KsAdInterstitialLoadManager", "loadInterstitialAd onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                        interstitialAdListener.onError(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(final AdResultData adResultData) {
                b bVar;
                az.a(new Runnable() { // from class: com.kwad.components.ad.interstitial.e.1.2
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            interstitialAdListener.onRequestResult(adResultData.getAdTemplateList().size());
                        } catch (Throwable th) {
                            com.kwad.sdk.core.d.b.b(th);
                        }
                    }
                });
                final ArrayList arrayList = new ArrayList();
                int J = com.kwad.sdk.core.config.d.J();
                for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
                    if (adTemplate != null) {
                        if (adTemplate.mAdScene == null) {
                            KsScene ksScene2 = ksScene;
                            if (ksScene2 instanceof SceneImpl) {
                                adTemplate.mAdScene = (SceneImpl) ksScene2;
                            }
                        }
                        if (TextUtils.isEmpty(com.kwad.sdk.core.response.a.a.b(com.kwad.sdk.core.response.a.d.i(adTemplate)))) {
                            bVar = new b(ksScene, adTemplate);
                        } else if (f.a(adTemplate, J)) {
                            bVar = new b(ksScene, adTemplate);
                        }
                        arrayList.add(bVar);
                    }
                }
                if (arrayList.size() == 0) {
                    a(com.kwad.sdk.core.network.f.f.p, com.kwad.sdk.core.network.f.f.q);
                } else {
                    az.a(new Runnable() { // from class: com.kwad.components.ad.interstitial.e.1.3
                        {
                            AnonymousClass1.this = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            interstitialAdListener.onInterstitialAdLoad(arrayList);
                            KsAdLoadManager.a();
                            KsAdLoadManager.a(adResultData, elapsedRealtime);
                        }
                    });
                }
            }
        }).a());
    }
}

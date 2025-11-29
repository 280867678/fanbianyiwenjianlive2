package com.kwad.components.ad.reward;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.core.j.kwai.a;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.az;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class g {
    public static void a(final KsScene ksScene, final KsLoadManager.RewardVideoAdListener rewardVideoAdListener) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        com.kwad.components.ad.reward.monitor.a.a(true, elapsedRealtime);
        boolean a2 = com.kwad.components.core.l.m.a().a(ksScene, "loadRewardVideoAd");
        ksScene.setAdStyle(2);
        KsAdLoadManager.a();
        KsAdLoadManager.a(new a.C0283a().a(new com.kwad.components.core.j.kwai.b(ksScene)).b(a2).a(new com.kwad.components.core.j.c() { // from class: com.kwad.components.ad.reward.g.1
            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(final int i, final String str) {
                com.kwad.components.ad.reward.monitor.a.a(true, i, str);
                az.a(new Runnable() { // from class: com.kwad.components.ad.reward.g.1.1
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.a("KsAdRewardLoadManager", "onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                        rewardVideoAdListener.onError(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.b
            public final void a(AdResultData adResultData, boolean z) {
                List<AdTemplate> b2 = g.b(ksScene, adResultData.getProceedTemplateList());
                if (b2.isEmpty()) {
                    a(com.kwad.sdk.core.network.f.f.p, com.kwad.sdk.core.network.f.f.q);
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                final ArrayList<KsRewardVideoAd> arrayList = new ArrayList();
                for (AdTemplate adTemplate : b2) {
                    arrayList.add(new h(adTemplate));
                    adTemplate.mLoadDataTime = elapsedRealtime2;
                    adTemplate.mLoadFromCache = z;
                }
                com.kwad.components.ad.reward.monitor.a.a(true, (AdTemplate) b2.get(0), b2.size(), elapsedRealtime);
                az.a(new Runnable() { // from class: com.kwad.components.ad.reward.g.1.2
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            rewardVideoAdListener.onRewardVideoResult(arrayList);
                        } catch (Throwable unused) {
                        }
                        try {
                            com.kwad.sdk.utils.q.a((Object) rewardVideoAdListener, "onRequestResult", Integer.valueOf(arrayList.size()));
                        } catch (Throwable unused2) {
                        }
                    }
                });
                final ArrayList arrayList2 = new ArrayList();
                boolean z2 = false;
                for (KsRewardVideoAd ksRewardVideoAd : arrayList) {
                    AdTemplate a3 = ((h) ksRewardVideoAd).a();
                    if (com.kwad.sdk.core.response.a.a.aB(com.kwad.sdk.core.response.a.d.i(a3))) {
                        arrayList2.add(ksRewardVideoAd);
                        z2 = true;
                    } else if (com.kwad.components.ad.b.a.a(a3, true)) {
                        arrayList2.add(ksRewardVideoAd);
                    }
                }
                if (!z2 && arrayList2.isEmpty()) {
                    a(com.kwad.sdk.core.network.f.g.p, com.kwad.sdk.core.network.f.g.q);
                    return;
                }
                com.kwad.components.ad.reward.monitor.a.b(true, (AdTemplate) b2.get(0), b2.size(), elapsedRealtime);
                az.a(new Runnable() { // from class: com.kwad.components.ad.reward.g.1.3
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        rewardVideoAdListener.onRewardVideoAdLoad(arrayList2);
                    }
                });
            }
        }).a());
    }

    public static List<AdTemplate> b(KsScene ksScene, List<AdTemplate> list) {
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        for (AdTemplate adTemplate : list) {
            if (adTemplate != null) {
                if (adTemplate.mAdScene == null && (ksScene instanceof SceneImpl)) {
                    adTemplate.mAdScene = (SceneImpl) ksScene;
                }
                AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
                if (com.kwad.sdk.core.response.a.a.aB(i) || !TextUtils.isEmpty(com.kwad.sdk.core.response.a.a.b(i))) {
                    arrayList.add(adTemplate);
                }
            }
        }
        return arrayList;
    }
}

package com.kwad.components.ad.fullscreen;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.core.j.kwai.a;
import com.kwad.components.core.l.m;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.network.f;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.az;
import com.kwad.sdk.utils.q;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class c {
    public static void a(final KsScene ksScene, final KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        com.kwad.components.ad.reward.monitor.a.a(false, elapsedRealtime);
        boolean a2 = m.a().a(ksScene, "loadFullScreenVideoAd");
        ksScene.setAdStyle(3);
        KsAdLoadManager.a();
        KsAdLoadManager.a(new a.C0283a().a(new com.kwad.components.core.j.kwai.b(ksScene)).b(a2).a(new com.kwad.components.core.j.c() { // from class: com.kwad.components.ad.fullscreen.c.1
            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(final int i, final String str) {
                com.kwad.components.ad.reward.monitor.a.a(false, i, str);
                az.a(new Runnable() { // from class: com.kwad.components.ad.fullscreen.c.1.1
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.a("KsAdFullScreenLoadManager", "onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                        fullScreenVideoAdListener.onError(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.b
            public final void a(AdResultData adResultData, boolean z) {
                List<AdTemplate> b2 = c.b(ksScene, adResultData.getAdTemplateList());
                if (b2.isEmpty()) {
                    a(f.f.p, f.f.q);
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                final ArrayList<KsFullScreenVideoAd> arrayList = new ArrayList();
                for (AdTemplate adTemplate : b2) {
                    arrayList.add(new d(adTemplate));
                    adTemplate.mLoadDataTime = elapsedRealtime2;
                    adTemplate.mLoadFromCache = z;
                }
                com.kwad.components.ad.reward.monitor.a.a(false, (AdTemplate) b2.get(0), b2.size(), elapsedRealtime);
                az.a(new Runnable() { // from class: com.kwad.components.ad.fullscreen.c.1.2
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            fullScreenVideoAdListener.onFullScreenVideoResult(arrayList);
                        } catch (Throwable unused) {
                        }
                        try {
                            q.a((Object) fullScreenVideoAdListener, "onRequestResult", Integer.valueOf(arrayList.size()));
                        } catch (Throwable unused2) {
                        }
                    }
                });
                ArrayList arrayList2 = new ArrayList();
                for (KsFullScreenVideoAd ksFullScreenVideoAd : arrayList) {
                    if (com.kwad.components.ad.b.a.a(((d) ksFullScreenVideoAd).a(), false)) {
                        arrayList2.add(ksFullScreenVideoAd);
                    }
                }
                if (arrayList2.isEmpty()) {
                    a(f.g.p, f.g.q);
                    return;
                }
                com.kwad.components.ad.reward.monitor.a.b(false, (AdTemplate) b2.get(0), b2.size(), elapsedRealtime);
                az.a(new Runnable() { // from class: com.kwad.components.ad.fullscreen.c.1.3
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        fullScreenVideoAdListener.onFullScreenVideoAdLoad(arrayList);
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
                if (!TextUtils.isEmpty(com.kwad.sdk.core.response.a.a.b(com.kwad.sdk.core.response.a.d.i(adTemplate)))) {
                    arrayList.add(adTemplate);
                }
            }
        }
        return arrayList;
    }
}

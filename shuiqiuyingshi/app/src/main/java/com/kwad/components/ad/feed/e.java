package com.kwad.components.ad.feed;

import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.ad.feed.d;
import com.kwad.components.core.j.kwai.a;
import com.kwad.components.core.l.m;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.components.model.FeedType;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.network.f;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.az;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class e {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.ad.feed.e$1 */
    /* loaded from: classes6.dex */
    public static class AnonymousClass1 extends com.kwad.components.core.j.c {

        /* renamed from: a */
        final /* synthetic */ KsLoadManager.FeedAdListener f1581a;

        /* renamed from: b */
        final /* synthetic */ KsScene f1582b;
        final /* synthetic */ boolean c;

        AnonymousClass1(KsLoadManager.FeedAdListener feedAdListener, KsScene ksScene, boolean z) {
            this.f1581a = feedAdListener;
            this.f1582b = ksScene;
            this.c = z;
        }

        @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
        public final void a(final int i, final String str) {
            az.a(new Runnable() { // from class: com.kwad.components.ad.feed.e.1.1
                {
                    AnonymousClass1.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.kwad.sdk.core.d.b.a("KsAdFeedLoadManager", "loadFeedAd onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                    AnonymousClass1.this.f1581a.onError(i, str);
                }
            });
        }

        @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
        public final void a(AdResultData adResultData) {
            final ArrayList arrayList = new ArrayList();
            com.kwad.sdk.core.d.b.a("KsAdFeedLoadManager", "loadFeedAd onSuccess:" + adResultData.getAdTemplateList().size());
            String str = null;
            for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
                if (adTemplate != null) {
                    AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
                    if (!FeedType.checkTypeValid(adTemplate)) {
                        str = String.format("(模板不匹配materialType:%s_feedType:%s)", Integer.valueOf(com.kwad.sdk.core.response.a.a.Y(i)), FeedType.fromInt(adTemplate.type));
                    } else {
                        KsScene ksScene = this.f1582b;
                        if (ksScene instanceof SceneImpl) {
                            adTemplate.mAdScene = (SceneImpl) ksScene;
                        }
                        arrayList.add(new d(adTemplate, this.f1582b.getWidth(), this.c));
                    }
                }
            }
            com.kwad.sdk.core.d.b.a("KsAdFeedLoadManager", "loadFeedAd onSuccess:" + arrayList.size());
            if (!arrayList.isEmpty()) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.feed.e.1.2
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int size = arrayList.size();
                        com.kwad.sdk.core.d.b.a("KsAdFeedLoadManager", "mHandler " + size);
                        if (size == 0) {
                            AnonymousClass1.this.f1581a.onFeedAdLoad(arrayList);
                            return;
                        }
                        final d.a aVar = new d.a(size);
                        for (KsFeedAd ksFeedAd : arrayList) {
                            final d dVar = (d) ksFeedAd;
                            com.kwad.sdk.core.d.b.a("KsAdFeedLoadManager", "ksFeedAd " + ksFeedAd);
                            dVar.a(new d.b() { // from class: com.kwad.components.ad.feed.e.1.2.1
                                {
                                    AnonymousClass2.this = this;
                                }

                                @Override // com.kwad.components.ad.feed.d.b
                                public final void a() {
                                    com.kwad.sdk.core.d.b.a("KsAdFeedLoadManager", "ksFeedAd onLoadFinished" + dVar + " cnt: " + aVar.a());
                                    if (aVar.b()) {
                                        AnonymousClass1.this.f1581a.onFeedAdLoad(arrayList);
                                    }
                                }
                            });
                        }
                    }
                });
                return;
            }
            int i2 = f.f.p;
            a(i2, f.f.q + str);
            com.kwad.sdk.core.d.b.a("KsAdFeedLoadManager", "loadFeedAd onError");
        }
    }

    public static void a(KsScene ksScene, KsLoadManager.FeedAdListener feedAdListener, boolean z) {
        boolean a2 = m.a().a(ksScene, "loadConfigFeedAd");
        ksScene.setAdStyle(1);
        KsAdLoadManager.a();
        KsAdLoadManager.a(new a.C0283a().a(new com.kwad.components.core.j.kwai.b(ksScene)).b(a2).a(new AnonymousClass1(feedAdListener, ksScene, z)).a());
    }
}

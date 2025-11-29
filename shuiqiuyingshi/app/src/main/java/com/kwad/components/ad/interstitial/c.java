package com.kwad.components.ad.interstitial;

import android.os.SystemClock;
import com.kwad.components.core.j.f;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.core.network.BaseResultData;
import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.m;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.az;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f1754a;

    /* renamed from: b  reason: collision with root package name */
    private l<com.kwad.components.core.j.a, AdResultData> f1755b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.ad.interstitial.c$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 extends f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SceneImpl f1756a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f1757b;
        final /* synthetic */ long c;

        AnonymousClass1(SceneImpl sceneImpl, b bVar, long j) {
            this.f1756a = sceneImpl;
            this.f1757b = bVar;
            this.c = j;
        }

        @Override // com.kwad.components.core.j.g
        public final void a(final int i, final String str) {
            az.a(new Runnable() { // from class: com.kwad.components.ad.interstitial.c.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    com.kwad.sdk.core.d.b.e("InterstitialAggregateDataFetcher", "loadAggregationAd onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                }
            });
        }

        @Override // com.kwad.components.core.j.g
        public final void a(final AdResultData adResultData) {
            az.a(new Runnable() { // from class: com.kwad.components.ad.interstitial.c.1.2
                @Override // java.lang.Runnable
                public final void run() {
                    final ArrayList arrayList = new ArrayList();
                    for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
                        if (adTemplate != null) {
                            if (adTemplate.mAdScene == null) {
                                adTemplate.mAdScene = AnonymousClass1.this.f1756a;
                            }
                            arrayList.add(adTemplate);
                        }
                    }
                    az.a(new Runnable() { // from class: com.kwad.components.ad.interstitial.c.1.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass1.this.f1757b.a(arrayList);
                            c cVar = c.this;
                            c.a(adResultData, AnonymousClass1.this.c);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static c f1768a = new c((byte) 0);
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(List<AdTemplate> list);
    }

    private c() {
        this.f1754a = false;
    }

    /* synthetic */ c(byte b2) {
        this();
    }

    public static c a() {
        return a.f1768a;
    }

    private void a(final com.kwad.components.core.j.kwai.b bVar, final f fVar) {
        l<com.kwad.components.core.j.a, AdResultData> lVar = new l<com.kwad.components.core.j.a, AdResultData>() { // from class: com.kwad.components.ad.interstitial.c.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            /* renamed from: a */
            public com.kwad.components.core.j.a mo2341createRequest() {
                return new com.kwad.components.core.j.a(bVar);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.l
            /* renamed from: a */
            public AdResultData mo2342parseData(String str) {
                JSONObject jSONObject = new JSONObject(str);
                AdResultData adResultData = new AdResultData(bVar.f2586a);
                adResultData.parseJson(jSONObject);
                return adResultData;
            }
        };
        this.f1755b = lVar;
        lVar.request(new m<com.kwad.components.core.j.a, AdResultData>() { // from class: com.kwad.components.ad.interstitial.c.3
            private void a(int i, String str) {
                c.this.f1754a = false;
                fVar.a(i, str);
            }

            private void a(AdResultData adResultData) {
                c.this.f1754a = false;
                if (adResultData.isAdResultDataEmpty()) {
                    fVar.a(com.kwad.sdk.core.network.f.f.p, com.kwad.sdk.core.network.f.f.q);
                } else {
                    fVar.a(adResultData);
                }
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onError(g gVar, int i, String str) {
                a(i, str);
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onSuccess(g gVar, BaseResultData baseResultData) {
                a((AdResultData) baseResultData);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(AdResultData adResultData, long j) {
        AdTemplate adTemplate;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (adResultData.getAdTemplateList().size() <= 0 || (adTemplate = adResultData.getAdTemplateList().get(0)) == null) {
            return;
        }
        com.kwad.components.core.i.a.a().a(adTemplate, elapsedRealtime - j);
    }

    public final void a(int i, int i2, SceneImpl sceneImpl, b bVar) {
        if (this.f1754a) {
            return;
        }
        SceneImpl m2347clone = sceneImpl.m2347clone();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        m2347clone.setAdStyle(16);
        m2347clone.setAdNum(i2);
        a(new com.kwad.components.core.j.kwai.b(m2347clone), new AnonymousClass1(sceneImpl, bVar, elapsedRealtime));
    }

    public final void b() {
        l<com.kwad.components.core.j.a, AdResultData> lVar = this.f1755b;
        if (lVar != null) {
            lVar.cancel();
        }
    }
}

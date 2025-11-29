package com.kwad.components.ad.reward;

import android.os.SystemClock;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.core.network.BaseResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.az;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static int f1893a = 12;

    /* renamed from: b  reason: collision with root package name */
    private static int f1894b = 4;

    /* loaded from: classes6.dex */
    public interface a {
        void a(int i);

        void a(String str);

        void a(List<com.kwad.components.ad.reward.b.b> list);
    }

    private static void a(int i, int i2, SceneImpl sceneImpl, final int i3, final a aVar) {
        SceneImpl m2347clone = sceneImpl.m2347clone();
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        m2347clone.setAdStyle(i);
        m2347clone.setAdNum(i2);
        a(new com.kwad.components.core.j.kwai.b(m2347clone), null, false, true, new com.kwad.components.core.j.f() { // from class: com.kwad.components.ad.reward.f.1
            @Override // com.kwad.components.core.j.g
            public final void a(final int i4, final String str) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.reward.f.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.e("RefluxAdLoadManager", "loadInnerAd onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i4), str));
                        a.this.a(str);
                    }
                });
            }

            @Override // com.kwad.components.core.j.g
            public final void a(final AdResultData adResultData) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.reward.f.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            a.this.a(adResultData.getAdTemplateList().size());
                        } catch (Throwable th) {
                            com.kwad.sdk.core.d.b.b(th);
                        }
                    }
                });
                az.a(new Runnable() { // from class: com.kwad.components.ad.reward.f.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.a(f.b(adResultData.getAdTemplateList(), i3));
                        f.b(adResultData, elapsedRealtime);
                    }
                });
            }
        }, false);
    }

    private static void a(final com.kwad.components.core.j.kwai.b bVar, List<String> list, boolean z, boolean z2, final com.kwad.components.core.j.f fVar, boolean z3) {
        new com.kwad.sdk.core.network.l<com.kwad.components.core.j.a, AdResultData>() { // from class: com.kwad.components.ad.reward.f.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            /* renamed from: a */
            public com.kwad.components.core.j.a mo2341createRequest() {
                com.kwad.components.core.j.a aVar = new com.kwad.components.core.j.a(com.kwad.components.core.j.kwai.b.this, r2, r3, null);
                aVar.a(r4 ? 1 : 0);
                return aVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.l
            /* renamed from: a */
            public AdResultData mo2342parseData(String str) {
                JSONObject jSONObject = new JSONObject(str);
                AdResultData adResultData = new AdResultData(com.kwad.components.core.j.kwai.b.this.f2586a);
                adResultData.parseJson(jSONObject);
                return adResultData;
            }
        }.request(new com.kwad.sdk.core.network.m<com.kwad.components.core.j.a, AdResultData>() { // from class: com.kwad.components.ad.reward.f.3
            private void a(int i, String str) {
                fVar.a(i, str);
            }

            private void a(AdResultData adResultData) {
                if (!adResultData.isAdResultDataEmpty() || r1) {
                    fVar.a(adResultData);
                } else {
                    fVar.a(com.kwad.sdk.core.network.f.f.p, com.kwad.sdk.core.network.f.f.q);
                }
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onError(com.kwad.sdk.core.network.g gVar, int i, String str) {
                a(i, str);
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onSuccess(com.kwad.sdk.core.network.g gVar, BaseResultData baseResultData) {
                a((AdResultData) baseResultData);
            }
        });
    }

    public static void a(SceneImpl sceneImpl, a aVar) {
        a(11, f1893a, sceneImpl, com.kwad.components.ad.reward.b.d.c, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<com.kwad.components.ad.reward.b.b> b(List<AdTemplate> list, int i) {
        ArrayList arrayList = new ArrayList();
        for (AdTemplate adTemplate : list) {
            arrayList.add(new com.kwad.components.ad.reward.b.b(adTemplate, i));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(AdResultData adResultData, long j) {
        AdTemplate adTemplate;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (adResultData.getAdTemplateList().size() <= 0 || (adTemplate = adResultData.getAdTemplateList().get(0)) == null) {
            return;
        }
        com.kwad.components.core.i.a.a().a(adTemplate, elapsedRealtime - j);
    }

    public static void b(SceneImpl sceneImpl, a aVar) {
        a(15, f1894b, sceneImpl, com.kwad.components.ad.reward.b.d.f1881b, aVar);
    }
}

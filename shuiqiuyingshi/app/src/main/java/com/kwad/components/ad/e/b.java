package com.kwad.components.ad.e;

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
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {
    public static void a(KsScene ksScene, final KsLoadManager.NativeAdListener nativeAdListener) {
        boolean a2 = m.a().a(ksScene, "loadNativeAd");
        ksScene.setAdStyle(10000);
        KsAdLoadManager.a();
        KsAdLoadManager.a(new a.C0283a().a(new com.kwad.components.core.j.kwai.b(ksScene)).b(a2).a(new com.kwad.components.core.j.c() { // from class: com.kwad.components.ad.e.b.1
            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(final int i, final String str) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.e.b.1.1
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.a("KsAdNativeLoadManager", "loadNativeAd onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                        nativeAdListener.onError(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(AdResultData adResultData) {
                final ArrayList arrayList = new ArrayList();
                for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
                    if (adTemplate != null) {
                        arrayList.add(new c(adTemplate));
                    }
                }
                az.a(new Runnable() { // from class: com.kwad.components.ad.e.b.1.2
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        nativeAdListener.onNativeAdLoad(arrayList);
                    }
                });
            }
        }).a());
    }

    public static void a(String str, final KsLoadManager.NativeAdListener nativeAdListener) {
        if (!m.a().a((KsScene) null, "loadNativeAdByJson") || m.a().b() != 1) {
            if (TextUtils.isEmpty(str)) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.e.b.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.e("KsAdNativeLoadManager", "method parseJson params jsonResult is empty");
                        nativeAdListener.onError(f.f.p, f.f.q);
                    }
                });
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                final AdResultData adResultData = new AdResultData();
                adResultData.parseJson(jSONObject);
                if (adResultData.result != 1) {
                    az.a(new Runnable() { // from class: com.kwad.components.ad.e.b.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.kwad.sdk.core.d.b.e("KsAdNativeLoadManager", "loadNativeAd onError:" + String.format("%s__%s", Integer.valueOf(adResultData.result), adResultData.errorMsg));
                            nativeAdListener.onError(adResultData.result, adResultData.errorMsg);
                        }
                    });
                } else if (adResultData.isAdResultDataEmpty()) {
                    az.a(new Runnable() { // from class: com.kwad.components.ad.e.b.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            nativeAdListener.onError(f.f.p, f.f.q);
                        }
                    });
                } else {
                    final ArrayList arrayList = new ArrayList();
                    for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
                        if (adTemplate != null) {
                            arrayList.add(new c(adTemplate));
                        }
                    }
                    az.a(new Runnable() { // from class: com.kwad.components.ad.e.b.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            nativeAdListener.onNativeAdLoad(arrayList);
                        }
                    });
                }
            } catch (JSONException e) {
                com.kwad.sdk.core.d.b.a(e);
                nativeAdListener.onError(f.e.p, f.e.q);
            }
        }
    }
}

package com.kwad.components.ad.adbit;

import android.text.TextUtils;
import com.kwad.components.core.j.kwai.a;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.network.BaseResultData;
import com.kwad.sdk.core.network.f;
import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.m;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c {
    private static <T extends com.kwad.components.core.j.a> T a(com.kwad.sdk.d.b<T> bVar) {
        return bVar.a();
    }

    private static AdTemplate a(AdBitResultData adBitResultData, long j) {
        for (AdTemplate adTemplate : adBitResultData.getAdTemplateList()) {
            if (adTemplate != null && j == d.t(adTemplate)) {
                return adTemplate;
            }
        }
        return null;
    }

    public static String a(KsScene ksScene) {
        final com.kwad.components.core.j.kwai.a a2 = new a.C0283a().a(new com.kwad.components.core.j.kwai.b(ksScene)).a(new com.kwad.components.core.j.c()).a();
        b bVar = (b) a(new com.kwad.sdk.d.b<b>() { // from class: com.kwad.components.ad.adbit.c.1
            @Override // com.kwad.sdk.d.b
            /* renamed from: b */
            public b a() {
                return new b(a2);
            }
        });
        return new a(bVar.getBody(), bVar.getHeader()).a();
    }

    public static List<AdTemplate> a(AdBitResultData adBitResultData) {
        AdTemplate a2;
        ArrayList arrayList = new ArrayList();
        for (AdBid adBid : adBitResultData.adBidList) {
            if (adBid != null && adBid.bidEcpm > 0 && adBid.creativeId > 0 && (a2 = a(adBitResultData, adBid.creativeId)) != null) {
                a2.mBidEcpm = adBid.bidEcpm;
                arrayList.add(a2);
            }
        }
        return arrayList;
    }

    private static void a(String str, com.kwad.components.core.j.kwai.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            AdBitResultData adBitResultData = new AdBitResultData(aVar.f2582a.f2586a);
            adBitResultData.parseJson(jSONObject);
            List<String> b2 = b(adBitResultData);
            if (b2.isEmpty()) {
                com.kwad.components.core.j.kwai.a.a(aVar, f.f.p, f.f.q, false);
            } else {
                a(b2, adBitResultData, aVar);
            }
        } catch (Exception e) {
            com.kwad.components.core.j.kwai.a.a(aVar, f.e.p, f.e.q, false);
            com.kwad.sdk.core.d.b.b(e);
        }
    }

    private static void a(final List<String> list, final AdBitResultData adBitResultData, final com.kwad.components.core.j.kwai.a aVar) {
        new l<com.kwad.components.ad.kwai.b, AdBitResultData>() { // from class: com.kwad.components.ad.adbit.c.4
            @Override // com.kwad.sdk.core.network.l
            /* renamed from: a */
            public AdBitResultData mo2342parseData(String str) {
                JSONObject jSONObject = new JSONObject(str);
                AdBitResultData adBitResultData2 = new AdBitResultData(aVar.f2582a.f2586a);
                adBitResultData2.parseJson(jSONObject);
                return adBitResultData2;
            }

            @Override // com.kwad.sdk.core.network.a
            /* renamed from: a */
            public com.kwad.components.ad.kwai.b mo2341createRequest() {
                return new com.kwad.components.ad.kwai.b(adBitResultData.adxId, list);
            }
        }.request(new m<com.kwad.components.ad.kwai.b, AdBitResultData>() { // from class: com.kwad.components.ad.adbit.c.5
            private void a(int i, String str) {
                com.kwad.components.core.j.kwai.a.a(aVar, i, str, false);
            }

            private void a(AdBitResultData adBitResultData2) {
                adBitResultData2.setAdTemplateList(c.b(adBitResultData, adBitResultData2));
                if (adBitResultData2.isAdResultDataEmpty()) {
                    com.kwad.components.core.j.kwai.a.a(aVar, f.f.p, f.f.q, false);
                    return;
                }
                AdTemplate adTemplate = adBitResultData2.getAdTemplateList().get(0);
                int i = aVar.f2582a.f2586a.adStyle;
                if (i == 10000 || i == d.c(adTemplate)) {
                    com.kwad.components.core.j.kwai.a.a(aVar, adBitResultData2, false);
                } else {
                    com.kwad.components.core.j.kwai.a.a(aVar, f.j.p, f.j.q, false);
                }
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onError(g gVar, int i, String str) {
                a(i, str);
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onSuccess(g gVar, BaseResultData baseResultData) {
                a((AdBitResultData) baseResultData);
            }
        });
    }

    public static boolean a(final com.kwad.components.core.j.kwai.a aVar) {
        String bidResponseV2 = aVar.f2582a.f2586a.getBidResponseV2();
        if (!TextUtils.isEmpty(bidResponseV2)) {
            a(bidResponseV2, aVar);
            return true;
        }
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        final String bidResponse = aVar.f2582a.f2586a.getBidResponse();
        if (TextUtils.isEmpty(bidResponse)) {
            return false;
        }
        com.kwad.sdk.core.threads.b.g().submit(new Runnable() { // from class: com.kwad.components.ad.adbit.c.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JSONObject jSONObject = new JSONObject(bidResponse);
                    AdBitResultData adBitResultData = new AdBitResultData(aVar.f2582a.f2586a);
                    adBitResultData.parseJson(jSONObject);
                    adBitResultData.setAdTemplateList(c.a(adBitResultData));
                    if (adBitResultData.isAdResultDataEmpty()) {
                        com.kwad.components.core.j.kwai.a.a(aVar, f.f.p, f.f.q, true);
                        return;
                    }
                    AdTemplate adTemplate = adBitResultData.getAdTemplateList().get(0);
                    int adStyle = aVar.f2582a.f2586a.getAdStyle();
                    if (adStyle == 10000 || adStyle == d.c(adTemplate)) {
                        com.kwad.components.core.j.kwai.a.a(aVar, adBitResultData, true);
                    } else {
                        com.kwad.components.core.j.kwai.a.a(aVar, f.j.p, f.j.q, true);
                    }
                } catch (Exception e) {
                    com.kwad.components.core.j.kwai.a.a(aVar, f.e.p, f.e.q, true);
                    com.kwad.sdk.core.d.b.b(e);
                }
            }
        });
        return true;
    }

    public static String b(KsScene ksScene) {
        final com.kwad.components.core.j.kwai.a a2 = new a.C0283a().a(new com.kwad.components.core.j.kwai.b(ksScene)).a(new com.kwad.components.core.j.c()).a();
        com.kwad.components.ad.kwai.a aVar = (com.kwad.components.ad.kwai.a) a(new com.kwad.sdk.d.b<com.kwad.components.ad.kwai.a>() { // from class: com.kwad.components.ad.adbit.c.2
            @Override // com.kwad.sdk.d.b
            /* renamed from: b */
            public com.kwad.components.ad.kwai.a a() {
                return new com.kwad.components.ad.kwai.a(a2);
            }
        });
        return new a(aVar.getBody(), aVar.getHeader()).a();
    }

    private static List<String> b(AdBitResultData adBitResultData) {
        ArrayList arrayList = new ArrayList();
        for (AdBid adBid : adBitResultData.adBidList) {
            if (adBid != null && adBid.bidEcpm > 0 && adBid.creativeId > 0) {
                arrayList.add(adBid.materialId);
            }
        }
        return arrayList;
    }

    public static List<AdTemplate> b(AdBitResultData adBitResultData, AdBitResultData adBitResultData2) {
        AdTemplate a2;
        ArrayList arrayList = new ArrayList();
        for (AdBid adBid : adBitResultData.adBidList) {
            if (adBid != null && adBid.bidEcpm > 0 && adBid.creativeId > 0 && (a2 = a(adBitResultData2, adBid.creativeId)) != null) {
                a2.mBidEcpm = adBid.bidEcpm;
                arrayList.add(a2);
            }
        }
        return arrayList;
    }
}

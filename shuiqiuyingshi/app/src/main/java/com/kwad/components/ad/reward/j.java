package com.kwad.components.ad.reward;

import android.text.TextUtils;
import com.kwad.sdk.core.network.BaseResultData;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f2022a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.sdk.core.network.l<k, BaseResultData> f2023b;

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static j f2028a = new j((byte) 0);
    }

    private j() {
        this.f2022a = false;
    }

    /* synthetic */ j(byte b2) {
        this();
    }

    public static j a() {
        return a.f2028a;
    }

    private void b(final AdTemplate adTemplate) {
        if (this.f2022a) {
            return;
        }
        this.f2022a = true;
        com.kwad.sdk.core.network.l<k, BaseResultData> lVar = new com.kwad.sdk.core.network.l<k, BaseResultData>() { // from class: com.kwad.components.ad.reward.j.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            /* renamed from: a */
            public k mo2341createRequest() {
                return new k(adTemplate);
            }

            @Override // com.kwad.sdk.core.network.l
            /* renamed from: parseData */
            public final BaseResultData mo2342parseData(String str) {
                BaseResultData baseResultData = new BaseResultData() { // from class: com.kwad.components.ad.reward.RewardCallbackVerifyHelper$1$1
                };
                if (!TextUtils.isEmpty(str)) {
                    try {
                        baseResultData.parseJson(new JSONObject(str));
                    } catch (Throwable th) {
                        com.kwad.sdk.core.d.b.a(th);
                    }
                }
                return baseResultData;
            }
        };
        this.f2023b = lVar;
        lVar.request(new com.kwad.sdk.core.network.m<k, BaseResultData>() { // from class: com.kwad.components.ad.reward.j.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            /* renamed from: a */
            public void onError(k kVar, int i, String str) {
                super.onError(kVar, i, str);
                j.this.f2022a = false;
                com.kwad.components.core.i.a.a().b(adTemplate, 1, str);
                com.kwad.sdk.core.d.b.c("RewardCallbackVerifyHelper", "callbackUrlInfo verify failed");
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            /* renamed from: a */
            public void onSuccess(k kVar, BaseResultData baseResultData) {
                super.onSuccess(kVar, baseResultData);
                j.this.f2022a = false;
                com.kwad.components.core.i.a.a().b(adTemplate, 0, "success");
                com.kwad.sdk.core.d.b.c("RewardCallbackVerifyHelper", "callbackUrlInfo verify success");
            }
        });
    }

    public final void a(AdTemplate adTemplate) {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        if (!TextUtils.isEmpty(com.kwad.sdk.core.response.a.a.av(i))) {
            b(adTemplate);
        } else {
            s.a(adTemplate, i);
        }
    }

    public final void b() {
        com.kwad.sdk.core.network.l<k, BaseResultData> lVar = this.f2023b;
        if (lVar != null) {
            lVar.cancel();
        }
    }
}

package com.kwad.components.ad.reward;

import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.at;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class s {

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f2281a;

        /* renamed from: b  reason: collision with root package name */
        private String f2282b;

        public a(String str) {
            JSONObject jSONObject;
            this.f2282b = "-";
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                th.printStackTrace();
                this.f2281a = false;
                this.f2282b = "数据解析失败";
                jSONObject = null;
            }
            a(jSONObject);
        }

        private void a(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f2281a = jSONObject.optBoolean("isValid");
                this.f2282b = jSONObject.toString();
            }
        }

        public final boolean a() {
            return this.f2281a;
        }
    }

    public static void a(final AdTemplate adTemplate, AdInfo adInfo) {
        final String au = com.kwad.sdk.core.response.a.a.au(adInfo);
        com.kwad.sdk.core.d.b.a("ServerCallbackHandle", "handleRewardVerify callbackUrl: " + au);
        if (!at.a(au)) {
            com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.ad.reward.s.1
                private void a() {
                    com.kwad.components.core.i.a.a().b(adTemplate, 0, "success");
                }

                private void a(String str) {
                    com.kwad.components.core.i.a.a().b(adTemplate, 1, str);
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    try {
                        com.kwad.sdk.core.network.c doGet = KsAdSDKImpl.get().getProxyForHttp().doGet(au, null);
                        if (doGet == null) {
                            str = "Network Error: url invalid";
                        } else if (doGet.f3331a != 200) {
                            a("Network Error: " + doGet.d);
                            return;
                        } else {
                            a aVar = new a(doGet.d);
                            if (aVar.a()) {
                                a();
                                return;
                            }
                            str = aVar.f2282b;
                        }
                        a(str);
                    } catch (Throwable th) {
                        a("Request Error: " + th.getMessage());
                    }
                }
            });
        }
    }
}

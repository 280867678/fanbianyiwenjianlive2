package com.kwad.sdk.collector.kwai;

import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.core.network.d;
import com.kwad.sdk.utils.r;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a extends d {

    /* renamed from: a  reason: collision with root package name */
    private C0306a f3141a;

    /* renamed from: com.kwad.sdk.collector.kwai.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    static class C0306a {

        /* renamed from: a  reason: collision with root package name */
        private List<String> f3142a;

        public C0306a(List<String> list) {
            this.f3142a = list;
        }

        public final JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            r.a(jSONObject, "packageName", this.f3142a);
            return jSONObject;
        }
    }

    public a(List<String> list) {
        C0306a c0306a = new C0306a(list);
        this.f3141a = c0306a;
        putBody("targetAppInfo", c0306a.a());
        putBody("sdkVersion", BuildConfig.VERSION_NAME);
        putBody("sdkVersionCode", BuildConfig.VERSION_CODE);
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.g
    public final String getUrl() {
        return com.kwad.sdk.b.k();
    }
}

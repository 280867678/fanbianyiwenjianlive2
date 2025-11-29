package com.kwad.components.core.j;

import android.content.Context;
import com.kwad.sdk.core.network.BaseResultData;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.m;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.utils.as;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a */
    private static volatile boolean f2580a;

    /* renamed from: b */
    private static volatile boolean f2581b;
    private static volatile boolean c;
    private static Context d;
    private static final List<a> e = new CopyOnWriteArrayList();

    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void a(SdkConfigData sdkConfigData);
    }

    /* loaded from: classes6.dex */
    public static class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.kwad.sdk.core.config.d.a(e.d);
            boolean unused = e.f2581b = true;
            for (a aVar : e.e) {
                if (aVar != null) {
                    aVar.a();
                }
            }
            e.a();
        }
    }

    public static void a() {
        com.kwad.sdk.core.d.b.a("ConfigRequestManager", "load()");
        new l<d, SdkConfigData>() { // from class: com.kwad.components.core.j.e.1
            private static d a() {
                return new d();
            }

            private static SdkConfigData a(String str) {
                as.m(e.d, str);
                JSONObject jSONObject = new JSONObject(str);
                SdkConfigData sdkConfigData = new SdkConfigData();
                sdkConfigData.parseJson(jSONObject);
                try {
                    com.kwad.sdk.core.config.d.e();
                    com.kwad.sdk.core.config.d.d();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.b.a(th);
                }
                return sdkConfigData;
            }

            @Override // com.kwad.sdk.core.network.a
            /* renamed from: createRequest */
            public final /* synthetic */ com.kwad.sdk.core.network.g mo2341createRequest() {
                return a();
            }

            @Override // com.kwad.sdk.core.network.l
            /* renamed from: parseData */
            public final /* synthetic */ SdkConfigData mo2342parseData(String str) {
                return a(str);
            }
        }.request(new m<d, SdkConfigData>() { // from class: com.kwad.components.core.j.e.2
            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            /* renamed from: a */
            public void onStartRequest(d dVar) {
                com.kwad.sdk.core.d.b.a("ConfigRequestManager", "onStartRequest request url = " + dVar.getUrl());
                super.onStartRequest(dVar);
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            /* renamed from: a */
            public void onError(d dVar, int i, String str) {
                super.onError(dVar, i, str);
                com.kwad.sdk.core.d.b.a("ConfigRequestManager", "onError errorCode=" + i + " errorMsg=" + str);
            }

            private static void a(SdkConfigData sdkConfigData) {
                com.kwad.sdk.core.config.b.a(e.d);
                com.kwad.sdk.core.config.d.a(sdkConfigData);
                boolean unused = e.c = true;
                for (a aVar : e.e) {
                    if (aVar != null) {
                        aVar.a(sdkConfigData);
                    }
                }
                if (sdkConfigData != null) {
                    com.kwad.sdk.f.kwai.a.a(sdkConfigData.httpDnsInfo);
                }
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onSuccess(com.kwad.sdk.core.network.g gVar, BaseResultData baseResultData) {
                a((SdkConfigData) baseResultData);
            }
        });
    }

    public static synchronized void a(Context context, a aVar) {
        synchronized (e.class) {
            if (f2580a) {
                com.kwad.sdk.core.d.b.a("ConfigRequestManager", "config request manager has init-ed");
                return;
            }
            f2580a = true;
            d = context;
            e.add(aVar);
            com.kwad.sdk.utils.g.a(new b());
        }
    }

    public static void a(a aVar) {
        e.add(aVar);
        if (f2581b) {
            aVar.a();
        }
        if (c) {
            aVar.a(com.kwad.sdk.core.config.d.G());
        }
    }
}

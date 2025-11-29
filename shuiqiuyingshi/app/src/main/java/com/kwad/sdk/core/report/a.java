package com.kwad.sdk.core.report;

import android.text.TextUtils;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.af;
import com.kwad.sdk.utils.y;
import com.uc.crashsdk.export.LogType;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    private static ExecutorService f3355a = com.kwad.sdk.core.threads.b.f();

    /* renamed from: com.kwad.sdk.core.report.a$a */
    /* loaded from: classes6.dex */
    public static class C0315a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a */
        public int f3361a;

        /* renamed from: b */
        public String f3362b;

        public C0315a(int i, String str) {
            this.f3361a = i;
            this.f3362b = str;
        }
    }

    public static void a(AdTemplate adTemplate) {
        l(adTemplate, 4);
    }

    public static void a(AdTemplate adTemplate, int i) {
        u.b bVar = new u.b();
        bVar.P = 8;
        b(adTemplate, 2, bVar, null);
    }

    public static void a(AdTemplate adTemplate, int i, int i2) {
        u.b bVar = new u.b();
        bVar.x = i;
        bVar.P = i2;
        b(adTemplate, 323, bVar, null);
    }

    public static void a(AdTemplate adTemplate, int i, int i2, int i3) {
        u.b bVar = new u.b();
        bVar.e = 114;
        bVar.t = i2;
        bVar.u = i3;
        b(adTemplate, 141, bVar, null);
    }

    public static void a(AdTemplate adTemplate, int i, long j, int i2, JSONObject jSONObject) {
        u.b bVar = new u.b();
        bVar.D = j;
        bVar.E = i2;
        bVar.d = i;
        b(adTemplate, 3, bVar, null);
    }

    public static void a(AdTemplate adTemplate, int i, AdExposureFailedReason adExposureFailedReason) {
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4) {
            u.b bVar = new u.b();
            bVar.f = i;
            if (adExposureFailedReason != null) {
                bVar.g = adExposureFailedReason.winEcpm;
            }
            b(adTemplate, 809, bVar, null);
        }
    }

    public static void a(AdTemplate adTemplate, int i, u.b bVar) {
        if (bVar == null) {
            bVar = new u.b();
        }
        bVar.k = i;
        b(adTemplate, 320, bVar, null);
    }

    public static void a(AdTemplate adTemplate, int i, u.b bVar, JSONObject jSONObject) {
        bVar.e = i;
        b(adTemplate, 140, bVar, null);
    }

    @Deprecated
    public static void a(AdTemplate adTemplate, int i, y.a aVar) {
        u.b bVar = new u.b();
        bVar.c = i;
        if (aVar != null) {
            bVar.i = aVar;
        }
        a(adTemplate, bVar, (JSONObject) null);
    }

    @Deprecated
    public static void a(AdTemplate adTemplate, int i, y.a aVar, JSONObject jSONObject) {
        u.b bVar = new u.b();
        bVar.c = i;
        bVar.i = aVar;
        a(adTemplate, bVar, jSONObject);
    }

    @Deprecated
    public static void a(AdTemplate adTemplate, int i, JSONObject jSONObject) {
        u.b bVar = new u.b();
        bVar.d = i;
        b(adTemplate, 3, bVar, jSONObject);
    }

    public static void a(AdTemplate adTemplate, int i, JSONObject jSONObject, String str) {
        u.b bVar = new u.b();
        bVar.j = str;
        b(adTemplate, i, bVar, jSONObject);
    }

    public static void a(AdTemplate adTemplate, C0315a c0315a) {
        u.b bVar = new u.b();
        bVar.o = c0315a.toJson().toString();
        b(adTemplate, 40, bVar, null);
    }

    public static void a(AdTemplate adTemplate, f fVar) {
        b(adTemplate, 141, fVar != null ? fVar.a() : null, null);
    }

    public static void a(AdTemplate adTemplate, f fVar, JSONObject jSONObject) {
        a(adTemplate, fVar != null ? fVar.a() : null, jSONObject);
    }

    public static void a(AdTemplate adTemplate, u.b bVar) {
        b(adTemplate, 50, bVar, null);
    }

    public static void a(AdTemplate adTemplate, u.b bVar, JSONObject jSONObject) {
        if (bVar != null && adTemplate.fromCache) {
            bVar.a(g.a(adTemplate));
        }
        b(adTemplate, 2, bVar, jSONObject);
    }

    public static void a(AdTemplate adTemplate, JSONObject jSONObject) {
        e(adTemplate, 601, jSONObject);
    }

    public static void a(AdTemplate adTemplate, JSONObject jSONObject, f fVar) {
        if (adTemplate.mPvReported) {
            return;
        }
        adTemplate.mPvReported = true;
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        if (fVar == null) {
            fVar = new f();
        }
        u.b a2 = fVar.a();
        if (adTemplate.fromCache) {
            a2.a(g.a(adTemplate));
        }
        a2.y = a(i) ? 1 : 0;
        b(adTemplate, 1, a2, jSONObject);
    }

    private static boolean a(AdInfo adInfo) {
        com.kwad.sdk.service.kwai.d dVar = (com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class);
        if (dVar == null) {
            return false;
        }
        String C = com.kwad.sdk.core.response.a.a.C(adInfo);
        if (!TextUtils.isEmpty(C)) {
            return af.a(dVar.a(), C);
        }
        return false;
    }

    public static void b(AdTemplate adTemplate) {
        u.b bVar = new u.b();
        bVar.l = adTemplate.downloadSource;
        b(adTemplate, 30, bVar, null);
    }

    public static void b(AdTemplate adTemplate, int i) {
        u.b bVar = new u.b();
        bVar.K = i;
        b(adTemplate, 37, bVar, null);
    }

    public static void b(AdTemplate adTemplate, int i, int i2) {
        u.b bVar = new u.b();
        bVar.e = 69;
        bVar.t = i;
        bVar.u = i2;
        b(adTemplate, 501, bVar, null);
    }

    public static void b(final AdTemplate adTemplate, final int i, final u.b bVar, final JSONObject jSONObject) {
        if (adTemplate == null || !p(adTemplate)) {
            return;
        }
        if (bVar == null) {
            bVar = new u.b();
        }
        bVar.A = com.kwad.sdk.core.response.a.a.O(com.kwad.sdk.core.response.a.d.i(adTemplate));
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        com.kwad.sdk.core.d.b.a("AdReportManager", sb.toString());
        bVar.M = adTemplate.adxResult;
        new t() { // from class: com.kwad.sdk.core.report.a.3
            @Override // com.kwad.sdk.core.network.a
            /* renamed from: a */
            public u mo2341createRequest() {
                return new u(adTemplate, i, bVar, jSONObject);
            }
        }.fetch();
    }

    public static void b(AdTemplate adTemplate, int i, JSONObject jSONObject) {
        u.b bVar = new u.b();
        bVar.f3406a = i;
        b(adTemplate, 402, bVar, jSONObject);
    }

    public static void b(AdTemplate adTemplate, f fVar, JSONObject jSONObject) {
        b(adTemplate, 3, fVar != null ? fVar.a() : null, null);
    }

    public static void b(AdTemplate adTemplate, u.b bVar) {
        b(adTemplate, 51, bVar, null);
    }

    public static void b(AdTemplate adTemplate, JSONObject jSONObject) {
        u.b bVar = new u.b();
        bVar.l = adTemplate.downloadSource;
        b(adTemplate, 33, bVar, jSONObject);
    }

    public static void b(AdTemplate adTemplate, JSONObject jSONObject, f fVar) {
        b(adTemplate, 451, fVar != null ? fVar.a() : null, null);
    }

    public static void c(final AdTemplate adTemplate) {
        f3355a.submit(new Runnable() { // from class: com.kwad.sdk.core.report.a.2
            @Override // java.lang.Runnable
            public final void run() {
                AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
                int b2 = af.b(i.downloadId, com.kwad.sdk.core.response.a.a.C(i));
                u.b bVar = new u.b();
                bVar.l = adTemplate.downloadSource;
                bVar.m = b2;
                bVar.n = adTemplate.installFrom;
                a.b(adTemplate, 32, bVar, null);
            }
        });
    }

    public static void c(AdTemplate adTemplate, int i) {
        a(adTemplate, 2, (u.b) null);
    }

    public static void c(AdTemplate adTemplate, int i, JSONObject jSONObject) {
        u.b bVar = new u.b();
        bVar.e = i;
        b(adTemplate, 140, bVar, jSONObject);
    }

    public static void c(AdTemplate adTemplate, u.b bVar) {
        b(adTemplate, 52, bVar, null);
    }

    public static void c(AdTemplate adTemplate, JSONObject jSONObject) {
        u.b bVar = new u.b();
        bVar.l = adTemplate.downloadSource;
        b(adTemplate, 34, bVar, jSONObject);
    }

    public static void c(AdTemplate adTemplate, JSONObject jSONObject, f fVar) {
        b(adTemplate, 140, fVar != null ? fVar.a() : null, jSONObject);
    }

    public static void d(AdTemplate adTemplate) {
        l(adTemplate, 36);
    }

    public static void d(AdTemplate adTemplate, int i) {
        u.b bVar = new u.b();
        bVar.k = i;
        b(adTemplate, 321, bVar, null);
    }

    public static void d(AdTemplate adTemplate, int i, JSONObject jSONObject) {
        u.b bVar = new u.b();
        bVar.r = com.kwad.sdk.core.response.a.a.C(com.kwad.sdk.core.response.a.d.i(adTemplate));
        bVar.e = 93;
        b(adTemplate, 140, bVar, null);
    }

    public static void d(AdTemplate adTemplate, u.b bVar) {
        b(adTemplate, 59, bVar, null);
    }

    public static void d(final AdTemplate adTemplate, final JSONObject jSONObject) {
        f3355a.submit(new Runnable() { // from class: com.kwad.sdk.core.report.a.1
            @Override // java.lang.Runnable
            public final void run() {
                u.b bVar = new u.b();
                bVar.l = adTemplate.downloadSource;
                a.f(adTemplate, bVar);
                a.b(adTemplate, 31, bVar, jSONObject);
                AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
                af.a(i.downloadFilePath, i.downloadId);
            }
        });
    }

    public static void e(AdTemplate adTemplate) {
        l(adTemplate, 38);
    }

    public static void e(AdTemplate adTemplate, int i) {
        u.b bVar = new u.b();
        bVar.k = i;
        b(adTemplate, 803, bVar, null);
    }

    private static void e(AdTemplate adTemplate, int i, JSONObject jSONObject) {
        b(adTemplate, i, null, jSONObject);
    }

    public static void e(AdTemplate adTemplate, JSONObject jSONObject) {
        u.b bVar = new u.b();
        bVar.l = adTemplate.downloadSource;
        b(adTemplate, 35, bVar, jSONObject);
    }

    public static void f(AdTemplate adTemplate) {
        l(adTemplate, 41);
    }

    public static void f(AdTemplate adTemplate, int i) {
        a(adTemplate, i, 0);
    }

    public static void f(AdTemplate adTemplate, u.b bVar) {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        String str = i.downloadFilePath;
        if (str == null) {
            return;
        }
        String C = com.kwad.sdk.core.response.a.a.C(i);
        String a2 = af.a(str);
        if (a2 == null || TextUtils.isEmpty(a2) || a2.equals(C)) {
            return;
        }
        bVar.s = a2;
        bVar.r = C;
        i.adBaseInfo.appPackageName = a2;
    }

    public static void f(AdTemplate adTemplate, JSONObject jSONObject) {
        e(adTemplate, 399, jSONObject);
    }

    public static void g(AdTemplate adTemplate) {
        u.b bVar = new u.b();
        bVar.r = com.kwad.sdk.core.response.a.a.C(com.kwad.sdk.core.response.a.d.i(adTemplate));
        b(adTemplate, LogType.UNEXP_OTHER, bVar, new JSONObject());
    }

    public static void g(AdTemplate adTemplate, int i) {
        u.b bVar = new u.b();
        bVar.f3407b = i;
        b(adTemplate, 759, bVar, null);
    }

    public static void g(AdTemplate adTemplate, JSONObject jSONObject) {
        e(adTemplate, 400, jSONObject);
    }

    public static void h(AdTemplate adTemplate) {
        f(adTemplate, (JSONObject) null);
    }

    public static void h(AdTemplate adTemplate, int i) {
        u.b bVar = new u.b();
        bVar.f3406a = i;
        b(adTemplate, 28, bVar, null);
    }

    public static void h(AdTemplate adTemplate, JSONObject jSONObject) {
        e(adTemplate, 501, jSONObject);
    }

    public static void i(AdTemplate adTemplate) {
        g(adTemplate, (JSONObject) null);
    }

    public static void i(AdTemplate adTemplate, int i) {
        if (adTemplate == null) {
            return;
        }
        u.b bVar = new u.b();
        bVar.r = com.kwad.sdk.core.response.a.a.C(com.kwad.sdk.core.response.a.d.i(adTemplate));
        b(adTemplate, i, bVar, new JSONObject());
    }

    public static void i(AdTemplate adTemplate, JSONObject jSONObject) {
        e(adTemplate, 450, jSONObject);
    }

    public static void j(AdTemplate adTemplate) {
        l(adTemplate, 58);
    }

    public static void j(AdTemplate adTemplate, int i) {
        b(adTemplate, i, new u.b(), new JSONObject());
    }

    public static void j(AdTemplate adTemplate, JSONObject jSONObject) {
        e(adTemplate, 451, jSONObject);
    }

    public static void k(AdTemplate adTemplate) {
        l(adTemplate, 914);
    }

    @Deprecated
    public static void k(AdTemplate adTemplate, int i) {
        a(adTemplate, new f().c(i));
    }

    public static void l(AdTemplate adTemplate) {
        b(adTemplate, IjkMediaCodecInfo.RANK_LAST_CHANCE, null, null);
    }

    private static void l(AdTemplate adTemplate, int i) {
        b(adTemplate, i, null, new JSONObject());
    }

    public static void m(AdTemplate adTemplate) {
        u.b bVar = new u.b();
        bVar.z = com.kwad.sdk.core.response.a.a.ak(com.kwad.sdk.core.response.a.d.i(adTemplate));
        com.kwad.sdk.core.d.b.a("AdReportManager", "reportDownloadCardClose downloadStatus=" + bVar.z);
        b(adTemplate, 713, bVar, null);
    }

    public static void n(AdTemplate adTemplate) {
        l(adTemplate, 722);
    }

    public static void o(AdTemplate adTemplate) {
        l(adTemplate, 721);
    }

    private static boolean p(AdTemplate adTemplate) {
        if (com.kwad.sdk.core.response.a.d.a(adTemplate)) {
            return true;
        }
        com.kwad.sdk.service.kwai.d dVar = (com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class);
        return dVar != null && dVar.a(adTemplate);
    }
}

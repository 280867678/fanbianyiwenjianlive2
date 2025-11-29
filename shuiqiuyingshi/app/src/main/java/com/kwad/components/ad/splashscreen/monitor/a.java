package com.kwad.components.ad.splashscreen.monitor;

import android.content.Context;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.report.k;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a */
    private static volatile a f2442a;

    /* renamed from: b */
    private static boolean f2443b;
    private static long c;

    private a() {
        d();
    }

    public static a a() {
        if (f2442a == null) {
            synchronized (a.class) {
                if (f2442a == null) {
                    f2442a = new a();
                }
            }
        }
        return f2442a;
    }

    public static void a(int i, String str) {
        if (!f2443b) {
            return;
        }
        k.d(new SplashMonitorInfo().setRadioCount(c).setStatus(3).setErrorCode(i).setErrorMsg(str).toJson());
    }

    public static void a(AdResultData adResultData) {
        if (!f2443b) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
            arrayList.add(String.valueOf(com.kwad.sdk.core.response.a.a.a(d.i(adTemplate))));
            arrayList2.add(com.kwad.sdk.core.response.a.a.U(d.i(adTemplate)));
        }
        k.f(new SplashMonitorInfo().setRadioCount(c).setTotalCount(adResultData.getAdTemplateList().size()).setCreativeIds(arrayList).setPreloadIds(arrayList2).toJson());
    }

    public static void a(AdInfo adInfo, int i, String str) {
        if (!f2443b) {
            return;
        }
        int i2 = 2;
        SplashMonitorInfo errorMsg = new SplashMonitorInfo().setRadioCount(c).setStatus(2).setPreloadId(com.kwad.sdk.core.response.a.a.U(adInfo)).setCreativeId(com.kwad.sdk.core.response.a.a.a(adInfo)).setFailUrl(com.kwad.sdk.core.response.a.a.W(adInfo) ? com.kwad.sdk.core.response.a.a.b(adInfo) : com.kwad.sdk.core.response.a.a.P(adInfo).materialUrl).setErrorCode(i).setErrorMsg(str);
        if (com.kwad.sdk.core.response.a.a.W(adInfo)) {
            i2 = 1;
        }
        k.e(errorMsg.setMaterialType(i2).setType(1).toJson());
    }

    public static void a(AdTemplate adTemplate, int i, String str) {
        if (!f2443b) {
            return;
        }
        AdInfo i2 = d.i(adTemplate);
        boolean X = com.kwad.sdk.core.response.a.a.X(i2);
        k.g(new SplashMonitorInfo().setRadioCount(c).setStatus(3).setCreativeId(com.kwad.sdk.core.response.a.a.a(i2)).setPreloadId(com.kwad.sdk.core.response.a.a.U(i2)).setType(X ? 2 : 1).setFailUrl(X ? com.kwad.sdk.core.response.a.a.P(i2).materialUrl : com.kwad.sdk.core.response.a.a.b(i2)).setErrorCode(i).setErrorMsg(str).toJson());
    }

    public static void a(String str, int i) {
        if (!f2443b) {
            return;
        }
        k.c(new SplashMonitorInfo().setRadioCount(c).setPreloadId(str).setStatus(i).toJson());
    }

    public static void a(String str, boolean z, int i, String str2) {
        if (!f2443b) {
            return;
        }
        k.b(new SplashMonitorInfo().setRadioCount(c).setStatus(4).setType(z ? 2 : 1).setErrorCode(i).setPreloadId(str).setErrorMsg(str2).toJson());
    }

    private static boolean a(long... jArr) {
        for (long j : jArr) {
            if (j <= 0 || j >= 60000) {
                return true;
            }
        }
        return false;
    }

    public static void b() {
        if (!f2443b) {
            return;
        }
        k.b(new SplashMonitorInfo().setRadioCount(c).setStatus(1).toJson());
    }

    public static void c() {
        if (!f2443b) {
            return;
        }
        k.d(new SplashMonitorInfo().setRadioCount(c).setStatus(1).toJson());
    }

    public static void c(AdTemplate adTemplate) {
        if (!f2443b) {
            return;
        }
        boolean X = com.kwad.sdk.core.response.a.a.X(d.i(adTemplate));
        int i = 1;
        SplashMonitorInfo status = new SplashMonitorInfo().setRadioCount(c).setStatus(1);
        if (X) {
            i = 2;
        }
        k.g(status.setType(i).toJson());
    }

    private static void d() {
        Context context = KsAdSDKImpl.get().getContext();
        if (context == null) {
            return;
        }
        float i = com.kwad.sdk.core.config.d.i(context);
        if (i > 0.0f) {
            c = 1.0f / i;
        }
        f2443b = new Random().nextFloat() < i;
    }

    public final void a(AdInfo adInfo, long j, int i) {
        if (f2443b) {
            int i2 = 1;
            if (a(j)) {
                return;
            }
            long j2 = 0;
            File b2 = com.kwad.sdk.core.diskcache.a.a.a().b(com.kwad.sdk.core.response.a.a.W(adInfo) ? com.kwad.sdk.core.response.a.a.b(adInfo) : com.kwad.sdk.core.response.a.a.P(adInfo).materialUrl);
            if (b2 != null && b2.exists()) {
                j2 = b2.length();
            }
            SplashMonitorInfo size = new SplashMonitorInfo().setRadioCount(c).setStatus(1).setPreloadId(com.kwad.sdk.core.response.a.a.U(adInfo)).setCostTime(j).setCacheValidTime(adInfo.adPreloadInfo.validityPeriod * 1000).setSize(j2);
            if (!com.kwad.sdk.core.response.a.a.W(adInfo)) {
                i2 = 2;
            }
            k.e(size.setMaterialType(i2).setType(i).setCreativeId(com.kwad.sdk.core.response.a.a.a(adInfo)).toJson());
        }
    }

    public final void a(AdTemplate adTemplate) {
        if (f2443b) {
            int i = 1;
            if (a(adTemplate.loadDataTime)) {
                return;
            }
            AdInfo i2 = d.i(adTemplate);
            SplashMonitorInfo radioCount = new SplashMonitorInfo().setRadioCount(c);
            if (adTemplate.notNetworkRequest) {
                i = 2;
            }
            k.b(radioCount.setType(i).setStatus(2).setLoadDataTime(adTemplate.loadDataTime).setPreloadId(com.kwad.sdk.core.response.a.a.U(i2)).toJson());
        }
    }

    public final void a(AdTemplate adTemplate, long j) {
        if (f2443b) {
            int i = 1;
            if (a(j)) {
                return;
            }
            AdInfo i2 = d.i(adTemplate);
            boolean X = com.kwad.sdk.core.response.a.a.X(i2);
            SplashMonitorInfo status = new SplashMonitorInfo().setRadioCount(c).setStatus(2);
            if (X) {
                i = 2;
            }
            k.g(status.setType(i).setCostTime(j).setCreativeId(com.kwad.sdk.core.response.a.a.a(i2)).setPreloadId(com.kwad.sdk.core.response.a.a.U(i2)).toJson());
        }
    }

    public final void a(List<AdTemplate> list, long j) {
        if (!f2443b || a(j)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (AdTemplate adTemplate : list) {
            arrayList.add(com.kwad.sdk.core.response.a.a.U(d.i(adTemplate)));
        }
        k.d(new SplashMonitorInfo().setRadioCount(c).setStatus(2).setIds(arrayList).setLoadDataTime(j).setCount(list.size()).toJson());
    }

    public final void b(AdTemplate adTemplate) {
        if (f2443b) {
            int i = 2;
            if (a(adTemplate.loadDataTime, adTemplate.checkDataTime)) {
                return;
            }
            AdInfo i2 = d.i(adTemplate);
            SplashMonitorInfo radioCount = new SplashMonitorInfo().setRadioCount(c);
            if (!adTemplate.notNetworkRequest) {
                i = 1;
            }
            k.b(radioCount.setType(i).setStatus(3).setLoadDataTime(adTemplate.loadDataTime).setCheckDataTime(adTemplate.checkDataTime).setLoadAndCheckDataTime(adTemplate.loadDataTime + adTemplate.checkDataTime).setPreloadId(com.kwad.sdk.core.response.a.a.U(i2)).toJson());
        }
    }
}

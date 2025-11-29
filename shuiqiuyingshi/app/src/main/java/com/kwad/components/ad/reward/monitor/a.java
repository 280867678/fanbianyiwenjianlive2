package com.kwad.components.ad.reward.monitor;

import android.content.Context;
import android.os.SystemClock;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.report.k;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.Random;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    private static boolean f2077a;

    /* renamed from: b */
    private static boolean f2078b;
    private static long c;
    private static boolean d;
    private static long e;
    private static boolean f;
    private static long g;
    private static boolean h;
    private static long i;

    private static void a() {
        Context context;
        if (!f2077a && (context = KsAdSDKImpl.get().getContext()) != null) {
            boolean z = true;
            f2077a = true;
            float e2 = d.e(context);
            f2078b = new Random().nextFloat() < e2;
            if (e2 > 0.0f) {
                c = 1.0f / e2;
            }
            float f2 = d.f(context);
            f = new Random().nextFloat() < f2;
            if (f2 > 0.0f) {
                g = 1.0f / f2;
            }
            float g2 = d.g(context);
            d = new Random().nextFloat() < g2;
            if (g2 > 0.0f) {
                e = 1.0f / g2;
            }
            float h2 = d.h(context);
            if (new Random().nextFloat() >= h2) {
                z = false;
            }
            h = z;
            if (h2 <= 0.0f) {
                return;
            }
            i = 1.0f / h2;
        }
    }

    public static void a(AdTemplate adTemplate, int i2, int i3, boolean z) {
        if (a(true)) {
            return;
        }
        AdInfo i4 = com.kwad.sdk.core.response.a.d.i(adTemplate);
        k.a(new RewardMonitorInfo().setRadioCount(c(true)).setCreativeId(com.kwad.sdk.core.response.a.a.a(i4)).setRewardType(!z ? 1 : 0).setTaskType(i2).setTaskStep(i3).setVideoUrl(com.kwad.sdk.core.response.a.a.b(i4)).setVideoDuration(com.kwad.sdk.core.response.a.a.c(i4) * 1000).toJson());
    }

    public static void a(boolean z, int i2, String str) {
        if (a(z)) {
            return;
        }
        k.a(z, new RewardMonitorInfo().setRadioCount(c(z)).setLoadStatus(4).setErrorCode(i2).setErrorMsg(str).toJson(), com.kwai.adclient.kscommerciallogger.model.a.g);
    }

    public static void a(boolean z, long j) {
        if (!a(z) && j > 0) {
            k.a(z, new RewardMonitorInfo().setRadioCount(c(z)).setLoadStatus(1).toJson(), com.kwai.adclient.kscommerciallogger.model.a.k);
        }
    }

    public static void a(boolean z, AdTemplate adTemplate, int i2, long j) {
        if (a(z) || j <= 0 || adTemplate.mLoadDataTime <= 0) {
            return;
        }
        long j2 = adTemplate.mLoadDataTime - j;
        int i3 = 1;
        if (a(j2)) {
            return;
        }
        AdInfo i4 = com.kwad.sdk.core.response.a.d.i(adTemplate);
        RewardMonitorInfo loadStatus = new RewardMonitorInfo().setRadioCount(c(z)).setLoadStatus(2);
        if (adTemplate.mLoadFromCache) {
            i3 = 2;
        }
        k.a(z, loadStatus.setLoadType(i3).setAdCount(i2).setLoadDataDuration(j2).setCreativeId(com.kwad.sdk.core.response.a.a.a(i4)).setVideoUrl(com.kwad.sdk.core.response.a.a.b(i4)).setVideoDuration(com.kwad.sdk.core.response.a.a.c(i4) * 1000).toJson(), com.kwai.adclient.kscommerciallogger.model.a.k);
    }

    public static void a(boolean z, AdTemplate adTemplate, long j) {
        if (!a(z) && adTemplate.mLoadDataTime > 0 && adTemplate.mDownloadFinishTime > 0) {
            long j2 = j - adTemplate.mLoadDataTime;
            long j3 = j - adTemplate.mDownloadFinishTime;
            int i2 = 2;
            if (a(j2, j3)) {
                return;
            }
            AdInfo i3 = com.kwad.sdk.core.response.a.d.i(adTemplate);
            RewardMonitorInfo pageStatus = new RewardMonitorInfo().setRadioCount(c(z)).setPageStatus(1);
            if (!adTemplate.mLoadFromCache) {
                i2 = 1;
            }
            k.b(z, pageStatus.setLoadType(i2).setDataLoadInterval(j2).setDataDownloadInterval(j3).setDownloadType(adTemplate.mDownloadType).setDownloadSize(adTemplate.mDownloadSize).setCreativeId(com.kwad.sdk.core.response.a.a.a(i3)).setVideoUrl(com.kwad.sdk.core.response.a.a.b(i3)).setVideoDuration(com.kwad.sdk.core.response.a.a.c(i3) * 1000).toJson());
        }
    }

    public static void a(boolean z, AdTemplate adTemplate, long j, int i2, long j2) {
        if (b(z)) {
            return;
        }
        AdInfo i3 = com.kwad.sdk.core.response.a.d.i(adTemplate);
        k.c(z, new RewardMonitorInfo().setRadioCount(d(z)).setLoadType(adTemplate.mLoadFromCache ? 2 : 1).setCurrentDuration(j).setErrorCode(i2).setErrorMsg(String.valueOf(j2)).setDownloadType(adTemplate.mDownloadType).setDownloadSize(adTemplate.mDownloadSize).setCreativeId(com.kwad.sdk.core.response.a.a.a(i3)).setVideoUrl(com.kwad.sdk.core.response.a.a.b(i3)).setVideoDuration(com.kwad.sdk.core.response.a.a.c(i3) * 1000).toJson());
    }

    public static void a(boolean z, AdTemplate adTemplate, String str) {
        if (b(z)) {
            return;
        }
        AdInfo i2 = com.kwad.sdk.core.response.a.d.i(adTemplate);
        k.a(z, new RewardMonitorInfo().setRadioCount(d(z)).setLoadType(adTemplate.mLoadFromCache ? 2 : 1).setDownloadType(adTemplate.mDownloadType).setDownloadSize(adTemplate.mDownloadSize).setCreativeId(com.kwad.sdk.core.response.a.a.a(i2)).setVideoUrl(com.kwad.sdk.core.response.a.a.b(i2)).setVideoDuration(com.kwad.sdk.core.response.a.a.c(i2) * 1000).setErrorMsg(str).toJson());
    }

    private static boolean a(boolean z) {
        a();
        return z ? !f2078b : !f;
    }

    private static boolean a(long... jArr) {
        for (long j : jArr) {
            if (j >= 60000) {
                return true;
            }
        }
        return false;
    }

    public static void b(boolean z, AdTemplate adTemplate, int i2, long j) {
        if (!a(z) && j > 0 && adTemplate.mLoadDataTime > 0) {
            adTemplate.mDownloadFinishTime = SystemClock.elapsedRealtime();
            AdInfo i3 = com.kwad.sdk.core.response.a.d.i(adTemplate);
            long j2 = adTemplate.mLoadDataTime - j;
            long j3 = adTemplate.mDownloadFinishTime - adTemplate.mLoadDataTime;
            long j4 = adTemplate.mDownloadFinishTime - j;
            int i4 = 1;
            if (a(j2, j3, j4)) {
                return;
            }
            RewardMonitorInfo loadStatus = new RewardMonitorInfo().setRadioCount(c(z)).setLoadStatus(3);
            if (adTemplate.mLoadFromCache) {
                i4 = 2;
            }
            k.a(z, loadStatus.setLoadType(i4).setAdCount(i2).setLoadDataDuration(j2).setDownloadDuration(j3).setTotalDuration(j4).setDownloadType(adTemplate.mDownloadType).setDownloadSize(adTemplate.mDownloadSize).setCreativeId(com.kwad.sdk.core.response.a.a.a(i3)).setVideoUrl(com.kwad.sdk.core.response.a.a.b(i3)).setVideoDuration(com.kwad.sdk.core.response.a.a.c(i3) * 1000).toJson(), com.kwai.adclient.kscommerciallogger.model.a.k);
        }
    }

    public static void b(boolean z, AdTemplate adTemplate, long j) {
        if (!a(z) && j > 0 && adTemplate.mLoadDataTime > 0 && adTemplate.mDownloadFinishTime > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - j;
            int i2 = 1;
            if (a(elapsedRealtime)) {
                return;
            }
            AdInfo i3 = com.kwad.sdk.core.response.a.d.i(adTemplate);
            RewardMonitorInfo pageStatus = new RewardMonitorInfo().setRadioCount(c(z)).setPageStatus(2);
            if (adTemplate.mLoadFromCache) {
                i2 = 2;
            }
            k.b(z, pageStatus.setLoadType(i2).setRenderDuration(elapsedRealtime).setDownloadType(adTemplate.mDownloadType).setDownloadSize(adTemplate.mDownloadSize).setCreativeId(com.kwad.sdk.core.response.a.a.a(i3)).setVideoUrl(com.kwad.sdk.core.response.a.a.b(i3)).setVideoDuration(com.kwad.sdk.core.response.a.a.c(i3) * 1000).toJson());
        }
    }

    private static boolean b(boolean z) {
        a();
        return z ? !d : !h;
    }

    private static long c(boolean z) {
        return z ? c : g;
    }

    private static long d(boolean z) {
        return z ? e : i;
    }
}

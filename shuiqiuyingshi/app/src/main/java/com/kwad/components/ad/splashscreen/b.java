package com.kwad.components.ad.splashscreen;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.ad.splashscreen.preload.SplashPreloadManager;
import com.kwad.components.core.j.kwai.a;
import com.kwad.components.core.l.m;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a */
    private static final Handler f2332a = new Handler(Looper.getMainLooper());

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private volatile boolean f2347a;

        private a() {
            this.f2347a = false;
        }

        /* synthetic */ a(byte b2) {
            this();
        }
    }

    /* renamed from: com.kwad.components.ad.splashscreen.b$b */
    /* loaded from: classes6.dex */
    public static class C0263b {

        /* renamed from: a */
        private volatile boolean f2349a;

        private C0263b() {
            this.f2349a = false;
        }

        /* synthetic */ C0263b(byte b2) {
            this();
        }
    }

    public static void a(final KsScene ksScene, final KsLoadManager.SplashScreenAdListener splashScreenAdListener) {
        boolean a2 = m.a().a(ksScene, "loadSplashScreenAd");
        ksScene.setAdStyle(4);
        ksScene.setAdNum(1);
        com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashScreenAd ");
        final a aVar = new a((byte) 0);
        aVar.f2347a = false;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        com.kwad.components.core.j.kwai.b bVar = new com.kwad.components.core.j.kwai.b(ksScene);
        final C0263b c0263b = new C0263b((byte) 0);
        com.kwad.components.core.i.a.a().b();
        Handler handler = f2332a;
        handler.postDelayed(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.1
            @Override // java.lang.Runnable
            public final void run() {
                b.b(ksScene);
            }
        }, 15000L);
        final Runnable runnable = new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.2
            @Override // java.lang.Runnable
            public final void run() {
                c0263b.f2349a = true;
                com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd mTimeOutRunnable timeOut");
                splashScreenAdListener.onError(com.kwad.sdk.core.network.f.h.p, com.kwad.sdk.core.network.f.h.q);
                com.kwad.components.ad.splashscreen.monitor.a.a();
                com.kwad.components.ad.splashscreen.monitor.a.a("", false, com.kwad.sdk.core.network.f.h.p, com.kwad.sdk.core.network.f.h.q);
                com.kwad.components.core.i.a.a().a(4);
            }
        };
        handler.postDelayed(runnable, com.kwad.components.ad.splashscreen.a.b.b());
        com.kwad.components.ad.splashscreen.monitor.a.a();
        com.kwad.components.ad.splashscreen.monitor.a.b();
        KsAdLoadManager.a();
        KsAdLoadManager.a(new a.C0283a().a(bVar).a(SplashPreloadManager.a().b()).a(true).b(a2).a(new com.kwad.components.core.j.c() { // from class: com.kwad.components.ad.splashscreen.b.3
            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.b
            public final void a(final int i, final String str, boolean z) {
                if (c0263b.f2349a) {
                    com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd onError isTimeOut return " + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                    return;
                }
                b.f2332a.removeCallbacks(runnable);
                if (!aVar.f2347a) {
                    com.kwad.components.ad.splashscreen.monitor.a.a();
                    com.kwad.components.ad.splashscreen.monitor.a.a("", z, i, str);
                }
                az.a(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.3.1
                    {
                        AnonymousClass3.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                        splashScreenAdListener.onError(i, str);
                        if (i == com.kwad.sdk.core.network.f.i.p) {
                            com.kwad.components.core.i.a.a().a(0);
                        } else {
                            com.kwad.components.core.i.a.a().a(3);
                        }
                    }
                });
            }

            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.b
            public final void a(final AdResultData adResultData, boolean z) {
                az.a(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.3.2
                    {
                        AnonymousClass3.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            splashScreenAdListener.onRequestResult(adResultData.getAdTemplateList().size());
                        } catch (Throwable th) {
                            com.kwad.sdk.core.d.b.b(th);
                        }
                    }
                });
                if (adResultData.getAdTemplateList().size() <= 0) {
                    if (c0263b.f2349a) {
                        com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd isTimeOut return ");
                        return;
                    }
                    b.f2332a.removeCallbacks(runnable);
                    com.kwad.components.ad.splashscreen.monitor.a.a();
                    com.kwad.components.ad.splashscreen.monitor.a.a("", 6);
                    com.kwad.components.ad.splashscreen.monitor.a.a();
                    com.kwad.components.ad.splashscreen.monitor.a.a("", z, com.kwad.sdk.core.network.f.f.p, com.kwad.sdk.core.network.f.f.q);
                    aVar.f2347a = true;
                    a(com.kwad.sdk.core.network.f.f.p, com.kwad.sdk.core.network.f.f.q, z);
                    com.kwad.components.core.i.a.a().a(3);
                    return;
                }
                AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
                adTemplate.loadDataTime = SystemClock.elapsedRealtime() - elapsedRealtime;
                adTemplate.notNetworkRequest = z;
                String U = com.kwad.sdk.core.response.a.a.U(com.kwad.sdk.core.response.a.d.i(adTemplate));
                com.kwad.components.ad.splashscreen.monitor.a.a().a(adTemplate);
                com.kwad.components.ad.splashscreen.monitor.a.a();
                com.kwad.components.ad.splashscreen.monitor.a.a(U, 1);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                final KsSplashScreenAdControl ksSplashScreenAdControl = new KsSplashScreenAdControl(ksScene, adResultData);
                boolean a3 = SplashPreloadManager.a().a(adResultData);
                com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd onSuccess " + a3);
                if (!a3) {
                    SplashPreloadManager.a();
                    if (!SplashPreloadManager.b(adResultData)) {
                        if (c0263b.f2349a) {
                            com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd isTimeOut return ");
                            return;
                        }
                        b.f2332a.removeCallbacks(runnable);
                        com.kwad.components.ad.splashscreen.monitor.a.a();
                        com.kwad.components.ad.splashscreen.monitor.a.a(U, 5);
                        com.kwad.components.ad.splashscreen.monitor.a.a();
                        com.kwad.components.ad.splashscreen.monitor.a.a(U, z, com.kwad.sdk.core.network.f.g.p, com.kwad.sdk.core.network.f.g.q);
                        aVar.f2347a = true;
                        a(com.kwad.sdk.core.network.f.g.p, "请求成功，但缓存未命中", z);
                        com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd no cache returned");
                        com.kwad.components.core.i.a.a().a(3);
                        return;
                    }
                    com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd image returned");
                    int a4 = SplashPreloadManager.a().a(adResultData, true);
                    if (!c0263b.f2349a) {
                        b.f2332a.removeCallbacks(runnable);
                        if (a4 > 0) {
                            az.a(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.3.4
                                {
                                    AnonymousClass3.this = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        splashScreenAdListener.onSplashScreenAdLoad(ksSplashScreenAdControl);
                                    } catch (Throwable th) {
                                        com.kwad.sdk.core.d.b.a(th);
                                    }
                                }
                            });
                            adTemplate.checkDataTime = SystemClock.elapsedRealtime() - elapsedRealtime2;
                            com.kwad.components.ad.splashscreen.monitor.a.a();
                            com.kwad.components.ad.splashscreen.monitor.a.a(U, 3);
                            com.kwad.components.ad.splashscreen.monitor.a.a().b(adTemplate);
                            com.kwad.components.core.i.a.a().a(2);
                            return;
                        }
                        com.kwad.components.ad.splashscreen.monitor.a.a();
                        com.kwad.components.ad.splashscreen.monitor.a.a(U, z, com.kwad.sdk.core.network.f.i.p, com.kwad.sdk.core.network.f.i.q);
                        com.kwad.components.ad.splashscreen.monitor.a.a();
                        com.kwad.components.ad.splashscreen.monitor.a.a(U, 4);
                        aVar.f2347a = true;
                        a(com.kwad.sdk.core.network.f.i.p, com.kwad.sdk.core.network.f.i.q, z);
                        return;
                    }
                } else if (!c0263b.f2349a) {
                    b.f2332a.removeCallbacks(runnable);
                    com.kwad.components.ad.splashscreen.monitor.a.a();
                    com.kwad.components.ad.splashscreen.monitor.a.a(U, 2);
                    az.a(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.3.3
                        {
                            AnonymousClass3.this = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                splashScreenAdListener.onSplashScreenAdLoad(ksSplashScreenAdControl);
                            } catch (Throwable th) {
                                com.kwad.sdk.core.d.b.a(th);
                            }
                        }
                    });
                    adTemplate.checkDataTime = SystemClock.elapsedRealtime() - elapsedRealtime2;
                    com.kwad.components.ad.splashscreen.monitor.a.a().b(adTemplate);
                    com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd cache returned");
                    com.kwad.components.core.i.a.a().a(1);
                    return;
                }
                com.kwad.components.ad.splashscreen.monitor.a.a();
                com.kwad.components.ad.splashscreen.monitor.a.a(U, 7);
                com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashAd isTimeOut return ");
            }
        }).a());
    }

    public static void b(KsScene ksScene) {
        com.kwad.components.core.i.a.a().c();
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        com.kwad.components.ad.splashscreen.monitor.a.a();
        com.kwad.components.ad.splashscreen.monitor.a.c();
        ksScene.setAdStyle(4);
        ksScene.setAdNum(5);
        com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashScreenCache ");
        KsAdLoadManager.a();
        KsAdLoadManager.a(new a.C0283a().a(new com.kwad.components.core.j.kwai.b(ksScene)).b(false).a(new com.kwad.components.core.j.c() { // from class: com.kwad.components.ad.splashscreen.b.4
            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(int i, String str) {
                com.kwad.components.ad.splashscreen.monitor.a.a();
                com.kwad.components.ad.splashscreen.monitor.a.a(i, str);
                com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashScreenCache onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
            }

            @Override // com.kwad.components.core.j.c, com.kwad.components.core.j.g
            public final void a(AdResultData adResultData) {
                if (adResultData.getAdTemplateList().size() > 0) {
                    int a2 = SplashPreloadManager.a().a(adResultData, false);
                    com.kwad.sdk.core.d.b.a("KsAdSplashScreenLoadManager", "loadSplashScreenCache onSuccess:" + adResultData.getAdTemplateList().size() + " saved " + a2);
                    com.kwad.components.ad.splashscreen.monitor.a.a().a(adResultData.getAdTemplateList(), SystemClock.elapsedRealtime() - elapsedRealtime);
                    com.kwad.components.core.i.a.a().b(adResultData.getAdTemplateList().size());
                }
            }
        }).a());
    }
}

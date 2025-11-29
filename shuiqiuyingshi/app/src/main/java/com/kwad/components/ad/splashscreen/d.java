package com.kwad.components.ad.splashscreen;

import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.view.View;
import com.kwad.components.ad.splashscreen.b.i;
import com.kwad.components.ad.splashscreen.b.j;
import com.kwad.components.ad.splashscreen.b.k;
import com.kwad.components.ad.splashscreen.b.l;
import com.kwad.components.ad.splashscreen.b.m;
import com.kwad.components.ad.splashscreen.b.n;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public final class d extends com.kwad.components.core.g.c<h> implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener {
    private KsSplashScreenAd.SplashScreenAdInteractionListener d;
    private KsVideoPlayConfig e;
    private AdBaseFrameLayout f;
    private DetailVideoView g;
    private com.kwad.components.core.c.a.b h;
    private com.kwad.components.ad.splashscreen.d.c i;
    private AdTemplate j;
    private KsScene k;
    private AdInfo l;
    private boolean m;

    private d(Context context) {
        super(context);
        e();
    }

    public static d a(Context context, KsScene ksScene, AdResultData adResultData) {
        AdTemplate adTemplate = new AdTemplate();
        if (!adResultData.getAdTemplateList().isEmpty()) {
            adTemplate = adResultData.getAdTemplateList().get(0);
        }
        adTemplate.showStartTime = SystemClock.elapsedRealtime();
        com.kwad.components.ad.splashscreen.monitor.a.a();
        com.kwad.components.ad.splashscreen.monitor.a.c(adTemplate);
        d dVar = new d(context);
        dVar.a(ksScene, adTemplate);
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Presenter a(Context context, AdInfo adInfo, KsScene ksScene) {
        Presenter gVar;
        Presenter mVar;
        Presenter presenter = new Presenter();
        presenter.a((Presenter) new com.kwad.components.ad.splashscreen.b.b());
        presenter.a((Presenter) new com.kwad.components.ad.splashscreen.b.c());
        presenter.a((Presenter) new l());
        if (com.kwad.sdk.core.response.a.a.W(adInfo)) {
            presenter.a((Presenter) new com.kwad.components.ad.splashscreen.b.d());
            gVar = new n();
        } else {
            gVar = new com.kwad.components.ad.splashscreen.b.g();
        }
        presenter.a(gVar);
        SceneImpl sceneImpl = new SceneImpl();
        if (ksScene instanceof SceneImpl) {
            sceneImpl = (SceneImpl) ksScene;
        }
        boolean b2 = com.kwad.components.ad.splashscreen.local.d.b(context, adInfo, sceneImpl);
        boolean c = com.kwad.components.ad.splashscreen.local.d.c(context, adInfo, sceneImpl);
        boolean a2 = com.kwad.components.ad.splashscreen.local.d.a(adInfo);
        if (com.kwad.components.ad.splashscreen.local.d.d(context, adInfo, sceneImpl)) {
            mVar = new k();
        } else if (b2) {
            mVar = new j();
        } else if (!c) {
            if (a2) {
                mVar = new m();
            }
            if (com.kwad.sdk.core.response.a.a.K(adInfo)) {
                presenter.a((Presenter) new com.kwad.components.ad.splashscreen.b.f());
            }
            presenter.a((Presenter) new com.kwad.components.ad.splashscreen.b.a());
            return presenter;
        } else {
            mVar = new i();
        }
        presenter.a(mVar);
        if (com.kwad.sdk.core.response.a.a.K(adInfo)) {
        }
        presenter.a((Presenter) new com.kwad.components.ad.splashscreen.b.a());
        return presenter;
    }

    private void a(KsScene ksScene, AdTemplate adTemplate) {
        this.k = ksScene;
        this.j = adTemplate;
        d();
    }

    public static boolean a(AdInfo adInfo) {
        return adInfo.adSplashInfo != null && adInfo.adSplashInfo.fullScreenClickSwitch == 1;
    }

    @Override // com.kwad.components.core.g.c
    /* renamed from: c */
    public h b() {
        com.kwad.components.ad.splashscreen.d.c cVar = new com.kwad.components.ad.splashscreen.d.c(this.c, 70);
        this.i = cVar;
        cVar.b();
        if (this.e == null) {
            KsVideoPlayConfig.Builder builder = new KsVideoPlayConfig.Builder();
            boolean z = true;
            if (this.l.adSplashInfo.mute == 1) {
                z = false;
            }
            this.e = builder.videoSoundEnable(z).build();
        }
        h hVar = new h();
        hVar.a(this.d);
        hVar.d = this.f;
        hVar.c = this.j;
        hVar.g = this.k;
        hVar.f2433b = this.e;
        hVar.c.mMiniWindowId = hVar.c();
        hVar.h = this.i;
        hVar.f = this.h;
        if (com.kwad.sdk.core.response.a.a.W(this.l)) {
            com.kwad.components.ad.splashscreen.c.a aVar = new com.kwad.components.ad.splashscreen.c.a(this.j, this.g, this.e);
            hVar.e = aVar;
            hVar.h.a(aVar);
        }
        return hVar;
    }

    private void d() {
        this.l = com.kwad.sdk.core.response.a.d.i(this.j);
        int i = 1;
        KsVideoPlayConfig build = new KsVideoPlayConfig.Builder().videoSoundEnable(this.l.adSplashInfo.mute != 1).build();
        this.e = build;
        AdTemplate adTemplate = this.j;
        if (build.isVideoSoundEnable()) {
            i = 2;
        }
        adTemplate.mInitVoiceStatus = i;
        com.kwad.components.core.c.a.b bVar = new com.kwad.components.core.c.a.b(this.j);
        this.h = bVar;
        bVar.a((DialogInterface.OnDismissListener) this);
        this.h.a((DialogInterface.OnShowListener) this);
    }

    private void e() {
        this.f = (AdBaseFrameLayout) this.c.findViewById(R.id.ksad_splash_root_container);
        DetailVideoView detailVideoView = (DetailVideoView) this.c.findViewById(R.id.ksad_splash_video_player);
        this.g = detailVideoView;
        detailVideoView.setAd(true);
        this.g.setVisibility(8);
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.d.1
            {
                d.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (com.kwad.sdk.b.kwai.a.a() || !d.a(d.this.l) || d.this.f2565b == null) {
                    return;
                }
                ((h) d.this.f2565b).a(view.getContext(), 53, 2);
            }
        });
    }

    private void f() {
        if (this.m) {
            return;
        }
        this.m = true;
    }

    @Override // com.kwad.components.core.g.c
    public final Presenter a() {
        return a(getContext(), this.l, this.k);
    }

    @Override // com.kwad.components.core.g.c
    public final int getLayoutId() {
        return R.layout.ksad_splash_screen;
    }

    @Override // com.kwad.components.core.g.c, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (((h) this.f2565b).e != null) {
            ((h) this.f2565b).e.j();
        }
    }

    @Override // com.kwad.components.core.g.c, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i.c();
        ((h) this.f2565b).a();
        f();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        boolean b2 = dialogInterface instanceof com.kwad.components.core.c.kwai.b ? ((com.kwad.components.core.c.kwai.b) dialogInterface).b() : false;
        try {
            KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.d;
            if (splashScreenAdInteractionListener == null) {
                return;
            }
            if (b2) {
                splashScreenAdInteractionListener.onDownloadTipsDialogDismiss();
            } else {
                splashScreenAdInteractionListener.onDownloadTipsDialogCancel();
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.b(th);
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        try {
            KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.d;
            if (splashScreenAdInteractionListener == null) {
                return;
            }
            splashScreenAdInteractionListener.onDownloadTipsDialogShow();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.b(th);
        }
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public final void setSplashScreenAdListener(KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        this.d = splashScreenAdInteractionListener;
        if (this.f2565b != 0) {
            ((h) this.f2565b).a(splashScreenAdInteractionListener);
        }
    }
}

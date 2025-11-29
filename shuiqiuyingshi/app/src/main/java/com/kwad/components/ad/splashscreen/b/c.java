package com.kwad.components.ad.splashscreen.b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.components.ad.splashscreen.widget.SkipView;
import com.kwad.components.core.page.AdLandPageActivityProxy;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.utils.at;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c extends e implements com.kwad.sdk.core.g.b {

    /* renamed from: b  reason: collision with root package name */
    private TextView f2351b;
    private com.kwad.components.ad.splashscreen.widget.a c;
    private AdInfo.AdPreloadInfo d;
    private AdInfo e;
    private boolean f = false;
    private View g;

    private boolean a(AdInfo adInfo) {
        return g() || !com.kwad.sdk.core.response.a.a.aO(adInfo);
    }

    private void b(AdInfo adInfo) {
        this.f2351b = (TextView) this.f2358a.d.findViewById(R.id.ksad_splash_preload_tips);
        this.d = adInfo.adPreloadInfo;
        this.f2351b.setVisibility(8);
        AdInfo.AdPreloadInfo adPreloadInfo = this.d;
        if (adPreloadInfo == null || at.a(adPreloadInfo.preloadTips)) {
            this.f2351b.setVisibility(8);
            return;
        }
        this.f2351b.setVisibility(0);
        this.f2351b.setText(this.d.preloadTips);
    }

    private void c(AdInfo adInfo) {
        this.g = this.f2358a.d.findViewById(R.id.ksad_skip_view_area);
        if (!com.kwad.sdk.core.response.a.a.aP(adInfo)) {
            this.g.setVisibility(8);
            return;
        }
        this.g.setVisibility(0);
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.b.c.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.h();
            }
        });
        this.g.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.c.3
            @Override // java.lang.Runnable
            public final void run() {
                int a2 = c.this.c.a(35);
                ViewGroup.LayoutParams layoutParams = c.this.g.getLayoutParams();
                layoutParams.width = a2 + com.kwad.sdk.b.kwai.a.a(c.this.f2358a.d.getContext(), 66.0f);
                c.this.g.setLayoutParams(layoutParams);
            }
        });
    }

    private SplashSkipViewModel e() {
        SplashSkipViewModel splashSkipViewModel = new SplashSkipViewModel();
        splashSkipViewModel.needShowMiniWindow = this.f2358a.b();
        int i = this.e.adSplashInfo.imageDisplaySecond <= 0 ? 5 : this.e.adSplashInfo.imageDisplaySecond;
        int min = Math.min(this.e.adSplashInfo.videoDisplaySecond, com.kwad.sdk.core.response.a.a.c(this.e));
        if (com.kwad.sdk.core.response.a.a.W(this.e)) {
            i = min;
        }
        splashSkipViewModel.skipSecond = i;
        return splashSkipViewModel;
    }

    private boolean g() {
        return this.f2358a != null && this.f2358a.b() && com.kwad.components.ad.splashscreen.a.b.g() > 0 && !at.a(com.kwad.components.ad.splashscreen.a.b.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        String str;
        if (!this.f2358a.f2432a) {
            str = this.f2358a.d();
            if (str != null) {
                this.f2358a.h();
                this.f2358a.f2432a = true;
                this.f2358a.c.mMiniWindowId = str;
            }
            int i = 0;
            if (this.f2358a.e != null) {
                i = (int) (this.f2358a.e.e() / 1000);
            }
            com.kwad.sdk.core.report.a.a(this.f2358a.c, 114, com.kwad.components.ad.splashscreen.a.b.g(), i);
        } else {
            str = null;
        }
        if (str == null) {
            this.f2358a.h();
            JSONObject jSONObject = new JSONObject();
            if (this.f2358a.e != null) {
                try {
                    jSONObject.put("duration", this.f2358a.e.e());
                } catch (JSONException e) {
                    com.kwad.sdk.core.d.b.a(e);
                }
            }
            com.kwad.sdk.core.report.a.a(this.f2358a.c, 1, jSONObject);
        }
    }

    private synchronized void i() {
        if (!this.f && this.c != null) {
            com.kwad.sdk.core.report.a.c(this.f2358a.c, 124, (JSONObject) null);
            this.f = true;
        }
    }

    @Override // com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public final void a() {
        AdBaseFrameLayout adBaseFrameLayout;
        int i;
        super.a();
        com.kwad.sdk.core.d.b.a("SkipAdPresenter", "onBind");
        AdInfo i2 = com.kwad.sdk.core.response.a.d.i(this.f2358a.c);
        this.e = i2;
        b(i2);
        if (a(this.e)) {
            adBaseFrameLayout = this.f2358a.d;
            i = R.id.ksad_splash_skip_view;
        } else {
            adBaseFrameLayout = this.f2358a.d;
            i = R.id.ksad_splash_circle_skip_view;
        }
        this.c = (com.kwad.components.ad.splashscreen.widget.a) adBaseFrameLayout.findViewById(i);
        this.c.a(e(), this.e);
        this.c.setOnViewListener(new SkipView.a() { // from class: com.kwad.components.ad.splashscreen.b.c.1
            @Override // com.kwad.components.ad.splashscreen.widget.SkipView.a
            public final void a() {
                c.this.h();
            }

            @Override // com.kwad.components.ad.splashscreen.widget.SkipView.a
            public final void b() {
                c.this.d();
            }
        });
        c(this.e);
        this.f2358a.h.a(this);
    }

    @Override // com.kwad.sdk.core.g.b
    public final void b() {
        com.kwad.sdk.core.d.b.a("SkipAdPresenter", "onPageInvisible");
        this.c.a(this.e);
    }

    public final void d() {
        this.f2358a.d.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.c.4
            @Override // java.lang.Runnable
            public final void run() {
                if (com.kwad.components.core.c.kwai.b.a() || AdLandPageActivityProxy.isDownloadDialogShowing()) {
                    c.this.f2358a.d.postDelayed(this, 1000L);
                } else {
                    c.this.f2358a.g();
                }
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2358a.h.b(this);
        this.c.c();
    }

    @Override // com.kwad.sdk.core.g.b
    public final void m_() {
        com.kwad.sdk.core.d.b.a("SkipAdPresenter", "onPageVisible");
        this.c.b(this.e);
        i();
    }
}

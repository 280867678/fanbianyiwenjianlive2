package com.kwad.components.ad.reward.presenter.d;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.kwad.components.ad.reward.c.i;
import com.kwad.components.ad.reward.i.c;
import com.kwad.components.ad.reward.i.e;
import com.kwad.components.ad.reward.i.v;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.l.f;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.t;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.a implements c.a, f.a, com.kwad.sdk.core.webview.a.kwai.a, com.kwad.sdk.widget.c {

    /* renamed from: b  reason: collision with root package name */
    private static float f2159b = 0.4548105f;
    private ViewGroup c;
    private v d;
    private f e;
    private com.kwad.components.ad.reward.g.a.a f;
    private ViewGroup g;
    private e h;
    private c i;
    private c j;
    private int k = 15;
    private long l = -1;
    private boolean m = false;
    private final i n = new i() { // from class: com.kwad.components.ad.reward.presenter.d.b.3
        @Override // com.kwad.components.ad.reward.c.i
        public final void a() {
            if (b.this.i != null && l.c(b.this.f2092a.g)) {
                b.this.i.b();
            }
            if (b.this.j != null) {
                b.this.j.b();
            }
        }
    };
    private com.kwad.sdk.core.lifecycle.b o = new com.kwad.sdk.core.lifecycle.c() { // from class: com.kwad.components.ad.reward.presenter.d.b.4
        @Override // com.kwad.sdk.core.lifecycle.c, com.kwad.sdk.core.lifecycle.b
        public final void a() {
            super.a();
            b.this.b(true);
        }

        @Override // com.kwad.sdk.core.lifecycle.c, com.kwad.sdk.core.lifecycle.b
        public final void b() {
            super.b();
            b.this.b(false);
        }
    };

    private void a(AdBaseFrameLayout adBaseFrameLayout) {
        if (!ae.e(u())) {
            com.kwad.sdk.core.d.b.a("LaunchAppTaskPresenter", "initBottomActionBar screen is horizontal");
            return;
        }
        ((ViewStub) b(R.id.ksad_reward_apk_info_stub)).inflate();
        ViewGroup viewGroup = (ViewGroup) b(R.id.ksad_reward_apk_info_card_native_container);
        this.g = viewGroup;
        viewGroup.setClickable(true);
        new com.kwad.sdk.widget.f(this.g, this);
        final KSFrameLayout kSFrameLayout = (KSFrameLayout) b(R.id.ksad_reward_apk_info_card_root);
        kSFrameLayout.setRadius(u().getResources().getDimension(R.dimen.ksad_reward_apk_info_card_step_icon_radius));
        final float dimension = u().getResources().getDimension(R.dimen.ksad_reward_apk_info_card_height);
        kSFrameLayout.post(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.d.b.1
            @Override // java.lang.Runnable
            public final void run() {
                kSFrameLayout.getHeight();
            }
        });
        ViewGroup viewGroup2 = (ViewGroup) b(R.id.ksad_reward_apk_info_card_native_container);
        this.g = viewGroup2;
        c cVar = new c(viewGroup2);
        this.i = cVar;
        cVar.a(this.f2092a.k);
        this.i.a(this);
        this.i.a(this.f2092a.g, false);
        e eVar = new e((KsAdWebView) b(R.id.ksad_reward_apk_info_card_h5), this.g, this.f2092a.k, this);
        this.h = eVar;
        eVar.a(new com.kwad.components.ad.reward.i.f() { // from class: com.kwad.components.ad.reward.presenter.d.b.2
            @Override // com.kwad.components.ad.reward.i.f
            public final void a(String str, int i) {
                int i2 = d.i(b.this.f2092a.g).status;
                com.kwad.sdk.core.d.b.a("LaunchAppTaskPresenter", "onUpdateDownloadProgress downloadStatus: " + i2);
                b.this.i.a(str, i);
            }
        });
        this.h.a(this.f2092a.g, adBaseFrameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        com.kwad.components.ad.reward.g.a.a aVar;
        com.kwad.components.ad.reward.g.a.a.a(this.f, u(), this.f2092a.g);
        if (!this.f.k()) {
            if (!z) {
                return;
            }
            c(false);
        } else if (!z) {
            this.l = System.currentTimeMillis();
        } else {
            boolean e = e();
            if (e && (aVar = this.f) != null) {
                aVar.j();
                com.kwad.components.ad.reward.c.a().b();
                this.f2092a.f2032b.e();
            }
            c(e);
        }
    }

    private void c(boolean z) {
        com.kwad.sdk.core.d.b.a("LaunchAppTaskPresenter", "showTaskToast hasShowCompletedToast: " + this.m + " completed: " + z);
        if (this.m) {
            return;
        }
        t.a(u(), z ? "恭喜！任务达标啦，成功获取奖励~" : "哎呀，差一点就达标啦，再试一次~", 0);
        if (!z) {
            return;
        }
        this.m = true;
    }

    private void d(boolean z) {
        this.f2092a.a(u(), z ? 1 : 153, 1);
    }

    private boolean e() {
        com.kwad.sdk.core.d.b.a("LaunchAppTaskPresenter", "checkUseAppTime appBackgroundTimestamp: " + this.l);
        return this.l >= 0 && System.currentTimeMillis() - this.l > ((long) (this.k * 1000));
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        com.kwad.sdk.core.d.b.a("LaunchAppTaskPresenter", "onBind");
        if (!d.a(this.f2092a.g, com.kwad.components.ad.reward.kwai.b.d(d.i(this.f2092a.g)))) {
            return;
        }
        this.k = com.kwad.components.ad.reward.kwai.b.d();
        com.kwad.sdk.core.lifecycle.a.c();
        com.kwad.sdk.core.lifecycle.a.a(this.o);
        com.kwad.components.ad.reward.c.a().a(this.n);
        this.f = com.kwad.components.ad.reward.g.d.a();
        this.f2092a.B = this.f;
        com.kwad.components.ad.reward.g.a.a.a(this.f, u(), this.f2092a.g);
        AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) b(R.id.ksad_root_container);
        ViewGroup viewGroup = (ViewGroup) b(R.id.ksad_activity_apk_info_area_native);
        this.c = viewGroup;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            c cVar = new c(this.c);
            this.j = cVar;
            cVar.a(this.f2092a.k);
            this.j.a(this);
            this.j.a(this.f2092a.g, false);
            ((KSFrameLayout) b(R.id.ksad_right_area_webview_container)).setWidthBasedRatio(false);
            v vVar = new v((KsAdWebView) b(R.id.ksad_right_area_webview), this.c, this.f2092a.k, this);
            this.d = vVar;
            vVar.a(this.f2092a.g, adBaseFrameLayout);
        }
        AdInfo i = d.i(this.f2092a.g);
        f fVar = this.e;
        if (fVar == null) {
            this.e = new f(com.kwad.sdk.core.response.a.a.C(i));
        } else {
            fVar.a(com.kwad.sdk.core.response.a.a.C(i));
        }
        this.e.a(u(), this);
        a(adBaseFrameLayout);
    }

    @Override // com.kwad.sdk.core.webview.a.kwai.a
    public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
    }

    @Override // com.kwad.components.ad.reward.i.c.a
    public final void a(boolean z, int i) {
        this.f2092a.b(u(), z ? 1 : 153, 1);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        d(true);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.f2092a.g)) {
            d(false);
        }
    }

    @Override // com.kwad.components.core.l.f.a
    public final void d() {
        if (this.f2092a.B == null || !l.a(this.f2092a.g)) {
            return;
        }
        this.f2092a.B.i();
        com.kwad.sdk.core.lifecycle.a.c();
        if (com.kwad.sdk.core.lifecycle.a.d()) {
            return;
        }
        this.l = System.currentTimeMillis();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        com.kwad.sdk.core.d.b.a("LaunchAppTaskPresenter", "onUnbind");
        com.kwad.sdk.core.lifecycle.a.c();
        com.kwad.sdk.core.lifecycle.a.b(this.o);
        com.kwad.components.ad.reward.c.a().b(this.n);
        f fVar = this.e;
        if (fVar != null) {
            fVar.a(u());
        }
        e eVar = this.h;
        if (eVar != null) {
            eVar.a();
            this.h = null;
        }
        c cVar = this.j;
        if (cVar != null) {
            cVar.a();
        }
        this.f2092a.B = null;
    }
}

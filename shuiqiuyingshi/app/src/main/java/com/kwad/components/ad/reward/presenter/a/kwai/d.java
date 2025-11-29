package com.kwad.components.ad.reward.presenter.a.kwai;

import android.animation.Animator;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kwad.components.ad.h.b;
import com.kwad.components.ad.reward.c.i;
import com.kwad.components.ad.reward.i.t;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;

/* loaded from: classes6.dex */
public final class d extends com.kwad.components.ad.reward.presenter.a implements b.a {

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout f2117b;
    private com.kwad.components.ad.h.b c;
    private FrameLayout d;
    private com.kwad.components.ad.h.b e;
    private DetailVideoView f;
    private int g = Integer.MIN_VALUE;
    private final i h = new i() { // from class: com.kwad.components.ad.reward.presenter.a.kwai.d.1
        @Override // com.kwad.components.ad.reward.c.i
        public final void a() {
            if (d.this.c == null || !l.c(d.this.f2092a.g)) {
                return;
            }
            d.this.c.b(true);
        }
    };
    private com.kwad.sdk.core.webview.a.kwai.a i = new com.kwad.sdk.core.webview.a.kwai.a() { // from class: com.kwad.components.ad.reward.presenter.a.kwai.d.2
        @Override // com.kwad.sdk.core.webview.a.kwai.a
        public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
            d.this.f2092a.f2032b.a();
        }
    };

    private void d() {
        FrameLayout frameLayout;
        com.kwad.components.ad.h.b bVar;
        AdTemplate adTemplate = this.f2092a.g;
        if (com.kwad.sdk.core.response.a.b.A(adTemplate) && !TextUtils.isEmpty(com.kwad.sdk.core.response.a.b.B(adTemplate)) && (frameLayout = this.d) != null && (bVar = this.e) != null) {
            bVar.a(frameLayout, this.f2092a.h, adTemplate, this.f2092a.k, this.f2092a.f);
            this.e.d();
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            }
            if (marginLayoutParams == null) {
                return;
            }
            if (ae.e(u())) {
                marginLayoutParams.bottomMargin = u().getResources().getDimensionPixelSize(R.dimen.ksad_play_again_end_animate_margin);
            } else {
                marginLayoutParams.bottomMargin = 0;
                marginLayoutParams.width = com.kwad.sdk.b.kwai.a.c(u()) / 2;
                marginLayoutParams.height = -1;
                marginLayoutParams.rightMargin = -marginLayoutParams.width;
            }
            this.d.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        AdTemplate adTemplate = this.f2092a.g;
        com.kwad.components.ad.h.b bVar = this.f2092a.n;
        this.c = bVar;
        if (bVar == null) {
            return;
        }
        com.kwad.components.ad.reward.c.a().a(this.h);
        this.c.a(this.i);
        this.c.a(this.f2117b, this.f2092a.h, adTemplate, this.f2092a.k, this.f2092a.f);
        this.c.d();
        com.kwad.components.ad.h.b bVar2 = this.f2092a.o;
        this.e = bVar2;
        if (bVar2 != null) {
            bVar2.a(this);
        }
        d();
    }

    @Override // com.kwad.components.ad.h.b.a
    public final void a(com.kwad.components.ad.h.b bVar) {
        Animator a2;
        if (bVar.equals(this.e)) {
            if (ae.e(u())) {
                this.g = com.kwad.sdk.b.kwai.a.c(this.f);
                com.kwad.sdk.b.kwai.a.c(this.f, 49);
                a2 = t.a(this.f2092a.g, this.e.g(), this.f);
            } else {
                a2 = t.a(this.f2092a.g, this.f, this.e.g());
            }
            if (a2 == null) {
                return;
            }
            a2.start();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2117b = (FrameLayout) b(R.id.ksad_web_card_container);
        this.d = (FrameLayout) b(R.id.ksad_play_again_web_card_container);
        this.f = (DetailVideoView) b(R.id.ksad_video_player);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        int i;
        super.k_();
        com.kwad.components.ad.h.b bVar = this.c;
        if (bVar != null) {
            bVar.f();
            this.c.i();
        }
        com.kwad.components.ad.reward.c.a().b(this.h);
        com.kwad.components.ad.h.b bVar2 = this.e;
        if (bVar2 != null) {
            bVar2.f();
            this.e.i();
            this.e.a((b.a) null);
        }
        DetailVideoView detailVideoView = this.f;
        if (detailVideoView == null || (i = this.g) == Integer.MIN_VALUE) {
            return;
        }
        com.kwad.sdk.b.kwai.a.c(detailVideoView, i);
    }
}

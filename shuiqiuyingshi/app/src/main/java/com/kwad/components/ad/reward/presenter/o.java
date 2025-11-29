package com.kwad.components.ad.reward.presenter;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.ad.reward.f;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.webview.jshandler.c;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class o extends a implements f.a, c.b {

    /* renamed from: b  reason: collision with root package name */
    private View f2201b;
    private KsLogoView c;
    private ImageView d;
    private DetailVideoView e;
    private int f;
    private View g;
    private FrameLayout h;
    private com.kwad.components.ad.reward.i i;
    private Animator j;
    private Animator k;
    private Animator l;
    private AdTemplate m;
    private AdTemplate n;
    private List<com.kwad.components.ad.reward.b.b> o;
    private float p = 1.2254902f;
    private float q = 0.80472106f;
    private float r = 0.0f;
    private com.kwad.components.core.video.g s = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.reward.presenter.o.1

        /* renamed from: b  reason: collision with root package name */
        private boolean f2203b = false;
        private long c = -1;
        private long d = -1;
        private boolean e = false;
        private boolean f;

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            if (o.this.n != null && !this.f) {
                if (this.c <= 0) {
                    this.c = com.kwad.sdk.core.response.a.b.f(o.this.n);
                    this.d = com.kwad.sdk.core.response.a.b.e(o.this.n) + this.c;
                }
                long j3 = this.c;
                if (j3 > 0 && !this.f2203b && j2 > j3) {
                    o oVar = o.this;
                    o.this.c(oVar.b(oVar.i()));
                    this.f = !o.this.e();
                    com.kwad.sdk.core.d.b.a("RewardPreEndCardPresenter", "showError: " + this.f);
                    if (this.f) {
                        return;
                    }
                    this.f2203b = true;
                }
                long j4 = this.d;
                if (j4 <= 0 || this.e || j2 <= j4) {
                    return;
                }
                o.this.g();
                this.e = true;
            }
        }
    };
    private com.kwad.sdk.core.webview.a.kwai.a t = new com.kwad.sdk.core.webview.a.kwai.a() { // from class: com.kwad.components.ad.reward.presenter.o.4
        @Override // com.kwad.sdk.core.webview.a.kwai.a
        public final void a(com.kwad.sdk.core.webview.a.a.a aVar) {
            if (aVar == null || com.kwad.sdk.core.response.a.d.a(o.this.m, aVar.f, aVar.g)) {
                o.this.f2092a.f2032b.a();
                return;
            }
            com.kwad.components.ad.reward.b.b a2 = com.kwad.components.ad.reward.l.a(o.this.o, aVar.f);
            if (a2 == null) {
                return;
            }
            o.this.f2092a.a(a2);
        }
    };

    private int a(float f) {
        return (int) (com.kwad.sdk.b.kwai.a.c(s()) - f);
    }

    private Animator a(boolean z, float f, int i, boolean z2) {
        ValueAnimator ofFloat;
        com.kwad.sdk.core.d.b.a("RewardPreEndCardPresenter", "getUpAnimator: translationY0: " + f + ", videoTargetHeight: " + i);
        if (z) {
            ofFloat = ObjectAnimator.ofFloat(this.f2201b, "translationY", f);
        } else {
            int height = this.f2201b.getHeight();
            final ViewGroup.LayoutParams layoutParams = this.f2201b.getLayoutParams();
            float f2 = height;
            ofFloat = ValueAnimator.ofFloat(f2, f2 + Math.abs(f));
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.o.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    layoutParams.height = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    o.this.f2201b.setLayoutParams(layoutParams);
                }
            });
        }
        ObjectAnimator objectAnimator = null;
        if (z2) {
            objectAnimator = ObjectAnimator.ofFloat(this.c, "alpha", 0.0f, 255.0f);
        }
        final ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
        ValueAnimator a2 = this.e.a(this.m, i, new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.o.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams3 = layoutParams2;
                if (layoutParams3 != null) {
                    layoutParams3.height = intValue;
                    o.this.d.setLayoutParams(layoutParams2);
                }
            }
        });
        Interpolator create = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(500L);
        animatorSet.setInterpolator(create);
        if (objectAnimator != null) {
            animatorSet.playTogether(ofFloat, objectAnimator, a2);
        } else {
            animatorSet.playTogether(ofFloat, a2);
        }
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(float f) {
        return (int) (f + u().getResources().getDimensionPixelSize(R.dimen.ksad_reward_middle_end_card_logo_view_height) + u().getResources().getDimensionPixelSize(R.dimen.ksad_reward_middle_end_card_logo_view_margin_bottom));
    }

    private void b(List<AdTemplate> list) {
        this.i = new com.kwad.components.ad.reward.i(list, this.f2092a.e, this);
        this.f2092a.q = this.i;
        this.i.a(com.kwad.sdk.core.response.a.b.i(this.m));
        this.i.a(this.t);
        this.i.a(this.h, this.f2092a.h, this.m, this.f2092a.k, this.f2092a.f);
        this.i.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        ViewGroup.LayoutParams layoutParams = this.f2201b.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.height = i;
            layoutParams2.bottomMargin = -i;
            return;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, i);
        layoutParams3.height = i;
        layoutParams3.bottomMargin = -i;
        this.f2201b.setLayoutParams(layoutParams3);
    }

    public static boolean d() {
        List<com.kwad.sdk.core.request.model.f> a2 = com.kwad.sdk.core.c.a.a(15);
        if (a2.size() == 0) {
            return true;
        }
        long j = -1;
        int i = 0;
        for (com.kwad.sdk.core.request.model.f fVar : a2) {
            i += fVar.c;
            if (fVar.d > j) {
                j = fVar.d;
            }
        }
        com.kwad.sdk.core.d.b.a("RewardPreEndCardPresenter", "onBind localCountCheck: allCount: " + i + ", lastShowTime: " + j);
        if (i > com.kwad.sdk.core.c.a.c()) {
            return false;
        }
        return j + (com.kwad.sdk.core.c.a.d() * 1000) <= System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        com.kwad.components.ad.reward.i iVar = this.i;
        if (!(iVar != null ? iVar.e() : false)) {
            return false;
        }
        float i = i();
        int a2 = a(i);
        float f = -b(i);
        this.r = f;
        Animator a3 = a(true, f, a2, true);
        this.j = a3;
        a3.start();
        Animator h = h();
        this.l = h;
        h.start();
        this.f2092a.A = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Animator a2 = a(false, k() - i(), a(k()), false);
        this.k = a2;
        a2.start();
        com.kwad.sdk.core.c.a.a();
        com.kwad.sdk.core.c.a.a(this.n);
    }

    private Animator h() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.g, "alpha", 255.0f, 0.0f);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
        ofFloat.setDuration(200L);
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float i() {
        return com.kwad.sdk.b.kwai.a.b(s()) / this.p;
    }

    private float k() {
        return com.kwad.sdk.b.kwai.a.b(s()) / this.q;
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2092a.j.a(this.s);
        this.m = this.f2092a.g;
        this.f = com.kwad.sdk.b.kwai.a.c(this.e);
        com.kwad.sdk.b.kwai.a.c(this.e, 49);
        this.c.a(this.m);
        boolean d = d();
        com.kwad.sdk.core.d.b.a("RewardPreEndCardPresenter", "onBind localCheckResult: " + d);
        if (this.m.mAdScene == null || !d) {
            return;
        }
        com.kwad.components.ad.reward.f.b(this.m.mAdScene, this);
    }

    @Override // com.kwad.components.ad.reward.f.a
    public final void a(int i) {
        com.kwad.sdk.core.d.b.d("RewardPreEndCardPresenter", "onRequestResult : adNumber " + i);
    }

    @Override // com.kwad.components.core.webview.jshandler.c.b
    public final void a(AdTemplate adTemplate, long j) {
        com.kwad.components.ad.reward.b.b bVar = new com.kwad.components.ad.reward.b.b(adTemplate, com.kwad.components.ad.reward.b.d.f1881b);
        if (this.f2092a != null) {
            this.f2092a.b(bVar);
        }
    }

    @Override // com.kwad.components.ad.reward.f.a
    public final void a(String str) {
        com.kwad.sdk.core.d.b.d("RewardPreEndCardPresenter", "onError : msg " + str);
    }

    @Override // com.kwad.components.ad.reward.f.a
    public final void a(List<com.kwad.components.ad.reward.b.b> list) {
        com.kwad.sdk.core.d.b.a("RewardPreEndCardPresenter", "onInnerAdLoad: " + list);
        if (list == null || list.size() == 0) {
            return;
        }
        AdTemplate b2 = list.get(0).b();
        this.n = b2;
        if (!com.kwad.sdk.core.response.a.b.j(b2)) {
            return;
        }
        this.o = list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.m);
        arrayList.addAll(com.kwad.components.ad.reward.b.b.a(list));
        b(arrayList);
        com.kwad.sdk.core.c.a.a(com.kwad.sdk.core.response.a.b.g(this.n), com.kwad.sdk.core.response.a.b.h(this.n));
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2201b = b(R.id.ksad_middle_end_card);
        this.e = (DetailVideoView) b(R.id.ksad_video_player);
        this.c = (KsLogoView) b(R.id.ksad_splash_logo_container);
        this.d = (ImageView) b(R.id.ksad_blur_video_cover);
        this.g = b(R.id.ksad_play_web_card_webView);
        this.h = (FrameLayout) b(R.id.ksad_middle_end_card_webview_container);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.A = false;
        this.f2092a.j.b(this.s);
        com.kwad.components.ad.reward.i iVar = this.i;
        if (iVar != null) {
            iVar.i();
        }
        Animator animator = this.l;
        if (animator != null) {
            animator.cancel();
        }
        DetailVideoView detailVideoView = this.e;
        if (detailVideoView != null) {
            com.kwad.sdk.b.kwai.a.c(detailVideoView, this.f);
        }
        Animator animator2 = this.j;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.l = null;
        this.j = null;
    }
}

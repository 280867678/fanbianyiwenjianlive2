package com.kwad.components.ad.reward.presenter.platdetail.kwai;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.c.i;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.components.ad.reward.c.d {
    private static final String[] j = {"%ss后获得奖励1", "已获得奖励1/2", "已获得全部奖励"};

    /* renamed from: b  reason: collision with root package name */
    private TextView f2254b;
    private TextView c;
    private ImageView d;
    private View e;
    private AdTemplate f;
    private AdInfo g;
    private com.kwad.components.core.c.a.b h;
    private boolean i = false;
    private boolean k = false;
    private final g l = new h() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.a.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j2, long j3) {
            long a2 = l.a(j2, a.this.g);
            if (j3 < a2 - 800) {
                a.this.a((int) ((((float) (a2 - j3)) / 1000.0f) + 0.5f));
                return;
            }
            a.this.f2092a.x = true;
            if (!l.c(a.this.f)) {
                a.this.h();
                a.this.g();
                return;
            }
            if (!l.a(a.this.f) || a.this.f2092a.B == null) {
                if (l.b(a.this.f) && a.this.f2092a.C != null && !a.this.f2092a.C.j()) {
                    a.this.f2092a.C.h();
                }
            } else if (!a.this.f2092a.B.l()) {
                a.this.f2092a.B.h();
            }
            if (a.this.k) {
                return;
            }
            a.this.c.setText(a.j[1]);
            a.this.i();
        }
    };
    private final i m = new i() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.a.2
        @Override // com.kwad.components.ad.reward.c.i
        public final void a() {
            a.this.k = true;
            a.this.c.setText(a.j[2]);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.f2092a.D = i;
        if (!l.c(this.f)) {
            this.f2254b.setText(String.valueOf(i));
        } else if (this.k) {
        } else {
            this.c.setText(String.format(j[0], Integer.valueOf(i)));
        }
    }

    private void e() {
        AdTemplate adTemplate = this.f2092a.g;
        this.f = adTemplate;
        this.g = com.kwad.sdk.core.response.a.d.i(adTemplate);
        this.h = this.f2092a.k;
        long a2 = l.a(com.kwad.sdk.core.response.a.a.d(this.g), this.g) / 1000;
        if (l.c(this.f)) {
            this.e.setVisibility(0);
            this.e.setOnClickListener(this);
            this.c.setText(String.format(j[0], Long.valueOf(a2)));
            this.f2254b.setVisibility(8);
        } else {
            this.e.setVisibility(8);
            this.f2254b.setText(String.valueOf(a2));
            this.f2254b.setVisibility(0);
            this.f2254b.setAlpha(1.0f);
        }
        com.kwad.components.ad.reward.c.a().a(this.m);
        this.f2092a.j.a(this.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.d.setAlpha(0.0f);
        this.d.setVisibility(0);
        this.d.setOnClickListener(this);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.a.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                a.this.f2254b.setVisibility(8);
            }
        });
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.a.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a.this.f2254b.setAlpha(1.0f - floatValue);
                a.this.d.setAlpha(floatValue);
            }
        });
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.f2092a.f2032b.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f2092a.c != null) {
            this.f2092a.c.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        com.kwad.sdk.core.report.a.a(this.f, 41, this.f2092a.h.getTouchCoords(), this.f2092a.e);
        this.f2092a.f2032b.a();
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.a(this.f2092a)) {
            this.f2092a.a(this);
        } else {
            e();
        }
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        if ("ksad-video-top-bar".equals(str)) {
            e();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2254b = (TextView) b(R.id.ksad_video_count_down);
        this.d = (ImageView) b(R.id.ksad_detail_reward_icon);
        this.c = (TextView) b(R.id.ksad_reward_deep_task_count_down);
        this.e = b(R.id.ksad_detail_reward_deep_task_view);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        com.kwad.components.ad.reward.c.a().b(this.m);
        this.f2092a.j.b(this.l);
        this.f2092a.b(this);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.i = false;
        this.k = false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.d || view == this.e) {
            com.kwad.components.core.c.a.a.a(new a.C0278a(view.getContext()).a(this.f).a(this.h).a(2).a(this.f2092a.j.i()).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.a.5
                @Override // com.kwad.components.core.c.a.a.b
                public final void a() {
                    a.this.k();
                }
            }));
        }
    }
}

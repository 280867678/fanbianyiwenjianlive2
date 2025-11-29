package com.kwad.components.ad.reward.presenter.platdetail.kwai;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.components.ad.reward.c.d {

    /* renamed from: b  reason: collision with root package name */
    private ImageView f2262b;
    private TextView c;
    private AdTemplate d;
    private AdInfo e;
    private boolean f = false;
    private View g = null;
    private long h = -1;
    private final g i = new h() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.c.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            if (c.this.h >= 0) {
                if (j2 <= Math.min(Math.min(c.this.h, com.kwad.sdk.core.response.a.a.r(c.this.e)), j)) {
                    return;
                }
                c.this.e();
            }
        }
    };
    private final com.kwad.components.ad.reward.c.e j = new com.kwad.components.ad.reward.c.e() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.c.2
        @Override // com.kwad.components.ad.reward.c.e
        public final void a() {
            c.this.f = true;
            c.this.e();
        }
    };

    private void d() {
        AdTemplate adTemplate = this.f2092a.g;
        this.d = adTemplate;
        this.e = com.kwad.sdk.core.response.a.d.i(adTemplate);
        this.f2092a.j.a(this.i);
        this.f2092a.r.add(this.j);
        this.h = com.kwad.sdk.core.response.a.a.q(this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.g.getVisibility() == 0) {
            return;
        }
        this.g.setAlpha(0.0f);
        this.g.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.c.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c.this.g.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.start();
        this.g.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.a(this.f2092a)) {
            this.f2092a.a(this);
        } else {
            d();
        }
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        if ("ksad-video-top-bar".equals(str)) {
            d();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        ImageView imageView;
        int i;
        View view;
        super.i_();
        this.f2262b = (ImageView) b(R.id.ksad_detail_close_btn);
        this.c = (TextView) b(R.id.ksad_top_toolbar_close_tip);
        if (!TextUtils.isEmpty(com.kwad.components.ad.reward.kwai.b.c())) {
            this.c.setText(com.kwad.components.ad.reward.kwai.b.c());
            this.f2262b.setVisibility(8);
            view = this.c;
        } else {
            if (com.kwad.components.ad.reward.kwai.b.b() == 0) {
                imageView = this.f2262b;
                i = R.drawable.ksad_page_close;
            } else {
                imageView = this.f2262b;
                i = R.drawable.ksad_video_skip_icon;
            }
            imageView.setImageResource(i);
            this.c.setVisibility(8);
            view = this.f2262b;
        }
        this.g = view;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
        this.f2092a.j.b(this.i);
        this.f2092a.r.remove(this.j);
        this.g.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.g) {
            com.kwad.components.ad.reward.presenter.e.a(this.f2092a, this.f, this.f2092a.l());
        }
    }
}

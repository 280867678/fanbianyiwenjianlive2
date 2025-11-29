package com.kwad.components.ad.fullscreen.b.kwai;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class d extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.components.ad.reward.c.d {

    /* renamed from: b  reason: collision with root package name */
    private ImageView f1614b;
    private TextView c;
    private AdTemplate e;
    private View d = null;
    private com.kwad.components.ad.reward.c.e f = new com.kwad.components.ad.reward.c.e() { // from class: com.kwad.components.ad.fullscreen.b.kwai.d.1
        @Override // com.kwad.components.ad.reward.c.e
        public final void a() {
            d.this.e();
        }
    };
    private g g = new h() { // from class: com.kwad.components.ad.fullscreen.b.kwai.d.2
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            if (j2 >= com.kwad.sdk.core.response.a.a.t(com.kwad.sdk.core.response.a.d.i(d.this.e))) {
                d.this.e();
            }
        }
    };

    private void d() {
        this.e = this.f2092a.g;
        this.f2092a.j.a(this.g);
        this.f2092a.r.add(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.d.getVisibility() == 0) {
            return;
        }
        this.d.setAlpha(0.0f);
        this.d.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.fullscreen.b.kwai.d.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                d.this.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.start();
        this.d.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.b(this.f2092a)) {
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
        this.f1614b = (ImageView) b(R.id.ksad_skip_icon);
        this.c = (TextView) b(R.id.ksad_top_toolbar_close_tip);
        if (!TextUtils.isEmpty(com.kwad.components.ad.fullscreen.kwai.b.b())) {
            this.c.setText(com.kwad.components.ad.fullscreen.kwai.b.b());
            this.f1614b.setVisibility(8);
            view = this.c;
        } else {
            if (com.kwad.components.ad.fullscreen.kwai.b.a() == 0) {
                imageView = this.f1614b;
                i = R.drawable.ksad_page_close;
            } else {
                imageView = this.f1614b;
                i = R.drawable.ksad_video_skip_icon;
            }
            imageView.setImageResource(i);
            this.c.setVisibility(8);
            view = this.f1614b;
        }
        this.d = view;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
        this.f2092a.j.b(this.g);
        this.f2092a.r.remove(this.f);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.d) {
            com.kwad.components.ad.reward.presenter.e.a(this.f2092a, false, this.f2092a.l());
        }
    }
}

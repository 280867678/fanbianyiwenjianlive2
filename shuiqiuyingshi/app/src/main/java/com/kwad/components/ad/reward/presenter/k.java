package com.kwad.components.ad.reward.presenter;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.R;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class k extends a implements View.OnClickListener, com.kwad.components.ad.reward.presenter.platdetail.actionbar.a {

    /* renamed from: b */
    private static long f2184b = 300;
    private ViewGroup c;
    private ImageView d;
    private TextView e;
    private boolean f;
    private float g;
    private WeakReference<View> h;
    private n i;
    private boolean j = false;
    private com.kwad.components.ad.reward.c.f k = new com.kwad.components.ad.reward.c.f() { // from class: com.kwad.components.ad.reward.presenter.k.1
        {
            k.this = this;
        }

        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            k.this.d();
        }
    };

    public k(n nVar) {
        this.i = nVar;
    }

    private void a(ViewGroup.LayoutParams layoutParams) {
        int i;
        if (layoutParams == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
        if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (layoutParams.height == -1) {
            i = this.c.getResources().getDimensionPixelSize(R.dimen.ksad_reward_playable_pre_tips_margin_bottom_without_actionbar);
        } else {
            int dimensionPixelSize = this.c.getResources().getDimensionPixelSize(R.dimen.ksad_reward_playable_pre_tips_margin_bottom);
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                View view = null;
                WeakReference<View> weakReference = this.h;
                if (weakReference != null) {
                    view = weakReference.get();
                }
                int i2 = marginLayoutParams2.height;
                if (i2 <= 0 && view != null) {
                    i2 = view.getHeight();
                }
                marginLayoutParams.bottomMargin = i2 + marginLayoutParams2.bottomMargin + dimensionPixelSize;
                this.c.setLayoutParams(marginLayoutParams);
            }
            i = layoutParams.height + dimensionPixelSize;
        }
        marginLayoutParams.bottomMargin = i;
        this.c.setLayoutParams(marginLayoutParams);
    }

    private void e() {
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            return;
        }
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.ksad_playabel_pre_tips_icon);
        this.d = imageView;
        imageView.setBackgroundColor(u().getResources().getColor(R.color.ksad_playable_pre_tips_icon_bg));
        this.e = (TextView) this.c.findViewById(R.id.ksad_playabel_pre_tips_text);
        this.c.setOnClickListener(this);
    }

    private synchronized void g() {
        if (this.j) {
            return;
        }
        com.kwad.sdk.core.report.a.c(this.f2092a.g, (JSONObject) null, new com.kwad.sdk.core.report.f().c(PsExtractor.AUDIO_STREAM).a(this.f2092a.j.i()));
        this.j = true;
    }

    public Animator h() {
        ValueAnimator valueAnimator;
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.c, "translationX", u().getResources().getDimension(R.dimen.ksad_reward_playable_pre_tips_transx));
        Drawable background = this.d.getBackground();
        if (background instanceof ColorDrawable) {
            final ColorDrawable colorDrawable = (ColorDrawable) background;
            valueAnimator = com.kwad.sdk.widget.a.a(u().getResources().getColor(R.color.ksad_playable_pre_tips_icon_bg), u().getResources().getColor(R.color.ksad_reward_main_color));
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.k.3
                {
                    k.this = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    colorDrawable.setColor(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                }
            });
        } else {
            valueAnimator = null;
        }
        animatorSet.playTogether(ofFloat, valueAnimator, ObjectAnimator.ofFloat(this.e, "alpha", 0.0f, 1.0f));
        animatorSet.setDuration(f2184b);
        return animatorSet;
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (this.c == null) {
            ViewStub viewStub = (ViewStub) b(R.id.ksad_playable_pre_tips_stub);
            this.c = (ViewGroup) (viewStub != null ? viewStub.inflate() : b(R.id.ksad_playable_pre_tips_root));
            e();
        }
        if (!this.f2092a.i()) {
            this.f2092a.m.a(this);
        } else if (com.kwad.sdk.core.response.a.b.a(u(), this.f2092a.g)) {
            a(new ViewGroup.LayoutParams(-1, -1));
        } else {
            a(new ViewGroup.LayoutParams(-1, this.c.getResources().getDimensionPixelSize(R.dimen.ksad_reward_js_actionbar_height)));
        }
        this.f2092a.a(this.k);
    }

    @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.a
    public final void a(RewardActionBarControl.ShowActionBarResult showActionBarResult, View view) {
        this.h = new WeakReference<>(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        com.kwad.sdk.core.d.b.a("RewardPlayablePreTips", "onActionBarShown: type: " + showActionBarResult + ", params.height: " + layoutParams.height + ", params.width: " + layoutParams.width);
        a(layoutParams);
    }

    public final void b(boolean z) {
        ViewGroup viewGroup = this.c;
        if (viewGroup == null || viewGroup.getVisibility() == 0) {
            return;
        }
        g();
        WeakReference<View> weakReference = this.h;
        if (weakReference != null && weakReference.get() != null) {
            a(this.h.get().getLayoutParams());
        }
        this.c.setVisibility(0);
        if (!z) {
            return;
        }
        this.c.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.k.2
            {
                k.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                k.this.h().start();
            }
        }, 2000L);
    }

    public final void d() {
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.g = com.kwad.components.ad.reward.kwai.b.h();
        this.f = !com.kwad.components.ad.reward.kwai.b.j() && com.kwad.components.ad.reward.kwai.b.i();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this.k);
        this.f2092a.m.b(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        com.kwad.components.ad.reward.b.a().a(PlayableSource.PENDANT_CLICK_NOT_AUTO);
        com.kwad.sdk.core.report.a.a(this.f2092a.g, new com.kwad.sdk.core.report.f().c(PsExtractor.AUDIO_STREAM).a(this.f2092a.j.i()));
    }
}

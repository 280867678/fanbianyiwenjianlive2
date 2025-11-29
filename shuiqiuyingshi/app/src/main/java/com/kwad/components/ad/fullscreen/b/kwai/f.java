package com.kwad.components.ad.fullscreen.b.kwai;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.l.n;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.utils.az;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.sdk.core.f.b {

    /* renamed from: b  reason: collision with root package name */
    private AdInfo f1618b;
    private com.kwad.sdk.core.f.d c;
    private Vibrator d;
    private ViewGroup e;
    private TextView f;
    private TextView g;
    private ImageView h;
    private FrameLayout i;
    private ImageView j;
    private FrameLayout k;
    private TextView l;
    private Animator n;
    private boolean m = false;
    private com.kwad.components.ad.reward.c.f o = new com.kwad.components.ad.reward.c.f() { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.1
        @Override // com.kwad.components.ad.reward.c.f
        public final void d_() {
            f.this.m = true;
            if (f.this.e != null) {
                f.this.e.setVisibility(8);
            }
            if (f.this.k != null) {
                f.this.k.setVisibility(8);
            }
            if (f.this.c != null) {
                f.this.c.b(f.this.u());
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public Animator a(float f, float f2) {
        if (this.e == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Resources resources = this.e.getResources();
        Animator a2 = n.a(this.h, null, 100L, 16.0f);
        a2.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                f.this.h.setPivotX(f.this.h.getWidth());
                f.this.h.setPivotY(f.this.h.getHeight());
            }
        });
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.e, "translationX", f - (this.e.getLeft() + (this.e.getWidth() / 2.0f)));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.e, "translationY", f2 - (this.e.getTop() + (this.e.getHeight() / 2.0f)));
        float dimension = resources.getDimension(R.dimen.ksad_fullscreen_shake_tips_height);
        final float dimension2 = resources.getDimension(R.dimen.ksad_fullscreen_shake_tips_icon_size);
        float width = this.i.getWidth();
        float width2 = this.h.getWidth();
        if (width == 0.0f || width2 == 0.0f) {
            return null;
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(width, dimension);
        ofFloat3.addUpdateListener(new com.kwad.components.ad.widget.a(this.j) { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.8
            @Override // com.kwad.components.ad.widget.a
            public final void a(ViewGroup.LayoutParams layoutParams, Object obj) {
                float floatValue = ((Float) obj).floatValue();
                if (layoutParams != null) {
                    int i = (int) floatValue;
                    layoutParams.height = i;
                    layoutParams.width = i;
                }
            }
        });
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(width2, dimension2);
        ofFloat4.addUpdateListener(new com.kwad.components.ad.widget.a(this.h) { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.9
            @Override // com.kwad.components.ad.widget.a
            public final void a(ViewGroup.LayoutParams layoutParams, Object obj) {
                float floatValue = ((Float) obj).floatValue();
                if (layoutParams != null) {
                    int i = (int) floatValue;
                    layoutParams.height = i;
                    layoutParams.width = i;
                }
            }
        });
        int color = resources.getColor(R.color.ksad_shake_icon_bg_start_color);
        final int color2 = resources.getColor(R.color.ksad_reward_main_color);
        final int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ksad_fullscreen_shake_tips_icon_stroke_size);
        ValueAnimator a3 = com.kwad.sdk.widget.a.a(color, color2);
        a3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                GradientDrawable gradientDrawable = (GradientDrawable) f.this.j.getBackground();
                gradientDrawable.mutate();
                gradientDrawable.setColor(intValue);
                if (intValue == color2) {
                    gradientDrawable.setStroke(dimensionPixelSize, -1);
                }
                f.this.j.setBackground(gradientDrawable);
            }
        });
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat5.setDuration(200L);
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f.this.f.setAlpha(floatValue);
                f.this.g.setAlpha(floatValue);
            }
        });
        ValueAnimator ofFloat6 = ValueAnimator.ofFloat(this.f.getHeight(), 0.0f);
        ofFloat6.addUpdateListener(new com.kwad.components.ad.widget.a(this.f) { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.12
            @Override // com.kwad.components.ad.widget.a
            public final void a(ViewGroup.LayoutParams layoutParams, Object obj) {
                layoutParams.height = (int) ((Float) obj).floatValue();
            }
        });
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(this.g.getHeight(), 0.0f);
        ofFloat7.addUpdateListener(new com.kwad.components.ad.widget.a(this.g) { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.13
            @Override // com.kwad.components.ad.widget.a
            public final void a(ViewGroup.LayoutParams layoutParams, Object obj) {
                layoutParams.height = (int) ((Float) obj).floatValue();
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(500L);
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, a3, ofFloat6, ofFloat7);
        AnimatorSet animatorSet3 = new AnimatorSet();
        final Animator clone = a2.clone();
        clone.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.2
            private boolean d = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.d = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (!this.d) {
                    clone.start();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                f.this.h.setPivotX(dimension2);
                f.this.h.setPivotY(dimension2);
            }
        });
        final ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
        final ValueAnimator duration = ValueAnimator.ofFloat(0.0f, resources.getDimension(R.dimen.ksad_fullscreen_shake_tips_width)).setDuration(500L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    if (f.this.k == null) {
                        duration.cancel();
                    } else if (f.this.m) {
                        f.this.k.setVisibility(8);
                        duration.cancel();
                    } else {
                        f.this.k.setVisibility(0);
                        layoutParams.width = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        f.this.k.setLayoutParams(layoutParams);
                    }
                } catch (Exception e) {
                    com.kwad.sdk.core.d.b.b(e);
                    com.kwad.components.core.b.a.a(e);
                }
            }
        });
        animatorSet3.playTogether(clone, duration, ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 1.0f).setDuration(500L));
        animatorSet.playSequentially(a2, a2.clone(), a2.clone(), ofFloat5, animatorSet2, animatorSet3);
        return animatorSet;
    }

    private static String a(l lVar, AdInfo adInfo) {
        String q = com.kwad.sdk.core.response.a.b.q(adInfo);
        com.kwad.components.core.c.a.b bVar = lVar.k;
        if (!com.kwad.sdk.core.response.a.a.I(adInfo) || bVar == null) {
            return q;
        }
        int a2 = bVar.a();
        AdMatrixInfo.DownloadTexts r = com.kwad.sdk.core.response.a.b.r(adInfo);
        return a2 != 8 ? a2 != 12 ? r.adActionDescription : r.openAppLabel : r.installAppLabel;
    }

    private void a(AdInfo adInfo) {
        String p = com.kwad.sdk.core.response.a.b.p(adInfo);
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(p);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setText(p);
        }
        String a2 = a(this.f2092a, adInfo);
        TextView textView3 = this.g;
        if (textView3 != null) {
            textView3.setText("或点击" + a2);
        }
    }

    private void e() {
        final AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) b(R.id.ksad_root_container);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(u()).inflate(R.layout.ksad_shake_center, (ViewGroup) adBaseFrameLayout, false);
        this.e = viewGroup;
        viewGroup.setVisibility(0);
        Resources resources = this.e.getResources();
        final int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ksad_fullscreen_shake_tips_icon_marginLeft);
        final int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.ksad_fullscreen_shake_tips_icon_marginBottom);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.ksad_fullscreen_shake_tips_title_marginBottom);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.ksad_fullscreen_shake_tips_height);
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(u()).inflate(R.layout.ksad_shake_tips_title, (ViewGroup) adBaseFrameLayout, false);
        this.k = frameLayout;
        this.l = (TextView) frameLayout.findViewById(R.id.ksad_shake_tips_label);
        this.k.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, dimensionPixelSize4);
        layoutParams.leftMargin = dimensionPixelSize;
        layoutParams.bottomMargin = dimensionPixelSize3;
        layoutParams.gravity = 83;
        adBaseFrameLayout.addView(this.k, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        adBaseFrameLayout.addView(this.e, layoutParams2);
        com.kwad.sdk.core.report.a.c(this.f2092a.g, 185, (JSONObject) null);
        this.e.post(new Runnable() { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.6
            @Override // java.lang.Runnable
            public final void run() {
                int height = adBaseFrameLayout.getHeight();
                f fVar = f.this;
                fVar.n = fVar.a(dimensionPixelSize, height - dimensionPixelSize2);
                if (f.this.n != null) {
                    f.this.n.start();
                }
            }
        });
    }

    private void g() {
        this.f = (TextView) this.e.findViewById(R.id.ksad_shake_center_title);
        this.g = (TextView) this.e.findViewById(R.id.ksad_shake_center_sub_title);
        this.h = (ImageView) this.e.findViewById(R.id.ksad_shake_center_icon);
        this.i = (FrameLayout) this.e.findViewById(R.id.ksad_shake_center_circle_area);
        this.j = (ImageView) this.e.findViewById(R.id.ksad_shake_center_circle_area_bg);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.l.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f1618b = com.kwad.sdk.core.response.a.d.i(this.f2092a.g);
        if (!com.kwad.components.ad.fullscreen.a.a.a(u(), this.f2092a.g)) {
            return;
        }
        this.f2092a.a(this.o);
        e();
        g();
        a(this.f1618b);
        float o = com.kwad.sdk.core.response.a.b.o(this.f1618b);
        com.kwad.sdk.core.f.d dVar = this.c;
        if (dVar == null) {
            com.kwad.sdk.core.f.d dVar2 = new com.kwad.sdk.core.f.d(o);
            this.c = dVar2;
            dVar2.a(this);
        } else {
            dVar.a(o);
        }
        this.c.a(u());
        Context u = u();
        if (u != null) {
            this.d = (Vibrator) u.getSystemService("vibrator");
        }
        com.kwad.components.ad.fullscreen.a.a.a(u());
    }

    @Override // com.kwad.sdk.core.f.b
    public final void a(double d) {
        com.kwad.sdk.core.lifecycle.a.c();
        Activity e = com.kwad.sdk.core.lifecycle.a.e();
        Activity s = s();
        boolean z = s != null && s.equals(e);
        if (com.kwad.components.core.c.kwai.b.a() || !z) {
            az.a(new Runnable() { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.4
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.c.a();
                }
            }, null, 500L);
            return;
        }
        if (this.f2092a != null) {
            com.kwad.sdk.core.report.f fVar = new com.kwad.sdk.core.report.f();
            fVar.a(d);
            this.f2092a.a(u(), 157, 1, 0L, false, fVar);
        }
        az.a(new Runnable() { // from class: com.kwad.components.ad.fullscreen.b.kwai.f.5
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.core.d.b.a("ShakePresenter", "onShakeEvent openGate2");
                f.this.c.a();
            }
        }, null, 500L);
        az.a(u(), this.d);
    }

    @Override // com.kwad.sdk.core.f.b
    public final void d() {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.m = false;
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            if (viewGroup.getParent() != null) {
                ((ViewGroup) this.e.getParent()).removeView(this.e);
            }
            this.e = null;
        }
        az.b(u(), this.d);
        this.d = null;
        Animator animator = this.n;
        if (animator != null) {
            animator.cancel();
            this.n = null;
        }
        this.f2092a.b(this.o);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f2092a.a(u(), 158, 1);
    }
}

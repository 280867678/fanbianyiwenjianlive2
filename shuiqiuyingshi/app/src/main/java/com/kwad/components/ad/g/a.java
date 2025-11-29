package com.kwad.components.ad.g;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.ad.widget.tailframe.appbar.b;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    private View f1648a;

    /* renamed from: b */
    private View f1649b;
    private Button c;
    private Button d;
    private Animator e;
    private boolean f = false;

    public a(View view) {
        this.f1648a = view;
        e();
    }

    private static Animator a(final View view, float f, final float f2, long j) {
        final float f3 = f / f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f2);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        final float dimension = view.getResources().getDimension(R.dimen.ksad_reward_apk_info_card_actionbar_text_size);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.g.a.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = f3 * floatValue;
                float f5 = f2;
                if (f5 != 0.0f) {
                    float f6 = (floatValue / f5) * dimension;
                    View view2 = view;
                    if (view2 instanceof TextView) {
                        ((TextView) view2).setTextSize(0, f6);
                    }
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = (int) floatValue;
                    layoutParams.width = (int) f4;
                    view.setLayoutParams(layoutParams);
                }
            }
        });
        return ofFloat;
    }

    private static Animator a(View view, long j) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        return ofFloat;
    }

    private static Animator a(final View view, View view2, int i, int i2, long j, long j2) {
        Animator a2 = a(view, 200L);
        float f = i;
        float f2 = i2;
        Animator a3 = a(view2, f, f2, 200L);
        a3.addListener(new b() { // from class: com.kwad.components.ad.g.a.2
            @Override // com.kwad.components.ad.widget.tailframe.appbar.b, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setAlpha(1.0f);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = 0;
                    layoutParams.height = 0;
                    view.setLayoutParams(layoutParams);
                }
            }
        });
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 1.0f);
        ofFloat.setDuration(1600L);
        Animator a4 = a(view2, 200L);
        Animator a5 = a(view, f, f2, 200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(a2, a3, ofFloat, a4, a5);
        return animatorSet;
    }

    private void e() {
        this.c = (Button) this.f1648a.findViewById(R.id.ksad_reward_apk_info_install_action);
        this.d = (Button) this.f1648a.findViewById(R.id.ksad_reward_apk_info_install_start);
        this.f1649b = this.f1648a.findViewById(R.id.ksad_reward_apk_info_install_container);
    }

    public final void a() {
        com.kwad.sdk.core.d.b.a("ApkInstallAnimHelper", "startAnimation");
        int height = this.f1649b.getHeight();
        int width = this.f1649b.getWidth();
        if (height == 0 || width == 0) {
            return;
        }
        if (this.e == null) {
            Animator a2 = a(this.d, this.c, width, height, 1600L, 200L);
            this.e = a2;
            a2.addListener(new b() { // from class: com.kwad.components.ad.g.a.1
                {
                    a.this = this;
                }

                @Override // com.kwad.components.ad.widget.tailframe.appbar.b, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(final Animator animator) {
                    if (a.this.f) {
                        return;
                    }
                    az.a(new Runnable() { // from class: com.kwad.components.ad.g.a.1.1
                        {
                            AnonymousClass1.this = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            animator.start();
                        }
                    }, null, 1600L);
                }
            });
        }
        com.kwad.sdk.core.d.b.a("ApkInstallAnimHelper", "mAnimator isStarted: " + this.e.isStarted());
        if (!this.e.isStarted()) {
            com.kwad.sdk.core.d.b.a("ApkInstallAnimHelper", "mAnimator.start()");
            this.e.start();
        }
        this.f = false;
    }

    public final void b() {
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
            this.f = true;
        }
    }

    public final void c() {
        this.f = true;
    }

    public final void d() {
        b();
    }
}

package com.kwad.components.ad.reward.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.l.j;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.core.widget.f;
import com.kwad.sdk.R;
import com.kwad.sdk.core.d.b;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.a.a;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public class KsAuthorIconView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f2287a;

    /* renamed from: b  reason: collision with root package name */
    private KSCornerImageView f2288b;
    private KSCornerImageView c;
    private KSCornerImageView d;
    private KSCornerImageView e;
    private TextView f;
    private View g;
    private ImageView h;

    public KsAuthorIconView(Context context) {
        super(context);
        a(context);
    }

    public KsAuthorIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public KsAuthorIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public KsAuthorIconView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Animator a(View view) {
        float width = view.getWidth();
        if (width <= 0.0f) {
            return null;
        }
        float f = 1.2f * width;
        b.a("KsAuthorIconView", "getIconScaleAnimator size: " + width + ", endSize: " + f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(width, f);
        ofFloat.addUpdateListener(b(view));
        Interpolator create = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        ofFloat.setDuration(500L);
        ofFloat.setInterpolator(create);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f, width);
        ofFloat2.addUpdateListener(b(view));
        Interpolator create2 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        ofFloat2.setDuration(500L);
        ofFloat2.setInterpolator(create2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator a(View view, long j) {
        if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(view.getWidth(), getResources().getDimension(R.dimen.ksad_reward_author_width));
        ofFloat.addUpdateListener(b(view));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        Interpolator create = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(create);
        animatorSet.playTogether(ofFloat, ofFloat2);
        return animatorSet;
    }

    private void a(Context context) {
        inflate(context, R.layout.ksad_author_icon, this);
        this.f2287a = (ViewGroup) findViewById(R.id.ksad_author_icon_frame);
        this.c = (KSCornerImageView) findViewById(R.id.ksad_author_icon);
        this.f2288b = (KSCornerImageView) findViewById(R.id.ksad_author_icon_outer);
        this.d = (KSCornerImageView) findViewById(R.id.ksad_author_animator);
        this.e = (KSCornerImageView) findViewById(R.id.ksad_author_animator2);
        this.f = (TextView) findViewById(R.id.ksad_fans_count);
        this.g = findViewById(R.id.ksad_author_btn_follow);
        this.h = (ImageView) findViewById(R.id.ksad_author_arrow_down);
    }

    private void a(f fVar, Drawable drawable) {
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setStroke(getResources().getDimensionPixelSize(R.dimen.ksad_reward_author_icon_stroke_width), fVar.a());
        }
    }

    private static ValueAnimator.AnimatorUpdateListener b(final View view) {
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.widget.KsAuthorIconView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    int i = (int) floatValue;
                    layoutParams.width = i;
                    layoutParams.height = i;
                    view.setLayoutParams(layoutParams);
                }
            }
        };
    }

    public final void a(f fVar) {
        j.a(fVar, this);
        this.h.setImageResource(R.drawable.ksad_reward_follow_arrow_down);
        a(fVar, this.d.getBackground());
        a(fVar, this.f2288b.getBackground());
        a(fVar, this.e.getBackground());
        a(fVar, this.f2287a.getBackground());
    }

    public final void a(AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        String aZ = a.aZ(i);
        if (!TextUtils.isEmpty(aZ)) {
            KSImageLoader.loadImage(this.c, aZ, adTemplate);
        }
        this.f.setText(a.aW(i));
        this.d.post(new Runnable() { // from class: com.kwad.components.ad.reward.widget.KsAuthorIconView.1
            @Override // java.lang.Runnable
            public final void run() {
                KsAuthorIconView ksAuthorIconView = KsAuthorIconView.this;
                final Animator a2 = ksAuthorIconView.a(ksAuthorIconView.d, 900L);
                KsAuthorIconView ksAuthorIconView2 = KsAuthorIconView.this;
                final Animator a3 = ksAuthorIconView2.a(ksAuthorIconView2.e, 1000L);
                final Animator a4 = KsAuthorIconView.a(KsAuthorIconView.this.c);
                if (a2 == null || a3 == null || a4 == null) {
                    return;
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(a4, a2, a3);
                animatorSet.start();
                a4.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.widget.KsAuthorIconView.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        a2.start();
                        a3.start();
                        a4.start();
                    }
                });
            }
        });
    }
}

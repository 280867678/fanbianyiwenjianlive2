package com.kwad.components.ad.reflux;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.ad.reflux.KsRefluxContentView;
import com.kwad.components.ad.reward.b.c;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.d.b;

/* loaded from: classes6.dex */
public class KsRefluxView extends FrameLayout implements View.OnClickListener, KsRefluxContentView.a {

    /* renamed from: a  reason: collision with root package name */
    private KsAdWebView f1822a;

    /* renamed from: b  reason: collision with root package name */
    private KsRefluxNativeView f1823b;
    private View c;
    private ImageView d;
    private View e;
    private a f;
    private volatile boolean g = false;

    /* loaded from: classes6.dex */
    public interface a {
        void c();

        void d();
    }

    public KsRefluxView(Context context) {
        super(context);
        a(context);
    }

    public KsRefluxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public KsRefluxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public KsRefluxView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator a(final View view) {
        int measuredHeight = view.getMeasuredHeight();
        if (measuredHeight == 0) {
            return null;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(measuredHeight, getContext().getResources().getDimensionPixelOffset(R.dimen.ksad_reflux_back_height));
        ofInt.setDuration(300L);
        ofInt.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reflux.KsRefluxView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = intValue;
                    view.setLayoutParams(layoutParams);
                }
            }
        });
        return ofInt;
    }

    private Animator a(final View view, final View view2) {
        if (view == null || view2 == null || view.getMeasuredHeight() <= 0) {
            return null;
        }
        Drawable background = view2.getBackground();
        if (!(background instanceof GradientDrawable)) {
            return null;
        }
        final GradientDrawable gradientDrawable = (GradientDrawable) background;
        ValueAnimator ofInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reflux.KsRefluxView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = intValue;
                    view.setLayoutParams(layoutParams);
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(getResources().getDimension(R.dimen.ksad_reflux_title_bar_corner), 0.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reflux.KsRefluxView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b.a("KsRefluxView", "actionBar radii value: " + floatValue);
                gradientDrawable.setCornerRadii(new float[]{floatValue, floatValue, floatValue, floatValue, 0.0f, 0.0f, 0.0f, 0.0f});
                view2.setBackground(gradientDrawable);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
        animatorSet.playTogether(ofInt, ofFloat);
        return animatorSet;
    }

    private void a(Context context) {
        inflate(context, R.layout.ksad_reflux, this);
        this.c = findViewById(R.id.ksad_reflux_title_bar);
        this.d = (ImageView) findViewById(R.id.ksad_reflux_back);
        this.f1822a = (KsAdWebView) findViewById(R.id.ksad_reflux_webview);
        this.f1823b = (KsRefluxNativeView) findViewById(R.id.ksad_reflux_native);
        View findViewById = findViewById(R.id.ksad_reflux_close);
        this.e = findViewById;
        findViewById.setOnClickListener(this);
        this.d.setOnClickListener(this);
        ((KsRefluxContentView) findViewById(R.id.ksad_reflux_content)).setContentViewListener(this);
    }

    private void d() {
        if (e() || this.g) {
            return;
        }
        Animator a2 = a(this.d, this.c);
        a2.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reflux.KsRefluxView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                KsRefluxView.this.g = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                KsRefluxView.this.g = true;
            }
        });
        a2.start();
    }

    private boolean e() {
        ImageView imageView = this.d;
        return imageView != null && imageView.getMeasuredHeight() == 0;
    }

    public final void a(boolean z) {
        int i = 0;
        this.f1822a.setVisibility(z ? 0 : 4);
        KsRefluxNativeView ksRefluxNativeView = this.f1823b;
        if (z) {
            i = 8;
        }
        ksRefluxNativeView.setVisibility(i);
    }

    @Override // com.kwad.components.ad.reflux.KsRefluxContentView.a
    public final boolean a() {
        return e();
    }

    @Override // com.kwad.components.ad.reflux.KsRefluxContentView.a
    public final boolean b() {
        if (e()) {
            return false;
        }
        d();
        return true;
    }

    public final void c() {
        setVisibility(0);
        this.d.post(new Runnable() { // from class: com.kwad.components.ad.reflux.KsRefluxView.1
            @Override // java.lang.Runnable
            public final void run() {
                KsRefluxView ksRefluxView = KsRefluxView.this;
                Animator a2 = ksRefluxView.a(ksRefluxView.d);
                if (a2 != null) {
                    a2.start();
                }
                if (KsRefluxView.this.f != null) {
                    KsRefluxView.this.f.d();
                }
            }
        });
    }

    public KsRefluxNativeView getNativeView() {
        return this.f1823b;
    }

    public KsAdWebView getWebView() {
        return this.f1822a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f == null) {
            return;
        }
        if (view.equals(this.e)) {
            this.f.c();
        } else if (!view.equals(this.d)) {
        } else {
            d();
        }
    }

    public void setInnerAdInteractionListener(c cVar) {
        KsRefluxNativeView ksRefluxNativeView = this.f1823b;
        if (ksRefluxNativeView != null) {
            ksRefluxNativeView.setInnerAdInteractionListener(cVar);
        }
    }

    public void setViewListener(a aVar) {
        this.f = aVar;
    }
}

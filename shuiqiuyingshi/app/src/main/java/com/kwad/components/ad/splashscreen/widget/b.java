package com.kwad.components.ad.splashscreen.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: classes6.dex */
public abstract class b extends KSFrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private Animator f2467a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2468b;

    public b(Context context) {
        this(context, null, 0);
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2468b = false;
        a(context, attributeSet, i);
        d();
    }

    protected void a(Context context, AttributeSet attributeSet, int i) {
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void a_() {
        super.a_();
        Animator animator = this.f2467a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void c() {
        Animator animator = this.f2467a;
        if (animator != null) {
            animator.cancel();
            this.f2467a = null;
        }
        Animator e = e();
        this.f2467a = e;
        if (e != null) {
            e.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.widget.b.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    super.onAnimationCancel(animator2);
                    b.this.f();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    if (b.this.f2468b) {
                        return;
                    }
                    b.this.getInteractionView().postDelayed(new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.b.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.f2467a.start();
                        }
                    }, b.this.getAnimationDelayTime());
                }
            });
            this.f2467a.start();
        }
    }

    protected abstract void d();

    protected abstract Animator e();

    protected abstract void f();

    public final void g() {
        this.f2468b = true;
        Animator animator = this.f2467a;
        if (animator != null) {
            animator.cancel();
        }
    }

    protected abstract int getAnimationDelayTime();

    protected abstract View getInteractionView();
}

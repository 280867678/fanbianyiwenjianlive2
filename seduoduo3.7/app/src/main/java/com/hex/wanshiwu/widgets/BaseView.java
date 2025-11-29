package com.hex.wanshiwu.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public abstract class BaseView extends View {

    /* renamed from: com.hex.wanshiwu.widgets.BaseView$1 */
    /* loaded from: classes2.dex */
    public class C43581 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ BaseView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.mo8796a(valueAnimator);
        }
    }

    /* renamed from: com.hex.wanshiwu.widgets.BaseView$2 */
    /* loaded from: classes2.dex */
    public class C43592 extends AnimatorListenerAdapter {
        public final /* synthetic */ BaseView this$0;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            this.this$0.mo8797a(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
        }
    }

    public BaseView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public abstract void mo8798a();

    /* renamed from: a */
    public abstract void mo8797a(Animator animator);

    /* renamed from: a */
    public abstract void mo8796a(ValueAnimator valueAnimator);

    public BaseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo8798a();
    }
}

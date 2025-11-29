package com.hex.wanshiwu.widgets;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Build;
import android.view.View;
import com.hex.wanshiwu.widgets.ShimmerViewHelper;

/* loaded from: classes2.dex */
public class Shimmer {

    /* renamed from: a */
    public int f32423a = -1;

    /* renamed from: b */
    public long f32424b = 1000;

    /* renamed from: c */
    public long f32425c = 0;

    /* renamed from: d */
    public int f32426d = 0;

    /* renamed from: e */
    public Animator.AnimatorListener f32427e;

    /* renamed from: f */
    public ObjectAnimator f32428f;

    /* renamed from: com.hex.wanshiwu.widgets.Shimmer$1 */
    /* loaded from: classes2.dex */
    public class RunnableC43651 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f32429a;
        public final /* synthetic */ Shimmer this$0;

        @Override // java.lang.Runnable
        public void run() {
            ((ShimmerViewBase) this.f32429a).setShimmering(true);
            r3 = this.f32429a.getWidth();
            float f = 0.0f;
            this.this$0.f32428f = ObjectAnimator.ofFloat(this.f32429a, "gradientX", this.this$0.f32426d == 1 ? this.f32429a.getWidth() : 0.0f, f);
            this.this$0.f32428f.setRepeatCount(this.this$0.f32423a);
            this.this$0.f32428f.setDuration(this.this$0.f32424b);
            this.this$0.f32428f.setStartDelay(this.this$0.f32425c);
            this.this$0.f32428f.addListener(new Animator.AnimatorListener() { // from class: com.hex.wanshiwu.widgets.Shimmer.1.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ((ShimmerViewBase) RunnableC43651.this.f32429a).setShimmering(false);
                    if (Build.VERSION.SDK_INT < 16) {
                        RunnableC43651.this.f32429a.postInvalidate();
                    } else {
                        RunnableC43651.this.f32429a.postInvalidateOnAnimation();
                    }
                    RunnableC43651.this.this$0.f32428f = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
            if (this.this$0.f32427e != null) {
                this.this$0.f32428f.addListener(this.this$0.f32427e);
            }
            this.this$0.f32428f.start();
        }
    }

    /* renamed from: com.hex.wanshiwu.widgets.Shimmer$2 */
    /* loaded from: classes2.dex */
    public class C43672 implements ShimmerViewHelper.AnimationSetupCallback {

        /* renamed from: a */
        public final /* synthetic */ Runnable f32430a;

        @Override // com.hex.wanshiwu.widgets.ShimmerViewHelper.AnimationSetupCallback
        /* renamed from: a */
        public void mo8751a(View view) {
            this.f32430a.run();
        }
    }
}

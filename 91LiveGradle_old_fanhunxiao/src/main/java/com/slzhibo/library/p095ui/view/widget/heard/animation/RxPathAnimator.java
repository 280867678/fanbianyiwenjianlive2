package com.slzhibo.library.p095ui.view.widget.heard.animation;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import com.slzhibo.library.p095ui.view.widget.heard.animation.RxAbstractPathAnimator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.slzhibo.library.ui.view.widget.heard.animation.RxPathAnimator */
public class RxPathAnimator extends RxAbstractPathAnimator {
    private final AtomicInteger mCounter = new AtomicInteger(0);

    public RxPathAnimator(RxAbstractPathAnimator.Config config) {
        super(config);
    }

    public void start(boolean z, final View view, final ViewGroup viewGroup) {
        RxAbstractPathAnimator.Config config = this.mConfig;
        viewGroup.addView(view, new ViewGroup.LayoutParams(config.heartWidth, config.heartHeight));
        FloatAnimation floatAnimation = new FloatAnimation(z, createPath(this.mCounter, viewGroup, 2), randomRotation(), viewGroup, view);
        floatAnimation.setDuration((long) this.mConfig.animDuration);
        floatAnimation.setInterpolator(new LinearInterpolator());
        viewGroup.postDelayed(new Runnable(this) {
            /* class com.slzhibo.library.p095ui.view.widget.heard.animation.RxPathAnimator.RunnableC41121 */

            public void run() {
                viewGroup.removeView(view);
            }
        }, floatAnimation.getDuration());
        floatAnimation.setAnimationListener(new Animation.AnimationListener() {
            /* class com.slzhibo.library.p095ui.view.widget.heard.animation.RxPathAnimator.animationAnimation$AnimationListenerC41132 */

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                RxPathAnimator.this.mCounter.decrementAndGet();
            }

            public void onAnimationStart(Animation animation) {
                RxPathAnimator.this.mCounter.incrementAndGet();
            }
        });
        view.startAnimation(floatAnimation);
    }
}

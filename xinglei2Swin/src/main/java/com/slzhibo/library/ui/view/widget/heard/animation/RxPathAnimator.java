package com.slzhibo.library.ui.view.widget.heard.animation;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.LinearInterpolator;
import com.slzhibo.library.ui.view.widget.heard.animation.RxAbstractPathAnimator.Config;
import java.util.concurrent.atomic.AtomicInteger;

public class RxPathAnimator extends RxAbstractPathAnimator {
    private final AtomicInteger mCounter = new AtomicInteger(0);

    public RxPathAnimator(Config config) {
        super(config);
    }

    public void start(boolean z, final View view, final ViewGroup viewGroup) {
        Config config = this.mConfig;
        viewGroup.addView(view, new LayoutParams(config.heartWidth, config.heartHeight));
        Animation floatAnimation = new FloatAnimation(z, createPath(this.mCounter, viewGroup, 2), randomRotation(), viewGroup, view);
        floatAnimation.setDuration((long) this.mConfig.animDuration);
        floatAnimation.setInterpolator(new LinearInterpolator());
        viewGroup.postDelayed(new Runnable() {
            public void run() {
                viewGroup.removeView(view);
            }
        }, floatAnimation.getDuration());
        floatAnimation.setAnimationListener(new AnimationListener() {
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

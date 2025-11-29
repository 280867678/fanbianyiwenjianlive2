package com.tomatolive.library.ui.view.widget.heard.animation;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import com.tomatolive.library.ui.view.widget.heard.animation.RxAbstractPathAnimator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class RxPathAnimator extends RxAbstractPathAnimator {
    private final AtomicInteger mCounter = new AtomicInteger(0);
    private Handler mHandler = new Handler(Looper.getMainLooper());

    public RxPathAnimator(RxAbstractPathAnimator.Config config) {
        super(config);
    }

    @Override // com.tomatolive.library.ui.view.widget.heard.animation.RxAbstractPathAnimator
    public void start(final View view, final ViewGroup viewGroup) {
        RxAbstractPathAnimator.Config config = this.mConfig;
        viewGroup.addView(view, new ViewGroup.LayoutParams(config.heartWidth, config.heartHeight));
        FloatAnimation floatAnimation = new FloatAnimation(createPath(this.mCounter, viewGroup, 2), randomRotation(), viewGroup, view);
        floatAnimation.setDuration(this.mConfig.animDuration);
        floatAnimation.setInterpolator(new LinearInterpolator());
        floatAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tomatolive.library.ui.view.widget.heard.animation.RxPathAnimator.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                RxPathAnimator.this.mHandler.post(new Runnable() { // from class: com.tomatolive.library.ui.view.widget.heard.animation.RxPathAnimator.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1 r0 = AnonymousClass1.this;
                        viewGroup.removeView(view);
                    }
                });
                RxPathAnimator.this.mCounter.decrementAndGet();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                RxPathAnimator.this.mCounter.incrementAndGet();
            }
        });
        floatAnimation.setInterpolator(new LinearInterpolator());
        view.startAnimation(floatAnimation);
    }
}

package p067e.slzhibo.library.utils;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.p060wj.rebound.SimpleSpringListener;
import com.p060wj.rebound.Spring;
import com.p060wj.rebound.SpringConfig;
import com.p060wj.rebound.SpringSystem;

/* renamed from: e.t.a.i.f */
/* loaded from: classes2.dex */
public class AnimUtils {

    /* compiled from: AnimUtils.java */
    /* renamed from: e.t.a.i.f$a  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static class animationAnimation$AnimationListenerC5981a implements Animation.AnimationListener {

        /* renamed from: b */
        public final /* synthetic */ View f20063b;

        public animationAnimation$AnimationListenerC5981a(View view) {
            this.f20063b = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f20063b.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: AnimUtils.java */
    /* renamed from: e.t.a.i.f$b */
    /* loaded from: classes2.dex */
    public static class C5982b extends SimpleSpringListener {

        /* renamed from: a */
        public final /* synthetic */ View f20064a;

        public C5982b(View view) {
            this.f20064a = view;
        }

        @Override // com.p060wj.rebound.SimpleSpringListener, com.p060wj.rebound.SpringListener
        public void onSpringUpdate(Spring spring) {
            super.onSpringUpdate(spring);
            float currentValue = (float) spring.getCurrentValue();
            this.f20064a.setScaleX(currentValue);
            this.f20064a.setScaleY(currentValue);
        }
    }

    /* compiled from: AnimUtils.java */
    /* renamed from: e.t.a.i.f$c */
    /* loaded from: classes2.dex */
    public static class C5983c extends SimpleSpringListener {

        /* renamed from: a */
        public final /* synthetic */ View f20065a;

        public C5983c(View view) {
            this.f20065a = view;
        }

        @Override // com.p060wj.rebound.SimpleSpringListener, com.p060wj.rebound.SpringListener
        public void onSpringUpdate(Spring spring) {
            super.onSpringUpdate(spring);
            float currentValue = (float) spring.getCurrentValue();
            this.f20065a.setScaleX(currentValue);
            this.f20065a.setScaleY(currentValue);
        }
    }

    /* renamed from: a */
    public static void m1593a(View view) {
        m1591a(view, 300L);
    }

    /* renamed from: b */
    public static void m1590b(View view) {
        Spring createSpring = SpringSystem.create().createSpring();
        createSpring.setCurrentValue(1.5d);
        createSpring.setSpringConfig(new SpringConfig(50.0d, 3.0d));
        createSpring.addListener(new C5983c(view));
        createSpring.setEndValue(1.0d);
    }

    /* renamed from: c */
    public static void m1589c(View view) {
        Spring createSpring = SpringSystem.create().createSpring();
        createSpring.setCurrentValue(1.100000023841858d);
        createSpring.setSpringConfig(new SpringConfig(40.0d, 7.0d));
        createSpring.addListener(new C5982b(view));
        createSpring.setEndValue(1.0d);
    }

    /* renamed from: a */
    public static void m1591a(View view, long j) {
        if (view != null && view.getVisibility() == 0) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(j);
            alphaAnimation.setFillAfter(false);
            alphaAnimation.setAnimationListener(new animationAnimation$AnimationListenerC5981a(view));
            view.startAnimation(alphaAnimation);
        }
    }

    /* renamed from: a */
    public static ObjectAnimator m1592a(View view, float f, long j) {
        if (view == null) {
            return null;
        }
        float f2 = -f;
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofKeyframe(View.ROTATION, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, f2), Keyframe.ofFloat(0.2f, f), Keyframe.ofFloat(0.3f, f2), Keyframe.ofFloat(0.4f, f), Keyframe.ofFloat(0.5f, f2), Keyframe.ofFloat(0.6f, f), Keyframe.ofFloat(0.7f, f2), Keyframe.ofFloat(0.8f, f), Keyframe.ofFloat(0.9f, f2), Keyframe.ofFloat(1.0f, 0.0f)));
        ofPropertyValuesHolder.setDuration(j);
        ofPropertyValuesHolder.setRepeatCount(-1);
        return ofPropertyValuesHolder;
    }

    /* renamed from: a */
    public static void m1594a(ObjectAnimator objectAnimator, View view) {
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotation(0.0f);
    }
}

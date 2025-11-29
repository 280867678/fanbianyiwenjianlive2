package e.t.a.i;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.wj.rebound.SimpleSpringListener;
import com.wj.rebound.Spring;
import com.wj.rebound.SpringConfig;
import com.wj.rebound.SpringSystem;

/* compiled from: AnimUtils.java */
/* loaded from: classes2.dex */
public class f {

    /* compiled from: AnimUtils.java */
    /* loaded from: classes2.dex */
    public static class a implements Animation.AnimationListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f13861b;

        public a(View view) {
            this.f13861b = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f13861b.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: AnimUtils.java */
    /* loaded from: classes2.dex */
    public static class b extends SimpleSpringListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f13862a;

        public b(View view) {
            this.f13862a = view;
        }

        @Override // com.wj.rebound.SimpleSpringListener, com.wj.rebound.SpringListener
        public void onSpringUpdate(Spring spring) {
            super.onSpringUpdate(spring);
            float currentValue = (float) spring.getCurrentValue();
            this.f13862a.setScaleX(currentValue);
            this.f13862a.setScaleY(currentValue);
        }
    }

    /* compiled from: AnimUtils.java */
    /* loaded from: classes2.dex */
    public static class c extends SimpleSpringListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f13863a;

        public c(View view) {
            this.f13863a = view;
        }

        @Override // com.wj.rebound.SimpleSpringListener, com.wj.rebound.SpringListener
        public void onSpringUpdate(Spring spring) {
            super.onSpringUpdate(spring);
            float currentValue = (float) spring.getCurrentValue();
            this.f13863a.setScaleX(currentValue);
            this.f13863a.setScaleY(currentValue);
        }
    }

    public static void a(View view) {
        a(view, 300L);
    }

    public static void b(View view) {
        Spring createSpring = SpringSystem.create().createSpring();
        createSpring.setCurrentValue(1.5d);
        createSpring.setSpringConfig(new SpringConfig(50.0d, 3.0d));
        createSpring.addListener(new c(view));
        createSpring.setEndValue(1.0d);
    }

    public static void c(View view) {
        Spring createSpring = SpringSystem.create().createSpring();
        createSpring.setCurrentValue(1.100000023841858d);
        createSpring.setSpringConfig(new SpringConfig(40.0d, 7.0d));
        createSpring.addListener(new b(view));
        createSpring.setEndValue(1.0d);
    }

    public static void a(View view, long j) {
        if (view != null && view.getVisibility() == 0) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(j);
            alphaAnimation.setFillAfter(false);
            alphaAnimation.setAnimationListener(new a(view));
            view.startAnimation(alphaAnimation);
        }
    }

    public static ObjectAnimator a(View view, float f2, long j) {
        if (view == null) {
            return null;
        }
        float f3 = -f2;
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofKeyframe(View.ROTATION, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, f3), Keyframe.ofFloat(0.2f, f2), Keyframe.ofFloat(0.3f, f3), Keyframe.ofFloat(0.4f, f2), Keyframe.ofFloat(0.5f, f3), Keyframe.ofFloat(0.6f, f2), Keyframe.ofFloat(0.7f, f3), Keyframe.ofFloat(0.8f, f2), Keyframe.ofFloat(0.9f, f3), Keyframe.ofFloat(1.0f, 0.0f)));
        ofPropertyValuesHolder.setDuration(j);
        ofPropertyValuesHolder.setRepeatCount(-1);
        return ofPropertyValuesHolder;
    }

    public static void a(ObjectAnimator objectAnimator, View view) {
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotation(0.0f);
    }
}

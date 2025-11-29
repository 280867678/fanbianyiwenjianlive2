package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.AnimationHandler;
import androidx.dynamicanimation.animation.DynamicAnimation;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class DynamicAnimation<T extends DynamicAnimation<T>> implements AnimationHandler.AnimationFrameCallback {

    /* renamed from: a */
    public static final ViewProperty f3977a = new ViewProperty("translationX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setTranslationX(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getTranslationX();
        }
    };

    /* renamed from: b */
    public static final ViewProperty f3978b = new ViewProperty("translationY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.2
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setTranslationY(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getTranslationY();
        }
    };

    /* renamed from: c */
    public static final ViewProperty f3979c = new ViewProperty("translationZ") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.3
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            ViewCompat.m39625b(view, f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return ViewCompat.m39674C(view);
        }
    };

    /* renamed from: d */
    public static final ViewProperty f3980d = new ViewProperty("scaleX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.4
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setScaleX(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getScaleX();
        }
    };

    /* renamed from: e */
    public static final ViewProperty f3981e = new ViewProperty("scaleY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.5
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setScaleY(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getScaleY();
        }
    };

    /* renamed from: f */
    public static final ViewProperty f3982f = new ViewProperty("rotation") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.6
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setRotation(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getRotation();
        }
    };

    /* renamed from: g */
    public static final ViewProperty f3983g = new ViewProperty("rotationX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.7
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setRotationX(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getRotationX();
        }
    };

    /* renamed from: h */
    public static final ViewProperty f3984h = new ViewProperty("rotationY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.8
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setRotationY(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getRotationY();
        }
    };

    /* renamed from: i */
    public static final ViewProperty f3985i = new ViewProperty("x") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.9
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setX(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getX();
        }
    };

    /* renamed from: j */
    public static final ViewProperty f3986j = new ViewProperty("y") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.10
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setY(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getY();
        }
    };

    /* renamed from: k */
    public static final ViewProperty f3987k = new ViewProperty("z") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.11
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            ViewCompat.m39617c(view, f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return ViewCompat.m39672E(view);
        }
    };

    /* renamed from: l */
    public static final ViewProperty f3988l = new ViewProperty("alpha") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.12
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setAlpha(f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getAlpha();
        }
    };

    /* renamed from: m */
    public static final ViewProperty f3989m = new ViewProperty("scrollX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.13
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setScrollX((int) f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getScrollX();
        }
    };

    /* renamed from: n */
    public static final ViewProperty f3990n = new ViewProperty("scrollY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.14
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20341a(View view, float f) {
            view.setScrollY((int) f);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public float mo20342a(View view) {
            return view.getScrollY();
        }
    };

    /* renamed from: r */
    public final Object f3994r;

    /* renamed from: s */
    public final FloatPropertyCompat f3995s;

    /* renamed from: x */
    public float f4000x;

    /* renamed from: o */
    public float f3991o = 0.0f;

    /* renamed from: p */
    public float f3992p = Float.MAX_VALUE;

    /* renamed from: q */
    public boolean f3993q = false;

    /* renamed from: t */
    public boolean f3996t = false;

    /* renamed from: u */
    public float f3997u = Float.MAX_VALUE;

    /* renamed from: v */
    public float f3998v = -this.f3997u;

    /* renamed from: w */
    public long f3999w = 0;

    /* renamed from: y */
    public final ArrayList<OnAnimationEndListener> f4001y = new ArrayList<>();

    /* renamed from: z */
    public final ArrayList<OnAnimationUpdateListener> f4002z = new ArrayList<>();

    /* renamed from: androidx.dynamicanimation.animation.DynamicAnimation$15 */
    /* loaded from: classes.dex */
    public class C033915 extends FloatPropertyCompat {

        /* renamed from: b */
        public final /* synthetic */ FloatValueHolder f4003b;

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a */
        public float mo20342a(Object obj) {
            return this.f4003b.m38942a();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a */
        public void mo20341a(Object obj, float f) {
            this.f4003b.m38941a(f);
        }
    }

    /* loaded from: classes.dex */
    static class MassState {

        /* renamed from: a */
        public float f4004a;

        /* renamed from: b */
        public float f4005b;
    }

    /* loaded from: classes.dex */
    public interface OnAnimationEndListener {
        /* renamed from: a */
        void m38947a(DynamicAnimation dynamicAnimation, boolean z, float f, float f2);
    }

    /* loaded from: classes.dex */
    public interface OnAnimationUpdateListener {
        /* renamed from: a */
        void m38946a(DynamicAnimation dynamicAnimation, float f, float f2);
    }

    /* loaded from: classes.dex */
    public static abstract class ViewProperty extends FloatPropertyCompat<View> {
        public ViewProperty(String str) {
            super(str);
        }
    }

    public <K> DynamicAnimation(K k, FloatPropertyCompat<K> floatPropertyCompat) {
        this.f3994r = k;
        this.f3995s = floatPropertyCompat;
        FloatPropertyCompat floatPropertyCompat2 = this.f3995s;
        if (floatPropertyCompat2 == f3982f || floatPropertyCompat2 == f3983g || floatPropertyCompat2 == f3984h) {
            this.f4000x = 0.1f;
        } else if (floatPropertyCompat2 == f3988l) {
            this.f4000x = 0.00390625f;
        } else if (floatPropertyCompat2 == f3980d || floatPropertyCompat2 == f3981e) {
            this.f4000x = 0.00390625f;
        } else {
            this.f4000x = 1.0f;
        }
    }

    /* renamed from: a */
    public static <T> void m38982a(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* renamed from: b */
    public T m38979b(float f) {
        this.f3992p = f;
        this.f3993q = true;
        return this;
    }

    /* renamed from: b */
    public abstract boolean mo38938b(long j);

    /* renamed from: c */
    public float m38978c() {
        return this.f4000x * 0.75f;
    }

    /* renamed from: d */
    public boolean m38977d() {
        return this.f3996t;
    }

    /* renamed from: e */
    public void mo38936e() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        } else if (!this.f3996t) {
            m38976f();
        }
    }

    /* renamed from: f */
    public final void m38976f() {
        if (!this.f3996t) {
            this.f3996t = true;
            if (!this.f3993q) {
                this.f3992p = m38980b();
            }
            float f = this.f3992p;
            if (f > this.f3997u || f < this.f3998v) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            AnimationHandler.m38990b().m38991a(this, 0L);
        }
    }

    /* renamed from: b */
    public final float m38980b() {
        return this.f3995s.mo20342a(this.f3994r);
    }

    /* renamed from: a */
    public void m38985a() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        } else if (this.f3996t) {
            m38981a(true);
        }
    }

    @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallback
    /* renamed from: a */
    public boolean mo38983a(long j) {
        long j2 = this.f3999w;
        if (j2 == 0) {
            this.f3999w = j;
            m38984a(this.f3992p);
            return false;
        }
        this.f3999w = j;
        boolean b = mo38938b(j - j2);
        this.f3992p = Math.min(this.f3992p, this.f3997u);
        this.f3992p = Math.max(this.f3992p, this.f3998v);
        m38984a(this.f3992p);
        if (b) {
            m38981a(false);
        }
        return b;
    }

    /* renamed from: a */
    public final void m38981a(boolean z) {
        this.f3996t = false;
        AnimationHandler.m38990b().m38992a(this);
        this.f3999w = 0L;
        this.f3993q = false;
        for (int i = 0; i < this.f4001y.size(); i++) {
            if (this.f4001y.get(i) != null) {
                this.f4001y.get(i).m38947a(this, z, this.f3992p, this.f3991o);
            }
        }
        m38982a(this.f4001y);
    }

    /* renamed from: a */
    public void m38984a(float f) {
        this.f3995s.mo20341a(this.f3994r, f);
        for (int i = 0; i < this.f4002z.size(); i++) {
            if (this.f4002z.get(i) != null) {
                this.f4002z.get(i).m38946a(this, this.f3992p, this.f3991o);
            }
        }
        m38982a(this.f4002z);
    }
}

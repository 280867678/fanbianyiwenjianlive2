package com.transitionseverywhere.utils;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.annotation.TargetApi;
import android.graphics.Path;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.transitionseverywhere.PathMotion;

/* compiled from: AnimatorUtils.java */
/* renamed from: com.transitionseverywhere.utils.a */
/* loaded from: classes2.dex */
public class C6889a {

    /* renamed from: a */
    private static final C6890a f34748a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatorUtils.java */
    /* renamed from: com.transitionseverywhere.utils.a$a */
    /* loaded from: classes2.dex */
    public static class C6890a {
        /* renamed from: a */
        public <T> Animator mo4472a(T t, PointFProperty<T> hVar, float f, float f2, float f3, float f4) {
            return null;
        }

        /* renamed from: a */
        public <T> Animator mo4465a(T t, PointFProperty<T> hVar, Path path) {
            return null;
        }

        /* renamed from: a */
        public ObjectAnimator mo4473a(View view, Property<View, Float> property, float f, float f2) {
            return null;
        }

        /* renamed from: a */
        public void mo4468a(Animator animator) {
        }

        /* renamed from: a */
        public void mo4467a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        }

        /* renamed from: a */
        public boolean mo4469a(View view) {
            return true;
        }

        /* renamed from: b */
        public ObjectAnimator mo4471b(View view, Property<View, Integer> property, float f, float f2) {
            return null;
        }

        /* renamed from: b */
        public void mo4466b(Animator animator) {
        }

        /* renamed from: c */
        public boolean mo4470c(Animator animator) {
            return false;
        }

        C6890a() {
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(14)
    /* renamed from: com.transitionseverywhere.utils.a$b */
    /* loaded from: classes2.dex */
    static class C6891b extends C6890a {
        C6891b() {
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: a */
        public void mo4468a(Animator animator) {
            animator.cancel();
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: a */
        public <T> Animator mo4472a(T t, PointFProperty<T> hVar, float f, float f2, float f3, float f4) {
            return PointFAnimator.m4450a(t, hVar, f, f2, f3, f4);
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: a */
        public <T> Animator mo4465a(T t, PointFProperty<T> hVar, Path path) {
            return PathAnimatorCompat.m4453a(t, hVar, path);
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: c */
        public boolean mo4470c(Animator animator) {
            return animator.isStarted();
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: a */
        public ObjectAnimator mo4473a(View view, Property<View, Float> property, float f, float f2) {
            float floatValue = property.get(view).floatValue() * f;
            float floatValue2 = property.get(view).floatValue() * f2;
            if (floatValue == floatValue2) {
                return null;
            }
            property.set(view, Float.valueOf(floatValue));
            return ObjectAnimator.ofFloat(view, property, floatValue2);
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: b */
        public ObjectAnimator mo4471b(View view, Property<View, Integer> property, float f, float f2) {
            int intValue = (int) (property.get(view).intValue() * f);
            int intValue2 = (int) (property.get(view).intValue() * f2);
            if (intValue == intValue2) {
                return null;
            }
            property.set(view, Integer.valueOf(intValue));
            return ObjectAnimator.ofInt(view, property, intValue2);
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(16)
    /* renamed from: com.transitionseverywhere.utils.a$c */
    /* loaded from: classes2.dex */
    static class C6892c extends C6891b {
        C6892c() {
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: a */
        public boolean mo4469a(View view) {
            return view.hasOverlappingRendering();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(19)
    /* renamed from: com.transitionseverywhere.utils.a$d */
    /* loaded from: classes2.dex */
    static class C6893d extends C6892c {
        C6893d() {
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: a */
        public void mo4467a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
            animator.addPauseListener(animatorPauseListener);
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6891b, com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: a */
        public void mo4468a(Animator animator) {
            animator.pause();
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: b */
        public void mo4466b(Animator animator) {
            animator.resume();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(21)
    /* renamed from: com.transitionseverywhere.utils.a$e */
    /* loaded from: classes2.dex */
    static class C6894e extends C6893d {
        C6894e() {
        }

        @Override // com.transitionseverywhere.utils.C6889a.C6891b, com.transitionseverywhere.utils.C6889a.C6890a
        /* renamed from: a */
        public <T> Animator mo4465a(T t, PointFProperty<T> hVar, Path path) {
            return ObjectAnimator.ofObject(t, hVar, (TypeConverter) null, path);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f34748a = new C6894e();
        } else if (i >= 19) {
            f34748a = new C6893d();
        } else if (i >= 16) {
            f34748a = new C6892c();
        } else if (i >= 14) {
            f34748a = new C6891b();
        } else {
            f34748a = new C6890a();
        }
    }

    /* renamed from: a */
    public static void m4482a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        f34748a.mo4467a(animator, animatorPauseListener);
    }

    /* renamed from: a */
    public static void m4483a(Animator animator) {
        f34748a.mo4468a(animator);
    }

    /* renamed from: b */
    public static void m4476b(Animator animator) {
        f34748a.mo4466b(animator);
    }

    /* renamed from: a */
    public static <T> Animator m4479a(T t, PointFProperty<T> hVar, float f, float f2, float f3, float f4) {
        return f34748a.mo4472a(t, hVar, f, f2, f3, f4);
    }

    /* renamed from: a */
    public static <T> Animator m4478a(T t, PointFProperty<T> hVar, Path path) {
        if (path != null) {
            return f34748a.mo4465a(t, hVar, path);
        }
        return null;
    }

    /* renamed from: a */
    public static <T> Animator m4477a(T t, PointFProperty<T> hVar, PathMotion pathMotion, float f, float f2, float f3, float f4) {
        if (f == f3 && f2 == f4) {
            return null;
        }
        if (pathMotion == null || pathMotion.equals(PathMotion.f34508a)) {
            return m4479a(t, hVar, f, f2, f3, f4);
        }
        return m4478a(t, hVar, pathMotion.mo4720a(f, f2, f3, f4));
    }

    /* renamed from: c */
    public static boolean m4474c(Animator animator) {
        return f34748a.mo4470c(animator);
    }

    /* renamed from: a */
    public static boolean m4481a(View view) {
        return f34748a.mo4469a(view);
    }

    /* renamed from: a */
    public static ObjectAnimator m4480a(View view, Property<View, Float> property, float f, float f2) {
        return f34748a.mo4473a(view, property, f, f2);
    }

    /* renamed from: b */
    public static ObjectAnimator m4475b(View view, Property<View, Integer> property, float f, float f2) {
        return f34748a.mo4471b(view, property, f, f2);
    }
}

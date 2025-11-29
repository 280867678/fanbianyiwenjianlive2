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
public class C5817a {

    /* renamed from: a */
    private static final C5818a f31115a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatorUtils.java */
    /* renamed from: com.transitionseverywhere.utils.a$a */
    /* loaded from: classes2.dex */
    public static class C5818a {
        /* renamed from: a */
        public <T> Animator mo4556a(T t, PointFProperty<T> hVar, float f, float f2, float f3, float f4) {
            return null;
        }

        /* renamed from: a */
        public <T> Animator mo4549a(T t, PointFProperty<T> hVar, Path path) {
            return null;
        }

        /* renamed from: a */
        public ObjectAnimator mo4557a(View view, Property<View, Float> property, float f, float f2) {
            return null;
        }

        /* renamed from: a */
        public void mo4552a(Animator animator) {
        }

        /* renamed from: a */
        public void mo4551a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        }

        /* renamed from: a */
        public boolean mo4553a(View view) {
            return true;
        }

        /* renamed from: b */
        public ObjectAnimator mo4555b(View view, Property<View, Integer> property, float f, float f2) {
            return null;
        }

        /* renamed from: b */
        public void mo4550b(Animator animator) {
        }

        /* renamed from: c */
        public boolean mo4554c(Animator animator) {
            return false;
        }

        C5818a() {
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(14)
    /* renamed from: com.transitionseverywhere.utils.a$b */
    /* loaded from: classes2.dex */
    static class C5819b extends C5818a {
        C5819b() {
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: a */
        public void mo4552a(Animator animator) {
            animator.cancel();
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: a */
        public <T> Animator mo4556a(T t, PointFProperty<T> hVar, float f, float f2, float f3, float f4) {
            return PointFAnimator.m4534a(t, hVar, f, f2, f3, f4);
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: a */
        public <T> Animator mo4549a(T t, PointFProperty<T> hVar, Path path) {
            return PathAnimatorCompat.m4537a(t, hVar, path);
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: c */
        public boolean mo4554c(Animator animator) {
            return animator.isStarted();
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: a */
        public ObjectAnimator mo4557a(View view, Property<View, Float> property, float f, float f2) {
            float floatValue = property.get(view).floatValue() * f;
            float floatValue2 = property.get(view).floatValue() * f2;
            if (floatValue == floatValue2) {
                return null;
            }
            property.set(view, Float.valueOf(floatValue));
            return ObjectAnimator.ofFloat(view, property, floatValue2);
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: b */
        public ObjectAnimator mo4555b(View view, Property<View, Integer> property, float f, float f2) {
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
    static class C5820c extends C5819b {
        C5820c() {
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: a */
        public boolean mo4553a(View view) {
            return view.hasOverlappingRendering();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(19)
    /* renamed from: com.transitionseverywhere.utils.a$d */
    /* loaded from: classes2.dex */
    static class C5821d extends C5820c {
        C5821d() {
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: a */
        public void mo4551a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
            animator.addPauseListener(animatorPauseListener);
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5819b, com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: a */
        public void mo4552a(Animator animator) {
            animator.pause();
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: b */
        public void mo4550b(Animator animator) {
            animator.resume();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(21)
    /* renamed from: com.transitionseverywhere.utils.a$e */
    /* loaded from: classes2.dex */
    static class C5822e extends C5821d {
        C5822e() {
        }

        @Override // com.transitionseverywhere.utils.C5817a.C5819b, com.transitionseverywhere.utils.C5817a.C5818a
        /* renamed from: a */
        public <T> Animator mo4549a(T t, PointFProperty<T> hVar, Path path) {
            return ObjectAnimator.ofObject(t, hVar, (TypeConverter) null, path);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f31115a = new C5822e();
        } else if (i >= 19) {
            f31115a = new C5821d();
        } else if (i >= 16) {
            f31115a = new C5820c();
        } else if (i >= 14) {
            f31115a = new C5819b();
        } else {
            f31115a = new C5818a();
        }
    }

    /* renamed from: a */
    public static void m4566a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        f31115a.mo4551a(animator, animatorPauseListener);
    }

    /* renamed from: a */
    public static void m4567a(Animator animator) {
        f31115a.mo4552a(animator);
    }

    /* renamed from: b */
    public static void m4560b(Animator animator) {
        f31115a.mo4550b(animator);
    }

    /* renamed from: a */
    public static <T> Animator m4563a(T t, PointFProperty<T> hVar, float f, float f2, float f3, float f4) {
        return f31115a.mo4556a(t, hVar, f, f2, f3, f4);
    }

    /* renamed from: a */
    public static <T> Animator m4562a(T t, PointFProperty<T> hVar, Path path) {
        if (path != null) {
            return f31115a.mo4549a(t, hVar, path);
        }
        return null;
    }

    /* renamed from: a */
    public static <T> Animator m4561a(T t, PointFProperty<T> hVar, PathMotion pathMotion, float f, float f2, float f3, float f4) {
        if (f == f3 && f2 == f4) {
            return null;
        }
        if (pathMotion == null || pathMotion.equals(PathMotion.f30875a)) {
            return m4563a(t, hVar, f, f2, f3, f4);
        }
        return m4562a(t, hVar, pathMotion.mo4804a(f, f2, f3, f4));
    }

    /* renamed from: c */
    public static boolean m4558c(Animator animator) {
        return f31115a.mo4554c(animator);
    }

    /* renamed from: a */
    public static boolean m4565a(View view) {
        return f31115a.mo4553a(view);
    }

    /* renamed from: a */
    public static ObjectAnimator m4564a(View view, Property<View, Float> property, float f, float f2) {
        return f31115a.mo4557a(view, property, f, f2);
    }

    /* renamed from: b */
    public static ObjectAnimator m4559b(View view, Property<View, Integer> property, float f, float f2) {
        return f31115a.mo4555b(view, property, f, f2);
    }
}

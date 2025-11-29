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
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final C0363a f9690a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatorUtils.java */
    /* renamed from: com.transitionseverywhere.utils.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0363a {
        C0363a() {
        }

        public <T> Animator a(T t, h<T> hVar, float f, float f2, float f3, float f4) {
            return null;
        }

        public <T> Animator a(T t, h<T> hVar, Path path) {
            return null;
        }

        public ObjectAnimator a(View view, Property<View, Float> property, float f, float f2) {
            return null;
        }

        public void a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        }

        public boolean a(Animator animator) {
            return false;
        }

        public boolean a(View view) {
            return true;
        }

        public ObjectAnimator b(View view, Property<View, Integer> property, float f, float f2) {
            return null;
        }

        public void b(Animator animator) {
        }

        public void c(Animator animator) {
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(14)
    /* loaded from: classes2.dex */
    static class b extends C0363a {
        b() {
        }

        @Override // com.transitionseverywhere.utils.a.C0363a
        public <T> Animator a(T t, h<T> hVar, float f, float f2, float f3, float f4) {
            return g.a(t, hVar, f, f2, f3, f4);
        }

        @Override // com.transitionseverywhere.utils.a.C0363a
        public void b(Animator animator) {
            animator.cancel();
        }

        @Override // com.transitionseverywhere.utils.a.C0363a
        public <T> Animator a(T t, h<T> hVar, Path path) {
            return f.a(t, hVar, path);
        }

        @Override // com.transitionseverywhere.utils.a.C0363a
        public ObjectAnimator b(View view, Property<View, Integer> property, float f, float f2) {
            int intValue = (int) (property.get(view).intValue() * f);
            int intValue2 = (int) (property.get(view).intValue() * f2);
            if (intValue == intValue2) {
                return null;
            }
            property.set(view, Integer.valueOf(intValue));
            return ObjectAnimator.ofInt(view, property, intValue2);
        }

        @Override // com.transitionseverywhere.utils.a.C0363a
        public boolean a(Animator animator) {
            return animator.isStarted();
        }

        @Override // com.transitionseverywhere.utils.a.C0363a
        public ObjectAnimator a(View view, Property<View, Float> property, float f, float f2) {
            float floatValue = property.get(view).floatValue() * f;
            float floatValue2 = property.get(view).floatValue() * f2;
            if (floatValue == floatValue2) {
                return null;
            }
            property.set(view, Float.valueOf(floatValue));
            return ObjectAnimator.ofFloat(view, property, floatValue2);
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(16)
    /* loaded from: classes2.dex */
    static class c extends b {
        c() {
        }

        @Override // com.transitionseverywhere.utils.a.C0363a
        public boolean a(View view) {
            return view.hasOverlappingRendering();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(19)
    /* loaded from: classes2.dex */
    static class d extends c {
        d() {
        }

        @Override // com.transitionseverywhere.utils.a.C0363a
        public void a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
            animator.addPauseListener(animatorPauseListener);
        }

        @Override // com.transitionseverywhere.utils.a.b, com.transitionseverywhere.utils.a.C0363a
        public void b(Animator animator) {
            animator.pause();
        }

        @Override // com.transitionseverywhere.utils.a.C0363a
        public void c(Animator animator) {
            animator.resume();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(21)
    /* loaded from: classes2.dex */
    static class e extends d {
        e() {
        }

        @Override // com.transitionseverywhere.utils.a.b, com.transitionseverywhere.utils.a.C0363a
        public <T> Animator a(T t, h<T> hVar, Path path) {
            return ObjectAnimator.ofObject(t, hVar, (TypeConverter) null, path);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f9690a = new e();
        } else if (i >= 19) {
            f9690a = new d();
        } else if (i >= 16) {
            f9690a = new c();
        } else if (i >= 14) {
            f9690a = new b();
        } else {
            f9690a = new C0363a();
        }
    }

    public static void a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        f9690a.a(animator, animatorPauseListener);
    }

    public static void b(Animator animator) {
        f9690a.b(animator);
    }

    public static void c(Animator animator) {
        f9690a.c(animator);
    }

    public static <T> Animator a(T t, h<T> hVar, float f, float f2, float f3, float f4) {
        return f9690a.a(t, hVar, f, f2, f3, f4);
    }

    public static ObjectAnimator b(View view, Property<View, Integer> property, float f, float f2) {
        return f9690a.b(view, property, f, f2);
    }

    public static <T> Animator a(T t, h<T> hVar, Path path) {
        if (path != null) {
            return f9690a.a(t, hVar, path);
        }
        return null;
    }

    public static <T> Animator a(T t, h<T> hVar, PathMotion pathMotion, float f, float f2, float f3, float f4) {
        if (f == f3 && f2 == f4) {
            return null;
        }
        if (pathMotion == null || pathMotion.equals(PathMotion.f9643a)) {
            return a(t, hVar, f, f2, f3, f4);
        }
        return a(t, hVar, pathMotion.a(f, f2, f3, f4));
    }

    public static boolean a(Animator animator) {
        return f9690a.a(animator);
    }

    public static boolean a(View view) {
        return f9690a.a(view);
    }

    public static ObjectAnimator a(View view, Property<View, Float> property, float f, float f2) {
        return f9690a.a(view, property, f, f2);
    }
}

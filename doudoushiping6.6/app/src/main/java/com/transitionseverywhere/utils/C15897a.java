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

/* renamed from: com.transitionseverywhere.utils.a */
/* loaded from: classes5.dex */
public class C15897a {

    /* renamed from: a */
    private static final C15898a f49419a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.transitionseverywhere.utils.a$a */
    /* loaded from: classes5.dex */
    public static class C15898a {
        /* renamed from: a */
        public <T> Animator mo24874a(T t, AbstractC15913h<T> hVar, float f, float f2, float f3, float f4) {
            return null;
        }

        /* renamed from: a */
        public <T> Animator mo24867a(T t, AbstractC15913h<T> hVar, Path path) {
            return null;
        }

        /* renamed from: a */
        public ObjectAnimator mo24875a(View view, Property<View, Float> property, float f, float f2) {
            return null;
        }

        /* renamed from: a */
        public void mo24870a(Animator animator) {
        }

        /* renamed from: a */
        public void mo24869a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        }

        /* renamed from: a */
        public boolean mo24871a(View view) {
            return true;
        }

        /* renamed from: b */
        public ObjectAnimator mo24873b(View view, Property<View, Integer> property, float f, float f2) {
            return null;
        }

        /* renamed from: b */
        public void mo24868b(Animator animator) {
        }

        /* renamed from: c */
        public boolean mo24872c(Animator animator) {
            return false;
        }

        C15898a() {
        }
    }

    @TargetApi(14)
    /* renamed from: com.transitionseverywhere.utils.a$b */
    /* loaded from: classes5.dex */
    static class C15899b extends C15898a {
        C15899b() {
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: a */
        public void mo24870a(Animator animator) {
            animator.cancel();
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: a */
        public <T> Animator mo24874a(T t, AbstractC15913h<T> hVar, float f, float f2, float f3, float f4) {
            return C15912g.m24852a(t, hVar, f, f2, f3, f4);
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: a */
        public <T> Animator mo24867a(T t, AbstractC15913h<T> hVar, Path path) {
            return C15911f.m24855a(t, hVar, path);
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: c */
        public boolean mo24872c(Animator animator) {
            return animator.isStarted();
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: a */
        public ObjectAnimator mo24875a(View view, Property<View, Float> property, float f, float f2) {
            float floatValue = property.get(view).floatValue() * f;
            float floatValue2 = property.get(view).floatValue() * f2;
            if (floatValue == floatValue2) {
                return null;
            }
            property.set(view, Float.valueOf(floatValue));
            return ObjectAnimator.ofFloat(view, property, floatValue2);
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: b */
        public ObjectAnimator mo24873b(View view, Property<View, Integer> property, float f, float f2) {
            int intValue = (int) (property.get(view).intValue() * f);
            int intValue2 = (int) (property.get(view).intValue() * f2);
            if (intValue == intValue2) {
                return null;
            }
            property.set(view, Integer.valueOf(intValue));
            return ObjectAnimator.ofInt(view, property, intValue2);
        }
    }

    @TargetApi(16)
    /* renamed from: com.transitionseverywhere.utils.a$c */
    /* loaded from: classes5.dex */
    static class C15900c extends C15899b {
        C15900c() {
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: a */
        public boolean mo24871a(View view) {
            return view.hasOverlappingRendering();
        }
    }

    @TargetApi(19)
    /* renamed from: com.transitionseverywhere.utils.a$d */
    /* loaded from: classes5.dex */
    static class C15901d extends C15900c {
        C15901d() {
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: a */
        public void mo24869a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
            animator.addPauseListener(animatorPauseListener);
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15899b, com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: a */
        public void mo24870a(Animator animator) {
            animator.pause();
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: b */
        public void mo24868b(Animator animator) {
            animator.resume();
        }
    }

    @TargetApi(21)
    /* renamed from: com.transitionseverywhere.utils.a$e */
    /* loaded from: classes5.dex */
    static class C15902e extends C15901d {
        C15902e() {
        }

        @Override // com.transitionseverywhere.utils.C15897a.C15899b, com.transitionseverywhere.utils.C15897a.C15898a
        /* renamed from: a */
        public <T> Animator mo24867a(T t, AbstractC15913h<T> hVar, Path path) {
            return ObjectAnimator.ofObject(t, hVar, (TypeConverter) null, path);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f49419a = new C15902e();
        } else if (i >= 19) {
            f49419a = new C15901d();
        } else if (i >= 16) {
            f49419a = new C15900c();
        } else if (i >= 14) {
            f49419a = new C15899b();
        } else {
            f49419a = new C15898a();
        }
    }

    /* renamed from: a */
    public static void m24884a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        f49419a.mo24869a(animator, animatorPauseListener);
    }

    /* renamed from: a */
    public static void m24885a(Animator animator) {
        f49419a.mo24870a(animator);
    }

    /* renamed from: b */
    public static void m24878b(Animator animator) {
        f49419a.mo24868b(animator);
    }

    /* renamed from: a */
    public static <T> Animator m24881a(T t, AbstractC15913h<T> hVar, float f, float f2, float f3, float f4) {
        return f49419a.mo24874a(t, hVar, f, f2, f3, f4);
    }

    /* renamed from: a */
    public static <T> Animator m24880a(T t, AbstractC15913h<T> hVar, Path path) {
        if (path != null) {
            return f49419a.mo24867a(t, hVar, path);
        }
        return null;
    }

    /* renamed from: a */
    public static <T> Animator m24879a(T t, AbstractC15913h<T> hVar, PathMotion pathMotion, float f, float f2, float f3, float f4) {
        if (f == f3 && f2 == f4) {
            return null;
        }
        if (pathMotion == null || pathMotion.equals(PathMotion.f49179a)) {
            return m24881a(t, hVar, f, f2, f3, f4);
        }
        return m24880a(t, hVar, pathMotion.mo25121a(f, f2, f3, f4));
    }

    /* renamed from: c */
    public static boolean m24876c(Animator animator) {
        return f49419a.mo24872c(animator);
    }

    /* renamed from: a */
    public static boolean m24883a(View view) {
        return f49419a.mo24871a(view);
    }

    /* renamed from: a */
    public static ObjectAnimator m24882a(View view, Property<View, Float> property, float f, float f2) {
        return f49419a.mo24875a(view, property, f, f2);
    }

    /* renamed from: b */
    public static ObjectAnimator m24877b(View view, Property<View, Integer> property, float f, float f2) {
        return f49419a.mo24873b(view, property, f, f2);
    }
}

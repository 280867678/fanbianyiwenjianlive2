package e.v.g;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.annotation.TargetApi;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import com.transitionseverywhere.PathMotion;

/* compiled from: AnimatorUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final C0168a f14172a;

    /* compiled from: AnimatorUtils.java */
    /* renamed from: e.v.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0168a {
        public <T> Animator a(T t, e.v.g.e<T> eVar, float f2, float f3, float f4, float f5) {
            return null;
        }

        public <T> Animator a(T t, e.v.g.e<T> eVar, Path path) {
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

        public void b(Animator animator) {
        }

        public void c(Animator animator) {
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(14)
    /* loaded from: classes2.dex */
    public static class b extends C0168a {
        @Override // e.v.g.a.C0168a
        public <T> Animator a(T t, e.v.g.e<T> eVar, float f2, float f3, float f4, float f5) {
            return e.v.g.d.a(t, eVar, f2, f3, f4, f5);
        }

        @Override // e.v.g.a.C0168a
        public void b(Animator animator) {
            animator.cancel();
        }

        @Override // e.v.g.a.C0168a
        public <T> Animator a(T t, e.v.g.e<T> eVar, Path path) {
            return e.v.g.c.a(t, eVar, path);
        }

        @Override // e.v.g.a.C0168a
        public boolean a(Animator animator) {
            return animator.isStarted();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(16)
    /* loaded from: classes2.dex */
    public static class c extends b {
        @Override // e.v.g.a.C0168a
        public boolean a(View view) {
            return view.hasOverlappingRendering();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(19)
    /* loaded from: classes2.dex */
    public static class d extends c {
        @Override // e.v.g.a.C0168a
        public void a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
            animator.addPauseListener(animatorPauseListener);
        }

        @Override // e.v.g.a.b, e.v.g.a.C0168a
        public void b(Animator animator) {
            animator.pause();
        }

        @Override // e.v.g.a.C0168a
        public void c(Animator animator) {
            animator.resume();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(21)
    /* loaded from: classes2.dex */
    public static class e extends d {
        @Override // e.v.g.a.b, e.v.g.a.C0168a
        public <T> Animator a(T t, e.v.g.e<T> eVar, Path path) {
            return ObjectAnimator.ofObject(t, eVar, (TypeConverter) null, path);
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            f14172a = new e();
        } else if (i2 >= 19) {
            f14172a = new d();
        } else if (i2 >= 16) {
            f14172a = new c();
        } else if (i2 >= 14) {
            f14172a = new b();
        } else {
            f14172a = new C0168a();
        }
    }

    public static void a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        f14172a.a(animator, animatorPauseListener);
    }

    public static void b(Animator animator) {
        f14172a.b(animator);
    }

    public static void c(Animator animator) {
        f14172a.c(animator);
    }

    public static <T> Animator a(T t, e.v.g.e<T> eVar, float f2, float f3, float f4, float f5) {
        return f14172a.a(t, eVar, f2, f3, f4, f5);
    }

    public static <T> Animator a(T t, e.v.g.e<T> eVar, Path path) {
        if (path != null) {
            return f14172a.a(t, eVar, path);
        }
        return null;
    }

    public static <T> Animator a(T t, e.v.g.e<T> eVar, PathMotion pathMotion, float f2, float f3, float f4, float f5) {
        if (f2 == f4 && f3 == f5) {
            return null;
        }
        if (pathMotion == null || pathMotion.equals(PathMotion.f7426a)) {
            return a(t, eVar, f2, f3, f4, f5);
        }
        return a(t, eVar, pathMotion.a(f2, f3, f4, f5));
    }

    public static boolean a(Animator animator) {
        return f14172a.a(animator);
    }

    public static boolean a(View view) {
        return f14172a.a(view);
    }
}

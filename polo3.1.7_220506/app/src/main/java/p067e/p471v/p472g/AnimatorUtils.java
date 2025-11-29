package p067e.p471v.p472g;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.annotation.TargetApi;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import com.transitionseverywhere.PathMotion;

/* renamed from: e.v.g.a */
/* loaded from: classes2.dex */
public class AnimatorUtils {

    /* renamed from: a */
    public static final C6084a f20435a;

    /* compiled from: AnimatorUtils.java */
    /* renamed from: e.v.g.a$a */
    /* loaded from: classes2.dex */
    public static class C6084a {
        /* renamed from: a */
        public <T> Animator mo900a(T t, PointFProperty<T> eVar, float f, float f2, float f3, float f4) {
            return null;
        }

        /* renamed from: a */
        public <T> Animator mo895a(T t, PointFProperty<T> eVar, Path path) {
            return null;
        }

        /* renamed from: a */
        public void mo898a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        }

        /* renamed from: a */
        public boolean mo901a(Animator animator) {
            return false;
        }

        /* renamed from: a */
        public boolean mo899a(View view) {
            return true;
        }

        /* renamed from: b */
        public void mo897b(Animator animator) {
        }

        /* renamed from: c */
        public void mo896c(Animator animator) {
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(14)
    /* renamed from: e.v.g.a$b */
    /* loaded from: classes2.dex */
    public static class C6085b extends C6084a {
        @Override // p067e.p471v.p472g.AnimatorUtils.C6084a
        /* renamed from: a */
        public <T> Animator mo900a(T t, PointFProperty<T> eVar, float f, float f2, float f3, float f4) {
            return PointFAnimator.m891a(t, eVar, f, f2, f3, f4);
        }

        @Override // p067e.p471v.p472g.AnimatorUtils.C6084a
        /* renamed from: b */
        public void mo897b(Animator animator) {
            animator.cancel();
        }

        @Override // p067e.p471v.p472g.AnimatorUtils.C6084a
        /* renamed from: a */
        public <T> Animator mo895a(T t, PointFProperty<T> eVar, Path path) {
            return PathAnimatorCompat.m894a(t, eVar, path);
        }

        @Override // p067e.p471v.p472g.AnimatorUtils.C6084a
        /* renamed from: a */
        public boolean mo901a(Animator animator) {
            return animator.isStarted();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(16)
    /* renamed from: e.v.g.a$c */
    /* loaded from: classes2.dex */
    public static class C6086c extends C6085b {
        @Override // p067e.p471v.p472g.AnimatorUtils.C6084a
        /* renamed from: a */
        public boolean mo899a(View view) {
            return view.hasOverlappingRendering();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(19)
    /* renamed from: e.v.g.a$d */
    /* loaded from: classes2.dex */
    public static class C6087d extends C6086c {
        @Override // p067e.p471v.p472g.AnimatorUtils.C6084a
        /* renamed from: a */
        public void mo898a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
            animator.addPauseListener(animatorPauseListener);
        }

        @Override // p067e.p471v.p472g.AnimatorUtils.C6085b, p067e.p471v.p472g.AnimatorUtils.C6084a
        /* renamed from: b */
        public void mo897b(Animator animator) {
            animator.pause();
        }

        @Override // p067e.p471v.p472g.AnimatorUtils.C6084a
        /* renamed from: c */
        public void mo896c(Animator animator) {
            animator.resume();
        }
    }

    /* compiled from: AnimatorUtils.java */
    @TargetApi(21)
    /* renamed from: e.v.g.a$e */
    /* loaded from: classes2.dex */
    public static class C6088e extends C6087d {
        @Override // p067e.p471v.p472g.AnimatorUtils.C6085b, p067e.p471v.p472g.AnimatorUtils.C6084a
        /* renamed from: a */
        public <T> Animator mo895a(T t, PointFProperty<T> eVar, Path path) {
            return ObjectAnimator.ofObject(t, eVar, (TypeConverter) null, path);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f20435a = new C6088e();
        } else if (i >= 19) {
            f20435a = new C6087d();
        } else if (i >= 16) {
            f20435a = new C6086c();
        } else if (i >= 14) {
            f20435a = new C6085b();
        } else {
            f20435a = new C6084a();
        }
    }

    /* renamed from: a */
    public static void m908a(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        f20435a.mo898a(animator, animatorPauseListener);
    }

    /* renamed from: b */
    public static void m903b(Animator animator) {
        f20435a.mo897b(animator);
    }

    /* renamed from: c */
    public static void m902c(Animator animator) {
        f20435a.mo896c(animator);
    }

    /* renamed from: a */
    public static <T> Animator m906a(T t, PointFProperty<T> eVar, float f, float f2, float f3, float f4) {
        return f20435a.mo900a(t, eVar, f, f2, f3, f4);
    }

    /* renamed from: a */
    public static <T> Animator m905a(T t, PointFProperty<T> eVar, Path path) {
        if (path != null) {
            return f20435a.mo895a(t, eVar, path);
        }
        return null;
    }

    /* renamed from: a */
    public static <T> Animator m904a(T t, PointFProperty<T> eVar, PathMotion pathMotion, float f, float f2, float f3, float f4) {
        if (f == f3 && f2 == f4) {
            return null;
        }
        if (pathMotion == null || pathMotion.equals(PathMotion.f11580a)) {
            return m906a(t, eVar, f, f2, f3, f4);
        }
        return m905a(t, eVar, pathMotion.mo11161a(f, f2, f3, f4));
    }

    /* renamed from: a */
    public static boolean m909a(Animator animator) {
        return f20435a.mo901a(animator);
    }

    /* renamed from: a */
    public static boolean m907a(View view) {
        return f20435a.mo899a(view);
    }
}

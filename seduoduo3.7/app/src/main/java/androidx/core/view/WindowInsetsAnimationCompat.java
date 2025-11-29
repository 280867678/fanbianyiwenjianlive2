package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.C0236R;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class WindowInsetsAnimationCompat {

    /* renamed from: a */
    public Impl f3637a;

    /* loaded from: classes.dex */
    public static final class BoundsCompat {

        /* renamed from: a */
        public final Insets f3638a;

        /* renamed from: b */
        public final Insets f3639b;

        public BoundsCompat(@NonNull Insets insets, @NonNull Insets insets2) {
            this.f3638a = insets;
            this.f3639b = insets2;
        }

        public String toString() {
            return "Bounds{lower=" + this.f3638a + " upper=" + this.f3639b + "}";
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Callback {

        /* renamed from: a */
        public WindowInsets f3640a;

        /* renamed from: b */
        public final int f3641b;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface DispatchMode {
        }

        /* renamed from: a */
        public final int m39518a() {
            return this.f3641b;
        }

        @NonNull
        /* renamed from: a */
        public BoundsCompat m39516a(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat, @NonNull BoundsCompat boundsCompat) {
            return boundsCompat;
        }

        @NonNull
        /* renamed from: a */
        public abstract WindowInsetsCompat m39515a(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<WindowInsetsAnimationCompat> list);

        /* renamed from: a */
        public void m39517a(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        /* renamed from: b */
        public void m39514b(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Impl {

        /* renamed from: a */
        public final int f3642a;

        /* renamed from: b */
        public float f3643b;
        @Nullable

        /* renamed from: c */
        public final Interpolator f3644c;

        /* renamed from: d */
        public final long f3645d;

        public Impl(int i, @Nullable Interpolator interpolator, long j) {
            this.f3642a = i;
            this.f3644c = interpolator;
            this.f3645d = j;
        }

        /* renamed from: a */
        public long mo39504a() {
            return this.f3645d;
        }

        /* renamed from: b */
        public float mo39502b() {
            Interpolator interpolator = this.f3644c;
            if (interpolator != null) {
                return interpolator.getInterpolation(this.f3643b);
            }
            return this.f3643b;
        }

        /* renamed from: a */
        public void mo39503a(float f) {
            this.f3643b = f;
        }
    }

    /* loaded from: classes.dex */
    private static class Impl30 extends Impl {
        @NonNull

        /* renamed from: e */
        public final WindowInsetsAnimation f3659e;

        /* loaded from: classes.dex */
        private static class ProxyCallback extends WindowInsetsAnimation.Callback {
        }

        public Impl30(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f3659e = windowInsetsAnimation;
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* renamed from: a */
        public long mo39504a() {
            return this.f3659e.getDurationMillis();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* renamed from: b */
        public float mo39502b() {
            return this.f3659e.getInterpolatedFraction();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* renamed from: a */
        public void mo39503a(float f) {
            this.f3659e.setFraction(f);
        }

        public Impl30(int i, Interpolator interpolator, long j) {
            this(new WindowInsetsAnimation(i, interpolator, j));
        }
    }

    public WindowInsetsAnimationCompat(int i, @Nullable Interpolator interpolator, long j) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.f3637a = new Impl30(i, interpolator, j);
        } else if (i2 >= 21) {
            this.f3637a = new Impl21(i, interpolator, j);
        } else {
            this.f3637a = new Impl(0, interpolator, j);
        }
    }

    /* renamed from: a */
    public long m39521a() {
        return this.f3637a.mo39504a();
    }

    /* renamed from: b */
    public float m39519b() {
        return this.f3637a.mo39502b();
    }

    /* renamed from: a */
    public void m39520a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.f3637a.mo39503a(f);
    }

    /* loaded from: classes.dex */
    private static class Impl21 extends Impl {

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class Impl21OnApplyWindowInsetsListener implements View.OnApplyWindowInsetsListener {

            /* renamed from: a */
            public final Callback f3646a;

            /* renamed from: b */
            public WindowInsetsCompat f3647b;

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(final View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f3647b = WindowInsetsCompat.m39496a(windowInsets, view);
                    return Impl21.m39512a(view, windowInsets);
                }
                final WindowInsetsCompat a = WindowInsetsCompat.m39496a(windowInsets, view);
                if (this.f3647b == null) {
                    this.f3647b = ViewCompat.m39583z(view);
                }
                if (this.f3647b == null) {
                    this.f3647b = a;
                    return Impl21.m39512a(view, windowInsets);
                }
                Callback a2 = Impl21.m39513a(view);
                if (a2 != null && Objects.equals(a2.f3640a, windowInsets)) {
                    return Impl21.m39512a(view, windowInsets);
                }
                final int a3 = Impl21.m39507a(a, this.f3647b);
                if (a3 == 0) {
                    return Impl21.m39512a(view, windowInsets);
                }
                final WindowInsetsCompat windowInsetsCompat = this.f3647b;
                final WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(a3, new DecelerateInterpolator(), 160L);
                windowInsetsAnimationCompat.m39520a(0.0f);
                final ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(windowInsetsAnimationCompat.m39521a());
                final BoundsCompat a4 = Impl21.m39505a(a, windowInsetsCompat, a3);
                Impl21.m39510a(view, windowInsetsAnimationCompat, windowInsets, false);
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        windowInsetsAnimationCompat.m39520a(valueAnimator.getAnimatedFraction());
                        Impl21.m39508a(view, Impl21.m39506a(a, windowInsetsCompat, windowInsetsAnimationCompat.m39519b(), a3), Collections.singletonList(windowInsetsAnimationCompat));
                    }
                });
                duration.addListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        windowInsetsAnimationCompat.m39520a(1.0f);
                        Impl21.m39511a(view, windowInsetsAnimationCompat);
                    }
                });
                OneShotPreDrawListener.m39681a(view, new Runnable() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Impl21.m39509a(view, windowInsetsAnimationCompat, a4);
                        duration.start();
                    }
                });
                this.f3647b = a;
                return Impl21.m39512a(view, windowInsets);
            }
        }

        public Impl21(int i, @Nullable Interpolator interpolator, long j) {
            super(i, interpolator, j);
        }

        @NonNull
        /* renamed from: a */
        public static BoundsCompat m39505a(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsetsCompat windowInsetsCompat2, int i) {
            Insets a = windowInsetsCompat.m39500a(i);
            Insets a2 = windowInsetsCompat2.m39500a(i);
            return new BoundsCompat(Insets.m40044a(Math.min(a.f3263b, a2.f3263b), Math.min(a.f3264c, a2.f3264c), Math.min(a.f3265d, a2.f3265d), Math.min(a.f3266e, a2.f3266e)), Insets.m40044a(Math.max(a.f3263b, a2.f3263b), Math.max(a.f3264c, a2.f3264c), Math.max(a.f3265d, a2.f3265d), Math.max(a.f3266e, a2.f3266e)));
        }

        @SuppressLint({"WrongConstant"})
        /* renamed from: a */
        public static int m39507a(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsetsCompat windowInsetsCompat2) {
            int i = 0;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if (!windowInsetsCompat.m39500a(i2).equals(windowInsetsCompat2.m39500a(i2))) {
                    i |= i2;
                }
            }
            return i;
        }

        @SuppressLint({"WrongConstant"})
        /* renamed from: a */
        public static WindowInsetsCompat m39506a(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, float f, int i) {
            WindowInsetsCompat.Builder builder = new WindowInsetsCompat.Builder(windowInsetsCompat);
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) == 0) {
                    builder.m39475a(i2, windowInsetsCompat.m39500a(i2));
                } else {
                    Insets a = windowInsetsCompat.m39500a(i2);
                    Insets a2 = windowInsetsCompat2.m39500a(i2);
                    float f2 = 1.0f - f;
                    builder.m39475a(i2, WindowInsetsCompat.m39494a(a, (int) (((a.f3263b - a2.f3263b) * f2) + 0.5d), (int) (((a.f3264c - a2.f3264c) * f2) + 0.5d), (int) (((a.f3265d - a2.f3265d) * f2) + 0.5d), (int) (((a.f3266e - a2.f3266e) * f2) + 0.5d)));
                }
            }
            return builder.m39476a();
        }

        @NonNull
        /* renamed from: a */
        public static WindowInsets m39512a(@NonNull View view, @NonNull WindowInsets windowInsets) {
            return view.getTag(C0236R.C0239id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        /* renamed from: a */
        public static void m39510a(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsets windowInsets, boolean z) {
            Callback a = m39513a(view);
            if (a != null) {
                a.f3640a = windowInsets;
                if (!z) {
                    a.m39514b(windowInsetsAnimationCompat);
                    z = a.m39518a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m39510a(viewGroup.getChildAt(i), windowInsetsAnimationCompat, windowInsets, z);
                }
            }
        }

        /* renamed from: a */
        public static void m39509a(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, BoundsCompat boundsCompat) {
            Callback a = m39513a(view);
            if (a != null) {
                a.m39516a(windowInsetsAnimationCompat, boundsCompat);
                if (a.m39518a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m39509a(viewGroup.getChildAt(i), windowInsetsAnimationCompat, boundsCompat);
                }
            }
        }

        /* renamed from: a */
        public static void m39508a(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<WindowInsetsAnimationCompat> list) {
            Callback a = m39513a(view);
            if (a != null) {
                windowInsetsCompat = a.m39515a(windowInsetsCompat, list);
                if (a.m39518a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m39508a(viewGroup.getChildAt(i), windowInsetsCompat, list);
                }
            }
        }

        /* renamed from: a */
        public static void m39511a(@NonNull View view, @NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            Callback a = m39513a(view);
            if (a != null) {
                a.m39517a(windowInsetsAnimationCompat);
                if (a.m39518a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m39511a(viewGroup.getChildAt(i), windowInsetsAnimationCompat);
                }
            }
        }

        @Nullable
        /* renamed from: a */
        public static Callback m39513a(View view) {
            Object tag = view.getTag(C0236R.C0239id.tag_window_insets_animation_callback);
            if (tag instanceof Impl21OnApplyWindowInsetsListener) {
                return ((Impl21OnApplyWindowInsetsListener) tag).f3646a;
            }
            return null;
        }
    }
}

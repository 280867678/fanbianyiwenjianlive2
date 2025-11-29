package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public class WindowInsetsCompat {
    @NonNull

    /* renamed from: a */
    public static final WindowInsetsCompat f3661a;

    /* renamed from: b */
    public final Impl f3662b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Api21ReflectionHolder {

        /* renamed from: a */
        public static Field f3663a;

        /* renamed from: b */
        public static Field f3664b;

        /* renamed from: c */
        public static Field f3665c;

        /* renamed from: d */
        public static boolean f3666d;

        static {
            try {
                f3663a = View.class.getDeclaredField("mAttachInfo");
                f3663a.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f3664b = cls.getDeclaredField("mStableInsets");
                f3664b.setAccessible(true);
                f3665c = cls.getDeclaredField("mContentInsets");
                f3665c.setAccessible(true);
                f3666d = true;
            } catch (ReflectiveOperationException e) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
            }
        }

        @Nullable
        /* renamed from: a */
        public static WindowInsetsCompat m39477a(@NonNull View view) {
            if (f3666d && view.isAttachedToWindow()) {
                try {
                    Object obj = f3663a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f3664b.get(obj);
                        Rect rect2 = (Rect) f3665c.get(obj);
                        if (!(rect == null || rect2 == null)) {
                            WindowInsetsCompat a = new Builder().m39474a(Insets.m40042a(rect)).m39473b(Insets.m40042a(rect2)).m39476a();
                            a.m39493a(a);
                            a.m39498a(view.getRootView());
                            return a;
                        }
                    }
                } catch (IllegalAccessException e) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
                }
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public final BuilderImpl f3667a;

        public Builder() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.f3667a = new BuilderImpl30();
            } else if (i >= 29) {
                this.f3667a = new BuilderImpl29();
            } else if (i >= 20) {
                this.f3667a = new BuilderImpl20();
            } else {
                this.f3667a = new BuilderImpl();
            }
        }

        @NonNull
        /* renamed from: a */
        public Builder m39475a(int i, @NonNull Insets insets) {
            this.f3667a.mo39464a(i, insets);
            return this;
        }

        @NonNull
        @Deprecated
        /* renamed from: b */
        public Builder m39473b(@NonNull Insets insets) {
            this.f3667a.mo39466d(insets);
            return this;
        }

        @NonNull
        @Deprecated
        /* renamed from: a */
        public Builder m39474a(@NonNull Insets insets) {
            this.f3667a.mo39468b(insets);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat m39476a() {
            return this.f3667a.mo39469b();
        }

        public Builder(@NonNull WindowInsetsCompat windowInsetsCompat) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.f3667a = new BuilderImpl30(windowInsetsCompat);
            } else if (i >= 29) {
                this.f3667a = new BuilderImpl29(windowInsetsCompat);
            } else if (i >= 20) {
                this.f3667a = new BuilderImpl20(windowInsetsCompat);
            } else {
                this.f3667a = new BuilderImpl(windowInsetsCompat);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class BuilderImpl {

        /* renamed from: a */
        public final WindowInsetsCompat f3668a;

        /* renamed from: b */
        public Insets[] f3669b;

        public BuilderImpl() {
            this(new WindowInsetsCompat((WindowInsetsCompat) null));
        }

        /* renamed from: a */
        public void mo39464a(int i, @NonNull Insets insets) {
            if (this.f3669b == null) {
                this.f3669b = new Insets[9];
            }
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    this.f3669b[Type.m39439a(i2)] = insets;
                }
            }
        }

        /* renamed from: a */
        public void mo39470a(@NonNull Insets insets) {
        }

        @NonNull
        /* renamed from: b */
        public WindowInsetsCompat mo39469b() {
            m39472a();
            return this.f3668a;
        }

        /* renamed from: b */
        public void mo39468b(@NonNull Insets insets) {
        }

        /* renamed from: c */
        public void mo39467c(@NonNull Insets insets) {
        }

        /* renamed from: d */
        public void mo39466d(@NonNull Insets insets) {
        }

        /* renamed from: e */
        public void mo39465e(@NonNull Insets insets) {
        }

        public BuilderImpl(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f3668a = windowInsetsCompat;
        }

        /* renamed from: a */
        public final void m39472a() {
            Insets[] insetsArr = this.f3669b;
            if (insetsArr != null) {
                Insets insets = insetsArr[Type.m39439a(1)];
                Insets insets2 = this.f3669b[Type.m39439a(2)];
                if (insets != null && insets2 != null) {
                    mo39466d(Insets.m40041a(insets, insets2));
                } else if (insets != null) {
                    mo39466d(insets);
                } else if (insets2 != null) {
                    mo39466d(insets2);
                }
                Insets insets3 = this.f3669b[Type.m39439a(16)];
                if (insets3 != null) {
                    mo39467c(insets3);
                }
                Insets insets4 = this.f3669b[Type.m39439a(32)];
                if (insets4 != null) {
                    mo39470a(insets4);
                }
                Insets insets5 = this.f3669b[Type.m39439a(64)];
                if (insets5 != null) {
                    mo39465e(insets5);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    private static class BuilderImpl20 extends BuilderImpl {

        /* renamed from: c */
        public static Field f3670c;

        /* renamed from: d */
        public static boolean f3671d;

        /* renamed from: e */
        public static Constructor<WindowInsets> f3672e;

        /* renamed from: f */
        public static boolean f3673f;

        /* renamed from: g */
        public WindowInsets f3674g;

        /* renamed from: h */
        public Insets f3675h;

        public BuilderImpl20() {
            this.f3674g = m39471c();
        }

        @Nullable
        /* renamed from: c */
        public static WindowInsets m39471c() {
            if (!f3671d) {
                try {
                    f3670c = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
                }
                f3671d = true;
            }
            Field field = f3670c;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e2);
                }
            }
            if (!f3673f) {
                try {
                    f3672e = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
                }
                f3673f = true;
            }
            Constructor<WindowInsets> constructor = f3672e;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
                }
            }
            return null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* renamed from: b */
        public void mo39468b(@Nullable Insets insets) {
            this.f3675h = insets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* renamed from: d */
        public void mo39466d(@NonNull Insets insets) {
            WindowInsets windowInsets = this.f3674g;
            if (windowInsets != null) {
                this.f3674g = windowInsets.replaceSystemWindowInsets(insets.f3263b, insets.f3264c, insets.f3265d, insets.f3266e);
            }
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        @NonNull
        /* renamed from: b */
        public WindowInsetsCompat mo39469b() {
            m39472a();
            WindowInsetsCompat a = WindowInsetsCompat.m39497a(this.f3674g);
            a.m39492a(this.f3669b);
            a.m39489b(this.f3675h);
            return a;
        }

        public BuilderImpl20(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f3674g = windowInsetsCompat.m39478m();
        }
    }

    /* loaded from: classes.dex */
    private static class BuilderImpl29 extends BuilderImpl {

        /* renamed from: c */
        public final WindowInsets.Builder f3676c;

        public BuilderImpl29() {
            this.f3676c = new WindowInsets.Builder();
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* renamed from: a */
        public void mo39470a(@NonNull Insets insets) {
            this.f3676c.setMandatorySystemGestureInsets(insets.m40045a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* renamed from: b */
        public void mo39468b(@NonNull Insets insets) {
            this.f3676c.setStableInsets(insets.m40045a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* renamed from: c */
        public void mo39467c(@NonNull Insets insets) {
            this.f3676c.setSystemGestureInsets(insets.m40045a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* renamed from: d */
        public void mo39466d(@NonNull Insets insets) {
            this.f3676c.setSystemWindowInsets(insets.m40045a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* renamed from: e */
        public void mo39465e(@NonNull Insets insets) {
            this.f3676c.setTappableElementInsets(insets.m40045a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        @NonNull
        /* renamed from: b */
        public WindowInsetsCompat mo39469b() {
            m39472a();
            WindowInsetsCompat a = WindowInsetsCompat.m39497a(this.f3676c.build());
            a.m39492a(this.f3669b);
            return a;
        }

        public BuilderImpl29(@NonNull WindowInsetsCompat windowInsetsCompat) {
            WindowInsets.Builder builder;
            WindowInsets m = windowInsetsCompat.m39478m();
            if (m != null) {
                builder = new WindowInsets.Builder(m);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f3676c = builder;
        }
    }

    /* loaded from: classes.dex */
    private static class BuilderImpl30 extends BuilderImpl29 {
        public BuilderImpl30() {
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* renamed from: a */
        public void mo39464a(int i, @NonNull Insets insets) {
            this.f3676c.setInsets(TypeImpl30.m39438a(i), insets.m40045a());
        }

        public BuilderImpl30(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Impl {
        @NonNull

        /* renamed from: a */
        public static final WindowInsetsCompat f3677a = new Builder().m39476a().m39501a().m39491b().m39488c();

        /* renamed from: b */
        public final WindowInsetsCompat f3678b;

        public Impl(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f3678b = windowInsetsCompat;
        }

        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat mo39448a() {
            return this.f3678b;
        }

        /* renamed from: a */
        public void mo39440a(@NonNull View view) {
        }

        /* renamed from: a */
        public void mo39462a(@NonNull Insets insets) {
        }

        /* renamed from: a */
        public void mo39461a(@NonNull WindowInsetsCompat windowInsetsCompat) {
        }

        /* renamed from: a */
        public void mo39460a(Insets[] insetsArr) {
        }

        @NonNull
        /* renamed from: b */
        public WindowInsetsCompat mo39452b() {
            return this.f3678b;
        }

        /* renamed from: b */
        public void mo39445b(Insets insets) {
        }

        /* renamed from: b */
        public void mo39457b(@Nullable WindowInsetsCompat windowInsetsCompat) {
        }

        @NonNull
        /* renamed from: c */
        public WindowInsetsCompat mo39451c() {
            return this.f3678b;
        }

        @Nullable
        /* renamed from: d */
        public DisplayCutoutCompat mo39447d() {
            return null;
        }

        @NonNull
        /* renamed from: e */
        public Insets mo39444e() {
            return mo39456h();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl)) {
                return false;
            }
            Impl impl = (Impl) obj;
            return mo39455k() == impl.mo39455k() && mo39449j() == impl.mo39449j() && ObjectsCompat.m39792a(mo39456h(), impl.mo39456h()) && ObjectsCompat.m39792a(mo39450f(), impl.mo39450f()) && ObjectsCompat.m39792a(mo39447d(), impl.mo39447d());
        }

        @NonNull
        /* renamed from: f */
        public Insets mo39450f() {
            return Insets.f3262a;
        }

        @NonNull
        /* renamed from: g */
        public Insets mo39443g() {
            return mo39456h();
        }

        @NonNull
        /* renamed from: h */
        public Insets mo39456h() {
            return Insets.f3262a;
        }

        public int hashCode() {
            return ObjectsCompat.m39790a(Boolean.valueOf(mo39455k()), Boolean.valueOf(mo39449j()), mo39456h(), mo39450f(), mo39447d());
        }

        @NonNull
        /* renamed from: i */
        public Insets mo39442i() {
            return mo39456h();
        }

        /* renamed from: j */
        public boolean mo39449j() {
            return false;
        }

        /* renamed from: k */
        public boolean mo39455k() {
            return false;
        }

        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat mo39446a(int i, int i2, int i3, int i4) {
            return f3677a;
        }

        @NonNull
        /* renamed from: a */
        public Insets mo39441a(int i) {
            return Insets.f3262a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Impl20 extends Impl {

        /* renamed from: c */
        public static boolean f3679c;

        /* renamed from: d */
        public static Method f3680d;

        /* renamed from: e */
        public static Class<?> f3681e;

        /* renamed from: f */
        public static Class<?> f3682f;

        /* renamed from: g */
        public static Field f3683g;

        /* renamed from: h */
        public static Field f3684h;
        @NonNull

        /* renamed from: i */
        public final WindowInsets f3685i;

        /* renamed from: j */
        public Insets[] f3686j;

        /* renamed from: k */
        public Insets f3687k;

        /* renamed from: l */
        public WindowInsetsCompat f3688l;

        /* renamed from: m */
        public Insets f3689m;

        public Impl20(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.f3687k = null;
            this.f3685i = windowInsets;
        }

        @SuppressLint({"PrivateApi"})
        /* renamed from: m */
        public static void m39453m() {
            try {
                f3680d = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                f3681e = Class.forName("android.view.ViewRootImpl");
                f3682f = Class.forName("android.view.View$AttachInfo");
                f3683g = f3682f.getDeclaredField("mVisibleInsets");
                f3684h = f3681e.getDeclaredField("mAttachInfo");
                f3683g.setAccessible(true);
                f3684h.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            f3679c = true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: a */
        public Insets mo39441a(int i) {
            return m39463a(i, false);
        }

        @NonNull
        /* renamed from: b */
        public Insets m39459b(int i, boolean z) {
            int i2;
            DisplayCutoutCompat displayCutoutCompat;
            if (i != 1) {
                Insets insets = null;
                if (i != 2) {
                    if (i == 8) {
                        Insets[] insetsArr = this.f3686j;
                        if (insetsArr != null) {
                            insets = insetsArr[Type.m39439a(8)];
                        }
                        if (insets != null) {
                            return insets;
                        }
                        Insets h = mo39456h();
                        Insets l = m39454l();
                        int i3 = h.f3266e;
                        if (i3 > l.f3266e) {
                            return Insets.m40044a(0, 0, 0, i3);
                        }
                        Insets insets2 = this.f3689m;
                        if (insets2 == null || insets2.equals(Insets.f3262a) || (i2 = this.f3689m.f3266e) <= l.f3266e) {
                            return Insets.f3262a;
                        }
                        return Insets.m40044a(0, 0, 0, i2);
                    } else if (i == 16) {
                        return mo39443g();
                    } else {
                        if (i == 32) {
                            return mo39444e();
                        }
                        if (i == 64) {
                            return mo39442i();
                        }
                        if (i != 128) {
                            return Insets.f3262a;
                        }
                        WindowInsetsCompat windowInsetsCompat = this.f3688l;
                        if (windowInsetsCompat != null) {
                            displayCutoutCompat = windowInsetsCompat.m39487d();
                        } else {
                            displayCutoutCompat = mo39447d();
                        }
                        if (displayCutoutCompat != null) {
                            return Insets.m40044a(displayCutoutCompat.m39747b(), displayCutoutCompat.m39745d(), displayCutoutCompat.m39746c(), displayCutoutCompat.m39749a());
                        }
                        return Insets.f3262a;
                    }
                } else if (z) {
                    Insets l2 = m39454l();
                    Insets f = mo39450f();
                    return Insets.m40044a(Math.max(l2.f3263b, f.f3263b), 0, Math.max(l2.f3265d, f.f3265d), Math.max(l2.f3266e, f.f3266e));
                } else {
                    Insets h2 = mo39456h();
                    WindowInsetsCompat windowInsetsCompat2 = this.f3688l;
                    if (windowInsetsCompat2 != null) {
                        insets = windowInsetsCompat2.m39485f();
                    }
                    int i4 = h2.f3266e;
                    if (insets != null) {
                        i4 = Math.min(i4, insets.f3266e);
                    }
                    return Insets.m40044a(h2.f3263b, 0, h2.f3265d, i4);
                }
            } else if (z) {
                return Insets.m40044a(0, Math.max(m39454l().f3264c, mo39456h().f3264c), 0, 0);
            } else {
                return Insets.m40044a(0, mo39456h().f3264c, 0, 0);
            }
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            return Objects.equals(this.f3689m, ((Impl20) obj).f3689m);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: h */
        public final Insets mo39456h() {
            if (this.f3687k == null) {
                this.f3687k = Insets.m40044a(this.f3685i.getSystemWindowInsetLeft(), this.f3685i.getSystemWindowInsetTop(), this.f3685i.getSystemWindowInsetRight(), this.f3685i.getSystemWindowInsetBottom());
            }
            return this.f3687k;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: k */
        public boolean mo39455k() {
            return this.f3685i.isRound();
        }

        /* renamed from: l */
        public final Insets m39454l() {
            WindowInsetsCompat windowInsetsCompat = this.f3688l;
            if (windowInsetsCompat != null) {
                return windowInsetsCompat.m39485f();
            }
            return Insets.f3262a;
        }

        @NonNull
        @SuppressLint({"WrongConstant"})
        /* renamed from: a */
        public final Insets m39463a(int i, boolean z) {
            Insets insets = Insets.f3262a;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    insets = Insets.m40041a(insets, m39459b(i2, z));
                }
            }
            return insets;
        }

        public Impl20(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl20 impl20) {
            this(windowInsetsCompat, new WindowInsets(impl20.f3685i));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat mo39446a(int i, int i2, int i3, int i4) {
            Builder builder = new Builder(WindowInsetsCompat.m39497a(this.f3685i));
            builder.m39473b(WindowInsetsCompat.m39494a(mo39456h(), i, i2, i3, i4));
            builder.m39474a(WindowInsetsCompat.m39494a(mo39450f(), i, i2, i3, i4));
            return builder.m39476a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: a */
        public void mo39461a(@NonNull WindowInsetsCompat windowInsetsCompat) {
            windowInsetsCompat.m39493a(this.f3688l);
            windowInsetsCompat.m39495a(this.f3689m);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: a */
        public void mo39462a(@NonNull Insets insets) {
            this.f3689m = insets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: a */
        public void mo39440a(@NonNull View view) {
            Insets b = m39458b(view);
            if (b == null) {
                b = Insets.f3262a;
            }
            mo39462a(b);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: a */
        public void mo39460a(Insets[] insetsArr) {
            this.f3686j = insetsArr;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: b */
        public void mo39457b(@Nullable WindowInsetsCompat windowInsetsCompat) {
            this.f3688l = windowInsetsCompat;
        }

        @Nullable
        /* renamed from: b */
        public final Insets m39458b(@NonNull View view) {
            if (Build.VERSION.SDK_INT < 30) {
                if (!f3679c) {
                    m39453m();
                }
                Method method = f3680d;
                if (!(method == null || f3682f == null || f3683g == null)) {
                    try {
                        Object invoke = method.invoke(view, new Object[0]);
                        if (invoke == null) {
                            Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                            return null;
                        }
                        Rect rect = (Rect) f3683g.get(f3684h.get(invoke));
                        if (rect != null) {
                            return Insets.m40042a(rect);
                        }
                        return null;
                    } catch (ReflectiveOperationException e) {
                        Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                    }
                }
                return null;
            }
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
    }

    /* loaded from: classes.dex */
    private static class Impl21 extends Impl20 {

        /* renamed from: n */
        public Insets f3690n;

        public Impl21(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f3690n = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: b */
        public WindowInsetsCompat mo39452b() {
            return WindowInsetsCompat.m39497a(this.f3685i.consumeStableInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: c */
        public WindowInsetsCompat mo39451c() {
            return WindowInsetsCompat.m39497a(this.f3685i.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: f */
        public final Insets mo39450f() {
            if (this.f3690n == null) {
                this.f3690n = Insets.m40044a(this.f3685i.getStableInsetLeft(), this.f3685i.getStableInsetTop(), this.f3685i.getStableInsetRight(), this.f3685i.getStableInsetBottom());
            }
            return this.f3690n;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: j */
        public boolean mo39449j() {
            return this.f3685i.isConsumed();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: b */
        public void mo39445b(@Nullable Insets insets) {
            this.f3690n = insets;
        }

        public Impl21(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl21 impl21) {
            super(windowInsetsCompat, impl21);
            this.f3690n = null;
            this.f3690n = impl21.f3690n;
        }
    }

    /* loaded from: classes.dex */
    private static class Impl28 extends Impl21 {
        public Impl28(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat mo39448a() {
            return WindowInsetsCompat.m39497a(this.f3685i.consumeDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @Nullable
        /* renamed from: d */
        public DisplayCutoutCompat mo39447d() {
            return DisplayCutoutCompat.m39748a(this.f3685i.getDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl28)) {
                return false;
            }
            Impl28 impl28 = (Impl28) obj;
            return Objects.equals(this.f3685i, impl28.f3685i) && Objects.equals(this.f3689m, impl28.f3689m);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public int hashCode() {
            return this.f3685i.hashCode();
        }

        public Impl28(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl28 impl28) {
            super(windowInsetsCompat, impl28);
        }
    }

    /* loaded from: classes.dex */
    private static class Impl30 extends Impl29 {
        @NonNull

        /* renamed from: r */
        public static final WindowInsetsCompat f3694r = WindowInsetsCompat.m39497a(WindowInsets.CONSUMED);

        public Impl30(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: a */
        public Insets mo39441a(int i) {
            return Insets.m40043a(this.f3685i.getInsets(TypeImpl30.m39438a(i)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: a */
        public final void mo39440a(@NonNull View view) {
        }

        public Impl30(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl30 impl30) {
            super(windowInsetsCompat, impl30);
        }
    }

    /* loaded from: classes.dex */
    public static final class Type {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface InsetsType {
        }

        /* renamed from: a */
        public static int m39439a(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i);
        }
    }

    /* loaded from: classes.dex */
    private static final class TypeImpl30 {
        /* renamed from: a */
        public static int m39438a(int i) {
            int i2;
            int i3 = 0;
            for (int i4 = 1; i4 <= 256; i4 <<= 1) {
                if ((i & i4) != 0) {
                    if (i4 == 1) {
                        i2 = WindowInsets.Type.statusBars();
                    } else if (i4 == 2) {
                        i2 = WindowInsets.Type.navigationBars();
                    } else if (i4 == 4) {
                        i2 = WindowInsets.Type.captionBar();
                    } else if (i4 == 8) {
                        i2 = WindowInsets.Type.ime();
                    } else if (i4 == 16) {
                        i2 = WindowInsets.Type.systemGestures();
                    } else if (i4 == 32) {
                        i2 = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i4 == 64) {
                        i2 = WindowInsets.Type.tappableElement();
                    } else if (i4 == 128) {
                        i2 = WindowInsets.Type.displayCutout();
                    }
                    i3 |= i2;
                }
            }
            return i3;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f3661a = Impl30.f3694r;
        } else {
            f3661a = Impl.f3677a;
        }
    }

    public WindowInsetsCompat(@NonNull WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.f3662b = new Impl30(this, windowInsets);
        } else if (i >= 29) {
            this.f3662b = new Impl29(this, windowInsets);
        } else if (i >= 28) {
            this.f3662b = new Impl28(this, windowInsets);
        } else if (i >= 21) {
            this.f3662b = new Impl21(this, windowInsets);
        } else if (i >= 20) {
            this.f3662b = new Impl20(this, windowInsets);
        } else {
            this.f3662b = new Impl(this);
        }
    }

    @NonNull
    /* renamed from: a */
    public static WindowInsetsCompat m39497a(@NonNull WindowInsets windowInsets) {
        return m39496a(windowInsets, null);
    }

    @NonNull
    @Deprecated
    /* renamed from: b */
    public WindowInsetsCompat m39490b(int i, int i2, int i3, int i4) {
        return new Builder(this).m39473b(Insets.m40044a(i, i2, i3, i4)).m39476a();
    }

    @NonNull
    @Deprecated
    /* renamed from: c */
    public WindowInsetsCompat m39488c() {
        return this.f3662b.mo39451c();
    }

    @Nullable
    /* renamed from: d */
    public DisplayCutoutCompat m39487d() {
        return this.f3662b.mo39447d();
    }

    @NonNull
    @Deprecated
    /* renamed from: e */
    public Insets m39486e() {
        return this.f3662b.mo39444e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowInsetsCompat)) {
            return false;
        }
        return ObjectsCompat.m39792a(this.f3662b, ((WindowInsetsCompat) obj).f3662b);
    }

    @NonNull
    @Deprecated
    /* renamed from: f */
    public Insets m39485f() {
        return this.f3662b.mo39450f();
    }

    @Deprecated
    /* renamed from: g */
    public int m39484g() {
        return this.f3662b.mo39456h().f3266e;
    }

    @Deprecated
    /* renamed from: h */
    public int m39483h() {
        return this.f3662b.mo39456h().f3263b;
    }

    public int hashCode() {
        Impl impl = this.f3662b;
        if (impl == null) {
            return 0;
        }
        return impl.hashCode();
    }

    @Deprecated
    /* renamed from: i */
    public int m39482i() {
        return this.f3662b.mo39456h().f3265d;
    }

    @Deprecated
    /* renamed from: j */
    public int m39481j() {
        return this.f3662b.mo39456h().f3264c;
    }

    @Deprecated
    /* renamed from: k */
    public boolean m39480k() {
        return !this.f3662b.mo39456h().equals(Insets.f3262a);
    }

    /* renamed from: l */
    public boolean m39479l() {
        return this.f3662b.mo39449j();
    }

    @Nullable
    /* renamed from: m */
    public WindowInsets m39478m() {
        Impl impl = this.f3662b;
        if (impl instanceof Impl20) {
            return ((Impl20) impl).f3685i;
        }
        return null;
    }

    @NonNull
    /* renamed from: a */
    public static WindowInsetsCompat m39496a(@NonNull WindowInsets windowInsets, @Nullable View view) {
        Preconditions.m39784a(windowInsets);
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            windowInsetsCompat.m39493a(ViewCompat.m39583z(view));
            windowInsetsCompat.m39498a(view.getRootView());
        }
        return windowInsetsCompat;
    }

    /* loaded from: classes.dex */
    private static class Impl29 extends Impl28 {

        /* renamed from: o */
        public Insets f3691o = null;

        /* renamed from: p */
        public Insets f3692p = null;

        /* renamed from: q */
        public Insets f3693q = null;

        public Impl29(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat mo39446a(int i, int i2, int i3, int i4) {
            return WindowInsetsCompat.m39497a(this.f3685i.inset(i, i2, i3, i4));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl21, androidx.core.view.WindowInsetsCompat.Impl
        /* renamed from: b */
        public void mo39445b(@Nullable Insets insets) {
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: e */
        public Insets mo39444e() {
            if (this.f3692p == null) {
                this.f3692p = Insets.m40043a(this.f3685i.getMandatorySystemGestureInsets());
            }
            return this.f3692p;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: g */
        public Insets mo39443g() {
            if (this.f3691o == null) {
                this.f3691o = Insets.m40043a(this.f3685i.getSystemGestureInsets());
            }
            return this.f3691o;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* renamed from: i */
        public Insets mo39442i() {
            if (this.f3693q == null) {
                this.f3693q = Insets.m40043a(this.f3685i.getTappableElementInsets());
            }
            return this.f3693q;
        }

        public Impl29(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl29 impl29) {
            super(windowInsetsCompat, impl29);
        }
    }

    @NonNull
    @Deprecated
    /* renamed from: b */
    public WindowInsetsCompat m39491b() {
        return this.f3662b.mo39452b();
    }

    /* renamed from: b */
    public void m39489b(@Nullable Insets insets) {
        this.f3662b.mo39445b(insets);
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public WindowInsetsCompat m39501a() {
        return this.f3662b.mo39448a();
    }

    @NonNull
    /* renamed from: a */
    public WindowInsetsCompat m39499a(@IntRange(from = 0) int i, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3, @IntRange(from = 0) int i4) {
        return this.f3662b.mo39446a(i, i2, i3, i4);
    }

    @NonNull
    /* renamed from: a */
    public Insets m39500a(int i) {
        return this.f3662b.mo39441a(i);
    }

    public WindowInsetsCompat(@Nullable WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat != null) {
            Impl impl = windowInsetsCompat.f3662b;
            if (Build.VERSION.SDK_INT >= 30 && (impl instanceof Impl30)) {
                this.f3662b = new Impl30(this, (Impl30) impl);
            } else if (Build.VERSION.SDK_INT >= 29 && (impl instanceof Impl29)) {
                this.f3662b = new Impl29(this, (Impl29) impl);
            } else if (Build.VERSION.SDK_INT >= 28 && (impl instanceof Impl28)) {
                this.f3662b = new Impl28(this, (Impl28) impl);
            } else if (Build.VERSION.SDK_INT >= 21 && (impl instanceof Impl21)) {
                this.f3662b = new Impl21(this, (Impl21) impl);
            } else if (Build.VERSION.SDK_INT < 20 || !(impl instanceof Impl20)) {
                this.f3662b = new Impl(this);
            } else {
                this.f3662b = new Impl20(this, (Impl20) impl);
            }
            impl.mo39461a(this);
            return;
        }
        this.f3662b = new Impl(this);
    }

    /* renamed from: a */
    public static Insets m39494a(@NonNull Insets insets, int i, int i2, int i3, int i4) {
        int max = Math.max(0, insets.f3263b - i);
        int max2 = Math.max(0, insets.f3264c - i2);
        int max3 = Math.max(0, insets.f3265d - i3);
        int max4 = Math.max(0, insets.f3266e - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? insets : Insets.m40044a(max, max2, max3, max4);
    }

    /* renamed from: a */
    public void m39492a(Insets[] insetsArr) {
        this.f3662b.mo39460a(insetsArr);
    }

    /* renamed from: a */
    public void m39493a(@Nullable WindowInsetsCompat windowInsetsCompat) {
        this.f3662b.mo39457b(windowInsetsCompat);
    }

    /* renamed from: a */
    public void m39495a(@NonNull Insets insets) {
        this.f3662b.mo39462a(insets);
    }

    /* renamed from: a */
    public void m39498a(@NonNull View view) {
        this.f3662b.mo39440a(view);
    }
}

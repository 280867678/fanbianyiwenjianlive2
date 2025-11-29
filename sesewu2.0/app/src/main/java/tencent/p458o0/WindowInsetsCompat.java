package tencent.p458o0;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import tencent.p241h0.Insets;
import tencent.p583s1.outline;

/* renamed from: tencent.o0.b0 */
/* loaded from: classes.dex */
public class WindowInsetsCompat {

    /* renamed from: b */
    public static final WindowInsetsCompat f15233b;

    /* renamed from: a */
    public final C3597j f15234a;

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$c */
    /* loaded from: classes.dex */
    public static class C3590c extends C3589b {
        public C3590c() {
        }

        public C3590c(WindowInsetsCompat b0Var) {
            super(b0Var);
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$d */
    /* loaded from: classes.dex */
    public static class C3591d {

        /* renamed from: a */
        public final WindowInsetsCompat f15242a = new WindowInsetsCompat((WindowInsetsCompat) null);

        /* renamed from: a */
        public WindowInsetsCompat mo6581a() {
            throw null;
        }

        /* renamed from: b */
        public void mo6580b(Insets bVar) {
            throw null;
        }

        /* renamed from: c */
        public void mo6579c(Insets bVar) {
            throw null;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$e */
    /* loaded from: classes.dex */
    public static class C3592e extends C3597j {

        /* renamed from: g */
        public static boolean f15243g = false;

        /* renamed from: h */
        public static Method f15244h;

        /* renamed from: i */
        public static Class<?> f15245i;

        /* renamed from: j */
        public static Class<?> f15246j;

        /* renamed from: k */
        public static Field f15247k;

        /* renamed from: l */
        public static Field f15248l;

        /* renamed from: c */
        public final WindowInsets f15249c;

        /* renamed from: d */
        public Insets f15250d = null;

        /* renamed from: e */
        public WindowInsetsCompat f15251e;

        /* renamed from: f */
        public Insets f15252f;

        public C3592e(WindowInsetsCompat b0Var, WindowInsets windowInsets) {
            super(b0Var);
            this.f15249c = windowInsets;
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: d */
        public void mo6575d(View view) {
            if (Build.VERSION.SDK_INT < 30) {
                if (!f15243g) {
                    try {
                        f15244h = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                        f15245i = Class.forName("android.view.ViewRootImpl");
                        Class<?> cls = Class.forName("android.view.View$AttachInfo");
                        f15246j = cls;
                        f15247k = cls.getDeclaredField("mVisibleInsets");
                        f15248l = f15245i.getDeclaredField("mAttachInfo");
                        f15247k.setAccessible(true);
                        f15248l.setAccessible(true);
                    } catch (ReflectiveOperationException e) {
                        StringBuilder T = outline.m3646T("Failed to get visible insets. (Reflection error). ");
                        T.append(e.getMessage());
                        Log.e("WindowInsetsCompat", T.toString(), e);
                    }
                    f15243g = true;
                }
                Method method = f15244h;
                Insets bVar = null;
                if (!(method == null || f15246j == null || f15247k == null)) {
                    try {
                        Object invoke = method.invoke(view, new Object[0]);
                        if (invoke == null) {
                            Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        } else {
                            Rect rect = (Rect) f15247k.get(f15248l.get(invoke));
                            if (rect != null) {
                                bVar = Insets.m8381a(rect.left, rect.top, rect.right, rect.bottom);
                            }
                        }
                    } catch (ReflectiveOperationException e2) {
                        StringBuilder T2 = outline.m3646T("Failed to get visible insets. (Reflection error). ");
                        T2.append(e2.getMessage());
                        Log.e("WindowInsetsCompat", T2.toString(), e2);
                    }
                }
                if (bVar == null) {
                    bVar = Insets.f10029e;
                }
                this.f15252f = bVar;
                return;
            }
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            return Objects.equals(this.f15252f, ((C3592e) obj).f15252f);
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: h */
        public final Insets mo6571h() {
            if (this.f15250d == null) {
                this.f15250d = Insets.m8381a(this.f15249c.getSystemWindowInsetLeft(), this.f15249c.getSystemWindowInsetTop(), this.f15249c.getSystemWindowInsetRight(), this.f15249c.getSystemWindowInsetBottom());
            }
            return this.f15250d;
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: i */
        public WindowInsetsCompat mo6570i(int i, int i2, int i3, int i4) {
            C3591d dVar;
            WindowInsetsCompat j = WindowInsetsCompat.m6583j(this.f15249c);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 30) {
                dVar = new C3590c(j);
            } else if (i5 >= 29) {
                dVar = new C3589b(j);
            } else {
                dVar = new C3588a(j);
            }
            dVar.mo6579c(WindowInsetsCompat.m6587f(mo6571h(), i, i2, i3, i4));
            dVar.mo6580b(WindowInsetsCompat.m6587f(mo6572g(), i, i2, i3, i4));
            return dVar.mo6581a();
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: k */
        public boolean mo6568k() {
            return this.f15249c.isRound();
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: l */
        public void mo6567l(Insets[] bVarArr) {
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: m */
        public void mo6566m(WindowInsetsCompat b0Var) {
            this.f15251e = b0Var;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$f */
    /* loaded from: classes.dex */
    public static class C3593f extends C3592e {

        /* renamed from: m */
        public Insets f15253m = null;

        public C3593f(WindowInsetsCompat b0Var, WindowInsets windowInsets) {
            super(b0Var, windowInsets);
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: b */
        public WindowInsetsCompat mo6577b() {
            return WindowInsetsCompat.m6583j(this.f15249c.consumeStableInsets());
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: c */
        public WindowInsetsCompat mo6576c() {
            return WindowInsetsCompat.m6583j(this.f15249c.consumeSystemWindowInsets());
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: g */
        public final Insets mo6572g() {
            if (this.f15253m == null) {
                this.f15253m = Insets.m8381a(this.f15249c.getStableInsetLeft(), this.f15249c.getStableInsetTop(), this.f15249c.getStableInsetRight(), this.f15249c.getStableInsetBottom());
            }
            return this.f15253m;
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: j */
        public boolean mo6569j() {
            return this.f15249c.isConsumed();
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: n */
        public void mo6565n(Insets bVar) {
            this.f15253m = bVar;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$g */
    /* loaded from: classes.dex */
    public static class C3594g extends C3593f {
        public C3594g(WindowInsetsCompat b0Var, WindowInsets windowInsets) {
            super(b0Var, windowInsets);
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: a */
        public WindowInsetsCompat mo6578a() {
            return WindowInsetsCompat.m6583j(this.f15249c.consumeDisplayCutout());
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: e */
        public DisplayCutoutCompat mo6574e() {
            DisplayCutout displayCutout = this.f15249c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new DisplayCutoutCompat(displayCutout);
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3592e, tencent.p458o0.WindowInsetsCompat.C3597j
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3594g)) {
                return false;
            }
            C3594g gVar = (C3594g) obj;
            return Objects.equals(this.f15249c, gVar.f15249c) && Objects.equals(this.f15252f, gVar.f15252f);
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        public int hashCode() {
            return this.f15249c.hashCode();
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$h */
    /* loaded from: classes.dex */
    public static class C3595h extends C3594g {

        /* renamed from: n */
        public Insets f15254n = null;

        public C3595h(WindowInsetsCompat b0Var, WindowInsets windowInsets) {
            super(b0Var, windowInsets);
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: f */
        public Insets mo6573f() {
            if (this.f15254n == null) {
                android.graphics.Insets mandatorySystemGestureInsets = this.f15249c.getMandatorySystemGestureInsets();
                this.f15254n = Insets.m8381a(mandatorySystemGestureInsets.left, mandatorySystemGestureInsets.top, mandatorySystemGestureInsets.right, mandatorySystemGestureInsets.bottom);
            }
            return this.f15254n;
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3592e, tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: i */
        public WindowInsetsCompat mo6570i(int i, int i2, int i3, int i4) {
            return WindowInsetsCompat.m6583j(this.f15249c.inset(i, i2, i3, i4));
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3593f, tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: n */
        public void mo6565n(Insets bVar) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$i */
    /* loaded from: classes.dex */
    public static class C3596i extends C3595h {

        /* renamed from: o */
        public static final WindowInsetsCompat f15255o = WindowInsetsCompat.m6583j(WindowInsets.CONSUMED);

        public C3596i(WindowInsetsCompat b0Var, WindowInsets windowInsets) {
            super(b0Var, windowInsets);
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3592e, tencent.p458o0.WindowInsetsCompat.C3597j
        /* renamed from: d */
        public final void mo6575d(View view) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$j */
    /* loaded from: classes.dex */
    public static class C3597j {

        /* renamed from: b */
        public static final WindowInsetsCompat f15256b;

        /* renamed from: a */
        public final WindowInsetsCompat f15257a;

        static {
            C3591d dVar;
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                dVar = new C3590c();
            } else if (i >= 29) {
                dVar = new C3589b();
            } else {
                dVar = new C3588a();
            }
            f15256b = dVar.mo6581a().f15234a.mo6578a().f15234a.mo6577b().m6592a();
        }

        public C3597j(WindowInsetsCompat b0Var) {
            this.f15257a = b0Var;
        }

        /* renamed from: a */
        public WindowInsetsCompat mo6578a() {
            return this.f15257a;
        }

        /* renamed from: b */
        public WindowInsetsCompat mo6577b() {
            return this.f15257a;
        }

        /* renamed from: c */
        public WindowInsetsCompat mo6576c() {
            return this.f15257a;
        }

        /* renamed from: d */
        public void mo6575d(View view) {
        }

        /* renamed from: e */
        public DisplayCutoutCompat mo6574e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3597j)) {
                return false;
            }
            C3597j jVar = (C3597j) obj;
            return mo6568k() == jVar.mo6568k() && mo6569j() == jVar.mo6569j() && Objects.equals(mo6571h(), jVar.mo6571h()) && Objects.equals(mo6572g(), jVar.mo6572g()) && Objects.equals(mo6574e(), jVar.mo6574e());
        }

        /* renamed from: f */
        public Insets mo6573f() {
            return mo6571h();
        }

        /* renamed from: g */
        public Insets mo6572g() {
            return Insets.f10029e;
        }

        /* renamed from: h */
        public Insets mo6571h() {
            return Insets.f10029e;
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(mo6568k()), Boolean.valueOf(mo6569j()), mo6571h(), mo6572g(), mo6574e());
        }

        /* renamed from: i */
        public WindowInsetsCompat mo6570i(int i, int i2, int i3, int i4) {
            return f15256b;
        }

        /* renamed from: j */
        public boolean mo6569j() {
            return false;
        }

        /* renamed from: k */
        public boolean mo6568k() {
            return false;
        }

        /* renamed from: l */
        public void mo6567l(Insets[] bVarArr) {
        }

        /* renamed from: m */
        public void mo6566m(WindowInsetsCompat b0Var) {
        }

        /* renamed from: n */
        public void mo6565n(Insets bVar) {
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f15233b = C3596i.f15255o;
        } else {
            f15233b = C3597j.f15256b;
        }
    }

    public WindowInsetsCompat(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.f15234a = new C3596i(this, windowInsets);
        } else if (i >= 29) {
            this.f15234a = new C3595h(this, windowInsets);
        } else if (i >= 28) {
            this.f15234a = new C3594g(this, windowInsets);
        } else {
            this.f15234a = new C3593f(this, windowInsets);
        }
    }

    /* renamed from: f */
    public static Insets m6587f(Insets bVar, int i, int i2, int i3, int i4) {
        int max = Math.max(0, bVar.f10030a - i);
        int max2 = Math.max(0, bVar.f10031b - i2);
        int max3 = Math.max(0, bVar.f10032c - i3);
        int max4 = Math.max(0, bVar.f10033d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? bVar : Insets.m8381a(max, max2, max3, max4);
    }

    /* renamed from: j */
    public static WindowInsetsCompat m6583j(WindowInsets windowInsets) {
        return m6582k(windowInsets, null);
    }

    /* renamed from: k */
    public static WindowInsetsCompat m6582k(WindowInsets windowInsets, View view) {
        Objects.requireNonNull(windowInsets);
        WindowInsetsCompat b0Var = new WindowInsetsCompat(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            b0Var.f15234a.mo6566m(ViewCompat.m6530i(view));
            b0Var.f15234a.mo6575d(view.getRootView());
        }
        return b0Var;
    }

    @Deprecated
    /* renamed from: a */
    public WindowInsetsCompat m6592a() {
        return this.f15234a.mo6576c();
    }

    @Deprecated
    /* renamed from: b */
    public int m6591b() {
        return this.f15234a.mo6571h().f10033d;
    }

    @Deprecated
    /* renamed from: c */
    public int m6590c() {
        return this.f15234a.mo6571h().f10030a;
    }

    @Deprecated
    /* renamed from: d */
    public int m6589d() {
        return this.f15234a.mo6571h().f10032c;
    }

    @Deprecated
    /* renamed from: e */
    public int m6588e() {
        return this.f15234a.mo6571h().f10031b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowInsetsCompat)) {
            return false;
        }
        return Objects.equals(this.f15234a, ((WindowInsetsCompat) obj).f15234a);
    }

    /* renamed from: g */
    public boolean m6586g() {
        return this.f15234a.mo6569j();
    }

    @Deprecated
    /* renamed from: h */
    public WindowInsetsCompat m6585h(int i, int i2, int i3, int i4) {
        C3591d dVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            dVar = new C3590c(this);
        } else if (i5 >= 29) {
            dVar = new C3589b(this);
        } else {
            dVar = new C3588a(this);
        }
        dVar.mo6579c(Insets.m8381a(i, i2, i3, i4));
        return dVar.mo6581a();
    }

    public int hashCode() {
        C3597j jVar = this.f15234a;
        if (jVar == null) {
            return 0;
        }
        return jVar.hashCode();
    }

    /* renamed from: i */
    public WindowInsets m6584i() {
        C3597j jVar = this.f15234a;
        if (jVar instanceof C3592e) {
            return ((C3592e) jVar).f15249c;
        }
        return null;
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$b */
    /* loaded from: classes.dex */
    public static class C3589b extends C3591d {

        /* renamed from: b */
        public final WindowInsets.Builder f15241b;

        public C3589b() {
            this.f15241b = new WindowInsets.Builder();
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3591d
        /* renamed from: a */
        public WindowInsetsCompat mo6581a() {
            WindowInsetsCompat j = WindowInsetsCompat.m6583j(this.f15241b.build());
            j.f15234a.mo6567l(null);
            return j;
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3591d
        /* renamed from: b */
        public void mo6580b(Insets bVar) {
            this.f15241b.setStableInsets(bVar.m8380b());
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3591d
        /* renamed from: c */
        public void mo6579c(Insets bVar) {
            this.f15241b.setSystemWindowInsets(bVar.m8380b());
        }

        public C3589b(WindowInsetsCompat b0Var) {
            WindowInsets.Builder builder;
            WindowInsets i = b0Var.m6584i();
            if (i != null) {
                builder = new WindowInsets.Builder(i);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f15241b = builder;
        }
    }

    public WindowInsetsCompat(WindowInsetsCompat b0Var) {
        this.f15234a = new C3597j(this);
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: tencent.o0.b0$a */
    /* loaded from: classes.dex */
    public static class C3588a extends C3591d {

        /* renamed from: d */
        public static Field f15235d = null;

        /* renamed from: e */
        public static boolean f15236e = false;

        /* renamed from: f */
        public static Constructor<WindowInsets> f15237f = null;

        /* renamed from: g */
        public static boolean f15238g = false;

        /* renamed from: b */
        public WindowInsets f15239b;

        /* renamed from: c */
        public Insets f15240c;

        public C3588a() {
            WindowInsets windowInsets;
            if (!f15236e) {
                try {
                    f15235d = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
                }
                f15236e = true;
            }
            Field field = f15235d;
            WindowInsets windowInsets2 = null;
            if (field != null) {
                try {
                    windowInsets = (WindowInsets) field.get(null);
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e2);
                }
                if (windowInsets != null) {
                    windowInsets2 = new WindowInsets(windowInsets);
                    this.f15239b = windowInsets2;
                }
            }
            if (!f15238g) {
                try {
                    f15237f = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
                }
                f15238g = true;
            }
            Constructor<WindowInsets> constructor = f15237f;
            if (constructor != null) {
                try {
                    windowInsets2 = constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
                }
            }
            this.f15239b = windowInsets2;
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3591d
        /* renamed from: a */
        public WindowInsetsCompat mo6581a() {
            WindowInsetsCompat j = WindowInsetsCompat.m6583j(this.f15239b);
            j.f15234a.mo6567l(null);
            j.f15234a.mo6565n(this.f15240c);
            return j;
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3591d
        /* renamed from: b */
        public void mo6580b(Insets bVar) {
            this.f15240c = bVar;
        }

        @Override // tencent.p458o0.WindowInsetsCompat.C3591d
        /* renamed from: c */
        public void mo6579c(Insets bVar) {
            WindowInsets windowInsets = this.f15239b;
            if (windowInsets != null) {
                this.f15239b = windowInsets.replaceSystemWindowInsets(bVar.f10030a, bVar.f10031b, bVar.f10032c, bVar.f10033d);
            }
        }

        public C3588a(WindowInsetsCompat b0Var) {
            this.f15239b = b0Var.m6584i();
        }
    }
}

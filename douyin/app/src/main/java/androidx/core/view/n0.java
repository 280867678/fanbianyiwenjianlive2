package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.WindowInsets;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Objects;

/* compiled from: WindowInsetsCompat.java */
/* loaded from: classes.dex */
public class n0 {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1130b = "WindowInsetsCompat";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: c  reason: collision with root package name */
    public static final n0 f1131c = new a().a().a().b().c();

    /* renamed from: a  reason: collision with root package name */
    private final i f1132a;

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final d f1133a;

        public a() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                this.f1133a = new c();
            } else if (i >= 20) {
                this.f1133a = new b();
            } else {
                this.f1133a = new d();
            }
        }

        @NonNull
        public a a(@NonNull androidx.core.graphics.e eVar) {
            this.f1133a.a(eVar);
            return this;
        }

        @NonNull
        public a b(@NonNull androidx.core.graphics.e eVar) {
            this.f1133a.b(eVar);
            return this;
        }

        @NonNull
        public a c(@NonNull androidx.core.graphics.e eVar) {
            this.f1133a.c(eVar);
            return this;
        }

        @NonNull
        public a d(@NonNull androidx.core.graphics.e eVar) {
            this.f1133a.d(eVar);
            return this;
        }

        @NonNull
        public a e(@NonNull androidx.core.graphics.e eVar) {
            this.f1133a.e(eVar);
            return this;
        }

        @NonNull
        public a a(@Nullable androidx.core.view.d dVar) {
            this.f1133a.a(dVar);
            return this;
        }

        @NonNull
        public n0 a() {
            return this.f1133a.a();
        }

        public a(@NonNull n0 n0Var) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                this.f1133a = new c(n0Var);
            } else if (i >= 20) {
                this.f1133a = new b(n0Var);
            } else {
                this.f1133a = new d(n0Var);
            }
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(api = 29)
    /* loaded from: classes.dex */
    private static class c extends d {

        /* renamed from: b  reason: collision with root package name */
        final WindowInsets.Builder f1137b;

        c() {
            this.f1137b = new WindowInsets.Builder();
        }

        @Override // androidx.core.view.n0.d
        void a(@NonNull androidx.core.graphics.e eVar) {
            this.f1137b.setMandatorySystemGestureInsets(eVar.a());
        }

        @Override // androidx.core.view.n0.d
        void b(@NonNull androidx.core.graphics.e eVar) {
            this.f1137b.setStableInsets(eVar.a());
        }

        @Override // androidx.core.view.n0.d
        void c(@NonNull androidx.core.graphics.e eVar) {
            this.f1137b.setSystemGestureInsets(eVar.a());
        }

        @Override // androidx.core.view.n0.d
        void d(@NonNull androidx.core.graphics.e eVar) {
            this.f1137b.setSystemWindowInsets(eVar.a());
        }

        @Override // androidx.core.view.n0.d
        void e(@NonNull androidx.core.graphics.e eVar) {
            this.f1137b.setTappableElementInsets(eVar.a());
        }

        @Override // androidx.core.view.n0.d
        void a(@Nullable androidx.core.view.d dVar) {
            this.f1137b.setDisplayCutout(dVar != null ? dVar.f() : null);
        }

        c(@NonNull n0 n0Var) {
            WindowInsets.Builder builder;
            WindowInsets w = n0Var.w();
            if (w != null) {
                builder = new WindowInsets.Builder(w);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f1137b = builder;
        }

        @Override // androidx.core.view.n0.d
        @NonNull
        n0 a() {
            return n0.a(this.f1137b.build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final n0 f1138a;

        d() {
            this(new n0((n0) null));
        }

        @NonNull
        n0 a() {
            return this.f1138a;
        }

        void a(@NonNull androidx.core.graphics.e eVar) {
        }

        void a(@Nullable androidx.core.view.d dVar) {
        }

        void b(@NonNull androidx.core.graphics.e eVar) {
        }

        void c(@NonNull androidx.core.graphics.e eVar) {
        }

        void d(@NonNull androidx.core.graphics.e eVar) {
        }

        void e(@NonNull androidx.core.graphics.e eVar) {
        }

        d(@NonNull n0 n0Var) {
            this.f1138a = n0Var;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(28)
    /* loaded from: classes.dex */
    private static class g extends f {
        g(@NonNull n0 n0Var, @NonNull WindowInsets windowInsets) {
            super(n0Var, windowInsets);
        }

        @Override // androidx.core.view.n0.i
        @NonNull
        n0 a() {
            return n0.a(this.f1139b.consumeDisplayCutout());
        }

        @Override // androidx.core.view.n0.i
        @Nullable
        androidx.core.view.d d() {
            return androidx.core.view.d.a(this.f1139b.getDisplayCutout());
        }

        @Override // androidx.core.view.n0.i
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            return Objects.equals(this.f1139b, ((g) obj).f1139b);
        }

        @Override // androidx.core.view.n0.i
        public int hashCode() {
            return this.f1139b.hashCode();
        }

        g(@NonNull n0 n0Var, @NonNull g gVar) {
            super(n0Var, gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        final n0 f1142a;

        i(@NonNull n0 n0Var) {
            this.f1142a = n0Var;
        }

        @NonNull
        n0 a() {
            return this.f1142a;
        }

        @NonNull
        n0 b() {
            return this.f1142a;
        }

        @NonNull
        n0 c() {
            return this.f1142a;
        }

        @Nullable
        androidx.core.view.d d() {
            return null;
        }

        @NonNull
        androidx.core.graphics.e e() {
            return h();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return k() == iVar.k() && j() == iVar.j() && androidx.core.i.e.a(h(), iVar.h()) && androidx.core.i.e.a(f(), iVar.f()) && androidx.core.i.e.a(d(), iVar.d());
        }

        @NonNull
        androidx.core.graphics.e f() {
            return androidx.core.graphics.e.e;
        }

        @NonNull
        androidx.core.graphics.e g() {
            return h();
        }

        @NonNull
        androidx.core.graphics.e h() {
            return androidx.core.graphics.e.e;
        }

        public int hashCode() {
            return androidx.core.i.e.a(Boolean.valueOf(k()), Boolean.valueOf(j()), h(), f(), d());
        }

        @NonNull
        androidx.core.graphics.e i() {
            return h();
        }

        boolean j() {
            return false;
        }

        boolean k() {
            return false;
        }

        @NonNull
        n0 a(int i, int i2, int i3, int i4) {
            return n0.f1131c;
        }
    }

    @RequiresApi(20)
    private n0(@NonNull WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            this.f1132a = new h(this, windowInsets);
        } else if (i2 >= 28) {
            this.f1132a = new g(this, windowInsets);
        } else if (i2 >= 21) {
            this.f1132a = new f(this, windowInsets);
        } else if (i2 >= 20) {
            this.f1132a = new e(this, windowInsets);
        } else {
            this.f1132a = new i(this);
        }
    }

    @NonNull
    @RequiresApi(20)
    public static n0 a(@NonNull WindowInsets windowInsets) {
        return new n0((WindowInsets) androidx.core.i.i.a(windowInsets));
    }

    @NonNull
    @Deprecated
    public n0 b(int i2, int i3, int i4, int i5) {
        return new a(this).d(androidx.core.graphics.e.a(i2, i3, i4, i5)).a();
    }

    @NonNull
    public n0 c() {
        return this.f1132a.c();
    }

    @Nullable
    public androidx.core.view.d d() {
        return this.f1132a.d();
    }

    @NonNull
    public androidx.core.graphics.e e() {
        return this.f1132a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        return androidx.core.i.e.a(this.f1132a, ((n0) obj).f1132a);
    }

    public int f() {
        return j().f905d;
    }

    public int g() {
        return j().f902a;
    }

    public int h() {
        return j().f904c;
    }

    public int hashCode() {
        i iVar = this.f1132a;
        if (iVar == null) {
            return 0;
        }
        return iVar.hashCode();
    }

    public int i() {
        return j().f903b;
    }

    @NonNull
    public androidx.core.graphics.e j() {
        return this.f1132a.f();
    }

    @NonNull
    public androidx.core.graphics.e k() {
        return this.f1132a.g();
    }

    public int l() {
        return p().f905d;
    }

    public int m() {
        return p().f902a;
    }

    public int n() {
        return p().f904c;
    }

    public int o() {
        return p().f903b;
    }

    @NonNull
    public androidx.core.graphics.e p() {
        return this.f1132a.h();
    }

    @NonNull
    public androidx.core.graphics.e q() {
        return this.f1132a.i();
    }

    public boolean r() {
        return t() || s() || d() != null || !k().equals(androidx.core.graphics.e.e) || !e().equals(androidx.core.graphics.e.e) || !q().equals(androidx.core.graphics.e.e);
    }

    public boolean s() {
        return !j().equals(androidx.core.graphics.e.e);
    }

    public boolean t() {
        return !p().equals(androidx.core.graphics.e.e);
    }

    public boolean u() {
        return this.f1132a.j();
    }

    public boolean v() {
        return this.f1132a.k();
    }

    @Nullable
    @RequiresApi(20)
    public WindowInsets w() {
        i iVar = this.f1132a;
        if (iVar instanceof e) {
            return ((e) iVar).f1139b;
        }
        return null;
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(api = 20)
    /* loaded from: classes.dex */
    private static class b extends d {

        /* renamed from: c  reason: collision with root package name */
        private static Field f1134c;

        /* renamed from: d  reason: collision with root package name */
        private static boolean f1135d;
        private static Constructor<WindowInsets> e;
        private static boolean f;

        /* renamed from: b  reason: collision with root package name */
        private WindowInsets f1136b;

        b() {
            this.f1136b = b();
        }

        @Nullable
        private static WindowInsets b() {
            if (!f1135d) {
                try {
                    f1134c = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i(n0.f1130b, "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f1135d = true;
            }
            Field field = f1134c;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i(n0.f1130b, "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!f) {
                try {
                    e = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i(n0.f1130b, "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                f = true;
            }
            Constructor<WindowInsets> constructor = e;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e5) {
                    Log.i(n0.f1130b, "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            return null;
        }

        @Override // androidx.core.view.n0.d
        @NonNull
        n0 a() {
            return n0.a(this.f1136b);
        }

        @Override // androidx.core.view.n0.d
        void d(@NonNull androidx.core.graphics.e eVar) {
            WindowInsets windowInsets = this.f1136b;
            if (windowInsets != null) {
                this.f1136b = windowInsets.replaceSystemWindowInsets(eVar.f902a, eVar.f903b, eVar.f904c, eVar.f905d);
            }
        }

        b(@NonNull n0 n0Var) {
            this.f1136b = n0Var.w();
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(21)
    /* loaded from: classes.dex */
    private static class f extends e {

        /* renamed from: d  reason: collision with root package name */
        private androidx.core.graphics.e f1141d = null;

        f(@NonNull n0 n0Var, @NonNull WindowInsets windowInsets) {
            super(n0Var, windowInsets);
        }

        @Override // androidx.core.view.n0.i
        @NonNull
        n0 b() {
            return n0.a(this.f1139b.consumeStableInsets());
        }

        @Override // androidx.core.view.n0.i
        @NonNull
        n0 c() {
            return n0.a(this.f1139b.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.n0.i
        @NonNull
        final androidx.core.graphics.e f() {
            if (this.f1141d == null) {
                this.f1141d = androidx.core.graphics.e.a(this.f1139b.getStableInsetLeft(), this.f1139b.getStableInsetTop(), this.f1139b.getStableInsetRight(), this.f1139b.getStableInsetBottom());
            }
            return this.f1141d;
        }

        @Override // androidx.core.view.n0.i
        boolean j() {
            return this.f1139b.isConsumed();
        }

        f(@NonNull n0 n0Var, @NonNull f fVar) {
            super(n0Var, fVar);
        }
    }

    @NonNull
    @Deprecated
    public n0 a(@NonNull Rect rect) {
        return new a(this).d(androidx.core.graphics.e.a(rect)).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(20)
    /* loaded from: classes.dex */
    public static class e extends i {
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final WindowInsets f1139b;

        /* renamed from: c  reason: collision with root package name */
        private androidx.core.graphics.e f1140c;

        e(@NonNull n0 n0Var, @NonNull WindowInsets windowInsets) {
            super(n0Var);
            this.f1140c = null;
            this.f1139b = windowInsets;
        }

        @Override // androidx.core.view.n0.i
        @NonNull
        n0 a(int i, int i2, int i3, int i4) {
            a aVar = new a(n0.a(this.f1139b));
            aVar.d(n0.a(h(), i, i2, i3, i4));
            aVar.b(n0.a(f(), i, i2, i3, i4));
            return aVar.a();
        }

        @Override // androidx.core.view.n0.i
        @NonNull
        final androidx.core.graphics.e h() {
            if (this.f1140c == null) {
                this.f1140c = androidx.core.graphics.e.a(this.f1139b.getSystemWindowInsetLeft(), this.f1139b.getSystemWindowInsetTop(), this.f1139b.getSystemWindowInsetRight(), this.f1139b.getSystemWindowInsetBottom());
            }
            return this.f1140c;
        }

        @Override // androidx.core.view.n0.i
        boolean k() {
            return this.f1139b.isRound();
        }

        e(@NonNull n0 n0Var, @NonNull e eVar) {
            this(n0Var, new WindowInsets(eVar.f1139b));
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(29)
    /* loaded from: classes.dex */
    private static class h extends g {
        private androidx.core.graphics.e e = null;
        private androidx.core.graphics.e f = null;
        private androidx.core.graphics.e g = null;

        h(@NonNull n0 n0Var, @NonNull WindowInsets windowInsets) {
            super(n0Var, windowInsets);
        }

        @Override // androidx.core.view.n0.e, androidx.core.view.n0.i
        @NonNull
        n0 a(int i, int i2, int i3, int i4) {
            return n0.a(this.f1139b.inset(i, i2, i3, i4));
        }

        @Override // androidx.core.view.n0.i
        @NonNull
        androidx.core.graphics.e e() {
            if (this.f == null) {
                this.f = androidx.core.graphics.e.a(this.f1139b.getMandatorySystemGestureInsets());
            }
            return this.f;
        }

        @Override // androidx.core.view.n0.i
        @NonNull
        androidx.core.graphics.e g() {
            if (this.e == null) {
                this.e = androidx.core.graphics.e.a(this.f1139b.getSystemGestureInsets());
            }
            return this.e;
        }

        @Override // androidx.core.view.n0.i
        @NonNull
        androidx.core.graphics.e i() {
            if (this.g == null) {
                this.g = androidx.core.graphics.e.a(this.f1139b.getTappableElementInsets());
            }
            return this.g;
        }

        h(@NonNull n0 n0Var, @NonNull h hVar) {
            super(n0Var, hVar);
        }
    }

    @NonNull
    public n0 b() {
        return this.f1132a.b();
    }

    @NonNull
    public n0 a() {
        return this.f1132a.a();
    }

    @NonNull
    public n0 a(@NonNull androidx.core.graphics.e eVar) {
        return a(eVar.f902a, eVar.f903b, eVar.f904c, eVar.f905d);
    }

    @NonNull
    public n0 a(@IntRange(from = 0) int i2, @IntRange(from = 0) int i3, @IntRange(from = 0) int i4, @IntRange(from = 0) int i5) {
        return this.f1132a.a(i2, i3, i4, i5);
    }

    public n0(@Nullable n0 n0Var) {
        if (n0Var != null) {
            i iVar = n0Var.f1132a;
            if (Build.VERSION.SDK_INT >= 29 && (iVar instanceof h)) {
                this.f1132a = new h(this, (h) iVar);
            } else if (Build.VERSION.SDK_INT >= 28 && (iVar instanceof g)) {
                this.f1132a = new g(this, (g) iVar);
            } else if (Build.VERSION.SDK_INT >= 21 && (iVar instanceof f)) {
                this.f1132a = new f(this, (f) iVar);
            } else if (Build.VERSION.SDK_INT < 20 || !(iVar instanceof e)) {
                this.f1132a = new i(this);
            } else {
                this.f1132a = new e(this, (e) iVar);
            }
        } else {
            this.f1132a = new i(this);
        }
    }

    static androidx.core.graphics.e a(androidx.core.graphics.e eVar, int i2, int i3, int i4, int i5) {
        int max = Math.max(0, eVar.f902a - i2);
        int max2 = Math.max(0, eVar.f903b - i3);
        int max3 = Math.max(0, eVar.f904c - i4);
        int max4 = Math.max(0, eVar.f905d - i5);
        return (max == i2 && max2 == i3 && max3 == i4 && max4 == i5) ? eVar : androidx.core.graphics.e.a(max, max2, max3, max4);
    }
}

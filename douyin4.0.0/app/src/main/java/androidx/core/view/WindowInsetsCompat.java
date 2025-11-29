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
import androidx.core.graphics.Insets;
import androidx.core.p032h.ObjectsCompat;
import androidx.core.p032h.Preconditions;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Objects;

/* renamed from: androidx.core.view.an */
/* loaded from: classes.dex */
public class WindowInsetsCompat {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a */
    public static final WindowInsetsCompat f5398a = new C0615a().m38513a().m38520q().m38522o().m38528i();

    /* renamed from: b */
    private static final String f5399b = "WindowInsetsCompat";

    /* renamed from: c */
    private final C0619e f5400c;

    @RequiresApi(20)
    private WindowInsetsCompat(@NonNull WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f5400c = new C0623i(this, windowInsets);
        } else if (Build.VERSION.SDK_INT >= 28) {
            this.f5400c = new C0622h(this, windowInsets);
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f5400c = new C0621g(this, windowInsets);
        } else if (Build.VERSION.SDK_INT >= 20) {
            this.f5400c = new C0620f(this, windowInsets);
        } else {
            this.f5400c = new C0619e(this);
        }
    }

    public WindowInsetsCompat(@Nullable WindowInsetsCompat anVar) {
        if (anVar != null) {
            C0619e eVar = anVar.f5400c;
            if (Build.VERSION.SDK_INT >= 29 && (eVar instanceof C0623i)) {
                this.f5400c = new C0623i(this, (C0623i) eVar);
            } else if (Build.VERSION.SDK_INT >= 28 && (eVar instanceof C0622h)) {
                this.f5400c = new C0622h(this, (C0622h) eVar);
            } else if (Build.VERSION.SDK_INT >= 21 && (eVar instanceof C0621g)) {
                this.f5400c = new C0621g(this, (C0621g) eVar);
            } else if (Build.VERSION.SDK_INT < 20 || !(eVar instanceof C0620f)) {
                this.f5400c = new C0619e(this);
            } else {
                this.f5400c = new C0620f(this, (C0620f) eVar);
            }
        } else {
            this.f5400c = new C0619e(this);
        }
    }

    @NonNull
    @RequiresApi(20)
    /* renamed from: a */
    public static WindowInsetsCompat m38539a(@NonNull WindowInsets windowInsets) {
        return new WindowInsetsCompat((WindowInsets) Preconditions.m39339a(windowInsets));
    }

    /* renamed from: a */
    public int m38542a() {
        return m38519r().f4807b;
    }

    /* renamed from: b */
    public int m38536b() {
        return m38519r().f4808c;
    }

    /* renamed from: c */
    public int m38534c() {
        return m38519r().f4809d;
    }

    /* renamed from: d */
    public int m38533d() {
        return m38519r().f4810e;
    }

    /* renamed from: e */
    public boolean m38532e() {
        return !m38519r().equals(Insets.f4806a);
    }

    /* renamed from: f */
    public boolean m38531f() {
        return m38532e() || m38523n() || m38521p() != null || !m38515v().equals(Insets.f4806a) || !m38517t().equals(Insets.f4806a) || !m38516u().equals(Insets.f4806a);
    }

    /* renamed from: g */
    public boolean m38530g() {
        return this.f5400c.mo38496b();
    }

    /* renamed from: h */
    public boolean m38529h() {
        return this.f5400c.mo38498a();
    }

    @NonNull
    /* renamed from: i */
    public WindowInsetsCompat m38528i() {
        return this.f5400c.mo38495c();
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public WindowInsetsCompat m38541a(int i, int i2, int i3, int i4) {
        return new C0615a(this).m38512a(Insets.m39440a(i, i2, i3, i4)).m38513a();
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public WindowInsetsCompat m38540a(@NonNull Rect rect) {
        return new C0615a(this).m38512a(Insets.m39438a(rect)).m38513a();
    }

    /* renamed from: j */
    public int m38527j() {
        return m38518s().f4808c;
    }

    /* renamed from: k */
    public int m38526k() {
        return m38518s().f4807b;
    }

    /* renamed from: l */
    public int m38525l() {
        return m38518s().f4809d;
    }

    /* renamed from: m */
    public int m38524m() {
        return m38518s().f4810e;
    }

    /* renamed from: n */
    public boolean m38523n() {
        return !m38518s().equals(Insets.f4806a);
    }

    @NonNull
    /* renamed from: o */
    public WindowInsetsCompat m38522o() {
        return this.f5400c.mo38494d();
    }

    @Nullable
    /* renamed from: p */
    public DisplayCutoutCompat m38521p() {
        return this.f5400c.mo38492e();
    }

    @NonNull
    /* renamed from: q */
    public WindowInsetsCompat m38520q() {
        return this.f5400c.mo38491f();
    }

    @NonNull
    /* renamed from: r */
    public Insets m38519r() {
        return this.f5400c.mo38497g();
    }

    @NonNull
    /* renamed from: s */
    public Insets m38518s() {
        return this.f5400c.mo38493h();
    }

    @NonNull
    /* renamed from: t */
    public Insets m38517t() {
        return this.f5400c.mo38488j();
    }

    @NonNull
    /* renamed from: u */
    public Insets m38516u() {
        return this.f5400c.mo38487k();
    }

    @NonNull
    /* renamed from: v */
    public Insets m38515v() {
        return this.f5400c.mo38489i();
    }

    @NonNull
    /* renamed from: a */
    public WindowInsetsCompat m38538a(@NonNull Insets eVar) {
        return m38535b(eVar.f4807b, eVar.f4808c, eVar.f4809d, eVar.f4810e);
    }

    @NonNull
    /* renamed from: b */
    public WindowInsetsCompat m38535b(@IntRange(from = 0) int i, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3, @IntRange(from = 0) int i4) {
        return this.f5400c.mo38490a(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowInsetsCompat)) {
            return false;
        }
        return ObjectsCompat.m39346a(this.f5400c, ((WindowInsetsCompat) obj).f5400c);
    }

    public int hashCode() {
        C0619e eVar = this.f5400c;
        if (eVar == null) {
            return 0;
        }
        return eVar.hashCode();
    }

    @Nullable
    @RequiresApi(20)
    /* renamed from: w */
    public WindowInsets m38514w() {
        C0619e eVar = this.f5400c;
        if (eVar instanceof C0620f) {
            return ((C0620f) eVar).f5410b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: androidx.core.view.an$e */
    /* loaded from: classes.dex */
    public static class C0619e {

        /* renamed from: a */
        final WindowInsetsCompat f5409a;

        /* renamed from: a */
        boolean mo38498a() {
            return false;
        }

        /* renamed from: b */
        boolean mo38496b() {
            return false;
        }

        @Nullable
        /* renamed from: e */
        DisplayCutoutCompat mo38492e() {
            return null;
        }

        C0619e(@NonNull WindowInsetsCompat anVar) {
            this.f5409a = anVar;
        }

        @NonNull
        /* renamed from: c */
        WindowInsetsCompat mo38495c() {
            return this.f5409a;
        }

        @NonNull
        /* renamed from: d */
        WindowInsetsCompat mo38494d() {
            return this.f5409a;
        }

        @NonNull
        /* renamed from: f */
        WindowInsetsCompat mo38491f() {
            return this.f5409a;
        }

        @NonNull
        /* renamed from: g */
        Insets mo38497g() {
            return Insets.f4806a;
        }

        @NonNull
        /* renamed from: h */
        Insets mo38493h() {
            return Insets.f4806a;
        }

        @NonNull
        /* renamed from: i */
        Insets mo38489i() {
            return mo38497g();
        }

        @NonNull
        /* renamed from: j */
        Insets mo38488j() {
            return mo38497g();
        }

        @NonNull
        /* renamed from: k */
        Insets mo38487k() {
            return mo38497g();
        }

        @NonNull
        /* renamed from: a */
        WindowInsetsCompat mo38490a(int i, int i2, int i3, int i4) {
            return WindowInsetsCompat.f5398a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0619e)) {
                return false;
            }
            C0619e eVar = (C0619e) obj;
            return mo38498a() == eVar.mo38498a() && mo38496b() == eVar.mo38496b() && ObjectsCompat.m39346a(mo38497g(), eVar.mo38497g()) && ObjectsCompat.m39346a(mo38493h(), eVar.mo38493h()) && ObjectsCompat.m39346a(mo38492e(), eVar.mo38492e());
        }

        public int hashCode() {
            return ObjectsCompat.m39345a(Boolean.valueOf(mo38498a()), Boolean.valueOf(mo38496b()), mo38497g(), mo38493h(), mo38492e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(20)
    /* renamed from: androidx.core.view.an$f */
    /* loaded from: classes.dex */
    public static class C0620f extends C0619e {
        @NonNull

        /* renamed from: b */
        final WindowInsets f5410b;

        /* renamed from: c */
        private Insets f5411c;

        C0620f(@NonNull WindowInsetsCompat anVar, @NonNull WindowInsets windowInsets) {
            super(anVar);
            this.f5411c = null;
            this.f5410b = windowInsets;
        }

        C0620f(@NonNull WindowInsetsCompat anVar, @NonNull C0620f fVar) {
            this(anVar, new WindowInsets(fVar.f5410b));
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        /* renamed from: a */
        boolean mo38498a() {
            return this.f5410b.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: g */
        final Insets mo38497g() {
            if (this.f5411c == null) {
                this.f5411c = Insets.m39440a(this.f5410b.getSystemWindowInsetLeft(), this.f5410b.getSystemWindowInsetTop(), this.f5410b.getSystemWindowInsetRight(), this.f5410b.getSystemWindowInsetBottom());
            }
            return this.f5411c;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: a */
        WindowInsetsCompat mo38490a(int i, int i2, int i3, int i4) {
            C0615a aVar = new C0615a(WindowInsetsCompat.m38539a(this.f5410b));
            aVar.m38512a(WindowInsetsCompat.m38537a(mo38497g(), i, i2, i3, i4));
            aVar.m38507e(WindowInsetsCompat.m38537a(mo38493h(), i, i2, i3, i4));
            return aVar.m38513a();
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(21)
    /* renamed from: androidx.core.view.an$g */
    /* loaded from: classes.dex */
    private static class C0621g extends C0620f {

        /* renamed from: c */
        private Insets f5412c = null;

        C0621g(@NonNull WindowInsetsCompat anVar, @NonNull WindowInsets windowInsets) {
            super(anVar, windowInsets);
        }

        C0621g(@NonNull WindowInsetsCompat anVar, @NonNull C0621g gVar) {
            super(anVar, gVar);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        /* renamed from: b */
        boolean mo38496b() {
            return this.f5410b.isConsumed();
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: d */
        WindowInsetsCompat mo38494d() {
            return WindowInsetsCompat.m38539a(this.f5410b.consumeStableInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: c */
        WindowInsetsCompat mo38495c() {
            return WindowInsetsCompat.m38539a(this.f5410b.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: h */
        final Insets mo38493h() {
            if (this.f5412c == null) {
                this.f5412c = Insets.m39440a(this.f5410b.getStableInsetLeft(), this.f5410b.getStableInsetTop(), this.f5410b.getStableInsetRight(), this.f5410b.getStableInsetBottom());
            }
            return this.f5412c;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(28)
    /* renamed from: androidx.core.view.an$h */
    /* loaded from: classes.dex */
    private static class C0622h extends C0621g {
        C0622h(@NonNull WindowInsetsCompat anVar, @NonNull WindowInsets windowInsets) {
            super(anVar, windowInsets);
        }

        C0622h(@NonNull WindowInsetsCompat anVar, @NonNull C0622h hVar) {
            super(anVar, hVar);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @Nullable
        /* renamed from: e */
        DisplayCutoutCompat mo38492e() {
            return DisplayCutoutCompat.m38433a(this.f5410b.getDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: f */
        WindowInsetsCompat mo38491f() {
            return WindowInsetsCompat.m38539a(this.f5410b.consumeDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0622h)) {
                return false;
            }
            return Objects.equals(this.f5410b, ((C0622h) obj).f5410b);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        public int hashCode() {
            return this.f5410b.hashCode();
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(29)
    /* renamed from: androidx.core.view.an$i */
    /* loaded from: classes.dex */
    private static class C0623i extends C0622h {

        /* renamed from: c */
        private Insets f5413c = null;

        /* renamed from: d */
        private Insets f5414d = null;

        /* renamed from: e */
        private Insets f5415e = null;

        C0623i(@NonNull WindowInsetsCompat anVar, @NonNull WindowInsets windowInsets) {
            super(anVar, windowInsets);
        }

        C0623i(@NonNull WindowInsetsCompat anVar, @NonNull C0623i iVar) {
            super(anVar, iVar);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: i */
        Insets mo38489i() {
            if (this.f5413c == null) {
                this.f5413c = Insets.m39437b(this.f5410b.getSystemGestureInsets());
            }
            return this.f5413c;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: j */
        Insets mo38488j() {
            if (this.f5414d == null) {
                this.f5414d = Insets.m39437b(this.f5410b.getMandatorySystemGestureInsets());
            }
            return this.f5414d;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: k */
        Insets mo38487k() {
            if (this.f5415e == null) {
                this.f5415e = Insets.m39437b(this.f5410b.getTappableElementInsets());
            }
            return this.f5415e;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0620f, androidx.core.view.WindowInsetsCompat.C0619e
        @NonNull
        /* renamed from: a */
        WindowInsetsCompat mo38490a(int i, int i2, int i3, int i4) {
            return WindowInsetsCompat.m38539a(this.f5410b.inset(i, i2, i3, i4));
        }
    }

    /* renamed from: a */
    static Insets m38537a(Insets eVar, int i, int i2, int i3, int i4) {
        int max = Math.max(0, eVar.f4807b - i);
        int max2 = Math.max(0, eVar.f4808c - i2);
        int max3 = Math.max(0, eVar.f4809d - i3);
        int max4 = Math.max(0, eVar.f4810e - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? eVar : Insets.m39440a(max, max2, max3, max4);
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: androidx.core.view.an$a */
    /* loaded from: classes.dex */
    public static final class C0615a {

        /* renamed from: a */
        private final C0616b f5401a;

        public C0615a() {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5401a = new C0618d();
            } else if (Build.VERSION.SDK_INT >= 20) {
                this.f5401a = new C0617c();
            } else {
                this.f5401a = new C0616b();
            }
        }

        public C0615a(@NonNull WindowInsetsCompat anVar) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5401a = new C0618d(anVar);
            } else if (Build.VERSION.SDK_INT >= 20) {
                this.f5401a = new C0617c(anVar);
            } else {
                this.f5401a = new C0616b(anVar);
            }
        }

        @NonNull
        /* renamed from: a */
        public C0615a m38512a(@NonNull Insets eVar) {
            this.f5401a.mo38504a(eVar);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0615a m38510b(@NonNull Insets eVar) {
            this.f5401a.mo38502b(eVar);
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C0615a m38509c(@NonNull Insets eVar) {
            this.f5401a.mo38501c(eVar);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C0615a m38508d(@NonNull Insets eVar) {
            this.f5401a.mo38500d(eVar);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public C0615a m38507e(@NonNull Insets eVar) {
            this.f5401a.mo38499e(eVar);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0615a m38511a(@Nullable DisplayCutoutCompat dVar) {
            this.f5401a.mo38503a(dVar);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat m38513a() {
            return this.f5401a.mo38505a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: androidx.core.view.an$b */
    /* loaded from: classes.dex */
    public static class C0616b {

        /* renamed from: a */
        private final WindowInsetsCompat f5402a;

        /* renamed from: a */
        void mo38504a(@NonNull Insets eVar) {
        }

        /* renamed from: a */
        void mo38503a(@Nullable DisplayCutoutCompat dVar) {
        }

        /* renamed from: b */
        void mo38502b(@NonNull Insets eVar) {
        }

        /* renamed from: c */
        void mo38501c(@NonNull Insets eVar) {
        }

        /* renamed from: d */
        void mo38500d(@NonNull Insets eVar) {
        }

        /* renamed from: e */
        void mo38499e(@NonNull Insets eVar) {
        }

        C0616b() {
            this(new WindowInsetsCompat((WindowInsetsCompat) null));
        }

        C0616b(@NonNull WindowInsetsCompat anVar) {
            this.f5402a = anVar;
        }

        @NonNull
        /* renamed from: a */
        WindowInsetsCompat mo38505a() {
            return this.f5402a;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(api = 20)
    /* renamed from: androidx.core.view.an$c */
    /* loaded from: classes.dex */
    private static class C0617c extends C0616b {

        /* renamed from: a */
        private static Field f5403a;

        /* renamed from: b */
        private static boolean f5404b;

        /* renamed from: c */
        private static Constructor<WindowInsets> f5405c;

        /* renamed from: d */
        private static boolean f5406d;

        /* renamed from: e */
        private WindowInsets f5407e;

        C0617c() {
            this.f5407e = m38506b();
        }

        C0617c(@NonNull WindowInsetsCompat anVar) {
            this.f5407e = anVar.m38514w();
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0616b
        /* renamed from: a */
        void mo38504a(@NonNull Insets eVar) {
            WindowInsets windowInsets = this.f5407e;
            if (windowInsets != null) {
                this.f5407e = windowInsets.replaceSystemWindowInsets(eVar.f4807b, eVar.f4808c, eVar.f4809d, eVar.f4810e);
            }
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0616b
        @NonNull
        /* renamed from: a */
        WindowInsetsCompat mo38505a() {
            return WindowInsetsCompat.m38539a(this.f5407e);
        }

        @Nullable
        /* renamed from: b */
        private static WindowInsets m38506b() {
            if (!f5404b) {
                try {
                    f5403a = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e) {
                    Log.i(WindowInsetsCompat.f5399b, "Could not retrieve WindowInsets.CONSUMED field", e);
                }
                f5404b = true;
            }
            Field field = f5403a;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e2) {
                    Log.i(WindowInsetsCompat.f5399b, "Could not get value from WindowInsets.CONSUMED field", e2);
                }
            }
            if (!f5406d) {
                try {
                    f5405c = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e3) {
                    Log.i(WindowInsetsCompat.f5399b, "Could not retrieve WindowInsets(Rect) constructor", e3);
                }
                f5406d = true;
            }
            Constructor<WindowInsets> constructor = f5405c;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e4) {
                    Log.i(WindowInsetsCompat.f5399b, "Could not invoke WindowInsets(Rect) constructor", e4);
                }
            }
            return null;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    @RequiresApi(api = 29)
    /* renamed from: androidx.core.view.an$d */
    /* loaded from: classes.dex */
    private static class C0618d extends C0616b {

        /* renamed from: a */
        final WindowInsets.Builder f5408a;

        C0618d() {
            this.f5408a = new WindowInsets.Builder();
        }

        C0618d(@NonNull WindowInsetsCompat anVar) {
            WindowInsets.Builder builder;
            WindowInsets w = anVar.m38514w();
            if (w != null) {
                builder = new WindowInsets.Builder(w);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f5408a = builder;
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0616b
        /* renamed from: a */
        void mo38504a(@NonNull Insets eVar) {
            this.f5408a.setSystemWindowInsets(eVar.m39441a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0616b
        /* renamed from: b */
        void mo38502b(@NonNull Insets eVar) {
            this.f5408a.setSystemGestureInsets(eVar.m39441a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0616b
        /* renamed from: c */
        void mo38501c(@NonNull Insets eVar) {
            this.f5408a.setMandatorySystemGestureInsets(eVar.m39441a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0616b
        /* renamed from: d */
        void mo38500d(@NonNull Insets eVar) {
            this.f5408a.setTappableElementInsets(eVar.m39441a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0616b
        /* renamed from: e */
        void mo38499e(@NonNull Insets eVar) {
            this.f5408a.setStableInsets(eVar.m39441a());
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0616b
        /* renamed from: a */
        void mo38503a(@Nullable DisplayCutoutCompat dVar) {
            this.f5408a.setDisplayCutout(dVar != null ? dVar.m38428f() : null);
        }

        @Override // androidx.core.view.WindowInsetsCompat.C0616b
        @NonNull
        /* renamed from: a */
        WindowInsetsCompat mo38505a() {
            return WindowInsetsCompat.m38539a(this.f5408a.build());
        }
    }
}

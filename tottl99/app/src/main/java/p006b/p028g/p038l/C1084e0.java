package p006b.p028g.p038l;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Objects;
import p006b.p028g.p029d.C1000b;
import p006b.p028g.p037k.C1058c;
import p006b.p028g.p037k.C1063h;

/* renamed from: b.g.l.e0 */
/* loaded from: classes.dex */
public class C1084e0 {

    /* renamed from: a */
    public static final C1084e0 f5688a = new C1085a().mo5967a().mo5951a().mo5952b().mo5953c();

    /* renamed from: b */
    private final C1093i f5689b;

    /* renamed from: b.g.l.e0$a */
    /* loaded from: classes.dex */
    public static final class C1085a {

        /* renamed from: a */
        private final C1088d f5690a;

        public C1085a() {
            int i = Build.VERSION.SDK_INT;
            this.f5690a = i >= 29 ? new C1087c() : i >= 20 ? new C1086b() : new C1088d();
        }

        public C1085a(C1084e0 c1084e0) {
            int i = Build.VERSION.SDK_INT;
            this.f5690a = i >= 29 ? new C1087c(c1084e0) : i >= 20 ? new C1086b(c1084e0) : new C1088d(c1084e0);
        }

        /* renamed from: a */
        public C1084e0 mo5967a() {
            return this.f5690a.mo5970a();
        }

        /* renamed from: b */
        public C1085a mo5968b(C1000b c1000b) {
            this.f5690a.mo5972b(c1000b);
            return this;
        }

        /* renamed from: c */
        public C1085a mo5969c(C1000b c1000b) {
            this.f5690a.mo5971c(c1000b);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$b */
    /* loaded from: classes.dex */
    public static class C1086b extends C1088d {

        /* renamed from: b */
        private static Field f5691b = null;

        /* renamed from: c */
        private static boolean f5692c = false;

        /* renamed from: d */
        private static Constructor<WindowInsets> f5693d = null;

        /* renamed from: e */
        private static boolean f5694e = false;

        /* renamed from: f */
        private WindowInsets f5695f;

        C1086b() {
            this.f5695f = m6050d();
        }

        C1086b(C1084e0 c1084e0) {
            this.f5695f = c1084e0.mo5966o();
        }

        /* renamed from: d */
        private static WindowInsets m6050d() {
            if (!f5692c) {
                try {
                    f5691b = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
                }
                f5692c = true;
            }
            Field field = f5691b;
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
            if (!f5694e) {
                try {
                    f5693d = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
                }
                f5694e = true;
            }
            Constructor<WindowInsets> constructor = f5693d;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
                }
            }
            return null;
        }

        @Override // p006b.p028g.p038l.C1084e0.C1088d
        /* renamed from: a */
        C1084e0 mo5970a() {
            return C1084e0.m6032p(this.f5695f);
        }

        @Override // p006b.p028g.p038l.C1084e0.C1088d
        /* renamed from: c */
        void mo5971c(C1000b c1000b) {
            WindowInsets windowInsets = this.f5695f;
            if (windowInsets != null) {
                this.f5695f = windowInsets.replaceSystemWindowInsets(c1000b.f5501b, c1000b.f5502c, c1000b.f5503d, c1000b.f5504e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$c */
    /* loaded from: classes.dex */
    public static class C1087c extends C1088d {

        /* renamed from: b */
        final WindowInsets.Builder f5696b;

        C1087c() {
            this.f5696b = new WindowInsets.Builder();
        }

        C1087c(C1084e0 c1084e0) {
            WindowInsets mo5966o = c1084e0.mo5966o();
            this.f5696b = mo5966o != null ? new WindowInsets.Builder(mo5966o) : new WindowInsets.Builder();
        }

        @Override // p006b.p028g.p038l.C1084e0.C1088d
        /* renamed from: a */
        C1084e0 mo5970a() {
            return C1084e0.m6032p(this.f5696b.build());
        }

        @Override // p006b.p028g.p038l.C1084e0.C1088d
        /* renamed from: b */
        void mo5972b(C1000b c1000b) {
            this.f5696b.setStableInsets(c1000b.mo5811c());
        }

        @Override // p006b.p028g.p038l.C1084e0.C1088d
        /* renamed from: c */
        void mo5971c(C1000b c1000b) {
            this.f5696b.setSystemWindowInsets(c1000b.mo5811c());
        }
    }

    /* renamed from: b.g.l.e0$d */
    /* loaded from: classes.dex */
    public static class C1088d {

        /* renamed from: a */
        private final C1084e0 f5697a;

        C1088d() {
            this(new C1084e0((C1084e0) null));
        }

        C1088d(C1084e0 c1084e0) {
            this.f5697a = c1084e0;
        }

        /* renamed from: a */
        C1084e0 mo5970a() {
            return this.f5697a;
        }

        /* renamed from: b */
        void mo5972b(C1000b c1000b) {
        }

        /* renamed from: c */
        void mo5971c(C1000b c1000b) {
        }
    }

    /* renamed from: b.g.l.e0$e */
    /* loaded from: classes.dex */
    public static class C1089e extends C1093i {

        /* renamed from: b */
        final WindowInsets f5698b;

        /* renamed from: c */
        private C1000b f5699c;

        C1089e(C1084e0 c1084e0, WindowInsets windowInsets) {
            super(c1084e0);
            this.f5699c = null;
            this.f5698b = windowInsets;
        }

        C1089e(C1084e0 c1084e0, C1089e c1089e) {
            this(c1084e0, new WindowInsets(c1089e.f5698b));
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: g */
        final C1000b mo5973g() {
            if (this.f5699c == null) {
                this.f5699c = C1000b.m5764a(this.f5698b.getSystemWindowInsetLeft(), this.f5698b.getSystemWindowInsetTop(), this.f5698b.getSystemWindowInsetRight(), this.f5698b.getSystemWindowInsetBottom());
            }
            return this.f5699c;
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: h */
        C1084e0 mo5974h(int i, int i2, int i3, int i4) {
            C1085a c1085a = new C1085a(C1084e0.m6032p(this.f5698b));
            c1085a.mo5969c(C1084e0.m6031l(mo5973g(), i, i2, i3, i4));
            c1085a.mo5968b(C1084e0.m6031l(mo5978f(), i, i2, i3, i4));
            return c1085a.mo5967a();
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: j */
        boolean mo5975j() {
            return this.f5698b.isRound();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$f */
    /* loaded from: classes.dex */
    public static class C1090f extends C1089e {

        /* renamed from: d */
        private C1000b f5700d = null;

        C1090f(C1084e0 c1084e0, WindowInsets windowInsets) {
            super(c1084e0, windowInsets);
        }

        C1090f(C1084e0 c1084e0, C1090f c1090f) {
            super(c1084e0, c1090f);
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: b */
        C1084e0 mo5976b() {
            return C1084e0.m6032p(this.f5698b.consumeStableInsets());
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: c */
        C1084e0 mo5977c() {
            return C1084e0.m6032p(this.f5698b.consumeSystemWindowInsets());
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: f */
        final C1000b mo5978f() {
            if (this.f5700d == null) {
                this.f5700d = C1000b.m5764a(this.f5698b.getStableInsetLeft(), this.f5698b.getStableInsetTop(), this.f5698b.getStableInsetRight(), this.f5698b.getStableInsetBottom());
            }
            return this.f5700d;
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: i */
        boolean mo5979i() {
            return this.f5698b.isConsumed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$g */
    /* loaded from: classes.dex */
    public static class C1091g extends C1090f {
        C1091g(C1084e0 c1084e0, WindowInsets windowInsets) {
            super(c1084e0, windowInsets);
        }

        C1091g(C1084e0 c1084e0, C1091g c1091g) {
            super(c1084e0, c1091g);
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: a */
        C1084e0 mo5980a() {
            return C1084e0.m6032p(this.f5698b.consumeDisplayCutout());
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: d */
        C1075c mo5981d() {
            return C1075c.m6015a(this.f5698b.getDisplayCutout());
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C1091g) {
                return Objects.equals(this.f5698b, ((C1091g) obj).f5698b);
            }
            return false;
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        public int hashCode() {
            return this.f5698b.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$h */
    /* loaded from: classes.dex */
    public static class C1092h extends C1091g {

        /* renamed from: e */
        private C1000b f5701e = null;

        /* renamed from: f */
        private C1000b f5702f = null;

        /* renamed from: g */
        private C1000b f5703g = null;

        C1092h(C1084e0 c1084e0, WindowInsets windowInsets) {
            super(c1084e0, windowInsets);
        }

        C1092h(C1084e0 c1084e0, C1092h c1092h) {
            super(c1084e0, c1092h);
        }

        @Override // p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: e */
        C1000b mo5984e() {
            if (this.f5702f == null) {
                this.f5702f = C1000b.m5765b(this.f5698b.getMandatorySystemGestureInsets());
            }
            return this.f5702f;
        }

        @Override // p006b.p028g.p038l.C1084e0.C1089e, p006b.p028g.p038l.C1084e0.C1093i
        /* renamed from: h */
        C1084e0 mo5974h(int i, int i2, int i3, int i4) {
            return C1084e0.m6032p(this.f5698b.inset(i, i2, i3, i4));
        }
    }

    /* renamed from: b.g.l.e0$i */
    /* loaded from: classes.dex */
    public static class C1093i {

        /* renamed from: a */
        final C1084e0 f5704a;

        C1093i(C1084e0 c1084e0) {
            this.f5704a = c1084e0;
        }

        /* renamed from: a */
        C1084e0 mo5980a() {
            return this.f5704a;
        }

        /* renamed from: b */
        C1084e0 mo5976b() {
            return this.f5704a;
        }

        /* renamed from: c */
        C1084e0 mo5977c() {
            return this.f5704a;
        }

        /* renamed from: d */
        C1075c mo5981d() {
            return null;
        }

        /* renamed from: e */
        C1000b mo5984e() {
            return mo5973g();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1093i)) {
                return false;
            }
            C1093i c1093i = (C1093i) obj;
            return mo5975j() == c1093i.mo5975j() && mo5979i() == c1093i.mo5979i() && C1058c.m5954a(mo5973g(), c1093i.mo5973g()) && C1058c.m5954a(mo5978f(), c1093i.mo5978f()) && C1058c.m5954a(mo5981d(), c1093i.mo5981d());
        }

        /* renamed from: f */
        C1000b mo5978f() {
            return C1000b.f5500a;
        }

        /* renamed from: g */
        C1000b mo5973g() {
            return C1000b.f5500a;
        }

        /* renamed from: h */
        C1084e0 mo5974h(int i, int i2, int i3, int i4) {
            return C1084e0.f5688a;
        }

        public int hashCode() {
            return C1058c.m5955b(Boolean.valueOf(mo5975j()), Boolean.valueOf(mo5979i()), mo5973g(), mo5978f(), mo5981d());
        }

        /* renamed from: i */
        boolean mo5979i() {
            return false;
        }

        /* renamed from: j */
        boolean mo5975j() {
            return false;
        }
    }

    private C1084e0(WindowInsets windowInsets) {
        C1093i c1089e;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            c1089e = new C1092h(this, windowInsets);
        } else if (i >= 28) {
            c1089e = new C1091g(this, windowInsets);
        } else if (i >= 21) {
            c1089e = new C1090f(this, windowInsets);
        } else if (i < 20) {
            this.f5689b = new C1093i(this);
            return;
        } else {
            c1089e = new C1089e(this, windowInsets);
        }
        this.f5689b = c1089e;
    }

    public C1084e0(C1084e0 c1084e0) {
        C1093i c1093i;
        C1093i c1089e;
        if (c1084e0 != null) {
            C1093i c1093i2 = c1084e0.f5689b;
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && (c1093i2 instanceof C1092h)) {
                c1089e = new C1092h(this, (C1092h) c1093i2);
            } else if (i >= 28 && (c1093i2 instanceof C1091g)) {
                c1089e = new C1091g(this, (C1091g) c1093i2);
            } else if (i >= 21 && (c1093i2 instanceof C1090f)) {
                c1089e = new C1090f(this, (C1090f) c1093i2);
            } else if (i < 20 || !(c1093i2 instanceof C1089e)) {
                c1093i = new C1093i(this);
            } else {
                c1089e = new C1089e(this, (C1089e) c1093i2);
            }
            this.f5689b = c1089e;
            return;
        }
        c1093i = new C1093i(this);
        this.f5689b = c1093i;
    }

    /* renamed from: l */
    static C1000b m6031l(C1000b c1000b, int i, int i2, int i3, int i4) {
        int max = Math.max(0, c1000b.f5501b - i);
        int max2 = Math.max(0, c1000b.f5502c - i2);
        int max3 = Math.max(0, c1000b.f5503d - i3);
        int max4 = Math.max(0, c1000b.f5504e - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? c1000b : C1000b.m5764a(max, max2, max3, max4);
    }

    /* renamed from: p */
    public static C1084e0 m6032p(WindowInsets windowInsets) {
        return new C1084e0((WindowInsets) C1063h.m5965c(windowInsets));
    }

    /* renamed from: a */
    public C1084e0 mo5951a() {
        return this.f5689b.mo5980a();
    }

    /* renamed from: b */
    public C1084e0 mo5952b() {
        return this.f5689b.mo5976b();
    }

    /* renamed from: c */
    public C1084e0 mo5953c() {
        return this.f5689b.mo5977c();
    }

    /* renamed from: d */
    public C1000b mo5954d() {
        return this.f5689b.mo5984e();
    }

    /* renamed from: e */
    public int mo5955e() {
        return mo5961i().f5504e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1084e0) {
            return C1058c.m5954a(this.f5689b, ((C1084e0) obj).f5689b);
        }
        return false;
    }

    /* renamed from: f */
    public int mo5957f() {
        return mo5961i().f5501b;
    }

    /* renamed from: g */
    public int mo5958g() {
        return mo5961i().f5503d;
    }

    /* renamed from: h */
    public int mo5959h() {
        return mo5961i().f5502c;
    }

    public int hashCode() {
        C1093i c1093i = this.f5689b;
        if (c1093i == null) {
            return 0;
        }
        return c1093i.hashCode();
    }

    /* renamed from: i */
    public C1000b mo5961i() {
        return this.f5689b.mo5973g();
    }

    /* renamed from: j */
    public boolean mo5962j() {
        return !mo5961i().equals(C1000b.f5500a);
    }

    /* renamed from: k */
    public C1084e0 mo5963k(int i, int i2, int i3, int i4) {
        return this.f5689b.mo5974h(i, i2, i3, i4);
    }

    /* renamed from: m */
    public boolean mo5964m() {
        return this.f5689b.mo5979i();
    }

    @Deprecated
    /* renamed from: n */
    public C1084e0 mo5965n(int i, int i2, int i3, int i4) {
        return new C1085a(this).mo5969c(C1000b.m5764a(i, i2, i3, i4)).mo5967a();
    }

    /* renamed from: o */
    public WindowInsets mo5966o() {
        C1093i c1093i = this.f5689b;
        if (c1093i instanceof C1089e) {
            return ((C1089e) c1093i).f5698b;
        }
        return null;
    }
}

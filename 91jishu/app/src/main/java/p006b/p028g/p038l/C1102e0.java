package p006b.p028g.p038l;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Objects;
import p006b.p028g.p029d.C1018b;
import p006b.p028g.p037k.C1076c;
import p006b.p028g.p037k.C1081h;

/* renamed from: b.g.l.e0 */
/* loaded from: classes.dex */
public class C1102e0 {

    /* renamed from: a */
    public static final C1102e0 f5694a = new C1103a().m21780a().m21796a().m21795b().m21794c();

    /* renamed from: b */
    private final C1111i f5695b;

    /* renamed from: b.g.l.e0$a */
    /* loaded from: classes.dex */
    public static final class C1103a {

        /* renamed from: a */
        private final C1106d f5696a;

        public C1103a() {
            int i = Build.VERSION.SDK_INT;
            this.f5696a = i >= 29 ? new C1105c() : i >= 20 ? new C1104b() : new C1106d();
        }

        public C1103a(C1102e0 c1102e0) {
            int i = Build.VERSION.SDK_INT;
            this.f5696a = i >= 29 ? new C1105c(c1102e0) : i >= 20 ? new C1104b(c1102e0) : new C1106d(c1102e0);
        }

        /* renamed from: a */
        public C1102e0 m21780a() {
            return this.f5696a.mo21776a();
        }

        /* renamed from: b */
        public C1103a m21779b(C1018b c1018b) {
            this.f5696a.mo21775b(c1018b);
            return this;
        }

        /* renamed from: c */
        public C1103a m21778c(C1018b c1018b) {
            this.f5696a.mo21774c(c1018b);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$b */
    /* loaded from: classes.dex */
    public static class C1104b extends C1106d {

        /* renamed from: b */
        private static Field f5697b = null;

        /* renamed from: c */
        private static boolean f5698c = false;

        /* renamed from: d */
        private static Constructor<WindowInsets> f5699d = null;

        /* renamed from: e */
        private static boolean f5700e = false;

        /* renamed from: f */
        private WindowInsets f5701f;

        C1104b() {
            this.f5701f = m21777d();
        }

        C1104b(C1102e0 c1102e0) {
            this.f5701f = c1102e0.m21782o();
        }

        /* renamed from: d */
        private static WindowInsets m21777d() {
            if (!f5698c) {
                try {
                    f5697b = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
                }
                f5698c = true;
            }
            Field field = f5697b;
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
            if (!f5700e) {
                try {
                    f5699d = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
                }
                f5700e = true;
            }
            Constructor<WindowInsets> constructor = f5699d;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
                }
            }
            return null;
        }

        @Override // p006b.p028g.p038l.C1102e0.C1106d
        /* renamed from: a */
        C1102e0 mo21776a() {
            return C1102e0.m21781p(this.f5701f);
        }

        @Override // p006b.p028g.p038l.C1102e0.C1106d
        /* renamed from: c */
        void mo21774c(C1018b c1018b) {
            WindowInsets windowInsets = this.f5701f;
            if (windowInsets != null) {
                this.f5701f = windowInsets.replaceSystemWindowInsets(c1018b.f5507b, c1018b.f5508c, c1018b.f5509d, c1018b.f5510e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$c */
    /* loaded from: classes.dex */
    public static class C1105c extends C1106d {

        /* renamed from: b */
        final WindowInsets.Builder f5702b;

        C1105c() {
            this.f5702b = new WindowInsets.Builder();
        }

        C1105c(C1102e0 c1102e0) {
            WindowInsets m21782o = c1102e0.m21782o();
            this.f5702b = m21782o != null ? new WindowInsets.Builder(m21782o) : new WindowInsets.Builder();
        }

        @Override // p006b.p028g.p038l.C1102e0.C1106d
        /* renamed from: a */
        C1102e0 mo21776a() {
            return C1102e0.m21781p(this.f5702b.build());
        }

        @Override // p006b.p028g.p038l.C1102e0.C1106d
        /* renamed from: b */
        void mo21775b(C1018b c1018b) {
            this.f5702b.setStableInsets(c1018b.m22019c());
        }

        @Override // p006b.p028g.p038l.C1102e0.C1106d
        /* renamed from: c */
        void mo21774c(C1018b c1018b) {
            this.f5702b.setSystemWindowInsets(c1018b.m22019c());
        }
    }

    /* renamed from: b.g.l.e0$d */
    /* loaded from: classes.dex */
    public static class C1106d {

        /* renamed from: a */
        private final C1102e0 f5703a;

        C1106d() {
            this(new C1102e0((C1102e0) null));
        }

        C1106d(C1102e0 c1102e0) {
            this.f5703a = c1102e0;
        }

        /* renamed from: a */
        C1102e0 mo21776a() {
            return this.f5703a;
        }

        /* renamed from: b */
        void mo21775b(C1018b c1018b) {
        }

        /* renamed from: c */
        void mo21774c(C1018b c1018b) {
        }
    }

    /* renamed from: b.g.l.e0$e */
    /* loaded from: classes.dex */
    public static class C1107e extends C1111i {

        /* renamed from: b */
        final WindowInsets f5704b;

        /* renamed from: c */
        private C1018b f5705c;

        C1107e(C1102e0 c1102e0, WindowInsets windowInsets) {
            super(c1102e0);
            this.f5705c = null;
            this.f5704b = windowInsets;
        }

        C1107e(C1102e0 c1102e0, C1107e c1107e) {
            this(c1102e0, new WindowInsets(c1107e.f5704b));
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: g */
        final C1018b mo21767g() {
            if (this.f5705c == null) {
                this.f5705c = C1018b.m22021a(this.f5704b.getSystemWindowInsetLeft(), this.f5704b.getSystemWindowInsetTop(), this.f5704b.getSystemWindowInsetRight(), this.f5704b.getSystemWindowInsetBottom());
            }
            return this.f5705c;
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: h */
        C1102e0 mo21766h(int i, int i2, int i3, int i4) {
            C1103a c1103a = new C1103a(C1102e0.m21781p(this.f5704b));
            c1103a.m21778c(C1102e0.m21785l(mo21767g(), i, i2, i3, i4));
            c1103a.m21779b(C1102e0.m21785l(mo21768f(), i, i2, i3, i4));
            return c1103a.m21780a();
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: j */
        boolean mo21764j() {
            return this.f5704b.isRound();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$f */
    /* loaded from: classes.dex */
    public static class C1108f extends C1107e {

        /* renamed from: d */
        private C1018b f5706d = null;

        C1108f(C1102e0 c1102e0, WindowInsets windowInsets) {
            super(c1102e0, windowInsets);
        }

        C1108f(C1102e0 c1102e0, C1108f c1108f) {
            super(c1102e0, c1108f);
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: b */
        C1102e0 mo21772b() {
            return C1102e0.m21781p(this.f5704b.consumeStableInsets());
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: c */
        C1102e0 mo21771c() {
            return C1102e0.m21781p(this.f5704b.consumeSystemWindowInsets());
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: f */
        final C1018b mo21768f() {
            if (this.f5706d == null) {
                this.f5706d = C1018b.m22021a(this.f5704b.getStableInsetLeft(), this.f5704b.getStableInsetTop(), this.f5704b.getStableInsetRight(), this.f5704b.getStableInsetBottom());
            }
            return this.f5706d;
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: i */
        boolean mo21765i() {
            return this.f5704b.isConsumed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$g */
    /* loaded from: classes.dex */
    public static class C1109g extends C1108f {
        C1109g(C1102e0 c1102e0, WindowInsets windowInsets) {
            super(c1102e0, windowInsets);
        }

        C1109g(C1102e0 c1102e0, C1109g c1109g) {
            super(c1102e0, c1109g);
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: a */
        C1102e0 mo21773a() {
            return C1102e0.m21781p(this.f5704b.consumeDisplayCutout());
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: d */
        C1093c mo21770d() {
            return C1093c.m21810a(this.f5704b.getDisplayCutout());
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C1109g) {
                return Objects.equals(this.f5704b, ((C1109g) obj).f5704b);
            }
            return false;
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        public int hashCode() {
            return this.f5704b.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$h */
    /* loaded from: classes.dex */
    public static class C1110h extends C1109g {

        /* renamed from: e */
        private C1018b f5707e = null;

        /* renamed from: f */
        private C1018b f5708f = null;

        /* renamed from: g */
        private C1018b f5709g = null;

        C1110h(C1102e0 c1102e0, WindowInsets windowInsets) {
            super(c1102e0, windowInsets);
        }

        C1110h(C1102e0 c1102e0, C1110h c1110h) {
            super(c1102e0, c1110h);
        }

        @Override // p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: e */
        C1018b mo21769e() {
            if (this.f5708f == null) {
                this.f5708f = C1018b.m22020b(this.f5704b.getMandatorySystemGestureInsets());
            }
            return this.f5708f;
        }

        @Override // p006b.p028g.p038l.C1102e0.C1107e, p006b.p028g.p038l.C1102e0.C1111i
        /* renamed from: h */
        C1102e0 mo21766h(int i, int i2, int i3, int i4) {
            return C1102e0.m21781p(this.f5704b.inset(i, i2, i3, i4));
        }
    }

    /* renamed from: b.g.l.e0$i */
    /* loaded from: classes.dex */
    public static class C1111i {

        /* renamed from: a */
        final C1102e0 f5710a;

        C1111i(C1102e0 c1102e0) {
            this.f5710a = c1102e0;
        }

        /* renamed from: a */
        C1102e0 mo21773a() {
            return this.f5710a;
        }

        /* renamed from: b */
        C1102e0 mo21772b() {
            return this.f5710a;
        }

        /* renamed from: c */
        C1102e0 mo21771c() {
            return this.f5710a;
        }

        /* renamed from: d */
        C1093c mo21770d() {
            return null;
        }

        /* renamed from: e */
        C1018b mo21769e() {
            return mo21767g();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1111i)) {
                return false;
            }
            C1111i c1111i = (C1111i) obj;
            return mo21764j() == c1111i.mo21764j() && mo21765i() == c1111i.mo21765i() && C1076c.m21856a(mo21767g(), c1111i.mo21767g()) && C1076c.m21856a(mo21768f(), c1111i.mo21768f()) && C1076c.m21856a(mo21770d(), c1111i.mo21770d());
        }

        /* renamed from: f */
        C1018b mo21768f() {
            return C1018b.f5506a;
        }

        /* renamed from: g */
        C1018b mo21767g() {
            return C1018b.f5506a;
        }

        /* renamed from: h */
        C1102e0 mo21766h(int i, int i2, int i3, int i4) {
            return C1102e0.f5694a;
        }

        public int hashCode() {
            return C1076c.m21855b(Boolean.valueOf(mo21764j()), Boolean.valueOf(mo21765i()), mo21767g(), mo21768f(), mo21770d());
        }

        /* renamed from: i */
        boolean mo21765i() {
            return false;
        }

        /* renamed from: j */
        boolean mo21764j() {
            return false;
        }
    }

    private C1102e0(WindowInsets windowInsets) {
        C1111i c1107e;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            c1107e = new C1110h(this, windowInsets);
        } else if (i >= 28) {
            c1107e = new C1109g(this, windowInsets);
        } else if (i >= 21) {
            c1107e = new C1108f(this, windowInsets);
        } else if (i < 20) {
            this.f5695b = new C1111i(this);
            return;
        } else {
            c1107e = new C1107e(this, windowInsets);
        }
        this.f5695b = c1107e;
    }

    public C1102e0(C1102e0 c1102e0) {
        C1111i c1111i;
        C1111i c1107e;
        if (c1102e0 != null) {
            C1111i c1111i2 = c1102e0.f5695b;
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && (c1111i2 instanceof C1110h)) {
                c1107e = new C1110h(this, (C1110h) c1111i2);
            } else if (i >= 28 && (c1111i2 instanceof C1109g)) {
                c1107e = new C1109g(this, (C1109g) c1111i2);
            } else if (i >= 21 && (c1111i2 instanceof C1108f)) {
                c1107e = new C1108f(this, (C1108f) c1111i2);
            } else if (i < 20 || !(c1111i2 instanceof C1107e)) {
                c1111i = new C1111i(this);
            } else {
                c1107e = new C1107e(this, (C1107e) c1111i2);
            }
            this.f5695b = c1107e;
            return;
        }
        c1111i = new C1111i(this);
        this.f5695b = c1111i;
    }

    /* renamed from: l */
    static C1018b m21785l(C1018b c1018b, int i, int i2, int i3, int i4) {
        int max = Math.max(0, c1018b.f5507b - i);
        int max2 = Math.max(0, c1018b.f5508c - i2);
        int max3 = Math.max(0, c1018b.f5509d - i3);
        int max4 = Math.max(0, c1018b.f5510e - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? c1018b : C1018b.m22021a(max, max2, max3, max4);
    }

    /* renamed from: p */
    public static C1102e0 m21781p(WindowInsets windowInsets) {
        return new C1102e0((WindowInsets) C1081h.m21851c(windowInsets));
    }

    /* renamed from: a */
    public C1102e0 m21796a() {
        return this.f5695b.mo21773a();
    }

    /* renamed from: b */
    public C1102e0 m21795b() {
        return this.f5695b.mo21772b();
    }

    /* renamed from: c */
    public C1102e0 m21794c() {
        return this.f5695b.mo21771c();
    }

    /* renamed from: d */
    public C1018b m21793d() {
        return this.f5695b.mo21769e();
    }

    /* renamed from: e */
    public int m21792e() {
        return m21788i().f5510e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1102e0) {
            return C1076c.m21856a(this.f5695b, ((C1102e0) obj).f5695b);
        }
        return false;
    }

    /* renamed from: f */
    public int m21791f() {
        return m21788i().f5507b;
    }

    /* renamed from: g */
    public int m21790g() {
        return m21788i().f5509d;
    }

    /* renamed from: h */
    public int m21789h() {
        return m21788i().f5508c;
    }

    public int hashCode() {
        C1111i c1111i = this.f5695b;
        if (c1111i == null) {
            return 0;
        }
        return c1111i.hashCode();
    }

    /* renamed from: i */
    public C1018b m21788i() {
        return this.f5695b.mo21767g();
    }

    /* renamed from: j */
    public boolean m21787j() {
        return !m21788i().equals(C1018b.f5506a);
    }

    /* renamed from: k */
    public C1102e0 m21786k(int i, int i2, int i3, int i4) {
        return this.f5695b.mo21766h(i, i2, i3, i4);
    }

    /* renamed from: m */
    public boolean m21784m() {
        return this.f5695b.mo21765i();
    }

    @Deprecated
    /* renamed from: n */
    public C1102e0 m21783n(int i, int i2, int i3, int i4) {
        return new C1103a(this).m21778c(C1018b.m22021a(i, i2, i3, i4)).m21780a();
    }

    /* renamed from: o */
    public WindowInsets m21782o() {
        C1111i c1111i = this.f5695b;
        if (c1111i instanceof C1107e) {
            return ((C1107e) c1111i).f5704b;
        }
        return null;
    }
}

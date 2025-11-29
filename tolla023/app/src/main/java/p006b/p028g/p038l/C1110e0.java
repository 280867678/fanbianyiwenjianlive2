package p006b.p028g.p038l;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Objects;
import p006b.p028g.p029d.C1026b;
import p006b.p028g.p037k.C1084c;
import p006b.p028g.p037k.C1089h;

/* renamed from: b.g.l.e0 */
/* loaded from: classes.dex */
public class C1110e0 {

    /* renamed from: a */
    public static final C1110e0 f5679a = new C1111a().m22825a().m22841a().m22840b().m22839c();

    /* renamed from: b */
    private final C1119i f5680b;

    /* renamed from: b.g.l.e0$a */
    /* loaded from: classes.dex */
    public static final class C1111a {

        /* renamed from: a */
        private final C1114d f5681a;

        public C1111a() {
            int i = Build.VERSION.SDK_INT;
            this.f5681a = i >= 29 ? new C1113c() : i >= 20 ? new C1112b() : new C1114d();
        }

        public C1111a(C1110e0 c1110e0) {
            int i = Build.VERSION.SDK_INT;
            this.f5681a = i >= 29 ? new C1113c(c1110e0) : i >= 20 ? new C1112b(c1110e0) : new C1114d(c1110e0);
        }

        /* renamed from: a */
        public C1110e0 m22825a() {
            return this.f5681a.mo22821a();
        }

        /* renamed from: b */
        public C1111a m22824b(C1026b c1026b) {
            this.f5681a.mo22820b(c1026b);
            return this;
        }

        /* renamed from: c */
        public C1111a m22823c(C1026b c1026b) {
            this.f5681a.mo22819c(c1026b);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$b */
    /* loaded from: classes.dex */
    public static class C1112b extends C1114d {

        /* renamed from: b */
        private static Field f5682b = null;

        /* renamed from: c */
        private static boolean f5683c = false;

        /* renamed from: d */
        private static Constructor<WindowInsets> f5684d = null;

        /* renamed from: e */
        private static boolean f5685e = false;

        /* renamed from: f */
        private WindowInsets f5686f;

        C1112b() {
            this.f5686f = m22822d();
        }

        C1112b(C1110e0 c1110e0) {
            this.f5686f = c1110e0.m22827o();
        }

        /* renamed from: d */
        private static WindowInsets m22822d() {
            if (!f5683c) {
                try {
                    f5682b = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
                }
                f5683c = true;
            }
            Field field = f5682b;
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
            if (!f5685e) {
                try {
                    f5684d = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
                }
                f5685e = true;
            }
            Constructor<WindowInsets> constructor = f5684d;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
                }
            }
            return null;
        }

        @Override // p006b.p028g.p038l.C1110e0.C1114d
        /* renamed from: a */
        C1110e0 mo22821a() {
            return C1110e0.m22826p(this.f5686f);
        }

        @Override // p006b.p028g.p038l.C1110e0.C1114d
        /* renamed from: c */
        void mo22819c(C1026b c1026b) {
            WindowInsets windowInsets = this.f5686f;
            if (windowInsets != null) {
                this.f5686f = windowInsets.replaceSystemWindowInsets(c1026b.f5492b, c1026b.f5493c, c1026b.f5494d, c1026b.f5495e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$c */
    /* loaded from: classes.dex */
    public static class C1113c extends C1114d {

        /* renamed from: b */
        final WindowInsets.Builder f5687b;

        C1113c() {
            this.f5687b = new WindowInsets.Builder();
        }

        C1113c(C1110e0 c1110e0) {
            WindowInsets m22827o = c1110e0.m22827o();
            this.f5687b = m22827o != null ? new WindowInsets.Builder(m22827o) : new WindowInsets.Builder();
        }

        @Override // p006b.p028g.p038l.C1110e0.C1114d
        /* renamed from: a */
        C1110e0 mo22821a() {
            return C1110e0.m22826p(this.f5687b.build());
        }

        @Override // p006b.p028g.p038l.C1110e0.C1114d
        /* renamed from: b */
        void mo22820b(C1026b c1026b) {
            this.f5687b.setStableInsets(c1026b.m23064c());
        }

        @Override // p006b.p028g.p038l.C1110e0.C1114d
        /* renamed from: c */
        void mo22819c(C1026b c1026b) {
            this.f5687b.setSystemWindowInsets(c1026b.m23064c());
        }
    }

    /* renamed from: b.g.l.e0$d */
    /* loaded from: classes.dex */
    public static class C1114d {

        /* renamed from: a */
        private final C1110e0 f5688a;

        C1114d() {
            this(new C1110e0((C1110e0) null));
        }

        C1114d(C1110e0 c1110e0) {
            this.f5688a = c1110e0;
        }

        /* renamed from: a */
        C1110e0 mo22821a() {
            return this.f5688a;
        }

        /* renamed from: b */
        void mo22820b(C1026b c1026b) {
        }

        /* renamed from: c */
        void mo22819c(C1026b c1026b) {
        }
    }

    /* renamed from: b.g.l.e0$e */
    /* loaded from: classes.dex */
    public static class C1115e extends C1119i {

        /* renamed from: b */
        final WindowInsets f5689b;

        /* renamed from: c */
        private C1026b f5690c;

        C1115e(C1110e0 c1110e0, WindowInsets windowInsets) {
            super(c1110e0);
            this.f5690c = null;
            this.f5689b = windowInsets;
        }

        C1115e(C1110e0 c1110e0, C1115e c1115e) {
            this(c1110e0, new WindowInsets(c1115e.f5689b));
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: g */
        final C1026b mo22812g() {
            if (this.f5690c == null) {
                this.f5690c = C1026b.m23066a(this.f5689b.getSystemWindowInsetLeft(), this.f5689b.getSystemWindowInsetTop(), this.f5689b.getSystemWindowInsetRight(), this.f5689b.getSystemWindowInsetBottom());
            }
            return this.f5690c;
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: h */
        C1110e0 mo22811h(int i, int i2, int i3, int i4) {
            C1111a c1111a = new C1111a(C1110e0.m22826p(this.f5689b));
            c1111a.m22823c(C1110e0.m22830l(mo22812g(), i, i2, i3, i4));
            c1111a.m22824b(C1110e0.m22830l(mo22813f(), i, i2, i3, i4));
            return c1111a.m22825a();
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: j */
        boolean mo22809j() {
            return this.f5689b.isRound();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$f */
    /* loaded from: classes.dex */
    public static class C1116f extends C1115e {

        /* renamed from: d */
        private C1026b f5691d = null;

        C1116f(C1110e0 c1110e0, WindowInsets windowInsets) {
            super(c1110e0, windowInsets);
        }

        C1116f(C1110e0 c1110e0, C1116f c1116f) {
            super(c1110e0, c1116f);
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: b */
        C1110e0 mo22817b() {
            return C1110e0.m22826p(this.f5689b.consumeStableInsets());
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: c */
        C1110e0 mo22816c() {
            return C1110e0.m22826p(this.f5689b.consumeSystemWindowInsets());
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: f */
        final C1026b mo22813f() {
            if (this.f5691d == null) {
                this.f5691d = C1026b.m23066a(this.f5689b.getStableInsetLeft(), this.f5689b.getStableInsetTop(), this.f5689b.getStableInsetRight(), this.f5689b.getStableInsetBottom());
            }
            return this.f5691d;
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: i */
        boolean mo22810i() {
            return this.f5689b.isConsumed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$g */
    /* loaded from: classes.dex */
    public static class C1117g extends C1116f {
        C1117g(C1110e0 c1110e0, WindowInsets windowInsets) {
            super(c1110e0, windowInsets);
        }

        C1117g(C1110e0 c1110e0, C1117g c1117g) {
            super(c1110e0, c1117g);
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: a */
        C1110e0 mo22818a() {
            return C1110e0.m22826p(this.f5689b.consumeDisplayCutout());
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: d */
        C1101c mo22815d() {
            return C1101c.m22855a(this.f5689b.getDisplayCutout());
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C1117g) {
                return Objects.equals(this.f5689b, ((C1117g) obj).f5689b);
            }
            return false;
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        public int hashCode() {
            return this.f5689b.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.e0$h */
    /* loaded from: classes.dex */
    public static class C1118h extends C1117g {

        /* renamed from: e */
        private C1026b f5692e = null;

        /* renamed from: f */
        private C1026b f5693f = null;

        /* renamed from: g */
        private C1026b f5694g = null;

        C1118h(C1110e0 c1110e0, WindowInsets windowInsets) {
            super(c1110e0, windowInsets);
        }

        C1118h(C1110e0 c1110e0, C1118h c1118h) {
            super(c1110e0, c1118h);
        }

        @Override // p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: e */
        C1026b mo22814e() {
            if (this.f5693f == null) {
                this.f5693f = C1026b.m23065b(this.f5689b.getMandatorySystemGestureInsets());
            }
            return this.f5693f;
        }

        @Override // p006b.p028g.p038l.C1110e0.C1115e, p006b.p028g.p038l.C1110e0.C1119i
        /* renamed from: h */
        C1110e0 mo22811h(int i, int i2, int i3, int i4) {
            return C1110e0.m22826p(this.f5689b.inset(i, i2, i3, i4));
        }
    }

    /* renamed from: b.g.l.e0$i */
    /* loaded from: classes.dex */
    public static class C1119i {

        /* renamed from: a */
        final C1110e0 f5695a;

        C1119i(C1110e0 c1110e0) {
            this.f5695a = c1110e0;
        }

        /* renamed from: a */
        C1110e0 mo22818a() {
            return this.f5695a;
        }

        /* renamed from: b */
        C1110e0 mo22817b() {
            return this.f5695a;
        }

        /* renamed from: c */
        C1110e0 mo22816c() {
            return this.f5695a;
        }

        /* renamed from: d */
        C1101c mo22815d() {
            return null;
        }

        /* renamed from: e */
        C1026b mo22814e() {
            return mo22812g();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1119i)) {
                return false;
            }
            C1119i c1119i = (C1119i) obj;
            return mo22809j() == c1119i.mo22809j() && mo22810i() == c1119i.mo22810i() && C1084c.m22901a(mo22812g(), c1119i.mo22812g()) && C1084c.m22901a(mo22813f(), c1119i.mo22813f()) && C1084c.m22901a(mo22815d(), c1119i.mo22815d());
        }

        /* renamed from: f */
        C1026b mo22813f() {
            return C1026b.f5491a;
        }

        /* renamed from: g */
        C1026b mo22812g() {
            return C1026b.f5491a;
        }

        /* renamed from: h */
        C1110e0 mo22811h(int i, int i2, int i3, int i4) {
            return C1110e0.f5679a;
        }

        public int hashCode() {
            return C1084c.m22900b(Boolean.valueOf(mo22809j()), Boolean.valueOf(mo22810i()), mo22812g(), mo22813f(), mo22815d());
        }

        /* renamed from: i */
        boolean mo22810i() {
            return false;
        }

        /* renamed from: j */
        boolean mo22809j() {
            return false;
        }
    }

    private C1110e0(WindowInsets windowInsets) {
        C1119i c1115e;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            c1115e = new C1118h(this, windowInsets);
        } else if (i >= 28) {
            c1115e = new C1117g(this, windowInsets);
        } else if (i >= 21) {
            c1115e = new C1116f(this, windowInsets);
        } else if (i < 20) {
            this.f5680b = new C1119i(this);
            return;
        } else {
            c1115e = new C1115e(this, windowInsets);
        }
        this.f5680b = c1115e;
    }

    public C1110e0(C1110e0 c1110e0) {
        C1119i c1119i;
        C1119i c1115e;
        if (c1110e0 != null) {
            C1119i c1119i2 = c1110e0.f5680b;
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && (c1119i2 instanceof C1118h)) {
                c1115e = new C1118h(this, (C1118h) c1119i2);
            } else if (i >= 28 && (c1119i2 instanceof C1117g)) {
                c1115e = new C1117g(this, (C1117g) c1119i2);
            } else if (i >= 21 && (c1119i2 instanceof C1116f)) {
                c1115e = new C1116f(this, (C1116f) c1119i2);
            } else if (i < 20 || !(c1119i2 instanceof C1115e)) {
                c1119i = new C1119i(this);
            } else {
                c1115e = new C1115e(this, (C1115e) c1119i2);
            }
            this.f5680b = c1115e;
            return;
        }
        c1119i = new C1119i(this);
        this.f5680b = c1119i;
    }

    /* renamed from: l */
    static C1026b m22830l(C1026b c1026b, int i, int i2, int i3, int i4) {
        int max = Math.max(0, c1026b.f5492b - i);
        int max2 = Math.max(0, c1026b.f5493c - i2);
        int max3 = Math.max(0, c1026b.f5494d - i3);
        int max4 = Math.max(0, c1026b.f5495e - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? c1026b : C1026b.m23066a(max, max2, max3, max4);
    }

    /* renamed from: p */
    public static C1110e0 m22826p(WindowInsets windowInsets) {
        return new C1110e0((WindowInsets) C1089h.m22896c(windowInsets));
    }

    /* renamed from: a */
    public C1110e0 m22841a() {
        return this.f5680b.mo22818a();
    }

    /* renamed from: b */
    public C1110e0 m22840b() {
        return this.f5680b.mo22817b();
    }

    /* renamed from: c */
    public C1110e0 m22839c() {
        return this.f5680b.mo22816c();
    }

    /* renamed from: d */
    public C1026b m22838d() {
        return this.f5680b.mo22814e();
    }

    /* renamed from: e */
    public int m22837e() {
        return m22833i().f5495e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1110e0) {
            return C1084c.m22901a(this.f5680b, ((C1110e0) obj).f5680b);
        }
        return false;
    }

    /* renamed from: f */
    public int m22836f() {
        return m22833i().f5492b;
    }

    /* renamed from: g */
    public int m22835g() {
        return m22833i().f5494d;
    }

    /* renamed from: h */
    public int m22834h() {
        return m22833i().f5493c;
    }

    public int hashCode() {
        C1119i c1119i = this.f5680b;
        if (c1119i == null) {
            return 0;
        }
        return c1119i.hashCode();
    }

    /* renamed from: i */
    public C1026b m22833i() {
        return this.f5680b.mo22812g();
    }

    /* renamed from: j */
    public boolean m22832j() {
        return !m22833i().equals(C1026b.f5491a);
    }

    /* renamed from: k */
    public C1110e0 m22831k(int i, int i2, int i3, int i4) {
        return this.f5680b.mo22811h(i, i2, i3, i4);
    }

    /* renamed from: m */
    public boolean m22829m() {
        return this.f5680b.mo22810i();
    }

    @Deprecated
    /* renamed from: n */
    public C1110e0 m22828n(int i, int i2, int i3, int i4) {
        return new C1111a(this).m22823c(C1026b.m23066a(i, i2, i3, i4)).m22825a();
    }

    /* renamed from: o */
    public WindowInsets m22827o() {
        C1119i c1119i = this.f5680b;
        if (c1119i instanceof C1115e) {
            return ((C1115e) c1119i).f5689b;
        }
        return null;
    }
}

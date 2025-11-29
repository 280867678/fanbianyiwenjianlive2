package e.k.a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Build;
import android.support.annotation.ColorInt;
import android.support.annotation.ColorRes;
import android.support.annotation.FloatRange;
import android.support.annotation.NonNull;
import android.support.annotation.RequiresApi;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.support.v4.graphics.ColorUtils;
import android.support.v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.R$id;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ImmersionBar.java */
@TargetApi(19)
/* loaded from: classes.dex */
public final class g implements h {

    /* renamed from: b  reason: collision with root package name */
    public Activity f11418b;

    /* renamed from: c  reason: collision with root package name */
    public Fragment f11419c;

    /* renamed from: d  reason: collision with root package name */
    public android.app.Fragment f11420d;

    /* renamed from: e  reason: collision with root package name */
    public Dialog f11421e;

    /* renamed from: f  reason: collision with root package name */
    public Window f11422f;

    /* renamed from: g  reason: collision with root package name */
    public ViewGroup f11423g;

    /* renamed from: h  reason: collision with root package name */
    public ViewGroup f11424h;

    /* renamed from: i  reason: collision with root package name */
    public g f11425i;
    public boolean j;
    public boolean k;
    public boolean l;
    public e.k.a.b m;
    public e.k.a.a n;
    public int o;
    public int p;
    public int q;
    public f r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public int z;

    /* compiled from: ImmersionBar.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ViewGroup.LayoutParams f11426b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ View f11427c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ int f11428d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Integer f11429e;

        public a(ViewGroup.LayoutParams layoutParams, View view, int i2, Integer num) {
            this.f11426b = layoutParams;
            this.f11427c = view;
            this.f11428d = i2;
            this.f11429e = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11426b.height = (this.f11427c.getHeight() + this.f11428d) - this.f11429e.intValue();
            View view = this.f11427c;
            view.setPadding(view.getPaddingLeft(), (this.f11427c.getPaddingTop() + this.f11428d) - this.f11429e.intValue(), this.f11427c.getPaddingRight(), this.f11427c.getPaddingBottom());
            this.f11427c.setLayoutParams(this.f11426b);
        }
    }

    /* compiled from: ImmersionBar.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11430a = new int[BarHide.values().length];

        static {
            try {
                f11430a[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11430a[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11430a[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11430a[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public g(Activity activity) {
        this.j = false;
        this.k = false;
        this.l = false;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = null;
        new HashMap();
        this.s = 0;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.f11418b = activity;
        a(this.f11418b.getWindow());
    }

    public static p M() {
        return p.a();
    }

    public static boolean N() {
        return l.l() || Build.VERSION.SDK_INT >= 26;
    }

    public static boolean O() {
        return l.l() || l.j() || Build.VERSION.SDK_INT >= 23;
    }

    public static g b(@NonNull Activity activity) {
        return M().a(activity);
    }

    public static void c(Activity activity, int i2, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i2 < 0) {
                i2 = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i2) {
                        view.setTag(R$id.immersion_fits_layout_overlap, Integer.valueOf(i2));
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (marginLayoutParams.topMargin + i2) - num.intValue(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                        view.setLayoutParams(marginLayoutParams);
                    }
                }
            }
        }
    }

    public void A() {
        g gVar;
        b();
        if (this.l && (gVar = this.f11425i) != null) {
            e.k.a.b bVar = gVar.m;
            bVar.G = gVar.v;
            if (bVar.k != BarHide.FLAG_SHOW_BAR) {
                gVar.E();
            }
        }
        this.t = false;
    }

    public void B() {
        if (!this.j && this.t && this.m != null) {
            if (l.h() && this.m.K) {
                w();
            } else if (this.m.k != BarHide.FLAG_SHOW_BAR) {
                E();
            }
        }
    }

    public final void C() {
        K();
        k();
        if (!this.j && l.h()) {
            j();
        }
    }

    public g D() {
        this.m = new e.k.a.b();
        this.s = 0;
        return this;
    }

    public void E() {
        int i2 = 256;
        if (Build.VERSION.SDK_INT < 21 || l.h()) {
            x();
        } else {
            f();
            i2 = e(f(b(256)));
        }
        this.f11423g.setSystemUiVisibility(a(i2));
        F();
        if (this.m.N != null) {
            j.a().a(this.f11418b.getApplication());
        }
    }

    public final void F() {
        if (l.l()) {
            q.a(this.f11422f, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.m.l);
            e.k.a.b bVar = this.m;
            if (bVar.I) {
                q.a(this.f11422f, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", bVar.m);
            }
        }
        if (l.j()) {
            e.k.a.b bVar2 = this.m;
            int i2 = bVar2.D;
            if (i2 != 0) {
                q.a(this.f11418b, i2);
            } else {
                q.a(this.f11418b, bVar2.l);
            }
        }
    }

    public final void G() {
        FrameLayout.LayoutParams layoutParams;
        View findViewById = this.f11423g.findViewById(d.f11405b);
        if (findViewById == null) {
            findViewById = new View(this.f11418b);
            findViewById.setId(d.f11405b);
            this.f11423g.addView(findViewById);
        }
        if (this.n.f()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.n.b());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.n.c(), -1);
            layoutParams.gravity = 8388613;
        }
        findViewById.setLayoutParams(layoutParams);
        e.k.a.b bVar = this.m;
        findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f11397c, bVar.t, bVar.f11401g));
        e.k.a.b bVar2 = this.m;
        if (!bVar2.I || !bVar2.J || bVar2.j) {
            findViewById.setVisibility(8);
        } else {
            findViewById.setVisibility(0);
        }
    }

    public final void H() {
        View findViewById = this.f11423g.findViewById(d.f11404a);
        if (findViewById == null) {
            findViewById = new View(this.f11418b);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.n.d());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(d.f11404a);
            this.f11423g.addView(findViewById);
        }
        e.k.a.b bVar = this.m;
        if (bVar.r) {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f11396b, bVar.s, bVar.f11399e));
        } else {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f11396b, 0, bVar.f11399e));
        }
    }

    public final void I() {
        if (this.m.u.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.m.u.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.m.f11396b);
                Integer valueOf2 = Integer.valueOf(this.m.s);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    valueOf = entry2.getKey();
                    valueOf2 = entry2.getValue();
                }
                if (key != null) {
                    if (Math.abs(this.m.v - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.m.f11399e));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.m.v));
                    }
                }
            }
        }
    }

    public g J() {
        e.k.a.b bVar = this.m;
        bVar.f11396b = 0;
        bVar.f11397c = 0;
        bVar.f11403i = true;
        return this;
    }

    public final void K() {
        this.n = new e.k.a.a(this.f11418b);
        if (!this.t || this.u) {
            this.q = this.n.a();
        }
    }

    public final void L() {
        a();
        if (Build.VERSION.SDK_INT >= 19) {
            K();
            g gVar = this.f11425i;
            if (gVar != null) {
                if (this.j) {
                    gVar.m = this.m;
                }
                if (this.l) {
                    g gVar2 = this.f11425i;
                    if (gVar2.v) {
                        gVar2.m.G = false;
                    }
                }
            }
        }
    }

    public void a(Configuration configuration) {
        if (!l.h() && Build.VERSION.SDK_INT != 19) {
            g();
        } else if (!this.t || this.j || !this.m.J) {
            g();
        } else {
            w();
        }
    }

    public final void d() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (this.j) {
            g gVar = this.f11425i;
            if (gVar == null) {
                return;
            }
            if (gVar.m.G) {
                if (gVar.r == null) {
                    gVar.r = new f(gVar);
                }
                g gVar2 = this.f11425i;
                gVar2.r.a(gVar2.m.H);
                return;
            }
            f fVar = gVar.r;
            if (fVar != null) {
                fVar.b();
            }
        } else if (this.m.G) {
            if (this.r == null) {
                this.r = new f(this);
            }
            this.r.a(this.m.H);
        } else {
            f fVar2 = this.r;
            if (fVar2 != null) {
                fVar2.b();
            }
        }
    }

    public final int e(int i2) {
        return (Build.VERSION.SDK_INT < 26 || !this.m.m) ? i2 : i2 | 16;
    }

    public final void f() {
        if (Build.VERSION.SDK_INT >= 28 && !this.t) {
            WindowManager.LayoutParams attributes = this.f11422f.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            this.f11422f.setAttributes(attributes);
        }
    }

    public final void g() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            if (i2 < 21 || l.h()) {
                i();
            } else {
                h();
            }
            e();
        }
    }

    public final void h() {
        K();
        if (a(this.f11423g.findViewById(16908290))) {
            a(0, 0, 0, 0);
            return;
        }
        int d2 = (!this.m.z || this.s != 4) ? 0 : this.n.d();
        if (this.m.F) {
            d2 = this.n.d() + this.q;
        }
        a(0, d2, 0, 0);
    }

    public final void i() {
        if (this.m.F) {
            this.u = true;
            this.f11424h.post(this);
            return;
        }
        this.u = false;
        C();
    }

    public final void j() {
        View findViewById = this.f11423g.findViewById(d.f11405b);
        e.k.a.b bVar = this.m;
        if (!bVar.I || !bVar.J) {
            e.a().b(this);
            findViewById.setVisibility(8);
        } else if (findViewById != null) {
            e.a().a(this);
            e.a().a(this.f11418b.getApplication());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.f11423g
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r0 = a(r0)
            r1 = 0
            if (r0 == 0) goto L_0x0014
            r5.a(r1, r1, r1, r1)
            return
        L_0x0014:
            e.k.a.b r0 = r5.m
            boolean r0 = r0.z
            if (r0 == 0) goto L_0x0026
            int r0 = r5.s
            r2 = 4
            if (r0 != r2) goto L_0x0026
            e.k.a.a r0 = r5.n
            int r0 = r0.d()
            goto L_0x0027
        L_0x0026:
            r0 = 0
        L_0x0027:
            e.k.a.b r2 = r5.m
            boolean r2 = r2.F
            if (r2 == 0) goto L_0x0036
            e.k.a.a r0 = r5.n
            int r0 = r0.d()
            int r2 = r5.q
            int r0 = r0 + r2
        L_0x0036:
            e.k.a.a r2 = r5.n
            boolean r2 = r2.e()
            if (r2 == 0) goto L_0x0086
            e.k.a.b r2 = r5.m
            boolean r3 = r2.I
            if (r3 == 0) goto L_0x0086
            boolean r3 = r2.J
            if (r3 == 0) goto L_0x0086
            boolean r2 = r2.f11403i
            if (r2 != 0) goto L_0x0064
            e.k.a.a r2 = r5.n
            boolean r2 = r2.f()
            if (r2 == 0) goto L_0x005d
            e.k.a.a r2 = r5.n
            int r2 = r2.b()
            r3 = r2
            r2 = 0
            goto L_0x0066
        L_0x005d:
            e.k.a.a r2 = r5.n
            int r2 = r2.c()
            goto L_0x0065
        L_0x0064:
            r2 = 0
        L_0x0065:
            r3 = 0
        L_0x0066:
            e.k.a.b r4 = r5.m
            boolean r4 = r4.j
            if (r4 == 0) goto L_0x0077
            e.k.a.a r4 = r5.n
            boolean r4 = r4.f()
            if (r4 == 0) goto L_0x0075
            goto L_0x0087
        L_0x0075:
            r2 = 0
            goto L_0x0088
        L_0x0077:
            e.k.a.a r4 = r5.n
            boolean r4 = r4.f()
            if (r4 != 0) goto L_0x0088
            e.k.a.a r2 = r5.n
            int r2 = r2.c()
            goto L_0x0088
        L_0x0086:
            r2 = 0
        L_0x0087:
            r3 = 0
        L_0x0088:
            r5.a(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.k.a.g.k():void");
    }

    public int l() {
        return this.q;
    }

    public Activity m() {
        return this.f11418b;
    }

    public e.k.a.a n() {
        if (this.n == null) {
            this.n = new e.k.a.a(this.f11418b);
        }
        return this.n;
    }

    public e.k.a.b o() {
        return this.m;
    }

    @Override // e.k.a.o
    public void onNavigationBarChange(boolean z) {
        View findViewById = this.f11423g.findViewById(d.f11405b);
        if (findViewById != null) {
            this.n = new e.k.a.a(this.f11418b);
            int paddingBottom = this.f11424h.getPaddingBottom();
            int paddingRight = this.f11424h.getPaddingRight();
            if (!z) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                if (!a(this.f11423g.findViewById(16908290))) {
                    if (this.o == 0) {
                        this.o = this.n.b();
                    }
                    if (this.p == 0) {
                        this.p = this.n.c();
                    }
                    if (!this.m.j) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.n.f()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.o;
                            layoutParams.height = paddingBottom;
                            if (this.m.f11403i) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            paddingRight = this.p;
                            layoutParams.width = paddingRight;
                            if (this.m.f11403i) {
                                paddingRight = 0;
                            }
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    a(0, this.f11424h.getPaddingTop(), paddingRight, paddingBottom);
                }
            }
            paddingBottom = 0;
            paddingRight = 0;
            a(0, this.f11424h.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    public android.app.Fragment p() {
        return this.f11420d;
    }

    public int q() {
        return this.z;
    }

    public int r() {
        return this.w;
    }

    @Override // java.lang.Runnable
    public void run() {
        C();
    }

    public int s() {
        return this.y;
    }

    public int t() {
        return this.x;
    }

    public Fragment u() {
        return this.f11419c;
    }

    public Window v() {
        return this.f11422f;
    }

    public void w() {
        if (Build.VERSION.SDK_INT >= 19 && this.m.L) {
            L();
            E();
            g();
            d();
            I();
            this.t = true;
        }
    }

    public final void x() {
        this.f11422f.addFlags(67108864);
        H();
        if (this.n.e() || l.h()) {
            e.k.a.b bVar = this.m;
            if (!bVar.I || !bVar.J) {
                this.f11422f.clearFlags(134217728);
            } else {
                this.f11422f.addFlags(134217728);
            }
            if (this.o == 0) {
                this.o = this.n.b();
            }
            if (this.p == 0) {
                this.p = this.n.c();
            }
            G();
        }
    }

    public boolean y() {
        return this.t;
    }

    public boolean z() {
        return this.k;
    }

    @RequiresApi(api = 21)
    public final int b(int i2) {
        if (!this.t) {
            this.m.f11398d = this.f11422f.getNavigationBarColor();
        }
        int i3 = i2 | 1024;
        e.k.a.b bVar = this.m;
        if (bVar.f11403i && bVar.I) {
            i3 |= 512;
        }
        this.f11422f.clearFlags(67108864);
        if (this.n.e()) {
            this.f11422f.clearFlags(134217728);
        }
        this.f11422f.addFlags(Integer.MIN_VALUE);
        e.k.a.b bVar2 = this.m;
        if (bVar2.r) {
            this.f11422f.setStatusBarColor(ColorUtils.blendARGB(bVar2.f11396b, bVar2.s, bVar2.f11399e));
        } else {
            this.f11422f.setStatusBarColor(ColorUtils.blendARGB(bVar2.f11396b, 0, bVar2.f11399e));
        }
        e.k.a.b bVar3 = this.m;
        if (bVar3.I) {
            this.f11422f.setNavigationBarColor(ColorUtils.blendARGB(bVar3.f11397c, bVar3.t, bVar3.f11401g));
        } else {
            this.f11422f.setNavigationBarColor(bVar3.f11398d);
        }
        return i3;
    }

    public final void e() {
        int a2 = this.m.C ? a(this.f11418b) : 0;
        int i2 = this.s;
        if (i2 == 1) {
            b(this.f11418b, a2, this.m.A);
        } else if (i2 == 2) {
            c(this.f11418b, a2, this.m.A);
        } else if (i2 == 3) {
            a(this.f11418b, a2, this.m.B);
        }
    }

    public final int f(int i2) {
        return (Build.VERSION.SDK_INT < 23 || !this.m.l) ? i2 : i2 | 8192;
    }

    public final void a() {
        int i2;
        int i3;
        e.k.a.b bVar = this.m;
        boolean z = true;
        if (bVar.n && (i3 = bVar.f11396b) != 0) {
            b(i3 > -4539718, this.m.p);
        }
        e.k.a.b bVar2 = this.m;
        if (bVar2.o && (i2 = bVar2.f11397c) != 0) {
            if (i2 <= -4539718) {
                z = false;
            }
            a(z, this.m.q);
        }
    }

    public g g(@ColorRes int i2) {
        h(ContextCompat.getColor(this.f11418b, i2));
        return this;
    }

    public g h(@ColorInt int i2) {
        this.m.f11396b = i2;
        return this;
    }

    public final int a(int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i3 = b.f11430a[this.m.k.ordinal()];
            if (i3 == 1) {
                i2 |= 518;
            } else if (i3 == 2) {
                i2 |= 1028;
            } else if (i3 == 3) {
                i2 |= 514;
            } else if (i3 == 4) {
                i2 |= 0;
            }
        }
        return i2 | 4096;
    }

    public final void a(int i2, int i3, int i4, int i5) {
        ViewGroup viewGroup = this.f11424h;
        if (viewGroup != null) {
            viewGroup.setPadding(i2, i3, i4, i5);
        }
        this.w = i2;
        this.x = i3;
        this.y = i4;
        this.z = i5;
    }

    public final void c() {
        if (this.f11425i == null) {
            this.f11425i = b(this.f11418b);
        }
        g gVar = this.f11425i;
        if (gVar != null && !gVar.t) {
            gVar.w();
        }
    }

    public final void b() {
        if (this.f11418b != null) {
            f fVar = this.r;
            if (fVar != null) {
                fVar.a();
                this.r = null;
            }
            e.a().b(this);
            j.a().removeOnNavigationBarListener(this.m.N);
        }
    }

    public g d(@ColorInt int i2) {
        this.m.f11397c = i2;
        return this;
    }

    public g(Fragment fragment) {
        this.j = false;
        this.k = false;
        this.l = false;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = null;
        new HashMap();
        this.s = 0;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.j = true;
        this.f11418b = fragment.getActivity();
        this.f11419c = fragment;
        c();
        a(this.f11418b.getWindow());
    }

    public static void a(Activity activity, int i2, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i2 < 0) {
                i2 = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i2) {
                        view.setTag(R$id.immersion_fits_layout_overlap, Integer.valueOf(i2));
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-1, 0);
                        }
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    public g c(@ColorRes int i2) {
        d(ContextCompat.getColor(this.f11418b, i2));
        return this;
    }

    public g c(boolean z) {
        b(z, 0.2f);
        return this;
    }

    public static void b(Activity activity, int i2, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i2 < 0) {
                i2 = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i2) {
                        view.setTag(R$id.immersion_fits_layout_overlap, Integer.valueOf(i2));
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-1, -2);
                        }
                        int i3 = layoutParams.height;
                        if (i3 == -2 || i3 == -1) {
                            view.post(new a(layoutParams, view, i2, num));
                        } else {
                            layoutParams.height = i3 + (i2 - num.intValue());
                            view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i2) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                            view.setLayoutParams(layoutParams);
                        }
                    }
                }
            }
        }
    }

    public static boolean a(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (((childAt instanceof DrawerLayout) && a(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    public g(android.app.Fragment fragment) {
        this.j = false;
        this.k = false;
        this.l = false;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = null;
        new HashMap();
        this.s = 0;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.j = true;
        this.f11418b = fragment.getActivity();
        this.f11420d = fragment;
        c();
        a(this.f11418b.getWindow());
    }

    @TargetApi(14)
    public static int a(@NonNull Activity activity) {
        return new e.k.a.a(activity).d();
    }

    public g b(boolean z) {
        this.m.f11403i = z;
        return this;
    }

    public g b(boolean z, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.m.l = z;
        if (!z || O()) {
            e.k.a.b bVar = this.m;
            bVar.D = bVar.E;
            bVar.f11399e = bVar.f11400f;
        } else {
            this.m.f11399e = f2;
        }
        return this;
    }

    public final void a(Window window) {
        this.f11422f = window;
        this.m = new e.k.a.b();
        this.f11423g = (ViewGroup) this.f11422f.getDecorView();
        this.f11424h = (ViewGroup) this.f11423g.findViewById(16908290);
    }

    public g a(boolean z, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.m.m = z;
        if (!z || N()) {
            e.k.a.b bVar = this.m;
            bVar.f11401g = bVar.f11402h;
        } else {
            this.m.f11401g = f2;
        }
        return this;
    }

    public g b(boolean z, @ColorInt int i2) {
        a(z, i2, -16777216, 0.0f);
        return this;
    }

    public g a(BarHide barHide) {
        this.m.k = barHide;
        if (Build.VERSION.SDK_INT == 19 || l.h()) {
            e.k.a.b bVar = this.m;
            BarHide barHide2 = bVar.k;
            bVar.j = barHide2 == BarHide.FLAG_HIDE_NAVIGATION_BAR || barHide2 == BarHide.FLAG_HIDE_BAR;
        }
        return this;
    }

    public g a(boolean z) {
        e.k.a.b bVar = this.m;
        bVar.z = z;
        if (!bVar.z) {
            this.s = 0;
        } else if (this.s == 0) {
            this.s = 4;
        }
        return this;
    }

    public g a(boolean z, @ColorRes int i2) {
        b(z, ContextCompat.getColor(this.f11418b, i2));
        return this;
    }

    public g(DialogFragment dialogFragment) {
        this.j = false;
        this.k = false;
        this.l = false;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = null;
        new HashMap();
        this.s = 0;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.l = true;
        this.k = true;
        this.f11418b = dialogFragment.getActivity();
        this.f11419c = dialogFragment;
        this.f11421e = dialogFragment.getDialog();
        c();
        a(this.f11421e.getWindow());
    }

    public g a(boolean z, @ColorInt int i2, @ColorInt int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.k.a.b bVar = this.m;
        bVar.z = z;
        bVar.w = i2;
        bVar.x = i3;
        bVar.y = f2;
        if (!bVar.z) {
            this.s = 0;
        } else if (this.s == 0) {
            this.s = 4;
        }
        ViewGroup viewGroup = this.f11424h;
        e.k.a.b bVar2 = this.m;
        viewGroup.setBackgroundColor(ColorUtils.blendARGB(bVar2.w, bVar2.x, bVar2.y));
        return this;
    }

    public g(android.app.DialogFragment dialogFragment) {
        this.j = false;
        this.k = false;
        this.l = false;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = null;
        new HashMap();
        this.s = 0;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.l = true;
        this.k = true;
        this.f11418b = dialogFragment.getActivity();
        this.f11420d = dialogFragment;
        this.f11421e = dialogFragment.getDialog();
        c();
        a(this.f11421e.getWindow());
    }
}

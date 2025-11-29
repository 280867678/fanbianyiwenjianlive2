package a.b.i;

import a.b.b;
import a.b.h.i.g;
import a.b.h.i.i;
import a.b.h.i.m;
import a.h.j.r;
import a.h.j.t;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class z0 implements d0 {

    /* renamed from: a  reason: collision with root package name */
    public Toolbar f510a;

    /* renamed from: b  reason: collision with root package name */
    public int f511b;

    /* renamed from: c  reason: collision with root package name */
    public View f512c;

    /* renamed from: d  reason: collision with root package name */
    public View f513d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f514e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f515f;

    /* renamed from: g  reason: collision with root package name */
    public Drawable f516g;
    public boolean h;
    public CharSequence i;
    public CharSequence j;
    public CharSequence k;
    public Window.Callback l;
    public boolean m;
    public c n;
    public int o;
    public Drawable p;

    /* loaded from: classes.dex */
    public class a extends t {

        /* renamed from: a  reason: collision with root package name */
        public boolean f517a = false;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f518b;

        public a(int i) {
            this.f518b = i;
        }

        @Override // a.h.j.s
        public void a(View view) {
            if (!this.f517a) {
                z0.this.f510a.setVisibility(this.f518b);
            }
        }

        @Override // a.h.j.t, a.h.j.s
        public void b(View view) {
            z0.this.f510a.setVisibility(0);
        }

        @Override // a.h.j.t, a.h.j.s
        public void c(View view) {
            this.f517a = true;
        }
    }

    public z0(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.o = 0;
        this.f510a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.f516g = toolbar.getNavigationIcon();
        x0 q = x0.q(toolbar.getContext(), null, b.f9a, R.attr.actionBarStyle, 0);
        int i = 15;
        this.p = q.g(15);
        if (z) {
            CharSequence n = q.n(27);
            if (!TextUtils.isEmpty(n)) {
                this.h = true;
                this.i = n;
                if ((this.f511b & 8) != 0) {
                    this.f510a.setTitle(n);
                }
            }
            CharSequence n2 = q.n(25);
            if (!TextUtils.isEmpty(n2)) {
                this.j = n2;
                if ((this.f511b & 8) != 0) {
                    this.f510a.setSubtitle(n2);
                }
            }
            Drawable g2 = q.g(20);
            if (g2 != null) {
                this.f515f = g2;
                C();
            }
            Drawable g3 = q.g(17);
            if (g3 != null) {
                this.f514e = g3;
                C();
            }
            if (this.f516g == null && (drawable = this.p) != null) {
                this.f516g = drawable;
                B();
            }
            z(q.j(10, 0));
            int l = q.l(9, 0);
            if (l != 0) {
                View inflate = LayoutInflater.from(this.f510a.getContext()).inflate(l, (ViewGroup) this.f510a, false);
                View view = this.f513d;
                if (!(view == null || (this.f511b & 16) == 0)) {
                    this.f510a.removeView(view);
                }
                this.f513d = inflate;
                if (!(inflate == null || (this.f511b & 16) == 0)) {
                    this.f510a.addView(inflate);
                }
                z(this.f511b | 16);
            }
            int k = q.k(13, 0);
            if (k > 0) {
                ViewGroup.LayoutParams layoutParams = this.f510a.getLayoutParams();
                layoutParams.height = k;
                this.f510a.setLayoutParams(layoutParams);
            }
            int e2 = q.e(7, -1);
            int e3 = q.e(3, -1);
            if (e2 >= 0 || e3 >= 0) {
                Toolbar toolbar2 = this.f510a;
                int max = Math.max(e2, 0);
                int max2 = Math.max(e3, 0);
                toolbar2.d();
                toolbar2.u.a(max, max2);
            }
            int l2 = q.l(28, 0);
            if (l2 != 0) {
                Toolbar toolbar3 = this.f510a;
                Context context = toolbar3.getContext();
                toolbar3.m = l2;
                TextView textView = toolbar3.f1662c;
                if (textView != null) {
                    textView.setTextAppearance(context, l2);
                }
            }
            int l3 = q.l(26, 0);
            if (l3 != 0) {
                Toolbar toolbar4 = this.f510a;
                Context context2 = toolbar4.getContext();
                toolbar4.n = l3;
                TextView textView2 = toolbar4.f1663d;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, l3);
                }
            }
            int l4 = q.l(22, 0);
            if (l4 != 0) {
                this.f510a.setPopupTheme(l4);
            }
        } else {
            if (this.f510a.getNavigationIcon() != null) {
                this.p = this.f510a.getNavigationIcon();
            } else {
                i = 11;
            }
            this.f511b = i;
        }
        q.f490b.recycle();
        if (R.string.abc_action_bar_up_description != this.o) {
            this.o = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(this.f510a.getNavigationContentDescription())) {
                p(this.o);
            }
        }
        this.k = this.f510a.getNavigationContentDescription();
        this.f510a.setNavigationOnClickListener(new y0(this));
    }

    public final void A() {
        if ((this.f511b & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.k)) {
            this.f510a.setNavigationContentDescription(this.o);
        } else {
            this.f510a.setNavigationContentDescription(this.k);
        }
    }

    public final void B() {
        Drawable drawable;
        Toolbar toolbar;
        if ((this.f511b & 4) != 0) {
            toolbar = this.f510a;
            drawable = this.f516g;
            if (drawable == null) {
                drawable = this.p;
            }
        } else {
            toolbar = this.f510a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public final void C() {
        Drawable drawable;
        int i = this.f511b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f515f) == null) {
            drawable = this.f514e;
        }
        this.f510a.setLogo(drawable);
    }

    @Override // a.b.i.d0
    public void a(Menu menu, m.a aVar) {
        i iVar;
        if (this.n == null) {
            c cVar = new c(this.f510a.getContext());
            this.n = cVar;
            cVar.j = R.id.action_menu_presenter;
        }
        c cVar2 = this.n;
        cVar2.f209f = aVar;
        Toolbar toolbar = this.f510a;
        g gVar = (g) menu;
        if (gVar != null || toolbar.f1661b != null) {
            toolbar.f();
            g gVar2 = toolbar.f1661b.q;
            if (gVar2 != gVar) {
                if (gVar2 != null) {
                    gVar2.u(toolbar.K);
                    gVar2.u(toolbar.L);
                }
                if (toolbar.L == null) {
                    toolbar.L = new Toolbar.d();
                }
                cVar2.s = true;
                if (gVar != null) {
                    gVar.b(cVar2, toolbar.k);
                    gVar.b(toolbar.L, toolbar.k);
                } else {
                    cVar2.g(toolbar.k, null);
                    Toolbar.d dVar = toolbar.L;
                    g gVar3 = dVar.f1670b;
                    if (!(gVar3 == null || (iVar = dVar.f1671c) == null)) {
                        gVar3.d(iVar);
                    }
                    dVar.f1670b = null;
                    cVar2.n(true);
                    toolbar.L.n(true);
                }
                toolbar.f1661b.setPopupTheme(toolbar.l);
                toolbar.f1661b.setPresenter(cVar2);
                toolbar.K = cVar2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // a.b.i.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b() {
        /*
            r4 = this;
            androidx.appcompat.widget.Toolbar r0 = r4.f510a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f1661b
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0022
            a.b.i.c r0 = r0.u
            if (r0 == 0) goto L_0x001e
            a.b.i.c$c r3 = r0.x
            if (r3 != 0) goto L_0x0019
            boolean r0 = r0.p()
            if (r0 == 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r0 = 0
            goto L_0x001a
        L_0x0019:
            r0 = 1
        L_0x001a:
            if (r0 == 0) goto L_0x001e
            r0 = 1
            goto L_0x001f
        L_0x001e:
            r0 = 0
        L_0x001f:
            if (r0 == 0) goto L_0x0022
            r1 = 1
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.i.z0.b():boolean");
    }

    @Override // a.b.i.d0
    public boolean c() {
        return this.f510a.o();
    }

    @Override // a.b.i.d0
    public void collapseActionView() {
        Toolbar.d dVar = this.f510a.L;
        i iVar = dVar == null ? null : dVar.f1671c;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    @Override // a.b.i.d0
    public boolean d() {
        ActionMenuView actionMenuView = this.f510a.f1661b;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.u;
        return cVar != null && cVar.k();
    }

    @Override // a.b.i.d0
    public boolean e() {
        return this.f510a.u();
    }

    @Override // a.b.i.d0
    public void f() {
        this.m = true;
    }

    @Override // a.b.i.d0
    public boolean g() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f510a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f1661b) != null && actionMenuView.t;
    }

    @Override // a.b.i.d0
    public CharSequence getTitle() {
        return this.f510a.getTitle();
    }

    @Override // a.b.i.d0
    public void h() {
        c cVar;
        ActionMenuView actionMenuView = this.f510a.f1661b;
        if (actionMenuView != null && (cVar = actionMenuView.u) != null) {
            cVar.b();
        }
    }

    @Override // a.b.i.d0
    public void i(m.a aVar, g.a aVar2) {
        Toolbar toolbar = this.f510a;
        toolbar.M = aVar;
        toolbar.N = aVar2;
        ActionMenuView actionMenuView = toolbar.f1661b;
        if (actionMenuView != null) {
            actionMenuView.v = aVar;
            actionMenuView.w = aVar2;
        }
    }

    @Override // a.b.i.d0
    public int j() {
        return this.f511b;
    }

    @Override // a.b.i.d0
    public void k(int i) {
        this.f510a.setVisibility(i);
    }

    @Override // a.b.i.d0
    public Menu l() {
        return this.f510a.getMenu();
    }

    @Override // a.b.i.d0
    public void m(int i) {
        this.f515f = i != 0 ? a.b.d.a.a.b(r(), i) : null;
        C();
    }

    @Override // a.b.i.d0
    public void n(q0 q0Var) {
        View view = this.f512c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f510a;
            if (parent == toolbar) {
                toolbar.removeView(this.f512c);
            }
        }
        this.f512c = null;
    }

    @Override // a.b.i.d0
    public ViewGroup o() {
        return this.f510a;
    }

    @Override // a.b.i.d0
    public void p(int i) {
        this.k = i == 0 ? null : r().getString(i);
        A();
    }

    @Override // a.b.i.d0
    public void q(boolean z) {
    }

    @Override // a.b.i.d0
    public Context r() {
        return this.f510a.getContext();
    }

    @Override // a.b.i.d0
    public int s() {
        return 0;
    }

    @Override // a.b.i.d0
    public void setIcon(int i) {
        this.f514e = i != 0 ? a.b.d.a.a.b(r(), i) : null;
        C();
    }

    @Override // a.b.i.d0
    public void setIcon(Drawable drawable) {
        this.f514e = drawable;
        C();
    }

    @Override // a.b.i.d0
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // a.b.i.d0
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.h) {
            this.i = charSequence;
            if ((this.f511b & 8) != 0) {
                this.f510a.setTitle(charSequence);
            }
        }
    }

    @Override // a.b.i.d0
    public r t(int i, long j) {
        r a2 = a.h.j.m.a(this.f510a);
        a2.a(i == 0 ? 1.0f : 0.0f);
        a2.c(j);
        a aVar = new a(i);
        View view = a2.f924a.get();
        if (view != null) {
            a2.e(view, aVar);
        }
        return a2;
    }

    @Override // a.b.i.d0
    public void u() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // a.b.i.d0
    public boolean v() {
        Toolbar.d dVar = this.f510a.L;
        return (dVar == null || dVar.f1671c == null) ? false : true;
    }

    @Override // a.b.i.d0
    public void w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // a.b.i.d0
    public void x(Drawable drawable) {
        this.f516g = drawable;
        B();
    }

    @Override // a.b.i.d0
    public void y(boolean z) {
        this.f510a.setCollapsible(z);
    }

    @Override // a.b.i.d0
    public void z(int i) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i2 = this.f511b ^ i;
        this.f511b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    A();
                }
                B();
            }
            if ((i2 & 3) != 0) {
                C();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f510a.setTitle(this.i);
                    toolbar = this.f510a;
                    charSequence = this.j;
                } else {
                    charSequence = null;
                    this.f510a.setTitle((CharSequence) null);
                    toolbar = this.f510a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i2 & 16) != 0 && (view = this.f513d) != null) {
                if ((i & 16) != 0) {
                    this.f510a.addView(view);
                } else {
                    this.f510a.removeView(view);
                }
            }
        }
    }
}

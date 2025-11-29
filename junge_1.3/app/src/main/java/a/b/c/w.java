package a.b.c;

import a.b.c.a;
import a.b.h.a;
import a.b.h.f;
import a.b.h.g;
import a.b.h.i.g;
import a.b.i.d0;
import a.h.j.m;
import a.h.j.r;
import a.h.j.s;
import a.h.j.t;
import a.h.j.u;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.junge.algorithmAide.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class w extends a.b.c.a implements ActionBarOverlayLayout.d {

    /* renamed from: a  reason: collision with root package name */
    public Context f103a;

    /* renamed from: b  reason: collision with root package name */
    public Context f104b;

    /* renamed from: c  reason: collision with root package name */
    public ActionBarOverlayLayout f105c;

    /* renamed from: d  reason: collision with root package name */
    public ActionBarContainer f106d;

    /* renamed from: e  reason: collision with root package name */
    public d0 f107e;

    /* renamed from: f  reason: collision with root package name */
    public ActionBarContextView f108f;

    /* renamed from: g  reason: collision with root package name */
    public View f109g;
    public boolean h;
    public d i;
    public a.b.h.a j;
    public a.AbstractC0005a k;
    public boolean l;
    public boolean n;
    public boolean q;
    public boolean r;
    public g t;
    public boolean u;
    public boolean v;
    public static final Interpolator z = new AccelerateInterpolator();
    public static final Interpolator A = new DecelerateInterpolator();
    public ArrayList<a.b> m = new ArrayList<>();
    public int o = 0;
    public boolean p = true;
    public boolean s = true;
    public final s w = new a();
    public final s x = new b();
    public final u y = new c();

    /* loaded from: classes.dex */
    public class a extends t {
        public a() {
        }

        @Override // a.h.j.s
        public void a(View view) {
            View view2;
            w wVar = w.this;
            if (wVar.p && (view2 = wVar.f109g) != null) {
                view2.setTranslationY(0.0f);
                w.this.f106d.setTranslationY(0.0f);
            }
            w.this.f106d.setVisibility(8);
            w.this.f106d.setTransitioning(false);
            w wVar2 = w.this;
            wVar2.t = null;
            a.AbstractC0005a aVar = wVar2.k;
            if (aVar != null) {
                aVar.d(wVar2.j);
                wVar2.j = null;
                wVar2.k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = w.this.f105c;
            if (actionBarOverlayLayout != null) {
                m.u(actionBarOverlayLayout);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends t {
        public b() {
        }

        @Override // a.h.j.s
        public void a(View view) {
            w wVar = w.this;
            wVar.t = null;
            wVar.f106d.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    public class c implements u {
        public c() {
        }
    }

    /* loaded from: classes.dex */
    public class d extends a.b.h.a implements g.a {

        /* renamed from: d  reason: collision with root package name */
        public final Context f113d;

        /* renamed from: e  reason: collision with root package name */
        public final a.b.h.i.g f114e;

        /* renamed from: f  reason: collision with root package name */
        public a.AbstractC0005a f115f;

        /* renamed from: g  reason: collision with root package name */
        public WeakReference<View> f116g;

        public d(Context context, a.AbstractC0005a aVar) {
            this.f113d = context;
            this.f115f = aVar;
            a.b.h.i.g gVar = new a.b.h.i.g(context);
            gVar.l = 1;
            this.f114e = gVar;
            gVar.f247e = this;
        }

        @Override // a.b.h.i.g.a
        public boolean a(a.b.h.i.g gVar, MenuItem menuItem) {
            a.AbstractC0005a aVar = this.f115f;
            if (aVar != null) {
                return aVar.b(this, menuItem);
            }
            return false;
        }

        @Override // a.b.h.i.g.a
        public void b(a.b.h.i.g gVar) {
            if (this.f115f != null) {
                i();
                a.b.i.c cVar = w.this.f108f.f292e;
                if (cVar != null) {
                    cVar.q();
                }
            }
        }

        @Override // a.b.h.a
        public void c() {
            w wVar = w.this;
            if (wVar.i == this) {
                if (!(!wVar.q)) {
                    wVar.j = this;
                    wVar.k = this.f115f;
                } else {
                    this.f115f.d(this);
                }
                this.f115f = null;
                w.this.r(false);
                ActionBarContextView actionBarContextView = w.this.f108f;
                if (actionBarContextView.l == null) {
                    actionBarContextView.h();
                }
                w.this.f107e.o().sendAccessibilityEvent(32);
                w wVar2 = w.this;
                wVar2.f105c.setHideOnContentScrollEnabled(wVar2.v);
                w.this.i = null;
            }
        }

        @Override // a.b.h.a
        public View d() {
            WeakReference<View> weakReference = this.f116g;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // a.b.h.a
        public Menu e() {
            return this.f114e;
        }

        @Override // a.b.h.a
        public MenuInflater f() {
            return new f(this.f113d);
        }

        @Override // a.b.h.a
        public CharSequence g() {
            return w.this.f108f.getSubtitle();
        }

        @Override // a.b.h.a
        public CharSequence h() {
            return w.this.f108f.getTitle();
        }

        @Override // a.b.h.a
        public void i() {
            if (w.this.i == this) {
                this.f114e.z();
                try {
                    this.f115f.a(this, this.f114e);
                } finally {
                    this.f114e.y();
                }
            }
        }

        @Override // a.b.h.a
        public boolean j() {
            return w.this.f108f.s;
        }

        @Override // a.b.h.a
        public void k(View view) {
            w.this.f108f.setCustomView(view);
            this.f116g = new WeakReference<>(view);
        }

        @Override // a.b.h.a
        public void l(int i) {
            w.this.f108f.setSubtitle(w.this.f103a.getResources().getString(i));
        }

        @Override // a.b.h.a
        public void m(CharSequence charSequence) {
            w.this.f108f.setSubtitle(charSequence);
        }

        @Override // a.b.h.a
        public void n(int i) {
            w.this.f108f.setTitle(w.this.f103a.getResources().getString(i));
        }

        @Override // a.b.h.a
        public void o(CharSequence charSequence) {
            w.this.f108f.setTitle(charSequence);
        }

        @Override // a.b.h.a
        public void p(boolean z) {
            this.f157c = z;
            w.this.f108f.setTitleOptional(z);
        }
    }

    public w(Activity activity, boolean z2) {
        new ArrayList();
        View decorView = activity.getWindow().getDecorView();
        s(decorView);
        if (!z2) {
            this.f109g = decorView.findViewById(16908290);
        }
    }

    public w(Dialog dialog) {
        new ArrayList();
        s(dialog.getWindow().getDecorView());
    }

    @Override // a.b.c.a
    public boolean b() {
        d0 d0Var = this.f107e;
        if (d0Var == null || !d0Var.v()) {
            return false;
        }
        this.f107e.collapseActionView();
        return true;
    }

    @Override // a.b.c.a
    public void c(boolean z2) {
        if (z2 != this.l) {
            this.l = z2;
            int size = this.m.size();
            for (int i = 0; i < size; i++) {
                this.m.get(i).a(z2);
            }
        }
    }

    @Override // a.b.c.a
    public int d() {
        return this.f107e.j();
    }

    @Override // a.b.c.a
    public Context e() {
        if (this.f104b == null) {
            TypedValue typedValue = new TypedValue();
            this.f103a.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f104b = new ContextThemeWrapper(this.f103a, i);
            } else {
                this.f104b = this.f103a;
            }
        }
        return this.f104b;
    }

    @Override // a.b.c.a
    public void g(Configuration configuration) {
        t(this.f103a.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
    }

    @Override // a.b.c.a
    public boolean i(int i, KeyEvent keyEvent) {
        a.b.h.i.g gVar;
        d dVar = this.i;
        if (dVar == null || (gVar = dVar.f114e) == null) {
            return false;
        }
        boolean z2 = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z2 = false;
        }
        gVar.setQwertyMode(z2);
        return gVar.performShortcut(i, keyEvent, 0);
    }

    @Override // a.b.c.a
    public void l(boolean z2) {
        if (!this.h) {
            int i = z2 ? 4 : 0;
            int j = this.f107e.j();
            this.h = true;
            this.f107e.z((i & 4) | (j & (-5)));
        }
    }

    @Override // a.b.c.a
    public void m(int i) {
        this.f107e.p(i);
    }

    @Override // a.b.c.a
    public void n(Drawable drawable) {
        this.f107e.x(drawable);
    }

    @Override // a.b.c.a
    public void o(boolean z2) {
        a.b.h.g gVar;
        this.u = z2;
        if (!z2 && (gVar = this.t) != null) {
            gVar.a();
        }
    }

    @Override // a.b.c.a
    public void p(CharSequence charSequence) {
        this.f107e.setWindowTitle(charSequence);
    }

    @Override // a.b.c.a
    public a.b.h.a q(a.AbstractC0005a aVar) {
        d dVar = this.i;
        if (dVar != null) {
            dVar.c();
        }
        this.f105c.setHideOnContentScrollEnabled(false);
        this.f108f.h();
        d dVar2 = new d(this.f108f.getContext(), aVar);
        dVar2.f114e.z();
        try {
            if (!dVar2.f115f.c(dVar2, dVar2.f114e)) {
                return null;
            }
            this.i = dVar2;
            dVar2.i();
            this.f108f.f(dVar2);
            r(true);
            this.f108f.sendAccessibilityEvent(32);
            return dVar2;
        } finally {
            dVar2.f114e.y();
        }
    }

    public void r(boolean z2) {
        r rVar;
        r rVar2;
        if (z2) {
            if (!this.r) {
                this.r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f105c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                u(false);
            }
        } else if (this.r) {
            this.r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f105c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            u(false);
        }
        if (m.m(this.f106d)) {
            if (z2) {
                rVar = this.f107e.t(4, 100L);
                rVar2 = this.f108f.e(0, 200L);
            } else {
                rVar2 = this.f107e.t(0, 200L);
                rVar = this.f108f.e(8, 100L);
            }
            a.b.h.g gVar = new a.b.h.g();
            gVar.f188a.add(rVar);
            View view = rVar.f924a.get();
            long duration = view != null ? view.animate().getDuration() : 0L;
            View view2 = rVar2.f924a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(duration);
            }
            gVar.f188a.add(rVar2);
            gVar.b();
        } else if (z2) {
            this.f107e.k(4);
            this.f108f.setVisibility(0);
        } else {
            this.f107e.k(0);
            this.f108f.setVisibility(8);
        }
    }

    public final void s(View view) {
        d0 d0Var;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        this.f105c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(R.id.action_bar);
        if (findViewById instanceof d0) {
            d0Var = (d0) findViewById;
        } else if (findViewById instanceof Toolbar) {
            d0Var = ((Toolbar) findViewById).getWrapper();
        } else {
            StringBuilder i = b.a.a.a.a.i("Can't make a decor toolbar out of ");
            i.append(findViewById != null ? findViewById.getClass().getSimpleName() : "null");
            throw new IllegalStateException(i.toString());
        }
        this.f107e = d0Var;
        this.f108f = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
        this.f106d = actionBarContainer;
        d0 d0Var2 = this.f107e;
        if (d0Var2 == null || this.f108f == null || actionBarContainer == null) {
            throw new IllegalStateException(w.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f103a = d0Var2.r();
        boolean z2 = (this.f107e.j() & 4) != 0;
        if (z2) {
            this.h = true;
        }
        Context context = this.f103a;
        this.f107e.q((context.getApplicationInfo().targetSdkVersion < 14) || z2);
        t(context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f103a.obtainStyledAttributes(null, a.b.b.f9a, R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f105c;
            if (actionBarOverlayLayout2.i) {
                this.v = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            } else {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            m.y(this.f106d, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void t(boolean z2) {
        this.n = z2;
        if (!z2) {
            this.f107e.n(null);
            this.f106d.setTabContainer(null);
        } else {
            this.f106d.setTabContainer(null);
            this.f107e.n(null);
        }
        boolean z3 = true;
        boolean z4 = this.f107e.s() == 2;
        this.f107e.y(!this.n && z4);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f105c;
        if (this.n || !z4) {
            z3 = false;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z3);
    }

    public final void u(boolean z2) {
        View view;
        int[] iArr;
        View view2;
        View view3;
        int[] iArr2;
        if (this.r || !this.q) {
            if (!this.s) {
                this.s = true;
                a.b.h.g gVar = this.t;
                if (gVar != null) {
                    gVar.a();
                }
                this.f106d.setVisibility(0);
                if (this.o != 0 || (!this.u && !z2)) {
                    this.f106d.setAlpha(1.0f);
                    this.f106d.setTranslationY(0.0f);
                    if (this.p && (view2 = this.f109g) != null) {
                        view2.setTranslationY(0.0f);
                    }
                    this.x.a(null);
                } else {
                    this.f106d.setTranslationY(0.0f);
                    float f2 = -this.f106d.getHeight();
                    if (z2) {
                        this.f106d.getLocationInWindow(new int[]{0, 0});
                        f2 -= iArr2[1];
                    }
                    this.f106d.setTranslationY(f2);
                    a.b.h.g gVar2 = new a.b.h.g();
                    r a2 = m.a(this.f106d);
                    a2.g(0.0f);
                    a2.f(this.y);
                    if (!gVar2.f192e) {
                        gVar2.f188a.add(a2);
                    }
                    if (this.p && (view3 = this.f109g) != null) {
                        view3.setTranslationY(f2);
                        r a3 = m.a(this.f109g);
                        a3.g(0.0f);
                        if (!gVar2.f192e) {
                            gVar2.f188a.add(a3);
                        }
                    }
                    Interpolator interpolator = A;
                    boolean z3 = gVar2.f192e;
                    if (!z3) {
                        gVar2.f190c = interpolator;
                    }
                    if (!z3) {
                        gVar2.f189b = 250L;
                    }
                    s sVar = this.x;
                    if (!z3) {
                        gVar2.f191d = sVar;
                    }
                    this.t = gVar2;
                    gVar2.b();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.f105c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap<View, String> weakHashMap = m.f910a;
                    if (Build.VERSION.SDK_INT >= 20) {
                        actionBarOverlayLayout.requestApplyInsets();
                    } else {
                        actionBarOverlayLayout.requestFitSystemWindows();
                    }
                }
            }
        } else if (this.s) {
            this.s = false;
            a.b.h.g gVar3 = this.t;
            if (gVar3 != null) {
                gVar3.a();
            }
            if (this.o != 0 || (!this.u && !z2)) {
                this.w.a(null);
                return;
            }
            this.f106d.setAlpha(1.0f);
            this.f106d.setTransitioning(true);
            a.b.h.g gVar4 = new a.b.h.g();
            float f3 = -this.f106d.getHeight();
            if (z2) {
                this.f106d.getLocationInWindow(new int[]{0, 0});
                f3 -= iArr[1];
            }
            r a4 = m.a(this.f106d);
            a4.g(f3);
            a4.f(this.y);
            if (!gVar4.f192e) {
                gVar4.f188a.add(a4);
            }
            if (this.p && (view = this.f109g) != null) {
                r a5 = m.a(view);
                a5.g(f3);
                if (!gVar4.f192e) {
                    gVar4.f188a.add(a5);
                }
            }
            Interpolator interpolator2 = z;
            boolean z4 = gVar4.f192e;
            if (!z4) {
                gVar4.f190c = interpolator2;
            }
            if (!z4) {
                gVar4.f189b = 250L;
            }
            s sVar2 = this.w;
            if (!z4) {
                gVar4.f191d = sVar2;
            }
            this.t = gVar4;
            gVar4.b();
        }
    }
}

package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.c.b;
import androidx.appcompat.c.g;
import androidx.appcompat.c.h;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o;
import androidx.core.view.ViewCompat;
import androidx.core.view.i0;
import androidx.core.view.j0;
import androidx.core.view.k0;
import androidx.core.view.l0;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: WindowDecorActionBar.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class m extends ActionBar implements ActionBarOverlayLayout.d {
    private static final String N = "WindowDecorActionBar";
    private static final Interpolator O = new AccelerateInterpolator();
    private static final Interpolator P = new DecelerateInterpolator();
    private static final int Q = -1;
    private static final long R = 100;
    private static final long S = 200;
    private boolean A;
    boolean D;
    boolean E;
    private boolean F;
    h H;
    private boolean I;
    boolean J;
    Context i;
    private Context j;
    private Activity k;
    ActionBarOverlayLayout l;
    ActionBarContainer m;
    o n;
    ActionBarContextView o;
    View p;
    ScrollingTabContainerView q;
    private e s;
    private boolean u;
    d v;
    androidx.appcompat.c.b w;
    b.a x;
    private boolean y;
    private ArrayList<e> r = new ArrayList<>();
    private int t = -1;
    private ArrayList<ActionBar.a> z = new ArrayList<>();
    private int B = 0;
    boolean C = true;
    private boolean G = true;
    final j0 K = new a();
    final j0 L = new b();
    final l0 M = new c();

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    class a extends k0 {
        a() {
        }

        @Override // androidx.core.view.k0, androidx.core.view.j0
        public void b(View view) {
            View view2;
            m mVar = m.this;
            if (mVar.C && (view2 = mVar.p) != null) {
                view2.setTranslationY(0.0f);
                m.this.m.setTranslationY(0.0f);
            }
            m.this.m.setVisibility(8);
            m.this.m.setTransitioning(false);
            m mVar2 = m.this;
            mVar2.H = null;
            mVar2.E();
            ActionBarOverlayLayout actionBarOverlayLayout = m.this.l;
            if (actionBarOverlayLayout != null) {
                ViewCompat.y0(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    class b extends k0 {
        b() {
        }

        @Override // androidx.core.view.k0, androidx.core.view.j0
        public void b(View view) {
            m mVar = m.this;
            mVar.H = null;
            mVar.m.requestLayout();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    class c implements l0 {
        c() {
        }

        @Override // androidx.core.view.l0
        public void a(View view) {
            ((View) m.this.m.getParent()).invalidate();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public class d extends androidx.appcompat.c.b implements f.a {
        private final Context q0;
        private final f r0;
        private b.a s0;
        private WeakReference<View> t0;

        public d(Context context, b.a aVar) {
            this.q0 = context;
            this.s0 = aVar;
            this.r0 = new f(context).d(1);
            this.r0.a(this);
        }

        @Override // androidx.appcompat.c.b
        public void a() {
            m mVar = m.this;
            if (mVar.v == this) {
                if (!m.a(mVar.D, mVar.E, false)) {
                    m mVar2 = m.this;
                    mVar2.w = this;
                    mVar2.x = this.s0;
                } else {
                    this.s0.a(this);
                }
                this.s0 = null;
                m.this.l(false);
                m.this.o.i();
                m.this.n.q().sendAccessibilityEvent(32);
                m mVar3 = m.this;
                mVar3.l.setHideOnContentScrollEnabled(mVar3.J);
                m.this.v = null;
            }
        }

        public void a(f fVar, boolean z) {
        }

        public void a(r rVar) {
        }

        @Override // androidx.appcompat.c.b
        public void b(CharSequence charSequence) {
            m.this.o.setTitle(charSequence);
        }

        @Override // androidx.appcompat.c.b
        public Menu c() {
            return this.r0;
        }

        @Override // androidx.appcompat.c.b
        public MenuInflater d() {
            return new g(this.q0);
        }

        @Override // androidx.appcompat.c.b
        public CharSequence e() {
            return m.this.o.getSubtitle();
        }

        @Override // androidx.appcompat.c.b
        public CharSequence g() {
            return m.this.o.getTitle();
        }

        @Override // androidx.appcompat.c.b
        public void i() {
            if (m.this.v == this) {
                this.r0.t();
                try {
                    this.s0.b(this, this.r0);
                } finally {
                    this.r0.s();
                }
            }
        }

        @Override // androidx.appcompat.c.b
        public boolean j() {
            return m.this.o.j();
        }

        public boolean l() {
            this.r0.t();
            try {
                return this.s0.a(this, this.r0);
            } finally {
                this.r0.s();
            }
        }

        @Override // androidx.appcompat.c.b
        public void b(int i) {
            b(m.this.i.getResources().getString(i));
        }

        @Override // androidx.appcompat.c.b
        public View b() {
            WeakReference<View> weakReference = this.t0;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        public boolean b(r rVar) {
            if (this.s0 == null) {
                return false;
            }
            if (!rVar.hasVisibleItems()) {
                return true;
            }
            new l(m.this.r(), rVar).f();
            return true;
        }

        @Override // androidx.appcompat.c.b
        public void a(View view) {
            m.this.o.setCustomView(view);
            this.t0 = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.c.b
        public void a(CharSequence charSequence) {
            m.this.o.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.c.b
        public void a(int i) {
            a((CharSequence) m.this.i.getResources().getString(i));
        }

        @Override // androidx.appcompat.c.b
        public void a(boolean z) {
            super.a(z);
            m.this.o.setTitleOptional(z);
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            b.a aVar = this.s0;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void a(@NonNull f fVar) {
            if (this.s0 != null) {
                i();
                m.this.o.h();
            }
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public class e extends ActionBar.c {

        /* renamed from: b  reason: collision with root package name */
        private ActionBar.d f117b;

        /* renamed from: c  reason: collision with root package name */
        private Object f118c;

        /* renamed from: d  reason: collision with root package name */
        private Drawable f119d;
        private CharSequence e;
        private CharSequence f;
        private int g = -1;
        private View h;

        public e() {
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c a(Object obj) {
            this.f118c = obj;
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public View b() {
            return this.h;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public Drawable c() {
            return this.f119d;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public int d() {
            return this.g;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public Object e() {
            return this.f118c;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public CharSequence f() {
            return this.e;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public void g() {
            m.this.c(this);
        }

        public ActionBar.d h() {
            return this.f117b;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c a(ActionBar.d dVar) {
            this.f117b = dVar;
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c b(int i) {
            return a(LayoutInflater.from(m.this.r()).inflate(i, (ViewGroup) null));
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c c(int i) {
            return a(androidx.appcompat.a.a.a.c(m.this.i, i));
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c d(int i) {
            return b(m.this.i.getResources().getText(i));
        }

        public void e(int i) {
            this.g = i;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c a(View view) {
            this.h = view;
            int i = this.g;
            if (i >= 0) {
                m.this.q.d(i);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c b(CharSequence charSequence) {
            this.e = charSequence;
            int i = this.g;
            if (i >= 0) {
                m.this.q.d(i);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c a(Drawable drawable) {
            this.f119d = drawable;
            int i = this.g;
            if (i >= 0) {
                m.this.q.d(i);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c a(int i) {
            return a(m.this.i.getResources().getText(i));
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public ActionBar.c a(CharSequence charSequence) {
            this.f = charSequence;
            int i = this.g;
            if (i >= 0) {
                m.this.q.d(i);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.c
        public CharSequence a() {
            return this.f;
        }
    }

    public m(Activity activity, boolean z) {
        this.k = activity;
        View decorView = activity.getWindow().getDecorView();
        c(decorView);
        if (!z) {
            this.p = decorView.findViewById(16908290);
        }
    }

    private void H() {
        if (this.s != null) {
            c((ActionBar.c) null);
        }
        this.r.clear();
        ScrollingTabContainerView scrollingTabContainerView = this.q;
        if (scrollingTabContainerView != null) {
            scrollingTabContainerView.a();
        }
        this.t = -1;
    }

    private void I() {
        if (this.q == null) {
            ScrollingTabContainerView scrollingTabContainerView = new ScrollingTabContainerView(this.i);
            if (this.A) {
                scrollingTabContainerView.setVisibility(0);
                this.n.a(scrollingTabContainerView);
            } else {
                if (m() == 2) {
                    scrollingTabContainerView.setVisibility(0);
                    ActionBarOverlayLayout actionBarOverlayLayout = this.l;
                    if (actionBarOverlayLayout != null) {
                        ViewCompat.y0(actionBarOverlayLayout);
                    }
                } else {
                    scrollingTabContainerView.setVisibility(8);
                }
                this.m.setTabContainer(scrollingTabContainerView);
            }
            this.q = scrollingTabContainerView;
        }
    }

    private void J() {
        if (this.F) {
            this.F = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.l;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            p(false);
        }
    }

    private boolean K() {
        return ViewCompat.q0(this.m);
    }

    private void L() {
        if (!this.F) {
            this.F = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.l;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            p(false);
        }
    }

    static boolean a(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && !z2;
    }

    private o b(View view) {
        if (view instanceof o) {
            return (o) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != null ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void c(View view) {
        this.l = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        ActionBarOverlayLayout actionBarOverlayLayout = this.l;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.n = b(view.findViewById(R.id.action_bar));
        this.o = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
        this.m = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
        o oVar = this.n;
        if (oVar == null || this.o == null || this.m == null) {
            throw new IllegalStateException(m.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.i = oVar.getContext();
        boolean z = (this.n.s() & 4) != 0;
        if (z) {
            this.u = true;
        }
        androidx.appcompat.c.a a2 = androidx.appcompat.c.a.a(this.i);
        j(a2.a() || z);
        o(a2.f());
        TypedArray obtainStyledAttributes = this.i.obtainStyledAttributes(null, R.styleable.ActionBar, R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(R.styleable.ActionBar_hideOnContentScroll, false)) {
            i(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            a(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void o(boolean z) {
        this.A = z;
        if (!this.A) {
            this.n.a((ScrollingTabContainerView) null);
            this.m.setTabContainer(this.q);
        } else {
            this.m.setTabContainer(null);
            this.n.a(this.q);
        }
        boolean z2 = true;
        boolean z3 = m() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.q;
        if (scrollingTabContainerView != null) {
            if (z3) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.l;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.y0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.n.b(!this.A && z3);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.l;
        if (this.A || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void B() {
        H();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean C() {
        ViewGroup q = this.n.q();
        if (q == null || q.hasFocus()) {
            return false;
        }
        q.requestFocus();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void D() {
        if (this.D) {
            this.D = false;
            p(false);
        }
    }

    void E() {
        b.a aVar = this.x;
        if (aVar != null) {
            aVar.a(this.w);
            this.w = null;
            this.x = null;
        }
    }

    public boolean F() {
        return this.n.d();
    }

    public boolean G() {
        return this.n.f();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(float f) {
        ViewCompat.b(this.m, f);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void d(int i) {
        a(LayoutInflater.from(r()).inflate(i, this.n.q(), false));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void e(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void e(boolean z) {
        a(z ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void f(boolean z) {
        a(z ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void g(boolean z) {
        a(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean z) {
        a(z ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.ActionBar
    public float i() {
        return ViewCompat.s(this.m);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void j(boolean z) {
        this.n.a(z);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void k(boolean z) {
        h hVar;
        this.I = z;
        if (!z && (hVar = this.H) != null) {
            hVar.a();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l(int i) {
        int p = this.n.p();
        if (p == 1) {
            this.n.c(i);
        } else if (p == 2) {
            c(this.r.get(i));
        } else {
            throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void m(int i) {
        b(this.i.getString(i));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void n(int i) {
        c(this.i.getString(i));
    }

    @Override // androidx.appcompat.app.ActionBar
    public CharSequence p() {
        return this.n.r();
    }

    @Override // androidx.appcompat.app.ActionBar
    public int q() {
        return this.r.size();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context r() {
        if (this.j == null) {
            TypedValue typedValue = new TypedValue();
            this.i.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.j = new ContextThemeWrapper(this.i, i);
            } else {
                this.j = this.i;
            }
        }
        return this.j;
    }

    @Override // androidx.appcompat.app.ActionBar
    public CharSequence s() {
        return this.n.getTitle();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void t() {
        if (!this.D) {
            this.D = true;
            p(false);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean v() {
        return this.l.k();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean w() {
        int j = j();
        return this.G && (j == 0 || k() < j);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean x() {
        o oVar = this.n;
        return oVar != null && oVar.m();
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionBar.c y() {
        return new e();
    }

    private void p(boolean z) {
        if (a(this.D, this.E, this.F)) {
            if (!this.G) {
                this.G = true;
                n(z);
            }
        } else if (this.G) {
            this.G = false;
            m(z);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(Configuration configuration) {
        o(androidx.appcompat.c.a.a(this.i).f());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void e(int i) {
        if ((i & 4) != 0) {
            this.u = true;
        }
        this.n.b(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void f(Drawable drawable) {
        this.m.setStackedBackground(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public View g() {
        return this.n.k();
    }

    @Override // androidx.appcompat.app.ActionBar
    public int h() {
        return this.n.s();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void i(boolean z) {
        if (!z || this.l.l()) {
            this.J = z;
            this.l.setHideOnContentScrollEnabled(z);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    @Override // androidx.appcompat.app.ActionBar
    public int j() {
        return this.m.getHeight();
    }

    @Override // androidx.appcompat.app.ActionBar
    public int m() {
        return this.n.p();
    }

    public void n(boolean z) {
        View view;
        View view2;
        int[] iArr;
        h hVar = this.H;
        if (hVar != null) {
            hVar.a();
        }
        this.m.setVisibility(0);
        if (this.B != 0 || (!this.I && !z)) {
            this.m.setAlpha(1.0f);
            this.m.setTranslationY(0.0f);
            if (this.C && (view = this.p) != null) {
                view.setTranslationY(0.0f);
            }
            this.L.b(null);
        } else {
            this.m.setTranslationY(0.0f);
            float f = -this.m.getHeight();
            if (z) {
                this.m.getLocationInWindow(new int[]{0, 0});
                f -= iArr[1];
            }
            this.m.setTranslationY(f);
            h hVar2 = new h();
            i0 o = ViewCompat.a(this.m).o(0.0f);
            o.a(this.M);
            hVar2.a(o);
            if (this.C && (view2 = this.p) != null) {
                view2.setTranslationY(f);
                hVar2.a(ViewCompat.a(this.p).o(0.0f));
            }
            hVar2.a(P);
            hVar2.a(250L);
            hVar2.a(this.L);
            this.H = hVar2;
            hVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.l;
        if (actionBarOverlayLayout != null) {
            ViewCompat.y0(actionBarOverlayLayout);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a(int i) {
        this.B = i;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void f(int i) {
        if (i == 0 || this.l.l()) {
            this.l.setActionBarHideOffset(i);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void g(int i) {
        this.n.g(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(int i) {
        this.n.f(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void j(int i) {
        this.n.setLogo(i);
    }

    public void m(boolean z) {
        View view;
        int[] iArr;
        h hVar = this.H;
        if (hVar != null) {
            hVar.a();
        }
        if (this.B != 0 || (!this.I && !z)) {
            this.K.b(null);
            return;
        }
        this.m.setAlpha(1.0f);
        this.m.setTransitioning(true);
        h hVar2 = new h();
        float f = -this.m.getHeight();
        if (z) {
            this.m.getLocationInWindow(new int[]{0, 0});
            f -= iArr[1];
        }
        i0 o = ViewCompat.a(this.m).o(f);
        o.a(this.M);
        hVar2.a(o);
        if (this.C && (view = this.p) != null) {
            hVar2.a(ViewCompat.a(view).o(f));
        }
        hVar2.a(O);
        hVar2.a(250L);
        hVar2.a(this.K);
        this.H = hVar2;
        hVar2.c();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(ActionBar.a aVar) {
        this.z.add(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void d(boolean z) {
        a(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int k() {
        return this.l.getActionBarHideOffset();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(int i, int i2) {
        int s = this.n.s();
        if ((i2 & 4) != 0) {
            this.u = true;
        }
        this.n.b((i & i2) | ((~i2) & s));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void d(CharSequence charSequence) {
        this.n.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void k(int i) {
        ActionBarOverlayLayout actionBarOverlayLayout;
        int p = this.n.p();
        if (p == 2) {
            this.t = n();
            c((ActionBar.c) null);
            this.q.setVisibility(8);
        }
        if (!(p == i || this.A || (actionBarOverlayLayout = this.l) == null)) {
            ViewCompat.y0(actionBarOverlayLayout);
        }
        this.n.e(i);
        boolean z = false;
        if (i == 2) {
            I();
            this.q.setVisibility(0);
            int i2 = this.t;
            if (i2 != -1) {
                l(i2);
                this.t = -1;
            }
        }
        this.n.b(i == 2 && !this.A);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.l;
        if (i == 2 && !this.A) {
            z = true;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z);
    }

    public void l(boolean z) {
        i0 i0Var;
        i0 i0Var2;
        if (z) {
            L();
        } else {
            J();
        }
        if (K()) {
            if (z) {
                i0Var = this.n.a(4, R);
                i0Var2 = this.o.a(0, S);
            } else {
                i0Var2 = this.n.a(0, S);
                i0Var = this.o.a(8, R);
            }
            h hVar = new h();
            hVar.a(i0Var, i0Var2);
            hVar.c();
        } else if (z) {
            this.n.setVisibility(4);
            this.o.setVisibility(0);
        } else {
            this.n.setVisibility(0);
            this.o.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        h hVar = this.H;
        if (hVar != null) {
            hVar.a();
            this.H = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean f() {
        o oVar = this.n;
        if (oVar == null || !oVar.l()) {
            return false;
        }
        this.n.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void i(int i) {
        this.n.setIcon(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void b(ActionBar.a aVar) {
        this.z.remove(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(Drawable drawable) {
        this.m.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void b(boolean z) {
        if (z != this.y) {
            this.y = z;
            int size = this.z.size();
            for (int i = 0; i < size; i++) {
                this.z.get(i).a(z);
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public androidx.appcompat.c.b a(b.a aVar) {
        d dVar = this.v;
        if (dVar != null) {
            dVar.a();
        }
        this.l.setHideOnContentScrollEnabled(false);
        this.o.k();
        d dVar2 = new d(this.o.getContext(), aVar);
        if (!dVar2.l()) {
            return null;
        }
        this.v = dVar2;
        dVar2.i();
        this.o.a(dVar2);
        l(true);
        this.o.sendAccessibilityEvent(32);
        return dVar2;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void d(Drawable drawable) {
        this.n.b(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void b(CharSequence charSequence) {
        this.n.b(charSequence);
    }

    private void b(ActionBar.c cVar, int i) {
        e eVar = (e) cVar;
        if (eVar.h() != null) {
            eVar.e(i);
            this.r.add(i, eVar);
            int size = this.r.size();
            while (true) {
                i++;
                if (i < size) {
                    this.r.get(i).e(i);
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException("Action Bar Tab must have a Callback");
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionBar.c o() {
        return this.s;
    }

    public m(Dialog dialog) {
        c(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.app.ActionBar
    public int l() {
        int p = this.n.p();
        if (p == 1) {
            return this.n.v();
        }
        if (p != 2) {
            return 0;
        }
        return this.r.size();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(ActionBar.c cVar) {
        a(cVar, this.r.isEmpty());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void b(ActionBar.c cVar) {
        c(cVar.d());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(ActionBar.c cVar, int i) {
        a(cVar, i, this.r.isEmpty());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void b(Drawable drawable) {
        this.n.d(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void c(CharSequence charSequence) {
        this.n.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(ActionBar.c cVar, boolean z) {
        I();
        this.q.a(cVar, z);
        b(cVar, this.r.size());
        if (z) {
            c(cVar);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionBar.c b(int i) {
        return this.r.get(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void c(int i) {
        if (this.q != null) {
            e eVar = this.s;
            int d2 = eVar != null ? eVar.d() : this.t;
            this.q.c(i);
            e remove = this.r.remove(i);
            if (remove != null) {
                remove.e(-1);
            }
            int size = this.r.size();
            for (int i2 = i; i2 < size; i2++) {
                this.r.get(i2).e(i2);
            }
            if (d2 == i) {
                c(this.r.isEmpty() ? null : this.r.get(Math.max(0, i - 1)));
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(ActionBar.c cVar, int i, boolean z) {
        I();
        this.q.a(cVar, i, z);
        b(cVar, i);
        if (z) {
            c(cVar);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public m(View view) {
        c(view);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a(boolean z) {
        this.C = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.E) {
            this.E = false;
            p(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void c(ActionBar.c cVar) {
        int i = -1;
        if (m() != 2) {
            if (cVar != null) {
                i = cVar.d();
            }
            this.t = i;
            return;
        }
        androidx.fragment.app.m j = (!(this.k instanceof FragmentActivity) || this.n.q().isInEditMode()) ? null : ((FragmentActivity) this.k).getSupportFragmentManager().a().j();
        e eVar = this.s;
        if (eVar != cVar) {
            ScrollingTabContainerView scrollingTabContainerView = this.q;
            if (cVar != null) {
                i = cVar.d();
            }
            scrollingTabContainerView.setTabSelected(i);
            e eVar2 = this.s;
            if (eVar2 != null) {
                eVar2.h().b(this.s, j);
            }
            this.s = (e) cVar;
            e eVar3 = this.s;
            if (eVar3 != null) {
                eVar3.h().a(this.s, j);
            }
        } else if (eVar != null) {
            eVar.h().c(this.s, j);
            this.q.a(cVar.d());
        }
        if (j != null && !j.l()) {
            j.f();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public int n() {
        e eVar;
        int p = this.n.p();
        if (p == 1) {
            return this.n.t();
        }
        if (p == 2 && (eVar = this.s) != null) {
            return eVar.d();
        }
        return -1;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(CharSequence charSequence) {
        this.n.a(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(View view) {
        this.n.a(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(View view, ActionBar.LayoutParams layoutParams) {
        view.setLayoutParams(layoutParams);
        this.n.a(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a(SpinnerAdapter spinnerAdapter, ActionBar.b bVar) {
        this.n.a(spinnerAdapter, new h(bVar));
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean a(int i, KeyEvent keyEvent) {
        Menu c2;
        d dVar = this.v;
        if (dVar == null || (c2 = dVar.c()) == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        c2.setQwertyMode(z);
        return c2.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c() {
        if (!this.E) {
            this.E = true;
            p(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void c(Drawable drawable) {
        this.n.setIcon(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void c(boolean z) {
        if (!this.u) {
            d(z);
        }
    }
}

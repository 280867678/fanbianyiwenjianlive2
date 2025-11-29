package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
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
import androidx.appcompat.app.AbstractC0061a;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.widget.AbstractC0267q;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p006b.p007a.C0871a;
import p006b.p007a.C0876f;
import p006b.p007a.C0880j;
import p006b.p007a.p014o.AbstractC0902b;
import p006b.p007a.p014o.C0901a;
import p006b.p007a.p014o.C0909g;
import p006b.p007a.p014o.C0912h;
import p006b.p028g.p038l.AbstractC1100b0;
import p006b.p028g.p038l.AbstractC1108d0;
import p006b.p028g.p038l.C1093a0;
import p006b.p028g.p038l.C1102c0;
import p006b.p028g.p038l.C1158w;

/* renamed from: androidx.appcompat.app.l */
/* loaded from: classes.dex */
public class C0107l extends AbstractC0061a implements ActionBarOverlayLayout.AbstractC0156d {

    /* renamed from: a */
    private static final Interpolator f377a = new AccelerateInterpolator();

    /* renamed from: b */
    private static final Interpolator f378b = new DecelerateInterpolator();

    /* renamed from: A */
    C0912h f379A;

    /* renamed from: B */
    private boolean f380B;

    /* renamed from: C */
    boolean f381C;

    /* renamed from: c */
    Context f385c;

    /* renamed from: d */
    private Context f386d;

    /* renamed from: e */
    private Activity f387e;

    /* renamed from: f */
    ActionBarOverlayLayout f388f;

    /* renamed from: g */
    ActionBarContainer f389g;

    /* renamed from: h */
    AbstractC0267q f390h;

    /* renamed from: i */
    ActionBarContextView f391i;

    /* renamed from: j */
    View f392j;

    /* renamed from: k */
    ScrollingTabContainerView f393k;

    /* renamed from: n */
    private boolean f396n;

    /* renamed from: o */
    C0111d f397o;

    /* renamed from: p */
    AbstractC0902b f398p;

    /* renamed from: q */
    AbstractC0902b.AbstractC0903a f399q;

    /* renamed from: r */
    private boolean f400r;

    /* renamed from: t */
    private boolean f402t;

    /* renamed from: w */
    boolean f405w;

    /* renamed from: x */
    boolean f406x;

    /* renamed from: y */
    private boolean f407y;

    /* renamed from: l */
    private ArrayList<?> f394l = new ArrayList<>();

    /* renamed from: m */
    private int f395m = -1;

    /* renamed from: s */
    private ArrayList<AbstractC0061a.AbstractC0063b> f401s = new ArrayList<>();

    /* renamed from: u */
    private int f403u = 0;

    /* renamed from: v */
    boolean f404v = true;

    /* renamed from: z */
    private boolean f408z = true;

    /* renamed from: D */
    final AbstractC1100b0 f382D = new C0108a();

    /* renamed from: E */
    final AbstractC1100b0 f383E = new C0109b();

    /* renamed from: F */
    final AbstractC1108d0 f384F = new C0110c();

    /* renamed from: androidx.appcompat.app.l$a */
    /* loaded from: classes.dex */
    class C0108a extends C1102c0 {
        C0108a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: b */
        public void mo22856b(View view) {
            View view2;
            C0107l c0107l = C0107l.this;
            if (c0107l.f404v && (view2 = c0107l.f392j) != null) {
                view2.setTranslationY(0.0f);
                C0107l.this.f389g.setTranslationY(0.0f);
            }
            C0107l.this.f389g.setVisibility(8);
            C0107l.this.f389g.setTransitioning(false);
            C0107l c0107l2 = C0107l.this;
            c0107l2.f379A = null;
            c0107l2.m27300A();
            ActionBarOverlayLayout actionBarOverlayLayout = C0107l.this.f388f;
            if (actionBarOverlayLayout != null) {
                C1158w.m22580k0(actionBarOverlayLayout);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.l$b */
    /* loaded from: classes.dex */
    class C0109b extends C1102c0 {
        C0109b() {
        }

        @Override // p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: b */
        public void mo22856b(View view) {
            C0107l c0107l = C0107l.this;
            c0107l.f379A = null;
            c0107l.f389g.requestLayout();
        }
    }

    /* renamed from: androidx.appcompat.app.l$c */
    /* loaded from: classes.dex */
    class C0110c implements AbstractC1108d0 {
        C0110c() {
        }

        @Override // p006b.p028g.p038l.AbstractC1108d0
        /* renamed from: a */
        public void mo22844a(View view) {
            ((View) C0107l.this.f389g.getParent()).invalidate();
        }
    }

    /* renamed from: androidx.appcompat.app.l$d */
    /* loaded from: classes.dex */
    public class C0111d extends AbstractC0902b implements C0126g.AbstractC0127a {

        /* renamed from: c */
        private final Context f412c;

        /* renamed from: d */
        private final C0126g f413d;

        /* renamed from: e */
        private AbstractC0902b.AbstractC0903a f414e;

        /* renamed from: f */
        private WeakReference<View> f415f;

        public C0111d(Context context, AbstractC0902b.AbstractC0903a abstractC0903a) {
            this.f412c = context;
            this.f414e = abstractC0903a;
            C0126g m27212W = new C0126g(context).m27212W(1);
            this.f413d = m27212W;
            m27212W.mo27116V(this);
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: a */
        public boolean mo10181a(C0126g c0126g, MenuItem menuItem) {
            AbstractC0902b.AbstractC0903a abstractC0903a = this.f414e;
            if (abstractC0903a != null) {
                return abstractC0903a.mo23681d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: b */
        public void mo10180b(C0126g c0126g) {
            if (this.f414e == null) {
                return;
            }
            mo23692k();
            C0107l.this.f391i.m27103l();
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: c */
        public void mo23698c() {
            C0107l c0107l = C0107l.this;
            if (c0107l.f397o != this) {
                return;
            }
            if (!C0107l.m27270z(c0107l.f405w, c0107l.f406x, false)) {
                C0107l c0107l2 = C0107l.this;
                c0107l2.f398p = this;
                c0107l2.f399q = this.f414e;
            } else {
                this.f414e.mo23684a(this);
            }
            this.f414e = null;
            C0107l.this.m27271y(false);
            C0107l.this.f391i.m27108g();
            C0107l.this.f390h.mo26586s().sendAccessibilityEvent(32);
            C0107l c0107l3 = C0107l.this;
            c0107l3.f388f.setHideOnContentScrollEnabled(c0107l3.f381C);
            C0107l.this.f397o = null;
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: d */
        public View mo23697d() {
            WeakReference<View> weakReference = this.f415f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: e */
        public Menu mo23696e() {
            return this.f413d;
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: f */
        public MenuInflater mo23695f() {
            return new C0909g(this.f412c);
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: g */
        public CharSequence mo23694g() {
            return C0107l.this.f391i.getSubtitle();
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: i */
        public CharSequence mo23693i() {
            return C0107l.this.f391i.getTitle();
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: k */
        public void mo23692k() {
            if (C0107l.this.f397o != this) {
                return;
            }
            this.f413d.m27196h0();
            try {
                this.f414e.mo23682c(this, this.f413d);
            } finally {
                this.f413d.m27197g0();
            }
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: l */
        public boolean mo23691l() {
            return C0107l.this.f391i.m27105j();
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: m */
        public void mo23690m(View view) {
            C0107l.this.f391i.setCustomView(view);
            this.f415f = new WeakReference<>(view);
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: n */
        public void mo23689n(int i) {
            mo23688o(C0107l.this.f385c.getResources().getString(i));
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: o */
        public void mo23688o(CharSequence charSequence) {
            C0107l.this.f391i.setSubtitle(charSequence);
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: q */
        public void mo23687q(int i) {
            mo23686r(C0107l.this.f385c.getResources().getString(i));
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: r */
        public void mo23686r(CharSequence charSequence) {
            C0107l.this.f391i.setTitle(charSequence);
        }

        @Override // p006b.p007a.p014o.AbstractC0902b
        /* renamed from: s */
        public void mo23685s(boolean z) {
            super.mo23685s(z);
            C0107l.this.f391i.setTitleOptional(z);
        }

        /* renamed from: t */
        public boolean m27269t() {
            this.f413d.m27196h0();
            try {
                return this.f414e.mo23683b(this, this.f413d);
            } finally {
                this.f413d.m27197g0();
            }
        }
    }

    public C0107l(Activity activity, boolean z) {
        this.f387e = activity;
        View decorView = activity.getWindow().getDecorView();
        m27294G(decorView);
        if (!z) {
            this.f392j = decorView.findViewById(16908290);
        }
    }

    public C0107l(Dialog dialog) {
        m27294G(dialog.getWindow().getDecorView());
    }

    /* renamed from: D */
    private AbstractC0267q m27297D(View view) {
        if (view instanceof AbstractC0267q) {
            return (AbstractC0267q) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != null ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: F */
    private void m27295F() {
        if (this.f407y) {
            this.f407y = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m27285P(false);
        }
    }

    /* renamed from: G */
    private void m27294G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(C0876f.f4347q);
        this.f388f = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f390h = m27297D(view.findViewById(C0876f.f4331a));
        this.f391i = (ActionBarContextView) view.findViewById(C0876f.f4336f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(C0876f.f4333c);
        this.f389g = actionBarContainer;
        AbstractC0267q abstractC0267q = this.f390h;
        if (abstractC0267q == null || this.f391i == null || actionBarContainer == null) {
            throw new IllegalStateException(C0107l.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f385c = abstractC0267q.mo26600e();
        boolean z = (this.f390h.mo26584u() & 4) != 0;
        if (z) {
            this.f396n = true;
        }
        C0901a m23715b = C0901a.m23715b(this.f385c);
        m27288M(m23715b.m23716a() || z);
        m27290K(m23715b.m23710g());
        TypedArray obtainStyledAttributes = this.f385c.obtainStyledAttributes(null, C0880j.f4528a, C0871a.f4218c, 0);
        if (obtainStyledAttributes.getBoolean(C0880j.f4579k, false)) {
            m27289L(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0880j.f4569i, 0);
        if (dimensionPixelSize != 0) {
            m27291J(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: K */
    private void m27290K(boolean z) {
        this.f402t = z;
        if (!z) {
            this.f390h.mo26595j(null);
            this.f389g.setTabContainer(this.f393k);
        } else {
            this.f389g.setTabContainer(null);
            this.f390h.mo26595j(this.f393k);
        }
        boolean z2 = true;
        boolean z3 = m27296E() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f393k;
        if (scrollingTabContainerView != null) {
            if (z3) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
                if (actionBarOverlayLayout != null) {
                    C1158w.m22580k0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f390h.mo26581x(!this.f402t && z3);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f388f;
        if (this.f402t || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z2);
    }

    /* renamed from: N */
    private boolean m27287N() {
        return C1158w.m22610S(this.f389g);
    }

    /* renamed from: O */
    private void m27286O() {
        if (!this.f407y) {
            this.f407y = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            m27285P(false);
        }
    }

    /* renamed from: P */
    private void m27285P(boolean z) {
        if (m27270z(this.f405w, this.f406x, this.f407y)) {
            if (this.f408z) {
                return;
            }
            this.f408z = true;
            m27298C(z);
        } else if (!this.f408z) {
        } else {
            this.f408z = false;
            m27299B(z);
        }
    }

    /* renamed from: z */
    static boolean m27270z(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && !z2;
    }

    /* renamed from: A */
    void m27300A() {
        AbstractC0902b.AbstractC0903a abstractC0903a = this.f399q;
        if (abstractC0903a != null) {
            abstractC0903a.mo23684a(this.f398p);
            this.f398p = null;
            this.f399q = null;
        }
    }

    /* renamed from: B */
    public void m27299B(boolean z) {
        View view;
        int[] iArr;
        C0912h c0912h = this.f379A;
        if (c0912h != null) {
            c0912h.m23666a();
        }
        if (this.f403u != 0 || (!this.f380B && !z)) {
            this.f382D.mo22856b(null);
            return;
        }
        this.f389g.setAlpha(1.0f);
        this.f389g.setTransitioning(true);
        C0912h c0912h2 = new C0912h();
        float f = -this.f389g.getHeight();
        if (z) {
            this.f389g.getLocationInWindow(new int[]{0, 0});
            f -= iArr[1];
        }
        C1093a0 m22870k = C1158w.m22595d(this.f389g).m22870k(f);
        m22870k.m22872i(this.f384F);
        c0912h2.m23664c(m22870k);
        if (this.f404v && (view = this.f392j) != null) {
            c0912h2.m23664c(C1158w.m22595d(view).m22870k(f));
        }
        c0912h2.m23661f(f377a);
        c0912h2.m23662e(250L);
        c0912h2.m23660g(this.f382D);
        this.f379A = c0912h2;
        c0912h2.m23659h();
    }

    /* renamed from: C */
    public void m27298C(boolean z) {
        View view;
        View view2;
        int[] iArr;
        C0912h c0912h = this.f379A;
        if (c0912h != null) {
            c0912h.m23666a();
        }
        this.f389g.setVisibility(0);
        if (this.f403u != 0 || (!this.f380B && !z)) {
            this.f389g.setAlpha(1.0f);
            this.f389g.setTranslationY(0.0f);
            if (this.f404v && (view = this.f392j) != null) {
                view.setTranslationY(0.0f);
            }
            this.f383E.mo22856b(null);
        } else {
            this.f389g.setTranslationY(0.0f);
            float f = -this.f389g.getHeight();
            if (z) {
                this.f389g.getLocationInWindow(new int[]{0, 0});
                f -= iArr[1];
            }
            this.f389g.setTranslationY(f);
            C0912h c0912h2 = new C0912h();
            C1093a0 m22870k = C1158w.m22595d(this.f389g).m22870k(0.0f);
            m22870k.m22872i(this.f384F);
            c0912h2.m23664c(m22870k);
            if (this.f404v && (view2 = this.f392j) != null) {
                view2.setTranslationY(f);
                c0912h2.m23664c(C1158w.m22595d(this.f392j).m22870k(0.0f));
            }
            c0912h2.m23661f(f378b);
            c0912h2.m23662e(250L);
            c0912h2.m23660g(this.f383E);
            this.f379A = c0912h2;
            c0912h2.m23659h();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
        if (actionBarOverlayLayout != null) {
            C1158w.m22580k0(actionBarOverlayLayout);
        }
    }

    /* renamed from: E */
    public int m27296E() {
        return this.f390h.mo26590o();
    }

    /* renamed from: H */
    public void m27293H(boolean z) {
        m27292I(z ? 4 : 0, 4);
    }

    /* renamed from: I */
    public void m27292I(int i, int i2) {
        int mo26584u = this.f390h.mo26584u();
        if ((i2 & 4) != 0) {
            this.f396n = true;
        }
        this.f390h.mo26593l((i & i2) | ((~i2) & mo26584u));
    }

    /* renamed from: J */
    public void m27291J(float f) {
        C1158w.m22558v0(this.f389g, f);
    }

    /* renamed from: L */
    public void m27289L(boolean z) {
        if (!z || this.f388f.m27093w()) {
            this.f381C = z;
            this.f388f.setHideOnContentScrollEnabled(z);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    /* renamed from: M */
    public void m27288M(boolean z) {
        this.f390h.mo26585t(z);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: a */
    public void mo27089a() {
        if (this.f406x) {
            this.f406x = false;
            m27285P(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: b */
    public void mo27088b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: c */
    public void mo27087c(boolean z) {
        this.f404v = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: d */
    public void mo27086d() {
        if (!this.f406x) {
            this.f406x = true;
            m27285P(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: e */
    public void mo27085e() {
        C0912h c0912h = this.f379A;
        if (c0912h != null) {
            c0912h.m23666a();
            this.f379A = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: f */
    public void mo27084f(int i) {
        this.f403u = i;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: h */
    public boolean mo27284h() {
        AbstractC0267q abstractC0267q = this.f390h;
        if (abstractC0267q == null || !abstractC0267q.mo26594k()) {
            return false;
        }
        this.f390h.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: i */
    public void mo27283i(boolean z) {
        if (z == this.f400r) {
            return;
        }
        this.f400r = z;
        int size = this.f401s.size();
        for (int i = 0; i < size; i++) {
            this.f401s.get(i).m27473a(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: j */
    public int mo27282j() {
        return this.f390h.mo26584u();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: k */
    public Context mo27281k() {
        if (this.f386d == null) {
            TypedValue typedValue = new TypedValue();
            this.f385c.getTheme().resolveAttribute(C0871a.f4223h, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f386d = new ContextThemeWrapper(this.f385c, i);
            } else {
                this.f386d = this.f385c;
            }
        }
        return this.f386d;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: l */
    public void mo27280l() {
        if (!this.f405w) {
            this.f405w = true;
            m27285P(false);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: n */
    public void mo27279n(Configuration configuration) {
        m27290K(C0901a.m23715b(this.f385c).m23710g());
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: p */
    public boolean mo27278p(int i, KeyEvent keyEvent) {
        Menu mo23696e;
        C0111d c0111d = this.f397o;
        if (c0111d == null || (mo23696e = c0111d.mo23696e()) == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        mo23696e.setQwertyMode(z);
        return mo23696e.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: s */
    public void mo27277s(boolean z) {
        if (!this.f396n) {
            m27293H(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: t */
    public void mo27276t(boolean z) {
        m27292I(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: u */
    public void mo27275u(boolean z) {
        C0912h c0912h;
        this.f380B = z;
        if (z || (c0912h = this.f379A) == null) {
            return;
        }
        c0912h.m23666a();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: v */
    public void mo27274v(CharSequence charSequence) {
        this.f390h.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: w */
    public void mo27273w() {
        if (this.f405w) {
            this.f405w = false;
            m27285P(false);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: x */
    public AbstractC0902b mo27272x(AbstractC0902b.AbstractC0903a abstractC0903a) {
        C0111d c0111d = this.f397o;
        if (c0111d != null) {
            c0111d.mo23698c();
        }
        this.f388f.setHideOnContentScrollEnabled(false);
        this.f391i.m27104k();
        C0111d c0111d2 = new C0111d(this.f391i.getContext(), abstractC0903a);
        if (c0111d2.m27269t()) {
            this.f397o = c0111d2;
            c0111d2.mo23692k();
            this.f391i.m27107h(c0111d2);
            m27271y(true);
            this.f391i.sendAccessibilityEvent(32);
            return c0111d2;
        }
        return null;
    }

    /* renamed from: y */
    public void m27271y(boolean z) {
        C1093a0 mo26589p;
        C1093a0 mo26853f;
        if (z) {
            m27286O();
        } else {
            m27295F();
        }
        if (!m27287N()) {
            if (z) {
                this.f390h.mo26587r(4);
                this.f391i.setVisibility(0);
                return;
            }
            this.f390h.mo26587r(0);
            this.f391i.setVisibility(8);
            return;
        }
        if (z) {
            mo26853f = this.f390h.mo26589p(4, 100L);
            mo26589p = this.f391i.mo26853f(0, 200L);
        } else {
            mo26589p = this.f390h.mo26589p(0, 200L);
            mo26853f = this.f391i.mo26853f(8, 100L);
        }
        C0912h c0912h = new C0912h();
        c0912h.m23663d(mo26853f, mo26589p);
        c0912h.m23659h();
    }
}

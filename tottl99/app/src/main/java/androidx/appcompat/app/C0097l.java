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
import androidx.appcompat.app.AbstractC0051a;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.widget.AbstractC0256q;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p006b.p007a.C0845a;
import p006b.p007a.C0850f;
import p006b.p007a.C0854j;
import p006b.p007a.p014o.AbstractC0876b;
import p006b.p007a.p014o.C0875a;
import p006b.p007a.p014o.C0883g;
import p006b.p007a.p014o.C0886h;
import p006b.p028g.p038l.AbstractC1074b0;
import p006b.p028g.p038l.AbstractC1082d0;
import p006b.p028g.p038l.C1067a0;
import p006b.p028g.p038l.C1076c0;
import p006b.p028g.p038l.C1132w;

/* renamed from: androidx.appcompat.app.l */
/* loaded from: classes.dex */
public class C0097l extends AbstractC0051a implements ActionBarOverlayLayout.AbstractC0146d {

    /* renamed from: a */
    private static final Interpolator f377a = new AccelerateInterpolator();

    /* renamed from: b */
    private static final Interpolator f378b = new DecelerateInterpolator();

    /* renamed from: A */
    C0886h f379A;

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
    AbstractC0256q f390h;

    /* renamed from: i */
    ActionBarContextView f391i;

    /* renamed from: j */
    View f392j;

    /* renamed from: k */
    ScrollingTabContainerView f393k;

    /* renamed from: n */
    private boolean f396n;

    /* renamed from: o */
    C0101d f397o;

    /* renamed from: p */
    AbstractC0876b f398p;

    /* renamed from: q */
    AbstractC0876b.AbstractC0877a f399q;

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
    private ArrayList<AbstractC0051a.AbstractC0053b> f401s = new ArrayList<>();

    /* renamed from: u */
    private int f403u = 0;

    /* renamed from: v */
    boolean f404v = true;

    /* renamed from: z */
    private boolean f408z = true;

    /* renamed from: D */
    final AbstractC1074b0 f382D = new C0098a();

    /* renamed from: E */
    final AbstractC1074b0 f383E = new C0099b();

    /* renamed from: F */
    final AbstractC1082d0 f384F = new C0100c();

    /* renamed from: androidx.appcompat.app.l$a */
    /* loaded from: classes.dex */
    class C0098a extends C1076c0 {
        C0098a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: b */
        public void mo337b(View view) {
            View view2;
            C0097l c0097l = C0097l.this;
            if (c0097l.f404v && (view2 = c0097l.f392j) != null) {
                view2.setTranslationY(0.0f);
                C0097l.this.f389g.setTranslationY(0.0f);
            }
            C0097l.this.f389g.setVisibility(8);
            C0097l.this.f389g.setTransitioning(false);
            C0097l c0097l2 = C0097l.this;
            c0097l2.f379A = null;
            c0097l2.mo408A();
            ActionBarOverlayLayout actionBarOverlayLayout = C0097l.this.f388f;
            if (actionBarOverlayLayout != null) {
                C1132w.m6313k0(actionBarOverlayLayout);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.l$b */
    /* loaded from: classes.dex */
    class C0099b extends C1076c0 {
        C0099b() {
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: b */
        public void mo337b(View view) {
            C0097l c0097l = C0097l.this;
            c0097l.f379A = null;
            c0097l.f389g.requestLayout();
        }
    }

    /* renamed from: androidx.appcompat.app.l$c */
    /* loaded from: classes.dex */
    class C0100c implements AbstractC1082d0 {
        C0100c() {
        }

        @Override // p006b.p028g.p038l.AbstractC1082d0
        /* renamed from: a */
        public void mo424a(View view) {
            ((View) C0097l.this.f389g.getParent()).invalidate();
        }
    }

    /* renamed from: androidx.appcompat.app.l$d */
    /* loaded from: classes.dex */
    public class C0101d extends AbstractC0876b implements C0116g.AbstractC0117a {

        /* renamed from: c */
        private final Context f412c;

        /* renamed from: d */
        private final C0116g f413d;

        /* renamed from: e */
        private AbstractC0876b.AbstractC0877a f414e;

        /* renamed from: f */
        private WeakReference<View> f415f;

        public C0101d(Context context, AbstractC0876b.AbstractC0877a abstractC0877a) {
            this.f412c = context;
            this.f414e = abstractC0877a;
            C0116g mo624W = new C0116g(context).mo624W(1);
            this.f413d = mo624W;
            mo624W.mo623V(this);
        }

        @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
        /* renamed from: a */
        public boolean mo312a(C0116g c0116g, MenuItem menuItem) {
            AbstractC0876b.AbstractC0877a abstractC0877a = this.f414e;
            if (abstractC0877a != null) {
                return abstractC0877a.mo344d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
        /* renamed from: b */
        public void mo313b(C0116g c0116g) {
            if (this.f414e == null) {
                return;
            }
            mo431k();
            C0097l.this.f391i.mo906l();
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: c */
        public void mo425c() {
            C0097l c0097l = C0097l.this;
            if (c0097l.f397o != this) {
                return;
            }
            if (!C0097l.m429z(c0097l.f405w, c0097l.f406x, false)) {
                C0097l c0097l2 = C0097l.this;
                c0097l2.f398p = this;
                c0097l2.f399q = this.f414e;
            } else {
                this.f414e.mo341a(this);
            }
            this.f414e = null;
            C0097l.this.mo423y(false);
            C0097l.this.f391i.mo896g();
            C0097l.this.f390h.mo1747s().sendAccessibilityEvent(32);
            C0097l c0097l3 = C0097l.this;
            c0097l3.f388f.setHideOnContentScrollEnabled(c0097l3.f381C);
            C0097l.this.f397o = null;
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: d */
        public View mo426d() {
            WeakReference<View> weakReference = this.f415f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: e */
        public Menu mo427e() {
            return this.f413d;
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: f */
        public MenuInflater mo428f() {
            return new C0883g(this.f412c);
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: g */
        public CharSequence mo429g() {
            return C0097l.this.f391i.getSubtitle();
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: i */
        public CharSequence mo430i() {
            return C0097l.this.f391i.getTitle();
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: k */
        public void mo431k() {
            if (C0097l.this.f397o != this) {
                return;
            }
            this.f413d.mo654h0();
            try {
                this.f414e.mo343c(this, this.f413d);
            } finally {
                this.f413d.mo651g0();
            }
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: l */
        public boolean mo432l() {
            return C0097l.this.f391i.mo904j();
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: m */
        public void mo433m(View view) {
            C0097l.this.f391i.setCustomView(view);
            this.f415f = new WeakReference<>(view);
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: n */
        public void mo434n(int i) {
            mo435o(C0097l.this.f385c.getResources().getString(i));
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: o */
        public void mo435o(CharSequence charSequence) {
            C0097l.this.f391i.setSubtitle(charSequence);
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: q */
        public void mo436q(int i) {
            mo437r(C0097l.this.f385c.getResources().getString(i));
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: r */
        public void mo437r(CharSequence charSequence) {
            C0097l.this.f391i.setTitle(charSequence);
        }

        @Override // p006b.p007a.p014o.AbstractC0876b
        /* renamed from: s */
        public void mo438s(boolean z) {
            super.mo438s(z);
            C0097l.this.f391i.setTitleOptional(z);
        }

        /* renamed from: t */
        public boolean mo439t() {
            this.f413d.mo654h0();
            try {
                return this.f414e.mo342b(this, this.f413d);
            } finally {
                this.f413d.mo651g0();
            }
        }
    }

    public C0097l(Activity activity, boolean z) {
        this.f387e = activity;
        View decorView = activity.getWindow().getDecorView();
        m424G(decorView);
        if (!z) {
            this.f392j = decorView.findViewById(16908290);
        }
    }

    public C0097l(Dialog dialog) {
        m424G(dialog.getWindow().getDecorView());
    }

    /* renamed from: D */
    private AbstractC0256q m422D(View view) {
        if (view instanceof AbstractC0256q) {
            return (AbstractC0256q) view;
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
    private void m423F() {
        if (this.f407y) {
            this.f407y = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m428P(false);
        }
    }

    /* renamed from: G */
    private void m424G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(C0850f.f4356q);
        this.f388f = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f390h = m422D(view.findViewById(C0850f.f4340a));
        this.f391i = (ActionBarContextView) view.findViewById(C0850f.f4345f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(C0850f.f4342c);
        this.f389g = actionBarContainer;
        AbstractC0256q abstractC0256q = this.f390h;
        if (abstractC0256q == null || this.f391i == null || actionBarContainer == null) {
            throw new IllegalStateException(C0097l.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f385c = abstractC0256q.mo1732e();
        boolean z = (this.f390h.mo1753u() & 4) != 0;
        if (z) {
            this.f396n = true;
        }
        C0875a m4945b = C0875a.m4945b(this.f385c);
        mo416M(m4945b.mo5149a() || z);
        m425K(m4945b.mo5154g());
        TypedArray obtainStyledAttributes = this.f385c.obtainStyledAttributes(null, C0854j.f4537a, C0845a.f4227c, 0);
        if (obtainStyledAttributes.getBoolean(C0854j.f4588k, false)) {
            mo415L(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0854j.f4578i, 0);
        if (dimensionPixelSize != 0) {
            mo414J(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: K */
    private void m425K(boolean z) {
        this.f402t = z;
        if (!z) {
            this.f390h.mo1738j(null);
            this.f389g.setTabContainer(this.f393k);
        } else {
            this.f389g.setTabContainer(null);
            this.f390h.mo1738j(this.f393k);
        }
        boolean z2 = true;
        boolean z3 = mo411E() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f393k;
        if (scrollingTabContainerView != null) {
            if (z3) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
                if (actionBarOverlayLayout != null) {
                    C1132w.m6313k0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f390h.mo1756x(!this.f402t && z3);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f388f;
        if (this.f402t || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z2);
    }

    /* renamed from: N */
    private boolean m426N() {
        return C1132w.m6283S(this.f389g);
    }

    /* renamed from: O */
    private void m427O() {
        if (!this.f407y) {
            this.f407y = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            m428P(false);
        }
    }

    /* renamed from: P */
    private void m428P(boolean z) {
        if (m429z(this.f405w, this.f406x, this.f407y)) {
            if (this.f408z) {
                return;
            }
            this.f408z = true;
            mo410C(z);
        } else if (!this.f408z) {
        } else {
            this.f408z = false;
            mo409B(z);
        }
    }

    /* renamed from: z */
    static boolean m429z(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && !z2;
    }

    /* renamed from: A */
    void mo408A() {
        AbstractC0876b.AbstractC0877a abstractC0877a = this.f399q;
        if (abstractC0877a != null) {
            abstractC0877a.mo341a(this.f398p);
            this.f398p = null;
            this.f399q = null;
        }
    }

    /* renamed from: B */
    public void mo409B(boolean z) {
        View view;
        int[] iArr;
        C0886h c0886h = this.f379A;
        if (c0886h != null) {
            c0886h.mo5195a();
        }
        if (this.f403u != 0 || (!this.f380B && !z)) {
            this.f382D.mo337b(null);
            return;
        }
        this.f389g.setAlpha(1.0f);
        this.f389g.setTransitioning(true);
        C0886h c0886h2 = new C0886h();
        float f = -this.f389g.getHeight();
        if (z) {
            this.f389g.getLocationInWindow(new int[]{0, 0});
            f -= iArr[1];
        }
        C1067a0 mo5935k = C1132w.m6298d(this.f389g).mo5935k(f);
        mo5935k.mo5933i(this.f384F);
        c0886h2.mo5197c(mo5935k);
        if (this.f404v && (view = this.f392j) != null) {
            c0886h2.mo5197c(C1132w.m6298d(view).mo5935k(f));
        }
        c0886h2.mo5200f(f377a);
        c0886h2.mo5199e(250L);
        c0886h2.mo5201g(this.f382D);
        this.f379A = c0886h2;
        c0886h2.mo5202h();
    }

    /* renamed from: C */
    public void mo410C(boolean z) {
        View view;
        View view2;
        int[] iArr;
        C0886h c0886h = this.f379A;
        if (c0886h != null) {
            c0886h.mo5195a();
        }
        this.f389g.setVisibility(0);
        if (this.f403u != 0 || (!this.f380B && !z)) {
            this.f389g.setAlpha(1.0f);
            this.f389g.setTranslationY(0.0f);
            if (this.f404v && (view = this.f392j) != null) {
                view.setTranslationY(0.0f);
            }
            this.f383E.mo337b(null);
        } else {
            this.f389g.setTranslationY(0.0f);
            float f = -this.f389g.getHeight();
            if (z) {
                this.f389g.getLocationInWindow(new int[]{0, 0});
                f -= iArr[1];
            }
            this.f389g.setTranslationY(f);
            C0886h c0886h2 = new C0886h();
            C1067a0 mo5935k = C1132w.m6298d(this.f389g).mo5935k(0.0f);
            mo5935k.mo5933i(this.f384F);
            c0886h2.mo5197c(mo5935k);
            if (this.f404v && (view2 = this.f392j) != null) {
                view2.setTranslationY(f);
                c0886h2.mo5197c(C1132w.m6298d(this.f392j).mo5935k(0.0f));
            }
            c0886h2.mo5200f(f378b);
            c0886h2.mo5199e(250L);
            c0886h2.mo5201g(this.f383E);
            this.f379A = c0886h2;
            c0886h2.mo5202h();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
        if (actionBarOverlayLayout != null) {
            C1132w.m6313k0(actionBarOverlayLayout);
        }
    }

    /* renamed from: E */
    public int mo411E() {
        return this.f390h.mo1743o();
    }

    /* renamed from: H */
    public void mo412H(boolean z) {
        mo413I(z ? 4 : 0, 4);
    }

    /* renamed from: I */
    public void mo413I(int i, int i2) {
        int mo1753u = this.f390h.mo1753u();
        if ((i2 & 4) != 0) {
            this.f396n = true;
        }
        this.f390h.mo1740l((i & i2) | ((~i2) & mo1753u));
    }

    /* renamed from: J */
    public void mo414J(float f) {
        C1132w.m6335v0(this.f389g, f);
    }

    /* renamed from: L */
    public void mo415L(boolean z) {
        if (!z || this.f388f.mo975w()) {
            this.f381C = z;
            this.f388f.setHideOnContentScrollEnabled(z);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    /* renamed from: M */
    public void mo416M(boolean z) {
        this.f390h.mo1752t(z);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0146d
    /* renamed from: a */
    public void mo417a() {
        if (this.f406x) {
            this.f406x = false;
            m428P(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0146d
    /* renamed from: b */
    public void mo418b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0146d
    /* renamed from: c */
    public void mo419c(boolean z) {
        this.f404v = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0146d
    /* renamed from: d */
    public void mo420d() {
        if (!this.f406x) {
            this.f406x = true;
            m428P(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0146d
    /* renamed from: e */
    public void mo421e() {
        C0886h c0886h = this.f379A;
        if (c0886h != null) {
            c0886h.mo5195a();
            this.f379A = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0146d
    /* renamed from: f */
    public void mo422f(int i) {
        this.f403u = i;
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: h */
    public boolean mo226h() {
        AbstractC0256q abstractC0256q = this.f390h;
        if (abstractC0256q == null || !abstractC0256q.mo1739k()) {
            return false;
        }
        this.f390h.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: i */
    public void mo227i(boolean z) {
        if (z == this.f400r) {
            return;
        }
        this.f400r = z;
        int size = this.f401s.size();
        for (int i = 0; i < size; i++) {
            this.f401s.get(i).mo243a(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: j */
    public int mo228j() {
        return this.f390h.mo1753u();
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: k */
    public Context mo229k() {
        if (this.f386d == null) {
            TypedValue typedValue = new TypedValue();
            this.f385c.getTheme().resolveAttribute(C0845a.f4232h, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f386d = new ContextThemeWrapper(this.f385c, i);
            } else {
                this.f386d = this.f385c;
            }
        }
        return this.f386d;
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: l */
    public void mo230l() {
        if (!this.f405w) {
            this.f405w = true;
            m428P(false);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: n */
    public void mo232n(Configuration configuration) {
        m425K(C0875a.m4945b(this.f385c).mo5154g());
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: p */
    public boolean mo234p(int i, KeyEvent keyEvent) {
        Menu mo427e;
        C0101d c0101d = this.f397o;
        if (c0101d == null || (mo427e = c0101d.mo427e()) == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        mo427e.setQwertyMode(z);
        return mo427e.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: s */
    public void mo237s(boolean z) {
        if (!this.f396n) {
            mo412H(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: t */
    public void mo238t(boolean z) {
        mo413I(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: u */
    public void mo239u(boolean z) {
        C0886h c0886h;
        this.f380B = z;
        if (z || (c0886h = this.f379A) == null) {
            return;
        }
        c0886h.mo5195a();
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: v */
    public void mo240v(CharSequence charSequence) {
        this.f390h.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: w */
    public void mo241w() {
        if (this.f405w) {
            this.f405w = false;
            m428P(false);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: x */
    public AbstractC0876b mo242x(AbstractC0876b.AbstractC0877a abstractC0877a) {
        C0101d c0101d = this.f397o;
        if (c0101d != null) {
            c0101d.mo425c();
        }
        this.f388f.setHideOnContentScrollEnabled(false);
        this.f391i.mo905k();
        C0101d c0101d2 = new C0101d(this.f391i.getContext(), abstractC0877a);
        if (c0101d2.mo439t()) {
            this.f397o = c0101d2;
            c0101d2.mo431k();
            this.f391i.mo903h(c0101d2);
            mo423y(true);
            this.f391i.sendAccessibilityEvent(32);
            return c0101d2;
        }
        return null;
    }

    /* renamed from: y */
    public void mo423y(boolean z) {
        C1067a0 mo1744p;
        C1067a0 mo895f;
        if (z) {
            m427O();
        } else {
            m423F();
        }
        if (!m426N()) {
            if (z) {
                this.f390h.mo1746r(4);
                this.f391i.setVisibility(0);
                return;
            }
            this.f390h.mo1746r(0);
            this.f391i.setVisibility(8);
            return;
        }
        if (z) {
            mo895f = this.f390h.mo1744p(4, 100L);
            mo1744p = this.f391i.mo895f(0, 200L);
        } else {
            mo1744p = this.f390h.mo1744p(0, 200L);
            mo895f = this.f391i.mo895f(8, 100L);
        }
        C0886h c0886h = new C0886h();
        c0886h.mo5198d(mo895f, mo1744p);
        c0886h.mo5202h();
    }
}

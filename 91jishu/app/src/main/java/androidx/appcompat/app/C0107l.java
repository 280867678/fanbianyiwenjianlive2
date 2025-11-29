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
import p006b.p007a.C0863a;
import p006b.p007a.C0868f;
import p006b.p007a.C0872j;
import p006b.p007a.p014o.AbstractC0894b;
import p006b.p007a.p014o.C0893a;
import p006b.p007a.p014o.C0901g;
import p006b.p007a.p014o.C0904h;
import p006b.p028g.p038l.AbstractC1092b0;
import p006b.p028g.p038l.AbstractC1100d0;
import p006b.p028g.p038l.C1085a0;
import p006b.p028g.p038l.C1094c0;
import p006b.p028g.p038l.C1150w;

/* renamed from: androidx.appcompat.app.l */
/* loaded from: classes.dex */
public class C0107l extends AbstractC0061a implements ActionBarOverlayLayout.AbstractC0156d {

    /* renamed from: a */
    private static final Interpolator f377a = new AccelerateInterpolator();

    /* renamed from: b */
    private static final Interpolator f378b = new DecelerateInterpolator();

    /* renamed from: A */
    C0904h f379A;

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
    AbstractC0894b f398p;

    /* renamed from: q */
    AbstractC0894b.AbstractC0895a f399q;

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
    final AbstractC1092b0 f382D = new C0108a();

    /* renamed from: E */
    final AbstractC1092b0 f383E = new C0109b();

    /* renamed from: F */
    final AbstractC1100d0 f384F = new C0110c();

    /* renamed from: androidx.appcompat.app.l$a */
    /* loaded from: classes.dex */
    class C0108a extends C1094c0 {
        C0108a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: b */
        public void mo21811b(View view) {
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
            c0107l2.m26265A();
            ActionBarOverlayLayout actionBarOverlayLayout = C0107l.this.f388f;
            if (actionBarOverlayLayout != null) {
                C1150w.m21535k0(actionBarOverlayLayout);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.l$b */
    /* loaded from: classes.dex */
    class C0109b extends C1094c0 {
        C0109b() {
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: b */
        public void mo21811b(View view) {
            C0107l c0107l = C0107l.this;
            c0107l.f379A = null;
            c0107l.f389g.requestLayout();
        }
    }

    /* renamed from: androidx.appcompat.app.l$c */
    /* loaded from: classes.dex */
    class C0110c implements AbstractC1100d0 {
        C0110c() {
        }

        @Override // p006b.p028g.p038l.AbstractC1100d0
        /* renamed from: a */
        public void mo21799a(View view) {
            ((View) C0107l.this.f389g.getParent()).invalidate();
        }
    }

    /* renamed from: androidx.appcompat.app.l$d */
    /* loaded from: classes.dex */
    public class C0111d extends AbstractC0894b implements C0126g.AbstractC0127a {

        /* renamed from: c */
        private final Context f412c;

        /* renamed from: d */
        private final C0126g f413d;

        /* renamed from: e */
        private AbstractC0894b.AbstractC0895a f414e;

        /* renamed from: f */
        private WeakReference<View> f415f;

        public C0111d(Context context, AbstractC0894b.AbstractC0895a abstractC0895a) {
            this.f412c = context;
            this.f414e = abstractC0895a;
            C0126g m26177W = new C0126g(context).m26177W(1);
            this.f413d = m26177W;
            m26177W.mo26081V(this);
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: a */
        public boolean mo9271a(C0126g c0126g, MenuItem menuItem) {
            AbstractC0894b.AbstractC0895a abstractC0895a = this.f414e;
            if (abstractC0895a != null) {
                return abstractC0895a.mo22636d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: b */
        public void mo9270b(C0126g c0126g) {
            if (this.f414e == null) {
                return;
            }
            mo22647k();
            C0107l.this.f391i.m26068l();
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: c */
        public void mo22653c() {
            C0107l c0107l = C0107l.this;
            if (c0107l.f397o != this) {
                return;
            }
            if (!C0107l.m26235z(c0107l.f405w, c0107l.f406x, false)) {
                C0107l c0107l2 = C0107l.this;
                c0107l2.f398p = this;
                c0107l2.f399q = this.f414e;
            } else {
                this.f414e.mo22639a(this);
            }
            this.f414e = null;
            C0107l.this.m26236y(false);
            C0107l.this.f391i.m26073g();
            C0107l.this.f390h.mo25551s().sendAccessibilityEvent(32);
            C0107l c0107l3 = C0107l.this;
            c0107l3.f388f.setHideOnContentScrollEnabled(c0107l3.f381C);
            C0107l.this.f397o = null;
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: d */
        public View mo22652d() {
            WeakReference<View> weakReference = this.f415f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: e */
        public Menu mo22651e() {
            return this.f413d;
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: f */
        public MenuInflater mo22650f() {
            return new C0901g(this.f412c);
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: g */
        public CharSequence mo22649g() {
            return C0107l.this.f391i.getSubtitle();
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: i */
        public CharSequence mo22648i() {
            return C0107l.this.f391i.getTitle();
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: k */
        public void mo22647k() {
            if (C0107l.this.f397o != this) {
                return;
            }
            this.f413d.m26161h0();
            try {
                this.f414e.mo22637c(this, this.f413d);
            } finally {
                this.f413d.m26162g0();
            }
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: l */
        public boolean mo22646l() {
            return C0107l.this.f391i.m26070j();
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: m */
        public void mo22645m(View view) {
            C0107l.this.f391i.setCustomView(view);
            this.f415f = new WeakReference<>(view);
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: n */
        public void mo22644n(int i) {
            mo22643o(C0107l.this.f385c.getResources().getString(i));
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: o */
        public void mo22643o(CharSequence charSequence) {
            C0107l.this.f391i.setSubtitle(charSequence);
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: q */
        public void mo22642q(int i) {
            mo22641r(C0107l.this.f385c.getResources().getString(i));
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: r */
        public void mo22641r(CharSequence charSequence) {
            C0107l.this.f391i.setTitle(charSequence);
        }

        @Override // p006b.p007a.p014o.AbstractC0894b
        /* renamed from: s */
        public void mo22640s(boolean z) {
            super.mo22640s(z);
            C0107l.this.f391i.setTitleOptional(z);
        }

        /* renamed from: t */
        public boolean m26234t() {
            this.f413d.m26161h0();
            try {
                return this.f414e.mo22638b(this, this.f413d);
            } finally {
                this.f413d.m26162g0();
            }
        }
    }

    public C0107l(Activity activity, boolean z) {
        this.f387e = activity;
        View decorView = activity.getWindow().getDecorView();
        m26259G(decorView);
        if (!z) {
            this.f392j = decorView.findViewById(16908290);
        }
    }

    public C0107l(Dialog dialog) {
        m26259G(dialog.getWindow().getDecorView());
    }

    /* renamed from: D */
    private AbstractC0267q m26262D(View view) {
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
    private void m26260F() {
        if (this.f407y) {
            this.f407y = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m26250P(false);
        }
    }

    /* renamed from: G */
    private void m26259G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(C0868f.f4362q);
        this.f388f = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f390h = m26262D(view.findViewById(C0868f.f4346a));
        this.f391i = (ActionBarContextView) view.findViewById(C0868f.f4351f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(C0868f.f4348c);
        this.f389g = actionBarContainer;
        AbstractC0267q abstractC0267q = this.f390h;
        if (abstractC0267q == null || this.f391i == null || actionBarContainer == null) {
            throw new IllegalStateException(C0107l.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f385c = abstractC0267q.mo25565e();
        boolean z = (this.f390h.mo25549u() & 4) != 0;
        if (z) {
            this.f396n = true;
        }
        C0893a m22670b = C0893a.m22670b(this.f385c);
        m26253M(m22670b.m22671a() || z);
        m26255K(m22670b.m22665g());
        TypedArray obtainStyledAttributes = this.f385c.obtainStyledAttributes(null, C0872j.f4543a, C0863a.f4233c, 0);
        if (obtainStyledAttributes.getBoolean(C0872j.f4594k, false)) {
            m26254L(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0872j.f4584i, 0);
        if (dimensionPixelSize != 0) {
            m26256J(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: K */
    private void m26255K(boolean z) {
        this.f402t = z;
        if (!z) {
            this.f390h.mo25560j(null);
            this.f389g.setTabContainer(this.f393k);
        } else {
            this.f389g.setTabContainer(null);
            this.f390h.mo25560j(this.f393k);
        }
        boolean z2 = true;
        boolean z3 = m26261E() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f393k;
        if (scrollingTabContainerView != null) {
            if (z3) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
                if (actionBarOverlayLayout != null) {
                    C1150w.m21535k0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f390h.mo25546x(!this.f402t && z3);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f388f;
        if (this.f402t || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z2);
    }

    /* renamed from: N */
    private boolean m26252N() {
        return C1150w.m21565S(this.f389g);
    }

    /* renamed from: O */
    private void m26251O() {
        if (!this.f407y) {
            this.f407y = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            m26250P(false);
        }
    }

    /* renamed from: P */
    private void m26250P(boolean z) {
        if (m26235z(this.f405w, this.f406x, this.f407y)) {
            if (this.f408z) {
                return;
            }
            this.f408z = true;
            m26263C(z);
        } else if (!this.f408z) {
        } else {
            this.f408z = false;
            m26264B(z);
        }
    }

    /* renamed from: z */
    static boolean m26235z(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && !z2;
    }

    /* renamed from: A */
    void m26265A() {
        AbstractC0894b.AbstractC0895a abstractC0895a = this.f399q;
        if (abstractC0895a != null) {
            abstractC0895a.mo22639a(this.f398p);
            this.f398p = null;
            this.f399q = null;
        }
    }

    /* renamed from: B */
    public void m26264B(boolean z) {
        View view;
        int[] iArr;
        C0904h c0904h = this.f379A;
        if (c0904h != null) {
            c0904h.m22621a();
        }
        if (this.f403u != 0 || (!this.f380B && !z)) {
            this.f382D.mo21811b(null);
            return;
        }
        this.f389g.setAlpha(1.0f);
        this.f389g.setTransitioning(true);
        C0904h c0904h2 = new C0904h();
        float f = -this.f389g.getHeight();
        if (z) {
            this.f389g.getLocationInWindow(new int[]{0, 0});
            f -= iArr[1];
        }
        C1085a0 m21825k = C1150w.m21550d(this.f389g).m21825k(f);
        m21825k.m21827i(this.f384F);
        c0904h2.m22619c(m21825k);
        if (this.f404v && (view = this.f392j) != null) {
            c0904h2.m22619c(C1150w.m21550d(view).m21825k(f));
        }
        c0904h2.m22616f(f377a);
        c0904h2.m22617e(250L);
        c0904h2.m22615g(this.f382D);
        this.f379A = c0904h2;
        c0904h2.m22614h();
    }

    /* renamed from: C */
    public void m26263C(boolean z) {
        View view;
        View view2;
        int[] iArr;
        C0904h c0904h = this.f379A;
        if (c0904h != null) {
            c0904h.m22621a();
        }
        this.f389g.setVisibility(0);
        if (this.f403u != 0 || (!this.f380B && !z)) {
            this.f389g.setAlpha(1.0f);
            this.f389g.setTranslationY(0.0f);
            if (this.f404v && (view = this.f392j) != null) {
                view.setTranslationY(0.0f);
            }
            this.f383E.mo21811b(null);
        } else {
            this.f389g.setTranslationY(0.0f);
            float f = -this.f389g.getHeight();
            if (z) {
                this.f389g.getLocationInWindow(new int[]{0, 0});
                f -= iArr[1];
            }
            this.f389g.setTranslationY(f);
            C0904h c0904h2 = new C0904h();
            C1085a0 m21825k = C1150w.m21550d(this.f389g).m21825k(0.0f);
            m21825k.m21827i(this.f384F);
            c0904h2.m22619c(m21825k);
            if (this.f404v && (view2 = this.f392j) != null) {
                view2.setTranslationY(f);
                c0904h2.m22619c(C1150w.m21550d(this.f392j).m21825k(0.0f));
            }
            c0904h2.m22616f(f378b);
            c0904h2.m22617e(250L);
            c0904h2.m22615g(this.f383E);
            this.f379A = c0904h2;
            c0904h2.m22614h();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f388f;
        if (actionBarOverlayLayout != null) {
            C1150w.m21535k0(actionBarOverlayLayout);
        }
    }

    /* renamed from: E */
    public int m26261E() {
        return this.f390h.mo25555o();
    }

    /* renamed from: H */
    public void m26258H(boolean z) {
        m26257I(z ? 4 : 0, 4);
    }

    /* renamed from: I */
    public void m26257I(int i, int i2) {
        int mo25549u = this.f390h.mo25549u();
        if ((i2 & 4) != 0) {
            this.f396n = true;
        }
        this.f390h.mo25558l((i & i2) | ((~i2) & mo25549u));
    }

    /* renamed from: J */
    public void m26256J(float f) {
        C1150w.m21513v0(this.f389g, f);
    }

    /* renamed from: L */
    public void m26254L(boolean z) {
        if (!z || this.f388f.m26058w()) {
            this.f381C = z;
            this.f388f.setHideOnContentScrollEnabled(z);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    /* renamed from: M */
    public void m26253M(boolean z) {
        this.f390h.mo25550t(z);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: a */
    public void mo26054a() {
        if (this.f406x) {
            this.f406x = false;
            m26250P(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: b */
    public void mo26053b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: c */
    public void mo26052c(boolean z) {
        this.f404v = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: d */
    public void mo26051d() {
        if (!this.f406x) {
            this.f406x = true;
            m26250P(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: e */
    public void mo26050e() {
        C0904h c0904h = this.f379A;
        if (c0904h != null) {
            c0904h.m22621a();
            this.f379A = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0156d
    /* renamed from: f */
    public void mo26049f(int i) {
        this.f403u = i;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: h */
    public boolean mo26249h() {
        AbstractC0267q abstractC0267q = this.f390h;
        if (abstractC0267q == null || !abstractC0267q.mo25559k()) {
            return false;
        }
        this.f390h.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: i */
    public void mo26248i(boolean z) {
        if (z == this.f400r) {
            return;
        }
        this.f400r = z;
        int size = this.f401s.size();
        for (int i = 0; i < size; i++) {
            this.f401s.get(i).m26438a(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: j */
    public int mo26247j() {
        return this.f390h.mo25549u();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: k */
    public Context mo26246k() {
        if (this.f386d == null) {
            TypedValue typedValue = new TypedValue();
            this.f385c.getTheme().resolveAttribute(C0863a.f4238h, typedValue, true);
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
    public void mo26245l() {
        if (!this.f405w) {
            this.f405w = true;
            m26250P(false);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: n */
    public void mo26244n(Configuration configuration) {
        m26255K(C0893a.m22670b(this.f385c).m22665g());
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: p */
    public boolean mo26243p(int i, KeyEvent keyEvent) {
        Menu mo22651e;
        C0111d c0111d = this.f397o;
        if (c0111d == null || (mo22651e = c0111d.mo22651e()) == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        mo22651e.setQwertyMode(z);
        return mo22651e.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: s */
    public void mo26242s(boolean z) {
        if (!this.f396n) {
            m26258H(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: t */
    public void mo26241t(boolean z) {
        m26257I(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: u */
    public void mo26240u(boolean z) {
        C0904h c0904h;
        this.f380B = z;
        if (z || (c0904h = this.f379A) == null) {
            return;
        }
        c0904h.m22621a();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: v */
    public void mo26239v(CharSequence charSequence) {
        this.f390h.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: w */
    public void mo26238w() {
        if (this.f405w) {
            this.f405w = false;
            m26250P(false);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: x */
    public AbstractC0894b mo26237x(AbstractC0894b.AbstractC0895a abstractC0895a) {
        C0111d c0111d = this.f397o;
        if (c0111d != null) {
            c0111d.mo22653c();
        }
        this.f388f.setHideOnContentScrollEnabled(false);
        this.f391i.m26069k();
        C0111d c0111d2 = new C0111d(this.f391i.getContext(), abstractC0895a);
        if (c0111d2.m26234t()) {
            this.f397o = c0111d2;
            c0111d2.mo22647k();
            this.f391i.m26072h(c0111d2);
            m26236y(true);
            this.f391i.sendAccessibilityEvent(32);
            return c0111d2;
        }
        return null;
    }

    /* renamed from: y */
    public void m26236y(boolean z) {
        C1085a0 mo25554p;
        C1085a0 mo25818f;
        if (z) {
            m26251O();
        } else {
            m26260F();
        }
        if (!m26252N()) {
            if (z) {
                this.f390h.mo25552r(4);
                this.f391i.setVisibility(0);
                return;
            }
            this.f390h.mo25552r(0);
            this.f391i.setVisibility(8);
            return;
        }
        if (z) {
            mo25818f = this.f390h.mo25554p(4, 100L);
            mo25554p = this.f391i.mo25818f(0, 200L);
        } else {
            mo25554p = this.f390h.mo25554p(0, 200L);
            mo25818f = this.f391i.mo25818f(8, 100L);
        }
        C0904h c0904h = new C0904h();
        c0904h.m22618d(mo25818f, mo25554p);
        c0904h.m22614h();
    }
}

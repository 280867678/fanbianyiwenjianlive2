package android.support.p036v7.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewPropertyAnimatorCompat;
import android.support.p025v4.view.ViewPropertyAnimatorListener;
import android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter;
import android.support.p025v4.view.ViewPropertyAnimatorUpdateListener;
import android.support.p036v7.app.ActionBar;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.ActionBarPolicy;
import android.support.p036v7.view.ActionMode;
import android.support.p036v7.view.SupportMenuInflater;
import android.support.p036v7.view.ViewPropertyAnimatorCompatSet;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.widget.ActionBarContainer;
import android.support.p036v7.widget.ActionBarContextView;
import android.support.p036v7.widget.ActionBarOverlayLayout;
import android.support.p036v7.widget.DecorToolbar;
import android.support.p036v7.widget.ScrollingTabContainerView;
import android.support.p036v7.widget.Toolbar;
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
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: android.support.v7.app.l */
/* loaded from: classes.dex */
public class WindowDecorActionBar extends ActionBar implements ActionBarOverlayLayout.AbstractC0622a {

    /* renamed from: s */
    static final /* synthetic */ boolean f2906s = !WindowDecorActionBar.class.desiredAssertionStatus();

    /* renamed from: t */
    private static final Interpolator f2907t = new AccelerateInterpolator();

    /* renamed from: u */
    private static final Interpolator f2908u = new DecelerateInterpolator();

    /* renamed from: A */
    private boolean f2909A;

    /* renamed from: B */
    private boolean f2910B;

    /* renamed from: D */
    private boolean f2912D;

    /* renamed from: F */
    private boolean f2914F;

    /* renamed from: H */
    private boolean f2916H;

    /* renamed from: a */
    Context f2917a;

    /* renamed from: b */
    ActionBarOverlayLayout f2918b;

    /* renamed from: c */
    ActionBarContainer f2919c;

    /* renamed from: d */
    DecorToolbar f2920d;

    /* renamed from: e */
    ActionBarContextView f2921e;

    /* renamed from: f */
    View f2922f;

    /* renamed from: g */
    ScrollingTabContainerView f2923g;

    /* renamed from: h */
    C0570a f2924h;

    /* renamed from: i */
    ActionMode f2925i;

    /* renamed from: j */
    ActionMode.AbstractC0592a f2926j;

    /* renamed from: l */
    boolean f2928l;

    /* renamed from: m */
    boolean f2929m;

    /* renamed from: n */
    ViewPropertyAnimatorCompatSet f2930n;

    /* renamed from: o */
    boolean f2931o;

    /* renamed from: v */
    private Context f2935v;

    /* renamed from: w */
    private Activity f2936w;

    /* renamed from: x */
    private Dialog f2937x;

    /* renamed from: y */
    private ArrayList<Object> f2938y = new ArrayList<>();

    /* renamed from: z */
    private int f2939z = -1;

    /* renamed from: C */
    private ArrayList<ActionBar.AbstractC0538b> f2911C = new ArrayList<>();

    /* renamed from: E */
    private int f2913E = 0;

    /* renamed from: k */
    boolean f2927k = true;

    /* renamed from: G */
    private boolean f2915G = true;

    /* renamed from: p */
    final ViewPropertyAnimatorListener f2932p = new ViewPropertyAnimatorListenerAdapter() { // from class: android.support.v7.app.l.1
        @Override // android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo21948b(View view) {
            if (WindowDecorActionBar.this.f2927k && WindowDecorActionBar.this.f2922f != null) {
                WindowDecorActionBar.this.f2922f.setTranslationY(0.0f);
                WindowDecorActionBar.this.f2919c.setTranslationY(0.0f);
            }
            WindowDecorActionBar.this.f2919c.setVisibility(8);
            WindowDecorActionBar.this.f2919c.setTransitioning(false);
            WindowDecorActionBar lVar = WindowDecorActionBar.this;
            lVar.f2930n = null;
            lVar.m23202h();
            if (WindowDecorActionBar.this.f2918b != null) {
                ViewCompat.m23659o(WindowDecorActionBar.this.f2918b);
            }
        }
    };

    /* renamed from: q */
    final ViewPropertyAnimatorListener f2933q = new ViewPropertyAnimatorListenerAdapter() { // from class: android.support.v7.app.l.2
        @Override // android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo21948b(View view) {
            WindowDecorActionBar lVar = WindowDecorActionBar.this;
            lVar.f2930n = null;
            lVar.f2919c.requestLayout();
        }
    };

    /* renamed from: r */
    final ViewPropertyAnimatorUpdateListener f2934r = new ViewPropertyAnimatorUpdateListener() { // from class: android.support.v7.app.l.3
        @Override // android.support.p025v4.view.ViewPropertyAnimatorUpdateListener
        /* renamed from: a */
        public void mo23192a(View view) {
            ((View) WindowDecorActionBar.this.f2919c.getParent()).invalidate();
        }
    };

    /* renamed from: a */
    static boolean m23212a(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && !z2;
    }

    @Override // android.support.p036v7.widget.ActionBarOverlayLayout.AbstractC0622a
    /* renamed from: m */
    public void mo22858m() {
    }

    public WindowDecorActionBar(Activity activity, boolean z) {
        this.f2936w = activity;
        View decorView = activity.getWindow().getDecorView();
        m23215a(decorView);
        if (!z) {
            this.f2922f = decorView.findViewById(16908290);
        }
    }

    public WindowDecorActionBar(Dialog dialog) {
        this.f2937x = dialog;
        m23215a(dialog.getWindow().getDecorView());
    }

    /* renamed from: a */
    private void m23215a(View view) {
        this.f2918b = (ActionBarOverlayLayout) view.findViewById(C0512a.C0518f.decor_content_parent);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2918b;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f2920d = m23210b(view.findViewById(C0512a.C0518f.action_bar));
        this.f2921e = (ActionBarContextView) view.findViewById(C0512a.C0518f.action_context_bar);
        this.f2919c = (ActionBarContainer) view.findViewById(C0512a.C0518f.action_bar_container);
        DecorToolbar aiVar = this.f2920d;
        if (aiVar == null || this.f2921e == null || this.f2919c == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f2917a = aiVar.mo21981b();
        boolean z = (this.f2920d.mo21956o() & 4) != 0;
        if (z) {
            this.f2909A = true;
        }
        ActionBarPolicy a = ActionBarPolicy.m23111a(this.f2917a);
        mo23208c(a.m23106f() || z);
        m23197l(a.m23108d());
        TypedArray obtainStyledAttributes = this.f2917a.obtainStyledAttributes(null, C0512a.C0522j.ActionBar, C0512a.C0513a.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(C0512a.C0522j.ActionBar_hideOnContentScroll, false)) {
            mo23207d(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0512a.C0522j.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            mo23221a(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    private DecorToolbar m23210b(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != null ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23221a(float f) {
        ViewCompat.m23700a(this.f2919c, f);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23217a(Configuration configuration) {
        m23197l(ActionBarPolicy.m23111a(this.f2917a).m23108d());
    }

    /* renamed from: l */
    private void m23197l(boolean z) {
        this.f2912D = z;
        if (!this.f2912D) {
            this.f2920d.mo21987a((ScrollingTabContainerView) null);
            this.f2919c.setTabContainer(this.f2923g);
        } else {
            this.f2919c.setTabContainer(null);
            this.f2920d.mo21987a(this.f2923g);
        }
        boolean z2 = true;
        boolean z3 = m23201i() == 2;
        ScrollingTabContainerView bhVar = this.f2923g;
        if (bhVar != null) {
            if (z3) {
                bhVar.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f2918b;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.m23659o(actionBarOverlayLayout);
                }
            } else {
                bhVar.setVisibility(8);
            }
        }
        this.f2920d.mo21982a(!this.f2912D && z3);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f2918b;
        if (this.f2912D || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z2);
    }

    /* renamed from: h */
    void m23202h() {
        ActionMode.AbstractC0592a aVar = this.f2926j;
        if (aVar != null) {
            aVar.mo23083a(this.f2925i);
            this.f2925i = null;
            this.f2926j = null;
        }
    }

    @Override // android.support.p036v7.widget.ActionBarOverlayLayout.AbstractC0622a
    /* renamed from: b */
    public void mo22863b(int i) {
        this.f2913E = i;
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: f */
    public void mo23204f(boolean z) {
        ViewPropertyAnimatorCompatSet hVar;
        this.f2916H = z;
        if (!z && (hVar = this.f2930n) != null) {
            hVar.m23058c();
        }
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: g */
    public void mo23203g(boolean z) {
        if (z != this.f2910B) {
            this.f2910B = z;
            int size = this.f2911C.size();
            for (int i = 0; i < size; i++) {
                this.f2911C.get(i).m23358a(z);
            }
        }
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23213a(boolean z) {
        m23219a(z ? 4 : 0, 4);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: b */
    public void mo23209b(boolean z) {
        m23219a(z ? 8 : 0, 8);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: c */
    public void mo23208c(boolean z) {
        this.f2920d.mo21977b(z);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23214a(CharSequence charSequence) {
        this.f2920d.mo21983a(charSequence);
    }

    /* renamed from: a */
    public void m23219a(int i, int i2) {
        int o = this.f2920d.mo21956o();
        if ((i2 & 4) != 0) {
            this.f2909A = true;
        }
        this.f2920d.mo21975c((i & i2) | ((~i2) & o));
    }

    /* renamed from: i */
    public int m23201i() {
        return this.f2920d.mo21955p();
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public int mo23222a() {
        return this.f2920d.mo21956o();
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public ActionMode mo23216a(ActionMode.AbstractC0592a aVar) {
        C0570a aVar2 = this.f2924h;
        if (aVar2 != null) {
            aVar2.mo23089c();
        }
        this.f2918b.setHideOnContentScrollEnabled(false);
        this.f2921e.m22879c();
        C0570a aVar3 = new C0570a(this.f2921e.getContext(), aVar);
        if (!aVar3.m23191e()) {
            return null;
        }
        this.f2924h = aVar3;
        aVar3.mo23088d();
        this.f2921e.m22881a(aVar3);
        m23198k(true);
        this.f2921e.sendAccessibilityEvent(32);
        return aVar3;
    }

    @Override // android.support.p036v7.widget.ActionBarOverlayLayout.AbstractC0622a
    /* renamed from: h */
    public void mo22862h(boolean z) {
        this.f2927k = z;
    }

    /* renamed from: n */
    private void m23195n() {
        if (!this.f2914F) {
            this.f2914F = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f2918b;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            m23196m(false);
        }
    }

    @Override // android.support.p036v7.widget.ActionBarOverlayLayout.AbstractC0622a
    /* renamed from: j */
    public void mo22861j() {
        if (this.f2929m) {
            this.f2929m = false;
            m23196m(true);
        }
    }

    /* renamed from: o */
    private void m23194o() {
        if (this.f2914F) {
            this.f2914F = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f2918b;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m23196m(false);
        }
    }

    @Override // android.support.p036v7.widget.ActionBarOverlayLayout.AbstractC0622a
    /* renamed from: k */
    public void mo22860k() {
        if (!this.f2929m) {
            this.f2929m = true;
            m23196m(true);
        }
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: d */
    public void mo23207d(boolean z) {
        if (!z || this.f2918b.m22876a()) {
            this.f2931o = z;
            this.f2918b.setHideOnContentScrollEnabled(z);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    /* renamed from: m */
    private void m23196m(boolean z) {
        if (m23212a(this.f2928l, this.f2929m, this.f2914F)) {
            if (!this.f2915G) {
                this.f2915G = true;
                m23200i(z);
            }
        } else if (this.f2915G) {
            this.f2915G = false;
            m23199j(z);
        }
    }

    /* renamed from: i */
    public void m23200i(boolean z) {
        View view;
        View view2;
        int[] iArr;
        ViewPropertyAnimatorCompatSet hVar = this.f2930n;
        if (hVar != null) {
            hVar.m23058c();
        }
        this.f2919c.setVisibility(0);
        if (this.f2913E != 0 || (!this.f2916H && !z)) {
            this.f2919c.setAlpha(1.0f);
            this.f2919c.setTranslationY(0.0f);
            if (this.f2927k && (view = this.f2922f) != null) {
                view.setTranslationY(0.0f);
            }
            this.f2933q.mo21948b(null);
        } else {
            this.f2919c.setTranslationY(0.0f);
            float f = -this.f2919c.getHeight();
            if (z) {
                this.f2919c.getLocationInWindow(new int[]{0, 0});
                f -= iArr[1];
            }
            this.f2919c.setTranslationY(f);
            ViewPropertyAnimatorCompatSet hVar2 = new ViewPropertyAnimatorCompatSet();
            ViewPropertyAnimatorCompat b = ViewCompat.m23663k(this.f2919c).m23618b(0.0f);
            b.m23622a(this.f2934r);
            hVar2.m23062a(b);
            if (this.f2927k && (view2 = this.f2922f) != null) {
                view2.setTranslationY(f);
                hVar2.m23062a(ViewCompat.m23663k(this.f2922f).m23618b(0.0f));
            }
            hVar2.m23060a(f2908u);
            hVar2.m23064a(250L);
            hVar2.m23063a(this.f2933q);
            this.f2930n = hVar2;
            hVar2.m23065a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2918b;
        if (actionBarOverlayLayout != null) {
            ViewCompat.m23659o(actionBarOverlayLayout);
        }
    }

    /* renamed from: j */
    public void m23199j(boolean z) {
        View view;
        int[] iArr;
        ViewPropertyAnimatorCompatSet hVar = this.f2930n;
        if (hVar != null) {
            hVar.m23058c();
        }
        if (this.f2913E != 0 || (!this.f2916H && !z)) {
            this.f2932p.mo21948b(null);
            return;
        }
        this.f2919c.setAlpha(1.0f);
        this.f2919c.setTransitioning(true);
        ViewPropertyAnimatorCompatSet hVar2 = new ViewPropertyAnimatorCompatSet();
        float f = -this.f2919c.getHeight();
        if (z) {
            this.f2919c.getLocationInWindow(new int[]{0, 0});
            f -= iArr[1];
        }
        ViewPropertyAnimatorCompat b = ViewCompat.m23663k(this.f2919c).m23618b(f);
        b.m23622a(this.f2934r);
        hVar2.m23062a(b);
        if (this.f2927k && (view = this.f2922f) != null) {
            hVar2.m23062a(ViewCompat.m23663k(view).m23618b(f));
        }
        hVar2.m23060a(f2907t);
        hVar2.m23064a(250L);
        hVar2.m23063a(this.f2932p);
        this.f2930n = hVar2;
        hVar2.m23065a();
    }

    /* renamed from: k */
    public void m23198k(boolean z) {
        ViewPropertyAnimatorCompat zVar;
        ViewPropertyAnimatorCompat zVar2;
        if (z) {
            m23195n();
        } else {
            m23194o();
        }
        if (m23193p()) {
            if (z) {
                zVar = this.f2920d.mo21990a(4, 100L);
                zVar2 = this.f2921e.mo22424a(0, 200L);
            } else {
                zVar2 = this.f2920d.mo21990a(0, 200L);
                zVar = this.f2921e.mo22424a(8, 100L);
            }
            ViewPropertyAnimatorCompatSet hVar = new ViewPropertyAnimatorCompatSet();
            hVar.m23061a(zVar, zVar2);
            hVar.m23065a();
        } else if (z) {
            this.f2920d.mo21968e(4);
            this.f2921e.setVisibility(0);
        } else {
            this.f2920d.mo21968e(0);
            this.f2921e.setVisibility(8);
        }
    }

    /* renamed from: p */
    private boolean m23193p() {
        return ViewCompat.m23651w(this.f2919c);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: b */
    public Context mo23211b() {
        if (this.f2935v == null) {
            TypedValue typedValue = new TypedValue();
            this.f2917a.getTheme().resolveAttribute(C0512a.C0513a.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f2935v = new ContextThemeWrapper(this.f2917a, i);
            } else {
                this.f2935v = this.f2917a;
            }
        }
        return this.f2935v;
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23220a(int i) {
        this.f2920d.mo21971d(i);
    }

    @Override // android.support.p036v7.widget.ActionBarOverlayLayout.AbstractC0622a
    /* renamed from: l */
    public void mo22859l() {
        ViewPropertyAnimatorCompatSet hVar = this.f2930n;
        if (hVar != null) {
            hVar.m23058c();
            this.f2930n = null;
        }
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: f */
    public boolean mo23205f() {
        DecorToolbar aiVar = this.f2920d;
        if (aiVar == null || !aiVar.mo21976c()) {
            return false;
        }
        this.f2920d.mo21972d();
        return true;
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: android.support.v7.app.l$a */
    /* loaded from: classes.dex */
    public class C0570a extends ActionMode implements MenuBuilder.AbstractC0605a {

        /* renamed from: b */
        private final Context f2944b;

        /* renamed from: c */
        private final MenuBuilder f2945c;

        /* renamed from: d */
        private ActionMode.AbstractC0592a f2946d;

        /* renamed from: e */
        private WeakReference<View> f2947e;

        public C0570a(Context context, ActionMode.AbstractC0592a aVar) {
            this.f2944b = context;
            this.f2946d = aVar;
            this.f2945c = new MenuBuilder(context).m23018a(1);
            this.f2945c.mo22893a(this);
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: a */
        public MenuInflater mo23097a() {
            return new SupportMenuInflater(this.f2944b);
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: b */
        public Menu mo23092b() {
            return this.f2945c;
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: c */
        public void mo23089c() {
            if (WindowDecorActionBar.this.f2924h == this) {
                if (!WindowDecorActionBar.m23212a(WindowDecorActionBar.this.f2928l, WindowDecorActionBar.this.f2929m, false)) {
                    WindowDecorActionBar lVar = WindowDecorActionBar.this;
                    lVar.f2925i = this;
                    lVar.f2926j = this.f2946d;
                } else {
                    this.f2946d.mo23083a(this);
                }
                this.f2946d = null;
                WindowDecorActionBar.this.m23198k(false);
                WindowDecorActionBar.this.f2921e.m22880b();
                WindowDecorActionBar.this.f2920d.mo21992a().sendAccessibilityEvent(32);
                WindowDecorActionBar.this.f2918b.setHideOnContentScrollEnabled(WindowDecorActionBar.this.f2931o);
                WindowDecorActionBar.this.f2924h = null;
            }
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: d */
        public void mo23088d() {
            if (WindowDecorActionBar.this.f2924h == this) {
                this.f2945c.m22982h();
                try {
                    this.f2946d.mo23078b(this, this.f2945c);
                } finally {
                    this.f2945c.m22981i();
                }
            }
        }

        /* renamed from: e */
        public boolean m23191e() {
            this.f2945c.m22982h();
            try {
                return this.f2946d.mo23082a(this, this.f2945c);
            } finally {
                this.f2945c.m22981i();
            }
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: a */
        public void mo23095a(View view) {
            WindowDecorActionBar.this.f2921e.setCustomView(view);
            this.f2947e = new WeakReference<>(view);
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: a */
        public void mo23094a(CharSequence charSequence) {
            WindowDecorActionBar.this.f2921e.setSubtitle(charSequence);
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: b */
        public void mo23090b(CharSequence charSequence) {
            WindowDecorActionBar.this.f2921e.setTitle(charSequence);
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: a */
        public void mo23096a(int i) {
            mo23090b(WindowDecorActionBar.this.f2917a.getResources().getString(i));
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: b */
        public void mo23091b(int i) {
            mo23094a((CharSequence) WindowDecorActionBar.this.f2917a.getResources().getString(i));
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: f */
        public CharSequence mo23087f() {
            return WindowDecorActionBar.this.f2921e.getTitle();
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: g */
        public CharSequence mo23086g() {
            return WindowDecorActionBar.this.f2921e.getSubtitle();
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: a */
        public void mo23093a(boolean z) {
            super.mo23093a(z);
            WindowDecorActionBar.this.f2921e.setTitleOptional(z);
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: h */
        public boolean mo23085h() {
            return WindowDecorActionBar.this.f2921e.m22878d();
        }

        @Override // android.support.p036v7.view.ActionMode
        /* renamed from: i */
        public View mo23084i() {
            WeakReference<View> weakReference = this.f2947e;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
        /* renamed from: a */
        public boolean mo22839a(MenuBuilder hVar, MenuItem menuItem) {
            ActionMode.AbstractC0592a aVar = this.f2946d;
            if (aVar != null) {
                return aVar.mo23081a(this, menuItem);
            }
            return false;
        }

        @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
        /* renamed from: a */
        public void mo22840a(MenuBuilder hVar) {
            if (this.f2946d != null) {
                mo23088d();
                WindowDecorActionBar.this.f2921e.mo22426a();
            }
        }
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: e */
    public void mo23206e(boolean z) {
        if (!this.f2909A) {
            mo23213a(z);
        }
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public boolean mo23218a(int i, KeyEvent keyEvent) {
        Menu b;
        C0570a aVar = this.f2924h;
        if (aVar == null || (b = aVar.mo23092b()) == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        b.setQwertyMode(z);
        return b.performShortcut(i, keyEvent, 0);
    }
}

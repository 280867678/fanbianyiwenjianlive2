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
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.C0072R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.ViewPropertyAnimatorCompatSet;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.ViewPropertyAnimatorUpdateListener;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class WindowDecorActionBar extends ActionBar implements ActionBarOverlayLayout.ActionBarVisibilityCallback {

    /* renamed from: a */
    public static final Interpolator f368a = new AccelerateInterpolator();

    /* renamed from: b */
    public static final Interpolator f369b = new DecelerateInterpolator();

    /* renamed from: B */
    public ViewPropertyAnimatorCompatSet f371B;

    /* renamed from: C */
    public boolean f372C;

    /* renamed from: D */
    public boolean f373D;

    /* renamed from: c */
    public Context f377c;

    /* renamed from: d */
    public Context f378d;

    /* renamed from: e */
    public Activity f379e;

    /* renamed from: f */
    public ActionBarOverlayLayout f380f;

    /* renamed from: g */
    public ActionBarContainer f381g;

    /* renamed from: h */
    public DecorToolbar f382h;

    /* renamed from: i */
    public ActionBarContextView f383i;

    /* renamed from: j */
    public View f384j;

    /* renamed from: k */
    public ScrollingTabContainerView f385k;

    /* renamed from: m */
    public TabImpl f387m;

    /* renamed from: o */
    public boolean f389o;

    /* renamed from: p */
    public ActionModeImpl f390p;

    /* renamed from: q */
    public ActionMode f391q;

    /* renamed from: r */
    public ActionMode.Callback f392r;

    /* renamed from: s */
    public boolean f393s;

    /* renamed from: u */
    public boolean f395u;

    /* renamed from: x */
    public boolean f398x;

    /* renamed from: y */
    public boolean f399y;

    /* renamed from: z */
    public boolean f400z;

    /* renamed from: l */
    public ArrayList<TabImpl> f386l = new ArrayList<>();

    /* renamed from: n */
    public int f388n = -1;

    /* renamed from: t */
    public ArrayList<ActionBar.OnMenuVisibilityListener> f394t = new ArrayList<>();

    /* renamed from: v */
    public int f396v = 0;

    /* renamed from: w */
    public boolean f397w = true;

    /* renamed from: A */
    public boolean f370A = true;

    /* renamed from: E */
    public final ViewPropertyAnimatorListener f374E = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.WindowDecorActionBar.1
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo39524b(View view) {
            View view2;
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            if (windowDecorActionBar.f397w && (view2 = windowDecorActionBar.f384j) != null) {
                view2.setTranslationY(0.0f);
                WindowDecorActionBar.this.f381g.setTranslationY(0.0f);
            }
            WindowDecorActionBar.this.f381g.setVisibility(8);
            WindowDecorActionBar.this.f381g.setTransitioning(false);
            WindowDecorActionBar windowDecorActionBar2 = WindowDecorActionBar.this;
            windowDecorActionBar2.f371B = null;
            windowDecorActionBar2.m42492n();
            ActionBarOverlayLayout actionBarOverlayLayout = WindowDecorActionBar.this.f380f;
            if (actionBarOverlayLayout != null) {
                ViewCompat.m39661P(actionBarOverlayLayout);
            }
        }
    };

    /* renamed from: F */
    public final ViewPropertyAnimatorListener f375F = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.WindowDecorActionBar.2
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo39524b(View view) {
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            windowDecorActionBar.f371B = null;
            windowDecorActionBar.f381g.requestLayout();
        }
    };

    /* renamed from: G */
    public final ViewPropertyAnimatorUpdateListener f376G = new ViewPropertyAnimatorUpdateListener() { // from class: androidx.appcompat.app.WindowDecorActionBar.3
        @Override // androidx.core.view.ViewPropertyAnimatorUpdateListener
        /* renamed from: a */
        public void mo39522a(View view) {
            ((View) WindowDecorActionBar.this.f381g.getParent()).invalidate();
        }
    };

    /* loaded from: classes.dex */
    public class ActionModeImpl extends ActionMode implements MenuBuilder.Callback {

        /* renamed from: c */
        public final Context f401c;

        /* renamed from: d */
        public final MenuBuilder f402d;

        /* renamed from: e */
        public ActionMode.Callback f403e;

        /* renamed from: f */
        public WeakReference<View> f404f;

        public ActionModeImpl(Context context, ActionMode.Callback callback) {
            this.f401c = context;
            this.f403e = callback;
            this.f402d = new MenuBuilder(context).m42280d(1);
            this.f402d.mo42204a(this);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo42386a() {
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            if (windowDecorActionBar.f390p == this) {
                if (!WindowDecorActionBar.m42511a(windowDecorActionBar.f398x, windowDecorActionBar.f399y, false)) {
                    WindowDecorActionBar windowDecorActionBar2 = WindowDecorActionBar.this;
                    windowDecorActionBar2.f391q = this;
                    windowDecorActionBar2.f392r = this.f403e;
                } else {
                    this.f403e.mo42371a(this);
                }
                this.f403e = null;
                WindowDecorActionBar.this.m42503f(false);
                WindowDecorActionBar.this.f383i.m42183b();
                WindowDecorActionBar.this.f382h.mo41598k().sendAccessibilityEvent(32);
                WindowDecorActionBar windowDecorActionBar3 = WindowDecorActionBar.this;
                windowDecorActionBar3.f380f.setHideOnContentScrollEnabled(windowDecorActionBar3.f373D);
                WindowDecorActionBar.this.f390p = null;
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: b */
        public void mo42379b(CharSequence charSequence) {
            WindowDecorActionBar.this.f383i.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: c */
        public Menu mo42378c() {
            return this.f402d;
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: d */
        public MenuInflater mo42377d() {
            return new SupportMenuInflater(this.f401c);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: e */
        public CharSequence mo42376e() {
            return WindowDecorActionBar.this.f383i.getSubtitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: g */
        public CharSequence mo42375g() {
            return WindowDecorActionBar.this.f383i.getTitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: i */
        public void mo42374i() {
            if (WindowDecorActionBar.this.f390p == this) {
                this.f402d.m42261s();
                try {
                    this.f403e.mo42367b(this, this.f402d);
                } finally {
                    this.f402d.m42262r();
                }
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: j */
        public boolean mo42373j() {
            return WindowDecorActionBar.this.f383i.m42181d();
        }

        /* renamed from: k */
        public boolean m42487k() {
            this.f402d.m42261s();
            try {
                return this.f403e.mo42370a(this, this.f402d);
            } finally {
                this.f402d.m42262r();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: b */
        public void mo42380b(int i) {
            mo42379b(WindowDecorActionBar.this.f377c.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: b */
        public View mo42381b() {
            WeakReference<View> weakReference = this.f404f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo42384a(View view) {
            WindowDecorActionBar.this.f383i.setCustomView(view);
            this.f404f = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo42383a(CharSequence charSequence) {
            WindowDecorActionBar.this.f383i.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo42385a(int i) {
            mo42383a((CharSequence) WindowDecorActionBar.this.f377c.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo42382a(boolean z) {
            super.mo42382a(z);
            WindowDecorActionBar.this.f383i.setTitleOptional(z);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* renamed from: a */
        public boolean mo20409a(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
            ActionMode.Callback callback = this.f403e;
            if (callback != null) {
                return callback.mo42369a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* renamed from: a */
        public void mo20410a(@NonNull MenuBuilder menuBuilder) {
            if (this.f403e != null) {
                mo42374i();
                WindowDecorActionBar.this.f383i.mo42185a();
            }
        }
    }

    /* loaded from: classes.dex */
    public class TabImpl extends ActionBar.Tab {

        /* renamed from: a */
        public ActionBar.TabListener f405a;

        /* renamed from: b */
        public Drawable f406b;

        /* renamed from: c */
        public CharSequence f407c;

        /* renamed from: d */
        public CharSequence f408d;

        /* renamed from: e */
        public int f409e;

        /* renamed from: f */
        public View f410f;
        public final /* synthetic */ WindowDecorActionBar this$0;

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* renamed from: a */
        public CharSequence mo42486a() {
            return this.f408d;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* renamed from: b */
        public View mo42485b() {
            return this.f410f;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* renamed from: c */
        public Drawable mo42484c() {
            return this.f406b;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* renamed from: d */
        public int mo42483d() {
            return this.f409e;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* renamed from: e */
        public CharSequence mo42482e() {
            return this.f407c;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* renamed from: f */
        public void mo42481f() {
            this.this$0.m42514a(this);
        }

        /* renamed from: g */
        public ActionBar.TabListener m42480g() {
            return this.f405a;
        }
    }

    public WindowDecorActionBar(Activity activity, boolean z) {
        this.f379e = activity;
        View decorView = activity.getWindow().getDecorView();
        m42509b(decorView);
        if (!z) {
            this.f384j = decorView.findViewById(16908290);
        }
    }

    /* renamed from: a */
    public static boolean m42511a(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && !z2;
    }

    /* renamed from: a */
    public final DecorToolbar m42515a(View view) {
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

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* renamed from: b */
    public void mo42165b() {
    }

    /* renamed from: b */
    public final void m42509b(View view) {
        this.f380f = (ActionBarOverlayLayout) view.findViewById(C0072R.C0076id.decor_content_parent);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f380f;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f382h = m42515a(view.findViewById(C0072R.C0076id.action_bar));
        this.f383i = (ActionBarContextView) view.findViewById(C0072R.C0076id.action_context_bar);
        this.f381g = (ActionBarContainer) view.findViewById(C0072R.C0076id.action_bar_container);
        DecorToolbar decorToolbar = this.f382h;
        if (decorToolbar == null || this.f383i == null || this.f381g == null) {
            throw new IllegalStateException(WindowDecorActionBar.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f377c = decorToolbar.mo41610c();
        boolean z = (this.f382h.mo41595n() & 4) != 0;
        if (z) {
            this.f389o = true;
        }
        ActionBarPolicy a = ActionBarPolicy.m42401a(this.f377c);
        m42495k(a.m42402a() || z);
        m42497i(a.m42396f());
        TypedArray obtainStyledAttributes = this.f377c.obtainStyledAttributes(null, C0072R.styleable.ActionBar, C0072R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(C0072R.styleable.ActionBar_hideOnContentScroll, false)) {
            m42496j(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0072R.styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            m42519a(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* renamed from: c */
    public void mo42164c() {
        if (!this.f399y) {
            this.f399y = true;
            m42494l(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo42506d(boolean z) {
        m42518a(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo42505e(boolean z) {
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet;
        this.f372C = z;
        if (!z && (viewPropertyAnimatorCompatSet = this.f371B) != null) {
            viewPropertyAnimatorCompatSet.m42354a();
        }
    }

    /* renamed from: f */
    public void m42503f(boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2;
        if (z) {
            m42488r();
        } else {
            m42490p();
        }
        if (m42489q()) {
            if (z) {
                viewPropertyAnimatorCompat = this.f382h.mo41623a(4, 100L);
                viewPropertyAnimatorCompat2 = this.f383i.m42193a(0, 200L);
            } else {
                viewPropertyAnimatorCompat2 = this.f382h.mo41623a(0, 200L);
                viewPropertyAnimatorCompat = this.f383i.m42193a(8, 100L);
            }
            ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = new ViewPropertyAnimatorCompatSet();
            viewPropertyAnimatorCompatSet.m42350a(viewPropertyAnimatorCompat, viewPropertyAnimatorCompat2);
            viewPropertyAnimatorCompatSet.m42347c();
        } else if (z) {
            this.f382h.setVisibility(4);
            this.f383i.setVisibility(0);
        } else {
            this.f382h.setVisibility(0);
            this.f383i.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public int mo42502g() {
        return this.f382h.mo41595n();
    }

    /* renamed from: h */
    public void m42499h(boolean z) {
        View view;
        View view2;
        int[] iArr;
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.f371B;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.m42354a();
        }
        this.f381g.setVisibility(0);
        if (this.f396v != 0 || (!this.f372C && !z)) {
            this.f381g.setAlpha(1.0f);
            this.f381g.setTranslationY(0.0f);
            if (this.f397w && (view = this.f384j) != null) {
                view.setTranslationY(0.0f);
            }
            this.f375F.mo39524b(null);
        } else {
            this.f381g.setTranslationY(0.0f);
            float f = -this.f381g.getHeight();
            if (z) {
                this.f381g.getLocationInWindow(new int[]{0, 0});
                f -= iArr[1];
            }
            this.f381g.setTranslationY(f);
            ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet2 = new ViewPropertyAnimatorCompatSet();
            ViewPropertyAnimatorCompat b = ViewCompat.m39655a(this.f381g).m39528b(0.0f);
            b.m39530a(this.f376G);
            viewPropertyAnimatorCompatSet2.m42351a(b);
            if (this.f397w && (view2 = this.f384j) != null) {
                view2.setTranslationY(f);
                viewPropertyAnimatorCompatSet2.m42351a(ViewCompat.m39655a(this.f384j).m39528b(0.0f));
            }
            viewPropertyAnimatorCompatSet2.m42352a(f369b);
            viewPropertyAnimatorCompatSet2.m42353a(250L);
            viewPropertyAnimatorCompatSet2.m42349a(this.f375F);
            this.f371B = viewPropertyAnimatorCompatSet2;
            viewPropertyAnimatorCompatSet2.m42347c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f380f;
        if (actionBarOverlayLayout != null) {
            ViewCompat.m39661P(actionBarOverlayLayout);
        }
    }

    /* renamed from: i */
    public final void m42497i(boolean z) {
        this.f395u = z;
        if (!this.f395u) {
            this.f382h.mo41618a((ScrollingTabContainerView) null);
            this.f381g.setTabContainer(this.f385k);
        } else {
            this.f381g.setTabContainer(null);
            this.f382h.mo41618a(this.f385k);
        }
        boolean z2 = true;
        boolean z3 = m42491o() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f385k;
        if (scrollingTabContainerView != null) {
            if (z3) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f380f;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.m39661P(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f382h.mo41611b(!this.f395u && z3);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f380f;
        if (this.f395u || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z2);
    }

    /* renamed from: j */
    public void m42496j(boolean z) {
        if (!z || this.f380f.m42173j()) {
            this.f373D = z;
            this.f380f.setHideOnContentScrollEnabled(z);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    /* renamed from: k */
    public void m42495k(boolean z) {
        this.f382h.mo41616a(z);
    }

    /* renamed from: l */
    public final void m42494l(boolean z) {
        if (m42511a(this.f398x, this.f399y, this.f400z)) {
            if (!this.f370A) {
                this.f370A = true;
                m42499h(z);
            }
        } else if (this.f370A) {
            this.f370A = false;
            m42501g(z);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo42493m() {
        if (this.f398x) {
            this.f398x = false;
            m42494l(false);
        }
    }

    /* renamed from: n */
    public void m42492n() {
        ActionMode.Callback callback = this.f392r;
        if (callback != null) {
            callback.mo42371a(this.f391q);
            this.f391q = null;
            this.f392r = null;
        }
    }

    /* renamed from: o */
    public int m42491o() {
        return this.f382h.mo41599j();
    }

    /* renamed from: p */
    public final void m42490p() {
        if (this.f400z) {
            this.f400z = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f380f;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m42494l(false);
        }
    }

    /* renamed from: q */
    public final boolean m42489q() {
        return ViewCompat.m39666K(this.f381g);
    }

    /* renamed from: r */
    public final void m42488r() {
        if (!this.f400z) {
            this.f400z = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f380f;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            m42494l(false);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* renamed from: d */
    public void mo42163d() {
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.f371B;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.m42354a();
            this.f371B = null;
        }
    }

    /* renamed from: g */
    public void m42501g(boolean z) {
        View view;
        int[] iArr;
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.f371B;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.m42354a();
        }
        if (this.f396v != 0 || (!this.f372C && !z)) {
            this.f374E.mo39524b(null);
            return;
        }
        this.f381g.setAlpha(1.0f);
        this.f381g.setTransitioning(true);
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet2 = new ViewPropertyAnimatorCompatSet();
        float f = -this.f381g.getHeight();
        if (z) {
            this.f381g.getLocationInWindow(new int[]{0, 0});
            f -= iArr[1];
        }
        ViewPropertyAnimatorCompat b = ViewCompat.m39655a(this.f381g).m39528b(f);
        b.m39530a(this.f376G);
        viewPropertyAnimatorCompatSet2.m42351a(b);
        if (this.f397w && (view = this.f384j) != null) {
            viewPropertyAnimatorCompatSet2.m42351a(ViewCompat.m39655a(view).m39528b(f));
        }
        viewPropertyAnimatorCompatSet2.m42352a(f368a);
        viewPropertyAnimatorCompatSet2.m42353a(250L);
        viewPropertyAnimatorCompatSet2.m42349a(this.f374E);
        this.f371B = viewPropertyAnimatorCompatSet2;
        viewPropertyAnimatorCompatSet2.m42347c();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo42507c(boolean z) {
        if (!this.f389o) {
            mo42506d(z);
        }
    }

    /* renamed from: a */
    public void m42519a(float f) {
        ViewCompat.m39654a(this.f381g, f);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo42516a(Configuration configuration) {
        m42497i(ActionBarPolicy.m42401a(this.f377c).m42396f());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* renamed from: a */
    public void mo42167a(int i) {
        this.f396v = i;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo42512a(CharSequence charSequence) {
        this.f382h.setWindowTitle(charSequence);
    }

    /* renamed from: a */
    public void m42518a(int i, int i2) {
        int n = this.f382h.mo41595n();
        if ((i2 & 4) != 0) {
            this.f389o = true;
        }
        this.f382h.mo41624a((i & i2) | ((~i2) & n));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public ActionMode mo42513a(ActionMode.Callback callback) {
        ActionModeImpl actionModeImpl = this.f390p;
        if (actionModeImpl != null) {
            actionModeImpl.mo42386a();
        }
        this.f380f.setHideOnContentScrollEnabled(false);
        this.f383i.m42180e();
        ActionModeImpl actionModeImpl2 = new ActionModeImpl(this.f383i.getContext(), callback);
        if (!actionModeImpl2.m42487k()) {
            return null;
        }
        this.f390p = actionModeImpl2;
        actionModeImpl2.mo42374i();
        this.f383i.m42184a(actionModeImpl2);
        m42503f(true);
        this.f383i.sendAccessibilityEvent(32);
        return actionModeImpl2;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public boolean mo42504f() {
        DecorToolbar decorToolbar = this.f382h;
        if (decorToolbar == null || !decorToolbar.mo41601h()) {
            return false;
        }
        this.f382h.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo42498i() {
        if (!this.f398x) {
            this.f398x = true;
            m42494l(false);
        }
    }

    public WindowDecorActionBar(Dialog dialog) {
        m42509b(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo42508b(boolean z) {
        if (z != this.f393s) {
            this.f393s = z;
            int size = this.f394t.size();
            for (int i = 0; i < size; i++) {
                this.f394t.get(i).onMenuVisibilityChanged(z);
            }
        }
    }

    /* renamed from: a */
    public void m42514a(ActionBar.Tab tab) {
        int i = -1;
        if (m42491o() != 2) {
            if (tab != null) {
                i = tab.mo42483d();
            }
            this.f388n = i;
            return;
        }
        FragmentTransaction e = (!(this.f379e instanceof FragmentActivity) || this.f382h.mo41598k().isInEditMode()) ? null : ((FragmentActivity) this.f379e).getSupportFragmentManager().m38549b().m38367e();
        TabImpl tabImpl = this.f387m;
        if (tabImpl != tab) {
            ScrollingTabContainerView scrollingTabContainerView = this.f385k;
            if (tab != null) {
                i = tab.mo42483d();
            }
            scrollingTabContainerView.setTabSelected(i);
            TabImpl tabImpl2 = this.f387m;
            if (tabImpl2 != null) {
                tabImpl2.m42480g().m42722b(this.f387m, e);
            }
            this.f387m = (TabImpl) tab;
            TabImpl tabImpl3 = this.f387m;
            if (tabImpl3 != null) {
                tabImpl3.m42480g().m42723a(this.f387m, e);
            }
        } else if (tabImpl != null) {
            tabImpl.m42480g().m42721c(this.f387m, e);
            this.f385k.m41787a(tab.mo42483d());
        }
        if (e != null && !e.mo38366f()) {
            e.mo38385a();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo42510b(int i) {
        this.f382h.mo41614b(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public Context mo42500h() {
        if (this.f378d == null) {
            TypedValue typedValue = new TypedValue();
            this.f377c.getTheme().resolveAttribute(C0072R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f378d = new ContextThemeWrapper(this.f377c, i);
            } else {
                this.f378d = this.f377c;
            }
        }
        return this.f378d;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* renamed from: a */
    public void mo42166a(boolean z) {
        this.f397w = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* renamed from: a */
    public void mo42168a() {
        if (this.f399y) {
            this.f399y = false;
            m42494l(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public boolean mo42517a(int i, KeyEvent keyEvent) {
        Menu c;
        ActionModeImpl actionModeImpl = this.f390p;
        if (actionModeImpl == null || (c = actionModeImpl.mo42378c()) == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        c.setQwertyMode(z);
        return c.performShortcut(i, keyEvent, 0);
    }
}

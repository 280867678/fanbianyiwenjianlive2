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
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.ViewPropertyAnimatorCompatSet;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.SubMenuBuilder;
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

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.app.l */
/* loaded from: classes.dex */
public class WindowDecorActionBar extends ActionBar implements ActionBarOverlayLayout.AbstractC0167a {

    /* renamed from: B */
    private static final String f400B = "WindowDecorActionBar";

    /* renamed from: N */
    private static final int f403N = -1;

    /* renamed from: O */
    private static final long f404O = 100;

    /* renamed from: P */
    private static final long f405P = 200;

    /* renamed from: E */
    private Context f406E;

    /* renamed from: F */
    private Activity f407F;

    /* renamed from: G */
    private Dialog f408G;

    /* renamed from: I */
    private C0121b f410I;

    /* renamed from: K */
    private boolean f412K;

    /* renamed from: L */
    private boolean f413L;

    /* renamed from: Q */
    private boolean f415Q;

    /* renamed from: S */
    private boolean f417S;

    /* renamed from: U */
    private boolean f419U;

    /* renamed from: i */
    Context f420i;

    /* renamed from: j */
    ActionBarOverlayLayout f421j;

    /* renamed from: k */
    ActionBarContainer f422k;

    /* renamed from: l */
    DecorToolbar f423l;

    /* renamed from: m */
    ActionBarContextView f424m;

    /* renamed from: n */
    View f425n;

    /* renamed from: o */
    ScrollingTabContainerView f426o;

    /* renamed from: p */
    C0120a f427p;

    /* renamed from: q */
    ActionMode f428q;

    /* renamed from: r */
    ActionMode.AbstractC0137a f429r;

    /* renamed from: t */
    boolean f431t;

    /* renamed from: u */
    boolean f432u;

    /* renamed from: v */
    ViewPropertyAnimatorCompatSet f433v;

    /* renamed from: w */
    boolean f434w;

    /* renamed from: A */
    static final /* synthetic */ boolean f399A = !WindowDecorActionBar.class.desiredAssertionStatus();

    /* renamed from: C */
    private static final Interpolator f401C = new AccelerateInterpolator();

    /* renamed from: D */
    private static final Interpolator f402D = new DecelerateInterpolator();

    /* renamed from: H */
    private ArrayList<C0121b> f409H = new ArrayList<>();

    /* renamed from: J */
    private int f411J = -1;

    /* renamed from: M */
    private ArrayList<ActionBar.AbstractC0065a> f414M = new ArrayList<>();

    /* renamed from: R */
    private int f416R = 0;

    /* renamed from: s */
    boolean f430s = true;

    /* renamed from: T */
    private boolean f418T = true;

    /* renamed from: x */
    final ViewPropertyAnimatorListener f435x = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.l.1
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo28498b(View view) {
            if (WindowDecorActionBar.this.f430s && WindowDecorActionBar.this.f425n != null) {
                WindowDecorActionBar.this.f425n.setTranslationY(0.0f);
                WindowDecorActionBar.this.f422k.setTranslationY(0.0f);
            }
            WindowDecorActionBar.this.f422k.setVisibility(8);
            WindowDecorActionBar.this.f422k.setTransitioning(false);
            WindowDecorActionBar lVar = WindowDecorActionBar.this;
            lVar.f433v = null;
            lVar.m38633A();
            if (WindowDecorActionBar.this.f421j != null) {
                ViewCompat.m35330T(WindowDecorActionBar.this.f421j);
            }
        }
    };

    /* renamed from: y */
    final ViewPropertyAnimatorListener f436y = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.l.2
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo28498b(View view) {
            WindowDecorActionBar lVar = WindowDecorActionBar.this;
            lVar.f433v = null;
            lVar.f422k.requestLayout();
        }
    };

    /* renamed from: z */
    final ViewPropertyAnimatorUpdateListener f437z = new ViewPropertyAnimatorUpdateListener() { // from class: androidx.appcompat.app.l.3
        @Override // androidx.core.view.ViewPropertyAnimatorUpdateListener
        /* renamed from: a */
        public void mo34792a(View view) {
            ((View) WindowDecorActionBar.this.f422k.getParent()).invalidate();
        }
    };

    /* renamed from: a */
    static boolean m38607a(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && !z2;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0167a
    /* renamed from: E */
    public void mo38160E() {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo38583e(Drawable drawable) {
    }

    public WindowDecorActionBar(Activity activity, boolean z) {
        this.f407F = activity;
        View decorView = activity.getWindow().getDecorView();
        m38603b(decorView);
        if (!z) {
            this.f425n = decorView.findViewById(16908290);
        }
    }

    public WindowDecorActionBar(Dialog dialog) {
        this.f408G = dialog;
        m38603b(dialog.getWindow().getDecorView());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public WindowDecorActionBar(View view) {
        if (f399A || view.isInEditMode()) {
            m38603b(view);
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    private void m38603b(View view) {
        this.f421j = (ActionBarOverlayLayout) view.findViewById(C0060R.C0062id.decor_content_parent);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f421j;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f423l = m38594c(view.findViewById(C0060R.C0062id.action_bar));
        this.f424m = (ActionBarContextView) view.findViewById(C0060R.C0062id.action_context_bar);
        this.f422k = (ActionBarContainer) view.findViewById(C0060R.C0062id.action_bar_container);
        DecorToolbar oVar = this.f423l;
        if (oVar == null || this.f424m == null || this.f422k == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f420i = oVar.mo37557b();
        boolean z = (this.f423l.mo37523r() & 4) != 0;
        if (z) {
            this.f412K = true;
        }
        ActionBarPolicy a = ActionBarPolicy.m38416a(this.f420i);
        mo38578f(a.m38411f() || z);
        m38554o(a.m38413d());
        TypedArray obtainStyledAttributes = this.f420i.obtainStyledAttributes(null, C0060R.styleable.ActionBar, C0060R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(C0060R.styleable.ActionBar_hideOnContentScroll, false)) {
            mo38575g(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            mo38624a(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    private DecorToolbar m38594c(View view) {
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

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38624a(float f) {
        ViewCompat.m35199m(this.f422k, f);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: t */
    public float mo38548t() {
        return ViewCompat.m35334P(this.f422k);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38620a(Configuration configuration) {
        m38554o(ActionBarPolicy.m38416a(this.f420i).m38413d());
    }

    /* renamed from: o */
    private void m38554o(boolean z) {
        this.f415Q = z;
        if (!this.f415Q) {
            this.f423l.mo37560a((ScrollingTabContainerView) null);
            this.f422k.setTabContainer(this.f426o);
        } else {
            this.f422k.setTabContainer(null);
            this.f423l.mo37560a(this.f426o);
        }
        boolean z2 = true;
        boolean z3 = mo38581f() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f426o;
        if (scrollingTabContainerView != null) {
            if (z3) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f421j;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.m35330T(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f423l.mo37558a(!this.f415Q && z3);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f421j;
        if (this.f415Q || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z2);
    }

    /* renamed from: H */
    private void m38630H() {
        if (this.f426o == null) {
            ScrollingTabContainerView scrollingTabContainerView = new ScrollingTabContainerView(this.f420i);
            if (this.f415Q) {
                scrollingTabContainerView.setVisibility(0);
                this.f423l.mo37560a(scrollingTabContainerView);
            } else {
                if (mo38581f() == 2) {
                    scrollingTabContainerView.setVisibility(0);
                    ActionBarOverlayLayout actionBarOverlayLayout = this.f421j;
                    if (actionBarOverlayLayout != null) {
                        ViewCompat.m35330T(actionBarOverlayLayout);
                    }
                } else {
                    scrollingTabContainerView.setVisibility(8);
                }
                this.f422k.setTabContainer(scrollingTabContainerView);
            }
            this.f426o = scrollingTabContainerView;
        }
    }

    /* renamed from: A */
    void m38633A() {
        ActionMode.AbstractC0137a aVar = this.f429r;
        if (aVar != null) {
            aVar.mo38382a(this.f428q);
            this.f428q = null;
            this.f429r = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0167a
    /* renamed from: n */
    public void mo38158n(int i) {
        this.f416R = i;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo38569i(boolean z) {
        ViewPropertyAnimatorCompatSet hVar;
        this.f419U = z;
        if (!z && (hVar = this.f433v) != null) {
            hVar.m38358c();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38615a(ActionBar.AbstractC0065a aVar) {
        this.f414M.add(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38602b(ActionBar.AbstractC0065a aVar) {
        this.f414M.remove(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public void mo38566j(boolean z) {
        if (z != this.f413L) {
            this.f413L = z;
            int size = this.f414M.size();
            for (int i = 0; i < size; i++) {
                this.f414M.get(i).m38897a(z);
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38623a(int i) {
        mo38618a(LayoutInflater.from(mo38553p()).inflate(i, this.f423l.mo37570a(), false));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38608a(boolean z) {
        mo38622a(z ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38598b(boolean z) {
        mo38622a(z ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38591c(boolean z) {
        mo38622a(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo38586d(boolean z) {
        mo38622a(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo38582e(boolean z) {
        mo38622a(z ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo38578f(boolean z) {
        this.f423l.mo37552b(z);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo38584e(int i) {
        mo38609a(this.f420i.getString(i));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo38580f(int i) {
        mo38599b(this.f420i.getString(i));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo38589d(int i) {
        switch (this.f423l.mo37520u()) {
            case 1:
                this.f423l.mo37542e(i);
                return;
            case 2:
                mo38593c(this.f409H.get(i));
                return;
            default:
                throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo38571i() {
        m38629I();
    }

    /* renamed from: I */
    private void m38629I() {
        if (this.f410I != null) {
            mo38593c((ActionBar.AbstractC0067c) null);
        }
        this.f409H.clear();
        ScrollingTabContainerView scrollingTabContainerView = this.f426o;
        if (scrollingTabContainerView != null) {
            scrollingTabContainerView.m37968a();
        }
        this.f411J = -1;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38609a(CharSequence charSequence) {
        this.f423l.mo37553b(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo38587d(CharSequence charSequence) {
        this.f423l.mo37559a(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: y */
    public boolean mo38546y() {
        ViewGroup a = this.f423l.mo37570a();
        if (a == null || a.hasFocus()) {
            return false;
        }
        a.requestFocus();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38599b(CharSequence charSequence) {
        this.f423l.mo37548c(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public void mo38576g(int i) {
        if ((i & 4) != 0) {
            this.f412K = true;
        }
        this.f423l.mo37550c(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38622a(int i, int i2) {
        int r = this.f423l.mo37523r();
        if ((i2 & 4) != 0) {
            this.f412K = true;
        }
        this.f423l.mo37550c((i & i2) | ((~i2) & r));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38595c(Drawable drawable) {
        this.f422k.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo38588d(Drawable drawable) {
        this.f422k.setStackedBackground(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public View mo38597c() {
        return this.f423l.mo37517x();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public CharSequence mo38590d() {
        return this.f423l.mo37543e();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public CharSequence mo38585e() {
        return this.f423l.mo37540f();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public int mo38581f() {
        return this.f423l.mo37520u();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public int mo38577g() {
        return this.f423l.mo37523r();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public ActionMode mo38610a(ActionMode.AbstractC0137a aVar) {
        C0120a aVar2 = this.f427p;
        if (aVar2 != null) {
            aVar2.mo38390c();
        }
        this.f421j.setHideOnContentScrollEnabled(false);
        this.f424m.m38180j();
        C0120a aVar3 = new C0120a(this.f424m.getContext(), aVar);
        if (!aVar3.m38542e()) {
            return null;
        }
        this.f427p = aVar3;
        aVar3.mo38389d();
        this.f424m.m38182a(aVar3);
        m38556n(true);
        this.f424m.sendAccessibilityEvent(32);
        return aVar3;
    }

    /* renamed from: b */
    private void m38600b(ActionBar.AbstractC0067c cVar, int i) {
        C0121b bVar = (C0121b) cVar;
        if (bVar.m38523h() != null) {
            bVar.m38526e(i);
            this.f409H.add(i, bVar);
            int size = this.f409H.size();
            while (true) {
                i++;
                if (i < size) {
                    this.f409H.get(i).m38526e(i);
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException("Action Bar Tab must have a Callback");
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38614a(ActionBar.AbstractC0067c cVar) {
        mo38611a(cVar, this.f409H.isEmpty());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38613a(ActionBar.AbstractC0067c cVar, int i) {
        mo38612a(cVar, i, this.f409H.isEmpty());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38611a(ActionBar.AbstractC0067c cVar, boolean z) {
        m38630H();
        this.f426o.m37962b(cVar, z);
        m38600b(cVar, this.f409H.size());
        if (z) {
            mo38593c(cVar);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38612a(ActionBar.AbstractC0067c cVar, int i, boolean z) {
        m38630H();
        this.f426o.m37966a(cVar, i, z);
        m38600b(cVar, i);
        if (z) {
            mo38593c(cVar);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public ActionBar.AbstractC0067c mo38574h() {
        return new C0121b();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38601b(ActionBar.AbstractC0067c cVar) {
        mo38570i(cVar.mo38541a());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo38570i(int i) {
        if (this.f426o != null) {
            C0121b bVar = this.f410I;
            int a = bVar != null ? bVar.mo38541a() : this.f411J;
            this.f426o.m37958d(i);
            C0121b remove = this.f409H.remove(i);
            if (remove != null) {
                remove.m38526e(-1);
            }
            int size = this.f409H.size();
            for (int i2 = i; i2 < size; i2++) {
                this.f409H.get(i2).m38526e(i2);
            }
            if (a == i) {
                mo38593c(this.f409H.isEmpty() ? null : this.f409H.get(Math.max(0, i - 1)));
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38593c(ActionBar.AbstractC0067c cVar) {
        int i = -1;
        if (mo38581f() != 2) {
            if (cVar != null) {
                i = cVar.mo38541a();
            }
            this.f411J = i;
            return;
        }
        FragmentTransaction p = (!(this.f407F instanceof FragmentActivity) || this.f423l.mo37570a().isInEditMode()) ? null : ((FragmentActivity) this.f407F).getSupportFragmentManager().mo33999a().m33820p();
        C0121b bVar = this.f410I;
        if (bVar != cVar) {
            ScrollingTabContainerView scrollingTabContainerView = this.f426o;
            if (cVar != null) {
                i = cVar.mo38541a();
            }
            scrollingTabContainerView.setTabSelected(i);
            C0121b bVar2 = this.f410I;
            if (bVar2 != null) {
                bVar2.m38523h().m38894b(this.f410I, p);
            }
            this.f410I = (C0121b) cVar;
            C0121b bVar3 = this.f410I;
            if (bVar3 != null) {
                bVar3.m38523h().m38895a(this.f410I, p);
            }
        } else if (bVar != null) {
            bVar.m38523h().m38893c(this.f410I, p);
            this.f426o.m37963b(cVar.mo38541a());
        }
        if (p != null && !p.mo33822n()) {
            p.mo33826g();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public ActionBar.AbstractC0067c mo38568j() {
        return this.f410I;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public int mo38563l() {
        return this.f422k.getHeight();
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0167a
    /* renamed from: k */
    public void mo38159k(boolean z) {
        this.f430s = z;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo38560m() {
        if (this.f431t) {
            this.f431t = false;
            m38552p(false);
        }
    }

    /* renamed from: J */
    private void m38628J() {
        if (!this.f417S) {
            this.f417S = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f421j;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            m38552p(false);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0167a
    /* renamed from: B */
    public void mo38163B() {
        if (this.f432u) {
            this.f432u = false;
            m38552p(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: n */
    public void mo38557n() {
        if (!this.f431t) {
            this.f431t = true;
            m38552p(false);
        }
    }

    /* renamed from: K */
    private void m38627K() {
        if (this.f417S) {
            this.f417S = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f421j;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m38552p(false);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0167a
    /* renamed from: C */
    public void mo38162C() {
        if (!this.f432u) {
            this.f432u = true;
            m38552p(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public void mo38575g(boolean z) {
        if (!z || this.f421j.m38177a()) {
            this.f434w = z;
            this.f421j.setHideOnContentScrollEnabled(z);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: r */
    public boolean mo38550r() {
        return this.f421j.m38169d();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: s */
    public int mo38549s() {
        return this.f421j.getActionBarHideOffset();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo38559m(int i) {
        if (i == 0 || this.f421j.m38177a()) {
            this.f421j.setActionBarHideOffset(i);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset");
    }

    /* renamed from: p */
    private void m38552p(boolean z) {
        if (m38607a(this.f431t, this.f432u, this.f417S)) {
            if (!this.f418T) {
                this.f418T = true;
                m38561l(z);
            }
        } else if (this.f418T) {
            this.f418T = false;
            m38558m(z);
        }
    }

    /* renamed from: l */
    public void m38561l(boolean z) {
        View view;
        View view2;
        int[] iArr;
        ViewPropertyAnimatorCompatSet hVar = this.f433v;
        if (hVar != null) {
            hVar.m38358c();
        }
        this.f422k.setVisibility(0);
        if (this.f416R != 0 || (!this.f419U && !z)) {
            this.f422k.setAlpha(1.0f);
            this.f422k.setTranslationY(0.0f);
            if (this.f430s && (view = this.f425n) != null) {
                view.setTranslationY(0.0f);
            }
            this.f436y.mo28498b(null);
        } else {
            this.f422k.setTranslationY(0.0f);
            float f = -this.f422k.getHeight();
            if (z) {
                this.f422k.getLocationInWindow(new int[]{0, 0});
                f -= iArr[1];
            }
            this.f422k.setTranslationY(f);
            ViewPropertyAnimatorCompatSet hVar2 = new ViewPropertyAnimatorCompatSet();
            ViewPropertyAnimatorCompat d = ViewCompat.m35344F(this.f422k).m34816d(0.0f);
            d.m34825a(this.f437z);
            hVar2.m38362a(d);
            if (this.f430s && (view2 = this.f425n) != null) {
                view2.setTranslationY(f);
                hVar2.m38362a(ViewCompat.m35344F(this.f425n).m34816d(0.0f));
            }
            hVar2.m38363a(f402D);
            hVar2.m38364a(250L);
            hVar2.m38360a(this.f436y);
            this.f433v = hVar2;
            hVar2.m38365a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f421j;
        if (actionBarOverlayLayout != null) {
            ViewCompat.m35330T(actionBarOverlayLayout);
        }
    }

    /* renamed from: m */
    public void m38558m(boolean z) {
        View view;
        int[] iArr;
        ViewPropertyAnimatorCompatSet hVar = this.f433v;
        if (hVar != null) {
            hVar.m38358c();
        }
        if (this.f416R != 0 || (!this.f419U && !z)) {
            this.f435x.mo28498b(null);
            return;
        }
        this.f422k.setAlpha(1.0f);
        this.f422k.setTransitioning(true);
        ViewPropertyAnimatorCompatSet hVar2 = new ViewPropertyAnimatorCompatSet();
        float f = -this.f422k.getHeight();
        if (z) {
            this.f422k.getLocationInWindow(new int[]{0, 0});
            f -= iArr[1];
        }
        ViewPropertyAnimatorCompat d = ViewCompat.m35344F(this.f422k).m34816d(f);
        d.m34825a(this.f437z);
        hVar2.m38362a(d);
        if (this.f430s && (view = this.f425n) != null) {
            hVar2.m38362a(ViewCompat.m35344F(view).m34816d(f));
        }
        hVar2.m38363a(f401C);
        hVar2.m38364a(250L);
        hVar2.m38360a(this.f435x);
        this.f433v = hVar2;
        hVar2.m38365a();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: o */
    public boolean mo38555o() {
        int l = mo38563l();
        return this.f418T && (l == 0 || mo38549s() < l);
    }

    /* renamed from: n */
    public void m38556n(boolean z) {
        ViewPropertyAnimatorCompat ahVar;
        ViewPropertyAnimatorCompat ahVar2;
        if (z) {
            m38628J();
        } else {
            m38627K();
        }
        if (m38626L()) {
            if (z) {
                ahVar = this.f423l.mo37568a(4, f404O);
                ahVar2 = this.f424m.mo37825a(0, f405P);
            } else {
                ahVar2 = this.f423l.mo37568a(0, f405P);
                ahVar = this.f424m.mo37825a(8, f404O);
            }
            ViewPropertyAnimatorCompatSet hVar = new ViewPropertyAnimatorCompatSet();
            hVar.m38361a(ahVar, ahVar2);
            hVar.m38365a();
        } else if (z) {
            this.f423l.mo37531j(4);
            this.f424m.setVisibility(0);
        } else {
            this.f423l.mo37531j(0);
            this.f424m.setVisibility(8);
        }
    }

    /* renamed from: L */
    private boolean m38626L() {
        return ViewCompat.m35274ae(this.f422k);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: p */
    public Context mo38553p() {
        if (this.f406E == null) {
            TypedValue typedValue = new TypedValue();
            this.f420i.getTheme().resolveAttribute(C0060R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f406E = new ContextThemeWrapper(this.f420i, i);
            } else {
                this.f406E = this.f420i;
            }
        }
        return this.f406E;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: q */
    public boolean mo38551q() {
        DecorToolbar oVar = this.f423l;
        return oVar != null && oVar.mo37521t();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo38579f(Drawable drawable) {
        this.f423l.mo37549c(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public void mo38564k(int i) {
        this.f423l.mo37537g(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38592c(CharSequence charSequence) {
        this.f423l.mo37544d(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public void mo38562l(int i) {
        this.f423l.mo37535h(i);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0167a
    /* renamed from: D */
    public void mo38161D() {
        ViewPropertyAnimatorCompatSet hVar = this.f433v;
        if (hVar != null) {
            hVar.m38358c();
            this.f433v = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: x */
    public boolean mo38547x() {
        DecorToolbar oVar = this.f423l;
        if (oVar == null || !oVar.mo37551c()) {
            return false;
        }
        this.f423l.mo37547d();
        return true;
    }

    /* compiled from: WindowDecorActionBar.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.app.l$a */
    /* loaded from: classes.dex */
    public class C0120a extends ActionMode implements MenuBuilder.AbstractC0150a {

        /* renamed from: b */
        private final Context f442b;

        /* renamed from: c */
        private final MenuBuilder f443c;

        /* renamed from: d */
        private ActionMode.AbstractC0137a f444d;

        /* renamed from: e */
        private WeakReference<View> f445e;

        /* renamed from: a */
        public void m38545a(MenuBuilder fVar, boolean z) {
        }

        /* renamed from: b */
        public void m38543b(SubMenuBuilder rVar) {
        }

        public C0120a(Context context, ActionMode.AbstractC0137a aVar) {
            this.f442b = context;
            this.f444d = aVar;
            this.f443c = new MenuBuilder(context).m38311a(1);
            this.f443c.mo38194a(this);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public MenuInflater mo38401a() {
            return new SupportMenuInflater(this.f442b);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: b */
        public Menu mo38394b() {
            return this.f443c;
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: c */
        public void mo38390c() {
            if (WindowDecorActionBar.this.f427p == this) {
                if (!WindowDecorActionBar.m38607a(WindowDecorActionBar.this.f431t, WindowDecorActionBar.this.f432u, false)) {
                    WindowDecorActionBar lVar = WindowDecorActionBar.this;
                    lVar.f428q = this;
                    lVar.f429r = this.f444d;
                } else {
                    this.f444d.mo38382a(this);
                }
                this.f444d = null;
                WindowDecorActionBar.this.m38556n(false);
                WindowDecorActionBar.this.f424m.m38181i();
                WindowDecorActionBar.this.f423l.mo37570a().sendAccessibilityEvent(32);
                WindowDecorActionBar.this.f421j.setHideOnContentScrollEnabled(WindowDecorActionBar.this.f434w);
                WindowDecorActionBar.this.f427p = null;
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: d */
        public void mo38389d() {
            if (WindowDecorActionBar.this.f427p == this) {
                this.f443c.m38269i();
                try {
                    this.f444d.mo38378b(this, this.f443c);
                } finally {
                    this.f443c.m38268j();
                }
            }
        }

        /* renamed from: e */
        public boolean m38542e() {
            this.f443c.m38269i();
            try {
                return this.f444d.mo38381a(this, this.f443c);
            } finally {
                this.f443c.m38268j();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo38399a(View view) {
            WindowDecorActionBar.this.f424m.setCustomView(view);
            this.f445e = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo38396a(CharSequence charSequence) {
            WindowDecorActionBar.this.f424m.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: b */
        public void mo38391b(CharSequence charSequence) {
            WindowDecorActionBar.this.f424m.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo38400a(int i) {
            mo38391b(WindowDecorActionBar.this.f420i.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: b */
        public void mo38393b(int i) {
            mo38396a((CharSequence) WindowDecorActionBar.this.f420i.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: f */
        public CharSequence mo38388f() {
            return WindowDecorActionBar.this.f424m.getTitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: g */
        public CharSequence mo38387g() {
            return WindowDecorActionBar.this.f424m.getSubtitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo38395a(boolean z) {
            super.mo38395a(z);
            WindowDecorActionBar.this.f424m.setTitleOptional(z);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: h */
        public boolean mo38386h() {
            return WindowDecorActionBar.this.f424m.m38179k();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: i */
        public View mo38385i() {
            WeakReference<View> weakReference = this.f445e;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
        /* renamed from: a */
        public boolean mo14616a(MenuBuilder fVar, MenuItem menuItem) {
            ActionMode.AbstractC0137a aVar = this.f444d;
            if (aVar != null) {
                return aVar.mo38380a(this, menuItem);
            }
            return false;
        }

        /* renamed from: a */
        public boolean m38544a(SubMenuBuilder rVar) {
            if (this.f444d == null) {
                return false;
            }
            if (!rVar.hasVisibleItems()) {
                return true;
            }
            new MenuPopupHelper(WindowDecorActionBar.this.mo38553p(), rVar).m38210c();
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
        /* renamed from: a */
        public void mo14617a(MenuBuilder fVar) {
            if (this.f444d != null) {
                mo38389d();
                WindowDecorActionBar.this.f424m.mo37828a();
            }
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.app.l$b */
    /* loaded from: classes.dex */
    public class C0121b extends ActionBar.AbstractC0067c {

        /* renamed from: c */
        private ActionBar.AbstractC0068d f447c;

        /* renamed from: d */
        private Object f448d;

        /* renamed from: e */
        private Drawable f449e;

        /* renamed from: f */
        private CharSequence f450f;

        /* renamed from: g */
        private CharSequence f451g;

        /* renamed from: h */
        private int f452h = -1;

        /* renamed from: i */
        private View f453i;

        public C0121b() {
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: e */
        public Object mo38527e() {
            return this.f448d;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo38535a(Object obj) {
            this.f448d = obj;
            return this;
        }

        /* renamed from: h */
        public ActionBar.AbstractC0068d m38523h() {
            return this.f447c;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo38537a(ActionBar.AbstractC0068d dVar) {
            this.f447c = dVar;
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: d */
        public View mo38529d() {
            return this.f453i;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo38538a(View view) {
            this.f453i = view;
            if (this.f452h >= 0) {
                WindowDecorActionBar.this.f426o.m37960c(this.f452h);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: c */
        public ActionBar.AbstractC0067c mo38530c(int i) {
            return mo38538a(LayoutInflater.from(WindowDecorActionBar.this.mo38553p()).inflate(i, (ViewGroup) null));
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: b */
        public Drawable mo38534b() {
            return this.f449e;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public int mo38541a() {
            return this.f452h;
        }

        /* renamed from: e */
        public void m38526e(int i) {
            this.f452h = i;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: c */
        public CharSequence mo38531c() {
            return this.f450f;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo38539a(Drawable drawable) {
            this.f449e = drawable;
            if (this.f452h >= 0) {
                WindowDecorActionBar.this.f426o.m37960c(this.f452h);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo38540a(int i) {
            return mo38539a(AppCompatResources.m38901b(WindowDecorActionBar.this.f420i, i));
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo38536a(CharSequence charSequence) {
            this.f450f = charSequence;
            if (this.f452h >= 0) {
                WindowDecorActionBar.this.f426o.m37960c(this.f452h);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: b */
        public ActionBar.AbstractC0067c mo38533b(int i) {
            return mo38536a(WindowDecorActionBar.this.f420i.getResources().getText(i));
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: f */
        public void mo38525f() {
            WindowDecorActionBar.this.mo38593c(this);
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: d */
        public ActionBar.AbstractC0067c mo38528d(int i) {
            return mo38532b(WindowDecorActionBar.this.f420i.getResources().getText(i));
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: b */
        public ActionBar.AbstractC0067c mo38532b(CharSequence charSequence) {
            this.f451g = charSequence;
            if (this.f452h >= 0) {
                WindowDecorActionBar.this.f426o.m37960c(this.f452h);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: g */
        public CharSequence mo38524g() {
            return this.f451g;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38618a(View view) {
        this.f423l.mo37564a(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38617a(View view, ActionBar.LayoutParams layoutParams) {
        view.setLayoutParams(layoutParams);
        this.f423l.mo37564a(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38616a(SpinnerAdapter spinnerAdapter, ActionBar.AbstractC0066b bVar) {
        this.f423l.mo37562a(spinnerAdapter, new NavItemSelectedListener(bVar));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public int mo38625a() {
        switch (this.f423l.mo37520u()) {
            case 1:
                return this.f423l.mo37519v();
            case 2:
                C0121b bVar = this.f410I;
                if (bVar != null) {
                    return bVar.mo38541a();
                }
                return -1;
            default:
                return -1;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public int mo38606b() {
        switch (this.f423l.mo37520u()) {
            case 1:
                return this.f423l.mo37518w();
            case 2:
                return this.f409H.size();
            default:
                return 0;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public int mo38565k() {
        return this.f409H.size();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo38573h(int i) {
        ActionBarOverlayLayout actionBarOverlayLayout;
        int u = this.f423l.mo37520u();
        if (u == 2) {
            this.f411J = mo38625a();
            mo38593c((ActionBar.AbstractC0067c) null);
            this.f426o.setVisibility(8);
        }
        if (!(u == i || this.f415Q || (actionBarOverlayLayout = this.f421j) == null)) {
            ViewCompat.m35330T(actionBarOverlayLayout);
        }
        this.f423l.mo37546d(i);
        boolean z = false;
        if (i == 2) {
            m38630H();
            this.f426o.setVisibility(0);
            int i2 = this.f411J;
            if (i2 != -1) {
                mo38589d(i2);
                this.f411J = -1;
            }
        }
        this.f423l.mo37558a(i == 2 && !this.f415Q);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f421j;
        if (i == 2 && !this.f415Q) {
            z = true;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public ActionBar.AbstractC0067c mo38567j(int i) {
        return this.f409H.get(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38605b(int i) {
        this.f423l.mo37569a(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38619a(Drawable drawable) {
        this.f423l.mo37567a(drawable);
    }

    /* renamed from: F */
    public boolean m38632F() {
        return this.f423l.mo37534i();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38596c(int i) {
        this.f423l.mo37556b(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38604b(Drawable drawable) {
        this.f423l.mo37555b(drawable);
    }

    /* renamed from: G */
    public boolean m38631G() {
        return this.f423l.mo37532j();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo38572h(boolean z) {
        if (!this.f412K) {
            mo38591c(z);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public boolean mo38621a(int i, KeyEvent keyEvent) {
        Menu b;
        C0120a aVar = this.f427p;
        if (aVar == null || (b = aVar.mo38394b()) == null) {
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

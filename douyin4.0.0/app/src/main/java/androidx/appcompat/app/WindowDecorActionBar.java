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
/* renamed from: androidx.appcompat.app.m */
/* loaded from: classes.dex */
public class WindowDecorActionBar extends ActionBar implements ActionBarOverlayLayout.AbstractC0171a {

    /* renamed from: A */
    private static final String f400A = "WindowDecorActionBar";

    /* renamed from: B */
    private static final Interpolator f401B = new AccelerateInterpolator();

    /* renamed from: C */
    private static final Interpolator f402C = new DecelerateInterpolator();

    /* renamed from: L */
    private static final int f403L = -1;

    /* renamed from: M */
    private static final long f404M = 100;

    /* renamed from: N */
    private static final long f405N = 200;

    /* renamed from: D */
    private Context f406D;

    /* renamed from: E */
    private Activity f407E;

    /* renamed from: G */
    private C0125b f409G;

    /* renamed from: I */
    private boolean f411I;

    /* renamed from: J */
    private boolean f412J;

    /* renamed from: O */
    private boolean f414O;

    /* renamed from: Q */
    private boolean f416Q;

    /* renamed from: S */
    private boolean f418S;

    /* renamed from: i */
    Context f419i;

    /* renamed from: j */
    ActionBarOverlayLayout f420j;

    /* renamed from: k */
    ActionBarContainer f421k;

    /* renamed from: l */
    DecorToolbar f422l;

    /* renamed from: m */
    ActionBarContextView f423m;

    /* renamed from: n */
    View f424n;

    /* renamed from: o */
    ScrollingTabContainerView f425o;

    /* renamed from: p */
    C0124a f426p;

    /* renamed from: q */
    ActionMode f427q;

    /* renamed from: r */
    ActionMode.AbstractC0141a f428r;

    /* renamed from: t */
    boolean f430t;

    /* renamed from: u */
    boolean f431u;

    /* renamed from: v */
    ViewPropertyAnimatorCompatSet f432v;

    /* renamed from: w */
    boolean f433w;

    /* renamed from: F */
    private ArrayList<C0125b> f408F = new ArrayList<>();

    /* renamed from: H */
    private int f410H = -1;

    /* renamed from: K */
    private ArrayList<ActionBar.AbstractC0065a> f413K = new ArrayList<>();

    /* renamed from: P */
    private int f415P = 0;

    /* renamed from: s */
    boolean f429s = true;

    /* renamed from: R */
    private boolean f417R = true;

    /* renamed from: x */
    final ViewPropertyAnimatorListener f434x = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.m.1
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo32342b(View view) {
            if (WindowDecorActionBar.this.f429s && WindowDecorActionBar.this.f424n != null) {
                WindowDecorActionBar.this.f424n.setTranslationY(0.0f);
                WindowDecorActionBar.this.f421k.setTranslationY(0.0f);
            }
            WindowDecorActionBar.this.f421k.setVisibility(8);
            WindowDecorActionBar.this.f421k.setTransitioning(false);
            WindowDecorActionBar mVar = WindowDecorActionBar.this;
            mVar.f432v = null;
            mVar.m43557A();
            if (WindowDecorActionBar.this.f420j != null) {
                ViewCompat.m39098T(WindowDecorActionBar.this.f420j);
            }
        }
    };

    /* renamed from: y */
    final ViewPropertyAnimatorListener f435y = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.m.2
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo32342b(View view) {
            WindowDecorActionBar mVar = WindowDecorActionBar.this;
            mVar.f432v = null;
            mVar.f421k.requestLayout();
        }
    };

    /* renamed from: z */
    final ViewPropertyAnimatorUpdateListener f436z = new ViewPropertyAnimatorUpdateListener() { // from class: androidx.appcompat.app.m.3
        @Override // androidx.core.view.ViewPropertyAnimatorUpdateListener
        /* renamed from: a */
        public void mo38544a(View view) {
            ((View) WindowDecorActionBar.this.f421k.getParent()).invalidate();
        }
    };

    /* renamed from: a */
    static boolean m43531a(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && !z2;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0171a
    /* renamed from: E */
    public void mo43084E() {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo43507e(Drawable drawable) {
    }

    public WindowDecorActionBar(Activity activity, boolean z) {
        this.f407E = activity;
        View decorView = activity.getWindow().getDecorView();
        m43527b(decorView);
        if (!z) {
            this.f424n = decorView.findViewById(16908290);
        }
    }

    public WindowDecorActionBar(Dialog dialog) {
        m43527b(dialog.getWindow().getDecorView());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public WindowDecorActionBar(View view) {
        m43527b(view);
    }

    /* renamed from: b */
    private void m43527b(View view) {
        this.f420j = (ActionBarOverlayLayout) view.findViewById(C0060R.C0062id.decor_content_parent);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f420j;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f422l = m43518c(view.findViewById(C0060R.C0062id.action_bar));
        this.f423m = (ActionBarContextView) view.findViewById(C0060R.C0062id.action_context_bar);
        this.f421k = (ActionBarContainer) view.findViewById(C0060R.C0062id.action_bar_container);
        DecorToolbar oVar = this.f422l;
        if (oVar == null || this.f423m == null || this.f421k == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f419i = oVar.mo42477b();
        boolean z = (this.f422l.mo42443r() & 4) != 0;
        if (z) {
            this.f411I = true;
        }
        ActionBarPolicy a = ActionBarPolicy.m43340a(this.f419i);
        mo43502f(a.m43335f() || z);
        m43478o(a.m43337d());
        TypedArray obtainStyledAttributes = this.f419i.obtainStyledAttributes(null, C0060R.styleable.ActionBar, C0060R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(C0060R.styleable.ActionBar_hideOnContentScroll, false)) {
            mo43499g(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            mo43548a(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    private DecorToolbar m43518c(View view) {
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
    public void mo43548a(float f) {
        ViewCompat.m38961m(this.f421k, f);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: t */
    public float mo43472t() {
        return ViewCompat.m39102P(this.f421k);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43544a(Configuration configuration) {
        m43478o(ActionBarPolicy.m43340a(this.f419i).m43337d());
    }

    /* renamed from: o */
    private void m43478o(boolean z) {
        this.f414O = z;
        if (!this.f414O) {
            this.f422l.mo42480a((ScrollingTabContainerView) null);
            this.f421k.setTabContainer(this.f425o);
        } else {
            this.f421k.setTabContainer(null);
            this.f422l.mo42480a(this.f425o);
        }
        boolean z2 = true;
        boolean z3 = mo43505f() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f425o;
        if (scrollingTabContainerView != null) {
            if (z3) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f420j;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.m39098T(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f422l.mo42478a(!this.f414O && z3);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f420j;
        if (this.f414O || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z2);
    }

    /* renamed from: H */
    private void m43554H() {
        if (this.f425o == null) {
            ScrollingTabContainerView scrollingTabContainerView = new ScrollingTabContainerView(this.f419i);
            if (this.f414O) {
                scrollingTabContainerView.setVisibility(0);
                this.f422l.mo42480a(scrollingTabContainerView);
            } else {
                if (mo43505f() == 2) {
                    scrollingTabContainerView.setVisibility(0);
                    ActionBarOverlayLayout actionBarOverlayLayout = this.f420j;
                    if (actionBarOverlayLayout != null) {
                        ViewCompat.m39098T(actionBarOverlayLayout);
                    }
                } else {
                    scrollingTabContainerView.setVisibility(8);
                }
                this.f421k.setTabContainer(scrollingTabContainerView);
            }
            this.f425o = scrollingTabContainerView;
        }
    }

    /* renamed from: A */
    void m43557A() {
        ActionMode.AbstractC0141a aVar = this.f428r;
        if (aVar != null) {
            aVar.mo43306a(this.f427q);
            this.f427q = null;
            this.f428r = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0171a
    /* renamed from: n */
    public void mo43082n(int i) {
        this.f415P = i;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo43493i(boolean z) {
        ViewPropertyAnimatorCompatSet hVar;
        this.f418S = z;
        if (!z && (hVar = this.f432v) != null) {
            hVar.m43282c();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43539a(ActionBar.AbstractC0065a aVar) {
        this.f413K.add(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43526b(ActionBar.AbstractC0065a aVar) {
        this.f413K.remove(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public void mo43490j(boolean z) {
        if (z != this.f412J) {
            this.f412J = z;
            int size = this.f413K.size();
            for (int i = 0; i < size; i++) {
                this.f413K.get(i).m43830a(z);
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43547a(int i) {
        mo43542a(LayoutInflater.from(mo43477p()).inflate(i, this.f422l.mo42490a(), false));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43532a(boolean z) {
        mo43546a(z ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43522b(boolean z) {
        mo43546a(z ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43515c(boolean z) {
        mo43546a(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo43510d(boolean z) {
        mo43546a(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo43506e(boolean z) {
        mo43546a(z ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo43502f(boolean z) {
        this.f422l.mo42472b(z);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo43508e(int i) {
        mo43533a(this.f419i.getString(i));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo43504f(int i) {
        mo43523b(this.f419i.getString(i));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo43513d(int i) {
        switch (this.f422l.mo42440u()) {
            case 1:
                this.f422l.mo42462e(i);
                return;
            case 2:
                mo43517c(this.f408F.get(i));
                return;
            default:
                throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo43495i() {
        m43553I();
    }

    /* renamed from: I */
    private void m43553I() {
        if (this.f409G != null) {
            mo43517c((ActionBar.AbstractC0067c) null);
        }
        this.f408F.clear();
        ScrollingTabContainerView scrollingTabContainerView = this.f425o;
        if (scrollingTabContainerView != null) {
            scrollingTabContainerView.m42891a();
        }
        this.f410H = -1;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43533a(CharSequence charSequence) {
        this.f422l.mo42473b(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo43511d(CharSequence charSequence) {
        this.f422l.mo42479a(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: y */
    public boolean mo43470y() {
        ViewGroup a = this.f422l.mo42490a();
        if (a == null || a.hasFocus()) {
            return false;
        }
        a.requestFocus();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43523b(CharSequence charSequence) {
        this.f422l.mo42468c(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public void mo43500g(int i) {
        if ((i & 4) != 0) {
            this.f411I = true;
        }
        this.f422l.mo42470c(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43546a(int i, int i2) {
        int r = this.f422l.mo42443r();
        if ((i2 & 4) != 0) {
            this.f411I = true;
        }
        this.f422l.mo42470c((i & i2) | ((~i2) & r));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43519c(Drawable drawable) {
        this.f421k.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo43512d(Drawable drawable) {
        this.f421k.setStackedBackground(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public View mo43521c() {
        return this.f422l.mo42437x();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public CharSequence mo43514d() {
        return this.f422l.mo42463e();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public CharSequence mo43509e() {
        return this.f422l.mo42460f();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public int mo43505f() {
        return this.f422l.mo42440u();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public int mo43501g() {
        return this.f422l.mo42443r();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public ActionMode mo43534a(ActionMode.AbstractC0141a aVar) {
        C0124a aVar2 = this.f426p;
        if (aVar2 != null) {
            aVar2.mo43314c();
        }
        this.f420j.setHideOnContentScrollEnabled(false);
        this.f423m.m43104j();
        C0124a aVar3 = new C0124a(this.f423m.getContext(), aVar);
        if (!aVar3.m43466e()) {
            return null;
        }
        this.f426p = aVar3;
        aVar3.mo43313d();
        this.f423m.m43106a(aVar3);
        m43480n(true);
        this.f423m.sendAccessibilityEvent(32);
        return aVar3;
    }

    /* renamed from: b */
    private void m43524b(ActionBar.AbstractC0067c cVar, int i) {
        C0125b bVar = (C0125b) cVar;
        if (bVar.m43447h() != null) {
            bVar.m43450e(i);
            this.f408F.add(i, bVar);
            int size = this.f408F.size();
            while (true) {
                i++;
                if (i < size) {
                    this.f408F.get(i).m43450e(i);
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
    public void mo43538a(ActionBar.AbstractC0067c cVar) {
        mo43535a(cVar, this.f408F.isEmpty());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43537a(ActionBar.AbstractC0067c cVar, int i) {
        mo43536a(cVar, i, this.f408F.isEmpty());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43535a(ActionBar.AbstractC0067c cVar, boolean z) {
        m43554H();
        this.f425o.m42885b(cVar, z);
        m43524b(cVar, this.f408F.size());
        if (z) {
            mo43517c(cVar);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43536a(ActionBar.AbstractC0067c cVar, int i, boolean z) {
        m43554H();
        this.f425o.m42889a(cVar, i, z);
        m43524b(cVar, i);
        if (z) {
            mo43517c(cVar);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public ActionBar.AbstractC0067c mo43498h() {
        return new C0125b();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43525b(ActionBar.AbstractC0067c cVar) {
        mo43494i(cVar.mo43465a());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo43494i(int i) {
        if (this.f425o != null) {
            C0125b bVar = this.f409G;
            int a = bVar != null ? bVar.mo43465a() : this.f410H;
            this.f425o.m42881d(i);
            C0125b remove = this.f408F.remove(i);
            if (remove != null) {
                remove.m43450e(-1);
            }
            int size = this.f408F.size();
            for (int i2 = i; i2 < size; i2++) {
                this.f408F.get(i2).m43450e(i2);
            }
            if (a == i) {
                mo43517c(this.f408F.isEmpty() ? null : this.f408F.get(Math.max(0, i - 1)));
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43517c(ActionBar.AbstractC0067c cVar) {
        int i = -1;
        if (mo43505f() != 2) {
            if (cVar != null) {
                i = cVar.mo43465a();
            }
            this.f410H = i;
            return;
        }
        FragmentTransaction p = (!(this.f407E instanceof FragmentActivity) || this.f422l.mo42490a().isInEditMode()) ? null : ((FragmentActivity) this.f407E).getSupportFragmentManager().mo37677a().m37498p();
        C0125b bVar = this.f409G;
        if (bVar != cVar) {
            ScrollingTabContainerView scrollingTabContainerView = this.f425o;
            if (cVar != null) {
                i = cVar.mo43465a();
            }
            scrollingTabContainerView.setTabSelected(i);
            C0125b bVar2 = this.f409G;
            if (bVar2 != null) {
                bVar2.m43447h().m43827b(this.f409G, p);
            }
            this.f409G = (C0125b) cVar;
            C0125b bVar3 = this.f409G;
            if (bVar3 != null) {
                bVar3.m43447h().m43828a(this.f409G, p);
            }
        } else if (bVar != null) {
            bVar.m43447h().m43826c(this.f409G, p);
            this.f425o.m42886b(cVar.mo43465a());
        }
        if (p != null && !p.mo37500n()) {
            p.mo37504g();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public ActionBar.AbstractC0067c mo43492j() {
        return this.f409G;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public int mo43487l() {
        return this.f421k.getHeight();
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0171a
    /* renamed from: k */
    public void mo43083k(boolean z) {
        this.f429s = z;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo43484m() {
        if (this.f430t) {
            this.f430t = false;
            m43476p(false);
        }
    }

    /* renamed from: J */
    private void m43552J() {
        if (!this.f416Q) {
            this.f416Q = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f420j;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            m43476p(false);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0171a
    /* renamed from: B */
    public void mo43087B() {
        if (this.f431u) {
            this.f431u = false;
            m43476p(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: n */
    public void mo43481n() {
        if (!this.f430t) {
            this.f430t = true;
            m43476p(false);
        }
    }

    /* renamed from: K */
    private void m43551K() {
        if (this.f416Q) {
            this.f416Q = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f420j;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m43476p(false);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0171a
    /* renamed from: C */
    public void mo43086C() {
        if (!this.f431u) {
            this.f431u = true;
            m43476p(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public void mo43499g(boolean z) {
        if (!z || this.f420j.m43101a()) {
            this.f433w = z;
            this.f420j.setHideOnContentScrollEnabled(z);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: r */
    public boolean mo43474r() {
        return this.f420j.m43093d();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: s */
    public int mo43473s() {
        return this.f420j.getActionBarHideOffset();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo43483m(int i) {
        if (i == 0 || this.f420j.m43101a()) {
            this.f420j.setActionBarHideOffset(i);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset");
    }

    /* renamed from: p */
    private void m43476p(boolean z) {
        if (m43531a(this.f430t, this.f431u, this.f416Q)) {
            if (!this.f417R) {
                this.f417R = true;
                m43485l(z);
            }
        } else if (this.f417R) {
            this.f417R = false;
            m43482m(z);
        }
    }

    /* renamed from: l */
    public void m43485l(boolean z) {
        View view;
        View view2;
        int[] iArr;
        ViewPropertyAnimatorCompatSet hVar = this.f432v;
        if (hVar != null) {
            hVar.m43282c();
        }
        this.f421k.setVisibility(0);
        if (this.f415P != 0 || (!this.f418S && !z)) {
            this.f421k.setAlpha(1.0f);
            this.f421k.setTranslationY(0.0f);
            if (this.f429s && (view = this.f424n) != null) {
                view.setTranslationY(0.0f);
            }
            this.f435y.mo32342b(null);
        } else {
            this.f421k.setTranslationY(0.0f);
            float f = -this.f421k.getHeight();
            if (z) {
                this.f421k.getLocationInWindow(new int[]{0, 0});
                f -= iArr[1];
            }
            this.f421k.setTranslationY(f);
            ViewPropertyAnimatorCompatSet hVar2 = new ViewPropertyAnimatorCompatSet();
            ViewPropertyAnimatorCompat d = ViewCompat.m39112F(this.f421k).m38568d(0.0f);
            d.m38577a(this.f436z);
            hVar2.m43286a(d);
            if (this.f429s && (view2 = this.f424n) != null) {
                view2.setTranslationY(f);
                hVar2.m43286a(ViewCompat.m39112F(this.f424n).m38568d(0.0f));
            }
            hVar2.m43287a(f402C);
            hVar2.m43288a(250L);
            hVar2.m43284a(this.f435y);
            this.f432v = hVar2;
            hVar2.m43289a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f420j;
        if (actionBarOverlayLayout != null) {
            ViewCompat.m39098T(actionBarOverlayLayout);
        }
    }

    /* renamed from: m */
    public void m43482m(boolean z) {
        View view;
        int[] iArr;
        ViewPropertyAnimatorCompatSet hVar = this.f432v;
        if (hVar != null) {
            hVar.m43282c();
        }
        if (this.f415P != 0 || (!this.f418S && !z)) {
            this.f434x.mo32342b(null);
            return;
        }
        this.f421k.setAlpha(1.0f);
        this.f421k.setTransitioning(true);
        ViewPropertyAnimatorCompatSet hVar2 = new ViewPropertyAnimatorCompatSet();
        float f = -this.f421k.getHeight();
        if (z) {
            this.f421k.getLocationInWindow(new int[]{0, 0});
            f -= iArr[1];
        }
        ViewPropertyAnimatorCompat d = ViewCompat.m39112F(this.f421k).m38568d(f);
        d.m38577a(this.f436z);
        hVar2.m43286a(d);
        if (this.f429s && (view = this.f424n) != null) {
            hVar2.m43286a(ViewCompat.m39112F(view).m38568d(f));
        }
        hVar2.m43287a(f401B);
        hVar2.m43288a(250L);
        hVar2.m43284a(this.f434x);
        this.f432v = hVar2;
        hVar2.m43289a();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: o */
    public boolean mo43479o() {
        int l = mo43487l();
        return this.f417R && (l == 0 || mo43473s() < l);
    }

    /* renamed from: n */
    public void m43480n(boolean z) {
        ViewPropertyAnimatorCompat aiVar;
        ViewPropertyAnimatorCompat aiVar2;
        if (z) {
            m43552J();
        } else {
            m43551K();
        }
        if (m43550L()) {
            if (z) {
                aiVar = this.f422l.mo42488a(4, f404M);
                aiVar2 = this.f423m.mo42747a(0, f405N);
            } else {
                aiVar2 = this.f422l.mo42488a(0, f405N);
                aiVar = this.f423m.mo42747a(8, f404M);
            }
            ViewPropertyAnimatorCompatSet hVar = new ViewPropertyAnimatorCompatSet();
            hVar.m43285a(aiVar, aiVar2);
            hVar.m43289a();
        } else if (z) {
            this.f422l.mo42451j(4);
            this.f423m.setVisibility(0);
        } else {
            this.f422l.mo42451j(0);
            this.f423m.setVisibility(8);
        }
    }

    /* renamed from: L */
    private boolean m43550L() {
        return ViewCompat.m39035ag(this.f421k);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: p */
    public Context mo43477p() {
        if (this.f406D == null) {
            TypedValue typedValue = new TypedValue();
            this.f419i.getTheme().resolveAttribute(C0060R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f406D = new ContextThemeWrapper(this.f419i, i);
            } else {
                this.f406D = this.f419i;
            }
        }
        return this.f406D;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: q */
    public boolean mo43475q() {
        DecorToolbar oVar = this.f422l;
        return oVar != null && oVar.mo42441t();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo43503f(Drawable drawable) {
        this.f422l.mo42469c(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public void mo43488k(int i) {
        this.f422l.mo42457g(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43516c(CharSequence charSequence) {
        this.f422l.mo42464d(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public void mo43486l(int i) {
        this.f422l.mo42455h(i);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.AbstractC0171a
    /* renamed from: D */
    public void mo43085D() {
        ViewPropertyAnimatorCompatSet hVar = this.f432v;
        if (hVar != null) {
            hVar.m43282c();
            this.f432v = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: x */
    public boolean mo43471x() {
        DecorToolbar oVar = this.f422l;
        if (oVar == null || !oVar.mo42471c()) {
            return false;
        }
        this.f422l.mo42467d();
        return true;
    }

    /* compiled from: WindowDecorActionBar.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.app.m$a */
    /* loaded from: classes.dex */
    public class C0124a extends ActionMode implements MenuBuilder.AbstractC0154a {

        /* renamed from: b */
        private final Context f441b;

        /* renamed from: c */
        private final MenuBuilder f442c;

        /* renamed from: d */
        private ActionMode.AbstractC0141a f443d;

        /* renamed from: e */
        private WeakReference<View> f444e;

        /* renamed from: a */
        public void m43469a(MenuBuilder fVar, boolean z) {
        }

        /* renamed from: b */
        public void m43467b(SubMenuBuilder rVar) {
        }

        public C0124a(Context context, ActionMode.AbstractC0141a aVar) {
            this.f441b = context;
            this.f443d = aVar;
            this.f442c = new MenuBuilder(context).m43235a(1);
            this.f442c.mo43118a(this);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public MenuInflater mo43325a() {
            return new SupportMenuInflater(this.f441b);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: b */
        public Menu mo43318b() {
            return this.f442c;
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: c */
        public void mo43314c() {
            if (WindowDecorActionBar.this.f426p == this) {
                if (!WindowDecorActionBar.m43531a(WindowDecorActionBar.this.f430t, WindowDecorActionBar.this.f431u, false)) {
                    WindowDecorActionBar mVar = WindowDecorActionBar.this;
                    mVar.f427q = this;
                    mVar.f428r = this.f443d;
                } else {
                    this.f443d.mo43306a(this);
                }
                this.f443d = null;
                WindowDecorActionBar.this.m43480n(false);
                WindowDecorActionBar.this.f423m.m43105i();
                WindowDecorActionBar.this.f422l.mo42490a().sendAccessibilityEvent(32);
                WindowDecorActionBar.this.f420j.setHideOnContentScrollEnabled(WindowDecorActionBar.this.f433w);
                WindowDecorActionBar.this.f426p = null;
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: d */
        public void mo43313d() {
            if (WindowDecorActionBar.this.f426p == this) {
                this.f442c.m43193i();
                try {
                    this.f443d.mo43302b(this, this.f442c);
                } finally {
                    this.f442c.m43192j();
                }
            }
        }

        /* renamed from: e */
        public boolean m43466e() {
            this.f442c.m43193i();
            try {
                return this.f443d.mo43305a(this, this.f442c);
            } finally {
                this.f442c.m43192j();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo43323a(View view) {
            WindowDecorActionBar.this.f423m.setCustomView(view);
            this.f444e = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo43320a(CharSequence charSequence) {
            WindowDecorActionBar.this.f423m.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: b */
        public void mo43315b(CharSequence charSequence) {
            WindowDecorActionBar.this.f423m.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo43324a(int i) {
            mo43315b(WindowDecorActionBar.this.f419i.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: b */
        public void mo43317b(int i) {
            mo43320a((CharSequence) WindowDecorActionBar.this.f419i.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: f */
        public CharSequence mo43312f() {
            return WindowDecorActionBar.this.f423m.getTitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: g */
        public CharSequence mo43311g() {
            return WindowDecorActionBar.this.f423m.getSubtitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: a */
        public void mo43319a(boolean z) {
            super.mo43319a(z);
            WindowDecorActionBar.this.f423m.setTitleOptional(z);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: h */
        public boolean mo43310h() {
            return WindowDecorActionBar.this.f423m.m43103k();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* renamed from: i */
        public View mo43309i() {
            WeakReference<View> weakReference = this.f444e;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
        /* renamed from: a */
        public boolean mo17201a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
            ActionMode.AbstractC0141a aVar = this.f443d;
            if (aVar != null) {
                return aVar.mo43304a(this, menuItem);
            }
            return false;
        }

        /* renamed from: a */
        public boolean m43468a(SubMenuBuilder rVar) {
            if (this.f443d == null) {
                return false;
            }
            if (!rVar.hasVisibleItems()) {
                return true;
            }
            new MenuPopupHelper(WindowDecorActionBar.this.mo43477p(), rVar).m43134c();
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
        /* renamed from: a */
        public void mo17202a(@NonNull MenuBuilder fVar) {
            if (this.f443d != null) {
                mo43313d();
                WindowDecorActionBar.this.f423m.mo42750a();
            }
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.app.m$b */
    /* loaded from: classes.dex */
    public class C0125b extends ActionBar.AbstractC0067c {

        /* renamed from: c */
        private ActionBar.AbstractC0068d f446c;

        /* renamed from: d */
        private Object f447d;

        /* renamed from: e */
        private Drawable f448e;

        /* renamed from: f */
        private CharSequence f449f;

        /* renamed from: g */
        private CharSequence f450g;

        /* renamed from: h */
        private int f451h = -1;

        /* renamed from: i */
        private View f452i;

        public C0125b() {
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: e */
        public Object mo43451e() {
            return this.f447d;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo43459a(Object obj) {
            this.f447d = obj;
            return this;
        }

        /* renamed from: h */
        public ActionBar.AbstractC0068d m43447h() {
            return this.f446c;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo43461a(ActionBar.AbstractC0068d dVar) {
            this.f446c = dVar;
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: d */
        public View mo43453d() {
            return this.f452i;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo43462a(View view) {
            this.f452i = view;
            if (this.f451h >= 0) {
                WindowDecorActionBar.this.f425o.m42883c(this.f451h);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: c */
        public ActionBar.AbstractC0067c mo43454c(int i) {
            return mo43462a(LayoutInflater.from(WindowDecorActionBar.this.mo43477p()).inflate(i, (ViewGroup) null));
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: b */
        public Drawable mo43458b() {
            return this.f448e;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public int mo43465a() {
            return this.f451h;
        }

        /* renamed from: e */
        public void m43450e(int i) {
            this.f451h = i;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: c */
        public CharSequence mo43455c() {
            return this.f449f;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo43463a(Drawable drawable) {
            this.f448e = drawable;
            if (this.f451h >= 0) {
                WindowDecorActionBar.this.f425o.m42883c(this.f451h);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo43464a(int i) {
            return mo43463a(AppCompatResources.m43834b(WindowDecorActionBar.this.f419i, i));
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: a */
        public ActionBar.AbstractC0067c mo43460a(CharSequence charSequence) {
            this.f449f = charSequence;
            if (this.f451h >= 0) {
                WindowDecorActionBar.this.f425o.m42883c(this.f451h);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: b */
        public ActionBar.AbstractC0067c mo43457b(int i) {
            return mo43460a(WindowDecorActionBar.this.f419i.getResources().getText(i));
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: f */
        public void mo43449f() {
            WindowDecorActionBar.this.mo43517c(this);
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: d */
        public ActionBar.AbstractC0067c mo43452d(int i) {
            return mo43456b(WindowDecorActionBar.this.f419i.getResources().getText(i));
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: b */
        public ActionBar.AbstractC0067c mo43456b(CharSequence charSequence) {
            this.f450g = charSequence;
            if (this.f451h >= 0) {
                WindowDecorActionBar.this.f425o.m42883c(this.f451h);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.AbstractC0067c
        /* renamed from: g */
        public CharSequence mo43448g() {
            return this.f450g;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43542a(View view) {
        this.f422l.mo42484a(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43541a(View view, ActionBar.LayoutParams layoutParams) {
        view.setLayoutParams(layoutParams);
        this.f422l.mo42484a(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43540a(SpinnerAdapter spinnerAdapter, ActionBar.AbstractC0066b bVar) {
        this.f422l.mo42482a(spinnerAdapter, new NavItemSelectedListener(bVar));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public int mo43549a() {
        switch (this.f422l.mo42440u()) {
            case 1:
                return this.f422l.mo42439v();
            case 2:
                C0125b bVar = this.f409G;
                if (bVar != null) {
                    return bVar.mo43465a();
                }
                return -1;
            default:
                return -1;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public int mo43530b() {
        switch (this.f422l.mo42440u()) {
            case 1:
                return this.f422l.mo42438w();
            case 2:
                return this.f408F.size();
            default:
                return 0;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public int mo43489k() {
        return this.f408F.size();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo43497h(int i) {
        ActionBarOverlayLayout actionBarOverlayLayout;
        int u = this.f422l.mo42440u();
        if (u == 2) {
            this.f410H = mo43549a();
            mo43517c((ActionBar.AbstractC0067c) null);
            this.f425o.setVisibility(8);
        }
        if (!(u == i || this.f414O || (actionBarOverlayLayout = this.f420j) == null)) {
            ViewCompat.m39098T(actionBarOverlayLayout);
        }
        this.f422l.mo42466d(i);
        boolean z = false;
        if (i == 2) {
            m43554H();
            this.f425o.setVisibility(0);
            int i2 = this.f410H;
            if (i2 != -1) {
                mo43513d(i2);
                this.f410H = -1;
            }
        }
        this.f422l.mo42478a(i == 2 && !this.f414O);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f420j;
        if (i == 2 && !this.f414O) {
            z = true;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public ActionBar.AbstractC0067c mo43491j(int i) {
        return this.f408F.get(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43529b(int i) {
        this.f422l.mo42489a(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43543a(Drawable drawable) {
        this.f422l.mo42487a(drawable);
    }

    /* renamed from: F */
    public boolean m43556F() {
        return this.f422l.mo42454i();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43520c(int i) {
        this.f422l.mo42476b(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43528b(Drawable drawable) {
        this.f422l.mo42475b(drawable);
    }

    /* renamed from: G */
    public boolean m43555G() {
        return this.f422l.mo42452j();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo43496h(boolean z) {
        if (!this.f411I) {
            mo43515c(z);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public boolean mo43545a(int i, KeyEvent keyEvent) {
        Menu b;
        C0124a aVar = this.f426p;
        if (aVar == null || (b = aVar.mo43318b()) == null) {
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

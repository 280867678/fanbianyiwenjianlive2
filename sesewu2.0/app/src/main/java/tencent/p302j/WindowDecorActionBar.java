package tencent.p302j;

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
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p271i.C2348b;
import tencent.p426n.ActionMode;
import tencent.p426n.SupportMenuInflater;
import tencent.p426n.ViewPropertyAnimatorCompatSet;
import tencent.p457o.MenuBuilder;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.ViewPropertyAnimatorCompat;
import tencent.p458o0.ViewPropertyAnimatorListener;
import tencent.p458o0.ViewPropertyAnimatorListenerAdapter;
import tencent.p458o0.ViewPropertyAnimatorUpdateListener;
import tencent.p488p.ActionMenuPresenter;
import tencent.p488p.DecorToolbar;
import tencent.p583s1.outline;

/* renamed from: tencent.j.t */
/* loaded from: classes.dex */
public class WindowDecorActionBar extends ActionBar implements ActionBarOverlayLayout.AbstractC0030d {

    /* renamed from: A */
    public static final Interpolator f11113A = new AccelerateInterpolator();

    /* renamed from: B */
    public static final Interpolator f11114B = new DecelerateInterpolator();

    /* renamed from: a */
    public Context f11115a;

    /* renamed from: b */
    public Context f11116b;

    /* renamed from: c */
    public ActionBarOverlayLayout f11117c;

    /* renamed from: d */
    public ActionBarContainer f11118d;

    /* renamed from: e */
    public DecorToolbar f11119e;

    /* renamed from: f */
    public ActionBarContextView f11120f;

    /* renamed from: g */
    public View f11121g;

    /* renamed from: h */
    public boolean f11122h;

    /* renamed from: i */
    public C2530d f11123i;

    /* renamed from: j */
    public ActionMode f11124j;

    /* renamed from: k */
    public ActionMode.AbstractC3324a f11125k;

    /* renamed from: l */
    public boolean f11126l;

    /* renamed from: n */
    public boolean f11128n;

    /* renamed from: q */
    public boolean f11131q;

    /* renamed from: r */
    public boolean f11132r;

    /* renamed from: s */
    public boolean f11133s;

    /* renamed from: u */
    public ViewPropertyAnimatorCompatSet f11135u;

    /* renamed from: v */
    public boolean f11136v;

    /* renamed from: w */
    public boolean f11137w;

    /* renamed from: m */
    public ArrayList<ActionBar.AbstractC2497b> f11127m = new ArrayList<>();

    /* renamed from: o */
    public int f11129o = 0;

    /* renamed from: p */
    public boolean f11130p = true;

    /* renamed from: t */
    public boolean f11134t = true;

    /* renamed from: x */
    public final ViewPropertyAnimatorListener f11138x = new C2527a();

    /* renamed from: y */
    public final ViewPropertyAnimatorListener f11139y = new C2528b();

    /* renamed from: z */
    public final ViewPropertyAnimatorUpdateListener f11140z = new C2529c();

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: tencent.j.t$a */
    /* loaded from: classes.dex */
    public class C2527a extends ViewPropertyAnimatorListenerAdapter {
        public C2527a() {
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo5149b(View view) {
            View view2;
            WindowDecorActionBar tVar = WindowDecorActionBar.this;
            if (tVar.f11130p && (view2 = tVar.f11121g) != null) {
                view2.setTranslationY(0.0f);
                WindowDecorActionBar.this.f11118d.setTranslationY(0.0f);
            }
            WindowDecorActionBar.this.f11118d.setVisibility(8);
            WindowDecorActionBar.this.f11118d.setTransitioning(false);
            WindowDecorActionBar tVar2 = WindowDecorActionBar.this;
            tVar2.f11135u = null;
            ActionMode.AbstractC3324a aVar = tVar2.f11125k;
            if (aVar != null) {
                aVar.mo6923b(tVar2.f11124j);
                tVar2.f11124j = null;
                tVar2.f11125k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = WindowDecorActionBar.this.f11117c;
            if (actionBarOverlayLayout != null) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                actionBarOverlayLayout.requestApplyInsets();
            }
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: tencent.j.t$b */
    /* loaded from: classes.dex */
    public class C2528b extends ViewPropertyAnimatorListenerAdapter {
        public C2528b() {
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo5149b(View view) {
            WindowDecorActionBar tVar = WindowDecorActionBar.this;
            tVar.f11135u = null;
            tVar.f11118d.requestLayout();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: tencent.j.t$c */
    /* loaded from: classes.dex */
    public class C2529c implements ViewPropertyAnimatorUpdateListener {
        public C2529c() {
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: tencent.j.t$d */
    /* loaded from: classes.dex */
    public class C2530d extends ActionMode implements MenuBuilder.AbstractC3572a {

        /* renamed from: c */
        public final Context f11141c;

        /* renamed from: d */
        public final MenuBuilder f11142d;

        /* renamed from: e */
        public ActionMode.AbstractC3324a f11143e;

        /* renamed from: f */
        public WeakReference<View> f11144f;

        public C2530d(Context context, ActionMode.AbstractC3324a aVar) {
            this.f11141c = context;
            this.f11143e = aVar;
            MenuBuilder gVar = new MenuBuilder(context);
            gVar.f15137l = 1;
            this.f11142d = gVar;
            gVar.f15130e = this;
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: a */
        public boolean mo6654a(MenuBuilder gVar, MenuItem menuItem) {
            ActionMode.AbstractC3324a aVar = this.f11143e;
            if (aVar != null) {
                return aVar.mo6922c(this, menuItem);
            }
            return false;
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: b */
        public void mo6653b(MenuBuilder gVar) {
            if (this.f11143e != null) {
                mo6932i();
                ActionMenuPresenter cVar = WindowDecorActionBar.this.f11120f.f16625d;
                if (cVar != null) {
                    cVar.m5220p();
                }
            }
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: c */
        public void mo6938c() {
            WindowDecorActionBar tVar = WindowDecorActionBar.this;
            if (tVar.f11123i == this) {
                boolean z = tVar.f11131q;
                boolean z2 = tVar.f11132r;
                boolean z3 = true;
                if (z || z2) {
                    z3 = false;
                }
                if (!z3) {
                    tVar.f11124j = this;
                    tVar.f11125k = this.f11143e;
                } else {
                    this.f11143e.mo6923b(this);
                }
                this.f11143e = null;
                WindowDecorActionBar.this.m7961s(false);
                ActionBarContextView actionBarContextView = WindowDecorActionBar.this.f11120f;
                if (actionBarContextView.f163k == null) {
                    actionBarContextView.m12532h();
                }
                WindowDecorActionBar.this.f11119e.mo5095m().sendAccessibilityEvent(32);
                WindowDecorActionBar tVar2 = WindowDecorActionBar.this;
                tVar2.f11117c.setHideOnContentScrollEnabled(tVar2.f11137w);
                WindowDecorActionBar.this.f11123i = null;
            }
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: d */
        public View mo6937d() {
            WeakReference<View> weakReference = this.f11144f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: e */
        public Menu mo6936e() {
            return this.f11142d;
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: f */
        public MenuInflater mo6935f() {
            return new SupportMenuInflater(this.f11141c);
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: g */
        public CharSequence mo6934g() {
            return WindowDecorActionBar.this.f11120f.getSubtitle();
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: h */
        public CharSequence mo6933h() {
            return WindowDecorActionBar.this.f11120f.getTitle();
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: i */
        public void mo6932i() {
            if (WindowDecorActionBar.this.f11123i == this) {
                this.f11142d.m6673B();
                try {
                    this.f11143e.mo6924a(this, this.f11142d);
                } finally {
                    this.f11142d.m6674A();
                }
            }
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: j */
        public boolean mo6931j() {
            return WindowDecorActionBar.this.f11120f.f171s;
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: k */
        public void mo6930k(View view) {
            WindowDecorActionBar.this.f11120f.setCustomView(view);
            this.f11144f = new WeakReference<>(view);
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: l */
        public void mo6929l(int i) {
            WindowDecorActionBar.this.f11120f.setSubtitle(WindowDecorActionBar.this.f11115a.getResources().getString(i));
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: m */
        public void mo6928m(CharSequence charSequence) {
            WindowDecorActionBar.this.f11120f.setSubtitle(charSequence);
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: n */
        public void mo6927n(int i) {
            WindowDecorActionBar.this.f11120f.setTitle(WindowDecorActionBar.this.f11115a.getResources().getString(i));
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: o */
        public void mo6926o(CharSequence charSequence) {
            WindowDecorActionBar.this.f11120f.setTitle(charSequence);
        }

        @Override // tencent.p426n.ActionMode
        /* renamed from: p */
        public void mo6925p(boolean z) {
            this.f14076b = z;
            WindowDecorActionBar.this.f11120f.setTitleOptional(z);
        }
    }

    public WindowDecorActionBar(Activity activity, boolean z) {
        new ArrayList();
        View decorView = activity.getWindow().getDecorView();
        m7960t(decorView);
        if (!z) {
            this.f11121g = decorView.findViewById(16908290);
        }
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: b */
    public boolean mo7974b() {
        DecorToolbar sVar = this.f11119e;
        if (sVar == null || !sVar.mo5093o()) {
            return false;
        }
        this.f11119e.collapseActionView();
        return true;
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: c */
    public void mo7973c(boolean z) {
        if (z != this.f11126l) {
            this.f11126l = z;
            int size = this.f11127m.size();
            for (int i = 0; i < size; i++) {
                this.f11127m.get(i).m8065a(z);
            }
        }
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: d */
    public int mo7972d() {
        return this.f11119e.mo5091q();
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: e */
    public Context mo7971e() {
        if (this.f11116b == null) {
            TypedValue typedValue = new TypedValue();
            this.f11115a.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f11116b = new ContextThemeWrapper(this.f11115a, i);
            } else {
                this.f11116b = this.f11115a;
            }
        }
        return this.f11116b;
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: f */
    public void mo7970f() {
        if (!this.f11131q) {
            this.f11131q = true;
            m7958v(false);
        }
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: h */
    public void mo7969h(Configuration configuration) {
        m7959u(this.f11115a.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: j */
    public boolean mo7968j(int i, KeyEvent keyEvent) {
        MenuBuilder gVar;
        C2530d dVar = this.f11123i;
        if (dVar == null || (gVar = dVar.f11142d) == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        gVar.setQwertyMode(z);
        return gVar.performShortcut(i, keyEvent, 0);
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: m */
    public void mo7967m(boolean z) {
        if (!this.f11122h) {
            mo7966n(z);
        }
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: n */
    public void mo7966n(boolean z) {
        int i = z ? 4 : 0;
        int q = this.f11119e.mo5091q();
        this.f11122h = true;
        this.f11119e.mo5092p((i & 4) | ((-5) & q));
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: o */
    public void mo7965o(boolean z) {
        ViewPropertyAnimatorCompatSet gVar;
        this.f11136v = z;
        if (!z && (gVar = this.f11135u) != null) {
            gVar.m6913a();
        }
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: p */
    public void mo7964p(CharSequence charSequence) {
        this.f11119e.setWindowTitle(charSequence);
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: q */
    public void mo7963q() {
        if (this.f11131q) {
            this.f11131q = false;
            m7958v(false);
        }
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: r */
    public ActionMode mo7962r(ActionMode.AbstractC3324a aVar) {
        C2530d dVar = this.f11123i;
        if (dVar != null) {
            dVar.mo6938c();
        }
        this.f11117c.setHideOnContentScrollEnabled(false);
        this.f11120f.m12532h();
        C2530d dVar2 = new C2530d(this.f11120f.getContext(), aVar);
        dVar2.f11142d.m6673B();
        try {
            if (!dVar2.f11143e.mo6921d(dVar2, dVar2.f11142d)) {
                return null;
            }
            this.f11123i = dVar2;
            dVar2.mo6932i();
            this.f11120f.m12534f(dVar2);
            m7961s(true);
            this.f11120f.sendAccessibilityEvent(32);
            return dVar2;
        } finally {
            dVar2.f11142d.m6674A();
        }
    }

    /* renamed from: s */
    public void m7961s(boolean z) {
        ViewPropertyAnimatorCompat xVar;
        ViewPropertyAnimatorCompat xVar2;
        if (z) {
            if (!this.f11133s) {
                this.f11133s = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f11117c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m7958v(false);
            }
        } else if (this.f11133s) {
            this.f11133s = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f11117c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m7958v(false);
        }
        ActionBarContainer actionBarContainer = this.f11118d;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (actionBarContainer.isLaidOut()) {
            if (z) {
                xVar = this.f11119e.mo5087u(4, 100L);
                xVar2 = this.f11120f.m5245e(0, 200L);
            } else {
                xVar2 = this.f11119e.mo5087u(0, 200L);
                xVar = this.f11120f.m5245e(8, 100L);
            }
            ViewPropertyAnimatorCompatSet gVar = new ViewPropertyAnimatorCompatSet();
            gVar.f14134a.add(xVar);
            View view = xVar.f15300a.get();
            long duration = view != null ? view.animate().getDuration() : 0L;
            View view2 = xVar2.f15300a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(duration);
            }
            gVar.f14134a.add(xVar2);
            gVar.m6912b();
        } else if (z) {
            this.f11119e.mo5097k(4);
            this.f11120f.setVisibility(0);
        } else {
            this.f11119e.mo5097k(0);
            this.f11120f.setVisibility(8);
        }
    }

    /* renamed from: t */
    public final void m7960t(View view) {
        DecorToolbar sVar;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        this.f11117c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(R.id.action_bar);
        if (findViewById instanceof DecorToolbar) {
            sVar = (DecorToolbar) findViewById;
        } else if (findViewById instanceof Toolbar) {
            sVar = ((Toolbar) findViewById).getWrapper();
        } else {
            StringBuilder T = outline.m3646T("Can't make a decor toolbar out of ");
            T.append(findViewById != null ? findViewById.getClass().getSimpleName() : "null");
            throw new IllegalStateException(T.toString());
        }
        this.f11119e = sVar;
        this.f11120f = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
        this.f11118d = actionBarContainer;
        DecorToolbar sVar2 = this.f11119e;
        if (sVar2 == null || this.f11120f == null || actionBarContainer == null) {
            throw new IllegalStateException(WindowDecorActionBar.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f11115a = sVar2.mo5105c();
        boolean z = (this.f11119e.mo5091q() & 4) != 0;
        if (z) {
            this.f11122h = true;
        }
        Context context = this.f11115a;
        this.f11119e.mo5094n((context.getApplicationInfo().targetSdkVersion < 14) || z);
        m7959u(context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f11115a.obtainStyledAttributes(null, C2348b.f10440a, R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f11117c;
            if (actionBarOverlayLayout2.f187h) {
                this.f11137w = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            } else {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f11118d;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: u */
    public final void m7959u(boolean z) {
        this.f11128n = z;
        if (!z) {
            this.f11119e.mo5096l(null);
            this.f11118d.setTabContainer(null);
        } else {
            this.f11118d.setTabContainer(null);
            this.f11119e.mo5096l(null);
        }
        boolean z2 = true;
        boolean z3 = this.f11119e.mo5088t() == 2;
        this.f11119e.mo5084x(!this.f11128n && z3);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f11117c;
        if (this.f11128n || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z2);
    }

    /* renamed from: v */
    public final void m7958v(boolean z) {
        View view;
        int[] iArr;
        View view2;
        View view3;
        int[] iArr2;
        if (this.f11133s || (!this.f11131q && !this.f11132r)) {
            if (!this.f11134t) {
                this.f11134t = true;
                ViewPropertyAnimatorCompatSet gVar = this.f11135u;
                if (gVar != null) {
                    gVar.m6913a();
                }
                this.f11118d.setVisibility(0);
                if (this.f11129o != 0 || (!this.f11136v && !z)) {
                    this.f11118d.setAlpha(1.0f);
                    this.f11118d.setTranslationY(0.0f);
                    if (this.f11130p && (view2 = this.f11121g) != null) {
                        view2.setTranslationY(0.0f);
                    }
                    this.f11139y.mo5149b(null);
                } else {
                    this.f11118d.setTranslationY(0.0f);
                    float f = -this.f11118d.getHeight();
                    if (z) {
                        this.f11118d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.f11118d.setTranslationY(f);
                    ViewPropertyAnimatorCompatSet gVar2 = new ViewPropertyAnimatorCompatSet();
                    ViewPropertyAnimatorCompat b = ViewCompat.m6537b(this.f11118d);
                    b.m6500h(0.0f);
                    b.m6502f(this.f11140z);
                    if (!gVar2.f14138e) {
                        gVar2.f14134a.add(b);
                    }
                    if (this.f11130p && (view3 = this.f11121g) != null) {
                        view3.setTranslationY(f);
                        ViewPropertyAnimatorCompat b2 = ViewCompat.m6537b(this.f11121g);
                        b2.m6500h(0.0f);
                        if (!gVar2.f14138e) {
                            gVar2.f14134a.add(b2);
                        }
                    }
                    Interpolator interpolator = f11114B;
                    boolean z2 = gVar2.f14138e;
                    if (!z2) {
                        gVar2.f14136c = interpolator;
                    }
                    if (!z2) {
                        gVar2.f14135b = 250L;
                    }
                    ViewPropertyAnimatorListener yVar = this.f11139y;
                    if (!z2) {
                        gVar2.f14137d = yVar;
                    }
                    this.f11135u = gVar2;
                    gVar2.m6912b();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.f11117c;
                if (actionBarOverlayLayout != null) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
            }
        } else if (this.f11134t) {
            this.f11134t = false;
            ViewPropertyAnimatorCompatSet gVar3 = this.f11135u;
            if (gVar3 != null) {
                gVar3.m6913a();
            }
            if (this.f11129o != 0 || (!this.f11136v && !z)) {
                this.f11138x.mo5149b(null);
                return;
            }
            this.f11118d.setAlpha(1.0f);
            this.f11118d.setTransitioning(true);
            ViewPropertyAnimatorCompatSet gVar4 = new ViewPropertyAnimatorCompatSet();
            float f2 = -this.f11118d.getHeight();
            if (z) {
                this.f11118d.getLocationInWindow(new int[]{0, 0});
                f2 -= iArr[1];
            }
            ViewPropertyAnimatorCompat b3 = ViewCompat.m6537b(this.f11118d);
            b3.m6500h(f2);
            b3.m6502f(this.f11140z);
            if (!gVar4.f14138e) {
                gVar4.f14134a.add(b3);
            }
            if (this.f11130p && (view = this.f11121g) != null) {
                ViewPropertyAnimatorCompat b4 = ViewCompat.m6537b(view);
                b4.m6500h(f2);
                if (!gVar4.f14138e) {
                    gVar4.f14134a.add(b4);
                }
            }
            Interpolator interpolator2 = f11113A;
            boolean z3 = gVar4.f14138e;
            if (!z3) {
                gVar4.f14136c = interpolator2;
            }
            if (!z3) {
                gVar4.f14135b = 250L;
            }
            ViewPropertyAnimatorListener yVar2 = this.f11138x;
            if (!z3) {
                gVar4.f14137d = yVar2;
            }
            this.f11135u = gVar4;
            gVar4.m6912b();
        }
    }

    public WindowDecorActionBar(Dialog dialog) {
        new ArrayList();
        m7960t(dialog.getWindow().getDecorView());
    }
}

package android.support.p036v7.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.p025v4.app.NavUtils;
import android.support.p025v4.view.KeyEventDispatcher;
import android.support.p025v4.view.LayoutInflaterCompat;
import android.support.p025v4.view.OnApplyWindowInsetsListener;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewPropertyAnimatorCompat;
import android.support.p025v4.view.ViewPropertyAnimatorListener;
import android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter;
import android.support.p025v4.view.WindowInsetsCompat;
import android.support.p036v7.app.ActionBarDrawerToggle;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.view.ActionMode;
import android.support.p036v7.view.ContextThemeWrapper;
import android.support.p036v7.view.SupportActionModeWrapper;
import android.support.p036v7.view.SupportMenuInflater;
import android.support.p036v7.view.WindowCallbackWrapper;
import android.support.p036v7.view.menu.ListMenuPresenter;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.view.menu.MenuView;
import android.support.p036v7.widget.ActionBarContextView;
import android.support.p036v7.widget.AppCompatDrawableManager;
import android.support.p036v7.widget.C0776by;
import android.support.p036v7.widget.ContentFrameLayout;
import android.support.p036v7.widget.DecorContentParent;
import android.support.p036v7.widget.FitWindowsViewGroup;
import android.support.p036v7.widget.TintTypedArray;
import android.support.p036v7.widget.Toolbar;
import android.support.p036v7.widget.VectorEnabledTintResources;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.Thread;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.app.f */
/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.AbstractC0605a, LayoutInflater.Factory2 {

    /* renamed from: u */
    private static final boolean f2780u;

    /* renamed from: v */
    private static final int[] f2781v;

    /* renamed from: w */
    private static boolean f2782w;

    /* renamed from: A */
    private C0559h f2783A;

    /* renamed from: C */
    private boolean f2785C;

    /* renamed from: D */
    private ViewGroup f2786D;

    /* renamed from: E */
    private TextView f2787E;

    /* renamed from: F */
    private View f2788F;

    /* renamed from: G */
    private boolean f2789G;

    /* renamed from: H */
    private boolean f2790H;

    /* renamed from: I */
    private boolean f2791I;

    /* renamed from: J */
    private C0558g[] f2792J;

    /* renamed from: K */
    private C0558g f2793K;

    /* renamed from: L */
    private boolean f2794L;

    /* renamed from: N */
    private boolean f2796N;

    /* renamed from: O */
    private C0555e f2797O;

    /* renamed from: Q */
    private boolean f2799Q;

    /* renamed from: R */
    private Rect f2800R;

    /* renamed from: S */
    private Rect f2801S;

    /* renamed from: T */
    private AppCompatViewInflater f2802T;

    /* renamed from: a */
    final Context f2803a;

    /* renamed from: b */
    final Window f2804b;

    /* renamed from: c */
    final Window.Callback f2805c;

    /* renamed from: d */
    final Window.Callback f2806d;

    /* renamed from: e */
    final AppCompatCallback f2807e;

    /* renamed from: f */
    ActionBar f2808f;

    /* renamed from: g */
    MenuInflater f2809g;

    /* renamed from: h */
    ActionMode f2810h;

    /* renamed from: i */
    ActionBarContextView f2811i;

    /* renamed from: j */
    PopupWindow f2812j;

    /* renamed from: k */
    Runnable f2813k;

    /* renamed from: m */
    boolean f2815m;

    /* renamed from: n */
    boolean f2816n;

    /* renamed from: o */
    boolean f2817o;

    /* renamed from: p */
    boolean f2818p;

    /* renamed from: q */
    boolean f2819q;

    /* renamed from: r */
    boolean f2820r;

    /* renamed from: s */
    boolean f2821s;

    /* renamed from: t */
    int f2822t;

    /* renamed from: x */
    private CharSequence f2823x;

    /* renamed from: y */
    private DecorContentParent f2824y;

    /* renamed from: z */
    private C0551b f2825z;

    /* renamed from: l */
    ViewPropertyAnimatorCompat f2814l = null;

    /* renamed from: B */
    private boolean f2784B = true;

    /* renamed from: M */
    private int f2795M = -100;

    /* renamed from: P */
    private final Runnable f2798P = new Runnable() { // from class: android.support.v7.app.f.2
        @Override // java.lang.Runnable
        public void run() {
            if ((AppCompatDelegateImpl.this.f2822t & 1) != 0) {
                AppCompatDelegateImpl.this.m23284g(0);
            }
            if ((AppCompatDelegateImpl.this.f2822t & 4096) != 0) {
                AppCompatDelegateImpl.this.m23284g(108);
            }
            AppCompatDelegateImpl fVar = AppCompatDelegateImpl.this;
            fVar.f2821s = false;
            fVar.f2822t = 0;
        }
    };

    /* renamed from: a */
    void m23310a(ViewGroup viewGroup) {
    }

    static {
        f2780u = Build.VERSION.SDK_INT < 21;
        f2781v = new int[]{16842836};
        if (f2780u && !f2782w) {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: android.support.v7.app.f.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    if (m23260a(th)) {
                        Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
                        notFoundException.initCause(th.getCause());
                        notFoundException.setStackTrace(th.getStackTrace());
                        defaultUncaughtExceptionHandler.uncaughtException(thread, notFoundException);
                        return;
                    }
                    defaultUncaughtExceptionHandler.uncaughtException(thread, th);
                }

                /* renamed from: a */
                private boolean m23260a(Throwable th) {
                    String message;
                    if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                        return false;
                    }
                    return message.contains("drawable") || message.contains("Drawable");
                }
            });
            f2782w = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Context context, Window window, AppCompatCallback dVar) {
        this.f2803a = context;
        this.f2804b = window;
        this.f2807e = dVar;
        this.f2805c = this.f2804b.getCallback();
        Window.Callback callback = this.f2805c;
        if (!(callback instanceof C0554d)) {
            this.f2806d = new C0554d(callback);
            this.f2804b.setCallback(this.f2806d);
            TintTypedArray a = TintTypedArray.m22006a(context, (AttributeSet) null, f2781v);
            Drawable b = a.m22004b(0);
            if (b != null) {
                this.f2804b.setBackgroundDrawable(b);
            }
            a.m22013a();
            return;
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: a */
    public void mo23323a(Bundle bundle) {
        Window.Callback callback = this.f2805c;
        if (callback instanceof Activity) {
            String str = null;
            try {
                str = NavUtils.m24528b((Activity) callback);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                ActionBar l = m23276l();
                if (l == null) {
                    this.f2799Q = true;
                } else {
                    l.mo23206e(true);
                }
            }
        }
        if (bundle != null && this.f2795M == -100) {
            this.f2795M = bundle.getInt("appcompat:local_night_mode", -100);
        }
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: b */
    public void mo23304b(Bundle bundle) {
        m23265v();
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: a */
    public ActionBar mo23329a() {
        m23266u();
        return this.f2808f;
    }

    /* renamed from: l */
    final ActionBar m23276l() {
        return this.f2808f;
    }

    /* renamed from: m */
    final Window.Callback m23274m() {
        return this.f2804b.getCallback();
    }

    /* renamed from: u */
    private void m23266u() {
        m23265v();
        if (this.f2815m && this.f2808f == null) {
            Window.Callback callback = this.f2805c;
            if (callback instanceof Activity) {
                this.f2808f = new WindowDecorActionBar((Activity) callback, this.f2816n);
            } else if (callback instanceof Dialog) {
                this.f2808f = new WindowDecorActionBar((Dialog) callback);
            }
            ActionBar aVar = this.f2808f;
            if (aVar != null) {
                aVar.mo23206e(this.f2799Q);
            }
        }
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: a */
    public void mo23316a(Toolbar toolbar) {
        if (this.f2805c instanceof Activity) {
            ActionBar a = mo23329a();
            if (!(a instanceof WindowDecorActionBar)) {
                this.f2809g = null;
                if (a != null) {
                    a.mo23234g();
                }
                if (toolbar != null) {
                    ToolbarActionBar iVar = new ToolbarActionBar(toolbar, ((Activity) this.f2805c).getTitle(), this.f2806d);
                    this.f2808f = iVar;
                    this.f2804b.setCallback(iVar.m23233h());
                } else {
                    this.f2808f = null;
                    this.f2804b.setCallback(this.f2806d);
                }
                mo23287f();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    /* renamed from: n */
    final Context m23273n() {
        ActionBar a = mo23329a();
        Context b = a != null ? a.mo23211b() : null;
        return b == null ? this.f2803a : b;
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: b */
    public MenuInflater mo23307b() {
        if (this.f2809g == null) {
            m23266u();
            ActionBar aVar = this.f2808f;
            this.f2809g = new SupportMenuInflater(aVar != null ? aVar.mo23211b() : this.f2803a);
        }
        return this.f2809g;
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: a */
    public <T extends View> T mo23328a(int i) {
        m23265v();
        return (T) this.f2804b.findViewById(i);
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: a */
    public void mo23324a(Configuration configuration) {
        ActionBar a;
        if (this.f2815m && this.f2785C && (a = mo23329a()) != null) {
            a.mo23217a(configuration);
        }
        AppCompatDrawableManager.m21780a().m21777a(this.f2803a);
        mo23279j();
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: c */
    public void mo23298c() {
        mo23279j();
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: d */
    public void mo23293d() {
        ActionBar a = mo23329a();
        if (a != null) {
            a.mo23204f(false);
        }
        C0555e eVar = this.f2797O;
        if (eVar != null) {
            eVar.m23254d();
        }
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: e */
    public void mo23290e() {
        ActionBar a = mo23329a();
        if (a != null) {
            a.mo23204f(true);
        }
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: a */
    public void mo23313a(View view) {
        m23265v();
        ViewGroup viewGroup = (ViewGroup) this.f2786D.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f2805c.onContentChanged();
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: b */
    public void mo23306b(int i) {
        m23265v();
        ViewGroup viewGroup = (ViewGroup) this.f2786D.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f2803a).inflate(i, viewGroup);
        this.f2805c.onContentChanged();
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: a */
    public void mo23312a(View view, ViewGroup.LayoutParams layoutParams) {
        m23265v();
        ViewGroup viewGroup = (ViewGroup) this.f2786D.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f2805c.onContentChanged();
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: b */
    public void mo23299b(View view, ViewGroup.LayoutParams layoutParams) {
        m23265v();
        ((ViewGroup) this.f2786D.findViewById(16908290)).addView(view, layoutParams);
        this.f2805c.onContentChanged();
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: c */
    public void mo23295c(Bundle bundle) {
        int i = this.f2795M;
        if (i != -100) {
            bundle.putInt("appcompat:local_night_mode", i);
        }
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: g */
    public void mo23285g() {
        if (this.f2821s) {
            this.f2804b.getDecorView().removeCallbacks(this.f2798P);
        }
        this.f2820r = true;
        ActionBar aVar = this.f2808f;
        if (aVar != null) {
            aVar.mo23234g();
        }
        C0555e eVar = this.f2797O;
        if (eVar != null) {
            eVar.m23254d();
        }
    }

    /* renamed from: v */
    private void m23265v() {
        if (!this.f2785C) {
            this.f2786D = m23264w();
            CharSequence o = m23272o();
            if (!TextUtils.isEmpty(o)) {
                DecorContentParent ahVar = this.f2824y;
                if (ahVar != null) {
                    ahVar.setWindowTitle(o);
                } else if (m23276l() != null) {
                    m23276l().mo23214a(o);
                } else {
                    TextView textView = this.f2787E;
                    if (textView != null) {
                        textView.setText(o);
                    }
                }
            }
            m23263x();
            m23310a(this.f2786D);
            this.f2785C = true;
            C0558g a = m23325a(0, false);
            if (this.f2820r) {
                return;
            }
            if (a == null || a.f2856j == null) {
                m23278j(108);
            }
        }
    }

    /* renamed from: w */
    private ViewGroup m23264w() {
        ViewGroup viewGroup;
        Context context;
        TypedArray obtainStyledAttributes = this.f2803a.obtainStyledAttributes(C0512a.C0522j.AppCompatTheme);
        if (obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTheme_windowActionBar)) {
            if (obtainStyledAttributes.getBoolean(C0512a.C0522j.AppCompatTheme_windowNoTitle, false)) {
                mo23297c(1);
            } else if (obtainStyledAttributes.getBoolean(C0512a.C0522j.AppCompatTheme_windowActionBar, false)) {
                mo23297c(108);
            }
            if (obtainStyledAttributes.getBoolean(C0512a.C0522j.AppCompatTheme_windowActionBarOverlay, false)) {
                mo23297c(109);
            }
            if (obtainStyledAttributes.getBoolean(C0512a.C0522j.AppCompatTheme_windowActionModeOverlay, false)) {
                mo23297c(10);
            }
            this.f2818p = obtainStyledAttributes.getBoolean(C0512a.C0522j.AppCompatTheme_android_windowIsFloating, false);
            obtainStyledAttributes.recycle();
            this.f2804b.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.f2803a);
            if (this.f2819q) {
                if (this.f2817o) {
                    viewGroup = (ViewGroup) from.inflate(C0512a.C0519g.abc_screen_simple_overlay_action_mode, (ViewGroup) null);
                } else {
                    viewGroup = (ViewGroup) from.inflate(C0512a.C0519g.abc_screen_simple, (ViewGroup) null);
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    ViewCompat.m23689a(viewGroup, new OnApplyWindowInsetsListener() { // from class: android.support.v7.app.f.3
                        @Override // android.support.p025v4.view.OnApplyWindowInsetsListener
                        /* renamed from: a */
                        public WindowInsetsCompat mo3359a(View view, WindowInsetsCompat adVar) {
                            int b = adVar.m23768b();
                            int h = AppCompatDelegateImpl.this.m23282h(b);
                            if (b != h) {
                                adVar = adVar.m23771a(adVar.m23772a(), h, adVar.m23767c(), adVar.m23766d());
                            }
                            return ViewCompat.m23691a(view, adVar);
                        }
                    });
                } else {
                    ((FitWindowsViewGroup) viewGroup).setOnFitSystemWindowsListener(new FitWindowsViewGroup.AbstractC0739a() { // from class: android.support.v7.app.f.4
                        @Override // android.support.p036v7.widget.FitWindowsViewGroup.AbstractC0739a
                        /* renamed from: a */
                        public void mo22268a(Rect rect) {
                            rect.top = AppCompatDelegateImpl.this.m23282h(rect.top);
                        }
                    });
                }
            } else if (this.f2818p) {
                viewGroup = (ViewGroup) from.inflate(C0512a.C0519g.abc_dialog_title_material, (ViewGroup) null);
                this.f2816n = false;
                this.f2815m = false;
            } else if (this.f2815m) {
                TypedValue typedValue = new TypedValue();
                this.f2803a.getTheme().resolveAttribute(C0512a.C0513a.actionBarTheme, typedValue, true);
                if (typedValue.resourceId != 0) {
                    context = new ContextThemeWrapper(this.f2803a, typedValue.resourceId);
                } else {
                    context = this.f2803a;
                }
                viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(C0512a.C0519g.abc_screen_toolbar, (ViewGroup) null);
                this.f2824y = (DecorContentParent) viewGroup.findViewById(C0512a.C0518f.decor_content_parent);
                this.f2824y.setWindowCallback(m23274m());
                if (this.f2816n) {
                    this.f2824y.mo22327a(109);
                }
                if (this.f2789G) {
                    this.f2824y.mo22327a(2);
                }
                if (this.f2790H) {
                    this.f2824y.mo22327a(5);
                }
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                if (this.f2824y == null) {
                    this.f2787E = (TextView) viewGroup.findViewById(C0512a.C0518f.title);
                }
                C0776by.m21891b(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C0512a.C0518f.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) this.f2804b.findViewById(16908290);
                if (viewGroup2 != null) {
                    while (viewGroup2.getChildCount() > 0) {
                        View childAt = viewGroup2.getChildAt(0);
                        viewGroup2.removeViewAt(0);
                        contentFrameLayout.addView(childAt);
                    }
                    viewGroup2.setId(-1);
                    contentFrameLayout.setId(16908290);
                    if (viewGroup2 instanceof FrameLayout) {
                        ((FrameLayout) viewGroup2).setForeground(null);
                    }
                }
                this.f2804b.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new ContentFrameLayout.AbstractC0632a() { // from class: android.support.v7.app.f.5
                    @Override // android.support.p036v7.widget.ContentFrameLayout.AbstractC0632a
                    /* renamed from: a */
                    public void mo22813a() {
                    }

                    @Override // android.support.p036v7.widget.ContentFrameLayout.AbstractC0632a
                    /* renamed from: b */
                    public void mo22812b() {
                        AppCompatDelegateImpl.this.m23267t();
                    }
                });
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f2815m + ", windowActionBarOverlay: " + this.f2816n + ", android:windowIsFloating: " + this.f2818p + ", windowActionModeOverlay: " + this.f2817o + ", windowNoTitle: " + this.f2819q + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    /* renamed from: x */
    private void m23263x() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f2786D.findViewById(16908290);
        View decorView = this.f2804b.getDecorView();
        contentFrameLayout.m22815a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f2803a.obtainStyledAttributes(C0512a.C0522j.AppCompatTheme);
        obtainStyledAttributes.getValue(C0512a.C0522j.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(C0512a.C0522j.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTheme_windowFixedWidthMajor)) {
            obtainStyledAttributes.getValue(C0512a.C0522j.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTheme_windowFixedWidthMinor)) {
            obtainStyledAttributes.getValue(C0512a.C0522j.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTheme_windowFixedHeightMajor)) {
            obtainStyledAttributes.getValue(C0512a.C0522j.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTheme_windowFixedHeightMinor)) {
            obtainStyledAttributes.getValue(C0512a.C0522j.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: c */
    public boolean mo23297c(int i) {
        int k = m23277k(i);
        if (this.f2819q && k == 108) {
            return false;
        }
        if (this.f2815m && k == 1) {
            this.f2815m = false;
        }
        switch (k) {
            case 1:
                m23262y();
                this.f2819q = true;
                return true;
            case 2:
                m23262y();
                this.f2789G = true;
                return true;
            case 5:
                m23262y();
                this.f2790H = true;
                return true;
            case 10:
                m23262y();
                this.f2817o = true;
                return true;
            case 108:
                m23262y();
                this.f2815m = true;
                return true;
            case 109:
                m23262y();
                this.f2816n = true;
                return true;
            default:
                return this.f2804b.requestFeature(k);
        }
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: a */
    public final void mo23308a(CharSequence charSequence) {
        this.f2823x = charSequence;
        DecorContentParent ahVar = this.f2824y;
        if (ahVar != null) {
            ahVar.setWindowTitle(charSequence);
        } else if (m23276l() != null) {
            m23276l().mo23214a(charSequence);
        } else {
            TextView textView = this.f2787E;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    /* renamed from: o */
    final CharSequence m23272o() {
        Window.Callback callback = this.f2805c;
        if (callback instanceof Activity) {
            return ((Activity) callback).getTitle();
        }
        return this.f2823x;
    }

    /* renamed from: d */
    void m23292d(int i) {
        if (i == 108) {
            ActionBar a = mo23329a();
            if (a != null) {
                a.mo23203g(false);
            }
        } else if (i == 0) {
            C0558g a2 = m23325a(i, true);
            if (a2.f2861o) {
                m23319a(a2, false);
            }
        }
    }

    /* renamed from: e */
    void m23289e(int i) {
        ActionBar a;
        if (i == 108 && (a = mo23329a()) != null) {
            a.mo23203g(true);
        }
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
    /* renamed from: a */
    public boolean mo22839a(MenuBuilder hVar, MenuItem menuItem) {
        C0558g a;
        Window.Callback m = m23274m();
        if (m == null || this.f2820r || (a = m23314a((Menu) hVar.mo22886q())) == null) {
            return false;
        }
        return m.onMenuItemSelected(a.f2847a, menuItem);
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
    /* renamed from: a */
    public void mo22840a(MenuBuilder hVar) {
        m23317a(hVar, true);
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: a */
    public ActionMode mo23318a(ActionMode.AbstractC0592a aVar) {
        AppCompatCallback dVar;
        if (aVar != null) {
            ActionMode bVar = this.f2810h;
            if (bVar != null) {
                bVar.mo23089c();
            }
            C0552c cVar = new C0552c(aVar);
            ActionBar a = mo23329a();
            if (a != null) {
                this.f2810h = a.mo23216a(cVar);
                ActionMode bVar2 = this.f2810h;
                if (!(bVar2 == null || (dVar = this.f2807e) == null)) {
                    dVar.onSupportActionModeStarted(bVar2);
                }
            }
            if (this.f2810h == null) {
                this.f2810h = m23301b(cVar);
            }
            return this.f2810h;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: f */
    public void mo23287f() {
        ActionBar a = mo23329a();
        if (a == null || !a.mo23235e()) {
            m23278j(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    android.support.p036v7.view.ActionMode m23301b(android.support.p036v7.view.ActionMode.AbstractC0592a r8) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.app.AppCompatDelegateImpl.m23301b(android.support.v7.view.b$a):android.support.v7.view.b");
    }

    /* renamed from: p */
    final boolean m23271p() {
        ViewGroup viewGroup;
        return this.f2785C && (viewGroup = this.f2786D) != null && ViewCompat.m23651w(viewGroup);
    }

    /* renamed from: q */
    public boolean m23270q() {
        return this.f2784B;
    }

    /* renamed from: r */
    void m23269r() {
        ViewPropertyAnimatorCompat zVar = this.f2814l;
        if (zVar != null) {
            zVar.m23619b();
        }
    }

    /* renamed from: s */
    boolean m23268s() {
        ActionMode bVar = this.f2810h;
        if (bVar != null) {
            bVar.mo23089c();
            return true;
        }
        ActionBar a = mo23329a();
        return a != null && a.mo23205f();
    }

    /* renamed from: a */
    boolean m23326a(int i, KeyEvent keyEvent) {
        ActionBar a = mo23329a();
        if (a != null && a.mo23218a(i, keyEvent)) {
            return true;
        }
        C0558g gVar = this.f2793K;
        if (gVar == null || !m23321a(gVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            if (this.f2793K == null) {
                C0558g a2 = m23325a(0, true);
                m23302b(a2, keyEvent);
                boolean a3 = m23321a(a2, keyEvent.getKeyCode(), keyEvent, 1);
                a2.f2859m = false;
                if (a3) {
                    return true;
                }
            }
            return false;
        }
        C0558g gVar2 = this.f2793K;
        if (gVar2 != null) {
            gVar2.f2860n = true;
        }
        return true;
    }

    /* renamed from: a */
    boolean m23315a(KeyEvent keyEvent) {
        View decorView;
        Window.Callback callback = this.f2805c;
        boolean z = true;
        if (((callback instanceof KeyEventDispatcher.AbstractC0485a) || (callback instanceof AppCompatDialog)) && (decorView = this.f2804b.getDecorView()) != null && KeyEventDispatcher.m23746a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f2805c.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z = false;
        }
        return z ? m23296c(keyCode, keyEvent) : m23305b(keyCode, keyEvent);
    }

    /* renamed from: b */
    boolean m23305b(int i, KeyEvent keyEvent) {
        if (i == 4) {
            boolean z = this.f2794L;
            this.f2794L = false;
            C0558g a = m23325a(0, false);
            if (a != null && a.f2861o) {
                if (!z) {
                    m23319a(a, true);
                }
                return true;
            } else if (m23268s()) {
                return true;
            }
        } else if (i == 82) {
            m23288e(0, keyEvent);
            return true;
        }
        return false;
    }

    /* renamed from: c */
    boolean m23296c(int i, KeyEvent keyEvent) {
        boolean z = true;
        if (i == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z = false;
            }
            this.f2794L = z;
        } else if (i == 82) {
            m23291d(0, keyEvent);
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public View m23311a(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z = false;
        if (this.f2802T == null) {
            String string = this.f2803a.obtainStyledAttributes(C0512a.C0522j.AppCompatTheme).getString(C0512a.C0522j.AppCompatTheme_viewInflaterClass);
            if (string == null || AppCompatViewInflater.class.getName().equals(string)) {
                this.f2802T = new AppCompatViewInflater();
            } else {
                try {
                    this.f2802T = (AppCompatViewInflater) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f2802T = new AppCompatViewInflater();
                }
            }
        }
        if (!f2780u) {
            z = false;
        } else if (!(attributeSet instanceof XmlPullParser)) {
            z = m23309a((ViewParent) view);
        } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
            z = true;
        }
        return this.f2802T.createView(view, str, context, attributeSet, z, f2780u, true, VectorEnabledTintResources.m21932a());
    }

    /* renamed from: a */
    private boolean m23309a(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f2804b.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ViewCompat.m23648z((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: i */
    public void mo23281i() {
        LayoutInflater from = LayoutInflater.from(this.f2803a);
        if (from.getFactory() == null) {
            LayoutInflaterCompat.m23745a(from, this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m23311a(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* renamed from: a */
    private void m23320a(C0558g gVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (!gVar.f2861o && !this.f2820r) {
            if (gVar.f2847a == 0) {
                if ((this.f2803a.getResources().getConfiguration().screenLayout & 15) == 4) {
                    return;
                }
            }
            Window.Callback m = m23274m();
            if (m == null || m.onMenuOpened(gVar.f2847a, gVar.f2856j)) {
                WindowManager windowManager = (WindowManager) this.f2803a.getSystemService("window");
                if (windowManager != null && m23302b(gVar, keyEvent)) {
                    if (gVar.f2853g == null || gVar.f2863q) {
                        if (gVar.f2853g == null) {
                            if (!m23322a(gVar) || gVar.f2853g == null) {
                                return;
                            }
                        } else if (gVar.f2863q && gVar.f2853g.getChildCount() > 0) {
                            gVar.f2853g.removeAllViews();
                        }
                        if (m23294c(gVar) && gVar.m23252a()) {
                            ViewGroup.LayoutParams layoutParams2 = gVar.f2854h.getLayoutParams();
                            if (layoutParams2 == null) {
                                layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                            }
                            gVar.f2853g.setBackgroundResource(gVar.f2848b);
                            ViewParent parent = gVar.f2854h.getParent();
                            if (parent != null && (parent instanceof ViewGroup)) {
                                ((ViewGroup) parent).removeView(gVar.f2854h);
                            }
                            gVar.f2853g.addView(gVar.f2854h, layoutParams2);
                            if (!gVar.f2854h.hasFocus()) {
                                gVar.f2854h.requestFocus();
                            }
                        } else {
                            return;
                        }
                    } else if (!(gVar.f2855i == null || (layoutParams = gVar.f2855i.getLayoutParams()) == null || layoutParams.width != -1)) {
                        i = -1;
                        gVar.f2860n = false;
                        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, gVar.f2850d, gVar.f2851e, 1002, 8519680, -3);
                        layoutParams3.gravity = gVar.f2849c;
                        layoutParams3.windowAnimations = gVar.f2852f;
                        windowManager.addView(gVar.f2853g, layoutParams3);
                        gVar.f2861o = true;
                        return;
                    }
                    i = -2;
                    gVar.f2860n = false;
                    WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i, -2, gVar.f2850d, gVar.f2851e, 1002, 8519680, -3);
                    layoutParams32.gravity = gVar.f2849c;
                    layoutParams32.windowAnimations = gVar.f2852f;
                    windowManager.addView(gVar.f2853g, layoutParams32);
                    gVar.f2861o = true;
                    return;
                }
                return;
            }
            m23319a(gVar, true);
        }
    }

    /* renamed from: a */
    private boolean m23322a(C0558g gVar) {
        gVar.m23251a(m23273n());
        gVar.f2853g = new C0557f(gVar.f2858l);
        gVar.f2849c = 81;
        return true;
    }

    /* renamed from: a */
    private void m23317a(MenuBuilder hVar, boolean z) {
        DecorContentParent ahVar = this.f2824y;
        if (ahVar == null || !ahVar.mo22325e() || (ViewConfiguration.get(this.f2803a).hasPermanentMenuKey() && !this.f2824y.mo22323g())) {
            C0558g a = m23325a(0, true);
            a.f2863q = true;
            m23319a(a, false);
            m23320a(a, (KeyEvent) null);
            return;
        }
        Window.Callback m = m23274m();
        if (this.f2824y.mo22324f() && z) {
            this.f2824y.mo22321i();
            if (!this.f2820r) {
                m.onPanelClosed(108, m23325a(0, true).f2856j);
            }
        } else if (m != null && !this.f2820r) {
            if (this.f2821s && (this.f2822t & 1) != 0) {
                this.f2804b.getDecorView().removeCallbacks(this.f2798P);
                this.f2798P.run();
            }
            C0558g a2 = m23325a(0, true);
            if (a2.f2856j != null && !a2.f2864r && m.onPreparePanel(0, a2.f2855i, a2.f2856j)) {
                m.onMenuOpened(108, a2.f2856j);
                this.f2824y.mo22322h();
            }
        }
    }

    /* renamed from: b */
    private boolean m23303b(C0558g gVar) {
        Context context = this.f2803a;
        if ((gVar.f2847a == 0 || gVar.f2847a == 108) && this.f2824y != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(C0512a.C0513a.actionBarTheme, typedValue, true);
            Resources.Theme theme2 = null;
            if (typedValue.resourceId != 0) {
                theme2 = context.getResources().newTheme();
                theme2.setTo(theme);
                theme2.applyStyle(typedValue.resourceId, true);
                theme2.resolveAttribute(C0512a.C0513a.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(C0512a.C0513a.actionBarWidgetTheme, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (theme2 == null) {
                    theme2 = context.getResources().newTheme();
                    theme2.setTo(theme);
                }
                theme2.applyStyle(typedValue.resourceId, true);
            }
            if (theme2 != null) {
                ContextThemeWrapper dVar = new ContextThemeWrapper(context, 0);
                dVar.getTheme().setTo(theme2);
                context = dVar;
            }
        }
        MenuBuilder hVar = new MenuBuilder(context);
        hVar.mo22893a(this);
        gVar.m23250a(hVar);
        return true;
    }

    /* renamed from: c */
    private boolean m23294c(C0558g gVar) {
        if (gVar.f2855i != null) {
            gVar.f2854h = gVar.f2855i;
            return true;
        } else if (gVar.f2856j == null) {
            return false;
        } else {
            if (this.f2783A == null) {
                this.f2783A = new C0559h();
            }
            gVar.f2854h = (View) gVar.m23249a(this.f2783A);
            return gVar.f2854h != null;
        }
    }

    /* renamed from: b */
    private boolean m23302b(C0558g gVar, KeyEvent keyEvent) {
        DecorContentParent ahVar;
        DecorContentParent ahVar2;
        DecorContentParent ahVar3;
        if (this.f2820r) {
            return false;
        }
        if (gVar.f2859m) {
            return true;
        }
        C0558g gVar2 = this.f2793K;
        if (!(gVar2 == null || gVar2 == gVar)) {
            m23319a(gVar2, false);
        }
        Window.Callback m = m23274m();
        if (m != null) {
            gVar.f2855i = m.onCreatePanelView(gVar.f2847a);
        }
        boolean z = gVar.f2847a == 0 || gVar.f2847a == 108;
        if (z && (ahVar3 = this.f2824y) != null) {
            ahVar3.mo22320j();
        }
        if (gVar.f2855i == null && (!z || !(m23276l() instanceof ToolbarActionBar))) {
            if (gVar.f2856j == null || gVar.f2864r) {
                if (gVar.f2856j == null && (!m23303b(gVar) || gVar.f2856j == null)) {
                    return false;
                }
                if (z && this.f2824y != null) {
                    if (this.f2825z == null) {
                        this.f2825z = new C0551b();
                    }
                    this.f2824y.mo22326a(gVar.f2856j, this.f2825z);
                }
                gVar.f2856j.m22982h();
                if (!m.onCreatePanelMenu(gVar.f2847a, gVar.f2856j)) {
                    gVar.m23250a((MenuBuilder) null);
                    if (z && (ahVar2 = this.f2824y) != null) {
                        ahVar2.mo22326a(null, this.f2825z);
                    }
                    return false;
                }
                gVar.f2864r = false;
            }
            gVar.f2856j.m22982h();
            if (gVar.f2865s != null) {
                gVar.f2856j.m22996b(gVar.f2865s);
                gVar.f2865s = null;
            }
            if (!m.onPreparePanel(0, gVar.f2855i, gVar.f2856j)) {
                if (z && (ahVar = this.f2824y) != null) {
                    ahVar.mo22326a(null, this.f2825z);
                }
                gVar.f2856j.m22981i();
                return false;
            }
            gVar.f2862p = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            gVar.f2856j.setQwertyMode(gVar.f2862p);
            gVar.f2856j.m22981i();
        }
        gVar.f2859m = true;
        gVar.f2860n = false;
        this.f2793K = gVar;
        return true;
    }

    /* renamed from: b */
    void m23300b(MenuBuilder hVar) {
        if (!this.f2791I) {
            this.f2791I = true;
            this.f2824y.mo22319k();
            Window.Callback m = m23274m();
            if (m != null && !this.f2820r) {
                m.onPanelClosed(108, hVar);
            }
            this.f2791I = false;
        }
    }

    /* renamed from: f */
    void m23286f(int i) {
        m23319a(m23325a(i, true), true);
    }

    /* renamed from: a */
    void m23319a(C0558g gVar, boolean z) {
        DecorContentParent ahVar;
        if (!z || gVar.f2847a != 0 || (ahVar = this.f2824y) == null || !ahVar.mo22324f()) {
            WindowManager windowManager = (WindowManager) this.f2803a.getSystemService("window");
            if (!(windowManager == null || !gVar.f2861o || gVar.f2853g == null)) {
                windowManager.removeView(gVar.f2853g);
                if (z) {
                    m23327a(gVar.f2847a, gVar, null);
                }
            }
            gVar.f2859m = false;
            gVar.f2860n = false;
            gVar.f2861o = false;
            gVar.f2854h = null;
            gVar.f2863q = true;
            if (this.f2793K == gVar) {
                this.f2793K = null;
                return;
            }
            return;
        }
        m23300b(gVar.f2856j);
    }

    /* renamed from: d */
    private boolean m23291d(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        C0558g a = m23325a(i, true);
        if (!a.f2861o) {
            return m23302b(a, keyEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m23288e(int r4, android.view.KeyEvent r5) {
        /*
            r3 = this;
            android.support.v7.view.b r0 = r3.f2810h
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = 1
            android.support.v7.app.f$g r2 = r3.m23325a(r4, r0)
            if (r4 != 0) goto L_0x0043
            android.support.v7.widget.ah r4 = r3.f2824y
            if (r4 == 0) goto L_0x0043
            boolean r4 = r4.mo22325e()
            if (r4 == 0) goto L_0x0043
            android.content.Context r4 = r3.f2803a
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r4)
            boolean r4 = r4.hasPermanentMenuKey()
            if (r4 != 0) goto L_0x0043
            android.support.v7.widget.ah r4 = r3.f2824y
            boolean r4 = r4.mo22324f()
            if (r4 != 0) goto L_0x003c
            boolean r4 = r3.f2820r
            if (r4 != 0) goto L_0x0063
            boolean r4 = r3.m23302b(r2, r5)
            if (r4 == 0) goto L_0x0063
            android.support.v7.widget.ah r4 = r3.f2824y
            boolean r4 = r4.mo22322h()
            goto L_0x006a
        L_0x003c:
            android.support.v7.widget.ah r4 = r3.f2824y
            boolean r4 = r4.mo22321i()
            goto L_0x006a
        L_0x0043:
            boolean r4 = r2.f2861o
            if (r4 != 0) goto L_0x0065
            boolean r4 = r2.f2860n
            if (r4 == 0) goto L_0x004c
            goto L_0x0065
        L_0x004c:
            boolean r4 = r2.f2859m
            if (r4 == 0) goto L_0x0063
            boolean r4 = r2.f2864r
            if (r4 == 0) goto L_0x005b
            r2.f2859m = r1
            boolean r4 = r3.m23302b(r2, r5)
            goto L_0x005c
        L_0x005b:
            r4 = 1
        L_0x005c:
            if (r4 == 0) goto L_0x0063
            r3.m23320a(r2, r5)
            r4 = 1
            goto L_0x006a
        L_0x0063:
            r4 = 0
            goto L_0x006a
        L_0x0065:
            boolean r4 = r2.f2861o
            r3.m23319a(r2, r0)
        L_0x006a:
            if (r4 == 0) goto L_0x0083
            android.content.Context r5 = r3.f2803a
            java.lang.String r0 = "audio"
            java.lang.Object r5 = r5.getSystemService(r0)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L_0x007c
            r5.playSoundEffect(r1)
            goto L_0x0083
        L_0x007c:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r0 = "Couldn't get audio manager"
            android.util.Log.w(r5, r0)
        L_0x0083:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.app.AppCompatDelegateImpl.m23288e(int, android.view.KeyEvent):boolean");
    }

    /* renamed from: a */
    void m23327a(int i, C0558g gVar, Menu menu) {
        if (menu == null) {
            if (gVar == null && i >= 0) {
                C0558g[] gVarArr = this.f2792J;
                if (i < gVarArr.length) {
                    gVar = gVarArr[i];
                }
            }
            if (gVar != null) {
                menu = gVar.f2856j;
            }
        }
        if ((gVar == null || gVar.f2861o) && !this.f2820r) {
            this.f2805c.onPanelClosed(i, menu);
        }
    }

    /* renamed from: a */
    C0558g m23314a(Menu menu) {
        C0558g[] gVarArr = this.f2792J;
        int length = gVarArr != null ? gVarArr.length : 0;
        for (int i = 0; i < length; i++) {
            C0558g gVar = gVarArr[i];
            if (gVar != null && gVar.f2856j == menu) {
                return gVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    protected C0558g m23325a(int i, boolean z) {
        C0558g[] gVarArr = this.f2792J;
        if (gVarArr == null || gVarArr.length <= i) {
            C0558g[] gVarArr2 = new C0558g[i + 1];
            if (gVarArr != null) {
                System.arraycopy(gVarArr, 0, gVarArr2, 0, gVarArr.length);
            }
            this.f2792J = gVarArr2;
            gVarArr = gVarArr2;
        }
        C0558g gVar = gVarArr[i];
        if (gVar != null) {
            return gVar;
        }
        C0558g gVar2 = new C0558g(i);
        gVarArr[i] = gVar2;
        return gVar2;
    }

    /* renamed from: a */
    private boolean m23321a(C0558g gVar, int i, KeyEvent keyEvent, int i2) {
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((gVar.f2859m || m23302b(gVar, keyEvent)) && gVar.f2856j != null) {
            z = gVar.f2856j.performShortcut(i, keyEvent, i2);
        }
        if (z && (i2 & 1) == 0 && this.f2824y == null) {
            m23319a(gVar, true);
        }
        return z;
    }

    /* renamed from: j */
    private void m23278j(int i) {
        this.f2822t = (1 << i) | this.f2822t;
        if (!this.f2821s) {
            ViewCompat.m23686a(this.f2804b.getDecorView(), this.f2798P);
            this.f2821s = true;
        }
    }

    /* renamed from: g */
    void m23284g(int i) {
        C0558g a;
        C0558g a2 = m23325a(i, true);
        if (a2.f2856j != null) {
            Bundle bundle = new Bundle();
            a2.f2856j.m23010a(bundle);
            if (bundle.size() > 0) {
                a2.f2865s = bundle;
            }
            a2.f2856j.m22982h();
            a2.f2856j.clear();
        }
        a2.f2864r = true;
        a2.f2863q = true;
        if ((i == 108 || i == 0) && this.f2824y != null && (a = m23325a(0, false)) != null) {
            a.f2859m = false;
            m23302b(a, (KeyEvent) null);
        }
    }

    /* renamed from: h */
    int m23282h(int i) {
        boolean z;
        boolean z2;
        ActionBarContextView actionBarContextView = this.f2811i;
        int i2 = 0;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2811i.getLayoutParams();
            z = true;
            if (this.f2811i.isShown()) {
                if (this.f2800R == null) {
                    this.f2800R = new Rect();
                    this.f2801S = new Rect();
                }
                Rect rect = this.f2800R;
                Rect rect2 = this.f2801S;
                rect.set(0, i, 0, 0);
                C0776by.m21892a(this.f2786D, rect, rect2);
                if (marginLayoutParams.topMargin != (rect2.top == 0 ? i : 0)) {
                    marginLayoutParams.topMargin = i;
                    View view = this.f2788F;
                    if (view == null) {
                        this.f2788F = new View(this.f2803a);
                        this.f2788F.setBackgroundColor(this.f2803a.getResources().getColor(C0512a.C0515c.abc_input_method_navigation_guard));
                        this.f2786D.addView(this.f2788F, -1, new ViewGroup.LayoutParams(-1, i));
                    } else {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams.height != i) {
                            layoutParams.height = i;
                            this.f2788F.setLayoutParams(layoutParams);
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.f2788F == null) {
                    z = false;
                }
                if (!this.f2817o && z) {
                    i = 0;
                }
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z2 = true;
                z = false;
            } else {
                z2 = false;
                z = false;
            }
            if (z2) {
                this.f2811i.setLayoutParams(marginLayoutParams);
            }
        }
        View view2 = this.f2788F;
        if (view2 != null) {
            if (!z) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
        return i;
    }

    /* renamed from: y */
    private void m23262y() {
        if (this.f2785C) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: k */
    private int m23277k(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        } else if (i != 9) {
            return i;
        } else {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            return 109;
        }
    }

    /* renamed from: t */
    void m23267t() {
        DecorContentParent ahVar = this.f2824y;
        if (ahVar != null) {
            ahVar.mo22319k();
        }
        if (this.f2812j != null) {
            this.f2804b.getDecorView().removeCallbacks(this.f2813k);
            if (this.f2812j.isShowing()) {
                try {
                    this.f2812j.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f2812j = null;
        }
        m23269r();
        C0558g a = m23325a(0, false);
        if (a != null && a.f2856j != null) {
            a.f2856j.close();
        }
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: j */
    public boolean mo23279j() {
        int z = m23261z();
        int i = m23280i(z);
        boolean l = i != -1 ? m23275l(i) : false;
        if (z == 0) {
            m23331A();
            this.f2797O.m23255c();
        }
        this.f2796N = true;
        return l;
    }

    /* renamed from: i */
    int m23280i(int i) {
        if (i == -100) {
            return -1;
        }
        if (i != 0) {
            return i;
        }
        if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) this.f2803a.getSystemService(UiModeManager.class)).getNightMode() == 0) {
            return -1;
        }
        m23331A();
        return this.f2797O.m23257a();
    }

    /* renamed from: z */
    private int m23261z() {
        int i = this.f2795M;
        return i != -100 ? i : m23332k();
    }

    /* renamed from: l */
    private boolean m23275l(int i) {
        Resources resources = this.f2803a.getResources();
        Configuration configuration = resources.getConfiguration();
        int i2 = configuration.uiMode & 48;
        int i3 = i == 2 ? 32 : 16;
        if (i2 == i3) {
            return false;
        }
        if (m23330B()) {
            ((Activity) this.f2803a).recreate();
            return true;
        }
        Configuration configuration2 = new Configuration(configuration);
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        resources.updateConfiguration(configuration2, displayMetrics);
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        ResourcesFlusher.m23244a(resources);
        return true;
    }

    /* renamed from: A */
    private void m23331A() {
        if (this.f2797O == null) {
            this.f2797O = new C0555e(TwilightManager.m23227a(this.f2803a));
        }
    }

    /* renamed from: B */
    private boolean m23330B() {
        if (this.f2796N) {
            Context context = this.f2803a;
            if (context instanceof Activity) {
                try {
                    return (context.getPackageManager().getActivityInfo(new ComponentName(this.f2803a, this.f2803a.getClass()), 0).configChanges & 512) == 0;
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: android.support.v7.app.f$c */
    /* loaded from: classes.dex */
    public class C0552c implements ActionMode.AbstractC0592a {

        /* renamed from: b */
        private ActionMode.AbstractC0592a f2837b;

        public C0552c(ActionMode.AbstractC0592a aVar) {
            this.f2837b = aVar;
        }

        @Override // android.support.p036v7.view.ActionMode.AbstractC0592a
        /* renamed from: a */
        public boolean mo23082a(ActionMode bVar, Menu menu) {
            return this.f2837b.mo23082a(bVar, menu);
        }

        @Override // android.support.p036v7.view.ActionMode.AbstractC0592a
        /* renamed from: b */
        public boolean mo23078b(ActionMode bVar, Menu menu) {
            return this.f2837b.mo23078b(bVar, menu);
        }

        @Override // android.support.p036v7.view.ActionMode.AbstractC0592a
        /* renamed from: a */
        public boolean mo23081a(ActionMode bVar, MenuItem menuItem) {
            return this.f2837b.mo23081a(bVar, menuItem);
        }

        @Override // android.support.p036v7.view.ActionMode.AbstractC0592a
        /* renamed from: a */
        public void mo23083a(ActionMode bVar) {
            this.f2837b.mo23083a(bVar);
            if (AppCompatDelegateImpl.this.f2812j != null) {
                AppCompatDelegateImpl.this.f2804b.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f2813k);
            }
            if (AppCompatDelegateImpl.this.f2811i != null) {
                AppCompatDelegateImpl.this.m23269r();
                AppCompatDelegateImpl fVar = AppCompatDelegateImpl.this;
                fVar.f2814l = ViewCompat.m23663k(fVar.f2811i).m23625a(0.0f);
                AppCompatDelegateImpl.this.f2814l.m23623a(new ViewPropertyAnimatorListenerAdapter() { // from class: android.support.v7.app.f.c.1
                    @Override // android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p025v4.view.ViewPropertyAnimatorListener
                    /* renamed from: b */
                    public void mo21948b(View view) {
                        AppCompatDelegateImpl.this.f2811i.setVisibility(8);
                        if (AppCompatDelegateImpl.this.f2812j != null) {
                            AppCompatDelegateImpl.this.f2812j.dismiss();
                        } else if (AppCompatDelegateImpl.this.f2811i.getParent() instanceof View) {
                            ViewCompat.m23659o((View) AppCompatDelegateImpl.this.f2811i.getParent());
                        }
                        AppCompatDelegateImpl.this.f2811i.removeAllViews();
                        AppCompatDelegateImpl.this.f2814l.m23623a((ViewPropertyAnimatorListener) null);
                        AppCompatDelegateImpl.this.f2814l = null;
                    }
                });
            }
            if (AppCompatDelegateImpl.this.f2807e != null) {
                AppCompatDelegateImpl.this.f2807e.onSupportActionModeFinished(AppCompatDelegateImpl.this.f2810h);
            }
            AppCompatDelegateImpl.this.f2810h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: android.support.v7.app.f$h */
    /* loaded from: classes.dex */
    public final class C0559h implements MenuPresenter.AbstractC0614a {
        C0559h() {
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public void mo21853a(MenuBuilder hVar, boolean z) {
            MenuBuilder q = hVar.mo22886q();
            boolean z2 = q != hVar;
            AppCompatDelegateImpl fVar = AppCompatDelegateImpl.this;
            if (z2) {
                hVar = q;
            }
            C0558g a = fVar.m23314a((Menu) hVar);
            if (a == null) {
                return;
            }
            if (z2) {
                AppCompatDelegateImpl.this.m23327a(a.f2847a, a, q);
                AppCompatDelegateImpl.this.m23319a(a, true);
                return;
            }
            AppCompatDelegateImpl.this.m23319a(a, z);
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public boolean mo21854a(MenuBuilder hVar) {
            Window.Callback m;
            if (hVar != null || !AppCompatDelegateImpl.this.f2815m || (m = AppCompatDelegateImpl.this.m23274m()) == null || AppCompatDelegateImpl.this.f2820r) {
                return true;
            }
            m.onMenuOpened(108, hVar);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: android.support.v7.app.f$b */
    /* loaded from: classes.dex */
    public final class C0551b implements MenuPresenter.AbstractC0614a {
        C0551b() {
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public boolean mo21854a(MenuBuilder hVar) {
            Window.Callback m = AppCompatDelegateImpl.this.m23274m();
            if (m == null) {
                return true;
            }
            m.onMenuOpened(108, hVar);
            return true;
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public void mo21853a(MenuBuilder hVar, boolean z) {
            AppCompatDelegateImpl.this.m23300b(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: android.support.v7.app.f$g */
    /* loaded from: classes.dex */
    public static final class C0558g {

        /* renamed from: a */
        int f2847a;

        /* renamed from: b */
        int f2848b;

        /* renamed from: c */
        int f2849c;

        /* renamed from: d */
        int f2850d;

        /* renamed from: e */
        int f2851e;

        /* renamed from: f */
        int f2852f;

        /* renamed from: g */
        ViewGroup f2853g;

        /* renamed from: h */
        View f2854h;

        /* renamed from: i */
        View f2855i;

        /* renamed from: j */
        MenuBuilder f2856j;

        /* renamed from: k */
        ListMenuPresenter f2857k;

        /* renamed from: l */
        Context f2858l;

        /* renamed from: m */
        boolean f2859m;

        /* renamed from: n */
        boolean f2860n;

        /* renamed from: o */
        boolean f2861o;

        /* renamed from: p */
        public boolean f2862p;

        /* renamed from: q */
        boolean f2863q = false;

        /* renamed from: r */
        boolean f2864r;

        /* renamed from: s */
        Bundle f2865s;

        C0558g(int i) {
            this.f2847a = i;
        }

        /* renamed from: a */
        public boolean m23252a() {
            if (this.f2854h == null) {
                return false;
            }
            return this.f2855i != null || this.f2857k.m23026a().getCount() > 0;
        }

        /* renamed from: a */
        void m23251a(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(C0512a.C0513a.actionBarPopupTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                newTheme.applyStyle(typedValue.resourceId, true);
            }
            newTheme.resolveAttribute(C0512a.C0513a.panelMenuListTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                newTheme.applyStyle(typedValue.resourceId, true);
            } else {
                newTheme.applyStyle(C0512a.C0521i.Theme_AppCompat_CompactMenu, true);
            }
            ContextThemeWrapper dVar = new ContextThemeWrapper(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f2858l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(C0512a.C0522j.AppCompatTheme);
            this.f2848b = obtainStyledAttributes.getResourceId(C0512a.C0522j.AppCompatTheme_panelBackground, 0);
            this.f2852f = obtainStyledAttributes.getResourceId(C0512a.C0522j.AppCompatTheme_android_windowAnimationStyle, 0);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        void m23250a(MenuBuilder hVar) {
            ListMenuPresenter fVar;
            MenuBuilder hVar2 = this.f2856j;
            if (hVar != hVar2) {
                if (hVar2 != null) {
                    hVar2.m22994b(this.f2857k);
                }
                this.f2856j = hVar;
                if (hVar != null && (fVar = this.f2857k) != null) {
                    hVar.m23008a(fVar);
                }
            }
        }

        /* renamed from: a */
        MenuView m23249a(MenuPresenter.AbstractC0614a aVar) {
            if (this.f2856j == null) {
                return null;
            }
            if (this.f2857k == null) {
                this.f2857k = new ListMenuPresenter(this.f2858l, C0512a.C0519g.abc_list_menu_item_layout);
                this.f2857k.mo22435a(aVar);
                this.f2856j.m23008a(this.f2857k);
            }
            return this.f2857k.m23025a(this.f2853g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: android.support.v7.app.f$f */
    /* loaded from: classes.dex */
    public class C0557f extends ContentFrameLayout {
        public C0557f(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m23315a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m23253a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m23286f(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(AppCompatResources.m23187b(getContext(), i));
        }

        /* renamed from: a */
        private boolean m23253a(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: android.support.v7.app.f$d */
    /* loaded from: classes.dex */
    class C0554d extends WindowCallbackWrapper {
        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
        }

        C0554d(Window.Callback callback) {
            super(callback);
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m23315a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m23326a(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof MenuBuilder)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            MenuBuilder hVar = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
            if (i == 0 && hVar == null) {
                return false;
            }
            if (hVar != null) {
                hVar.m22991c(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (hVar != null) {
                hVar.m22991c(false);
            }
            return onPreparePanel;
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.m23289e(i);
            return true;
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            AppCompatDelegateImpl.this.m23292d(i);
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            if (AppCompatDelegateImpl.this.m23270q()) {
                return m23258a(callback);
            }
            return super.onWindowStartingActionMode(callback);
        }

        /* renamed from: a */
        final android.view.ActionMode m23258a(ActionMode.Callback callback) {
            SupportActionModeWrapper.C0593a aVar = new SupportActionModeWrapper.C0593a(AppCompatDelegateImpl.this.f2803a, callback);
            android.support.p036v7.view.ActionMode a = AppCompatDelegateImpl.this.mo23318a(aVar);
            if (a != null) {
                return aVar.m23079b(a);
            }
            return null;
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (!AppCompatDelegateImpl.this.m23270q() || i != 0) {
                return super.onWindowStartingActionMode(callback, i);
            }
            return m23258a(callback);
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            C0558g a = AppCompatDelegateImpl.this.m23325a(0, true);
            if (a == null || a.f2856j == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, a.f2856j, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: android.support.v7.app.f$e */
    /* loaded from: classes.dex */
    public final class C0555e {

        /* renamed from: b */
        private TwilightManager f2841b;

        /* renamed from: c */
        private boolean f2842c;

        /* renamed from: d */
        private BroadcastReceiver f2843d;

        /* renamed from: e */
        private IntentFilter f2844e;

        C0555e(TwilightManager kVar) {
            this.f2841b = kVar;
            this.f2842c = kVar.m23228a();
        }

        /* renamed from: a */
        int m23257a() {
            this.f2842c = this.f2841b.m23228a();
            return this.f2842c ? 2 : 1;
        }

        /* renamed from: b */
        void m23256b() {
            boolean a = this.f2841b.m23228a();
            if (a != this.f2842c) {
                this.f2842c = a;
                AppCompatDelegateImpl.this.mo23279j();
            }
        }

        /* renamed from: c */
        void m23255c() {
            m23254d();
            if (this.f2843d == null) {
                this.f2843d = new BroadcastReceiver() { // from class: android.support.v7.app.f.e.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        C0555e.this.m23256b();
                    }
                };
            }
            if (this.f2844e == null) {
                this.f2844e = new IntentFilter();
                this.f2844e.addAction("android.intent.action.TIME_SET");
                this.f2844e.addAction("android.intent.action.TIMEZONE_CHANGED");
                this.f2844e.addAction("android.intent.action.TIME_TICK");
            }
            AppCompatDelegateImpl.this.f2803a.registerReceiver(this.f2843d, this.f2844e);
        }

        /* renamed from: d */
        void m23254d() {
            if (this.f2843d != null) {
                AppCompatDelegateImpl.this.f2803a.unregisterReceiver(this.f2843d);
                this.f2843d = null;
            }
        }
    }

    @Override // android.support.p036v7.app.AppCompatDelegate
    /* renamed from: h */
    public final ActionBarDrawerToggle.AbstractC0540a mo23283h() {
        return new C0550a();
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: android.support.v7.app.f$a */
    /* loaded from: classes.dex */
    private class C0550a implements ActionBarDrawerToggle.AbstractC0540a {
        C0550a() {
        }

        @Override // android.support.p036v7.app.ActionBarDrawerToggle.AbstractC0540a
        /* renamed from: a */
        public void mo23259a(int i) {
            ActionBar a = AppCompatDelegateImpl.this.mo23329a();
            if (a != null) {
                a.mo23220a(i);
            }
        }
    }
}

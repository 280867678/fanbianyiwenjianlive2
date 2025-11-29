package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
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
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.C0060R;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.SupportActionModeWrapper;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.FitWindowsViewGroup;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NavUtils;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.LayoutInflaterCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.p013b.ArrayMap;
import java.lang.Thread;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements LayoutInflater.Factory2, MenuBuilder.AbstractC0150a {

    /* renamed from: F */
    private static final Map<Class<?>, Integer> f211F = new ArrayMap();

    /* renamed from: G */
    private static final boolean f212G = false;

    /* renamed from: H */
    private static final boolean f213H;

    /* renamed from: I */
    private static final int[] f214I;

    /* renamed from: J */
    private static boolean f215J = false;

    /* renamed from: K */
    private static final boolean f216K;

    /* renamed from: l */
    static final String f217l = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";

    /* renamed from: A */
    boolean f218A;

    /* renamed from: B */
    boolean f219B;

    /* renamed from: C */
    boolean f220C;

    /* renamed from: D */
    boolean f221D;

    /* renamed from: E */
    int f222E;

    /* renamed from: L */
    private C0095d f223L;

    /* renamed from: M */
    private CharSequence f224M;

    /* renamed from: N */
    private DecorContentParent f225N;

    /* renamed from: O */
    private C0092b f226O;

    /* renamed from: P */
    private C0101i f227P;

    /* renamed from: Q */
    private boolean f228Q;

    /* renamed from: R */
    private boolean f229R;

    /* renamed from: S */
    private ViewGroup f230S;

    /* renamed from: T */
    private TextView f231T;

    /* renamed from: U */
    private View f232U;

    /* renamed from: V */
    private boolean f233V;

    /* renamed from: W */
    private boolean f234W;

    /* renamed from: X */
    private boolean f235X;

    /* renamed from: Y */
    private PanelFeatureState[] f236Y;

    /* renamed from: Z */
    private PanelFeatureState f237Z;

    /* renamed from: aa */
    private boolean f238aa;

    /* renamed from: ab */
    private boolean f239ab;

    /* renamed from: ac */
    private boolean f240ac;

    /* renamed from: ad */
    private boolean f241ad;

    /* renamed from: ae */
    private int f242ae;

    /* renamed from: af */
    private int f243af;

    /* renamed from: ag */
    private boolean f244ag;

    /* renamed from: ah */
    private boolean f245ah;

    /* renamed from: ai */
    private AbstractC0097f f246ai;

    /* renamed from: aj */
    private AbstractC0097f f247aj;

    /* renamed from: ak */
    private final Runnable f248ak;

    /* renamed from: al */
    private boolean f249al;

    /* renamed from: am */
    private Rect f250am;

    /* renamed from: an */
    private Rect f251an;

    /* renamed from: ao */
    private AppCompatViewInflater f252ao;

    /* renamed from: m */
    final Object f253m;

    /* renamed from: n */
    final Context f254n;

    /* renamed from: o */
    Window f255o;

    /* renamed from: p */
    final AppCompatCallback f256p;

    /* renamed from: q */
    ActionBar f257q;

    /* renamed from: r */
    MenuInflater f258r;

    /* renamed from: s */
    ActionMode f259s;

    /* renamed from: t */
    ActionBarContextView f260t;

    /* renamed from: u */
    PopupWindow f261u;

    /* renamed from: v */
    Runnable f262v;

    /* renamed from: w */
    ViewPropertyAnimatorCompat f263w;

    /* renamed from: x */
    boolean f264x;

    /* renamed from: y */
    boolean f265y;

    /* renamed from: z */
    boolean f266z;

    /* renamed from: a */
    void m38826a(ViewGroup viewGroup) {
    }

    static {
        boolean z = false;
        f213H = Build.VERSION.SDK_INT < 21;
        f214I = new int[]{16842836};
        if (Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT <= 25) {
            z = true;
        }
        f216K = z;
        if (f213H && !f215J) {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    if (m38763a(th)) {
                        Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + AppCompatDelegateImpl.f217l);
                        notFoundException.initCause(th.getCause());
                        notFoundException.setStackTrace(th.getStackTrace());
                        defaultUncaughtExceptionHandler.uncaughtException(thread, notFoundException);
                        return;
                    }
                    defaultUncaughtExceptionHandler.uncaughtException(thread, th);
                }

                /* renamed from: a */
                private boolean m38763a(Throwable th) {
                    String message;
                    if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                        return false;
                    }
                    return message.contains("drawable") || message.contains("Drawable");
                }
            });
            f215J = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Activity activity, AppCompatCallback dVar) {
        this(activity, null, dVar, activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Dialog dialog, AppCompatCallback dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Context context, Window window, AppCompatCallback dVar) {
        this(context, window, dVar, context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Context context, Activity activity, AppCompatCallback dVar) {
        this(context, null, dVar, activity);
    }

    private AppCompatDelegateImpl(Context context, Window window, AppCompatCallback dVar, Object obj) {
        Integer num;
        AppCompatActivity E;
        this.f263w = null;
        this.f228Q = true;
        this.f242ae = -100;
        this.f248ak = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.2
            @Override // java.lang.Runnable
            public void run() {
                if ((AppCompatDelegateImpl.this.f222E & 1) != 0) {
                    AppCompatDelegateImpl.this.m38781k(0);
                }
                if ((AppCompatDelegateImpl.this.f222E & 4096) != 0) {
                    AppCompatDelegateImpl.this.m38781k(108);
                }
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.f221D = false;
                appCompatDelegateImpl.f222E = 0;
            }
        };
        this.f254n = context;
        this.f256p = dVar;
        this.f253m = obj;
        if (this.f242ae == -100 && (this.f253m instanceof Dialog) && (E = m38844E()) != null) {
            this.f242ae = E.getDelegate().mo38780l();
        }
        if (this.f242ae == -100 && (num = f211F.get(this.f253m.getClass())) != null) {
            this.f242ae = num.intValue();
            f211F.remove(this.f253m.getClass());
        }
        if (window != null) {
            m38824a(window);
        }
        AppCompatDrawableManager.m37691a();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo38834a(Context context) {
        m38798c(false);
        this.f239ab = true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo38832a(Bundle bundle) {
        this.f239ab = true;
        m38798c(false);
        m38848A();
        Object obj = this.f253m;
        if (obj instanceof Activity) {
            String str = null;
            try {
                str = NavUtils.m36126c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                ActionBar o = m38776o();
                if (o == null) {
                    this.f249al = true;
                } else {
                    o.mo38572h(true);
                }
            }
        }
        this.f240ac = true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: b */
    public void mo38810b(Bundle bundle) {
        m38847B();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public ActionBar mo38839a() {
        m38765y();
        return this.f257q;
    }

    /* renamed from: o */
    final ActionBar m38776o() {
        return this.f257q;
    }

    /* renamed from: p */
    final Window.Callback m38774p() {
        return this.f255o.getCallback();
    }

    /* renamed from: y */
    private void m38765y() {
        m38847B();
        if (this.f264x && this.f257q == null) {
            Object obj = this.f253m;
            if (obj instanceof Activity) {
                this.f257q = new WindowDecorActionBar((Activity) obj, this.f265y);
            } else if (obj instanceof Dialog) {
                this.f257q = new WindowDecorActionBar((Dialog) obj);
            }
            ActionBar actionBar = this.f257q;
            if (actionBar != null) {
                actionBar.mo38572h(this.f249al);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo38817a(Toolbar toolbar) {
        if (this.f253m instanceof Activity) {
            ActionBar a = mo38839a();
            if (!(a instanceof WindowDecorActionBar)) {
                this.f258r = null;
                if (a != null) {
                    a.mo38643z();
                }
                if (toolbar != null) {
                    ToolbarActionBar iVar = new ToolbarActionBar(toolbar, m38772r(), this.f223L);
                    this.f257q = iVar;
                    this.f255o.setCallback(iVar.m38650A());
                } else {
                    this.f257q = null;
                    this.f255o.setCallback(this.f223L);
                }
                mo38791f();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    /* renamed from: q */
    final Context m38773q() {
        ActionBar a = mo38839a();
        Context p = a != null ? a.mo38553p() : null;
        return p == null ? this.f254n : p;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: b */
    public MenuInflater mo38814b() {
        if (this.f258r == null) {
            m38765y();
            ActionBar actionBar = this.f257q;
            this.f258r = new SupportMenuInflater(actionBar != null ? actionBar.mo38553p() : this.f254n);
        }
        return this.f258r;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @Nullable
    /* renamed from: b */
    public <T extends View> T mo38813b(@IdRes int i) {
        m38847B();
        return (T) this.f255o.findViewById(i);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo38833a(Configuration configuration) {
        ActionBar a;
        if (this.f264x && this.f229R && (a = mo38839a()) != null) {
            a.mo38620a(configuration);
        }
        AppCompatDrawableManager.m37683b().m37689a(this.f254n);
        m38798c(false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: c */
    public void mo38804c() {
        this.f241ad = true;
        mo38782k();
        m38856a(this);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: d */
    public void mo38797d() {
        this.f241ad = false;
        m38855b(this);
        ActionBar a = mo38839a();
        if (a != null) {
            a.mo38569i(false);
        }
        if (this.f253m instanceof Dialog) {
            m38764z();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: e */
    public void mo38794e() {
        ActionBar a = mo38839a();
        if (a != null) {
            a.mo38569i(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo38829a(View view) {
        m38847B();
        ViewGroup viewGroup = (ViewGroup) this.f230S.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f223L.m38356a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: c */
    public void mo38803c(int i) {
        m38847B();
        ViewGroup viewGroup = (ViewGroup) this.f230S.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f254n).inflate(i, viewGroup);
        this.f223L.m38356a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo38828a(View view, ViewGroup.LayoutParams layoutParams) {
        m38847B();
        ViewGroup viewGroup = (ViewGroup) this.f230S.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f223L.m38356a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: b */
    public void mo38809b(View view, ViewGroup.LayoutParams layoutParams) {
        m38847B();
        ((ViewGroup) this.f230S.findViewById(16908290)).addView(view, layoutParams);
        this.f223L.m38356a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: c */
    public void mo38800c(Bundle bundle) {
        if (this.f242ae != -100) {
            f211F.put(this.f253m.getClass(), Integer.valueOf(this.f242ae));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: g */
    public void mo38789g() {
        m38855b(this);
        if (this.f221D) {
            this.f255o.getDecorView().removeCallbacks(this.f248ak);
        }
        this.f241ad = false;
        this.f220C = true;
        ActionBar actionBar = this.f257q;
        if (actionBar != null) {
            actionBar.mo38643z();
        }
        m38764z();
    }

    /* renamed from: z */
    private void m38764z() {
        AbstractC0097f fVar = this.f246ai;
        if (fVar != null) {
            fVar.m38748e();
        }
        AbstractC0097f fVar2 = this.f247aj;
        if (fVar2 != null) {
            fVar2.m38748e();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo38838a(@StyleRes int i) {
        this.f243af = i;
    }

    /* renamed from: A */
    private void m38848A() {
        if (this.f255o == null) {
            Object obj = this.f253m;
            if (obj instanceof Activity) {
                m38824a(((Activity) obj).getWindow());
            }
        }
        if (this.f255o == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* renamed from: a */
    private void m38824a(@NonNull Window window) {
        if (this.f255o == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof C0095d)) {
                this.f223L = new C0095d(callback);
                window.setCallback(this.f223L);
                TintTypedArray a = TintTypedArray.m37788a(this.f254n, (AttributeSet) null, f214I);
                Drawable b = a.m37785b(0);
                if (b != null) {
                    window.setBackgroundDrawable(b);
                }
                a.m37776e();
                this.f255o = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    /* renamed from: B */
    private void m38847B() {
        if (!this.f229R) {
            this.f230S = m38846C();
            CharSequence r = m38772r();
            if (!TextUtils.isEmpty(r)) {
                DecorContentParent nVar = this.f225N;
                if (nVar != null) {
                    nVar.setWindowTitle(r);
                } else if (m38776o() != null) {
                    m38776o().mo38587d(r);
                } else {
                    TextView textView = this.f231T;
                    if (textView != null) {
                        textView.setText(r);
                    }
                }
            }
            m38845D();
            m38826a(this.f230S);
            this.f229R = true;
            PanelFeatureState a = m38835a(0, false);
            if (this.f220C) {
                return;
            }
            if (a == null || a.f284j == null) {
                m38777n(108);
            }
        }
    }

    /* renamed from: C */
    private ViewGroup m38846C() {
        ViewGroup viewGroup;
        Context context;
        TypedArray obtainStyledAttributes = this.f254n.obtainStyledAttributes(C0060R.styleable.AppCompatTheme);
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTheme_windowActionBar)) {
            if (obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_windowNoTitle, false)) {
                mo38796d(1);
            } else if (obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_windowActionBar, false)) {
                mo38796d(108);
            }
            if (obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
                mo38796d(109);
            }
            if (obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
                mo38796d(10);
            }
            this.f218A = obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_android_windowIsFloating, false);
            obtainStyledAttributes.recycle();
            m38848A();
            this.f255o.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.f254n);
            if (this.f219B) {
                if (this.f266z) {
                    viewGroup = (ViewGroup) from.inflate(C0060R.C0063layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null);
                } else {
                    viewGroup = (ViewGroup) from.inflate(C0060R.C0063layout.abc_screen_simple, (ViewGroup) null);
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    ViewCompat.m35289a(viewGroup, new OnApplyWindowInsetsListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.3
                        @Override // androidx.core.view.OnApplyWindowInsetsListener
                        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat amVar) {
                            int b = amVar.m34785b();
                            int l = AppCompatDelegateImpl.this.m38779l(b);
                            if (b != l) {
                                amVar = amVar.m34789a(amVar.m34790a(), l, amVar.m34784c(), amVar.m34783d());
                            }
                            return ViewCompat.m35290a(view, amVar);
                        }
                    });
                } else {
                    ((FitWindowsViewGroup) viewGroup).setOnFitSystemWindowsListener(new FitWindowsViewGroup.AbstractC0256a() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.4
                        @Override // androidx.appcompat.widget.FitWindowsViewGroup.AbstractC0256a
                        /* renamed from: a */
                        public void mo37494a(Rect rect) {
                            rect.top = AppCompatDelegateImpl.this.m38779l(rect.top);
                        }
                    });
                }
            } else if (this.f218A) {
                viewGroup = (ViewGroup) from.inflate(C0060R.C0063layout.abc_dialog_title_material, (ViewGroup) null);
                this.f265y = false;
                this.f264x = false;
            } else if (this.f264x) {
                TypedValue typedValue = new TypedValue();
                this.f254n.getTheme().resolveAttribute(C0060R.attr.actionBarTheme, typedValue, true);
                if (typedValue.resourceId != 0) {
                    context = new ContextThemeWrapper(this.f254n, typedValue.resourceId);
                } else {
                    context = this.f254n;
                }
                viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(C0060R.C0063layout.abc_screen_toolbar, (ViewGroup) null);
                this.f225N = (DecorContentParent) viewGroup.findViewById(C0060R.C0062id.decor_content_parent);
                this.f225N.setWindowCallback(m38774p());
                if (this.f265y) {
                    this.f225N.mo37584a(109);
                }
                if (this.f233V) {
                    this.f225N.mo37584a(2);
                }
                if (this.f234W) {
                    this.f225N.mo37584a(5);
                }
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                if (this.f225N == null) {
                    this.f231T = (TextView) viewGroup.findViewById(C0060R.C0062id.title);
                }
                ViewUtils.m37738b(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C0060R.C0062id.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) this.f255o.findViewById(16908290);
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
                this.f255o.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new ContentFrameLayout.AbstractC0197a() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.5
                    @Override // androidx.appcompat.widget.ContentFrameLayout.AbstractC0197a
                    /* renamed from: a */
                    public void mo38060a() {
                    }

                    @Override // androidx.appcompat.widget.ContentFrameLayout.AbstractC0197a
                    /* renamed from: b */
                    public void mo38059b() {
                        AppCompatDelegateImpl.this.m38767w();
                    }
                });
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f264x + ", windowActionBarOverlay: " + this.f265y + ", android:windowIsFloating: " + this.f218A + ", windowActionModeOverlay: " + this.f266z + ", windowNoTitle: " + this.f219B + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    /* renamed from: D */
    private void m38845D() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f230S.findViewById(16908290);
        View decorView = this.f255o.getDecorView();
        contentFrameLayout.m38062a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f254n.obtainStyledAttributes(C0060R.styleable.AppCompatTheme);
        obtainStyledAttributes.getValue(C0060R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(C0060R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
            obtainStyledAttributes.getValue(C0060R.styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
            obtainStyledAttributes.getValue(C0060R.styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
            obtainStyledAttributes.getValue(C0060R.styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
            obtainStyledAttributes.getValue(C0060R.styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: d */
    public boolean mo38796d(int i) {
        int o = m38775o(i);
        if (this.f219B && o == 108) {
            return false;
        }
        if (this.f264x && o == 1) {
            this.f264x = false;
        }
        switch (o) {
            case 1:
                m38843F();
                this.f219B = true;
                return true;
            case 2:
                m38843F();
                this.f233V = true;
                return true;
            case 5:
                m38843F();
                this.f234W = true;
                return true;
            case 10:
                m38843F();
                this.f266z = true;
                return true;
            case 108:
                m38843F();
                this.f264x = true;
                return true;
            case 109:
                m38843F();
                this.f265y = true;
                return true;
            default:
                return this.f255o.requestFeature(o);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: e */
    public boolean mo38793e(int i) {
        boolean z;
        switch (m38775o(i)) {
            case 1:
                z = this.f219B;
                break;
            case 2:
                z = this.f233V;
                break;
            case 5:
                z = this.f234W;
                break;
            case 10:
                z = this.f266z;
                break;
            case 108:
                z = this.f264x;
                break;
            case 109:
                z = this.f265y;
                break;
            default:
                z = false;
                break;
        }
        return z || this.f255o.hasFeature(i);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public final void mo38816a(CharSequence charSequence) {
        this.f224M = charSequence;
        DecorContentParent nVar = this.f225N;
        if (nVar != null) {
            nVar.setWindowTitle(charSequence);
        } else if (m38776o() != null) {
            m38776o().mo38587d(charSequence);
        } else {
            TextView textView = this.f231T;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    /* renamed from: r */
    final CharSequence m38772r() {
        Object obj = this.f253m;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.f224M;
    }

    /* renamed from: h */
    void m38787h(int i) {
        if (i == 108) {
            ActionBar a = mo38839a();
            if (a != null) {
                a.mo38566j(false);
            }
        } else if (i == 0) {
            PanelFeatureState a2 = m38835a(i, true);
            if (a2.f289o) {
                m38820a(a2, false);
            }
        }
    }

    /* renamed from: i */
    void m38785i(int i) {
        ActionBar a;
        if (i == 108 && (a = mo38839a()) != null) {
            a.mo38566j(true);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
    /* renamed from: a */
    public boolean mo14616a(MenuBuilder fVar, MenuItem menuItem) {
        PanelFeatureState a;
        Window.Callback p = m38774p();
        if (p == null || this.f220C || (a = m38830a((Menu) fVar.mo38186r())) == null) {
            return false;
        }
        return p.onMenuItemSelected(a.f275a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
    /* renamed from: a */
    public void mo14617a(MenuBuilder fVar) {
        m38818a(fVar, true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public ActionMode mo38819a(@NonNull ActionMode.AbstractC0137a aVar) {
        AppCompatCallback dVar;
        if (aVar != null) {
            ActionMode bVar = this.f259s;
            if (bVar != null) {
                bVar.mo38390c();
            }
            C0093c cVar = new C0093c(aVar);
            ActionBar a = mo38839a();
            if (a != null) {
                this.f259s = a.mo38610a(cVar);
                ActionMode bVar2 = this.f259s;
                if (!(bVar2 == null || (dVar = this.f256p) == null)) {
                    dVar.onSupportActionModeStarted(bVar2);
                }
            }
            if (this.f259s == null) {
                this.f259s = m38806b(cVar);
            }
            return this.f259s;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: f */
    public void mo38791f() {
        ActionBar a = mo38839a();
        if (a == null || !a.mo38644w()) {
            m38777n(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.appcompat.view.ActionMode m38806b(@androidx.annotation.NonNull androidx.appcompat.view.ActionMode.AbstractC0137a r8) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m38806b(androidx.appcompat.view.b$a):androidx.appcompat.view.b");
    }

    /* renamed from: s */
    final boolean m38771s() {
        ViewGroup viewGroup;
        return this.f229R && (viewGroup = this.f230S) != null && ViewCompat.m35274ae(viewGroup);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo38815a(boolean z) {
        this.f228Q = z;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: j */
    public boolean mo38784j() {
        return this.f228Q;
    }

    /* renamed from: t */
    void m38770t() {
        ViewPropertyAnimatorCompat ahVar = this.f263w;
        if (ahVar != null) {
            ahVar.m34817d();
        }
    }

    /* renamed from: u */
    boolean m38769u() {
        ActionMode bVar = this.f259s;
        if (bVar != null) {
            bVar.mo38390c();
            return true;
        }
        ActionBar a = mo38839a();
        return a != null && a.mo38547x();
    }

    /* renamed from: a */
    boolean m38837a(int i, KeyEvent keyEvent) {
        ActionBar a = mo38839a();
        if (a != null && a.mo38621a(i, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f237Z;
        if (panelFeatureState == null || !m38822a(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            if (this.f237Z == null) {
                PanelFeatureState a2 = m38835a(0, true);
                m38807b(a2, keyEvent);
                boolean a3 = m38822a(a2, keyEvent.getKeyCode(), keyEvent, 1);
                a2.f287m = false;
                if (a3) {
                    return true;
                }
            }
            return false;
        }
        PanelFeatureState panelFeatureState2 = this.f237Z;
        if (panelFeatureState2 != null) {
            panelFeatureState2.f288n = true;
        }
        return true;
    }

    /* renamed from: a */
    boolean m38831a(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f253m;
        boolean z = true;
        if (((obj instanceof KeyEventDispatcher.AbstractC0506a) || (obj instanceof AppCompatDialog)) && (decorView = this.f255o.getDecorView()) != null && KeyEventDispatcher.m34694a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f223L.m38356a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z = false;
        }
        return z ? m38802c(keyCode, keyEvent) : m38812b(keyCode, keyEvent);
    }

    /* renamed from: b */
    boolean m38812b(int i, KeyEvent keyEvent) {
        if (i == 4) {
            boolean z = this.f238aa;
            this.f238aa = false;
            PanelFeatureState a = m38835a(0, false);
            if (a != null && a.f289o) {
                if (!z) {
                    m38820a(a, true);
                }
                return true;
            } else if (m38769u()) {
                return true;
            }
        } else if (i == 82) {
            m38792e(0, keyEvent);
            return true;
        }
        return false;
    }

    /* renamed from: c */
    boolean m38802c(int i, KeyEvent keyEvent) {
        boolean z = true;
        if (i == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z = false;
            }
            this.f238aa = z;
        } else if (i == 82) {
            m38795d(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public View mo38827a(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z = false;
        if (this.f252ao == null) {
            String string = this.f254n.obtainStyledAttributes(C0060R.styleable.AppCompatTheme).getString(C0060R.styleable.AppCompatTheme_viewInflaterClass);
            if (string == null || AppCompatViewInflater.class.getName().equals(string)) {
                this.f252ao = new AppCompatViewInflater();
            } else {
                try {
                    this.f252ao = (AppCompatViewInflater) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f252ao = new AppCompatViewInflater();
                }
            }
        }
        if (!f213H) {
            z = false;
        } else if (!(attributeSet instanceof XmlPullParser)) {
            z = m38825a((ViewParent) view);
        } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
            z = true;
        }
        return this.f252ao.createView(view, str, context, attributeSet, z, f213H, true, VectorEnabledTintResources.m37744a());
    }

    /* renamed from: a */
    private boolean m38825a(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f255o.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ViewCompat.m35270ai((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: i */
    public void mo38786i() {
        LayoutInflater from = LayoutInflater.from(this.f254n);
        if (from.getFactory() == null) {
            LayoutInflaterCompat.m34691a(from, this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return mo38827a(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Nullable
    /* renamed from: E */
    private AppCompatActivity m38844E() {
        for (Context context = this.f254n; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    private void m38821a(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (!panelFeatureState.f289o && !this.f220C) {
            if (panelFeatureState.f275a == 0) {
                if ((this.f254n.getResources().getConfiguration().screenLayout & 15) == 4) {
                    return;
                }
            }
            Window.Callback p = m38774p();
            if (p == null || p.onMenuOpened(panelFeatureState.f275a, panelFeatureState.f284j)) {
                WindowManager windowManager = (WindowManager) this.f254n.getSystemService("window");
                if (windowManager != null && m38807b(panelFeatureState, keyEvent)) {
                    if (panelFeatureState.f281g == null || panelFeatureState.f291q) {
                        if (panelFeatureState.f281g == null) {
                            if (!m38823a(panelFeatureState) || panelFeatureState.f281g == null) {
                                return;
                            }
                        } else if (panelFeatureState.f291q && panelFeatureState.f281g.getChildCount() > 0) {
                            panelFeatureState.f281g.removeAllViews();
                        }
                        if (m38799c(panelFeatureState) && panelFeatureState.m38762a()) {
                            ViewGroup.LayoutParams layoutParams2 = panelFeatureState.f282h.getLayoutParams();
                            if (layoutParams2 == null) {
                                layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                            }
                            panelFeatureState.f281g.setBackgroundResource(panelFeatureState.f276b);
                            ViewParent parent = panelFeatureState.f282h.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(panelFeatureState.f282h);
                            }
                            panelFeatureState.f281g.addView(panelFeatureState.f282h, layoutParams2);
                            if (!panelFeatureState.f282h.hasFocus()) {
                                panelFeatureState.f282h.requestFocus();
                            }
                        } else {
                            return;
                        }
                    } else if (!(panelFeatureState.f283i == null || (layoutParams = panelFeatureState.f283i.getLayoutParams()) == null || layoutParams.width != -1)) {
                        i = -1;
                        panelFeatureState.f288n = false;
                        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f278d, panelFeatureState.f279e, 1002, 8519680, -3);
                        layoutParams3.gravity = panelFeatureState.f277c;
                        layoutParams3.windowAnimations = panelFeatureState.f280f;
                        windowManager.addView(panelFeatureState.f281g, layoutParams3);
                        panelFeatureState.f289o = true;
                        return;
                    }
                    i = -2;
                    panelFeatureState.f288n = false;
                    WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f278d, panelFeatureState.f279e, 1002, 8519680, -3);
                    layoutParams32.gravity = panelFeatureState.f277c;
                    layoutParams32.windowAnimations = panelFeatureState.f280f;
                    windowManager.addView(panelFeatureState.f281g, layoutParams32);
                    panelFeatureState.f289o = true;
                    return;
                }
                return;
            }
            m38820a(panelFeatureState, true);
        }
    }

    /* renamed from: a */
    private boolean m38823a(PanelFeatureState panelFeatureState) {
        panelFeatureState.m38761a(m38773q());
        panelFeatureState.f281g = new C0100h(panelFeatureState.f286l);
        panelFeatureState.f277c = 81;
        return true;
    }

    /* renamed from: a */
    private void m38818a(MenuBuilder fVar, boolean z) {
        DecorContentParent nVar = this.f225N;
        if (nVar == null || !nVar.mo37578h() || (ViewConfiguration.get(this.f254n).hasPermanentMenuKey() && !this.f225N.mo37576j())) {
            PanelFeatureState a = m38835a(0, true);
            a.f291q = true;
            m38820a(a, false);
            m38821a(a, (KeyEvent) null);
            return;
        }
        Window.Callback p = m38774p();
        if (this.f225N.mo37577i() && z) {
            this.f225N.mo37574l();
            if (!this.f220C) {
                p.onPanelClosed(108, m38835a(0, true).f284j);
            }
        } else if (p != null && !this.f220C) {
            if (this.f221D && (this.f222E & 1) != 0) {
                this.f255o.getDecorView().removeCallbacks(this.f248ak);
                this.f248ak.run();
            }
            PanelFeatureState a2 = m38835a(0, true);
            if (a2.f284j != null && !a2.f292r && p.onPreparePanel(0, a2.f283i, a2.f284j)) {
                p.onMenuOpened(108, a2.f284j);
                this.f225N.mo37575k();
            }
        }
    }

    /* renamed from: b */
    private boolean m38808b(PanelFeatureState panelFeatureState) {
        Context context = this.f254n;
        if ((panelFeatureState.f275a == 0 || panelFeatureState.f275a == 108) && this.f225N != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(C0060R.attr.actionBarTheme, typedValue, true);
            Resources.Theme theme2 = null;
            if (typedValue.resourceId != 0) {
                theme2 = context.getResources().newTheme();
                theme2.setTo(theme);
                theme2.applyStyle(typedValue.resourceId, true);
                theme2.resolveAttribute(C0060R.attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(C0060R.attr.actionBarWidgetTheme, typedValue, true);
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
        MenuBuilder fVar = new MenuBuilder(context);
        fVar.mo38194a(this);
        panelFeatureState.m38759a(fVar);
        return true;
    }

    /* renamed from: c */
    private boolean m38799c(PanelFeatureState panelFeatureState) {
        if (panelFeatureState.f283i != null) {
            panelFeatureState.f282h = panelFeatureState.f283i;
            return true;
        } else if (panelFeatureState.f284j == null) {
            return false;
        } else {
            if (this.f227P == null) {
                this.f227P = new C0101i();
            }
            panelFeatureState.f282h = (View) panelFeatureState.m38758a(this.f227P);
            return panelFeatureState.f282h != null;
        }
    }

    /* renamed from: b */
    private boolean m38807b(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        DecorContentParent nVar;
        DecorContentParent nVar2;
        DecorContentParent nVar3;
        if (this.f220C) {
            return false;
        }
        if (panelFeatureState.f287m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f237Z;
        if (!(panelFeatureState2 == null || panelFeatureState2 == panelFeatureState)) {
            m38820a(panelFeatureState2, false);
        }
        Window.Callback p = m38774p();
        if (p != null) {
            panelFeatureState.f283i = p.onCreatePanelView(panelFeatureState.f275a);
        }
        boolean z = panelFeatureState.f275a == 0 || panelFeatureState.f275a == 108;
        if (z && (nVar3 = this.f225N) != null) {
            nVar3.mo37573m();
        }
        if (panelFeatureState.f283i == null && (!z || !(m38776o() instanceof ToolbarActionBar))) {
            if (panelFeatureState.f284j == null || panelFeatureState.f292r) {
                if (panelFeatureState.f284j == null && (!m38808b(panelFeatureState) || panelFeatureState.f284j == null)) {
                    return false;
                }
                if (z && this.f225N != null) {
                    if (this.f226O == null) {
                        this.f226O = new C0092b();
                    }
                    this.f225N.mo37582a(panelFeatureState.f284j, this.f226O);
                }
                panelFeatureState.f284j.m38269i();
                if (!p.onCreatePanelMenu(panelFeatureState.f275a, panelFeatureState.f284j)) {
                    panelFeatureState.m38759a((MenuBuilder) null);
                    if (z && (nVar2 = this.f225N) != null) {
                        nVar2.mo37582a(null, this.f226O);
                    }
                    return false;
                }
                panelFeatureState.f292r = false;
            }
            panelFeatureState.f284j.m38269i();
            if (panelFeatureState.f295u != null) {
                panelFeatureState.f284j.m38282d(panelFeatureState.f295u);
                panelFeatureState.f295u = null;
            }
            if (!p.onPreparePanel(0, panelFeatureState.f283i, panelFeatureState.f284j)) {
                if (z && (nVar = this.f225N) != null) {
                    nVar.mo37582a(null, this.f226O);
                }
                panelFeatureState.f284j.m38268j();
                return false;
            }
            panelFeatureState.f290p = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f284j.setQwertyMode(panelFeatureState.f290p);
            panelFeatureState.f284j.m38268j();
        }
        panelFeatureState.f287m = true;
        panelFeatureState.f288n = false;
        this.f237Z = panelFeatureState;
        return true;
    }

    /* renamed from: b */
    void m38805b(MenuBuilder fVar) {
        if (!this.f235X) {
            this.f235X = true;
            this.f225N.mo37572n();
            Window.Callback p = m38774p();
            if (p != null && !this.f220C) {
                p.onPanelClosed(108, fVar);
            }
            this.f235X = false;
        }
    }

    /* renamed from: j */
    void m38783j(int i) {
        m38820a(m38835a(i, true), true);
    }

    /* renamed from: a */
    void m38820a(PanelFeatureState panelFeatureState, boolean z) {
        DecorContentParent nVar;
        if (!z || panelFeatureState.f275a != 0 || (nVar = this.f225N) == null || !nVar.mo37577i()) {
            WindowManager windowManager = (WindowManager) this.f254n.getSystemService("window");
            if (!(windowManager == null || !panelFeatureState.f289o || panelFeatureState.f281g == null)) {
                windowManager.removeView(panelFeatureState.f281g);
                if (z) {
                    m38836a(panelFeatureState.f275a, panelFeatureState, (Menu) null);
                }
            }
            panelFeatureState.f287m = false;
            panelFeatureState.f288n = false;
            panelFeatureState.f289o = false;
            panelFeatureState.f282h = null;
            panelFeatureState.f291q = true;
            if (this.f237Z == panelFeatureState) {
                this.f237Z = null;
                return;
            }
            return;
        }
        m38805b(panelFeatureState.f284j);
    }

    /* renamed from: d */
    private boolean m38795d(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState a = m38835a(i, true);
        if (!a.f289o) {
            return m38807b(a, keyEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m38792e(int r4, android.view.KeyEvent r5) {
        /*
            r3 = this;
            androidx.appcompat.view.b r0 = r3.f259s
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r3.m38835a(r4, r0)
            if (r4 != 0) goto L_0x0043
            androidx.appcompat.widget.n r4 = r3.f225N
            if (r4 == 0) goto L_0x0043
            boolean r4 = r4.mo37578h()
            if (r4 == 0) goto L_0x0043
            android.content.Context r4 = r3.f254n
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r4)
            boolean r4 = r4.hasPermanentMenuKey()
            if (r4 != 0) goto L_0x0043
            androidx.appcompat.widget.n r4 = r3.f225N
            boolean r4 = r4.mo37577i()
            if (r4 != 0) goto L_0x003c
            boolean r4 = r3.f220C
            if (r4 != 0) goto L_0x0063
            boolean r4 = r3.m38807b(r2, r5)
            if (r4 == 0) goto L_0x0063
            androidx.appcompat.widget.n r4 = r3.f225N
            boolean r4 = r4.mo37575k()
            goto L_0x006a
        L_0x003c:
            androidx.appcompat.widget.n r4 = r3.f225N
            boolean r4 = r4.mo37574l()
            goto L_0x006a
        L_0x0043:
            boolean r4 = r2.f289o
            if (r4 != 0) goto L_0x0065
            boolean r4 = r2.f288n
            if (r4 == 0) goto L_0x004c
            goto L_0x0065
        L_0x004c:
            boolean r4 = r2.f287m
            if (r4 == 0) goto L_0x0063
            boolean r4 = r2.f292r
            if (r4 == 0) goto L_0x005b
            r2.f287m = r1
            boolean r4 = r3.m38807b(r2, r5)
            goto L_0x005c
        L_0x005b:
            r4 = 1
        L_0x005c:
            if (r4 == 0) goto L_0x0063
            r3.m38821a(r2, r5)
            r4 = 1
            goto L_0x006a
        L_0x0063:
            r4 = 0
            goto L_0x006a
        L_0x0065:
            boolean r4 = r2.f289o
            r3.m38820a(r2, r0)
        L_0x006a:
            if (r4 == 0) goto L_0x0083
            android.content.Context r5 = r3.f254n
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m38792e(int, android.view.KeyEvent):boolean");
    }

    /* renamed from: a */
    void m38836a(int i, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f236Y;
                if (i < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f284j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f289o) && !this.f220C) {
            this.f223L.m38356a().onPanelClosed(i, menu);
        }
    }

    /* renamed from: a */
    PanelFeatureState m38830a(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f236Y;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i = 0; i < length; i++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
            if (panelFeatureState != null && panelFeatureState.f284j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    /* renamed from: a */
    protected PanelFeatureState m38835a(int i, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.f236Y;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f236Y = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i);
        panelFeatureStateArr[i] = panelFeatureState2;
        return panelFeatureState2;
    }

    /* renamed from: a */
    private boolean m38822a(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent, int i2) {
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f287m || m38807b(panelFeatureState, keyEvent)) && panelFeatureState.f284j != null) {
            z = panelFeatureState.f284j.performShortcut(i, keyEvent, i2);
        }
        if (z && (i2 & 1) == 0 && this.f225N == null) {
            m38820a(panelFeatureState, true);
        }
        return z;
    }

    /* renamed from: n */
    private void m38777n(int i) {
        this.f222E = (1 << i) | this.f222E;
        if (!this.f221D) {
            ViewCompat.m35285a(this.f255o.getDecorView(), this.f248ak);
            this.f221D = true;
        }
    }

    /* renamed from: k */
    void m38781k(int i) {
        PanelFeatureState a;
        PanelFeatureState a2 = m38835a(i, true);
        if (a2.f284j != null) {
            Bundle bundle = new Bundle();
            a2.f284j.m38284c(bundle);
            if (bundle.size() > 0) {
                a2.f295u = bundle;
            }
            a2.f284j.m38269i();
            a2.f284j.clear();
        }
        a2.f292r = true;
        a2.f291q = true;
        if ((i == 108 || i == 0) && this.f225N != null && (a = m38835a(0, false)) != null) {
            a.f287m = false;
            m38807b(a, (KeyEvent) null);
        }
    }

    /* renamed from: l */
    int m38779l(int i) {
        boolean z;
        boolean z2;
        ActionBarContextView actionBarContextView = this.f260t;
        int i2 = 0;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f260t.getLayoutParams();
            z = true;
            if (this.f260t.isShown()) {
                if (this.f250am == null) {
                    this.f250am = new Rect();
                    this.f251an = new Rect();
                }
                Rect rect = this.f250am;
                Rect rect2 = this.f251an;
                rect.set(0, i, 0, 0);
                ViewUtils.m37739a(this.f230S, rect, rect2);
                if (marginLayoutParams.topMargin != (rect2.top == 0 ? i : 0)) {
                    marginLayoutParams.topMargin = i;
                    View view = this.f232U;
                    if (view == null) {
                        this.f232U = new View(this.f254n);
                        this.f232U.setBackgroundColor(this.f254n.getResources().getColor(C0060R.color.abc_input_method_navigation_guard));
                        this.f230S.addView(this.f232U, -1, new ViewGroup.LayoutParams(-1, i));
                    } else {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams.height != i) {
                            layoutParams.height = i;
                            this.f232U.setLayoutParams(layoutParams);
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.f232U == null) {
                    z = false;
                }
                if (!this.f266z && z) {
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
                this.f260t.setLayoutParams(marginLayoutParams);
            }
        }
        View view2 = this.f232U;
        if (view2 != null) {
            if (!z) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
        return i;
    }

    /* renamed from: F */
    private void m38843F() {
        if (this.f229R) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: o */
    private int m38775o(int i) {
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

    /* renamed from: v */
    ViewGroup m38768v() {
        return this.f230S;
    }

    /* renamed from: w */
    void m38767w() {
        DecorContentParent nVar = this.f225N;
        if (nVar != null) {
            nVar.mo37572n();
        }
        if (this.f261u != null) {
            this.f255o.getDecorView().removeCallbacks(this.f262v);
            if (this.f261u.isShowing()) {
                try {
                    this.f261u.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f261u = null;
        }
        m38770t();
        PanelFeatureState a = m38835a(0, false);
        if (a != null && a.f284j != null) {
            a.f284j.close();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: k */
    public boolean mo38782k() {
        return m38798c(true);
    }

    /* renamed from: c */
    private boolean m38798c(boolean z) {
        if (this.f220C) {
            return false;
        }
        int G = m38842G();
        boolean b = m38811b(m38778m(G), z);
        if (G == 0) {
            m38766x().m38749d();
        } else {
            AbstractC0097f fVar = this.f246ai;
            if (fVar != null) {
                fVar.m38748e();
            }
        }
        if (G == 3) {
            m38841H().m38749d();
        } else {
            AbstractC0097f fVar2 = this.f247aj;
            if (fVar2 != null) {
                fVar2.m38748e();
            }
        }
        return b;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: f */
    public void mo38790f(int i) {
        if (this.f242ae != i) {
            this.f242ae = i;
            mo38782k();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: l */
    public int mo38780l() {
        return this.f242ae;
    }

    /* renamed from: m */
    int m38778m(int i) {
        if (i == -100) {
            return -1;
        }
        switch (i) {
            case -1:
            case 1:
            case 2:
                return i;
            case 0:
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) this.f254n.getSystemService(UiModeManager.class)).getNightMode() != 0) {
                    return m38766x().mo38746a();
                }
                return -1;
            case 3:
                return m38841H().mo38746a();
            default:
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
        }
    }

    /* renamed from: G */
    private int m38842G() {
        int i = this.f242ae;
        return i != -100 ? i : m38851m();
    }

    /* renamed from: b */
    private boolean m38811b(int i, boolean z) {
        int i2;
        int i3 = this.f254n.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        switch (i) {
            case 1:
                i2 = 16;
                break;
            case 2:
                i2 = 32;
                break;
            default:
                i2 = i3;
                break;
        }
        boolean I = m38840I();
        boolean z2 = false;
        if ((f216K || i2 != i3) && !I && Build.VERSION.SDK_INT >= 17 && !this.f239ab && (this.f253m instanceof android.view.ContextThemeWrapper)) {
            Configuration configuration = new Configuration();
            configuration.uiMode = (configuration.uiMode & (-49)) | i2;
            try {
                ((android.view.ContextThemeWrapper) this.f253m).applyOverrideConfiguration(configuration);
                z2 = true;
            } catch (IllegalStateException e) {
                Log.e("AppCompatDelegate", "updateForNightMode. Calling applyOverrideConfiguration() failed with an exception. Will fall back to using Resources.updateConfiguration()", e);
            }
        }
        int i4 = this.f254n.getResources().getConfiguration().uiMode & 48;
        if (!z2 && i4 != i2 && z && !I && this.f239ab && (Build.VERSION.SDK_INT >= 17 || this.f240ac)) {
            Object obj = this.f253m;
            if (obj instanceof Activity) {
                ActivityCompat.m36180g((Activity) obj);
                z2 = true;
            }
        }
        if (!z2 && i4 != i2) {
            m38801c(i2, I);
            z2 = true;
        }
        if (z2) {
            Object obj2 = this.f253m;
            if (obj2 instanceof AppCompatActivity) {
                ((AppCompatActivity) obj2).onNightModeChanged(i);
            }
        }
        return z2;
    }

    /* renamed from: c */
    private void m38801c(int i, boolean z) {
        Resources resources = this.f254n.getResources();
        Configuration configuration = new Configuration(resources.getConfiguration());
        configuration.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration, null);
        if (Build.VERSION.SDK_INT < 26) {
            ResourcesFlusher.m38655a(resources);
        }
        int i2 = this.f243af;
        if (i2 != 0) {
            this.f254n.setTheme(i2);
            if (Build.VERSION.SDK_INT >= 23) {
                this.f254n.getTheme().applyStyle(this.f243af, true);
            }
        }
        if (z) {
            Object obj = this.f253m;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof LifecycleOwner) {
                    if (((LifecycleOwner) activity).getLifecycle().mo33478a().isAtLeast(Lifecycle.State.STARTED)) {
                        activity.onConfigurationChanged(configuration);
                    }
                } else if (this.f241ad) {
                    activity.onConfigurationChanged(configuration);
                }
            }
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: x */
    final AbstractC0097f m38766x() {
        if (this.f246ai == null) {
            this.f246ai = new C0099g(TwilightManager.m38639a(this.f254n));
        }
        return this.f246ai;
    }

    /* renamed from: H */
    private AbstractC0097f m38841H() {
        if (this.f247aj == null) {
            this.f247aj = new C0096e(this.f254n);
        }
        return this.f247aj;
    }

    /* renamed from: I */
    private boolean m38840I() {
        if (!this.f245ah && (this.f253m instanceof Activity)) {
            PackageManager packageManager = this.f254n.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f254n, this.f253m.getClass()), 0);
                this.f244ag = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                this.f244ag = false;
            }
        }
        this.f245ah = true;
        return this.f244ag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$c */
    /* loaded from: classes.dex */
    public class C0093c implements ActionMode.AbstractC0137a {

        /* renamed from: b */
        private ActionMode.AbstractC0137a f302b;

        public C0093c(ActionMode.AbstractC0137a aVar) {
            this.f302b = aVar;
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0137a
        /* renamed from: a */
        public boolean mo38381a(ActionMode bVar, Menu menu) {
            return this.f302b.mo38381a(bVar, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0137a
        /* renamed from: b */
        public boolean mo38378b(ActionMode bVar, Menu menu) {
            return this.f302b.mo38378b(bVar, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0137a
        /* renamed from: a */
        public boolean mo38380a(ActionMode bVar, MenuItem menuItem) {
            return this.f302b.mo38380a(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0137a
        /* renamed from: a */
        public void mo38382a(ActionMode bVar) {
            this.f302b.mo38382a(bVar);
            if (AppCompatDelegateImpl.this.f261u != null) {
                AppCompatDelegateImpl.this.f255o.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f262v);
            }
            if (AppCompatDelegateImpl.this.f260t != null) {
                AppCompatDelegateImpl.this.m38770t();
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.f263w = ViewCompat.m35344F(appCompatDelegateImpl.f260t).m34830a(0.0f);
                AppCompatDelegateImpl.this.f263w.m34826a(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.c.1
                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    /* renamed from: b */
                    public void mo28498b(View view) {
                        AppCompatDelegateImpl.this.f260t.setVisibility(8);
                        if (AppCompatDelegateImpl.this.f261u != null) {
                            AppCompatDelegateImpl.this.f261u.dismiss();
                        } else if (AppCompatDelegateImpl.this.f260t.getParent() instanceof View) {
                            ViewCompat.m35330T((View) AppCompatDelegateImpl.this.f260t.getParent());
                        }
                        AppCompatDelegateImpl.this.f260t.removeAllViews();
                        AppCompatDelegateImpl.this.f263w.m34826a((ViewPropertyAnimatorListener) null);
                        AppCompatDelegateImpl.this.f263w = null;
                    }
                });
            }
            if (AppCompatDelegateImpl.this.f256p != null) {
                AppCompatDelegateImpl.this.f256p.onSupportActionModeFinished(AppCompatDelegateImpl.this.f259s);
            }
            AppCompatDelegateImpl.this.f259s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$i */
    /* loaded from: classes.dex */
    public final class C0101i implements MenuPresenter.AbstractC0159a {
        C0101i() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
        /* renamed from: a */
        public void mo38108a(MenuBuilder fVar, boolean z) {
            MenuBuilder r = fVar.mo38186r();
            boolean z2 = r != fVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                fVar = r;
            }
            PanelFeatureState a = appCompatDelegateImpl.m38830a((Menu) fVar);
            if (a == null) {
                return;
            }
            if (z2) {
                AppCompatDelegateImpl.this.m38836a(a.f275a, a, r);
                AppCompatDelegateImpl.this.m38820a(a, true);
                return;
            }
            AppCompatDelegateImpl.this.m38820a(a, z);
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
        /* renamed from: a */
        public boolean mo38109a(MenuBuilder fVar) {
            Window.Callback p;
            if (fVar != null || !AppCompatDelegateImpl.this.f264x || (p = AppCompatDelegateImpl.this.m38774p()) == null || AppCompatDelegateImpl.this.f220C) {
                return true;
            }
            p.onMenuOpened(108, fVar);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$b */
    /* loaded from: classes.dex */
    public final class C0092b implements MenuPresenter.AbstractC0159a {
        C0092b() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
        /* renamed from: a */
        public boolean mo38109a(MenuBuilder fVar) {
            Window.Callback p = AppCompatDelegateImpl.this.m38774p();
            if (p == null) {
                return true;
            }
            p.onMenuOpened(108, fVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
        /* renamed from: a */
        public void mo38108a(MenuBuilder fVar, boolean z) {
            AppCompatDelegateImpl.this.m38805b(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class PanelFeatureState {

        /* renamed from: a */
        int f275a;

        /* renamed from: b */
        int f276b;

        /* renamed from: c */
        int f277c;

        /* renamed from: d */
        int f278d;

        /* renamed from: e */
        int f279e;

        /* renamed from: f */
        int f280f;

        /* renamed from: g */
        ViewGroup f281g;

        /* renamed from: h */
        View f282h;

        /* renamed from: i */
        View f283i;

        /* renamed from: j */
        MenuBuilder f284j;

        /* renamed from: k */
        ListMenuPresenter f285k;

        /* renamed from: l */
        Context f286l;

        /* renamed from: m */
        boolean f287m;

        /* renamed from: n */
        boolean f288n;

        /* renamed from: o */
        boolean f289o;

        /* renamed from: p */
        public boolean f290p;

        /* renamed from: q */
        boolean f291q = false;

        /* renamed from: r */
        boolean f292r;

        /* renamed from: s */
        boolean f293s;

        /* renamed from: t */
        Bundle f294t;

        /* renamed from: u */
        Bundle f295u;

        PanelFeatureState(int i) {
            this.f275a = i;
        }

        /* renamed from: a */
        public boolean m38762a() {
            if (this.f282h == null) {
                return false;
            }
            return this.f283i != null || this.f285k.m38324a().getCount() > 0;
        }

        /* renamed from: b */
        public void m38757b() {
            MenuBuilder fVar = this.f284j;
            if (fVar != null) {
                fVar.m38288b(this.f285k);
            }
            this.f285k = null;
        }

        /* renamed from: a */
        void m38761a(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(C0060R.attr.actionBarPopupTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                newTheme.applyStyle(typedValue.resourceId, true);
            }
            newTheme.resolveAttribute(C0060R.attr.panelMenuListTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                newTheme.applyStyle(typedValue.resourceId, true);
            } else {
                newTheme.applyStyle(C0060R.style.Theme_AppCompat_CompactMenu, true);
            }
            ContextThemeWrapper dVar = new ContextThemeWrapper(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f286l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(C0060R.styleable.AppCompatTheme);
            this.f276b = obtainStyledAttributes.getResourceId(C0060R.styleable.AppCompatTheme_panelBackground, 0);
            this.f280f = obtainStyledAttributes.getResourceId(C0060R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        void m38759a(MenuBuilder fVar) {
            ListMenuPresenter dVar;
            MenuBuilder fVar2 = this.f284j;
            if (fVar != fVar2) {
                if (fVar2 != null) {
                    fVar2.m38288b(this.f285k);
                }
                this.f284j = fVar;
                if (fVar != null && (dVar = this.f285k) != null) {
                    fVar.m38297a(dVar);
                }
            }
        }

        /* renamed from: a */
        MenuView m38758a(MenuPresenter.AbstractC0159a aVar) {
            if (this.f284j == null) {
                return null;
            }
            if (this.f285k == null) {
                this.f285k = new ListMenuPresenter(this.f286l, C0060R.C0063layout.abc_list_menu_item_layout);
                this.f285k.mo14683a(aVar);
                this.f284j.m38297a(this.f285k);
            }
            return this.f285k.mo14687a(this.f281g);
        }

        /* renamed from: c */
        Parcelable m38756c() {
            SavedState savedState = new SavedState();
            savedState.f296a = this.f275a;
            savedState.f297b = this.f289o;
            if (this.f284j != null) {
                savedState.f298c = new Bundle();
                this.f284j.m38304a(savedState.f298c);
            }
            return savedState;
        }

        /* renamed from: a */
        void m38760a(Parcelable parcelable) {
            SavedState savedState = (SavedState) parcelable;
            this.f275a = savedState.f296a;
            this.f293s = savedState.f297b;
            this.f294t = savedState.f298c;
            this.f282h = null;
            this.f281g = null;
        }

        /* renamed from: d */
        void m38755d() {
            Bundle bundle;
            MenuBuilder fVar = this.f284j;
            if (fVar != null && (bundle = this.f294t) != null) {
                fVar.m38290b(bundle);
                this.f294t = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState.SavedState.1
                /* renamed from: a */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.m38754a(parcel, classLoader);
                }

                /* renamed from: a */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.m38754a(parcel, null);
                }

                /* renamed from: a */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }
            };

            /* renamed from: a */
            int f296a;

            /* renamed from: b */
            boolean f297b;

            /* renamed from: c */
            Bundle f298c;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            SavedState() {
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f296a);
                parcel.writeInt(this.f297b ? 1 : 0);
                if (this.f297b) {
                    parcel.writeBundle(this.f298c);
                }
            }

            /* renamed from: a */
            static SavedState m38754a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f296a = parcel.readInt();
                boolean z = true;
                if (parcel.readInt() != 1) {
                    z = false;
                }
                savedState.f297b = z;
                if (savedState.f297b) {
                    savedState.f298c = parcel.readBundle(classLoader);
                }
                return savedState;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$h */
    /* loaded from: classes.dex */
    public class C0100h extends ContentFrameLayout {
        public C0100h(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m38831a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m38743a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m38783j(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(AppCompatResources.m38901b(getContext(), i));
        }

        /* renamed from: a */
        private boolean m38743a(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$d */
    /* loaded from: classes.dex */
    public class C0095d extends WindowCallbackWrapper {
        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
        }

        C0095d(Window.Callback callback) {
            super(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m38831a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m38837a(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof MenuBuilder)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            MenuBuilder fVar = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
            if (i == 0 && fVar == null) {
                return false;
            }
            if (fVar != null) {
                fVar.m38278e(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (fVar != null) {
                fVar.m38278e(false);
            }
            return onPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.m38785i(i);
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            AppCompatDelegateImpl.this.m38787h(i);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            if (AppCompatDelegateImpl.this.mo38784j()) {
                return m38750a(callback);
            }
            return super.onWindowStartingActionMode(callback);
        }

        /* renamed from: a */
        final android.view.ActionMode m38750a(ActionMode.Callback callback) {
            SupportActionModeWrapper.C0138a aVar = new SupportActionModeWrapper.C0138a(AppCompatDelegateImpl.this.f254n, callback);
            androidx.appcompat.view.ActionMode a = AppCompatDelegateImpl.this.mo38819a(aVar);
            if (a != null) {
                return aVar.m38379b(a);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        @RequiresApi(23)
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (!AppCompatDelegateImpl.this.mo38784j() || i != 0) {
                return super.onWindowStartingActionMode(callback, i);
            }
            return m38750a(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        @RequiresApi(24)
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            PanelFeatureState a = AppCompatDelegateImpl.this.m38835a(0, true);
            if (a == null || a.f284j == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, a.f284j, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$f */
    /* loaded from: classes.dex */
    public abstract class AbstractC0097f {

        /* renamed from: a */
        private BroadcastReceiver f307a;

        /* renamed from: a */
        abstract int mo38746a();

        /* renamed from: b */
        abstract void mo38745b();

        @Nullable
        /* renamed from: c */
        abstract IntentFilter mo38744c();

        AbstractC0097f() {
        }

        /* renamed from: d */
        void m38749d() {
            m38748e();
            IntentFilter c = mo38744c();
            if (c != null && c.countActions() != 0) {
                if (this.f307a == null) {
                    this.f307a = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.f.1
                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context, Intent intent) {
                            AbstractC0097f.this.mo38745b();
                        }
                    };
                }
                AppCompatDelegateImpl.this.f254n.registerReceiver(this.f307a, c);
            }
        }

        /* renamed from: e */
        void m38748e() {
            if (this.f307a != null) {
                try {
                    AppCompatDelegateImpl.this.f254n.unregisterReceiver(this.f307a);
                } catch (IllegalArgumentException unused) {
                }
                this.f307a = null;
            }
        }

        /* renamed from: f */
        boolean m38747f() {
            return this.f307a != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$g */
    /* loaded from: classes.dex */
    public class C0099g extends AbstractC0097f {

        /* renamed from: c */
        private final TwilightManager f311c;

        C0099g(TwilightManager kVar) {
            super();
            this.f311c = kVar;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: a */
        public int mo38746a() {
            return this.f311c.m38640a() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: b */
        public void mo38745b() {
            AppCompatDelegateImpl.this.mo38782k();
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: c */
        IntentFilter mo38744c() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$e */
    /* loaded from: classes.dex */
    public class C0096e extends AbstractC0097f {

        /* renamed from: c */
        private final PowerManager f306c;

        C0096e(Context context) {
            super();
            this.f306c = (PowerManager) context.getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: a */
        public int mo38746a() {
            return (Build.VERSION.SDK_INT < 21 || !this.f306c.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: b */
        public void mo38745b() {
            AppCompatDelegateImpl.this.mo38782k();
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: c */
        IntentFilter mo38744c() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: h */
    public final ActionBarDrawerToggle.AbstractC0104a mo38788h() {
        return new C0091a();
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$a */
    /* loaded from: classes.dex */
    private class C0091a implements ActionBarDrawerToggle.AbstractC0104a {
        C0091a() {
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: a */
        public Drawable mo38723a() {
            TintTypedArray a = TintTypedArray.m37788a(mo38720b(), (AttributeSet) null, new int[]{C0060R.attr.homeAsUpIndicator});
            Drawable a2 = a.m37797a(0);
            a.m37776e();
            return a2;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: b */
        public Context mo38720b() {
            return AppCompatDelegateImpl.this.m38773q();
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: c */
        public boolean mo38719c() {
            ActionBar a = AppCompatDelegateImpl.this.mo38839a();
            return (a == null || (a.mo38577g() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: a */
        public void mo38721a(Drawable drawable, int i) {
            ActionBar a = AppCompatDelegateImpl.this.mo38839a();
            if (a != null) {
                a.mo38579f(drawable);
                a.mo38562l(i);
            }
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0104a
        /* renamed from: a */
        public void mo38722a(int i) {
            ActionBar a = AppCompatDelegateImpl.this.mo38839a();
            if (a != null) {
                a.mo38562l(i);
            }
        }
    }
}

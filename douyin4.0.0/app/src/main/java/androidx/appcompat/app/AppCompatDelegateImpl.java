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
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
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
import androidx.annotation.CallSuper;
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
import androidx.core.app.NavUtils;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.p032h.ObjectsCompat;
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
import androidx.p013b.SimpleArrayMap;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import java.lang.Thread;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements LayoutInflater.Factory2, MenuBuilder.AbstractC0154a {

    /* renamed from: H */
    private static final SimpleArrayMap<String, Integer> f212H = new SimpleArrayMap<>();

    /* renamed from: I */
    private static final boolean f213I;

    /* renamed from: J */
    private static final int[] f214J;

    /* renamed from: K */
    private static final boolean f215K;

    /* renamed from: L */
    private static final boolean f216L;

    /* renamed from: M */
    private static boolean f217M = false;

    /* renamed from: m */
    static final String f218m = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";

    /* renamed from: A */
    boolean f219A;

    /* renamed from: B */
    boolean f220B;

    /* renamed from: C */
    boolean f221C;

    /* renamed from: D */
    boolean f222D;

    /* renamed from: E */
    boolean f223E;

    /* renamed from: F */
    boolean f224F;

    /* renamed from: G */
    int f225G;

    /* renamed from: N */
    private C0095d f226N;

    /* renamed from: O */
    private CharSequence f227O;

    /* renamed from: P */
    private DecorContentParent f228P;

    /* renamed from: Q */
    private C0092b f229Q;

    /* renamed from: R */
    private C0105m f230R;

    /* renamed from: S */
    private boolean f231S;

    /* renamed from: T */
    private boolean f232T;

    /* renamed from: U */
    private TextView f233U;

    /* renamed from: V */
    private View f234V;

    /* renamed from: W */
    private boolean f235W;

    /* renamed from: X */
    private boolean f236X;

    /* renamed from: Y */
    private boolean f237Y;

    /* renamed from: Z */
    private PanelFeatureState[] f238Z;

    /* renamed from: aa */
    private PanelFeatureState f239aa;

    /* renamed from: ab */
    private boolean f240ab;

    /* renamed from: ac */
    private boolean f241ac;

    /* renamed from: ad */
    private boolean f242ad;

    /* renamed from: ae */
    private boolean f243ae;

    /* renamed from: af */
    private int f244af;

    /* renamed from: ag */
    private int f245ag;

    /* renamed from: ah */
    private boolean f246ah;

    /* renamed from: ai */
    private boolean f247ai;

    /* renamed from: aj */
    private AbstractC0097f f248aj;

    /* renamed from: ak */
    private AbstractC0097f f249ak;

    /* renamed from: al */
    private final Runnable f250al;

    /* renamed from: am */
    private boolean f251am;

    /* renamed from: an */
    private Rect f252an;

    /* renamed from: ao */
    private Rect f253ao;

    /* renamed from: ap */
    private AppCompatViewInflater f254ap;

    /* renamed from: n */
    final Object f255n;

    /* renamed from: o */
    final Context f256o;

    /* renamed from: p */
    Window f257p;

    /* renamed from: q */
    final AppCompatCallback f258q;

    /* renamed from: r */
    ActionBar f259r;

    /* renamed from: s */
    MenuInflater f260s;

    /* renamed from: t */
    ActionMode f261t;

    /* renamed from: u */
    ActionBarContextView f262u;

    /* renamed from: v */
    PopupWindow f263v;

    /* renamed from: w */
    Runnable f264w;

    /* renamed from: x */
    ViewPropertyAnimatorCompat f265x;

    /* renamed from: y */
    ViewGroup f266y;

    /* renamed from: z */
    boolean f267z;

    /* renamed from: a */
    void m43756a(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: c */
    public void mo43728c(Bundle bundle) {
    }

    static {
        boolean z = false;
        f213I = Build.VERSION.SDK_INT < 21;
        f214J = new int[]{16842836};
        f215K = !"robolectric".equals(Build.FINGERPRINT);
        if (Build.VERSION.SDK_INT >= 17) {
            z = true;
        }
        f216L = z;
        if (f213I && !f217M) {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
                    if (m43691a(th)) {
                        Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + AppCompatDelegateImpl.f218m);
                        notFoundException.initCause(th.getCause());
                        notFoundException.setStackTrace(th.getStackTrace());
                        defaultUncaughtExceptionHandler.uncaughtException(thread, notFoundException);
                        return;
                    }
                    defaultUncaughtExceptionHandler.uncaughtException(thread, th);
                }

                /* renamed from: a */
                private boolean m43691a(Throwable th) {
                    String message;
                    if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                        return false;
                    }
                    return message.contains("drawable") || message.contains("Drawable");
                }
            });
            f217M = true;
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
        this.f265x = null;
        this.f231S = true;
        this.f244af = -100;
        this.f250al = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.2
            @Override // java.lang.Runnable
            public void run() {
                if ((AppCompatDelegateImpl.this.f225G & 1) != 0) {
                    AppCompatDelegateImpl.this.m43707k(0);
                }
                if ((AppCompatDelegateImpl.this.f225G & 4096) != 0) {
                    AppCompatDelegateImpl.this.m43707k(108);
                }
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.f224F = false;
                appCompatDelegateImpl.f225G = 0;
            }
        };
        this.f256o = context;
        this.f258q = dVar;
        this.f255n = obj;
        if (this.f244af == -100 && (this.f255n instanceof Dialog) && (E = m43776E()) != null) {
            this.f244af = E.getDelegate().mo43706l();
        }
        if (this.f244af == -100 && (num = f212H.get(this.f255n.getClass().getName())) != null) {
            this.f244af = num.intValue();
            f212H.remove(this.f255n.getClass().getName());
        }
        if (window != null) {
            m43754a(window);
        }
        AppCompatDrawableManager.m42612a();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @NonNull
    @CallSuper
    /* renamed from: b */
    public Context mo43740b(@NonNull Context context) {
        this.f241ac = true;
        int a = m43766a(context, m43774G());
        Configuration configuration = null;
        if (f216L && (context instanceof ContextThemeWrapper)) {
            try {
                C0103k.m43668a((ContextThemeWrapper) context, m43765a(context, a, (Configuration) null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
            try {
                ((androidx.appcompat.view.ContextThemeWrapper) context).m43329a(m43765a(context, a, (Configuration) null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f215K) {
            return super.mo43740b(context);
        }
        try {
            Configuration configuration2 = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
            Configuration configuration3 = context.getResources().getConfiguration();
            if (!configuration2.equals(configuration3)) {
                configuration = m43763a(configuration2, configuration3);
            }
            Configuration a2 = m43765a(context, a, configuration);
            androidx.appcompat.view.ContextThemeWrapper dVar = new androidx.appcompat.view.ContextThemeWrapper(context, C0060R.style.Theme_AppCompat_Empty);
            dVar.m43329a(a2);
            boolean z = false;
            try {
                if (context.getTheme() != null) {
                    z = true;
                }
            } catch (NullPointerException unused3) {
            }
            if (z) {
                ResourcesCompat.C0523b.m39596a(dVar.getTheme());
            }
            return super.mo43740b(dVar);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Application failed to obtain resources from itself", e);
        }
    }

    @RequiresApi(17)
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$k */
    /* loaded from: classes.dex */
    private static class C0103k {
        private C0103k() {
        }

        /* renamed from: a */
        static void m43668a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo43762a(Bundle bundle) {
        this.f241ac = true;
        m43721d(false);
        m43780A();
        Object obj = this.f255n;
        if (obj instanceof Activity) {
            String str = null;
            try {
                str = NavUtils.m39927c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                ActionBar o = m43703o();
                if (o == null) {
                    this.f251am = true;
                } else {
                    o.mo43496h(true);
                }
            }
            m43788a(this);
        }
        this.f242ad = true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: b */
    public void mo43739b(Bundle bundle) {
        m43779B();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public ActionBar mo43772a() {
        m43693y();
        return this.f259r;
    }

    /* renamed from: o */
    final ActionBar m43703o() {
        return this.f259r;
    }

    /* renamed from: p */
    final Window.Callback m43702p() {
        return this.f257p.getCallback();
    }

    /* renamed from: y */
    private void m43693y() {
        m43779B();
        if (this.f267z && this.f259r == null) {
            Object obj = this.f255n;
            if (obj instanceof Activity) {
                this.f259r = new WindowDecorActionBar((Activity) obj, this.f219A);
            } else if (obj instanceof Dialog) {
                this.f259r = new WindowDecorActionBar((Dialog) obj);
            }
            ActionBar actionBar = this.f259r;
            if (actionBar != null) {
                actionBar.mo43496h(this.f251am);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo43748a(Toolbar toolbar) {
        if (this.f255n instanceof Activity) {
            ActionBar a = mo43772a();
            if (!(a instanceof WindowDecorActionBar)) {
                this.f260s = null;
                if (a != null) {
                    a.mo43567z();
                }
                if (toolbar != null) {
                    ToolbarActionBar jVar = new ToolbarActionBar(toolbar, m43700r(), this.f226N);
                    this.f259r = jVar;
                    this.f257p.setCallback(jVar.m43574A());
                } else {
                    this.f259r = null;
                    this.f257p.setCallback(this.f226N);
                }
                mo43717f();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    /* renamed from: q */
    final Context m43701q() {
        ActionBar a = mo43772a();
        Context p = a != null ? a.mo43477p() : null;
        return p == null ? this.f256o : p;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: b */
    public MenuInflater mo43744b() {
        if (this.f260s == null) {
            m43693y();
            ActionBar actionBar = this.f259r;
            this.f260s = new SupportMenuInflater(actionBar != null ? actionBar.mo43477p() : this.f256o);
        }
        return this.f260s;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @Nullable
    /* renamed from: b */
    public <T extends View> T mo43743b(@IdRes int i) {
        m43779B();
        return (T) this.f257p.findViewById(i);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo43764a(Configuration configuration) {
        ActionBar a;
        if (this.f267z && this.f232T && (a = mo43772a()) != null) {
            a.mo43544a(configuration);
        }
        AppCompatDrawableManager.m42604b().m42610a(this.f256o);
        m43721d(false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: c */
    public void mo43732c() {
        this.f243ae = true;
        mo43708k();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: d */
    public void mo43725d() {
        this.f243ae = false;
        ActionBar a = mo43772a();
        if (a != null) {
            a.mo43493i(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: e */
    public void mo43720e() {
        ActionBar a = mo43772a();
        if (a != null) {
            a.mo43493i(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo43759a(View view) {
        m43779B();
        ViewGroup viewGroup = (ViewGroup) this.f266y.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f226N.m43280a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: c */
    public void mo43731c(int i) {
        m43779B();
        ViewGroup viewGroup = (ViewGroup) this.f266y.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f256o).inflate(i, viewGroup);
        this.f226N.m43280a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo43758a(View view, ViewGroup.LayoutParams layoutParams) {
        m43779B();
        ViewGroup viewGroup = (ViewGroup) this.f266y.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f226N.m43280a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: b */
    public void mo43737b(View view, ViewGroup.LayoutParams layoutParams) {
        m43779B();
        ((ViewGroup) this.f266y.findViewById(16908290)).addView(view, layoutParams);
        this.f226N.m43280a().onContentChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo43715g() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f255n
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0009
            m43787b(r3)
        L_0x0009:
            boolean r0 = r3.f224F
            if (r0 == 0) goto L_0x0018
            android.view.Window r0 = r3.f257p
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f250al
            r0.removeCallbacks(r1)
        L_0x0018:
            r0 = 0
            r3.f243ae = r0
            r0 = 1
            r3.f223E = r0
            int r0 = r3.f244af
            r1 = -100
            if (r0 == r1) goto L_0x0048
            java.lang.Object r0 = r3.f255n
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x0048
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L_0x0048
            androidx.b.i<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.f212H
            java.lang.Object r1 = r3.f255n
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f244af
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L_0x0057
        L_0x0048:
            androidx.b.i<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.f212H
            java.lang.Object r1 = r3.f255n
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L_0x0057:
            androidx.appcompat.app.ActionBar r0 = r3.f259r
            if (r0 == 0) goto L_0x005e
            r0.mo43567z()
        L_0x005e:
            r3.m43692z()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.mo43715g():void");
    }

    /* renamed from: z */
    private void m43692z() {
        AbstractC0097f fVar = this.f248aj;
        if (fVar != null) {
            fVar.m43676e();
        }
        AbstractC0097f fVar2 = this.f249ak;
        if (fVar2 != null) {
            fVar2.m43676e();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo43771a(@StyleRes int i) {
        this.f245ag = i;
    }

    /* renamed from: A */
    private void m43780A() {
        if (this.f257p == null) {
            Object obj = this.f255n;
            if (obj instanceof Activity) {
                m43754a(((Activity) obj).getWindow());
            }
        }
        if (this.f257p == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* renamed from: a */
    private void m43754a(@NonNull Window window) {
        if (this.f257p == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof C0095d)) {
                this.f226N = new C0095d(callback);
                window.setCallback(this.f226N);
                TintTypedArray a = TintTypedArray.m42709a(this.f256o, (AttributeSet) null, f214J);
                Drawable b = a.m42706b(0);
                if (b != null) {
                    window.setBackgroundDrawable(b);
                }
                a.m42694f();
                this.f257p = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    /* renamed from: B */
    private void m43779B() {
        if (!this.f232T) {
            this.f266y = m43778C();
            CharSequence r = m43700r();
            if (!TextUtils.isEmpty(r)) {
                DecorContentParent nVar = this.f228P;
                if (nVar != null) {
                    nVar.setWindowTitle(r);
                } else if (m43703o() != null) {
                    m43703o().mo43511d(r);
                } else {
                    TextView textView = this.f233U;
                    if (textView != null) {
                        textView.setText(r);
                    }
                }
            }
            m43777D();
            m43756a(this.f266y);
            this.f232T = true;
            PanelFeatureState a = m43768a(0, false);
            if (this.f223E) {
                return;
            }
            if (a == null || a.f285j == null) {
                m43705l(108);
            }
        }
    }

    /* renamed from: C */
    private ViewGroup m43778C() {
        ViewGroup viewGroup;
        Context context;
        TypedArray obtainStyledAttributes = this.f256o.obtainStyledAttributes(C0060R.styleable.AppCompatTheme);
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTheme_windowActionBar)) {
            if (obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_windowNoTitle, false)) {
                mo43724d(1);
            } else if (obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_windowActionBar, false)) {
                mo43724d(108);
            }
            if (obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
                mo43724d(109);
            }
            if (obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
                mo43724d(10);
            }
            this.f221C = obtainStyledAttributes.getBoolean(C0060R.styleable.AppCompatTheme_android_windowIsFloating, false);
            obtainStyledAttributes.recycle();
            m43780A();
            this.f257p.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.f256o);
            if (this.f222D) {
                viewGroup = this.f220B ? (ViewGroup) from.inflate(C0060R.C0063layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(C0060R.C0063layout.abc_screen_simple, (ViewGroup) null);
            } else if (this.f221C) {
                viewGroup = (ViewGroup) from.inflate(C0060R.C0063layout.abc_dialog_title_material, (ViewGroup) null);
                this.f219A = false;
                this.f267z = false;
            } else if (this.f267z) {
                TypedValue typedValue = new TypedValue();
                this.f256o.getTheme().resolveAttribute(C0060R.attr.actionBarTheme, typedValue, true);
                if (typedValue.resourceId != 0) {
                    context = new androidx.appcompat.view.ContextThemeWrapper(this.f256o, typedValue.resourceId);
                } else {
                    context = this.f256o;
                }
                viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(C0060R.C0063layout.abc_screen_toolbar, (ViewGroup) null);
                this.f228P = (DecorContentParent) viewGroup.findViewById(C0060R.C0062id.decor_content_parent);
                this.f228P.setWindowCallback(m43702p());
                if (this.f219A) {
                    this.f228P.mo42504a(109);
                }
                if (this.f235W) {
                    this.f228P.mo42504a(2);
                }
                if (this.f236X) {
                    this.f228P.mo42504a(5);
                }
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                if (Build.VERSION.SDK_INT >= 21) {
                    ViewCompat.m39054a(viewGroup, new OnApplyWindowInsetsListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.3
                        @Override // androidx.core.view.OnApplyWindowInsetsListener
                        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat anVar) {
                            int b = anVar.m38536b();
                            int a = AppCompatDelegateImpl.this.m43747a(anVar, (Rect) null);
                            if (b != a) {
                                anVar = anVar.m38541a(anVar.m38542a(), a, anVar.m38534c(), anVar.m38533d());
                            }
                            return ViewCompat.m39056a(view, anVar);
                        }
                    });
                } else if (viewGroup instanceof FitWindowsViewGroup) {
                    ((FitWindowsViewGroup) viewGroup).setOnFitSystemWindowsListener(new FitWindowsViewGroup.AbstractC0261a() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.4
                        @Override // androidx.appcompat.widget.FitWindowsViewGroup.AbstractC0261a
                        /* renamed from: a */
                        public void mo42414a(Rect rect) {
                            rect.top = AppCompatDelegateImpl.this.m43747a((WindowInsetsCompat) null, rect);
                        }
                    });
                }
                if (this.f228P == null) {
                    this.f233U = (TextView) viewGroup.findViewById(C0060R.C0062id.title);
                }
                ViewUtils.m42658b(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C0060R.C0062id.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) this.f257p.findViewById(16908290);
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
                this.f257p.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new ContentFrameLayout.AbstractC0201a() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.5
                    @Override // androidx.appcompat.widget.ContentFrameLayout.AbstractC0201a
                    /* renamed from: a */
                    public void mo42983a() {
                    }

                    @Override // androidx.appcompat.widget.ContentFrameLayout.AbstractC0201a
                    /* renamed from: b */
                    public void mo42982b() {
                        AppCompatDelegateImpl.this.m43695w();
                    }
                });
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f267z + ", windowActionBarOverlay: " + this.f219A + ", android:windowIsFloating: " + this.f221C + ", windowActionModeOverlay: " + this.f220B + ", windowNoTitle: " + this.f222D + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    /* renamed from: D */
    private void m43777D() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f266y.findViewById(16908290);
        View decorView = this.f257p.getDecorView();
        contentFrameLayout.m42985a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f256o.obtainStyledAttributes(C0060R.styleable.AppCompatTheme);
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
    public boolean mo43724d(int i) {
        int m = m43704m(i);
        if (this.f222D && m == 108) {
            return false;
        }
        if (this.f267z && m == 1) {
            this.f267z = false;
        }
        switch (m) {
            case 1:
                m43775F();
                this.f222D = true;
                return true;
            case 2:
                m43775F();
                this.f235W = true;
                return true;
            case 5:
                m43775F();
                this.f236X = true;
                return true;
            case 10:
                m43775F();
                this.f220B = true;
                return true;
            case 108:
                m43775F();
                this.f267z = true;
                return true;
            case 109:
                m43775F();
                this.f219A = true;
                return true;
            default:
                return this.f257p.requestFeature(m);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: e */
    public boolean mo43719e(int i) {
        boolean z;
        switch (m43704m(i)) {
            case 1:
                z = this.f222D;
                break;
            case 2:
                z = this.f235W;
                break;
            case 5:
                z = this.f236X;
                break;
            case 10:
                z = this.f220B;
                break;
            case 108:
                z = this.f267z;
                break;
            case 109:
                z = this.f219A;
                break;
            default:
                z = false;
                break;
        }
        return z || this.f257p.hasFeature(i);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public final void mo43746a(CharSequence charSequence) {
        this.f227O = charSequence;
        DecorContentParent nVar = this.f228P;
        if (nVar != null) {
            nVar.setWindowTitle(charSequence);
        } else if (m43703o() != null) {
            m43703o().mo43511d(charSequence);
        } else {
            TextView textView = this.f233U;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    /* renamed from: r */
    final CharSequence m43700r() {
        Object obj = this.f255n;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.f227O;
    }

    /* renamed from: h */
    void m43713h(int i) {
        if (i == 108) {
            ActionBar a = mo43772a();
            if (a != null) {
                a.mo43490j(false);
            }
        } else if (i == 0) {
            PanelFeatureState a2 = m43768a(i, true);
            if (a2.f290o) {
                m43750a(a2, false);
            }
        }
    }

    /* renamed from: i */
    void m43711i(int i) {
        ActionBar a;
        if (i == 108 && (a = mo43772a()) != null) {
            a.mo43490j(true);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
    /* renamed from: a */
    public boolean mo17201a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
        PanelFeatureState a;
        Window.Callback p = m43702p();
        if (p == null || this.f223E || (a = m43760a((Menu) fVar.mo43110r())) == null) {
            return false;
        }
        return p.onMenuItemSelected(a.f276a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
    /* renamed from: a */
    public void mo17202a(@NonNull MenuBuilder fVar) {
        m43726c(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public ActionMode mo43749a(@NonNull ActionMode.AbstractC0141a aVar) {
        AppCompatCallback dVar;
        if (aVar != null) {
            ActionMode bVar = this.f261t;
            if (bVar != null) {
                bVar.mo43314c();
            }
            C0093c cVar = new C0093c(aVar);
            ActionBar a = mo43772a();
            if (a != null) {
                this.f261t = a.mo43534a(cVar);
                ActionMode bVar2 = this.f261t;
                if (!(bVar2 == null || (dVar = this.f258q) == null)) {
                    dVar.onSupportActionModeStarted(bVar2);
                }
            }
            if (this.f261t == null) {
                this.f261t = m43734b(cVar);
            }
            return this.f261t;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: f */
    public void mo43717f() {
        ActionBar a = mo43772a();
        if (a == null || !a.mo43568w()) {
            m43705l(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.appcompat.view.ActionMode m43734b(@androidx.annotation.NonNull androidx.appcompat.view.ActionMode.AbstractC0141a r8) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m43734b(androidx.appcompat.view.b$a):androidx.appcompat.view.b");
    }

    /* renamed from: s */
    final boolean m43699s() {
        ViewGroup viewGroup;
        return this.f232T && (viewGroup = this.f266y) != null && ViewCompat.m39035ag(viewGroup);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo43745a(boolean z) {
        this.f231S = z;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: j */
    public boolean mo43710j() {
        return this.f231S;
    }

    /* renamed from: t */
    void m43698t() {
        ViewPropertyAnimatorCompat aiVar = this.f265x;
        if (aiVar != null) {
            aiVar.m38569d();
        }
    }

    /* renamed from: u */
    boolean m43697u() {
        ActionMode bVar = this.f261t;
        if (bVar != null) {
            bVar.mo43314c();
            return true;
        }
        ActionBar a = mo43772a();
        return a != null && a.mo43471x();
    }

    /* renamed from: a */
    boolean m43770a(int i, KeyEvent keyEvent) {
        ActionBar a = mo43772a();
        if (a != null && a.mo43545a(i, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f239aa;
        if (panelFeatureState == null || !m43752a(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            if (this.f239aa == null) {
                PanelFeatureState a2 = m43768a(0, true);
                m43735b(a2, keyEvent);
                boolean a3 = m43752a(a2, keyEvent.getKeyCode(), keyEvent, 1);
                a2.f288m = false;
                if (a3) {
                    return true;
                }
            }
            return false;
        }
        PanelFeatureState panelFeatureState2 = this.f239aa;
        if (panelFeatureState2 != null) {
            panelFeatureState2.f289n = true;
        }
        return true;
    }

    /* renamed from: a */
    boolean m43761a(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f255n;
        boolean z = true;
        if (((obj instanceof KeyEventDispatcher.AbstractC0640a) || (obj instanceof AppCompatDialog)) && (decorView = this.f257p.getDecorView()) != null && KeyEventDispatcher.m38398a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f226N.m43280a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z = false;
        }
        return z ? m43730c(keyCode, keyEvent) : m43742b(keyCode, keyEvent);
    }

    /* renamed from: b */
    boolean m43742b(int i, KeyEvent keyEvent) {
        if (i == 4) {
            boolean z = this.f240ab;
            this.f240ab = false;
            PanelFeatureState a = m43768a(0, false);
            if (a != null && a.f290o) {
                if (!z) {
                    m43750a(a, true);
                }
                return true;
            } else if (m43697u()) {
                return true;
            }
        } else if (i == 82) {
            m43718e(0, keyEvent);
            return true;
        }
        return false;
    }

    /* renamed from: c */
    boolean m43730c(int i, KeyEvent keyEvent) {
        boolean z = true;
        if (i == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z = false;
            }
            this.f240ab = z;
        } else if (i == 82) {
            m43723d(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public View mo43757a(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z = false;
        if (this.f254ap == null) {
            String string = this.f256o.obtainStyledAttributes(C0060R.styleable.AppCompatTheme).getString(C0060R.styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.f254ap = new AppCompatViewInflater();
            } else {
                try {
                    this.f254ap = (AppCompatViewInflater) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f254ap = new AppCompatViewInflater();
                }
            }
        }
        if (!f213I) {
            z = false;
        } else if (!(attributeSet instanceof XmlPullParser)) {
            z = m43755a((ViewParent) view);
        } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
            z = true;
        }
        return this.f254ap.createView(view, str, context, attributeSet, z, f213I, true, VectorEnabledTintResources.m42664a());
    }

    /* renamed from: a */
    private boolean m43755a(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f257p.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ViewCompat.m39031ak((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: i */
    public void mo43712i() {
        LayoutInflater from = LayoutInflater.from(this.f256o);
        if (from.getFactory() == null) {
            LayoutInflaterCompat.m38395a(from, this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return mo43757a(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Nullable
    /* renamed from: E */
    private AppCompatActivity m43776E() {
        for (Context context = this.f256o; context != null; context = ((ContextWrapper) context).getBaseContext()) {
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
    private void m43751a(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (!panelFeatureState.f290o && !this.f223E) {
            if (panelFeatureState.f276a == 0) {
                if ((this.f256o.getResources().getConfiguration().screenLayout & 15) == 4) {
                    return;
                }
            }
            Window.Callback p = m43702p();
            if (p == null || p.onMenuOpened(panelFeatureState.f276a, panelFeatureState.f285j)) {
                WindowManager windowManager = (WindowManager) this.f256o.getSystemService("window");
                if (windowManager != null && m43735b(panelFeatureState, keyEvent)) {
                    if (panelFeatureState.f282g == null || panelFeatureState.f292q) {
                        if (panelFeatureState.f282g == null) {
                            if (!m43753a(panelFeatureState) || panelFeatureState.f282g == null) {
                                return;
                            }
                        } else if (panelFeatureState.f292q && panelFeatureState.f282g.getChildCount() > 0) {
                            panelFeatureState.f282g.removeAllViews();
                        }
                        if (!m43727c(panelFeatureState) || !panelFeatureState.m43690a()) {
                            panelFeatureState.f292q = true;
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams2 = panelFeatureState.f283h.getLayoutParams();
                        if (layoutParams2 == null) {
                            layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                        }
                        panelFeatureState.f282g.setBackgroundResource(panelFeatureState.f277b);
                        ViewParent parent = panelFeatureState.f283h.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(panelFeatureState.f283h);
                        }
                        panelFeatureState.f282g.addView(panelFeatureState.f283h, layoutParams2);
                        if (!panelFeatureState.f283h.hasFocus()) {
                            panelFeatureState.f283h.requestFocus();
                        }
                    } else if (!(panelFeatureState.f284i == null || (layoutParams = panelFeatureState.f284i.getLayoutParams()) == null || layoutParams.width != -1)) {
                        i = -1;
                        panelFeatureState.f289n = false;
                        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f279d, panelFeatureState.f280e, 1002, 8519680, -3);
                        layoutParams3.gravity = panelFeatureState.f278c;
                        layoutParams3.windowAnimations = panelFeatureState.f281f;
                        windowManager.addView(panelFeatureState.f282g, layoutParams3);
                        panelFeatureState.f290o = true;
                        return;
                    }
                    i = -2;
                    panelFeatureState.f289n = false;
                    WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f279d, panelFeatureState.f280e, 1002, 8519680, -3);
                    layoutParams32.gravity = panelFeatureState.f278c;
                    layoutParams32.windowAnimations = panelFeatureState.f281f;
                    windowManager.addView(panelFeatureState.f282g, layoutParams32);
                    panelFeatureState.f290o = true;
                    return;
                }
                return;
            }
            m43750a(panelFeatureState, true);
        }
    }

    /* renamed from: a */
    private boolean m43753a(PanelFeatureState panelFeatureState) {
        panelFeatureState.m43689a(m43701q());
        panelFeatureState.f282g = new C0104l(panelFeatureState.f287l);
        panelFeatureState.f278c = 81;
        return true;
    }

    /* renamed from: c */
    private void m43726c(boolean z) {
        DecorContentParent nVar = this.f228P;
        if (nVar == null || !nVar.mo42498h() || (ViewConfiguration.get(this.f256o).hasPermanentMenuKey() && !this.f228P.mo42496j())) {
            PanelFeatureState a = m43768a(0, true);
            a.f292q = true;
            m43750a(a, false);
            m43751a(a, (KeyEvent) null);
            return;
        }
        Window.Callback p = m43702p();
        if (this.f228P.mo42497i() && z) {
            this.f228P.mo42494l();
            if (!this.f223E) {
                p.onPanelClosed(108, m43768a(0, true).f285j);
            }
        } else if (p != null && !this.f223E) {
            if (this.f224F && (this.f225G & 1) != 0) {
                this.f257p.getDecorView().removeCallbacks(this.f250al);
                this.f250al.run();
            }
            PanelFeatureState a2 = m43768a(0, true);
            if (a2.f285j != null && !a2.f293r && p.onPreparePanel(0, a2.f284i, a2.f285j)) {
                p.onMenuOpened(108, a2.f285j);
                this.f228P.mo42495k();
            }
        }
    }

    /* renamed from: b */
    private boolean m43736b(PanelFeatureState panelFeatureState) {
        Context context = this.f256o;
        if ((panelFeatureState.f276a == 0 || panelFeatureState.f276a == 108) && this.f228P != null) {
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
                androidx.appcompat.view.ContextThemeWrapper dVar = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
                dVar.getTheme().setTo(theme2);
                context = dVar;
            }
        }
        MenuBuilder fVar = new MenuBuilder(context);
        fVar.mo43118a(this);
        panelFeatureState.m43687a(fVar);
        return true;
    }

    /* renamed from: c */
    private boolean m43727c(PanelFeatureState panelFeatureState) {
        if (panelFeatureState.f284i != null) {
            panelFeatureState.f283h = panelFeatureState.f284i;
            return true;
        } else if (panelFeatureState.f285j == null) {
            return false;
        } else {
            if (this.f230R == null) {
                this.f230R = new C0105m();
            }
            panelFeatureState.f283h = (View) panelFeatureState.m43686a(this.f230R);
            return panelFeatureState.f283h != null;
        }
    }

    /* renamed from: b */
    private boolean m43735b(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        DecorContentParent nVar;
        DecorContentParent nVar2;
        DecorContentParent nVar3;
        if (this.f223E) {
            return false;
        }
        if (panelFeatureState.f288m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f239aa;
        if (!(panelFeatureState2 == null || panelFeatureState2 == panelFeatureState)) {
            m43750a(panelFeatureState2, false);
        }
        Window.Callback p = m43702p();
        if (p != null) {
            panelFeatureState.f284i = p.onCreatePanelView(panelFeatureState.f276a);
        }
        boolean z = panelFeatureState.f276a == 0 || panelFeatureState.f276a == 108;
        if (z && (nVar3 = this.f228P) != null) {
            nVar3.mo42493m();
        }
        if (panelFeatureState.f284i == null && (!z || !(m43703o() instanceof ToolbarActionBar))) {
            if (panelFeatureState.f285j == null || panelFeatureState.f293r) {
                if (panelFeatureState.f285j == null && (!m43736b(panelFeatureState) || panelFeatureState.f285j == null)) {
                    return false;
                }
                if (z && this.f228P != null) {
                    if (this.f229Q == null) {
                        this.f229Q = new C0092b();
                    }
                    this.f228P.mo42502a(panelFeatureState.f285j, this.f229Q);
                }
                panelFeatureState.f285j.m43193i();
                if (!p.onCreatePanelMenu(panelFeatureState.f276a, panelFeatureState.f285j)) {
                    panelFeatureState.m43687a((MenuBuilder) null);
                    if (z && (nVar2 = this.f228P) != null) {
                        nVar2.mo42502a(null, this.f229Q);
                    }
                    return false;
                }
                panelFeatureState.f293r = false;
            }
            panelFeatureState.f285j.m43193i();
            if (panelFeatureState.f296u != null) {
                panelFeatureState.f285j.m43206d(panelFeatureState.f296u);
                panelFeatureState.f296u = null;
            }
            if (!p.onPreparePanel(0, panelFeatureState.f284i, panelFeatureState.f285j)) {
                if (z && (nVar = this.f228P) != null) {
                    nVar.mo42502a(null, this.f229Q);
                }
                panelFeatureState.f285j.m43192j();
                return false;
            }
            panelFeatureState.f291p = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f285j.setQwertyMode(panelFeatureState.f291p);
            panelFeatureState.f285j.m43192j();
        }
        panelFeatureState.f288m = true;
        panelFeatureState.f289n = false;
        this.f239aa = panelFeatureState;
        return true;
    }

    /* renamed from: b */
    void m43733b(@NonNull MenuBuilder fVar) {
        if (!this.f237Y) {
            this.f237Y = true;
            this.f228P.mo42492n();
            Window.Callback p = m43702p();
            if (p != null && !this.f223E) {
                p.onPanelClosed(108, fVar);
            }
            this.f237Y = false;
        }
    }

    /* renamed from: j */
    void m43709j(int i) {
        m43750a(m43768a(i, true), true);
    }

    /* renamed from: a */
    void m43750a(PanelFeatureState panelFeatureState, boolean z) {
        DecorContentParent nVar;
        if (!z || panelFeatureState.f276a != 0 || (nVar = this.f228P) == null || !nVar.mo42497i()) {
            WindowManager windowManager = (WindowManager) this.f256o.getSystemService("window");
            if (!(windowManager == null || !panelFeatureState.f290o || panelFeatureState.f282g == null)) {
                windowManager.removeView(panelFeatureState.f282g);
                if (z) {
                    m43769a(panelFeatureState.f276a, panelFeatureState, (Menu) null);
                }
            }
            panelFeatureState.f288m = false;
            panelFeatureState.f289n = false;
            panelFeatureState.f290o = false;
            panelFeatureState.f283h = null;
            panelFeatureState.f292q = true;
            if (this.f239aa == panelFeatureState) {
                this.f239aa = null;
                return;
            }
            return;
        }
        m43733b(panelFeatureState.f285j);
    }

    /* renamed from: d */
    private boolean m43723d(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState a = m43768a(i, true);
        if (!a.f290o) {
            return m43735b(a, keyEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m43718e(int r4, android.view.KeyEvent r5) {
        /*
            r3 = this;
            androidx.appcompat.view.b r0 = r3.f261t
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r3.m43768a(r4, r0)
            if (r4 != 0) goto L_0x0043
            androidx.appcompat.widget.n r4 = r3.f228P
            if (r4 == 0) goto L_0x0043
            boolean r4 = r4.mo42498h()
            if (r4 == 0) goto L_0x0043
            android.content.Context r4 = r3.f256o
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r4)
            boolean r4 = r4.hasPermanentMenuKey()
            if (r4 != 0) goto L_0x0043
            androidx.appcompat.widget.n r4 = r3.f228P
            boolean r4 = r4.mo42497i()
            if (r4 != 0) goto L_0x003c
            boolean r4 = r3.f223E
            if (r4 != 0) goto L_0x0063
            boolean r4 = r3.m43735b(r2, r5)
            if (r4 == 0) goto L_0x0063
            androidx.appcompat.widget.n r4 = r3.f228P
            boolean r4 = r4.mo42495k()
            goto L_0x006a
        L_0x003c:
            androidx.appcompat.widget.n r4 = r3.f228P
            boolean r4 = r4.mo42494l()
            goto L_0x006a
        L_0x0043:
            boolean r4 = r2.f290o
            if (r4 != 0) goto L_0x0065
            boolean r4 = r2.f289n
            if (r4 == 0) goto L_0x004c
            goto L_0x0065
        L_0x004c:
            boolean r4 = r2.f288m
            if (r4 == 0) goto L_0x0063
            boolean r4 = r2.f293r
            if (r4 == 0) goto L_0x005b
            r2.f288m = r1
            boolean r4 = r3.m43735b(r2, r5)
            goto L_0x005c
        L_0x005b:
            r4 = 1
        L_0x005c:
            if (r4 == 0) goto L_0x0063
            r3.m43751a(r2, r5)
            r4 = 1
            goto L_0x006a
        L_0x0063:
            r4 = 0
            goto L_0x006a
        L_0x0065:
            boolean r4 = r2.f290o
            r3.m43750a(r2, r0)
        L_0x006a:
            if (r4 == 0) goto L_0x0087
            android.content.Context r5 = r3.f256o
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r0 = "audio"
            java.lang.Object r5 = r5.getSystemService(r0)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L_0x0080
            r5.playSoundEffect(r1)
            goto L_0x0087
        L_0x0080:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r0 = "Couldn't get audio manager"
            android.util.Log.w(r5, r0)
        L_0x0087:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m43718e(int, android.view.KeyEvent):boolean");
    }

    /* renamed from: a */
    void m43769a(int i, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f238Z;
                if (i < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f285j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f290o) && !this.f223E) {
            this.f226N.m43280a().onPanelClosed(i, menu);
        }
    }

    /* renamed from: a */
    PanelFeatureState m43760a(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f238Z;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i = 0; i < length; i++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
            if (panelFeatureState != null && panelFeatureState.f285j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    /* renamed from: a */
    protected PanelFeatureState m43768a(int i, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.f238Z;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f238Z = panelFeatureStateArr2;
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
    private boolean m43752a(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent, int i2) {
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f288m || m43735b(panelFeatureState, keyEvent)) && panelFeatureState.f285j != null) {
            z = panelFeatureState.f285j.performShortcut(i, keyEvent, i2);
        }
        if (z && (i2 & 1) == 0 && this.f228P == null) {
            m43750a(panelFeatureState, true);
        }
        return z;
    }

    /* renamed from: l */
    private void m43705l(int i) {
        this.f225G = (1 << i) | this.f225G;
        if (!this.f224F) {
            ViewCompat.m39051a(this.f257p.getDecorView(), this.f250al);
            this.f224F = true;
        }
    }

    /* renamed from: k */
    void m43707k(int i) {
        PanelFeatureState a;
        PanelFeatureState a2 = m43768a(i, true);
        if (a2.f285j != null) {
            Bundle bundle = new Bundle();
            a2.f285j.m43208c(bundle);
            if (bundle.size() > 0) {
                a2.f296u = bundle;
            }
            a2.f285j.m43193i();
            a2.f285j.clear();
        }
        a2.f293r = true;
        a2.f292q = true;
        if ((i == 108 || i == 0) && this.f228P != null && (a = m43768a(0, false)) != null) {
            a.f288m = false;
            m43735b(a, (KeyEvent) null);
        }
    }

    /* renamed from: a */
    final int m43747a(@Nullable WindowInsetsCompat anVar, @Nullable Rect rect) {
        int i;
        boolean z;
        boolean z2;
        int i2 = 0;
        if (anVar != null) {
            i = anVar.m38536b();
        } else {
            i = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f262u;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f262u.getLayoutParams();
            z = true;
            if (this.f262u.isShown()) {
                if (this.f252an == null) {
                    this.f252an = new Rect();
                    this.f253ao = new Rect();
                }
                Rect rect2 = this.f252an;
                Rect rect3 = this.f253ao;
                if (anVar == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(anVar.m38542a(), anVar.m38536b(), anVar.m38534c(), anVar.m38533d());
                }
                ViewUtils.m42659a(this.f266y, rect2, rect3);
                int i3 = rect2.top;
                int i4 = rect2.left;
                int i5 = rect2.right;
                WindowInsetsCompat X = ViewCompat.m39094X(this.f266y);
                int a = X == null ? 0 : X.m38542a();
                int c = X == null ? 0 : X.m38534c();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z2 = true;
                }
                if (i3 <= 0 || this.f234V != null) {
                    View view = this.f234V;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (!(marginLayoutParams2.height == marginLayoutParams.topMargin && marginLayoutParams2.leftMargin == a && marginLayoutParams2.rightMargin == c)) {
                            marginLayoutParams2.height = marginLayoutParams.topMargin;
                            marginLayoutParams2.leftMargin = a;
                            marginLayoutParams2.rightMargin = c;
                            this.f234V.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    this.f234V = new View(this.f256o);
                    this.f234V.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = a;
                    layoutParams.rightMargin = c;
                    this.f266y.addView(this.f234V, -1, layoutParams);
                }
                if (this.f234V == null) {
                    z = false;
                }
                if (z && this.f234V.getVisibility() != 0) {
                    m43738b(this.f234V);
                }
                if (!this.f220B && z) {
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
                this.f262u.setLayoutParams(marginLayoutParams);
            }
        }
        View view2 = this.f234V;
        if (view2 != null) {
            if (!z) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
        return i;
    }

    /* renamed from: b */
    private void m43738b(View view) {
        int i;
        if ((ViewCompat.m39099S(view) & 8192) != 0) {
            i = ContextCompat.m39724c(this.f256o, C0060R.color.abc_decor_view_status_guard_light);
        } else {
            i = ContextCompat.m39724c(this.f256o, C0060R.color.abc_decor_view_status_guard);
        }
        view.setBackgroundColor(i);
    }

    /* renamed from: F */
    private void m43775F() {
        if (this.f232T) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: m */
    private int m43704m(int i) {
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
    ViewGroup m43696v() {
        return this.f266y;
    }

    /* renamed from: w */
    void m43695w() {
        DecorContentParent nVar = this.f228P;
        if (nVar != null) {
            nVar.mo42492n();
        }
        if (this.f263v != null) {
            this.f257p.getDecorView().removeCallbacks(this.f264w);
            if (this.f263v.isShowing()) {
                try {
                    this.f263v.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f263v = null;
        }
        m43698t();
        PanelFeatureState a = m43768a(0, false);
        if (a != null && a.f285j != null) {
            a.f285j.close();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: k */
    public boolean mo43708k() {
        return m43721d(true);
    }

    /* renamed from: d */
    private boolean m43721d(boolean z) {
        if (this.f223E) {
            return false;
        }
        int G = m43774G();
        boolean b = m43741b(m43766a(this.f256o, G), z);
        if (G == 0) {
            m43729c(this.f256o).m43677d();
        } else {
            AbstractC0097f fVar = this.f248aj;
            if (fVar != null) {
                fVar.m43676e();
            }
        }
        if (G == 3) {
            m43722d(this.f256o).m43677d();
        } else {
            AbstractC0097f fVar2 = this.f249ak;
            if (fVar2 != null) {
                fVar2.m43676e();
            }
        }
        return b;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @RequiresApi(17)
    /* renamed from: f */
    public void mo43716f(int i) {
        if (this.f244af != i) {
            this.f244af = i;
            if (this.f241ac) {
                mo43708k();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: l */
    public int mo43706l() {
        return this.f244af;
    }

    /* renamed from: a */
    int m43766a(@NonNull Context context, int i) {
        if (i == -100) {
            return -1;
        }
        switch (i) {
            case -1:
            case 1:
            case 2:
                return i;
            case 0:
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() != 0) {
                    return m43729c(context).mo43674a();
                }
                return -1;
            case 3:
                return m43722d(context).mo43674a();
            default:
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
        }
    }

    /* renamed from: G */
    private int m43774G() {
        int i = this.f244af;
        return i != -100 ? i : m43783m();
    }

    @NonNull
    /* renamed from: a */
    private Configuration m43765a(@NonNull Context context, int i, @Nullable Configuration configuration) {
        int i2;
        switch (i) {
            case 1:
                i2 = 16;
                break;
            case 2:
                i2 = 32;
                break;
            default:
                i2 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
                break;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m43741b(int r7, boolean r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.f256o
            r1 = 0
            android.content.res.Configuration r0 = r6.m43765a(r0, r7, r1)
            boolean r2 = r6.m43773H()
            android.content.Context r3 = r6.f256o
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.uiMode
            r3 = r3 & 48
            int r0 = r0.uiMode
            r0 = r0 & 48
            r4 = 1
            if (r3 == r0) goto L_0x0047
            if (r8 == 0) goto L_0x0047
            if (r2 != 0) goto L_0x0047
            boolean r8 = r6.f241ac
            if (r8 == 0) goto L_0x0047
            boolean r8 = androidx.appcompat.app.AppCompatDelegateImpl.f215K
            if (r8 != 0) goto L_0x0030
            boolean r8 = r6.f242ad
            if (r8 == 0) goto L_0x0047
        L_0x0030:
            java.lang.Object r8 = r6.f255n
            boolean r5 = r8 instanceof android.app.Activity
            if (r5 == 0) goto L_0x0047
            android.app.Activity r8 = (android.app.Activity) r8
            boolean r8 = r8.isChild()
            if (r8 != 0) goto L_0x0047
            java.lang.Object r8 = r6.f255n
            android.app.Activity r8 = (android.app.Activity) r8
            androidx.core.app.ActivityCompat.m39981g(r8)
            r8 = 1
            goto L_0x0048
        L_0x0047:
            r8 = 0
        L_0x0048:
            if (r8 != 0) goto L_0x0050
            if (r3 == r0) goto L_0x0050
            r6.m43767a(r0, r2, r1)
            r8 = 1
        L_0x0050:
            if (r8 == 0) goto L_0x005d
            java.lang.Object r0 = r6.f255n
            boolean r1 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r1 == 0) goto L_0x005d
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            r0.onNightModeChanged(r7)
        L_0x005d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m43741b(int, boolean):boolean");
    }

    /* renamed from: a */
    private void m43767a(int i, boolean z, @Nullable Configuration configuration) {
        Resources resources = this.f256o.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            ResourcesFlusher.m43579a(resources);
        }
        int i2 = this.f245ag;
        if (i2 != 0) {
            this.f256o.setTheme(i2);
            if (Build.VERSION.SDK_INT >= 23) {
                this.f256o.getTheme().applyStyle(this.f245ag, true);
            }
        }
        if (z) {
            Object obj = this.f255n;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof LifecycleOwner) {
                    if (((LifecycleOwner) activity).getLifecycle().mo37159a().isAtLeast(Lifecycle.State.STARTED)) {
                        activity.onConfigurationChanged(configuration2);
                    }
                } else if (this.f243ae) {
                    activity.onConfigurationChanged(configuration2);
                }
            }
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    /* renamed from: x */
    final AbstractC0097f m43694x() {
        return m43729c(this.f256o);
    }

    /* renamed from: c */
    private AbstractC0097f m43729c(@NonNull Context context) {
        if (this.f248aj == null) {
            this.f248aj = new C0099g(TwilightManager.m43563a(context));
        }
        return this.f248aj;
    }

    /* renamed from: d */
    private AbstractC0097f m43722d(@NonNull Context context) {
        if (this.f249ak == null) {
            this.f249ak = new C0096e(context);
        }
        return this.f249ak;
    }

    /* renamed from: H */
    private boolean m43773H() {
        int i;
        if (!this.f247ai && (this.f255n instanceof Activity)) {
            PackageManager packageManager = this.f256o.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    i = 269221888;
                } else {
                    i = Build.VERSION.SDK_INT >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f256o, this.f255n.getClass()), i);
                this.f246ah = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                this.f246ah = false;
            }
        }
        this.f247ai = true;
        return this.f246ah;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$c */
    /* loaded from: classes.dex */
    public class C0093c implements ActionMode.AbstractC0141a {

        /* renamed from: b */
        private ActionMode.AbstractC0141a f303b;

        public C0093c(ActionMode.AbstractC0141a aVar) {
            this.f303b = aVar;
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0141a
        /* renamed from: a */
        public boolean mo43305a(ActionMode bVar, Menu menu) {
            return this.f303b.mo43305a(bVar, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0141a
        /* renamed from: b */
        public boolean mo43302b(ActionMode bVar, Menu menu) {
            ViewCompat.m39098T(AppCompatDelegateImpl.this.f266y);
            return this.f303b.mo43302b(bVar, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0141a
        /* renamed from: a */
        public boolean mo43304a(ActionMode bVar, MenuItem menuItem) {
            return this.f303b.mo43304a(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0141a
        /* renamed from: a */
        public void mo43306a(ActionMode bVar) {
            this.f303b.mo43306a(bVar);
            if (AppCompatDelegateImpl.this.f263v != null) {
                AppCompatDelegateImpl.this.f257p.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f264w);
            }
            if (AppCompatDelegateImpl.this.f262u != null) {
                AppCompatDelegateImpl.this.m43698t();
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.f265x = ViewCompat.m39112F(appCompatDelegateImpl.f262u).m38582a(0.0f);
                AppCompatDelegateImpl.this.f265x.m38578a(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.c.1
                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    /* renamed from: b */
                    public void mo32342b(View view) {
                        AppCompatDelegateImpl.this.f262u.setVisibility(8);
                        if (AppCompatDelegateImpl.this.f263v != null) {
                            AppCompatDelegateImpl.this.f263v.dismiss();
                        } else if (AppCompatDelegateImpl.this.f262u.getParent() instanceof View) {
                            ViewCompat.m39098T((View) AppCompatDelegateImpl.this.f262u.getParent());
                        }
                        AppCompatDelegateImpl.this.f262u.removeAllViews();
                        AppCompatDelegateImpl.this.f265x.m38578a((ViewPropertyAnimatorListener) null);
                        AppCompatDelegateImpl.this.f265x = null;
                        ViewCompat.m39098T(AppCompatDelegateImpl.this.f266y);
                    }
                });
            }
            if (AppCompatDelegateImpl.this.f258q != null) {
                AppCompatDelegateImpl.this.f258q.onSupportActionModeFinished(AppCompatDelegateImpl.this.f261t);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl2.f261t = null;
            ViewCompat.m39098T(appCompatDelegateImpl2.f266y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$m */
    /* loaded from: classes.dex */
    public final class C0105m implements MenuPresenter.AbstractC0163a {
        C0105m() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public void mo43031a(@NonNull MenuBuilder fVar, boolean z) {
            MenuBuilder r = fVar.mo43110r();
            boolean z2 = r != fVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                fVar = r;
            }
            PanelFeatureState a = appCompatDelegateImpl.m43760a((Menu) fVar);
            if (a == null) {
                return;
            }
            if (z2) {
                AppCompatDelegateImpl.this.m43769a(a.f276a, a, r);
                AppCompatDelegateImpl.this.m43750a(a, true);
                return;
            }
            AppCompatDelegateImpl.this.m43750a(a, z);
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public boolean mo43032a(@NonNull MenuBuilder fVar) {
            Window.Callback p;
            if (fVar != fVar.mo43110r() || !AppCompatDelegateImpl.this.f267z || (p = AppCompatDelegateImpl.this.m43702p()) == null || AppCompatDelegateImpl.this.f223E) {
                return true;
            }
            p.onMenuOpened(108, fVar);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$b */
    /* loaded from: classes.dex */
    public final class C0092b implements MenuPresenter.AbstractC0163a {
        C0092b() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public boolean mo43032a(@NonNull MenuBuilder fVar) {
            Window.Callback p = AppCompatDelegateImpl.this.m43702p();
            if (p == null) {
                return true;
            }
            p.onMenuOpened(108, fVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public void mo43031a(@NonNull MenuBuilder fVar, boolean z) {
            AppCompatDelegateImpl.this.m43733b(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class PanelFeatureState {

        /* renamed from: a */
        int f276a;

        /* renamed from: b */
        int f277b;

        /* renamed from: c */
        int f278c;

        /* renamed from: d */
        int f279d;

        /* renamed from: e */
        int f280e;

        /* renamed from: f */
        int f281f;

        /* renamed from: g */
        ViewGroup f282g;

        /* renamed from: h */
        View f283h;

        /* renamed from: i */
        View f284i;

        /* renamed from: j */
        MenuBuilder f285j;

        /* renamed from: k */
        ListMenuPresenter f286k;

        /* renamed from: l */
        Context f287l;

        /* renamed from: m */
        boolean f288m;

        /* renamed from: n */
        boolean f289n;

        /* renamed from: o */
        boolean f290o;

        /* renamed from: p */
        public boolean f291p;

        /* renamed from: q */
        boolean f292q = false;

        /* renamed from: r */
        boolean f293r;

        /* renamed from: s */
        boolean f294s;

        /* renamed from: t */
        Bundle f295t;

        /* renamed from: u */
        Bundle f296u;

        PanelFeatureState(int i) {
            this.f276a = i;
        }

        /* renamed from: a */
        public boolean m43690a() {
            if (this.f283h == null) {
                return false;
            }
            return this.f284i != null || this.f286k.m43248a().getCount() > 0;
        }

        /* renamed from: b */
        public void m43685b() {
            MenuBuilder fVar = this.f285j;
            if (fVar != null) {
                fVar.m43212b(this.f286k);
            }
            this.f286k = null;
        }

        /* renamed from: a */
        void m43689a(Context context) {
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
            androidx.appcompat.view.ContextThemeWrapper dVar = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f287l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(C0060R.styleable.AppCompatTheme);
            this.f277b = obtainStyledAttributes.getResourceId(C0060R.styleable.AppCompatTheme_panelBackground, 0);
            this.f281f = obtainStyledAttributes.getResourceId(C0060R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        void m43687a(MenuBuilder fVar) {
            ListMenuPresenter dVar;
            MenuBuilder fVar2 = this.f285j;
            if (fVar != fVar2) {
                if (fVar2 != null) {
                    fVar2.m43212b(this.f286k);
                }
                this.f285j = fVar;
                if (fVar != null && (dVar = this.f286k) != null) {
                    fVar.m43221a(dVar);
                }
            }
        }

        /* renamed from: a */
        MenuView m43686a(MenuPresenter.AbstractC0163a aVar) {
            if (this.f285j == null) {
                return null;
            }
            if (this.f286k == null) {
                this.f286k = new ListMenuPresenter(this.f287l, C0060R.C0063layout.abc_list_menu_item_layout);
                this.f286k.mo17268a(aVar);
                this.f285j.m43221a(this.f286k);
            }
            return this.f286k.mo17272a(this.f282g);
        }

        /* renamed from: c */
        Parcelable m43684c() {
            SavedState savedState = new SavedState();
            savedState.f297a = this.f276a;
            savedState.f298b = this.f290o;
            if (this.f285j != null) {
                savedState.f299c = new Bundle();
                this.f285j.m43228a(savedState.f299c);
            }
            return savedState;
        }

        /* renamed from: a */
        void m43688a(Parcelable parcelable) {
            SavedState savedState = (SavedState) parcelable;
            this.f276a = savedState.f297a;
            this.f294s = savedState.f298b;
            this.f295t = savedState.f299c;
            this.f283h = null;
            this.f282g = null;
        }

        /* renamed from: d */
        void m43683d() {
            Bundle bundle;
            MenuBuilder fVar = this.f285j;
            if (fVar != null && (bundle = this.f295t) != null) {
                fVar.m43214b(bundle);
                this.f295t = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState.SavedState.1
                /* renamed from: a */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.m43682a(parcel, classLoader);
                }

                /* renamed from: a */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.m43682a(parcel, null);
                }

                /* renamed from: a */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }
            };

            /* renamed from: a */
            int f297a;

            /* renamed from: b */
            boolean f298b;

            /* renamed from: c */
            Bundle f299c;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            SavedState() {
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f297a);
                parcel.writeInt(this.f298b ? 1 : 0);
                if (this.f298b) {
                    parcel.writeBundle(this.f299c);
                }
            }

            /* renamed from: a */
            static SavedState m43682a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f297a = parcel.readInt();
                boolean z = true;
                if (parcel.readInt() != 1) {
                    z = false;
                }
                savedState.f298b = z;
                if (savedState.f298b) {
                    savedState.f299c = parcel.readBundle(classLoader);
                }
                return savedState;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$l */
    /* loaded from: classes.dex */
    public class C0104l extends ContentFrameLayout {
        public C0104l(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m43761a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m43667a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m43709j(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(AppCompatResources.m43834b(getContext(), i));
        }

        /* renamed from: a */
        private boolean m43667a(int i, int i2) {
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
            return AppCompatDelegateImpl.this.m43761a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m43770a(keyEvent.getKeyCode(), keyEvent);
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
                fVar.m43202e(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (fVar != null) {
                fVar.m43202e(false);
            }
            return onPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.m43711i(i);
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            AppCompatDelegateImpl.this.m43713h(i);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            if (AppCompatDelegateImpl.this.mo43710j()) {
                return m43678a(callback);
            }
            return super.onWindowStartingActionMode(callback);
        }

        /* renamed from: a */
        final android.view.ActionMode m43678a(ActionMode.Callback callback) {
            SupportActionModeWrapper.C0142a aVar = new SupportActionModeWrapper.C0142a(AppCompatDelegateImpl.this.f256o, callback);
            androidx.appcompat.view.ActionMode a = AppCompatDelegateImpl.this.mo43749a(aVar);
            if (a != null) {
                return aVar.m43303b(a);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        @RequiresApi(23)
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (!AppCompatDelegateImpl.this.mo43710j() || i != 0) {
                return super.onWindowStartingActionMode(callback, i);
            }
            return m43678a(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        @RequiresApi(24)
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            PanelFeatureState a = AppCompatDelegateImpl.this.m43768a(0, true);
            if (a == null || a.f285j == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, a.f285j, i);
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
        private BroadcastReceiver f308a;

        /* renamed from: a */
        abstract int mo43674a();

        /* renamed from: b */
        abstract void mo43673b();

        @Nullable
        /* renamed from: c */
        abstract IntentFilter mo43672c();

        AbstractC0097f() {
        }

        /* renamed from: d */
        void m43677d() {
            m43676e();
            IntentFilter c = mo43672c();
            if (c != null && c.countActions() != 0) {
                if (this.f308a == null) {
                    this.f308a = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.f.1
                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context, Intent intent) {
                            AbstractC0097f.this.mo43673b();
                        }
                    };
                }
                AppCompatDelegateImpl.this.f256o.registerReceiver(this.f308a, c);
            }
        }

        /* renamed from: e */
        void m43676e() {
            if (this.f308a != null) {
                try {
                    AppCompatDelegateImpl.this.f256o.unregisterReceiver(this.f308a);
                } catch (IllegalArgumentException unused) {
                }
                this.f308a = null;
            }
        }

        /* renamed from: f */
        boolean m43675f() {
            return this.f308a != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$g */
    /* loaded from: classes.dex */
    public class C0099g extends AbstractC0097f {

        /* renamed from: c */
        private final TwilightManager f312c;

        C0099g(TwilightManager lVar) {
            super();
            this.f312c = lVar;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: a */
        public int mo43674a() {
            return this.f312c.m43564a() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: b */
        public void mo43673b() {
            AppCompatDelegateImpl.this.mo43708k();
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: c */
        IntentFilter mo43672c() {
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
        private final PowerManager f307c;

        C0096e(Context context) {
            super();
            this.f307c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: a */
        public int mo43674a() {
            return (Build.VERSION.SDK_INT < 21 || !this.f307c.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: b */
        public void mo43673b() {
            AppCompatDelegateImpl.this.mo43708k();
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0097f
        /* renamed from: c */
        IntentFilter mo43672c() {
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
    public final ActionBarDrawerToggle.AbstractC0107a mo43714h() {
        return new C0091a();
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$a */
    /* loaded from: classes.dex */
    private class C0091a implements ActionBarDrawerToggle.AbstractC0107a {
        C0091a() {
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: a */
        public Drawable mo43648a() {
            TintTypedArray a = TintTypedArray.m42709a(mo43645b(), (AttributeSet) null, new int[]{C0060R.attr.homeAsUpIndicator});
            Drawable a2 = a.m42718a(0);
            a.m42694f();
            return a2;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: b */
        public Context mo43645b() {
            return AppCompatDelegateImpl.this.m43701q();
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: c */
        public boolean mo43644c() {
            ActionBar a = AppCompatDelegateImpl.this.mo43772a();
            return (a == null || (a.mo43501g() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: a */
        public void mo43646a(Drawable drawable, int i) {
            ActionBar a = AppCompatDelegateImpl.this.mo43772a();
            if (a != null) {
                a.mo43503f(drawable);
                a.mo43486l(i);
            }
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.AbstractC0107a
        /* renamed from: a */
        public void mo43647a(int i) {
            ActionBar a = AppCompatDelegateImpl.this.mo43772a();
            if (a != null) {
                a.mo43486l(i);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    private static Configuration m43763a(@NonNull Configuration configuration, @Nullable Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 == null || configuration.diff(configuration2) == 0) {
            return configuration3;
        }
        if (configuration.fontScale != configuration2.fontScale) {
            configuration3.fontScale = configuration2.fontScale;
        }
        if (configuration.mcc != configuration2.mcc) {
            configuration3.mcc = configuration2.mcc;
        }
        if (configuration.mnc != configuration2.mnc) {
            configuration3.mnc = configuration2.mnc;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            C0101i.m43670a(configuration, configuration2, configuration3);
        } else if (!ObjectsCompat.m39346a(configuration.locale, configuration2.locale)) {
            configuration3.locale = configuration2.locale;
        }
        if (configuration.touchscreen != configuration2.touchscreen) {
            configuration3.touchscreen = configuration2.touchscreen;
        }
        if (configuration.keyboard != configuration2.keyboard) {
            configuration3.keyboard = configuration2.keyboard;
        }
        if (configuration.keyboardHidden != configuration2.keyboardHidden) {
            configuration3.keyboardHidden = configuration2.keyboardHidden;
        }
        if (configuration.navigation != configuration2.navigation) {
            configuration3.navigation = configuration2.navigation;
        }
        if (configuration.navigationHidden != configuration2.navigationHidden) {
            configuration3.navigationHidden = configuration2.navigationHidden;
        }
        if (configuration.orientation != configuration2.orientation) {
            configuration3.orientation = configuration2.orientation;
        }
        if ((configuration.screenLayout & 15) != (configuration2.screenLayout & 15)) {
            configuration3.screenLayout |= configuration2.screenLayout & 15;
        }
        if ((configuration.screenLayout & PsExtractor.f17126f) != (configuration2.screenLayout & PsExtractor.f17126f)) {
            configuration3.screenLayout |= configuration2.screenLayout & PsExtractor.f17126f;
        }
        if ((configuration.screenLayout & 48) != (configuration2.screenLayout & 48)) {
            configuration3.screenLayout |= configuration2.screenLayout & 48;
        }
        if ((configuration.screenLayout & 768) != (configuration2.screenLayout & 768)) {
            configuration3.screenLayout |= configuration2.screenLayout & 768;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            C0102j.m43669a(configuration, configuration2, configuration3);
        }
        if ((configuration.uiMode & 15) != (configuration2.uiMode & 15)) {
            configuration3.uiMode |= configuration2.uiMode & 15;
        }
        if ((configuration.uiMode & 48) != (configuration2.uiMode & 48)) {
            configuration3.uiMode |= configuration2.uiMode & 48;
        }
        if (configuration.screenWidthDp != configuration2.screenWidthDp) {
            configuration3.screenWidthDp = configuration2.screenWidthDp;
        }
        if (configuration.screenHeightDp != configuration2.screenHeightDp) {
            configuration3.screenHeightDp = configuration2.screenHeightDp;
        }
        if (configuration.smallestScreenWidthDp != configuration2.smallestScreenWidthDp) {
            configuration3.smallestScreenWidthDp = configuration2.smallestScreenWidthDp;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            C0100h.m43671a(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(17)
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$h */
    /* loaded from: classes.dex */
    public static class C0100h {
        private C0100h() {
        }

        /* renamed from: a */
        static void m43671a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            if (configuration.densityDpi != configuration2.densityDpi) {
                configuration3.densityDpi = configuration2.densityDpi;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(24)
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$i */
    /* loaded from: classes.dex */
    public static class C0101i {
        private C0101i() {
        }

        /* renamed from: a */
        static void m43670a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(26)
    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$j */
    /* loaded from: classes.dex */
    public static class C0102j {
        private C0102j() {
        }

        /* renamed from: a */
        static void m43669a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }
}

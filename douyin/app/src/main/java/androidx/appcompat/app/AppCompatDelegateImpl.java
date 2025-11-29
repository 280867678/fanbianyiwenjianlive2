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
import androidx.appcompat.R;
import androidx.appcompat.app.a;
import androidx.appcompat.c.b;
import androidx.appcompat.c.f;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.l0;
import androidx.appcompat.widget.r;
import androidx.core.content.res.f;
import androidx.core.view.ViewCompat;
import androidx.core.view.i0;
import androidx.core.view.j;
import androidx.core.view.j0;
import androidx.core.view.k0;
import androidx.core.view.n0;
import androidx.core.view.y;
import androidx.lifecycle.Lifecycle;
import java.lang.Thread;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements f.a, LayoutInflater.Factory2 {
    private static final b.b.i<String, Integer> A1 = new b.b.i<>();
    private static final boolean B1;
    private static final int[] C1;
    private static final boolean D1;
    private static final boolean E1;
    private static boolean F1 = false;
    static final String G1 = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";
    final Object D0;
    final Context E0;
    Window F0;
    private k G0;
    final androidx.appcompat.app.d H0;
    ActionBar I0;
    MenuInflater J0;
    private CharSequence K0;
    private androidx.appcompat.widget.n L0;
    private i M0;
    private t N0;
    androidx.appcompat.c.b O0;
    ActionBarContextView P0;
    PopupWindow Q0;
    Runnable R0;
    i0 S0;
    private boolean T0;
    private boolean U0;
    ViewGroup V0;
    private TextView W0;
    private View X0;
    private boolean Y0;
    private boolean Z0;
    boolean a1;
    boolean b1;
    boolean c1;
    boolean d1;
    boolean e1;
    private boolean f1;
    private PanelFeatureState[] g1;
    private PanelFeatureState h1;
    private boolean i1;
    private boolean j1;
    private boolean k1;
    private boolean l1;
    boolean m1;
    private int n1;
    private int o1;
    private boolean p1;
    private boolean q1;
    private m r1;
    private m s1;
    boolean t1;
    int u1;
    private final Runnable v1;
    private boolean w1;
    private Rect x1;
    private Rect y1;
    private androidx.appcompat.app.g z1;

    /* loaded from: classes.dex */
    class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f64a;

        a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f64a = uncaughtExceptionHandler;
        }

        private boolean a(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
            if (a(th)) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + AppCompatDelegateImpl.G1);
                notFoundException.initCause(th.getCause());
                notFoundException.setStackTrace(th.getStackTrace());
                this.f64a.uncaughtException(thread, notFoundException);
                return;
            }
            this.f64a.uncaughtException(thread, th);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.u1 & 1) != 0) {
                appCompatDelegateImpl.i(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.u1 & 4096) != 0) {
                appCompatDelegateImpl2.i(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.t1 = false;
            appCompatDelegateImpl3.u1 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements y {
        c() {
        }

        @Override // androidx.core.view.y
        public n0 onApplyWindowInsets(View view, n0 n0Var) {
            int o = n0Var.o();
            int a2 = AppCompatDelegateImpl.this.a(n0Var, (Rect) null);
            if (o != a2) {
                n0Var = n0Var.b(n0Var.m(), a2, n0Var.n(), n0Var.l());
            }
            return ViewCompat.b(view, n0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements r.a {
        d() {
        }

        @Override // androidx.appcompat.widget.r.a
        public void a(Rect rect) {
            rect.top = AppCompatDelegateImpl.this.a((n0) null, rect);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements ContentFrameLayout.a {
        e() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* loaded from: classes.dex */
        class a extends k0 {
            a() {
            }

            @Override // androidx.core.view.k0, androidx.core.view.j0
            public void b(View view) {
                AppCompatDelegateImpl.this.P0.setAlpha(1.0f);
                AppCompatDelegateImpl.this.S0.a((j0) null);
                AppCompatDelegateImpl.this.S0 = null;
            }

            @Override // androidx.core.view.k0, androidx.core.view.j0
            public void c(View view) {
                AppCompatDelegateImpl.this.P0.setVisibility(0);
            }
        }

        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.Q0.showAtLocation(appCompatDelegateImpl.P0, 55, 0, 0);
            AppCompatDelegateImpl.this.p();
            if (AppCompatDelegateImpl.this.x()) {
                AppCompatDelegateImpl.this.P0.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.S0 = ViewCompat.a(appCompatDelegateImpl2.P0).a(1.0f);
                AppCompatDelegateImpl.this.S0.a(new a());
                return;
            }
            AppCompatDelegateImpl.this.P0.setAlpha(1.0f);
            AppCompatDelegateImpl.this.P0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g extends k0 {
        g() {
        }

        @Override // androidx.core.view.k0, androidx.core.view.j0
        public void b(View view) {
            AppCompatDelegateImpl.this.P0.setAlpha(1.0f);
            AppCompatDelegateImpl.this.S0.a((j0) null);
            AppCompatDelegateImpl.this.S0 = null;
        }

        @Override // androidx.core.view.k0, androidx.core.view.j0
        public void c(View view) {
            AppCompatDelegateImpl.this.P0.setVisibility(0);
            AppCompatDelegateImpl.this.P0.sendAccessibilityEvent(32);
            if (AppCompatDelegateImpl.this.P0.getParent() instanceof View) {
                ViewCompat.y0((View) AppCompatDelegateImpl.this.P0.getParent());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements b.a {

        /* renamed from: a  reason: collision with root package name */
        private b.a f71a;

        /* loaded from: classes.dex */
        class a extends k0 {
            a() {
            }

            @Override // androidx.core.view.k0, androidx.core.view.j0
            public void b(View view) {
                AppCompatDelegateImpl.this.P0.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.Q0;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.P0.getParent() instanceof View) {
                    ViewCompat.y0((View) AppCompatDelegateImpl.this.P0.getParent());
                }
                AppCompatDelegateImpl.this.P0.removeAllViews();
                AppCompatDelegateImpl.this.S0.a((j0) null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.S0 = null;
                ViewCompat.y0(appCompatDelegateImpl2.V0);
            }
        }

        public j(b.a aVar) {
            this.f71a = aVar;
        }

        @Override // androidx.appcompat.c.b.a
        public boolean a(androidx.appcompat.c.b bVar, Menu menu) {
            return this.f71a.a(bVar, menu);
        }

        @Override // androidx.appcompat.c.b.a
        public boolean b(androidx.appcompat.c.b bVar, Menu menu) {
            ViewCompat.y0(AppCompatDelegateImpl.this.V0);
            return this.f71a.b(bVar, menu);
        }

        @Override // androidx.appcompat.c.b.a
        public boolean a(androidx.appcompat.c.b bVar, MenuItem menuItem) {
            return this.f71a.a(bVar, menuItem);
        }

        @Override // androidx.appcompat.c.b.a
        public void a(androidx.appcompat.c.b bVar) {
            this.f71a.a(bVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.Q0 != null) {
                appCompatDelegateImpl.F0.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.R0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.P0 != null) {
                appCompatDelegateImpl2.p();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.S0 = ViewCompat.a(appCompatDelegateImpl3.P0).a(0.0f);
                AppCompatDelegateImpl.this.S0.a(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            androidx.appcompat.app.d dVar = appCompatDelegateImpl4.H0;
            if (dVar != null) {
                dVar.onSupportActionModeFinished(appCompatDelegateImpl4.O0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.O0 = null;
            ViewCompat.y0(appCompatDelegateImpl5.V0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class l extends m {

        /* renamed from: c  reason: collision with root package name */
        private final PowerManager f74c;

        l(@NonNull Context context) {
            super();
            this.f74c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.m
        IntentFilter b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.m
        public int c() {
            return (Build.VERSION.SDK_INT < 21 || !this.f74c.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.m
        public void e() {
            AppCompatDelegateImpl.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    /* loaded from: classes.dex */
    public abstract class m {

        /* renamed from: a  reason: collision with root package name */
        private BroadcastReceiver f76a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                m.this.e();
            }
        }

        m() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f76a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.E0.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f76a = null;
            }
        }

        @Nullable
        abstract IntentFilter b();

        abstract int c();

        boolean d() {
            return this.f76a != null;
        }

        abstract void e();

        void f() {
            a();
            IntentFilter b2 = b();
            if (b2 != null && b2.countActions() != 0) {
                if (this.f76a == null) {
                    this.f76a = new a();
                }
                AppCompatDelegateImpl.this.E0.registerReceiver(this.f76a, b2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class n extends m {

        /* renamed from: c  reason: collision with root package name */
        private final androidx.appcompat.app.l f79c;

        n(@NonNull androidx.appcompat.app.l lVar) {
            super();
            this.f79c = lVar;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.m
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.m
        public int c() {
            return this.f79c.a() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.m
        public void e() {
            AppCompatDelegateImpl.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(17)
    /* loaded from: classes.dex */
    public static class o {
        private o() {
        }

        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i = configuration.densityDpi;
            int i2 = configuration2.densityDpi;
            if (i != i2) {
                configuration3.densityDpi = i2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(24)
    /* loaded from: classes.dex */
    public static class p {
        private p() {
        }

        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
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
    /* loaded from: classes.dex */
    public static class q {
        private q() {
        }

        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i = configuration.colorMode & 3;
            int i2 = configuration2.colorMode;
            if (i != (i2 & 3)) {
                configuration3.colorMode |= i2 & 3;
            }
            int i3 = configuration.colorMode & 12;
            int i4 = configuration2.colorMode;
            if (i3 != (i4 & 12)) {
                configuration3.colorMode |= i4 & 12;
            }
        }
    }

    @RequiresApi(17)
    /* loaded from: classes.dex */
    private static class r {
        private r() {
        }

        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class s extends ContentFrameLayout {
        public s(Context context) {
            super(context);
        }

        private boolean a(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.h(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(androidx.appcompat.a.a.a.c(getContext(), i));
        }
    }

    static {
        boolean z = false;
        B1 = Build.VERSION.SDK_INT < 21;
        C1 = new int[]{16842836};
        D1 = !"robolectric".equals(Build.FINGERPRINT);
        if (Build.VERSION.SDK_INT >= 17) {
            z = true;
        }
        E1 = z;
        if (B1 && !F1) {
            Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
            F1 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private void A() {
        m mVar = this.r1;
        if (mVar != null) {
            mVar.a();
        }
        m mVar2 = this.s1;
        if (mVar2 != null) {
            mVar2.a();
        }
    }

    private ViewGroup B() {
        ViewGroup viewGroup;
        Context context;
        TypedArray obtainStyledAttributes = this.E0.obtainStyledAttributes(R.styleable.AppCompatTheme);
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowActionBar)) {
            if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowNoTitle, false)) {
                c(1);
            } else if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionBar, false)) {
                c(108);
            }
            if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
                c(109);
            }
            if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
                c(10);
            }
            this.d1 = obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_android_windowIsFloating, false);
            obtainStyledAttributes.recycle();
            D();
            this.F0.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.E0);
            if (this.e1) {
                viewGroup = this.c1 ? (ViewGroup) from.inflate(R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(R.layout.abc_screen_simple, (ViewGroup) null);
            } else if (this.d1) {
                viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                this.b1 = false;
                this.a1 = false;
            } else if (this.a1) {
                TypedValue typedValue = new TypedValue();
                this.E0.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                int i2 = typedValue.resourceId;
                if (i2 != 0) {
                    context = new androidx.appcompat.c.d(this.E0, i2);
                } else {
                    context = this.E0;
                }
                viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
                this.L0 = (androidx.appcompat.widget.n) viewGroup.findViewById(R.id.decor_content_parent);
                this.L0.setWindowCallback(u());
                if (this.b1) {
                    this.L0.a(109);
                }
                if (this.Y0) {
                    this.L0.a(2);
                }
                if (this.Z0) {
                    this.L0.a(5);
                }
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                if (Build.VERSION.SDK_INT >= 21) {
                    ViewCompat.a(viewGroup, new c());
                } else if (viewGroup instanceof androidx.appcompat.widget.r) {
                    ((androidx.appcompat.widget.r) viewGroup).setOnFitSystemWindowsListener(new d());
                }
                if (this.L0 == null) {
                    this.W0 = (TextView) viewGroup.findViewById(R.id.title);
                }
                l0.b(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) this.F0.findViewById(16908290);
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
                this.F0.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new e());
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.a1 + ", windowActionBarOverlay: " + this.b1 + ", android:windowIsFloating: " + this.d1 + ", windowActionModeOverlay: " + this.c1 + ", windowNoTitle: " + this.e1 + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    private void C() {
        if (!this.U0) {
            this.V0 = B();
            CharSequence t2 = t();
            if (!TextUtils.isEmpty(t2)) {
                androidx.appcompat.widget.n nVar = this.L0;
                if (nVar != null) {
                    nVar.setWindowTitle(t2);
                } else if (w() != null) {
                    w().d(t2);
                } else {
                    TextView textView = this.W0;
                    if (textView != null) {
                        textView.setText(t2);
                    }
                }
            }
            y();
            a(this.V0);
            this.U0 = true;
            PanelFeatureState a2 = a(0, false);
            if (this.m1) {
                return;
            }
            if (a2 == null || a2.j == null) {
                l(108);
            }
        }
    }

    private void D() {
        if (this.F0 == null) {
            Object obj = this.D0;
            if (obj instanceof Activity) {
                a(((Activity) obj).getWindow());
            }
        }
        if (this.F0 == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private void E() {
        C();
        if (this.a1 && this.I0 == null) {
            Object obj = this.D0;
            if (obj instanceof Activity) {
                this.I0 = new androidx.appcompat.app.m((Activity) obj, this.b1);
            } else if (obj instanceof Dialog) {
                this.I0 = new androidx.appcompat.app.m((Dialog) obj);
            }
            ActionBar actionBar = this.I0;
            if (actionBar != null) {
                actionBar.c(this.w1);
            }
        }
    }

    private boolean F() {
        int i2;
        if (!this.q1 && (this.D0 instanceof Activity)) {
            PackageManager packageManager = this.E0.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    i2 = 269221888;
                } else {
                    i2 = Build.VERSION.SDK_INT >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.E0, this.D0.getClass()), i2);
                this.p1 = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e2) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                this.p1 = false;
            }
        }
        this.q1 = true;
        return this.p1;
    }

    private void G() {
        if (this.U0) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Nullable
    private AppCompatActivity H() {
        for (Context context = this.E0; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private int m(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        } else if (i2 != 9) {
            return i2;
        } else {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            return 109;
        }
    }

    private void y() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.V0.findViewById(16908290);
        View decorView = this.F0.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.E0.obtainStyledAttributes(R.styleable.AppCompatTheme);
        obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
            obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
            obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
            obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
            obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private int z() {
        int i2 = this.n1;
        return i2 != -100 ? i2 : AppCompatDelegate.n();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void a(Bundle bundle) {
        this.j1 = true;
        c(false);
        D();
        Object obj = this.D0;
        if (obj instanceof Activity) {
            String str = null;
            try {
                str = androidx.core.app.k.b((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                ActionBar w = w();
                if (w == null) {
                    this.w1 = true;
                } else {
                    w.c(true);
                }
            }
            AppCompatDelegate.a(this);
        }
        this.k1 = true;
    }

    void a(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @NonNull
    @CallSuper
    public Context b(@NonNull Context context) {
        this.j1 = true;
        int a2 = a(context, z());
        Configuration configuration = null;
        if (E1 && (context instanceof ContextThemeWrapper)) {
            try {
                r.a((ContextThemeWrapper) context, a(context, a2, (Configuration) null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.c.d) {
            try {
                ((androidx.appcompat.c.d) context).a(a(context, a2, (Configuration) null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!D1) {
            return super.b(context);
        }
        try {
            Configuration configuration2 = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
            Configuration configuration3 = context.getResources().getConfiguration();
            if (!configuration2.equals(configuration3)) {
                configuration = a(configuration2, configuration3);
            }
            Configuration a3 = a(context, a2, configuration);
            androidx.appcompat.c.d dVar = new androidx.appcompat.c.d(context, R.style.Theme_AppCompat_Empty);
            dVar.a(a3);
            boolean z = false;
            try {
                if (context.getTheme() != null) {
                    z = true;
                }
            } catch (NullPointerException unused3) {
            }
            if (z) {
                f.b.a(dVar.getTheme());
            }
            return super.b(dVar);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("Application failed to obtain resources from itself", e2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void c(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean c(int i2) {
        int m2 = m(i2);
        if (this.e1 && m2 == 108) {
            return false;
        }
        if (this.a1 && m2 == 1) {
            this.a1 = false;
        }
        if (m2 == 1) {
            G();
            this.e1 = true;
            return true;
        } else if (m2 == 2) {
            G();
            this.Y0 = true;
            return true;
        } else if (m2 == 5) {
            G();
            this.Z0 = true;
            return true;
        } else if (m2 == 10) {
            G();
            this.c1 = true;
            return true;
        } else if (m2 == 108) {
            G();
            this.a1 = true;
            return true;
        } else if (m2 != 109) {
            return this.F0.requestFeature(m2);
        } else {
            G();
            this.b1 = true;
            return true;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public MenuInflater d() {
        if (this.J0 == null) {
            E();
            ActionBar actionBar = this.I0;
            this.J0 = new androidx.appcompat.c.g(actionBar != null ? actionBar.r() : this.E0);
        }
        return this.J0;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionBar e() {
        E();
        return this.I0;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void f(@StyleRes int i2) {
        this.o1 = i2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void g() {
        ActionBar e2 = e();
        if (e2 == null || !e2.u()) {
            l(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean h() {
        return this.T0;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.D0
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0009
            androidx.appcompat.app.AppCompatDelegate.b(r3)
        L_0x0009:
            boolean r0 = r3.t1
            if (r0 == 0) goto L_0x0018
            android.view.Window r0 = r3.F0
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.v1
            r0.removeCallbacks(r1)
        L_0x0018:
            r0 = 0
            r3.l1 = r0
            r0 = 1
            r3.m1 = r0
            int r0 = r3.n1
            r1 = -100
            if (r0 == r1) goto L_0x0048
            java.lang.Object r0 = r3.D0
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x0048
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L_0x0048
            b.b.i<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.A1
            java.lang.Object r1 = r3.D0
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.n1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L_0x0057
        L_0x0048:
            b.b.i<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.A1
            java.lang.Object r1 = r3.D0
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L_0x0057:
            androidx.appcompat.app.ActionBar r0 = r3.I0
            if (r0 == 0) goto L_0x005e
            r0.z()
        L_0x005e:
            r3.A()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.i():void");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void j() {
        ActionBar e2 = e();
        if (e2 != null) {
            e2.k(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void k() {
        this.l1 = true;
        a();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void l() {
        this.l1 = false;
        ActionBar e2 = e();
        if (e2 != null) {
            e2.k(false);
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return a(view, str, context, attributeSet);
    }

    void p() {
        i0 i0Var = this.S0;
        if (i0Var != null) {
            i0Var.a();
        }
    }

    final Context q() {
        ActionBar e2 = e();
        Context r2 = e2 != null ? e2.r() : null;
        return r2 == null ? this.E0 : r2;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    final m r() {
        return d(this.E0);
    }

    ViewGroup s() {
        return this.V0;
    }

    final CharSequence t() {
        Object obj = this.D0;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.K0;
    }

    final Window.Callback u() {
        return this.F0.getCallback();
    }

    boolean v() {
        androidx.appcompat.c.b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
            return true;
        }
        ActionBar e2 = e();
        return e2 != null && e2.f();
    }

    final ActionBar w() {
        return this.I0;
    }

    final boolean x() {
        ViewGroup viewGroup;
        return this.U0 && (viewGroup = this.V0) != null && ViewCompat.q0(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class i implements m.a {
        i() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(@NonNull androidx.appcompat.view.menu.f fVar) {
            Window.Callback u = AppCompatDelegateImpl.this.u();
            if (u == null) {
                return true;
            }
            u.onMenuOpened(108, fVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(@NonNull androidx.appcompat.view.menu.f fVar, boolean z) {
            AppCompatDelegateImpl.this.b(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void f() {
        LayoutInflater from = LayoutInflater.from(this.E0);
        if (from.getFactory() == null) {
            androidx.core.view.k.b(from, this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    void h(int i2) {
        a(a(i2, true), true);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Context context, Window window, androidx.appcompat.app.d dVar) {
        this(context, window, dVar, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean e(int r4, android.view.KeyEvent r5) {
        /*
            r3 = this;
            androidx.appcompat.c.b r0 = r3.O0
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r3.a(r4, r0)
            if (r4 != 0) goto L_0x0043
            androidx.appcompat.widget.n r4 = r3.L0
            if (r4 == 0) goto L_0x0043
            boolean r4 = r4.e()
            if (r4 == 0) goto L_0x0043
            android.content.Context r4 = r3.E0
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r4)
            boolean r4 = r4.hasPermanentMenuKey()
            if (r4 != 0) goto L_0x0043
            androidx.appcompat.widget.n r4 = r3.L0
            boolean r4 = r4.a()
            if (r4 != 0) goto L_0x003c
            boolean r4 = r3.m1
            if (r4 != 0) goto L_0x0063
            boolean r4 = r3.b(r2, r5)
            if (r4 == 0) goto L_0x0063
            androidx.appcompat.widget.n r4 = r3.L0
            boolean r4 = r4.i()
            goto L_0x006a
        L_0x003c:
            androidx.appcompat.widget.n r4 = r3.L0
            boolean r4 = r4.h()
            goto L_0x006a
        L_0x0043:
            boolean r4 = r2.o
            if (r4 != 0) goto L_0x0065
            boolean r4 = r2.n
            if (r4 == 0) goto L_0x004c
            goto L_0x0065
        L_0x004c:
            boolean r4 = r2.m
            if (r4 == 0) goto L_0x0063
            boolean r4 = r2.r
            if (r4 == 0) goto L_0x005b
            r2.m = r1
            boolean r4 = r3.b(r2, r5)
            goto L_0x005c
        L_0x005b:
            r4 = 1
        L_0x005c:
            if (r4 == 0) goto L_0x0063
            r3.a(r2, r5)
            r4 = 1
            goto L_0x006a
        L_0x0063:
            r4 = 0
            goto L_0x006a
        L_0x0065:
            boolean r4 = r2.o
            r3.a(r2, r0)
        L_0x006a:
            if (r4 == 0) goto L_0x0087
            android.content.Context r5 = r3.E0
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.e(int, android.view.KeyEvent):boolean");
    }

    void j(int i2) {
        ActionBar e2;
        if (i2 == 108 && (e2 = e()) != null) {
            e2.b(true);
        }
    }

    void k(int i2) {
        if (i2 == 108) {
            ActionBar e2 = e();
            if (e2 != null) {
                e2.b(false);
            }
        } else if (i2 == 0) {
            PanelFeatureState a2 = a(i2, true);
            if (a2.o) {
                a(a2, false);
            }
        }
    }

    void m() {
        androidx.appcompat.view.menu.f fVar;
        androidx.appcompat.widget.n nVar = this.L0;
        if (nVar != null) {
            nVar.j();
        }
        if (this.Q0 != null) {
            this.F0.getDecorView().removeCallbacks(this.R0);
            if (this.Q0.isShowing()) {
                try {
                    this.Q0.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.Q0 = null;
        }
        p();
        PanelFeatureState a2 = a(0, false);
        if (a2 != null && (fVar = a2.j) != null) {
            fVar.close();
        }
    }

    /* loaded from: classes.dex */
    private class h implements a.b {
        h() {
        }

        @Override // androidx.appcompat.app.a.b
        public Drawable a() {
            f0 a2 = f0.a(c(), (AttributeSet) null, new int[]{R.attr.homeAsUpIndicator});
            Drawable b2 = a2.b(0);
            a2.g();
            return b2;
        }

        @Override // androidx.appcompat.app.a.b
        public boolean b() {
            ActionBar e = AppCompatDelegateImpl.this.e();
            return (e == null || (e.h() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.a.b
        public Context c() {
            return AppCompatDelegateImpl.this.q();
        }

        @Override // androidx.appcompat.app.a.b
        public void a(Drawable drawable, int i) {
            ActionBar e = AppCompatDelegateImpl.this.e();
            if (e != null) {
                e.b(drawable);
                e.g(i);
            }
        }

        @Override // androidx.appcompat.app.a.b
        public void a(int i) {
            ActionBar e = AppCompatDelegateImpl.this.e();
            if (e != null) {
                e.g(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class k extends androidx.appcompat.c.i {
        k(Window.Callback callback) {
            super(callback);
        }

        final ActionMode a(ActionMode.Callback callback) {
            f.a aVar = new f.a(AppCompatDelegateImpl.this.E0, callback);
            androidx.appcompat.c.b a2 = AppCompatDelegateImpl.this.a(aVar);
            if (a2 != null) {
                return aVar.b(a2);
            }
            return null;
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.b(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof androidx.appcompat.view.menu.f)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.j(i);
            return true;
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            AppCompatDelegateImpl.this.k(i);
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            androidx.appcompat.view.menu.f fVar = menu instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menu : null;
            if (i == 0 && fVar == null) {
                return false;
            }
            if (fVar != null) {
                fVar.d(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (fVar != null) {
                fVar.d(false);
            }
            return onPreparePanel;
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        @RequiresApi(24)
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            androidx.appcompat.view.menu.f fVar;
            PanelFeatureState a2 = AppCompatDelegateImpl.this.a(0, true);
            if (a2 == null || (fVar = a2.j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, fVar, i);
            }
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            if (AppCompatDelegateImpl.this.h()) {
                return a(callback);
            }
            return super.onWindowStartingActionMode(callback);
        }

        @Override // androidx.appcompat.c.i, android.view.Window.Callback
        @RequiresApi(23)
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (!AppCompatDelegateImpl.this.h() || i != 0) {
                return super.onWindowStartingActionMode(callback, i);
            }
            return a(callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Context context, Activity activity, androidx.appcompat.app.d dVar) {
        this(context, null, dVar, activity);
    }

    private void l(int i2) {
        this.u1 = (1 << i2) | this.u1;
        if (!this.t1) {
            ViewCompat.a(this.F0.getDecorView(), this.v1);
            this.t1 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class t implements m.a {
        t() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(@NonNull androidx.appcompat.view.menu.f fVar, boolean z) {
            androidx.appcompat.view.menu.f n = fVar.n();
            boolean z2 = n != fVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                fVar = n;
            }
            PanelFeatureState a2 = appCompatDelegateImpl.a((Menu) fVar);
            if (a2 == null) {
                return;
            }
            if (z2) {
                AppCompatDelegateImpl.this.a(a2.f60a, a2, n);
                AppCompatDelegateImpl.this.a(a2, true);
                return;
            }
            AppCompatDelegateImpl.this.a(a2, z);
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(@NonNull androidx.appcompat.view.menu.f fVar) {
            Window.Callback u;
            if (fVar != fVar.n()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.a1 || (u = appCompatDelegateImpl.u()) == null || AppCompatDelegateImpl.this.m1) {
                return true;
            }
            u.onMenuOpened(108, fVar);
            return true;
        }
    }

    private AppCompatDelegateImpl(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        Integer num;
        AppCompatActivity H;
        this.S0 = null;
        this.T0 = true;
        this.n1 = -100;
        this.v1 = new b();
        this.E0 = context;
        this.H0 = dVar;
        this.D0 = obj;
        if (this.n1 == -100 && (this.D0 instanceof Dialog) && (H = H()) != null) {
            this.n1 = H.getDelegate().c();
        }
        if (this.n1 == -100 && (num = A1.get(this.D0.getClass().getName())) != null) {
            this.n1 = num.intValue();
            A1.remove(this.D0.getClass().getName());
        }
        if (window != null) {
            a(window);
        }
        androidx.appcompat.widget.f.c();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void d(int i2) {
        C();
        ViewGroup viewGroup = (ViewGroup) this.V0.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.E0).inflate(i2, viewGroup);
        this.G0.a().onContentChanged();
    }

    private void d(boolean z) {
        androidx.appcompat.widget.n nVar = this.L0;
        if (nVar == null || !nVar.e() || (ViewConfiguration.get(this.E0).hasPermanentMenuKey() && !this.L0.g())) {
            PanelFeatureState a2 = a(0, true);
            a2.q = true;
            a(a2, false);
            a(a2, (KeyEvent) null);
            return;
        }
        Window.Callback u = u();
        if (this.L0.a() && z) {
            this.L0.h();
            if (!this.m1) {
                u.onPanelClosed(108, a(0, true).j);
            }
        } else if (u != null && !this.m1) {
            if (this.t1 && (this.u1 & 1) != 0) {
                this.F0.getDecorView().removeCallbacks(this.v1);
                this.v1.run();
            }
            PanelFeatureState a3 = a(0, true);
            androidx.appcompat.view.menu.f fVar = a3.j;
            if (fVar != null && !a3.r && u.onPreparePanel(0, a3.i, fVar)) {
                u.onMenuOpened(108, a3.j);
                this.L0.i();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void a(Toolbar toolbar) {
        if (this.D0 instanceof Activity) {
            ActionBar e2 = e();
            if (!(e2 instanceof androidx.appcompat.app.m)) {
                this.J0 = null;
                if (e2 != null) {
                    e2.z();
                }
                if (toolbar != null) {
                    androidx.appcompat.app.j jVar = new androidx.appcompat.app.j(toolbar, t(), this.G0);
                    this.I0 = jVar;
                    this.F0.setCallback(jVar.E());
                } else {
                    this.I0 = null;
                    this.F0.setCallback(this.G0);
                }
                g();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    void i(int i2) {
        PanelFeatureState a2;
        PanelFeatureState a3 = a(i2, true);
        if (a3.j != null) {
            Bundle bundle = new Bundle();
            a3.j.c(bundle);
            if (bundle.size() > 0) {
                a3.u = bundle;
            }
            a3.j.t();
            a3.j.clear();
        }
        a3.r = true;
        a3.q = true;
        if ((i2 == 108 || i2 == 0) && this.L0 != null && (a2 = a(0, false)) != null) {
            a2.m = false;
            b(a2, (KeyEvent) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class PanelFeatureState {

        /* renamed from: a  reason: collision with root package name */
        int f60a;

        /* renamed from: b  reason: collision with root package name */
        int f61b;

        /* renamed from: c  reason: collision with root package name */
        int f62c;

        /* renamed from: d  reason: collision with root package name */
        int f63d;
        int e;
        int f;
        ViewGroup g;
        View h;
        View i;
        androidx.appcompat.view.menu.f j;
        androidx.appcompat.view.menu.d k;
        Context l;
        boolean m;
        boolean n;
        boolean o;
        public boolean p;
        boolean q = false;
        boolean r;
        boolean s;
        Bundle t;
        Bundle u;

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();
            int o0;
            boolean p0;
            Bundle q0;

            /* loaded from: classes.dex */
            class a implements Parcelable.ClassLoaderCreator<SavedState> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.ClassLoaderCreator
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.a(parcel, null);
                }
            }

            SavedState() {
            }

            static SavedState a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.o0 = parcel.readInt();
                boolean z = true;
                if (parcel.readInt() != 1) {
                    z = false;
                }
                savedState.p0 = z;
                if (savedState.p0) {
                    savedState.q0 = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.o0);
                parcel.writeInt(this.p0 ? 1 : 0);
                if (this.p0) {
                    parcel.writeBundle(this.q0);
                }
            }
        }

        PanelFeatureState(int i) {
            this.f60a = i;
        }

        void a(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                newTheme.applyStyle(i, true);
            }
            newTheme.resolveAttribute(R.attr.panelMenuListTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                newTheme.applyStyle(i2, true);
            } else {
                newTheme.applyStyle(R.style.Theme_AppCompat_CompactMenu, true);
            }
            androidx.appcompat.c.d dVar = new androidx.appcompat.c.d(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(R.styleable.AppCompatTheme);
            this.f61b = obtainStyledAttributes.getResourceId(R.styleable.AppCompatTheme_panelBackground, 0);
            this.f = obtainStyledAttributes.getResourceId(R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            obtainStyledAttributes.recycle();
        }

        public void b() {
            androidx.appcompat.view.menu.f fVar = this.j;
            if (fVar != null) {
                fVar.b(this.k);
            }
            this.k = null;
        }

        public boolean c() {
            if (this.h == null) {
                return false;
            }
            return this.i != null || this.k.b().getCount() > 0;
        }

        Parcelable d() {
            SavedState savedState = new SavedState();
            savedState.o0 = this.f60a;
            savedState.p0 = this.o;
            if (this.j != null) {
                savedState.q0 = new Bundle();
                this.j.d(savedState.q0);
            }
            return savedState;
        }

        void a(androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.d dVar;
            androidx.appcompat.view.menu.f fVar2 = this.j;
            if (fVar != fVar2) {
                if (fVar2 != null) {
                    fVar2.b(this.k);
                }
                this.j = fVar;
                if (fVar != null && (dVar = this.k) != null) {
                    fVar.a(dVar);
                }
            }
        }

        androidx.appcompat.view.menu.n a(m.a aVar) {
            if (this.j == null) {
                return null;
            }
            if (this.k == null) {
                this.k = new androidx.appcompat.view.menu.d(this.l, R.layout.abc_list_menu_item_layout);
                this.k.a(aVar);
                this.j.a(this.k);
            }
            return this.k.a(this.g);
        }

        void a(Parcelable parcelable) {
            SavedState savedState = (SavedState) parcelable;
            this.f60a = savedState.o0;
            this.s = savedState.p0;
            this.t = savedState.q0;
            this.h = null;
            this.g = null;
        }

        void a() {
            Bundle bundle;
            androidx.appcompat.view.menu.f fVar = this.j;
            if (fVar != null && (bundle = this.t) != null) {
                fVar.b(bundle);
                this.t = null;
            }
        }
    }

    boolean c(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            boolean z = this.i1;
            this.i1 = false;
            PanelFeatureState a2 = a(0, false);
            if (a2 != null && a2.o) {
                if (!z) {
                    a(a2, true);
                }
                return true;
            } else if (v()) {
                return true;
            }
        } else if (i2 == 82) {
            e(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @Nullable
    public <T extends View> T a(@IdRes int i2) {
        C();
        return (T) this.F0.findViewById(i2);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @RequiresApi(17)
    public void e(int i2) {
        if (this.n1 != i2) {
            this.n1 = i2;
            if (this.j1) {
                a();
            }
        }
    }

    private boolean c(PanelFeatureState panelFeatureState) {
        Context context = this.E0;
        int i2 = panelFeatureState.f60a;
        if ((i2 == 0 || i2 == 108) && this.L0 != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
            Resources.Theme theme2 = null;
            if (typedValue.resourceId != 0) {
                theme2 = context.getResources().newTheme();
                theme2.setTo(theme);
                theme2.applyStyle(typedValue.resourceId, true);
                theme2.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (theme2 == null) {
                    theme2 = context.getResources().newTheme();
                    theme2.setTo(theme);
                }
                theme2.applyStyle(typedValue.resourceId, true);
            }
            if (theme2 != null) {
                androidx.appcompat.c.d dVar = new androidx.appcompat.c.d(context, 0);
                dVar.getTheme().setTo(theme2);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(context);
        fVar.a(this);
        panelFeatureState.a(fVar);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void a(Configuration configuration) {
        ActionBar e2;
        if (this.a1 && this.U0 && (e2 = e()) != null) {
            e2.a(configuration);
        }
        androidx.appcompat.widget.f.b().a(this.E0);
        c(false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void b(Bundle bundle) {
        C();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void b(View view, ViewGroup.LayoutParams layoutParams) {
        C();
        ViewGroup viewGroup = (ViewGroup) this.V0.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.G0.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void a(View view) {
        C();
        ViewGroup viewGroup = (ViewGroup) this.V0.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.G0.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean b(int i2) {
        boolean z;
        int m2 = m(i2);
        if (m2 == 1) {
            z = this.e1;
        } else if (m2 == 2) {
            z = this.Y0;
        } else if (m2 == 5) {
            z = this.Z0;
        } else if (m2 == 10) {
            z = this.c1;
        } else if (m2 != 108) {
            z = m2 != 109 ? false : this.b1;
        } else {
            z = this.a1;
        }
        return z || this.F0.hasFeature(i2);
    }

    private boolean d(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState a2 = a(i2, true);
        if (!a2.o) {
            return b(a2, keyEvent);
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void a(View view, ViewGroup.LayoutParams layoutParams) {
        C();
        ((ViewGroup) this.V0.findViewById(16908290)).addView(view, layoutParams);
        this.G0.a().onContentChanged();
    }

    private m d(@NonNull Context context) {
        if (this.r1 == null) {
            this.r1 = new n(androidx.appcompat.app.l.a(context));
        }
        return this.r1;
    }

    private void a(@NonNull Window window) {
        if (this.F0 == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof k)) {
                this.G0 = new k(callback);
                window.setCallback(this.G0);
                f0 a2 = f0.a(this.E0, (AttributeSet) null, C1);
                Drawable c2 = a2.c(0);
                if (c2 != null) {
                    window.setBackgroundDrawable(c2);
                }
                a2.g();
                this.F0 = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.appcompat.c.b b(@androidx.annotation.NonNull androidx.appcompat.c.b.a r8) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.b(androidx.appcompat.c.b$a):androidx.appcompat.c.b");
    }

    private boolean c(boolean z) {
        if (this.m1) {
            return false;
        }
        int z2 = z();
        boolean b2 = b(a(this.E0, z2), z);
        if (z2 == 0) {
            d(this.E0).f();
        } else {
            m mVar = this.r1;
            if (mVar != null) {
                mVar.a();
            }
        }
        if (z2 == 3) {
            c(this.E0).f();
        } else {
            m mVar2 = this.s1;
            if (mVar2 != null) {
                mVar2.a();
            }
        }
        return b2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void a(CharSequence charSequence) {
        this.K0 = charSequence;
        androidx.appcompat.widget.n nVar = this.L0;
        if (nVar != null) {
            nVar.setWindowTitle(charSequence);
        } else if (w() != null) {
            w().d(charSequence);
        } else {
            TextView textView = this.W0;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public int c() {
        return this.n1;
    }

    private m c(@NonNull Context context) {
        if (this.s1 == null) {
            this.s1 = new l(context);
        }
        return this.s1;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
        PanelFeatureState a2;
        Window.Callback u = u();
        if (u == null || this.m1 || (a2 = a((Menu) fVar.n())) == null) {
            return false;
        }
        return u.onMenuItemSelected(a2.f60a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public void a(@NonNull androidx.appcompat.view.menu.f fVar) {
        d(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public androidx.appcompat.c.b a(@NonNull b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar != null) {
            androidx.appcompat.c.b bVar = this.O0;
            if (bVar != null) {
                bVar.a();
            }
            j jVar = new j(aVar);
            ActionBar e2 = e();
            if (e2 != null) {
                this.O0 = e2.a(jVar);
                androidx.appcompat.c.b bVar2 = this.O0;
                if (!(bVar2 == null || (dVar = this.H0) == null)) {
                    dVar.onSupportActionModeStarted(bVar2);
                }
            }
            if (this.O0 == null) {
                this.O0 = b(jVar);
            }
            return this.O0;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void a(boolean z) {
        this.T0 = z;
    }

    boolean a(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.D0;
        boolean z = true;
        if (((obj instanceof j.a) || (obj instanceof androidx.appcompat.app.e)) && (decorView = this.F0.getDecorView()) != null && androidx.core.view.j.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.G0.a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z = false;
        }
        return z ? a(keyCode, keyEvent) : c(keyCode, keyEvent);
    }

    boolean a(int i2, KeyEvent keyEvent) {
        boolean z = true;
        if (i2 == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z = false;
            }
            this.i1 = z;
        } else if (i2 == 82) {
            d(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public View a(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z = false;
        if (this.z1 == null) {
            String string = this.E0.obtainStyledAttributes(R.styleable.AppCompatTheme).getString(R.styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.z1 = new androidx.appcompat.app.g();
            } else {
                try {
                    this.z1 = (androidx.appcompat.app.g) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.z1 = new androidx.appcompat.app.g();
                }
            }
        }
        if (!B1) {
            z = false;
        } else if (!(attributeSet instanceof XmlPullParser)) {
            z = a((ViewParent) view);
        } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
            z = true;
        }
        return this.z1.createView(view, str, context, attributeSet, z, B1, true, androidx.appcompat.widget.k0.b());
    }

    boolean b(int i2, KeyEvent keyEvent) {
        ActionBar e2 = e();
        if (e2 != null && e2.a(i2, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.h1;
        if (panelFeatureState == null || !a(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            if (this.h1 == null) {
                PanelFeatureState a2 = a(0, true);
                b(a2, keyEvent);
                boolean a3 = a(a2, keyEvent.getKeyCode(), keyEvent, 1);
                a2.m = false;
                if (a3) {
                    return true;
                }
            }
            return false;
        }
        PanelFeatureState panelFeatureState2 = this.h1;
        if (panelFeatureState2 != null) {
            panelFeatureState2.n = true;
        }
        return true;
    }

    private boolean a(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.F0.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ViewCompat.k0((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private void a(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        if (!panelFeatureState.o && !this.m1) {
            if (panelFeatureState.f60a == 0) {
                if ((this.E0.getResources().getConfiguration().screenLayout & 15) == 4) {
                    return;
                }
            }
            Window.Callback u = u();
            if (u == null || u.onMenuOpened(panelFeatureState.f60a, panelFeatureState.j)) {
                WindowManager windowManager = (WindowManager) this.E0.getSystemService("window");
                if (windowManager != null && b(panelFeatureState, keyEvent)) {
                    if (panelFeatureState.g == null || panelFeatureState.q) {
                        ViewGroup viewGroup = panelFeatureState.g;
                        if (viewGroup == null) {
                            if (!b(panelFeatureState) || panelFeatureState.g == null) {
                                return;
                            }
                        } else if (panelFeatureState.q && viewGroup.getChildCount() > 0) {
                            panelFeatureState.g.removeAllViews();
                        }
                        if (!a(panelFeatureState) || !panelFeatureState.c()) {
                            panelFeatureState.q = true;
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams2 = panelFeatureState.h.getLayoutParams();
                        if (layoutParams2 == null) {
                            layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                        }
                        panelFeatureState.g.setBackgroundResource(panelFeatureState.f61b);
                        ViewParent parent = panelFeatureState.h.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(panelFeatureState.h);
                        }
                        panelFeatureState.g.addView(panelFeatureState.h, layoutParams2);
                        if (!panelFeatureState.h.hasFocus()) {
                            panelFeatureState.h.requestFocus();
                        }
                    } else {
                        View view = panelFeatureState.i;
                        if (!(view == null || (layoutParams = view.getLayoutParams()) == null || layoutParams.width != -1)) {
                            i2 = -1;
                            panelFeatureState.n = false;
                            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i2, -2, panelFeatureState.f63d, panelFeatureState.e, 1002, 8519680, -3);
                            layoutParams3.gravity = panelFeatureState.f62c;
                            layoutParams3.windowAnimations = panelFeatureState.f;
                            windowManager.addView(panelFeatureState.g, layoutParams3);
                            panelFeatureState.o = true;
                            return;
                        }
                    }
                    i2 = -2;
                    panelFeatureState.n = false;
                    WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i2, -2, panelFeatureState.f63d, panelFeatureState.e, 1002, 8519680, -3);
                    layoutParams32.gravity = panelFeatureState.f62c;
                    layoutParams32.windowAnimations = panelFeatureState.f;
                    windowManager.addView(panelFeatureState.g, layoutParams32);
                    panelFeatureState.o = true;
                    return;
                }
                return;
            }
            a(panelFeatureState, true);
        }
    }

    private boolean b(PanelFeatureState panelFeatureState) {
        panelFeatureState.a(q());
        panelFeatureState.g = new s(panelFeatureState.l);
        panelFeatureState.f62c = 81;
        return true;
    }

    private boolean b(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        androidx.appcompat.widget.n nVar;
        androidx.appcompat.widget.n nVar2;
        androidx.appcompat.widget.n nVar3;
        if (this.m1) {
            return false;
        }
        if (panelFeatureState.m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.h1;
        if (!(panelFeatureState2 == null || panelFeatureState2 == panelFeatureState)) {
            a(panelFeatureState2, false);
        }
        Window.Callback u = u();
        if (u != null) {
            panelFeatureState.i = u.onCreatePanelView(panelFeatureState.f60a);
        }
        int i2 = panelFeatureState.f60a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (nVar3 = this.L0) != null) {
            nVar3.c();
        }
        if (panelFeatureState.i == null && (!z || !(w() instanceof androidx.appcompat.app.j))) {
            if (panelFeatureState.j == null || panelFeatureState.r) {
                if (panelFeatureState.j == null && (!c(panelFeatureState) || panelFeatureState.j == null)) {
                    return false;
                }
                if (z && this.L0 != null) {
                    if (this.M0 == null) {
                        this.M0 = new i();
                    }
                    this.L0.a(panelFeatureState.j, this.M0);
                }
                panelFeatureState.j.t();
                if (!u.onCreatePanelMenu(panelFeatureState.f60a, panelFeatureState.j)) {
                    panelFeatureState.a((androidx.appcompat.view.menu.f) null);
                    if (z && (nVar2 = this.L0) != null) {
                        nVar2.a(null, this.M0);
                    }
                    return false;
                }
                panelFeatureState.r = false;
            }
            panelFeatureState.j.t();
            Bundle bundle = panelFeatureState.u;
            if (bundle != null) {
                panelFeatureState.j.a(bundle);
                panelFeatureState.u = null;
            }
            if (!u.onPreparePanel(0, panelFeatureState.i, panelFeatureState.j)) {
                if (z && (nVar = this.L0) != null) {
                    nVar.a(null, this.M0);
                }
                panelFeatureState.j.s();
                return false;
            }
            panelFeatureState.p = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.j.setQwertyMode(panelFeatureState.p);
            panelFeatureState.j.s();
        }
        panelFeatureState.m = true;
        panelFeatureState.n = false;
        this.h1 = panelFeatureState;
        return true;
    }

    private boolean a(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.i;
        if (view != null) {
            panelFeatureState.h = view;
            return true;
        } else if (panelFeatureState.j == null) {
            return false;
        } else {
            if (this.N0 == null) {
                this.N0 = new t();
            }
            panelFeatureState.h = (View) panelFeatureState.a(this.N0);
            return panelFeatureState.h != null;
        }
    }

    void a(PanelFeatureState panelFeatureState, boolean z) {
        ViewGroup viewGroup;
        androidx.appcompat.widget.n nVar;
        if (!z || panelFeatureState.f60a != 0 || (nVar = this.L0) == null || !nVar.a()) {
            WindowManager windowManager = (WindowManager) this.E0.getSystemService("window");
            if (!(windowManager == null || !panelFeatureState.o || (viewGroup = panelFeatureState.g) == null)) {
                windowManager.removeView(viewGroup);
                if (z) {
                    a(panelFeatureState.f60a, panelFeatureState, (Menu) null);
                }
            }
            panelFeatureState.m = false;
            panelFeatureState.n = false;
            panelFeatureState.o = false;
            panelFeatureState.h = null;
            panelFeatureState.q = true;
            if (this.h1 == panelFeatureState) {
                this.h1 = null;
                return;
            }
            return;
        }
        b(panelFeatureState.j);
    }

    void b(@NonNull androidx.appcompat.view.menu.f fVar) {
        if (!this.f1) {
            this.f1 = true;
            this.L0.j();
            Window.Callback u = u();
            if (u != null && !this.m1) {
                u.onPanelClosed(108, fVar);
            }
            this.f1 = false;
        }
    }

    private void b(View view) {
        int i2;
        if ((ViewCompat.Z(view) & 8192) != 0) {
            i2 = androidx.core.content.c.a(this.E0, R.color.abc_decor_view_status_guard_light);
        } else {
            i2 = androidx.core.content.c.a(this.E0, R.color.abc_decor_view_status_guard);
        }
        view.setBackgroundColor(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean b(int r7, boolean r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.E0
            r1 = 0
            android.content.res.Configuration r0 = r6.a(r0, r7, r1)
            boolean r2 = r6.F()
            android.content.Context r3 = r6.E0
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
            boolean r8 = r6.j1
            if (r8 == 0) goto L_0x0047
            boolean r8 = androidx.appcompat.app.AppCompatDelegateImpl.D1
            if (r8 != 0) goto L_0x0030
            boolean r8 = r6.k1
            if (r8 == 0) goto L_0x0047
        L_0x0030:
            java.lang.Object r8 = r6.D0
            boolean r5 = r8 instanceof android.app.Activity
            if (r5 == 0) goto L_0x0047
            android.app.Activity r8 = (android.app.Activity) r8
            boolean r8 = r8.isChild()
            if (r8 != 0) goto L_0x0047
            java.lang.Object r8 = r6.D0
            android.app.Activity r8 = (android.app.Activity) r8
            androidx.core.app.a.f(r8)
            r8 = 1
            goto L_0x0048
        L_0x0047:
            r8 = 0
        L_0x0048:
            if (r8 != 0) goto L_0x0050
            if (r3 == r0) goto L_0x0050
            r6.a(r0, r2, r1)
            r8 = 1
        L_0x0050:
            if (r8 == 0) goto L_0x005d
            java.lang.Object r0 = r6.D0
            boolean r1 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r1 == 0) goto L_0x005d
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            r0.onNightModeChanged(r7)
        L_0x005d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.b(int, boolean):boolean");
    }

    void a(int i2, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i2 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.g1;
                if (i2 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i2];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.o) && !this.m1) {
            this.G0.a().onPanelClosed(i2, menu);
        }
    }

    PanelFeatureState a(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.g1;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i2];
            if (panelFeatureState != null && panelFeatureState.j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    protected PanelFeatureState a(int i2, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.g1;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i2) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i2 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.g1 = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i2];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i2);
        panelFeatureStateArr[i2] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final a.b b() {
        return new h();
    }

    private boolean a(PanelFeatureState panelFeatureState, int i2, KeyEvent keyEvent, int i3) {
        androidx.appcompat.view.menu.f fVar;
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.m || b(panelFeatureState, keyEvent)) && (fVar = panelFeatureState.j) != null) {
            z = fVar.performShortcut(i2, keyEvent, i3);
        }
        if (z && (i3 & 1) == 0 && this.L0 == null) {
            a(panelFeatureState, true);
        }
        return z;
    }

    final int a(@Nullable n0 n0Var, @Nullable Rect rect) {
        int i2;
        boolean z;
        boolean z2;
        int i3 = 0;
        if (n0Var != null) {
            i2 = n0Var.o();
        } else {
            i2 = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.P0;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.P0.getLayoutParams();
            z = true;
            if (this.P0.isShown()) {
                if (this.x1 == null) {
                    this.x1 = new Rect();
                    this.y1 = new Rect();
                }
                Rect rect2 = this.x1;
                Rect rect3 = this.y1;
                if (n0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(n0Var.m(), n0Var.o(), n0Var.n(), n0Var.l());
                }
                l0.a(this.V0, rect2, rect3);
                int i4 = rect2.top;
                int i5 = rect2.left;
                int i6 = rect2.right;
                n0 N = ViewCompat.N(this.V0);
                int m2 = N == null ? 0 : N.m();
                int n2 = N == null ? 0 : N.n();
                if (marginLayoutParams.topMargin == i4 && marginLayoutParams.leftMargin == i5 && marginLayoutParams.rightMargin == i6) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i4;
                    marginLayoutParams.leftMargin = i5;
                    marginLayoutParams.rightMargin = i6;
                    z2 = true;
                }
                if (i4 <= 0 || this.X0 != null) {
                    View view = this.X0;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (!(marginLayoutParams2.height == marginLayoutParams.topMargin && marginLayoutParams2.leftMargin == m2 && marginLayoutParams2.rightMargin == n2)) {
                            marginLayoutParams2.height = marginLayoutParams.topMargin;
                            marginLayoutParams2.leftMargin = m2;
                            marginLayoutParams2.rightMargin = n2;
                            this.X0.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    this.X0 = new View(this.E0);
                    this.X0.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = m2;
                    layoutParams.rightMargin = n2;
                    this.V0.addView(this.X0, -1, layoutParams);
                }
                if (this.X0 == null) {
                    z = false;
                }
                if (z && this.X0.getVisibility() != 0) {
                    b(this.X0);
                }
                if (!this.c1 && z) {
                    i2 = 0;
                }
            } else {
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = false;
            }
            if (z2) {
                this.P0.setLayoutParams(marginLayoutParams);
            }
        }
        View view2 = this.X0;
        if (view2 != null) {
            if (!z) {
                i3 = 8;
            }
            view2.setVisibility(i3);
        }
        return i2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean a() {
        return c(true);
    }

    int a(@NonNull Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 != 0) {
                if (!(i2 == 1 || i2 == 2)) {
                    if (i2 == 3) {
                        return c(context).c();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() != 0) {
                return d(context).c();
            } else {
                return -1;
            }
        }
        return i2;
    }

    @NonNull
    private Configuration a(@NonNull Context context, int i2, @Nullable Configuration configuration) {
        int i3;
        if (i2 != 1) {
            i3 = i2 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i3 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    private void a(int i2, boolean z, @Nullable Configuration configuration) {
        Resources resources = this.E0.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            androidx.appcompat.app.i.a(resources);
        }
        int i3 = this.o1;
        if (i3 != 0) {
            this.E0.setTheme(i3);
            if (Build.VERSION.SDK_INT >= 23) {
                this.E0.getTheme().applyStyle(this.o1, true);
            }
        }
        if (z) {
            Object obj = this.D0;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof androidx.lifecycle.i) {
                    if (((androidx.lifecycle.i) activity).getLifecycle().a().isAtLeast(Lifecycle.State.STARTED)) {
                        activity.onConfigurationChanged(configuration2);
                    }
                } else if (this.l1) {
                    activity.onConfigurationChanged(configuration2);
                }
            }
        }
    }

    @NonNull
    private static Configuration a(@NonNull Configuration configuration, @Nullable Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (!(configuration2 == null || configuration.diff(configuration2) == 0)) {
            float f2 = configuration.fontScale;
            float f3 = configuration2.fontScale;
            if (f2 != f3) {
                configuration3.fontScale = f3;
            }
            int i2 = configuration.mcc;
            int i3 = configuration2.mcc;
            if (i2 != i3) {
                configuration3.mcc = i3;
            }
            int i4 = configuration.mnc;
            int i5 = configuration2.mnc;
            if (i4 != i5) {
                configuration3.mnc = i5;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                p.a(configuration, configuration2, configuration3);
            } else if (!androidx.core.i.e.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i6 = configuration.touchscreen;
            int i7 = configuration2.touchscreen;
            if (i6 != i7) {
                configuration3.touchscreen = i7;
            }
            int i8 = configuration.keyboard;
            int i9 = configuration2.keyboard;
            if (i8 != i9) {
                configuration3.keyboard = i9;
            }
            int i10 = configuration.keyboardHidden;
            int i11 = configuration2.keyboardHidden;
            if (i10 != i11) {
                configuration3.keyboardHidden = i11;
            }
            int i12 = configuration.navigation;
            int i13 = configuration2.navigation;
            if (i12 != i13) {
                configuration3.navigation = i13;
            }
            int i14 = configuration.navigationHidden;
            int i15 = configuration2.navigationHidden;
            if (i14 != i15) {
                configuration3.navigationHidden = i15;
            }
            int i16 = configuration.orientation;
            int i17 = configuration2.orientation;
            if (i16 != i17) {
                configuration3.orientation = i17;
            }
            int i18 = configuration.screenLayout & 15;
            int i19 = configuration2.screenLayout;
            if (i18 != (i19 & 15)) {
                configuration3.screenLayout |= i19 & 15;
            }
            int i20 = configuration.screenLayout & com.google.android.exoplayer2.extractor.ts.p.u;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & com.google.android.exoplayer2.extractor.ts.p.u)) {
                configuration3.screenLayout |= i21 & com.google.android.exoplayer2.extractor.ts.p.u;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & 768;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 768)) {
                configuration3.screenLayout |= i25 & 768;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                q.a(configuration, configuration2, configuration3);
            }
            int i26 = configuration.uiMode & 15;
            int i27 = configuration2.uiMode;
            if (i26 != (i27 & 15)) {
                configuration3.uiMode |= i27 & 15;
            }
            int i28 = configuration.uiMode & 48;
            int i29 = configuration2.uiMode;
            if (i28 != (i29 & 48)) {
                configuration3.uiMode |= i29 & 48;
            }
            int i30 = configuration.screenWidthDp;
            int i31 = configuration2.screenWidthDp;
            if (i30 != i31) {
                configuration3.screenWidthDp = i31;
            }
            int i32 = configuration.screenHeightDp;
            int i33 = configuration2.screenHeightDp;
            if (i32 != i33) {
                configuration3.screenHeightDp = i33;
            }
            int i34 = configuration.smallestScreenWidthDp;
            int i35 = configuration2.smallestScreenWidthDp;
            if (i34 != i35) {
                configuration3.smallestScreenWidthDp = i35;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                o.a(configuration, configuration2, configuration3);
            }
        }
        return configuration3;
    }
}

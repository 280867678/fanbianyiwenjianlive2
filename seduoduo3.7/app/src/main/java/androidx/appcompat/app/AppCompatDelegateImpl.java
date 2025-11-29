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
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.C0072R;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.content.res.AppCompatResources;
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
import androidx.collection.SimpleArrayMap;
import androidx.core.app.NavUtils;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.ObjectsCompat;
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
import com.p380ut.device.AidConstants;
import java.lang.Thread;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.Callback, LayoutInflater.Factory2 {

    /* renamed from: d */
    public static final SimpleArrayMap<String, Integer> f241d = new SimpleArrayMap<>();

    /* renamed from: e */
    public static final boolean f242e;

    /* renamed from: f */
    public static final int[] f243f;

    /* renamed from: g */
    public static final boolean f244g;

    /* renamed from: h */
    public static final boolean f245h;

    /* renamed from: i */
    public static boolean f246i;

    /* renamed from: A */
    public boolean f247A;

    /* renamed from: B */
    public ViewGroup f248B;

    /* renamed from: C */
    public TextView f249C;

    /* renamed from: D */
    public View f250D;

    /* renamed from: E */
    public boolean f251E;

    /* renamed from: F */
    public boolean f252F;

    /* renamed from: G */
    public boolean f253G;

    /* renamed from: H */
    public boolean f254H;

    /* renamed from: I */
    public boolean f255I;

    /* renamed from: J */
    public boolean f256J;

    /* renamed from: K */
    public boolean f257K;

    /* renamed from: L */
    public boolean f258L;

    /* renamed from: M */
    public PanelFeatureState[] f259M;

    /* renamed from: N */
    public PanelFeatureState f260N;

    /* renamed from: O */
    public boolean f261O;

    /* renamed from: P */
    public boolean f262P;

    /* renamed from: Q */
    public boolean f263Q;

    /* renamed from: R */
    public boolean f264R;

    /* renamed from: S */
    public boolean f265S;

    /* renamed from: T */
    public int f266T;

    /* renamed from: U */
    public int f267U;

    /* renamed from: V */
    public boolean f268V;

    /* renamed from: W */
    public boolean f269W;

    /* renamed from: X */
    public AutoNightModeManager f270X;

    /* renamed from: Y */
    public AutoNightModeManager f271Y;

    /* renamed from: Z */
    public boolean f272Z;

    /* renamed from: aa */
    public int f273aa;

    /* renamed from: ba */
    public final Runnable f274ba;

    /* renamed from: ca */
    public boolean f275ca;

    /* renamed from: da */
    public Rect f276da;

    /* renamed from: ea */
    public Rect f277ea;

    /* renamed from: fa */
    public AppCompatViewInflater f278fa;

    /* renamed from: ga */
    public LayoutIncludeDetector f279ga;

    /* renamed from: j */
    public final Object f280j;

    /* renamed from: k */
    public final Context f281k;

    /* renamed from: l */
    public Window f282l;

    /* renamed from: m */
    public AppCompatWindowCallback f283m;

    /* renamed from: n */
    public final AppCompatCallback f284n;

    /* renamed from: o */
    public ActionBar f285o;

    /* renamed from: p */
    public MenuInflater f286p;

    /* renamed from: q */
    public CharSequence f287q;

    /* renamed from: r */
    public DecorContentParent f288r;

    /* renamed from: s */
    public ActionMenuPresenterCallback f289s;

    /* renamed from: t */
    public PanelMenuPresenterCallback f290t;

    /* renamed from: u */
    public ActionMode f291u;

    /* renamed from: v */
    public ActionBarContextView f292v;

    /* renamed from: w */
    public PopupWindow f293w;

    /* renamed from: x */
    public Runnable f294x;

    /* renamed from: y */
    public ViewPropertyAnimatorCompat f295y;

    /* renamed from: z */
    public boolean f296z;

    /* loaded from: classes.dex */
    private class ActionBarDrawableToggleImpl implements ActionBarDrawerToggle.Delegate {
        public ActionBarDrawableToggleImpl() {
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* renamed from: a */
        public void mo42585a(int i) {
            ActionBar g = AppCompatDelegateImpl.this.mo42611g();
            if (g != null) {
                g.mo42510b(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class ActionModeCallbackWrapperV9 implements ActionMode.Callback {

        /* renamed from: a */
        public ActionMode.Callback f298a;

        public ActionModeCallbackWrapperV9(ActionMode.Callback callback) {
            this.f298a = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* renamed from: a */
        public boolean mo42370a(ActionMode actionMode, Menu menu) {
            return this.f298a.mo42370a(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* renamed from: b */
        public boolean mo42367b(ActionMode actionMode, Menu menu) {
            ViewCompat.m39661P(AppCompatDelegateImpl.this.f248B);
            return this.f298a.mo42367b(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* renamed from: a */
        public boolean mo42369a(ActionMode actionMode, MenuItem menuItem) {
            return this.f298a.mo42369a(actionMode, menuItem);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* renamed from: a */
        public void mo42371a(ActionMode actionMode) {
            this.f298a.mo42371a(actionMode);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f293w != null) {
                appCompatDelegateImpl.f282l.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f294x);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f292v != null) {
                appCompatDelegateImpl2.m42594s();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f295y = ViewCompat.m39655a(appCompatDelegateImpl3.f292v).m39535a(0.0f);
                AppCompatDelegateImpl.this.f295y.m39531a(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.ActionModeCallbackWrapperV9.1
                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    /* renamed from: b */
                    public void mo39524b(View view) {
                        AppCompatDelegateImpl.this.f292v.setVisibility(8);
                        AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
                        PopupWindow popupWindow = appCompatDelegateImpl4.f293w;
                        if (popupWindow != null) {
                            popupWindow.dismiss();
                        } else if (appCompatDelegateImpl4.f292v.getParent() instanceof View) {
                            ViewCompat.m39661P((View) AppCompatDelegateImpl.this.f292v.getParent());
                        }
                        AppCompatDelegateImpl.this.f292v.m42180e();
                        AppCompatDelegateImpl.this.f295y.m39531a((ViewPropertyAnimatorListener) null);
                        AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
                        appCompatDelegateImpl5.f295y = null;
                        ViewCompat.m39661P(appCompatDelegateImpl5.f248B);
                    }
                });
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            AppCompatCallback appCompatCallback = appCompatDelegateImpl4.f284n;
            if (appCompatCallback != null) {
                appCompatCallback.onSupportActionModeFinished(appCompatDelegateImpl4.f291u);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f291u = null;
            ViewCompat.m39661P(appCompatDelegateImpl5.f248B);
        }
    }

    /* loaded from: classes.dex */
    static class Api21Impl {
        /* renamed from: a */
        public static boolean m42582a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Api24Impl {
        /* renamed from: a */
        public static void m42581a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Api26Impl {
        /* renamed from: a */
        public static void m42580a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class AutoBatteryNightModeManager extends AutoNightModeManager {

        /* renamed from: b */
        public final PowerManager f299b;

        public AutoBatteryNightModeManager(@NonNull Context context) {
            super();
            this.f299b = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: b */
        public IntentFilter mo42576b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: c */
        public int mo42575c() {
            return (Build.VERSION.SDK_INT < 21 || !Api21Impl.m42582a(this.f299b)) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: d */
        public void mo42574d() {
            AppCompatDelegateImpl.this.mo42664a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public abstract class AutoNightModeManager {

        /* renamed from: a */
        public BroadcastReceiver f300a;

        public AutoNightModeManager() {
        }

        /* renamed from: a */
        public void m42578a() {
            BroadcastReceiver broadcastReceiver = this.f300a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f281k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f300a = null;
            }
        }

        @Nullable
        /* renamed from: b */
        public abstract IntentFilter mo42576b();

        /* renamed from: c */
        public abstract int mo42575c();

        /* renamed from: d */
        public abstract void mo42574d();

        /* renamed from: e */
        public void m42577e() {
            m42578a();
            IntentFilter b = mo42576b();
            if (b != null && b.countActions() != 0) {
                if (this.f300a == null) {
                    this.f300a = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager.1
                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context, Intent intent) {
                            AutoNightModeManager.this.mo42574d();
                        }
                    };
                }
                AppCompatDelegateImpl.this.f281k.registerReceiver(this.f300a, b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class AutoTimeNightModeManager extends AutoNightModeManager {

        /* renamed from: b */
        public final TwilightManager f301b;

        public AutoTimeNightModeManager(@NonNull TwilightManager twilightManager) {
            super();
            this.f301b = twilightManager;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: b */
        public IntentFilter mo42576b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: c */
        public int mo42575c() {
            return this.f301b.m42521b() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: d */
        public void mo42574d() {
            AppCompatDelegateImpl.this.mo42664a();
        }
    }

    /* loaded from: classes.dex */
    private static class ContextThemeWrapperCompatApi17Impl {
        /* renamed from: a */
        public static void m42573a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(Context context) {
            super(context);
        }

        /* renamed from: a */
        public final boolean m42572a(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m42653a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m42572a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m42612f(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(AppCompatResources.m42475c(getContext(), i));
        }
    }

    static {
        boolean z = false;
        f242e = Build.VERSION.SDK_INT < 21;
        f243f = new int[]{16842836};
        f244g = !"robolectric".equals(Build.FINGERPRINT);
        if (Build.VERSION.SDK_INT >= 17) {
            z = true;
        }
        f245h = z;
        if (f242e && !f246i) {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.1
                /* renamed from: a */
                public final boolean m42586a(Throwable th) {
                    String message;
                    if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                        return false;
                    }
                    return message.contains("drawable") || message.contains("Drawable");
                }

                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
                    if (m42586a(th)) {
                        Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
                        notFoundException.initCause(th.getCause());
                        notFoundException.setStackTrace(th.getStackTrace());
                        defaultUncaughtExceptionHandler.uncaughtException(thread, notFoundException);
                        return;
                    }
                    defaultUncaughtExceptionHandler.uncaughtException(thread, th);
                }
            });
            f246i = true;
        }
    }

    public AppCompatDelegateImpl(Activity activity, AppCompatCallback appCompatCallback) {
        this(activity, null, appCompatCallback, activity);
    }

    /* renamed from: A */
    public boolean m42670A() {
        return this.f296z;
    }

    /* renamed from: B */
    public boolean m42669B() {
        ActionMode actionMode = this.f291u;
        if (actionMode != null) {
            actionMode.mo42386a();
            return true;
        }
        ActionBar g = mo42611g();
        return g != null && g.mo42504f();
    }

    /* renamed from: C */
    public final ActionBar m42668C() {
        return this.f285o;
    }

    /* renamed from: D */
    public final boolean m42667D() {
        ViewGroup viewGroup;
        return this.f247A && (viewGroup = this.f248B) != null && ViewCompat.m39666K(viewGroup);
    }

    /* renamed from: E */
    public final void m42666E() {
        if (this.f247A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Nullable
    /* renamed from: F */
    public final AppCompatActivity m42665F() {
        for (Context context = this.f281k; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo42654a(Bundle bundle) {
        this.f262P = true;
        m42637a(false);
        m42592u();
        Object obj = this.f280j;
        if (obj instanceof Activity) {
            String str = null;
            try {
                str = NavUtils.m40296b((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                ActionBar C = m42668C();
                if (C == null) {
                    this.f275ca = true;
                } else {
                    C.mo42507c(true);
                }
            }
            AppCompatDelegate.m42676a(this);
        }
        this.f263Q = true;
    }

    /* renamed from: a */
    public void m42648a(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @NonNull
    @CallSuper
    /* renamed from: b */
    public Context mo42633b(@NonNull Context context) {
        this.f262P = true;
        int a = m42658a(context, m42598o());
        Configuration configuration = null;
        if (f245h && (context instanceof ContextThemeWrapper)) {
            try {
                ContextThemeWrapperCompatApi17Impl.m42573a((ContextThemeWrapper) context, m42657a(context, a, (Configuration) null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
            try {
                ((androidx.appcompat.view.ContextThemeWrapper) context).m42390a(m42657a(context, a, (Configuration) null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f244g) {
            super.mo42633b(context);
            return context;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = Api17Impl.m42584a(context, configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (!configuration3.equals(configuration4)) {
                configuration = m42655a(configuration3, configuration4);
            }
        }
        Configuration a2 = m42657a(context, a, configuration);
        androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, C0072R.C0079style.Theme_AppCompat_Empty);
        contextThemeWrapper.m42390a(a2);
        boolean z = false;
        try {
            if (context.getTheme() != null) {
                z = true;
            }
        } catch (NullPointerException unused3) {
        }
        if (z) {
            ResourcesCompat.ThemeCompat.m40071a(contextThemeWrapper.getTheme());
        }
        super.mo42633b(contextThemeWrapper);
        return contextThemeWrapper;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: c */
    public void mo42624c(int i) {
        m42593t();
        ViewGroup viewGroup = (ViewGroup) this.f248B.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f281k).inflate(i, viewGroup);
        this.f283m.m42345a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: c */
    public void mo42621c(Bundle bundle) {
    }

    /* renamed from: d */
    public boolean m42618d(int i, KeyEvent keyEvent) {
        if (i == 4) {
            boolean z = this.f261O;
            this.f261O = false;
            PanelFeatureState a = m42660a(0, false);
            if (a != null && a.f316o) {
                if (!z) {
                    m42642a(a, true);
                }
                return true;
            } else if (m42669B()) {
                return true;
            }
        } else if (i == 82) {
            m42614e(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: e */
    public void mo42615e(@StyleRes int i) {
        this.f267U = i;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: f */
    public MenuInflater mo42613f() {
        if (this.f286p == null) {
            m42588y();
            ActionBar actionBar = this.f285o;
            this.f286p = new SupportMenuInflater(actionBar != null ? actionBar.mo42500h() : this.f281k);
        }
        return this.f286p;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: g */
    public ActionBar mo42611g() {
        m42588y();
        return this.f285o;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: h */
    public void mo42609h() {
        LayoutInflater from = LayoutInflater.from(this.f281k);
        if (from.getFactory() == null) {
            LayoutInflaterCompat.m39725b(from, this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* renamed from: i */
    public void m42606i(int i) {
        ActionBar g;
        if (i == 108 && (g = mo42611g()) != null) {
            g.mo42508b(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo42605j() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f280j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.AppCompatDelegate.m42674b(r3)
        L9:
            boolean r0 = r3.f272Z
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f282l
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f274ba
            r0.removeCallbacks(r1)
        L18:
            r0 = 0
            r3.f264R = r0
            r0 = 1
            r3.f265S = r0
            int r0 = r3.f266T
            r1 = -100
            if (r0 == r1) goto L48
            java.lang.Object r0 = r3.f280j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L48
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L48
            androidx.collection.SimpleArrayMap<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.f241d
            java.lang.Object r1 = r3.f280j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f266T
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L57
        L48:
            androidx.collection.SimpleArrayMap<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.f241d
            java.lang.Object r1 = r3.f280j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L57:
            androidx.appcompat.app.ActionBar r0 = r3.f285o
            if (r0 == 0) goto L5e
            r0.mo42532k()
        L5e:
            r3.m42597p()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.mo42605j():void");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: k */
    public void mo42603k() {
        ActionBar g = mo42611g();
        if (g != null) {
            g.mo42505e(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: l */
    public void mo42601l() {
        this.f264R = true;
        mo42664a();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: m */
    public void mo42600m() {
        this.f264R = false;
        ActionBar g = mo42611g();
        if (g != null) {
            g.mo42505e(false);
        }
    }

    /* renamed from: n */
    public final void m42599n() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f248B.findViewById(16908290);
        View decorView = this.f282l.getDecorView();
        contentFrameLayout.m41932a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f281k.obtainStyledAttributes(C0072R.styleable.AppCompatTheme);
        obtainStyledAttributes.getValue(C0072R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(C0072R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
            obtainStyledAttributes.getValue(C0072R.styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
            obtainStyledAttributes.getValue(C0072R.styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
            obtainStyledAttributes.getValue(C0072R.styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
            obtainStyledAttributes.getValue(C0072R.styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* renamed from: o */
    public final int m42598o() {
        int i = this.f266T;
        return i != -100 ? i : AppCompatDelegate.m42673c();
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m42649a(view, str, context, attributeSet);
    }

    /* renamed from: p */
    public final void m42597p() {
        AutoNightModeManager autoNightModeManager = this.f270X;
        if (autoNightModeManager != null) {
            autoNightModeManager.m42578a();
        }
        AutoNightModeManager autoNightModeManager2 = this.f271Y;
        if (autoNightModeManager2 != null) {
            autoNightModeManager2.m42578a();
        }
    }

    /* renamed from: q */
    public final ViewGroup m42596q() {
        ViewGroup viewGroup;
        Context context;
        TypedArray obtainStyledAttributes = this.f281k.obtainStyledAttributes(C0072R.styleable.AppCompatTheme);
        if (obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTheme_windowActionBar)) {
            if (obtainStyledAttributes.getBoolean(C0072R.styleable.AppCompatTheme_windowNoTitle, false)) {
                mo42636b(1);
            } else if (obtainStyledAttributes.getBoolean(C0072R.styleable.AppCompatTheme_windowActionBar, false)) {
                mo42636b(108);
            }
            if (obtainStyledAttributes.getBoolean(C0072R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
                mo42636b(109);
            }
            if (obtainStyledAttributes.getBoolean(C0072R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
                mo42636b(10);
            }
            this.f256J = obtainStyledAttributes.getBoolean(C0072R.styleable.AppCompatTheme_android_windowIsFloating, false);
            obtainStyledAttributes.recycle();
            m42592u();
            this.f282l.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.f281k);
            if (this.f257K) {
                viewGroup = this.f255I ? (ViewGroup) from.inflate(C0072R.C0078layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(C0072R.C0078layout.abc_screen_simple, (ViewGroup) null);
            } else if (this.f256J) {
                viewGroup = (ViewGroup) from.inflate(C0072R.C0078layout.abc_dialog_title_material, (ViewGroup) null);
                this.f254H = false;
                this.f253G = false;
            } else if (this.f253G) {
                TypedValue typedValue = new TypedValue();
                this.f281k.getTheme().resolveAttribute(C0072R.attr.actionBarTheme, typedValue, true);
                int i = typedValue.resourceId;
                if (i != 0) {
                    context = new androidx.appcompat.view.ContextThemeWrapper(this.f281k, i);
                } else {
                    context = this.f281k;
                }
                viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(C0072R.C0078layout.abc_screen_toolbar, (ViewGroup) null);
                this.f288r = (DecorContentParent) viewGroup.findViewById(C0072R.C0076id.decor_content_parent);
                this.f288r.setWindowCallback(m42589x());
                if (this.f254H) {
                    this.f288r.mo41928a(109);
                }
                if (this.f251E) {
                    this.f288r.mo41928a(2);
                }
                if (this.f252F) {
                    this.f288r.mo41928a(5);
                }
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                if (Build.VERSION.SDK_INT >= 21) {
                    ViewCompat.m39640a(viewGroup, new OnApplyWindowInsetsListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.3
                        @Override // androidx.core.view.OnApplyWindowInsetsListener
                        /* renamed from: a */
                        public WindowInsetsCompat mo19878a(View view, WindowInsetsCompat windowInsetsCompat) {
                            int j = windowInsetsCompat.m39481j();
                            int a = AppCompatDelegateImpl.this.m42639a(windowInsetsCompat, (Rect) null);
                            if (j != a) {
                                windowInsetsCompat = windowInsetsCompat.m39490b(windowInsetsCompat.m39483h(), a, windowInsetsCompat.m39482i(), windowInsetsCompat.m39484g());
                            }
                            return ViewCompat.m39621b(view, windowInsetsCompat);
                        }
                    });
                } else if (viewGroup instanceof FitWindowsViewGroup) {
                    ((FitWindowsViewGroup) viewGroup).setOnFitSystemWindowsListener(new FitWindowsViewGroup.OnFitSystemWindowsListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.4
                        @Override // androidx.appcompat.widget.FitWindowsViewGroup.OnFitSystemWindowsListener
                        /* renamed from: a */
                        public void mo41901a(Rect rect) {
                            rect.top = AppCompatDelegateImpl.this.m42639a((WindowInsetsCompat) null, rect);
                        }
                    });
                }
                if (this.f288r == null) {
                    this.f249C = (TextView) viewGroup.findViewById(C0072R.C0076id.title);
                }
                ViewUtils.m41568b(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C0072R.C0076id.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) this.f282l.findViewById(16908290);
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
                this.f282l.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new ContentFrameLayout.OnAttachListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.5
                    @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
                    /* renamed from: a */
                    public void mo41930a() {
                    }

                    @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
                    public void onDetachedFromWindow() {
                        AppCompatDelegateImpl.this.m42595r();
                    }
                });
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f253G + ", windowActionBarOverlay: " + this.f254H + ", android:windowIsFloating: " + this.f256J + ", windowActionModeOverlay: " + this.f255I + ", windowNoTitle: " + this.f257K + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    /* renamed from: r */
    public void m42595r() {
        MenuBuilder menuBuilder;
        DecorContentParent decorContentParent = this.f288r;
        if (decorContentParent != null) {
            decorContentParent.mo41921h();
        }
        if (this.f293w != null) {
            this.f282l.getDecorView().removeCallbacks(this.f294x);
            if (this.f293w.isShowing()) {
                try {
                    this.f293w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f293w = null;
        }
        m42594s();
        PanelFeatureState a = m42660a(0, false);
        if (a != null && (menuBuilder = a.f311j) != null) {
            menuBuilder.close();
        }
    }

    /* renamed from: s */
    public void m42594s() {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f295y;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.m39536a();
        }
    }

    /* renamed from: t */
    public final void m42593t() {
        if (!this.f247A) {
            this.f248B = m42596q();
            CharSequence w = m42590w();
            if (!TextUtils.isEmpty(w)) {
                DecorContentParent decorContentParent = this.f288r;
                if (decorContentParent != null) {
                    decorContentParent.setWindowTitle(w);
                } else if (m42668C() != null) {
                    m42668C().mo42512a(w);
                } else {
                    TextView textView = this.f249C;
                    if (textView != null) {
                        textView.setText(w);
                    }
                }
            }
            m42599n();
            m42648a(this.f248B);
            this.f247A = true;
            PanelFeatureState a = m42660a(0, false);
            if (this.f265S) {
                return;
            }
            if (a == null || a.f311j == null) {
                m42608h(108);
            }
        }
    }

    /* renamed from: u */
    public final void m42592u() {
        if (this.f282l == null) {
            Object obj = this.f280j;
            if (obj instanceof Activity) {
                m42646a(((Activity) obj).getWindow());
            }
        }
        if (this.f282l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* renamed from: v */
    public final Context m42591v() {
        ActionBar g = mo42611g();
        Context h = g != null ? g.mo42500h() : null;
        return h == null ? this.f281k : h;
    }

    /* renamed from: w */
    public final CharSequence m42590w() {
        Object obj = this.f280j;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.f287q;
    }

    /* renamed from: x */
    public final Window.Callback m42589x() {
        return this.f282l.getCallback();
    }

    /* renamed from: y */
    public final void m42588y() {
        m42593t();
        if (this.f253G && this.f285o == null) {
            Object obj = this.f280j;
            if (obj instanceof Activity) {
                this.f285o = new WindowDecorActionBar((Activity) obj, this.f254H);
            } else if (obj instanceof Dialog) {
                this.f285o = new WindowDecorActionBar((Dialog) obj);
            }
            ActionBar actionBar = this.f285o;
            if (actionBar != null) {
                actionBar.mo42507c(this.f275ca);
            }
        }
    }

    /* renamed from: z */
    public final boolean m42587z() {
        int i;
        if (!this.f269W && (this.f280j instanceof Activity)) {
            PackageManager packageManager = this.f281k.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    i = 269221888;
                } else {
                    i = Build.VERSION.SDK_INT >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f281k, this.f280j.getClass()), i);
                this.f268V = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                this.f268V = false;
            }
        }
        this.f269W = true;
        return this.f268V;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class ActionMenuPresenterCallback implements MenuPresenter.Callback {
        public ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public boolean mo42120a(@NonNull MenuBuilder menuBuilder) {
            Window.Callback x = AppCompatDelegateImpl.this.m42589x();
            if (x == null) {
                return true;
            }
            x.onMenuOpened(108, menuBuilder);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public void mo42119a(@NonNull MenuBuilder menuBuilder, boolean z) {
            AppCompatDelegateImpl.this.m42626b(menuBuilder);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Api17Impl {
        /* renamed from: a */
        public static void m42583a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i = configuration.densityDpi;
            int i2 = configuration2.densityDpi;
            if (i != i2) {
                configuration3.densityDpi = i2;
            }
        }

        /* renamed from: a */
        public static Context m42584a(@NonNull Context context, @NonNull Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }
    }

    public AppCompatDelegateImpl(Dialog dialog, AppCompatCallback appCompatCallback) {
        this(dialog.getContext(), dialog.getWindow(), appCompatCallback, dialog);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m42614e(int r4, android.view.KeyEvent r5) {
        /*
            r3 = this;
            androidx.appcompat.view.ActionMode r0 = r3.f291u
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r3.m42660a(r4, r0)
            if (r4 != 0) goto L43
            androidx.appcompat.widget.DecorContentParent r4 = r3.f288r
            if (r4 == 0) goto L43
            boolean r4 = r4.mo41929a()
            if (r4 == 0) goto L43
            android.content.Context r4 = r3.f281k
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r4)
            boolean r4 = r4.hasPermanentMenuKey()
            if (r4 != 0) goto L43
            androidx.appcompat.widget.DecorContentParent r4 = r3.f288r
            boolean r4 = r4.mo41924e()
            if (r4 != 0) goto L3c
            boolean r4 = r3.f265S
            if (r4 != 0) goto L63
            boolean r4 = r3.m42628b(r2, r5)
            if (r4 == 0) goto L63
            androidx.appcompat.widget.DecorContentParent r4 = r3.f288r
            boolean r4 = r4.mo41925d()
            goto L6a
        L3c:
            androidx.appcompat.widget.DecorContentParent r4 = r3.f288r
            boolean r4 = r4.mo41926b()
            goto L6a
        L43:
            boolean r4 = r2.f316o
            if (r4 != 0) goto L65
            boolean r4 = r2.f315n
            if (r4 == 0) goto L4c
            goto L65
        L4c:
            boolean r4 = r2.f314m
            if (r4 == 0) goto L63
            boolean r4 = r2.f319r
            if (r4 == 0) goto L5b
            r2.f314m = r1
            boolean r4 = r3.m42628b(r2, r5)
            goto L5c
        L5b:
            r4 = 1
        L5c:
            if (r4 == 0) goto L63
            r3.m42643a(r2, r5)
            r4 = 1
            goto L6a
        L63:
            r4 = 0
            goto L6a
        L65:
            boolean r4 = r2.f316o
            r3.m42642a(r2, r0)
        L6a:
            if (r4 == 0) goto L87
            android.content.Context r5 = r3.f281k
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r0 = "audio"
            java.lang.Object r5 = r5.getSystemService(r0)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L80
            r5.playSoundEffect(r1)
            goto L87
        L80:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r0 = "Couldn't get audio manager"
            android.util.Log.w(r5, r0)
        L87:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m42614e(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class PanelFeatureState {

        /* renamed from: a */
        public int f302a;

        /* renamed from: b */
        public int f303b;

        /* renamed from: c */
        public int f304c;

        /* renamed from: d */
        public int f305d;

        /* renamed from: e */
        public int f306e;

        /* renamed from: f */
        public int f307f;

        /* renamed from: g */
        public ViewGroup f308g;

        /* renamed from: h */
        public View f309h;

        /* renamed from: i */
        public View f310i;

        /* renamed from: j */
        public MenuBuilder f311j;

        /* renamed from: k */
        public ListMenuPresenter f312k;

        /* renamed from: l */
        public Context f313l;

        /* renamed from: m */
        public boolean f314m;

        /* renamed from: n */
        public boolean f315n;

        /* renamed from: o */
        public boolean f316o;

        /* renamed from: p */
        public boolean f317p;

        /* renamed from: q */
        public boolean f318q = false;

        /* renamed from: r */
        public boolean f319r;

        /* renamed from: s */
        public Bundle f320s;

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState.SavedState.1
                @Override // android.os.Parcelable.Creator
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.ClassLoaderCreator
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.m42567a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.m42567a(parcel, null);
                }
            };

            /* renamed from: a */
            public int f321a;

            /* renamed from: b */
            public boolean f322b;

            /* renamed from: c */
            public Bundle f323c;

            /* renamed from: a */
            public static SavedState m42567a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f321a = parcel.readInt();
                boolean z = true;
                if (parcel.readInt() != 1) {
                    z = false;
                }
                savedState.f322b = z;
                if (savedState.f322b) {
                    savedState.f323c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f321a);
                parcel.writeInt(this.f322b ? 1 : 0);
                if (this.f322b) {
                    parcel.writeBundle(this.f323c);
                }
            }
        }

        public PanelFeatureState(int i) {
            this.f302a = i;
        }

        /* renamed from: a */
        public boolean m42571a() {
            if (this.f309h == null) {
                return false;
            }
            return this.f310i != null || this.f312k.m42314c().getCount() > 0;
        }

        /* renamed from: a */
        public void m42570a(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(C0072R.attr.actionBarPopupTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                newTheme.applyStyle(i, true);
            }
            newTheme.resolveAttribute(C0072R.attr.panelMenuListTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                newTheme.applyStyle(i2, true);
            } else {
                newTheme.applyStyle(C0072R.C0079style.Theme_AppCompat_CompactMenu, true);
            }
            androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
            contextThemeWrapper.getTheme().setTo(newTheme);
            this.f313l = contextThemeWrapper;
            TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C0072R.styleable.AppCompatTheme);
            this.f303b = obtainStyledAttributes.getResourceId(C0072R.styleable.AppCompatTheme_panelBackground, 0);
            this.f307f = obtainStyledAttributes.getResourceId(C0072R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m42569a(MenuBuilder menuBuilder) {
            ListMenuPresenter listMenuPresenter;
            MenuBuilder menuBuilder2 = this.f311j;
            if (menuBuilder != menuBuilder2) {
                if (menuBuilder2 != null) {
                    menuBuilder2.m42286b(this.f312k);
                }
                this.f311j = menuBuilder;
                if (menuBuilder != null && (listMenuPresenter = this.f312k) != null) {
                    menuBuilder.m42296a(listMenuPresenter);
                }
            }
        }

        /* renamed from: a */
        public MenuView m42568a(MenuPresenter.Callback callback) {
            if (this.f311j == null) {
                return null;
            }
            if (this.f312k == null) {
                this.f312k = new ListMenuPresenter(this.f313l, C0072R.C0078layout.abc_list_menu_item_layout);
                this.f312k.mo42210a(callback);
                this.f311j.m42296a(this.f312k);
            }
            return this.f312k.m42316a(this.f308g);
        }
    }

    public AppCompatDelegateImpl(Context context, Window window, AppCompatCallback appCompatCallback, Object obj) {
        Integer num;
        AppCompatActivity F;
        this.f295y = null;
        this.f296z = true;
        this.f266T = -100;
        this.f274ba = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.2
            @Override // java.lang.Runnable
            public void run() {
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                if ((appCompatDelegateImpl.f273aa & 1) != 0) {
                    appCompatDelegateImpl.m42610g(0);
                }
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                if ((appCompatDelegateImpl2.f273aa & 4096) != 0) {
                    appCompatDelegateImpl2.m42610g(108);
                }
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f272Z = false;
                appCompatDelegateImpl3.f273aa = 0;
            }
        };
        this.f281k = context;
        this.f284n = appCompatCallback;
        this.f280j = obj;
        if (this.f266T == -100 && (this.f280j instanceof Dialog) && (F = m42665F()) != null) {
            this.f266T = F.getDelegate().mo42616e();
        }
        if (this.f266T == -100 && (num = f241d.get(this.f280j.getClass().getName())) != null) {
            this.f266T = num.intValue();
            f241d.remove(this.f280j.getClass().getName());
        }
        if (window != null) {
            m42646a(window);
        }
        AppCompatDrawableManager.m42053c();
    }

    /* renamed from: g */
    public void m42610g(int i) {
        PanelFeatureState a;
        PanelFeatureState a2 = m42660a(i, true);
        if (a2.f311j != null) {
            Bundle bundle = new Bundle();
            a2.f311j.m42274e(bundle);
            if (bundle.size() > 0) {
                a2.f320s = bundle;
            }
            a2.f311j.m42261s();
            a2.f311j.clear();
        }
        a2.f319r = true;
        a2.f318q = true;
        if ((i == 108 || i == 0) && this.f288r != null && (a = m42660a(0, false)) != null) {
            a.f314m = false;
            m42628b(a, (KeyEvent) null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: i */
    public void mo42607i() {
        ActionBar g = mo42611g();
        if (g == null || !g.mo42533j()) {
            m42608h(0);
        }
    }

    /* renamed from: k */
    public final int m42602k(int i) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class AppCompatWindowCallback extends WindowCallbackWrapper {
        public AppCompatWindowCallback(Window.Callback callback) {
            super(callback);
        }

        /* renamed from: a */
        public final android.view.ActionMode m42579a(ActionMode.Callback callback) {
            SupportActionModeWrapper.CallbackWrapper callbackWrapper = new SupportActionModeWrapper.CallbackWrapper(AppCompatDelegateImpl.this.f281k, callback);
            androidx.appcompat.view.ActionMode a = AppCompatDelegateImpl.this.mo42641a(callbackWrapper);
            if (a != null) {
                return callbackWrapper.m42368b(a);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m42653a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m42623c(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof MenuBuilder)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.m42606i(i);
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            AppCompatDelegateImpl.this.m42604j(i);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            MenuBuilder menuBuilder = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
            if (i == 0 && menuBuilder == null) {
                return false;
            }
            if (menuBuilder != null) {
                menuBuilder.m42277d(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (menuBuilder != null) {
                menuBuilder.m42277d(false);
            }
            return onPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            MenuBuilder menuBuilder;
            PanelFeatureState a = AppCompatDelegateImpl.this.m42660a(0, true);
            if (a == null || (menuBuilder = a.f311j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, menuBuilder, i);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            if (AppCompatDelegateImpl.this.m42670A()) {
                return m42579a(callback);
            }
            return super.onWindowStartingActionMode(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (!AppCompatDelegateImpl.this.m42670A() || i != 0) {
                return super.onWindowStartingActionMode(callback, i);
            }
            return m42579a(callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class PanelMenuPresenterCallback implements MenuPresenter.Callback {
        public PanelMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public void mo42119a(@NonNull MenuBuilder menuBuilder, boolean z) {
            MenuBuilder m = menuBuilder.mo42199m();
            boolean z2 = m != menuBuilder;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                menuBuilder = m;
            }
            PanelFeatureState a = appCompatDelegateImpl.m42652a((Menu) menuBuilder);
            if (a == null) {
                return;
            }
            if (z2) {
                AppCompatDelegateImpl.this.m42661a(a.f302a, a, m);
                AppCompatDelegateImpl.this.m42642a(a, true);
                return;
            }
            AppCompatDelegateImpl.this.m42642a(a, z);
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public boolean mo42120a(@NonNull MenuBuilder menuBuilder) {
            Window.Callback x;
            if (menuBuilder != menuBuilder.mo42199m()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f253G || (x = appCompatDelegateImpl.m42589x()) == null || AppCompatDelegateImpl.this.f265S) {
                return true;
            }
            x.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    /* renamed from: c */
    public boolean m42623c(int i, KeyEvent keyEvent) {
        ActionBar g = mo42611g();
        if (g != null && g.mo42517a(i, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f260N;
        if (panelFeatureState == null || !m42644a(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            if (this.f260N == null) {
                PanelFeatureState a = m42660a(0, true);
                m42628b(a, keyEvent);
                boolean a2 = m42644a(a, keyEvent.getKeyCode(), keyEvent, 1);
                a.f314m = false;
                if (a2) {
                    return true;
                }
            }
            return false;
        }
        PanelFeatureState panelFeatureState2 = this.f260N;
        if (panelFeatureState2 != null) {
            panelFeatureState2.f315n = true;
        }
        return true;
    }

    /* renamed from: f */
    public void m42612f(int i) {
        m42642a(m42660a(i, true), true);
    }

    /* renamed from: h */
    public final void m42608h(int i) {
        this.f273aa = (1 << i) | this.f273aa;
        if (!this.f272Z) {
            ViewCompat.m39631a(this.f282l.getDecorView(), this.f274ba);
            this.f272Z = true;
        }
    }

    /* renamed from: d */
    public final AutoNightModeManager m42617d(@NonNull Context context) {
        if (this.f270X == null) {
            this.f270X = new AutoTimeNightModeManager(TwilightManager.m42524a(context));
        }
        return this.f270X;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo42640a(Toolbar toolbar) {
        if (this.f280j instanceof Activity) {
            ActionBar g = mo42611g();
            if (!(g instanceof WindowDecorActionBar)) {
                this.f286p = null;
                if (g != null) {
                    g.mo42532k();
                }
                if (toolbar != null) {
                    ToolbarActionBar toolbarActionBar = new ToolbarActionBar(toolbar, m42590w(), this.f283m);
                    this.f285o = toolbarActionBar;
                    this.f282l.setCallback(toolbarActionBar.m42529o());
                } else {
                    this.f285o = null;
                    this.f282l.setCallback(this.f283m);
                }
                mo42607i();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: d */
    public final ActionBarDrawerToggle.Delegate mo42619d() {
        return new ActionBarDrawableToggleImpl();
    }

    /* renamed from: j */
    public void m42604j(int i) {
        if (i == 108) {
            ActionBar g = mo42611g();
            if (g != null) {
                g.mo42508b(false);
            }
        } else if (i == 0) {
            PanelFeatureState a = m42660a(i, true);
            if (a.f316o) {
                m42642a(a, false);
            }
        }
    }

    /* renamed from: c */
    public final boolean m42620c(PanelFeatureState panelFeatureState) {
        Context context = this.f281k;
        int i = panelFeatureState.f302a;
        if ((i == 0 || i == 108) && this.f288r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(C0072R.attr.actionBarTheme, typedValue, true);
            Resources.Theme theme2 = null;
            if (typedValue.resourceId != 0) {
                theme2 = context.getResources().newTheme();
                theme2.setTo(theme);
                theme2.applyStyle(typedValue.resourceId, true);
                theme2.resolveAttribute(C0072R.attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(C0072R.attr.actionBarWidgetTheme, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (theme2 == null) {
                    theme2 = context.getResources().newTheme();
                    theme2.setTo(theme);
                }
                theme2.applyStyle(typedValue.resourceId, true);
            }
            if (theme2 != null) {
                androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
                contextThemeWrapper.getTheme().setTo(theme2);
                context = contextThemeWrapper;
            }
        }
        MenuBuilder menuBuilder = new MenuBuilder(context);
        menuBuilder.mo42204a(this);
        panelFeatureState.m42569a(menuBuilder);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @Nullable
    /* renamed from: a */
    public <T extends View> T mo42663a(@IdRes int i) {
        m42593t();
        return (T) this.f282l.findViewById(i);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: e */
    public int mo42616e() {
        return this.f266T;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo42656a(Configuration configuration) {
        ActionBar g;
        if (this.f253G && this.f247A && (g = mo42611g()) != null) {
            g.mo42516a(configuration);
        }
        AppCompatDrawableManager.m42055b().m42059a(this.f281k);
        m42637a(false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: b */
    public void mo42632b(Bundle bundle) {
        m42593t();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: b */
    public void mo42630b(View view, ViewGroup.LayoutParams layoutParams) {
        m42593t();
        ViewGroup viewGroup = (ViewGroup) this.f248B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f283m.m42345a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo42651a(View view) {
        m42593t();
        ViewGroup viewGroup = (ViewGroup) this.f248B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f283m.m42345a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: b */
    public boolean mo42636b(int i) {
        int k = m42602k(i);
        if (this.f257K && k == 108) {
            return false;
        }
        if (this.f253G && k == 1) {
            this.f253G = false;
        }
        if (k == 1) {
            m42666E();
            this.f257K = true;
            return true;
        } else if (k == 2) {
            m42666E();
            this.f251E = true;
            return true;
        } else if (k == 5) {
            m42666E();
            this.f252F = true;
            return true;
        } else if (k == 10) {
            m42666E();
            this.f255I = true;
            return true;
        } else if (k == 108) {
            m42666E();
            this.f253G = true;
            return true;
        } else if (k != 109) {
            return this.f282l.requestFeature(k);
        } else {
            m42666E();
            this.f254H = true;
            return true;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public void mo42650a(View view, ViewGroup.LayoutParams layoutParams) {
        m42593t();
        ((ViewGroup) this.f248B.findViewById(16908290)).addView(view, layoutParams);
        this.f283m.m42345a().onContentChanged();
    }

    /* renamed from: c */
    public final AutoNightModeManager m42622c(@NonNull Context context) {
        if (this.f271Y == null) {
            this.f271Y = new AutoBatteryNightModeManager(context);
        }
        return this.f271Y;
    }

    /* renamed from: a */
    public final void m42646a(@NonNull Window window) {
        if (this.f282l == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof AppCompatWindowCallback)) {
                this.f283m = new AppCompatWindowCallback(callback);
                window.setCallback(this.f283m);
                TintTypedArray a = TintTypedArray.m41680a(this.f281k, (AttributeSet) null, f243f);
                Drawable c = a.m41674c(0);
                if (c != null) {
                    window.setBackgroundDrawable(c);
                }
                a.m41678b();
                this.f282l = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.appcompat.view.ActionMode m42627b(@androidx.annotation.NonNull androidx.appcompat.view.ActionMode.Callback r8) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m42627b(androidx.appcompat.view.ActionMode$Callback):androidx.appcompat.view.ActionMode");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public final void mo42638a(CharSequence charSequence) {
        this.f287q = charSequence;
        DecorContentParent decorContentParent = this.f288r;
        if (decorContentParent != null) {
            decorContentParent.setWindowTitle(charSequence);
        } else if (m42668C() != null) {
            m42668C().mo42512a(charSequence);
        } else {
            TextView textView = this.f249C;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* renamed from: a */
    public boolean mo20409a(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
        PanelFeatureState a;
        Window.Callback x = m42589x();
        if (x == null || this.f265S || (a = m42652a((Menu) menuBuilder.mo42199m())) == null) {
            return false;
        }
        return x.onMenuItemSelected(a.f302a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* renamed from: a */
    public void mo20410a(@NonNull MenuBuilder menuBuilder) {
        m42625b(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public androidx.appcompat.view.ActionMode mo42641a(@NonNull ActionMode.Callback callback) {
        AppCompatCallback appCompatCallback;
        if (callback != null) {
            androidx.appcompat.view.ActionMode actionMode = this.f291u;
            if (actionMode != null) {
                actionMode.mo42386a();
            }
            ActionModeCallbackWrapperV9 actionModeCallbackWrapperV9 = new ActionModeCallbackWrapperV9(callback);
            ActionBar g = mo42611g();
            if (g != null) {
                this.f291u = g.mo42513a(actionModeCallbackWrapperV9);
                androidx.appcompat.view.ActionMode actionMode2 = this.f291u;
                if (!(actionMode2 == null || (appCompatCallback = this.f284n) == null)) {
                    appCompatCallback.onSupportActionModeStarted(actionMode2);
                }
            }
            if (this.f291u == null) {
                this.f291u = m42627b(actionModeCallbackWrapperV9);
            }
            return this.f291u;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    /* renamed from: a */
    public boolean m42653a(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f280j;
        boolean z = true;
        if (((obj instanceof KeyEventDispatcher.Component) || (obj instanceof AppCompatDialog)) && (decorView = this.f282l.getDecorView()) != null && KeyEventDispatcher.m39728a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f283m.m42345a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z = false;
        }
        return z ? m42662a(keyCode, keyEvent) : m42618d(keyCode, keyEvent);
    }

    /* renamed from: a */
    public boolean m42662a(int i, KeyEvent keyEvent) {
        boolean z = true;
        if (i == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z = false;
            }
            this.f261O = z;
        } else if (i == 82) {
            m42635b(0, keyEvent);
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public View m42649a(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z;
        boolean z2 = false;
        if (this.f278fa == null) {
            String string = this.f281k.obtainStyledAttributes(C0072R.styleable.AppCompatTheme).getString(C0072R.styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.f278fa = new AppCompatViewInflater();
            } else {
                try {
                    this.f278fa = (AppCompatViewInflater) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f278fa = new AppCompatViewInflater();
                }
            }
        }
        if (f242e) {
            if (this.f279ga == null) {
                this.f279ga = new LayoutIncludeDetector();
            }
            if (this.f279ga.m42545a(attributeSet)) {
                z = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    z2 = m42647a((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    z2 = true;
                }
                z = z2;
            }
        } else {
            z = false;
        }
        return this.f278fa.m42557a(view, str, context, attributeSet, z, f242e, true, VectorEnabledTintResources.m41573b());
    }

    /* renamed from: a */
    public final boolean m42647a(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f282l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ViewCompat.m39667J((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m42629b(PanelFeatureState panelFeatureState) {
        panelFeatureState.m42570a(m42591v());
        panelFeatureState.f308g = new ListMenuDecorView(panelFeatureState.f313l);
        panelFeatureState.f304c = 81;
        return true;
    }

    /* renamed from: a */
    public final void m42643a(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (!panelFeatureState.f316o && !this.f265S) {
            if (panelFeatureState.f302a == 0) {
                if ((this.f281k.getResources().getConfiguration().screenLayout & 15) == 4) {
                    return;
                }
            }
            Window.Callback x = m42589x();
            if (x == null || x.onMenuOpened(panelFeatureState.f302a, panelFeatureState.f311j)) {
                WindowManager windowManager = (WindowManager) this.f281k.getSystemService("window");
                if (windowManager != null && m42628b(panelFeatureState, keyEvent)) {
                    if (panelFeatureState.f308g == null || panelFeatureState.f318q) {
                        ViewGroup viewGroup = panelFeatureState.f308g;
                        if (viewGroup == null) {
                            if (!m42629b(panelFeatureState) || panelFeatureState.f308g == null) {
                                return;
                            }
                        } else if (panelFeatureState.f318q && viewGroup.getChildCount() > 0) {
                            panelFeatureState.f308g.removeAllViews();
                        }
                        if (!m42645a(panelFeatureState) || !panelFeatureState.m42571a()) {
                            panelFeatureState.f318q = true;
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams2 = panelFeatureState.f309h.getLayoutParams();
                        if (layoutParams2 == null) {
                            layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                        }
                        panelFeatureState.f308g.setBackgroundResource(panelFeatureState.f303b);
                        ViewParent parent = panelFeatureState.f309h.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(panelFeatureState.f309h);
                        }
                        panelFeatureState.f308g.addView(panelFeatureState.f309h, layoutParams2);
                        if (!panelFeatureState.f309h.hasFocus()) {
                            panelFeatureState.f309h.requestFocus();
                        }
                    } else {
                        View view = panelFeatureState.f310i;
                        if (!(view == null || (layoutParams = view.getLayoutParams()) == null || layoutParams.width != -1)) {
                            i = -1;
                            panelFeatureState.f315n = false;
                            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f305d, panelFeatureState.f306e, AidConstants.EVENT_REQUEST_FAILED, 8519680, -3);
                            layoutParams3.gravity = panelFeatureState.f304c;
                            layoutParams3.windowAnimations = panelFeatureState.f307f;
                            windowManager.addView(panelFeatureState.f308g, layoutParams3);
                            panelFeatureState.f316o = true;
                            return;
                        }
                    }
                    i = -2;
                    panelFeatureState.f315n = false;
                    WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f305d, panelFeatureState.f306e, AidConstants.EVENT_REQUEST_FAILED, 8519680, -3);
                    layoutParams32.gravity = panelFeatureState.f304c;
                    layoutParams32.windowAnimations = panelFeatureState.f307f;
                    windowManager.addView(panelFeatureState.f308g, layoutParams32);
                    panelFeatureState.f316o = true;
                    return;
                }
                return;
            }
            m42642a(panelFeatureState, true);
        }
    }

    /* renamed from: b */
    public final void m42625b(boolean z) {
        DecorContentParent decorContentParent = this.f288r;
        if (decorContentParent == null || !decorContentParent.mo41929a() || (ViewConfiguration.get(this.f281k).hasPermanentMenuKey() && !this.f288r.mo41922g())) {
            PanelFeatureState a = m42660a(0, true);
            a.f318q = true;
            m42642a(a, false);
            m42643a(a, (KeyEvent) null);
            return;
        }
        Window.Callback x = m42589x();
        if (this.f288r.mo41924e() && z) {
            this.f288r.mo41926b();
            if (!this.f265S) {
                x.onPanelClosed(108, m42660a(0, true).f311j);
            }
        } else if (x != null && !this.f265S) {
            if (this.f272Z && (this.f273aa & 1) != 0) {
                this.f282l.getDecorView().removeCallbacks(this.f274ba);
                this.f274ba.run();
            }
            PanelFeatureState a2 = m42660a(0, true);
            MenuBuilder menuBuilder = a2.f311j;
            if (menuBuilder != null && !a2.f319r && x.onPreparePanel(0, a2.f310i, menuBuilder)) {
                x.onMenuOpened(108, a2.f311j);
                this.f288r.mo41925d();
            }
        }
    }

    /* renamed from: b */
    public final boolean m42628b(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        DecorContentParent decorContentParent;
        DecorContentParent decorContentParent2;
        DecorContentParent decorContentParent3;
        if (this.f265S) {
            return false;
        }
        if (panelFeatureState.f314m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f260N;
        if (!(panelFeatureState2 == null || panelFeatureState2 == panelFeatureState)) {
            m42642a(panelFeatureState2, false);
        }
        Window.Callback x = m42589x();
        if (x != null) {
            panelFeatureState.f310i = x.onCreatePanelView(panelFeatureState.f302a);
        }
        int i = panelFeatureState.f302a;
        boolean z = i == 0 || i == 108;
        if (z && (decorContentParent3 = this.f288r) != null) {
            decorContentParent3.mo41923f();
        }
        if (panelFeatureState.f310i == null && (!z || !(m42668C() instanceof ToolbarActionBar))) {
            if (panelFeatureState.f311j == null || panelFeatureState.f319r) {
                if (panelFeatureState.f311j == null && (!m42620c(panelFeatureState) || panelFeatureState.f311j == null)) {
                    return false;
                }
                if (z && this.f288r != null) {
                    if (this.f289s == null) {
                        this.f289s = new ActionMenuPresenterCallback();
                    }
                    this.f288r.mo41927a(panelFeatureState.f311j, this.f289s);
                }
                panelFeatureState.f311j.m42261s();
                if (!x.onCreatePanelMenu(panelFeatureState.f302a, panelFeatureState.f311j)) {
                    panelFeatureState.m42569a((MenuBuilder) null);
                    if (z && (decorContentParent2 = this.f288r) != null) {
                        decorContentParent2.mo41927a(null, this.f289s);
                    }
                    return false;
                }
                panelFeatureState.f319r = false;
            }
            panelFeatureState.f311j.m42261s();
            Bundle bundle = panelFeatureState.f320s;
            if (bundle != null) {
                panelFeatureState.f311j.m42282c(bundle);
                panelFeatureState.f320s = null;
            }
            if (!x.onPreparePanel(0, panelFeatureState.f310i, panelFeatureState.f311j)) {
                if (z && (decorContentParent = this.f288r) != null) {
                    decorContentParent.mo41927a(null, this.f289s);
                }
                panelFeatureState.f311j.m42262r();
                return false;
            }
            panelFeatureState.f317p = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f311j.setQwertyMode(panelFeatureState.f317p);
            panelFeatureState.f311j.m42262r();
        }
        panelFeatureState.f314m = true;
        panelFeatureState.f315n = false;
        this.f260N = panelFeatureState;
        return true;
    }

    /* renamed from: a */
    public final boolean m42645a(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f310i;
        if (view != null) {
            panelFeatureState.f309h = view;
            return true;
        } else if (panelFeatureState.f311j == null) {
            return false;
        } else {
            if (this.f290t == null) {
                this.f290t = new PanelMenuPresenterCallback();
            }
            panelFeatureState.f309h = (View) panelFeatureState.m42568a(this.f290t);
            return panelFeatureState.f309h != null;
        }
    }

    /* renamed from: a */
    public void m42642a(PanelFeatureState panelFeatureState, boolean z) {
        ViewGroup viewGroup;
        DecorContentParent decorContentParent;
        if (!z || panelFeatureState.f302a != 0 || (decorContentParent = this.f288r) == null || !decorContentParent.mo41924e()) {
            WindowManager windowManager = (WindowManager) this.f281k.getSystemService("window");
            if (!(windowManager == null || !panelFeatureState.f316o || (viewGroup = panelFeatureState.f308g) == null)) {
                windowManager.removeView(viewGroup);
                if (z) {
                    m42661a(panelFeatureState.f302a, panelFeatureState, (Menu) null);
                }
            }
            panelFeatureState.f314m = false;
            panelFeatureState.f315n = false;
            panelFeatureState.f316o = false;
            panelFeatureState.f309h = null;
            panelFeatureState.f318q = true;
            if (this.f260N == panelFeatureState) {
                this.f260N = null;
                return;
            }
            return;
        }
        m42626b(panelFeatureState.f311j);
    }

    /* renamed from: a */
    public void m42661a(int i, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f259M;
                if (i < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f311j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f316o) && !this.f265S) {
            this.f283m.m42345a().onPanelClosed(i, menu);
        }
    }

    /* renamed from: a */
    public PanelFeatureState m42652a(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f259M;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i = 0; i < length; i++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
            if (panelFeatureState != null && panelFeatureState.f311j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m42626b(@NonNull MenuBuilder menuBuilder) {
        if (!this.f258L) {
            this.f258L = true;
            this.f288r.mo41921h();
            Window.Callback x = m42589x();
            if (x != null && !this.f265S) {
                x.onPanelClosed(108, menuBuilder);
            }
            this.f258L = false;
        }
    }

    /* renamed from: a */
    public PanelFeatureState m42660a(int i, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.f259M;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f259M = panelFeatureStateArr2;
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

    /* renamed from: b */
    public final boolean m42635b(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState a = m42660a(i, true);
        if (!a.f316o) {
            return m42628b(a, keyEvent);
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m42644a(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent, int i2) {
        MenuBuilder menuBuilder;
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f314m || m42628b(panelFeatureState, keyEvent)) && (menuBuilder = panelFeatureState.f311j) != null) {
            z = menuBuilder.performShortcut(i, keyEvent, i2);
        }
        if (z && (i2 & 1) == 0 && this.f288r == null) {
            m42642a(panelFeatureState, true);
        }
        return z;
    }

    /* renamed from: b */
    public final void m42631b(View view) {
        int i;
        if ((ViewCompat.m39673D(view) & 8192) != 0) {
            i = ContextCompat.m40149a(this.f281k, C0072R.C0074color.abc_decor_view_status_guard_light);
        } else {
            i = ContextCompat.m40149a(this.f281k, C0072R.C0074color.abc_decor_view_status_guard);
        }
        view.setBackgroundColor(i);
    }

    /* renamed from: a */
    public final int m42639a(@Nullable WindowInsetsCompat windowInsetsCompat, @Nullable Rect rect) {
        int i;
        boolean z;
        boolean z2;
        int i2 = 0;
        if (windowInsetsCompat != null) {
            i = windowInsetsCompat.m39481j();
        } else {
            i = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f292v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f292v.getLayoutParams();
            z = true;
            if (this.f292v.isShown()) {
                if (this.f276da == null) {
                    this.f276da = new Rect();
                    this.f277ea = new Rect();
                }
                Rect rect2 = this.f276da;
                Rect rect3 = this.f277ea;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.m39483h(), windowInsetsCompat.m39481j(), windowInsetsCompat.m39482i(), windowInsetsCompat.m39484g());
                }
                ViewUtils.m41569a(this.f248B, rect2, rect3);
                int i3 = rect2.top;
                int i4 = rect2.left;
                int i5 = rect2.right;
                WindowInsetsCompat z3 = ViewCompat.m39583z(this.f248B);
                int h = z3 == null ? 0 : z3.m39483h();
                int i6 = z3 == null ? 0 : z3.m39482i();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z2 = true;
                }
                if (i3 <= 0 || this.f250D != null) {
                    View view = this.f250D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (!(marginLayoutParams2.height == marginLayoutParams.topMargin && marginLayoutParams2.leftMargin == h && marginLayoutParams2.rightMargin == i6)) {
                            marginLayoutParams2.height = marginLayoutParams.topMargin;
                            marginLayoutParams2.leftMargin = h;
                            marginLayoutParams2.rightMargin = i6;
                            this.f250D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    this.f250D = new View(this.f281k);
                    this.f250D.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = h;
                    layoutParams.rightMargin = i6;
                    this.f248B.addView(this.f250D, -1, layoutParams);
                }
                if (this.f250D == null) {
                    z = false;
                }
                if (z && this.f250D.getVisibility() != 0) {
                    m42631b(this.f250D);
                }
                if (!this.f255I && z) {
                    i = 0;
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
                this.f292v.setLayoutParams(marginLayoutParams);
            }
        }
        View view2 = this.f250D;
        if (view2 != null) {
            if (!z) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m42634b(int r7, boolean r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.f281k
            r1 = 0
            android.content.res.Configuration r0 = r6.m42657a(r0, r7, r1)
            boolean r2 = r6.m42587z()
            android.content.Context r3 = r6.f281k
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.uiMode
            r3 = r3 & 48
            int r0 = r0.uiMode
            r0 = r0 & 48
            r4 = 1
            if (r3 == r0) goto L47
            if (r8 == 0) goto L47
            if (r2 != 0) goto L47
            boolean r8 = r6.f262P
            if (r8 == 0) goto L47
            boolean r8 = androidx.appcompat.app.AppCompatDelegateImpl.f244g
            if (r8 != 0) goto L30
            boolean r8 = r6.f263Q
            if (r8 == 0) goto L47
        L30:
            java.lang.Object r8 = r6.f280j
            boolean r5 = r8 instanceof android.app.Activity
            if (r5 == 0) goto L47
            android.app.Activity r8 = (android.app.Activity) r8
            boolean r8 = r8.isChild()
            if (r8 != 0) goto L47
            java.lang.Object r8 = r6.f280j
            android.app.Activity r8 = (android.app.Activity) r8
            androidx.core.app.ActivityCompat.m40343d(r8)
            r8 = 1
            goto L48
        L47:
            r8 = 0
        L48:
            if (r8 != 0) goto L50
            if (r3 == r0) goto L50
            r6.m42659a(r0, r2, r1)
            r8 = 1
        L50:
            if (r8 == 0) goto L5d
            java.lang.Object r0 = r6.f280j
            boolean r1 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r1 == 0) goto L5d
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            r0.m42683a(r7)
        L5d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m42634b(int, boolean):boolean");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: a */
    public boolean mo42664a() {
        return m42637a(true);
    }

    /* renamed from: a */
    public final boolean m42637a(boolean z) {
        if (this.f265S) {
            return false;
        }
        int o = m42598o();
        boolean b = m42634b(m42658a(this.f281k, o), z);
        if (o == 0) {
            m42617d(this.f281k).m42577e();
        } else {
            AutoNightModeManager autoNightModeManager = this.f270X;
            if (autoNightModeManager != null) {
                autoNightModeManager.m42578a();
            }
        }
        if (o == 3) {
            m42622c(this.f281k).m42577e();
        } else {
            AutoNightModeManager autoNightModeManager2 = this.f271Y;
            if (autoNightModeManager2 != null) {
                autoNightModeManager2.m42578a();
            }
        }
        return b;
    }

    /* renamed from: a */
    public int m42658a(@NonNull Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i != 0) {
                if (!(i == 1 || i == 2)) {
                    if (i == 3) {
                        return m42622c(context).mo42575c();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                return m42617d(context).mo42575c();
            } else {
                return -1;
            }
        }
        return i;
    }

    @NonNull
    /* renamed from: a */
    public final Configuration m42657a(@NonNull Context context, int i, @Nullable Configuration configuration) {
        int i2;
        if (i != 1) {
            i2 = i != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i2 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* renamed from: a */
    public final void m42659a(int i, boolean z, @Nullable Configuration configuration) {
        Resources resources = this.f281k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            ResourcesFlusher.m42541a(resources);
        }
        int i2 = this.f267U;
        if (i2 != 0) {
            this.f281k.setTheme(i2);
            if (Build.VERSION.SDK_INT >= 23) {
                this.f281k.getTheme().applyStyle(this.f267U, true);
            }
        }
        if (z) {
            Object obj = this.f280j;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof LifecycleOwner) {
                    if (((LifecycleOwner) activity).getLifecycle().mo38246a().m38247a(Lifecycle.State.STARTED)) {
                        activity.onConfigurationChanged(configuration2);
                    }
                } else if (this.f264R) {
                    activity.onConfigurationChanged(configuration2);
                }
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static Configuration m42655a(@NonNull Configuration configuration, @Nullable Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (!(configuration2 == null || configuration.diff(configuration2) == 0)) {
            float f = configuration.fontScale;
            float f2 = configuration2.fontScale;
            if (f != f2) {
                configuration3.fontScale = f2;
            }
            int i = configuration.mcc;
            int i2 = configuration2.mcc;
            if (i != i2) {
                configuration3.mcc = i2;
            }
            int i3 = configuration.mnc;
            int i4 = configuration2.mnc;
            if (i3 != i4) {
                configuration3.mnc = i4;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Api24Impl.m42581a(configuration, configuration2, configuration3);
            } else if (!ObjectsCompat.m39792a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i5 = configuration.touchscreen;
            int i6 = configuration2.touchscreen;
            if (i5 != i6) {
                configuration3.touchscreen = i6;
            }
            int i7 = configuration.keyboard;
            int i8 = configuration2.keyboard;
            if (i7 != i8) {
                configuration3.keyboard = i8;
            }
            int i9 = configuration.keyboardHidden;
            int i10 = configuration2.keyboardHidden;
            if (i9 != i10) {
                configuration3.keyboardHidden = i10;
            }
            int i11 = configuration.navigation;
            int i12 = configuration2.navigation;
            if (i11 != i12) {
                configuration3.navigation = i12;
            }
            int i13 = configuration.navigationHidden;
            int i14 = configuration2.navigationHidden;
            if (i13 != i14) {
                configuration3.navigationHidden = i14;
            }
            int i15 = configuration.orientation;
            int i16 = configuration2.orientation;
            if (i15 != i16) {
                configuration3.orientation = i16;
            }
            int i17 = configuration.screenLayout & 15;
            int i18 = configuration2.screenLayout;
            if (i17 != (i18 & 15)) {
                configuration3.screenLayout |= i18 & 15;
            }
            int i19 = configuration.screenLayout & 192;
            int i20 = configuration2.screenLayout;
            if (i19 != (i20 & 192)) {
                configuration3.screenLayout |= i20 & 192;
            }
            int i21 = configuration.screenLayout & 48;
            int i22 = configuration2.screenLayout;
            if (i21 != (i22 & 48)) {
                configuration3.screenLayout |= i22 & 48;
            }
            int i23 = configuration.screenLayout & 768;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 768)) {
                configuration3.screenLayout |= i24 & 768;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                Api26Impl.m42580a(configuration, configuration2, configuration3);
            }
            int i25 = configuration.uiMode & 15;
            int i26 = configuration2.uiMode;
            if (i25 != (i26 & 15)) {
                configuration3.uiMode |= i26 & 15;
            }
            int i27 = configuration.uiMode & 48;
            int i28 = configuration2.uiMode;
            if (i27 != (i28 & 48)) {
                configuration3.uiMode |= i28 & 48;
            }
            int i29 = configuration.screenWidthDp;
            int i30 = configuration2.screenWidthDp;
            if (i29 != i30) {
                configuration3.screenWidthDp = i30;
            }
            int i31 = configuration.screenHeightDp;
            int i32 = configuration2.screenHeightDp;
            if (i31 != i32) {
                configuration3.screenHeightDp = i32;
            }
            int i33 = configuration.smallestScreenWidthDp;
            int i34 = configuration2.smallestScreenWidthDp;
            if (i33 != i34) {
                configuration3.smallestScreenWidthDp = i34;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                Api17Impl.m42583a(configuration, configuration2, configuration3);
            }
        }
        return configuration3;
    }
}

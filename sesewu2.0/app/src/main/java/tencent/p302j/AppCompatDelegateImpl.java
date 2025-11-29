package tencent.p302j;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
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
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p179f0.ContextCompat;
import tencent.p271i.C2348b;
import tencent.p333k.AppCompatResources;
import tencent.p426n.ContextThemeWrapper;
import tencent.p426n.SupportMenuInflater;
import tencent.p426n.WindowCallbackWrapper;
import tencent.p457o.ListMenuPresenter;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuPresenter;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.ViewPropertyAnimatorCompat;
import tencent.p458o0.ViewPropertyAnimatorListenerAdapter;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p488p.AppCompatDrawableManager;
import tencent.p488p.C4242o0;
import tencent.p488p.DecorContentParent;
import tencent.p488p.ResourceManagerInternal;
import tencent.p488p.TintTypedArray;
import tencent.p583s1.outline;
import tencent.p643u.LongSparseArray;
import tencent.p643u.SimpleArrayMap;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.j.i */
/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.AbstractC3572a, LayoutInflater.Factory2 {

    /* renamed from: i0 */
    public static final SimpleArrayMap<String, Integer> f11010i0 = new SimpleArrayMap<>();

    /* renamed from: j0 */
    public static final int[] f11011j0 = {16842836};

    /* renamed from: k0 */
    public static final boolean f11012k0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: l0 */
    public static final boolean f11013l0 = true;

    /* renamed from: A */
    public boolean f11014A;

    /* renamed from: B */
    public boolean f11015B;

    /* renamed from: C */
    public boolean f11016C;

    /* renamed from: D */
    public boolean f11017D;

    /* renamed from: O */
    public C2512i[] f11018O;

    /* renamed from: P */
    public C2512i f11019P;

    /* renamed from: Q */
    public boolean f11020Q;

    /* renamed from: R */
    public boolean f11021R;

    /* renamed from: S */
    public boolean f11022S;

    /* renamed from: T */
    public boolean f11023T;

    /* renamed from: U */
    public boolean f11024U;

    /* renamed from: V */
    public int f11025V;

    /* renamed from: W */
    public int f11026W;

    /* renamed from: X */
    public boolean f11027X;

    /* renamed from: Y */
    public boolean f11028Y;

    /* renamed from: Z */
    public AbstractC2508f f11029Z;

    /* renamed from: a0 */
    public AbstractC2508f f11030a0;

    /* renamed from: b0 */
    public boolean f11031b0;

    /* renamed from: c */
    public final Object f11032c;

    /* renamed from: c0 */
    public int f11033c0;

    /* renamed from: d */
    public final Context f11034d;

    /* renamed from: e */
    public Window f11036e;

    /* renamed from: e0 */
    public boolean f11037e0;

    /* renamed from: f */
    public C2506d f11038f;

    /* renamed from: f0 */
    public Rect f11039f0;

    /* renamed from: g */
    public final AppCompatCallback f11040g;

    /* renamed from: g0 */
    public Rect f11041g0;

    /* renamed from: h */
    public ActionBar f11042h;

    /* renamed from: h0 */
    public AppCompatViewInflater f11043h0;

    /* renamed from: i */
    public MenuInflater f11044i;

    /* renamed from: j */
    public CharSequence f11045j;

    /* renamed from: k */
    public DecorContentParent f11046k;

    /* renamed from: l */
    public C2503b f11047l;

    /* renamed from: m */
    public C2513j f11048m;

    /* renamed from: n */
    public ActionMode f11049n;

    /* renamed from: o */
    public ActionBarContextView f11050o;

    /* renamed from: p */
    public PopupWindow f11051p;

    /* renamed from: q */
    public Runnable f11052q;

    /* renamed from: s */
    public boolean f11054s;

    /* renamed from: t */
    public ViewGroup f11055t;

    /* renamed from: u */
    public TextView f11056u;

    /* renamed from: v */
    public View f11057v;

    /* renamed from: w */
    public boolean f11058w;

    /* renamed from: x */
    public boolean f11059x;

    /* renamed from: y */
    public boolean f11060y;

    /* renamed from: z */
    public boolean f11061z;

    /* renamed from: r */
    public ViewPropertyAnimatorCompat f11053r = null;

    /* renamed from: d0 */
    public final Runnable f11035d0 = new RunnableC2502a();

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$a */
    /* loaded from: classes.dex */
    public class RunnableC2502a implements Runnable {
        public RunnableC2502a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl iVar = AppCompatDelegateImpl.this;
            if ((iVar.f11033c0 & 1) != 0) {
                iVar.m8043I(0);
            }
            AppCompatDelegateImpl iVar2 = AppCompatDelegateImpl.this;
            if ((iVar2.f11033c0 & RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT) != 0) {
                iVar2.m8043I(108);
            }
            AppCompatDelegateImpl iVar3 = AppCompatDelegateImpl.this;
            iVar3.f11031b0 = false;
            iVar3.f11033c0 = 0;
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$b */
    /* loaded from: classes.dex */
    public final class C2503b implements MenuPresenter.AbstractC3581a {
        public C2503b() {
        }

        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: a */
        public void mo5216a(MenuBuilder gVar, boolean z) {
            AppCompatDelegateImpl.this.m8047E(gVar);
        }

        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: b */
        public boolean mo5215b(MenuBuilder gVar) {
            Window.Callback P = AppCompatDelegateImpl.this.m8036P();
            if (P == null) {
                return true;
            }
            P.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$c */
    /* loaded from: classes.dex */
    public class C2504c implements ActionMode.AbstractC3324a {

        /* renamed from: a */
        public ActionMode.AbstractC3324a f11062a;

        /* compiled from: AppCompatDelegateImpl.java */
        /* renamed from: tencent.j.i$c$a */
        /* loaded from: classes.dex */
        public class C2505a extends ViewPropertyAnimatorListenerAdapter {
            public C2505a() {
            }

            @Override // tencent.p458o0.ViewPropertyAnimatorListener
            /* renamed from: b */
            public void mo5149b(View view) {
                AppCompatDelegateImpl.this.f11050o.setVisibility(8);
                AppCompatDelegateImpl iVar = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = iVar.f11051p;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (iVar.f11050o.getParent() instanceof View) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    ((View) AppCompatDelegateImpl.this.f11050o.getParent()).requestApplyInsets();
                }
                AppCompatDelegateImpl.this.f11050o.m12532h();
                AppCompatDelegateImpl.this.f11053r.m6504d(null);
                AppCompatDelegateImpl iVar2 = AppCompatDelegateImpl.this;
                iVar2.f11053r = null;
                ViewGroup viewGroup = iVar2.f11055t;
                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                viewGroup.requestApplyInsets();
            }
        }

        public C2504c(ActionMode.AbstractC3324a aVar) {
            this.f11062a = aVar;
        }

        @Override // tencent.p426n.ActionMode.AbstractC3324a
        /* renamed from: a */
        public boolean mo6924a(ActionMode aVar, Menu menu) {
            ViewGroup viewGroup = AppCompatDelegateImpl.this.f11055t;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            viewGroup.requestApplyInsets();
            return this.f11062a.mo6924a(aVar, menu);
        }

        @Override // tencent.p426n.ActionMode.AbstractC3324a
        /* renamed from: b */
        public void mo6923b(ActionMode aVar) {
            this.f11062a.mo6923b(aVar);
            AppCompatDelegateImpl iVar = AppCompatDelegateImpl.this;
            if (iVar.f11051p != null) {
                iVar.f11036e.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f11052q);
            }
            AppCompatDelegateImpl iVar2 = AppCompatDelegateImpl.this;
            if (iVar2.f11050o != null) {
                iVar2.m8042J();
                AppCompatDelegateImpl iVar3 = AppCompatDelegateImpl.this;
                ViewPropertyAnimatorCompat b = ViewCompat.m6537b(iVar3.f11050o);
                b.m6507a(0.0f);
                iVar3.f11053r = b;
                ViewPropertyAnimatorCompat xVar = AppCompatDelegateImpl.this.f11053r;
                C2505a aVar2 = new C2505a();
                View view = xVar.f15300a.get();
                if (view != null) {
                    xVar.m6503e(view, aVar2);
                }
            }
            AppCompatDelegateImpl iVar4 = AppCompatDelegateImpl.this;
            AppCompatCallback gVar = iVar4.f11040g;
            if (gVar != null) {
                gVar.mo7992f(iVar4.f11049n);
            }
            AppCompatDelegateImpl iVar5 = AppCompatDelegateImpl.this;
            iVar5.f11049n = null;
            ViewGroup viewGroup = iVar5.f11055t;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            viewGroup.requestApplyInsets();
        }

        @Override // tencent.p426n.ActionMode.AbstractC3324a
        /* renamed from: c */
        public boolean mo6922c(ActionMode aVar, MenuItem menuItem) {
            return this.f11062a.mo6922c(aVar, menuItem);
        }

        @Override // tencent.p426n.ActionMode.AbstractC3324a
        /* renamed from: d */
        public boolean mo6921d(ActionMode aVar, Menu menu) {
            return this.f11062a.mo6921d(aVar, menu);
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$d */
    /* loaded from: classes.dex */
    public class C2506d extends WindowCallbackWrapper {
        public C2506d(Window.Callback callback) {
            super(callback);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final android.view.ActionMode m8003a(android.view.ActionMode.Callback r10) {
            /*
                Method dump skipped, instructions count: 447
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p302j.AppCompatDelegateImpl.C2506d.m8003a(android.view.ActionMode$Callback):android.view.ActionMode");
        }

        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m8044H(keyEvent) || this.f14142a.dispatchKeyEvent(keyEvent);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
            if (r6 != false) goto L8;
         */
        /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean dispatchKeyShortcutEvent(android.view.KeyEvent r6) {
            /*
                r5 = this;
                android.view.Window$Callback r0 = r5.f14142a
                boolean r0 = r0.dispatchKeyShortcutEvent(r6)
                r1 = 0
                r2 = 1
                if (r0 != 0) goto L4f
                tencent.j.i r0 = tencent.p302j.AppCompatDelegateImpl.this
                int r3 = r6.getKeyCode()
                r0.m8035Q()
                tencent.j.a r4 = r0.f11042h
                if (r4 == 0) goto L1f
                boolean r3 = r4.mo7968j(r3, r6)
                if (r3 == 0) goto L1f
            L1d:
                r6 = r2
                goto L4d
            L1f:
                tencent.j.i$i r3 = r0.f11019P
                if (r3 == 0) goto L34
                int r4 = r6.getKeyCode()
                boolean r3 = r0.m8031U(r3, r4, r6, r2)
                if (r3 == 0) goto L34
                tencent.j.i$i r6 = r0.f11019P
                if (r6 == 0) goto L1d
                r6.f11077l = r2
                goto L1d
            L34:
                tencent.j.i$i r3 = r0.f11019P
                if (r3 != 0) goto L4c
                tencent.j.i$i r3 = r0.m8037O(r1)
                r0.m8030V(r3, r6)
                int r4 = r6.getKeyCode()
                boolean r6 = r0.m8031U(r3, r4, r6, r2)
                r3.f11076k = r1
                if (r6 == 0) goto L4c
                goto L1d
            L4c:
                r6 = r1
            L4d:
                if (r6 == 0) goto L50
            L4f:
                r1 = r2
            L50:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p302j.AppCompatDelegateImpl.C2506d.dispatchKeyShortcutEvent(android.view.KeyEvent):boolean");
        }

        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof MenuBuilder)) {
                return this.f14142a.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            this.f14142a.onMenuOpened(i, menu);
            AppCompatDelegateImpl iVar = AppCompatDelegateImpl.this;
            Objects.requireNonNull(iVar);
            if (i == 108) {
                iVar.m8035Q();
                ActionBar aVar = iVar.f11042h;
                if (aVar != null) {
                    aVar.mo7973c(true);
                }
            }
            return true;
        }

        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            this.f14142a.onPanelClosed(i, menu);
            AppCompatDelegateImpl iVar = AppCompatDelegateImpl.this;
            Objects.requireNonNull(iVar);
            if (i == 108) {
                iVar.m8035Q();
                ActionBar aVar = iVar.f11042h;
                if (aVar != null) {
                    aVar.mo7973c(false);
                }
            } else if (i == 0) {
                C2512i O = iVar.m8037O(i);
                if (O.f11078m) {
                    iVar.m8046F(O, false);
                }
            }
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            MenuBuilder gVar = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
            if (i == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.f15149x = true;
            }
            boolean onPreparePanel = this.f14142a.onPreparePanel(i, view, menu);
            if (gVar != null) {
                gVar.f15149x = false;
            }
            return onPreparePanel;
        }

        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            MenuBuilder gVar = AppCompatDelegateImpl.this.m8037O(0).f11073h;
            if (gVar != null) {
                this.f14142a.onProvideKeyboardShortcuts(list, gVar, i);
            } else {
                this.f14142a.onProvideKeyboardShortcuts(list, menu, i);
            }
        }

        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            Objects.requireNonNull(AppCompatDelegateImpl.this);
            if (i != 0) {
                return this.f14142a.onWindowStartingActionMode(callback, i);
            }
            return m8003a(callback);
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$e */
    /* loaded from: classes.dex */
    public class C2507e extends AbstractC2508f {

        /* renamed from: b */
        public final PowerManager f11063b;

        public C2507e(Context context) {
            super();
            this.f11063b = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // tencent.p302j.AppCompatDelegateImpl.AbstractC2508f
        /* renamed from: b */
        public IntentFilter mo8000b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // tencent.p302j.AppCompatDelegateImpl.AbstractC2508f
        /* renamed from: c */
        public int mo7999c() {
            return this.f11063b.isPowerSaveMode() ? 2 : 1;
        }

        @Override // tencent.p302j.AppCompatDelegateImpl.AbstractC2508f
        /* renamed from: d */
        public void mo7998d() {
            AppCompatDelegateImpl.this.m8051A();
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$f */
    /* loaded from: classes.dex */
    public abstract class AbstractC2508f {

        /* renamed from: a */
        public BroadcastReceiver f11064a;

        /* compiled from: AppCompatDelegateImpl.java */
        /* renamed from: tencent.j.i$f$a */
        /* loaded from: classes.dex */
        public class C2509a extends BroadcastReceiver {
            public C2509a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AbstractC2508f.this.mo7998d();
            }
        }

        public AbstractC2508f() {
        }

        /* renamed from: a */
        public void m8002a() {
            BroadcastReceiver broadcastReceiver = this.f11064a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f11034d.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f11064a = null;
            }
        }

        /* renamed from: b */
        public abstract IntentFilter mo8000b();

        /* renamed from: c */
        public abstract int mo7999c();

        /* renamed from: d */
        public abstract void mo7998d();

        /* renamed from: e */
        public void m8001e() {
            m8002a();
            IntentFilter b = mo8000b();
            if (b != null && b.countActions() != 0) {
                if (this.f11064a == null) {
                    this.f11064a = new C2509a();
                }
                AppCompatDelegateImpl.this.f11034d.registerReceiver(this.f11064a, b);
            }
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$g */
    /* loaded from: classes.dex */
    public class C2510g extends AbstractC2508f {

        /* renamed from: b */
        public final TwilightManager f11065b;

        public C2510g(TwilightManager sVar) {
            super();
            this.f11065b = sVar;
        }

        @Override // tencent.p302j.AppCompatDelegateImpl.AbstractC2508f
        /* renamed from: b */
        public IntentFilter mo8000b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // tencent.p302j.AppCompatDelegateImpl.AbstractC2508f
        /* renamed from: c */
        public int mo7999c() {
            boolean z;
            long j;
            TwilightManager sVar = this.f11065b;
            TwilightManager.C2526a aVar = sVar.f11110c;
            if (aVar.f11112b > System.currentTimeMillis()) {
                z = aVar.f11111a;
            } else {
                Location location = null;
                Location a = AppOpsManagerCompat.m9002f(sVar.f11108a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? sVar.m7975a("network") : null;
                if (AppOpsManagerCompat.m9002f(sVar.f11108a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    location = sVar.m7975a("gps");
                }
                if (location == null || a == null ? location != null : location.getTime() > a.getTime()) {
                    a = location;
                }
                if (a != null) {
                    TwilightManager.C2526a aVar2 = sVar.f11110c;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (TwilightCalculator.f11103d == null) {
                        TwilightCalculator.f11103d = new TwilightCalculator();
                    }
                    TwilightCalculator rVar = TwilightCalculator.f11103d;
                    rVar.m7976a(currentTimeMillis - 86400000, a.getLatitude(), a.getLongitude());
                    rVar.m7976a(currentTimeMillis, a.getLatitude(), a.getLongitude());
                    boolean z2 = rVar.f11106c == 1;
                    long j2 = rVar.f11105b;
                    long j3 = rVar.f11104a;
                    rVar.m7976a(currentTimeMillis + 86400000, a.getLatitude(), a.getLongitude());
                    long j4 = rVar.f11105b;
                    if (j2 == -1 || j3 == -1) {
                        j = currentTimeMillis + 43200000;
                    } else {
                        j = (currentTimeMillis > j3 ? j4 + 0 : currentTimeMillis > j2 ? j3 + 0 : j2 + 0) + 60000;
                    }
                    aVar2.f11111a = z2;
                    aVar2.f11112b = j;
                    z = aVar.f11111a;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i = Calendar.getInstance().get(11);
                    z = i < 6 || i >= 22;
                }
            }
            return z ? 2 : 1;
        }

        @Override // tencent.p302j.AppCompatDelegateImpl.AbstractC2508f
        /* renamed from: d */
        public void mo7998d() {
            AppCompatDelegateImpl.this.m8051A();
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$h */
    /* loaded from: classes.dex */
    public class C2511h extends ContentFrameLayout {
        public C2511h(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m8044H(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                    AppCompatDelegateImpl iVar = AppCompatDelegateImpl.this;
                    iVar.m8046F(iVar.m8037O(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(AppCompatResources.m7561a(getContext(), i));
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$i */
    /* loaded from: classes.dex */
    public static final class C2512i {

        /* renamed from: a */
        public int f11066a;

        /* renamed from: b */
        public int f11067b;

        /* renamed from: c */
        public int f11068c;

        /* renamed from: d */
        public int f11069d;

        /* renamed from: e */
        public ViewGroup f11070e;

        /* renamed from: f */
        public View f11071f;

        /* renamed from: g */
        public View f11072g;

        /* renamed from: h */
        public MenuBuilder f11073h;

        /* renamed from: i */
        public ListMenuPresenter f11074i;

        /* renamed from: j */
        public Context f11075j;

        /* renamed from: k */
        public boolean f11076k;

        /* renamed from: l */
        public boolean f11077l;

        /* renamed from: m */
        public boolean f11078m;

        /* renamed from: n */
        public boolean f11079n;

        /* renamed from: o */
        public boolean f11080o = false;

        /* renamed from: p */
        public boolean f11081p;

        /* renamed from: q */
        public Bundle f11082q;

        public C2512i(int i) {
            this.f11066a = i;
        }

        /* renamed from: a */
        public void m7997a(MenuBuilder gVar) {
            ListMenuPresenter eVar;
            MenuBuilder gVar2 = this.f11073h;
            if (gVar != gVar2) {
                if (gVar2 != null) {
                    gVar2.m6660u(this.f11074i);
                }
                this.f11073h = gVar;
                if (gVar != null && (eVar = this.f11074i) != null) {
                    gVar.m6671b(eVar, gVar.f15126a);
                }
            }
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.i$j */
    /* loaded from: classes.dex */
    public final class C2513j implements MenuPresenter.AbstractC3581a {
        public C2513j() {
        }

        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: a */
        public void mo5216a(MenuBuilder gVar, boolean z) {
            MenuBuilder k = gVar.mo6610k();
            boolean z2 = k != gVar;
            AppCompatDelegateImpl iVar = AppCompatDelegateImpl.this;
            if (z2) {
                gVar = k;
            }
            C2512i M = iVar.m8039M(gVar);
            if (M == null) {
                return;
            }
            if (z2) {
                AppCompatDelegateImpl.this.m8048D(M.f11066a, M, k);
                AppCompatDelegateImpl.this.m8046F(M, true);
                return;
            }
            AppCompatDelegateImpl.this.m8046F(M, z);
        }

        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: b */
        public boolean mo5215b(MenuBuilder gVar) {
            Window.Callback P;
            if (gVar != gVar.mo6610k()) {
                return true;
            }
            AppCompatDelegateImpl iVar = AppCompatDelegateImpl.this;
            if (!iVar.f11060y || (P = iVar.m8036P()) == null || AppCompatDelegateImpl.this.f11024U) {
                return true;
            }
            P.onMenuOpened(108, gVar);
            return true;
        }
    }

    public AppCompatDelegateImpl(Context context, Window window, AppCompatCallback gVar, Object obj) {
        SimpleArrayMap<String, Integer> hVar;
        Integer orDefault;
        ActivityC2501f fVar;
        this.f11025V = -100;
        this.f11034d = context;
        this.f11040g = gVar;
        this.f11032c = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof ActivityC2501f)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    fVar = (ActivityC2501f) context;
                    break;
                }
            }
            fVar = null;
            if (fVar != null) {
                this.f11025V = fVar.m8057u().mo8023f();
            }
        }
        if (this.f11025V == -100 && (orDefault = (hVar = f11010i0).getOrDefault(this.f11032c.getClass().getName(), null)) != null) {
            this.f11025V = orDefault.intValue();
            hVar.remove(this.f11032c.getClass().getName());
        }
        if (window != null) {
            m8049C(window);
        }
        AppCompatDrawableManager.m5189e();
    }

    /* renamed from: A */
    public boolean m8051A() {
        return m8050B(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0152  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m8050B(boolean r11) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p302j.AppCompatDelegateImpl.m8050B(boolean):boolean");
    }

    /* renamed from: C */
    public final void m8049C(Window window) {
        if (this.f11036e == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof C2506d)) {
                C2506d dVar = new C2506d(callback);
                this.f11038f = dVar;
                window.setCallback(dVar);
                TintTypedArray q = TintTypedArray.m5158q(this.f11034d, null, f11011j0);
                Drawable h = q.m5167h(0);
                if (h != null) {
                    window.setBackgroundDrawable(h);
                }
                q.f16731b.recycle();
                this.f11036e = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    /* renamed from: D */
    public void m8048D(int i, C2512i iVar, Menu menu) {
        if (menu == null && iVar != null) {
            menu = iVar.f11073h;
        }
        if ((iVar == null || iVar.f11078m) && !this.f11024U) {
            this.f11038f.f14142a.onPanelClosed(i, menu);
        }
    }

    /* renamed from: E */
    public void m8047E(MenuBuilder gVar) {
        if (!this.f11017D) {
            this.f11017D = true;
            this.f11046k.mo5108l();
            Window.Callback P = m8036P();
            if (P != null && !this.f11024U) {
                P.onPanelClosed(108, gVar);
            }
            this.f11017D = false;
        }
    }

    /* renamed from: F */
    public void m8046F(C2512i iVar, boolean z) {
        ViewGroup viewGroup;
        DecorContentParent rVar;
        if (!z || iVar.f11066a != 0 || (rVar = this.f11046k) == null || !rVar.mo5115b()) {
            WindowManager windowManager = (WindowManager) this.f11034d.getSystemService("window");
            if (!(windowManager == null || !iVar.f11078m || (viewGroup = iVar.f11070e) == null)) {
                windowManager.removeView(viewGroup);
                if (z) {
                    m8048D(iVar.f11066a, iVar, null);
                }
            }
            iVar.f11076k = false;
            iVar.f11077l = false;
            iVar.f11078m = false;
            iVar.f11071f = null;
            iVar.f11080o = true;
            if (this.f11019P == iVar) {
                this.f11019P = null;
                return;
            }
            return;
        }
        m8047E(iVar.f11073h);
    }

    /* renamed from: G */
    public final Configuration m8045G(Context context, int i, Configuration configuration) {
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

    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m8044H(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p302j.AppCompatDelegateImpl.m8044H(android.view.KeyEvent):boolean");
    }

    /* renamed from: I */
    public void m8043I(int i) {
        C2512i O = m8037O(i);
        if (O.f11073h != null) {
            Bundle bundle = new Bundle();
            O.f11073h.m6657x(bundle);
            if (bundle.size() > 0) {
                O.f11082q = bundle;
            }
            O.f11073h.m6673B();
            O.f11073h.clear();
        }
        O.f11081p = true;
        O.f11080o = true;
        if ((i == 108 || i == 0) && this.f11046k != null) {
            C2512i O2 = m8037O(0);
            O2.f11076k = false;
            m8030V(O2, null);
        }
    }

    /* renamed from: J */
    public void m8042J() {
        ViewPropertyAnimatorCompat xVar = this.f11053r;
        if (xVar != null) {
            xVar.m6506b();
        }
    }

    /* renamed from: K */
    public final void m8041K() {
        ViewGroup viewGroup;
        CharSequence charSequence;
        Context context;
        if (!this.f11054s) {
            TypedArray obtainStyledAttributes = this.f11034d.obtainStyledAttributes(C2348b.f10450k);
            if (obtainStyledAttributes.hasValue(117)) {
                if (obtainStyledAttributes.getBoolean(126, false)) {
                    mo8010t(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    mo8010t(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    mo8010t(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    mo8010t(10);
                }
                this.f11015B = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                m8040L();
                this.f11036e.getDecorView();
                LayoutInflater from = LayoutInflater.from(this.f11034d);
                if (this.f11016C) {
                    viewGroup = this.f11014A ? (ViewGroup) from.inflate(R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(R.layout.abc_screen_simple, (ViewGroup) null);
                } else if (this.f11015B) {
                    viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                    this.f11061z = false;
                    this.f11060y = false;
                } else if (this.f11060y) {
                    TypedValue typedValue = new TypedValue();
                    this.f11034d.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        context = new ContextThemeWrapper(this.f11034d, typedValue.resourceId);
                    } else {
                        context = this.f11034d;
                    }
                    viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
                    DecorContentParent rVar = (DecorContentParent) viewGroup.findViewById(R.id.decor_content_parent);
                    this.f11046k = rVar;
                    rVar.setWindowCallback(m8036P());
                    if (this.f11061z) {
                        this.f11046k.mo5109k(109);
                    }
                    if (this.f11058w) {
                        this.f11046k.mo5109k(2);
                    }
                    if (this.f11059x) {
                        this.f11046k.mo5109k(5);
                    }
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    ViewCompat.m6521r(viewGroup, new C2514j(this));
                    if (this.f11046k == null) {
                        this.f11056u = (TextView) viewGroup.findViewById(R.id.title);
                    }
                    Method method = C4242o0.f16778a;
                    try {
                        Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
                        if (!method2.isAccessible()) {
                            method2.setAccessible(true);
                        }
                        method2.invoke(viewGroup, new Object[0]);
                    } catch (IllegalAccessException e) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
                    } catch (NoSuchMethodException unused) {
                        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
                    } catch (InvocationTargetException e2) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.f11036e.findViewById(16908290);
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
                    this.f11036e.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new C2515k(this));
                    this.f11055t = viewGroup;
                    Object obj = this.f11032c;
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.f11045j;
                    }
                    if (!TextUtils.isEmpty(charSequence)) {
                        DecorContentParent rVar2 = this.f11046k;
                        if (rVar2 != null) {
                            rVar2.setWindowTitle(charSequence);
                        } else {
                            ActionBar aVar = this.f11042h;
                            if (aVar != null) {
                                aVar.mo7964p(charSequence);
                            } else {
                                TextView textView = this.f11056u;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f11055t.findViewById(16908290);
                    View decorView = this.f11036e.getDecorView();
                    contentFrameLayout2.f306g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    if (contentFrameLayout2.isLaidOut()) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = this.f11034d.obtainStyledAttributes(C2348b.f10450k);
                    obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(IjkMediaMeta.FF_PROFILE_H264_HIGH_422)) {
                        obtainStyledAttributes2.getValue(IjkMediaMeta.FF_PROFILE_H264_HIGH_422, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(123)) {
                        obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(120)) {
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.f11054s = true;
                    C2512i O = m8037O(0);
                    if (!this.f11024U && O.f11073h == null) {
                        m8034R(108);
                        return;
                    }
                    return;
                }
                StringBuilder T = outline.m3646T("AppCompat does not support the current theme features: { windowActionBar: ");
                T.append(this.f11060y);
                T.append(", windowActionBarOverlay: ");
                T.append(this.f11061z);
                T.append(", android:windowIsFloating: ");
                T.append(this.f11015B);
                T.append(", windowActionModeOverlay: ");
                T.append(this.f11014A);
                T.append(", windowNoTitle: ");
                T.append(this.f11016C);
                T.append(" }");
                throw new IllegalArgumentException(T.toString());
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    /* renamed from: L */
    public final void m8040L() {
        if (this.f11036e == null) {
            Object obj = this.f11032c;
            if (obj instanceof Activity) {
                m8049C(((Activity) obj).getWindow());
            }
        }
        if (this.f11036e == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* renamed from: M */
    public C2512i m8039M(Menu menu) {
        C2512i[] iVarArr = this.f11018O;
        int length = iVarArr != null ? iVarArr.length : 0;
        for (int i = 0; i < length; i++) {
            C2512i iVar = iVarArr[i];
            if (iVar != null && iVar.f11073h == menu) {
                return iVar;
            }
        }
        return null;
    }

    /* renamed from: N */
    public final AbstractC2508f m8038N(Context context) {
        if (this.f11029Z == null) {
            if (TwilightManager.f11107d == null) {
                Context applicationContext = context.getApplicationContext();
                TwilightManager.f11107d = new TwilightManager(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f11029Z = new C2510g(TwilightManager.f11107d);
        }
        return this.f11029Z;
    }

    /* renamed from: O */
    public C2512i m8037O(int i) {
        C2512i[] iVarArr = this.f11018O;
        if (iVarArr == null || iVarArr.length <= i) {
            C2512i[] iVarArr2 = new C2512i[i + 1];
            if (iVarArr != null) {
                System.arraycopy(iVarArr, 0, iVarArr2, 0, iVarArr.length);
            }
            this.f11018O = iVarArr2;
            iVarArr = iVarArr2;
        }
        C2512i iVar = iVarArr[i];
        if (iVar != null) {
            return iVar;
        }
        C2512i iVar2 = new C2512i(i);
        iVarArr[i] = iVar2;
        return iVar2;
    }

    /* renamed from: P */
    public final Window.Callback m8036P() {
        return this.f11036e.getCallback();
    }

    /* renamed from: Q */
    public final void m8035Q() {
        m8041K();
        if (this.f11060y && this.f11042h == null) {
            Object obj = this.f11032c;
            if (obj instanceof Activity) {
                this.f11042h = new WindowDecorActionBar((Activity) this.f11032c, this.f11061z);
            } else if (obj instanceof Dialog) {
                this.f11042h = new WindowDecorActionBar((Dialog) this.f11032c);
            }
            ActionBar aVar = this.f11042h;
            if (aVar != null) {
                aVar.mo7967m(this.f11037e0);
            }
        }
    }

    /* renamed from: R */
    public final void m8034R(int i) {
        this.f11033c0 = (1 << i) | this.f11033c0;
        if (!this.f11031b0) {
            View decorView = this.f11036e.getDecorView();
            Runnable runnable = this.f11035d0;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            decorView.postOnAnimation(runnable);
            this.f11031b0 = true;
        }
    }

    /* renamed from: S */
    public int m8033S(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i != 0) {
                if (!(i == 1 || i == 2)) {
                    if (i == 3) {
                        if (this.f11030a0 == null) {
                            this.f11030a0 = new C2507e(context);
                        }
                        return this.f11030a0.mo7999c();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                return -1;
            } else {
                return m8038N(context).mo7999c();
            }
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0157, code lost:
        if (r15 != null) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015e  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8032T(tencent.p302j.AppCompatDelegateImpl.C2512i r14, android.view.KeyEvent r15) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p302j.AppCompatDelegateImpl.m8032T(tencent.j.i$i, android.view.KeyEvent):void");
    }

    /* renamed from: U */
    public final boolean m8031U(C2512i iVar, int i, KeyEvent keyEvent, int i2) {
        MenuBuilder gVar;
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((iVar.f11076k || m8030V(iVar, keyEvent)) && (gVar = iVar.f11073h) != null) {
            z = gVar.performShortcut(i, keyEvent, i2);
        }
        if (z && (i2 & 1) == 0 && this.f11046k == null) {
            m8046F(iVar, true);
        }
        return z;
    }

    /* renamed from: V */
    public final boolean m8030V(C2512i iVar, KeyEvent keyEvent) {
        DecorContentParent rVar;
        DecorContentParent rVar2;
        DecorContentParent rVar3;
        Resources.Theme theme;
        DecorContentParent rVar4;
        if (this.f11024U) {
            return false;
        }
        if (iVar.f11076k) {
            return true;
        }
        C2512i iVar2 = this.f11019P;
        if (!(iVar2 == null || iVar2 == iVar)) {
            m8046F(iVar2, false);
        }
        Window.Callback P = m8036P();
        if (P != null) {
            iVar.f11072g = P.onCreatePanelView(iVar.f11066a);
        }
        int i = iVar.f11066a;
        boolean z = i == 0 || i == 108;
        if (z && (rVar4 = this.f11046k) != null) {
            rVar4.mo5114d();
        }
        if (iVar.f11072g == null && (!z || !(this.f11042h instanceof ToolbarActionBar))) {
            MenuBuilder gVar = iVar.f11073h;
            if (gVar == null || iVar.f11081p) {
                if (gVar == null) {
                    Context context = this.f11034d;
                    int i2 = iVar.f11066a;
                    if ((i2 == 0 || i2 == 108) && this.f11046k != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            ContextThemeWrapper cVar = new ContextThemeWrapper(context, 0);
                            cVar.getTheme().setTo(theme);
                            context = cVar;
                        }
                    }
                    MenuBuilder gVar2 = new MenuBuilder(context);
                    gVar2.f15130e = this;
                    iVar.m7997a(gVar2);
                    if (iVar.f11073h == null) {
                        return false;
                    }
                }
                if (z && (rVar3 = this.f11046k) != null) {
                    if (this.f11047l == null) {
                        this.f11047l = new C2503b();
                    }
                    rVar3.mo5116a(iVar.f11073h, this.f11047l);
                }
                iVar.f11073h.m6673B();
                if (!P.onCreatePanelMenu(iVar.f11066a, iVar.f11073h)) {
                    iVar.m7997a(null);
                    if (z && (rVar2 = this.f11046k) != null) {
                        rVar2.mo5116a(null, this.f11047l);
                    }
                    return false;
                }
                iVar.f11081p = false;
            }
            iVar.f11073h.m6673B();
            Bundle bundle = iVar.f11082q;
            if (bundle != null) {
                iVar.f11073h.m6659v(bundle);
                iVar.f11082q = null;
            }
            if (!P.onPreparePanel(0, iVar.f11072g, iVar.f11073h)) {
                if (z && (rVar = this.f11046k) != null) {
                    rVar.mo5116a(null, this.f11047l);
                }
                iVar.f11073h.m6674A();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            iVar.f11079n = z2;
            iVar.f11073h.setQwertyMode(z2);
            iVar.f11073h.m6674A();
        }
        iVar.f11076k = true;
        iVar.f11077l = false;
        this.f11019P = iVar;
        return true;
    }

    /* renamed from: W */
    public final boolean m8029W() {
        ViewGroup viewGroup;
        if (this.f11054s && (viewGroup = this.f11055t) != null) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (viewGroup.isLaidOut()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: X */
    public final void m8028X() {
        if (this.f11054s) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: Y */
    public final int m8027Y(WindowInsetsCompat b0Var, Rect rect) {
        boolean z;
        boolean z2;
        int i;
        int e = b0Var.m6588e();
        ActionBarContextView actionBarContextView = this.f11050o;
        int i2 = 8;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11050o.getLayoutParams();
            boolean z3 = true;
            if (this.f11050o.isShown()) {
                if (this.f11039f0 == null) {
                    this.f11039f0 = new Rect();
                    this.f11041g0 = new Rect();
                }
                Rect rect2 = this.f11039f0;
                Rect rect3 = this.f11041g0;
                rect2.set(b0Var.m6590c(), b0Var.m6588e(), b0Var.m6589d(), b0Var.m6591b());
                C4242o0.m5131a(this.f11055t, rect2, rect3);
                int i3 = rect2.top;
                int i4 = rect2.left;
                int i5 = rect2.right;
                WindowInsetsCompat i6 = ViewCompat.m6530i(this.f11055t);
                int c = i6 == null ? 0 : i6.m6590c();
                int d = i6 == null ? 0 : i6.m6589d();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z2 = true;
                }
                if (i3 <= 0 || this.f11057v != null) {
                    View view = this.f11057v;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i7 = marginLayoutParams2.height;
                        int i8 = marginLayoutParams.topMargin;
                        if (!(i7 == i8 && marginLayoutParams2.leftMargin == c && marginLayoutParams2.rightMargin == d)) {
                            marginLayoutParams2.height = i8;
                            marginLayoutParams2.leftMargin = c;
                            marginLayoutParams2.rightMargin = d;
                            this.f11057v.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f11034d);
                    this.f11057v = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = c;
                    layoutParams.rightMargin = d;
                    this.f11055t.addView(this.f11057v, -1, layoutParams);
                }
                View view3 = this.f11057v;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    View view4 = this.f11057v;
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    if ((view4.getWindowSystemUiVisibility() & RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST) == 0) {
                        z3 = false;
                    }
                    if (z3) {
                        Context context = this.f11034d;
                        Object obj = ContextCompat.f8603a;
                        i = context.getColor(R.color.abc_decor_view_status_guard_light);
                    } else {
                        Context context2 = this.f11034d;
                        Object obj2 = ContextCompat.f8603a;
                        i = context2.getColor(R.color.abc_decor_view_status_guard);
                    }
                    view4.setBackgroundColor(i);
                }
                if (!this.f11014A && z) {
                    e = 0;
                }
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z3 = false;
                z = false;
            }
            if (z3) {
                this.f11050o.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.f11057v;
        if (view5 != null) {
            if (z) {
                i2 = 0;
            }
            view5.setVisibility(i2);
        }
        return e;
    }

    @Override // tencent.p457o.MenuBuilder.AbstractC3572a
    /* renamed from: a */
    public boolean mo6654a(MenuBuilder gVar, MenuItem menuItem) {
        C2512i M;
        Window.Callback P = m8036P();
        if (P == null || this.f11024U || (M = m8039M(gVar.mo6610k())) == null) {
            return false;
        }
        return P.onMenuItemSelected(M.f11066a, menuItem);
    }

    @Override // tencent.p457o.MenuBuilder.AbstractC3572a
    /* renamed from: b */
    public void mo6653b(MenuBuilder gVar) {
        DecorContentParent rVar = this.f11046k;
        if (rVar == null || !rVar.mo5110h() || (ViewConfiguration.get(this.f11034d).hasPermanentMenuKey() && !this.f11046k.mo5113e())) {
            C2512i O = m8037O(0);
            O.f11080o = true;
            m8046F(O, false);
            m8032T(O, null);
            return;
        }
        Window.Callback P = m8036P();
        if (this.f11046k.mo5115b()) {
            this.f11046k.mo5112f();
            if (!this.f11024U) {
                P.onPanelClosed(108, m8037O(0).f11073h);
            }
        } else if (P != null && !this.f11024U) {
            if (this.f11031b0 && (1 & this.f11033c0) != 0) {
                this.f11036e.getDecorView().removeCallbacks(this.f11035d0);
                this.f11035d0.run();
            }
            C2512i O2 = m8037O(0);
            MenuBuilder gVar2 = O2.f11073h;
            if (gVar2 != null && !O2.f11081p && P.onPreparePanel(0, O2.f11072g, gVar2)) {
                P.onMenuOpened(108, O2.f11073h);
                this.f11046k.mo5111g();
            }
        }
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: c */
    public void mo8026c(View view, ViewGroup.LayoutParams layoutParams) {
        m8041K();
        ((ViewGroup) this.f11055t.findViewById(16908290)).addView(view, layoutParams);
        this.f11038f.f14142a.onContentChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0183  */
    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.content.Context mo8025d(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p302j.AppCompatDelegateImpl.mo8025d(android.content.Context):android.content.Context");
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: e */
    public <T extends View> T mo8024e(int i) {
        m8041K();
        return (T) this.f11036e.findViewById(i);
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: f */
    public int mo8023f() {
        return this.f11025V;
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: g */
    public MenuInflater mo8022g() {
        if (this.f11044i == null) {
            m8035Q();
            ActionBar aVar = this.f11042h;
            this.f11044i = new SupportMenuInflater(aVar != null ? aVar.mo7971e() : this.f11034d);
        }
        return this.f11044i;
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: h */
    public ActionBar mo8021h() {
        m8035Q();
        return this.f11042h;
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: i */
    public void mo8020i() {
        LayoutInflater from = LayoutInflater.from(this.f11034d);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: j */
    public void mo8019j() {
        m8035Q();
        ActionBar aVar = this.f11042h;
        if (aVar == null || !aVar.mo7981g()) {
            m8034R(0);
        }
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: k */
    public void mo8018k(Configuration configuration) {
        if (this.f11060y && this.f11054s) {
            m8035Q();
            ActionBar aVar = this.f11042h;
            if (aVar != null) {
                aVar.mo7969h(configuration);
            }
        }
        AppCompatDrawableManager a = AppCompatDrawableManager.m5193a();
        Context context = this.f11034d;
        synchronized (a) {
            ResourceManagerInternal a0Var = a.f16711a;
            synchronized (a0Var) {
                LongSparseArray<WeakReference<Drawable.ConstantState>> eVar = a0Var.f16638d.get(context);
                if (eVar != null) {
                    eVar.m3266a();
                }
            }
        }
        m8050B(false);
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: l */
    public void mo8017l(Bundle bundle) {
        this.f11021R = true;
        m8050B(false);
        m8040L();
        Object obj = this.f11032c;
        if (obj instanceof Activity) {
            String str = null;
            try {
                Activity activity = (Activity) obj;
                try {
                    str = AppOpsManagerCompat.m8994n(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                ActionBar aVar = this.f11042h;
                if (aVar == null) {
                    this.f11037e0 = true;
                } else {
                    aVar.mo7967m(true);
                }
            }
            synchronized (AppCompatDelegate.f11009b) {
                AppCompatDelegate.m8052s(this);
                AppCompatDelegate.f11008a.add(new WeakReference<>(this));
            }
        }
        this.f11022S = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo8016m() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f11032c
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = tencent.p302j.AppCompatDelegate.f11009b
            monitor-enter(r0)
            tencent.p302j.AppCompatDelegate.m8052s(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
        L11:
            boolean r0 = r3.f11031b0
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.f11036e
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f11035d0
            r0.removeCallbacks(r1)
        L20:
            r0 = 0
            r3.f11023T = r0
            r0 = 1
            r3.f11024U = r0
            int r0 = r3.f11025V
            r1 = -100
            if (r0 == r1) goto L50
            java.lang.Object r0 = r3.f11032c
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L50
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L50
            tencent.u.h<java.lang.String, java.lang.Integer> r0 = tencent.p302j.AppCompatDelegateImpl.f11010i0
            java.lang.Object r1 = r3.f11032c
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f11025V
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5f
        L50:
            tencent.u.h<java.lang.String, java.lang.Integer> r0 = tencent.p302j.AppCompatDelegateImpl.f11010i0
            java.lang.Object r1 = r3.f11032c
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5f:
            tencent.j.a r0 = r3.f11042h
            if (r0 == 0) goto L66
            r0.mo7980i()
        L66:
            tencent.j.i$f r0 = r3.f11029Z
            if (r0 == 0) goto L6d
            r0.m8002a()
        L6d:
            tencent.j.i$f r0 = r3.f11030a0
            if (r0 == 0) goto L74
            r0.m8002a()
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p302j.AppCompatDelegateImpl.mo8016m():void");
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: n */
    public void mo8015n(Bundle bundle) {
        m8041K();
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: o */
    public void mo8014o() {
        m8035Q();
        ActionBar aVar = this.f11042h;
        if (aVar != null) {
            aVar.mo7965o(true);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010b, code lost:
        if (r8.equals("ImageButton") == false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0215 -> B:114:0x021b). Please submit an issue!!! */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.View r7, java.lang.String r8, android.content.Context r9, android.util.AttributeSet r10) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p302j.AppCompatDelegateImpl.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: p */
    public void mo8013p(Bundle bundle) {
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: q */
    public void mo8012q() {
        this.f11023T = true;
        m8051A();
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: r */
    public void mo8011r() {
        this.f11023T = false;
        m8035Q();
        ActionBar aVar = this.f11042h;
        if (aVar != null) {
            aVar.mo7965o(false);
        }
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: t */
    public boolean mo8010t(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.f11016C && i == 108) {
            return false;
        }
        if (this.f11060y && i == 1) {
            this.f11060y = false;
        }
        if (i == 1) {
            m8028X();
            this.f11016C = true;
            return true;
        } else if (i == 2) {
            m8028X();
            this.f11058w = true;
            return true;
        } else if (i == 5) {
            m8028X();
            this.f11059x = true;
            return true;
        } else if (i == 10) {
            m8028X();
            this.f11014A = true;
            return true;
        } else if (i == 108) {
            m8028X();
            this.f11060y = true;
            return true;
        } else if (i != 109) {
            return this.f11036e.requestFeature(i);
        } else {
            m8028X();
            this.f11061z = true;
            return true;
        }
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: u */
    public void mo8009u(int i) {
        m8041K();
        ViewGroup viewGroup = (ViewGroup) this.f11055t.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f11034d).inflate(i, viewGroup);
        this.f11038f.f14142a.onContentChanged();
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: v */
    public void mo8008v(View view) {
        m8041K();
        ViewGroup viewGroup = (ViewGroup) this.f11055t.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f11038f.f14142a.onContentChanged();
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: w */
    public void mo8007w(View view, ViewGroup.LayoutParams layoutParams) {
        m8041K();
        ViewGroup viewGroup = (ViewGroup) this.f11055t.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f11038f.f14142a.onContentChanged();
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: x */
    public void mo8006x(Toolbar toolbar) {
        CharSequence charSequence;
        if (this.f11032c instanceof Activity) {
            m8035Q();
            ActionBar aVar = this.f11042h;
            if (!(aVar instanceof WindowDecorActionBar)) {
                this.f11044i = null;
                if (aVar != null) {
                    aVar.mo7980i();
                }
                if (toolbar != null) {
                    Object obj = this.f11032c;
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.f11045j;
                    }
                    ToolbarActionBar qVar = new ToolbarActionBar(toolbar, charSequence, this.f11038f);
                    this.f11042h = qVar;
                    this.f11036e.setCallback(qVar.f11096c);
                } else {
                    this.f11042h = null;
                    this.f11036e.setCallback(this.f11038f);
                }
                mo8019j();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: y */
    public void mo8005y(int i) {
        this.f11026W = i;
    }

    @Override // tencent.p302j.AppCompatDelegate
    /* renamed from: z */
    public final void mo8004z(CharSequence charSequence) {
        this.f11045j = charSequence;
        DecorContentParent rVar = this.f11046k;
        if (rVar != null) {
            rVar.setWindowTitle(charSequence);
            return;
        }
        ActionBar aVar = this.f11042h;
        if (aVar != null) {
            aVar.mo7964p(charSequence);
            return;
        }
        TextView textView = this.f11056u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

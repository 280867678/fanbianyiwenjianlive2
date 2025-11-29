package a.b.c;

import a.b.c.c;
import a.b.h.a;
import a.b.h.i.g;
import a.b.h.i.m;
import a.b.i.c0;
import a.b.i.d1;
import a.b.i.g0;
import a.b.i.n0;
import a.b.i.x0;
import a.h.j.r;
import a.h.j.t;
import android.app.Activity;
import android.app.Dialog;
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
import androidx.appcompat.app.AppCompatViewInflater;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.junge.algorithmAide.R;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class m extends a.b.c.l implements g.a, LayoutInflater.Factory2 {
    public static final Map<Class<?>, Integer> Z = new a.e.a();
    public static final boolean a0;
    public static final int[] b0;
    public static boolean c0;
    public static final boolean d0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public k[] F;
    public k G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public h Q;
    public h R;
    public boolean S;
    public int T;
    public boolean V;
    public Rect W;
    public Rect X;
    public AppCompatViewInflater Y;

    /* renamed from: d  reason: collision with root package name */
    public final Object f44d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f45e;

    /* renamed from: f  reason: collision with root package name */
    public Window f46f;

    /* renamed from: g  reason: collision with root package name */
    public f f47g;
    public final a.b.c.k h;
    public a.b.c.a i;
    public MenuInflater j;
    public CharSequence k;
    public c0 l;
    public d m;
    public l n;
    public a.b.h.a o;
    public ActionBarContextView p;
    public PopupWindow q;
    public Runnable r;
    public boolean t;
    public ViewGroup u;
    public TextView v;
    public View w;
    public boolean x;
    public boolean y;
    public boolean z;
    public r s = null;
    public final Runnable U = new b();

    /* loaded from: classes.dex */
    public static class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Thread.UncaughtExceptionHandler f48a;

        public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f48a = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            String message;
            boolean z = false;
            if ((th instanceof Resources.NotFoundException) && (message = th.getMessage()) != null && (message.contains("drawable") || message.contains("Drawable"))) {
                z = true;
            }
            if (z) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
                notFoundException.initCause(th.getCause());
                notFoundException.setStackTrace(th.getStackTrace());
                this.f48a.uncaughtException(thread, notFoundException);
                return;
            }
            this.f48a.uncaughtException(thread, th);
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = m.this;
            if ((mVar.T & 1) != 0) {
                mVar.I(0);
            }
            m mVar2 = m.this;
            if ((mVar2.T & 4096) != 0) {
                mVar2.I(108);
            }
            m mVar3 = m.this;
            mVar3.S = false;
            mVar3.T = 0;
        }
    }

    /* loaded from: classes.dex */
    public class c implements c.a {
        public c() {
        }

        @Override // a.b.c.c.a
        public void a(int i) {
            m mVar = m.this;
            mVar.R();
            a.b.c.a aVar = mVar.i;
            if (aVar != null) {
                aVar.m(i);
            }
        }

        @Override // a.b.c.c.a
        public void b(Drawable drawable, int i) {
            m mVar = m.this;
            mVar.R();
            a.b.c.a aVar = mVar.i;
            if (aVar != null) {
                aVar.n(drawable);
                aVar.m(i);
            }
        }

        @Override // a.b.c.c.a
        public Context c() {
            return m.this.N();
        }

        @Override // a.b.c.c.a
        public boolean d() {
            m mVar = m.this;
            mVar.R();
            a.b.c.a aVar = mVar.i;
            return (aVar == null || (aVar.d() & 4) == 0) ? false : true;
        }

        @Override // a.b.c.c.a
        public Drawable e() {
            x0 p = x0.p(m.this.N(), null, new int[]{R.attr.homeAsUpIndicator});
            Drawable g2 = p.g(0);
            p.f490b.recycle();
            return g2;
        }
    }

    /* loaded from: classes.dex */
    public final class d implements m.a {
        public d() {
        }

        @Override // a.b.h.i.m.a
        public void a(a.b.h.i.g gVar, boolean z) {
            m.this.F(gVar);
        }

        @Override // a.b.h.i.m.a
        public boolean b(a.b.h.i.g gVar) {
            Window.Callback Q = m.this.Q();
            if (Q == null) {
                return true;
            }
            Q.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class e implements a.AbstractC0005a {

        /* renamed from: a  reason: collision with root package name */
        public a.AbstractC0005a f52a;

        /* loaded from: classes.dex */
        public class a extends t {
            public a() {
            }

            @Override // a.h.j.s
            public void a(View view) {
                m.this.p.setVisibility(8);
                m mVar = m.this;
                PopupWindow popupWindow = mVar.q;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (mVar.p.getParent() instanceof View) {
                    a.h.j.m.u((View) m.this.p.getParent());
                }
                m.this.p.removeAllViews();
                m.this.s.d(null);
                m.this.s = null;
            }
        }

        public e(a.AbstractC0005a aVar) {
            this.f52a = aVar;
        }

        @Override // a.b.h.a.AbstractC0005a
        public boolean a(a.b.h.a aVar, Menu menu) {
            return this.f52a.a(aVar, menu);
        }

        @Override // a.b.h.a.AbstractC0005a
        public boolean b(a.b.h.a aVar, MenuItem menuItem) {
            return this.f52a.b(aVar, menuItem);
        }

        @Override // a.b.h.a.AbstractC0005a
        public boolean c(a.b.h.a aVar, Menu menu) {
            return this.f52a.c(aVar, menu);
        }

        @Override // a.b.h.a.AbstractC0005a
        public void d(a.b.h.a aVar) {
            this.f52a.d(aVar);
            m mVar = m.this;
            if (mVar.q != null) {
                mVar.f46f.getDecorView().removeCallbacks(m.this.r);
            }
            m mVar2 = m.this;
            if (mVar2.p != null) {
                mVar2.J();
                m mVar3 = m.this;
                r a2 = a.h.j.m.a(mVar3.p);
                a2.a(0.0f);
                mVar3.s = a2;
                r rVar = m.this.s;
                a aVar2 = new a();
                View view = rVar.f924a.get();
                if (view != null) {
                    rVar.e(view, aVar2);
                }
            }
            m mVar4 = m.this;
            a.b.c.k kVar = mVar4.h;
            if (kVar != null) {
                kVar.i(mVar4.o);
            }
            m.this.o = null;
        }
    }

    /* loaded from: classes.dex */
    public class g extends h {

        /* renamed from: c  reason: collision with root package name */
        public final PowerManager f56c;

        public g(Context context) {
            super();
            this.f56c = (PowerManager) context.getSystemService("power");
        }

        @Override // a.b.c.m.h
        public IntentFilter b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // a.b.c.m.h
        public int c() {
            return (Build.VERSION.SDK_INT < 21 || !this.f56c.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // a.b.c.m.h
        public void d() {
            m.this.B();
        }
    }

    /* loaded from: classes.dex */
    public abstract class h {

        /* renamed from: a  reason: collision with root package name */
        public BroadcastReceiver f58a;

        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                h.this.d();
            }
        }

        public h() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.f58a;
            if (broadcastReceiver != null) {
                try {
                    m.this.f45e.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f58a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public void e() {
            a();
            IntentFilter b2 = b();
            if (b2 != null && b2.countActions() != 0) {
                if (this.f58a == null) {
                    this.f58a = new a();
                }
                m.this.f45e.registerReceiver(this.f58a, b2);
            }
        }
    }

    /* loaded from: classes.dex */
    public class i extends h {

        /* renamed from: c  reason: collision with root package name */
        public final v f61c;

        public i(v vVar) {
            super();
            this.f61c = vVar;
        }

        @Override // a.b.c.m.h
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x00ec A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
        @Override // a.b.c.m.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int c() {
            /*
                Method dump skipped, instructions count: 238
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: a.b.c.m.i.c():int");
        }

        @Override // a.b.c.m.h
        public void d() {
            m.this.B();
        }
    }

    /* loaded from: classes.dex */
    public class j extends ContentFrameLayout {
        public j(Context context) {
            super(context, null);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return m.this.H(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                    m mVar = m.this;
                    mVar.G(mVar.P(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(a.b.d.a.a.b(getContext(), i));
        }
    }

    /* loaded from: classes.dex */
    public static final class k {

        /* renamed from: a  reason: collision with root package name */
        public int f63a;

        /* renamed from: b  reason: collision with root package name */
        public int f64b;

        /* renamed from: c  reason: collision with root package name */
        public int f65c;

        /* renamed from: d  reason: collision with root package name */
        public int f66d;

        /* renamed from: e  reason: collision with root package name */
        public ViewGroup f67e;

        /* renamed from: f  reason: collision with root package name */
        public View f68f;

        /* renamed from: g  reason: collision with root package name */
        public View f69g;
        public a.b.h.i.g h;
        public a.b.h.i.e i;
        public Context j;
        public boolean k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o = false;
        public boolean p;
        public Bundle q;

        public k(int i) {
            this.f63a = i;
        }

        public void a(a.b.h.i.g gVar) {
            a.b.h.i.e eVar;
            a.b.h.i.g gVar2 = this.h;
            if (gVar != gVar2) {
                if (gVar2 != null) {
                    gVar2.u(this.i);
                }
                this.h = gVar;
                if (gVar != null && (eVar = this.i) != null) {
                    gVar.b(eVar, gVar.f243a);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public final class l implements m.a {
        public l() {
        }

        @Override // a.b.h.i.m.a
        public void a(a.b.h.i.g gVar, boolean z) {
            a.b.h.i.g k = gVar.k();
            boolean z2 = k != gVar;
            m mVar = m.this;
            if (z2) {
                gVar = k;
            }
            k M = mVar.M(gVar);
            if (M == null) {
                return;
            }
            if (z2) {
                m.this.E(M.f63a, M, k);
                m.this.G(M, true);
                return;
            }
            m.this.G(M, z);
        }

        @Override // a.b.h.i.m.a
        public boolean b(a.b.h.i.g gVar) {
            Window.Callback Q;
            if (gVar != null) {
                return true;
            }
            m mVar = m.this;
            if (!mVar.z || (Q = mVar.Q()) == null || m.this.L) {
                return true;
            }
            Q.onMenuOpened(108, gVar);
            return true;
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        boolean z2 = i2 < 21;
        a0 = z2;
        b0 = new int[]{16842836};
        if (i2 >= 21 && i2 <= 25) {
            z = true;
        }
        d0 = z;
        if (z2 && !c0) {
            Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
            c0 = true;
        }
    }

    public m(Context context, Window window, a.b.c.k kVar, Object obj) {
        a.b.c.j jVar = null;
        this.M = -100;
        this.f45e = context;
        this.h = kVar;
        this.f44d = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof a.b.c.j)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        jVar = (a.b.c.j) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (jVar != null) {
                this.M = jVar.q().g();
            }
        }
        if (this.M == -100) {
            a.e.h hVar = (a.e.h) Z;
            Integer num = (Integer) hVar.get(this.f44d.getClass());
            if (num != null) {
                this.M = num.intValue();
                hVar.remove(this.f44d.getClass());
            }
        }
        if (window != null) {
            D(window);
        }
        a.b.i.j.e();
    }

    @Override // a.b.c.l
    public final void A(CharSequence charSequence) {
        this.k = charSequence;
        c0 c0Var = this.l;
        if (c0Var != null) {
            c0Var.setWindowTitle(charSequence);
            return;
        }
        a.b.c.a aVar = this.i;
        if (aVar != null) {
            aVar.p(charSequence);
            return;
        }
        TextView textView = this.v;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public boolean B() {
        return C(true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:5|(1:7)(1:8)|9|(2:(2:(1:(1:(3:16|(1:18)|19)(2:20|21)))(1:(1:25))|26)|27)|28|(1:(1:31)(1:32))(1:33)|34|(2:38|(13:40|51|(12:59|213|60|61|65|(2:72|(4:74|(3:76|(1:78)(3:79|(3:221|87|(4:93|94|(1:96)(1:97)|98))|100)|99)|102|103))|(1:188)(7:106|(2:110|(4:112|(3:229|114|117)|118|(4:219|120|121|(5:125|(3:211|127|130)|131|(2:217|133)|(1:137))))(2:138|(5:140|(3:225|142|145)|146|(2:209|148)|(1:152))(2:153|(4:155|(3:223|157|160)|161|(4:227|163|164|(1:168))))))|169|(2:171|(3:173|(2:176|(2:178|(2:180|(1:182))(1:184)))|187))|174|(0)|187)|(2:190|(1:192))|(1:194)(2:195|(1:197))|198|(3:200|(1:202)|203)(2:204|(1:206))|207)|64|65|(3:70|72|(0))|(0)|188|(0)|(0)(0)|198|(0)(0)|207)(4:215|41|(1:46)(1:45)|47))|50|51|(0)|55|57|59|213|60|61|65|(0)|(0)|188|(0)|(0)(0)|198|(0)(0)|207) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ac, code lost:
        if (r0 != false) goto L_0x01b1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x02ef, code lost:
        if (r3 != false) goto L_0x02f6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x02f4, code lost:
        if (r19.K != false) goto L_0x02f6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x02f6, code lost:
        r0.onConfigurationChanged(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e5, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e6, code lost:
        android.util.Log.e("AppCompatDelegate", "updateForNightMode. Calling applyOverrideConfiguration() failed with an exception. Will fall back to using Resources.updateConfiguration()", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean C(boolean r20) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.c.m.C(boolean):boolean");
    }

    public final void D(Window window) {
        if (this.f46f == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof f)) {
                f fVar = new f(callback);
                this.f47g = fVar;
                window.setCallback(fVar);
                x0 p = x0.p(this.f45e, null, b0);
                Drawable h2 = p.h(0);
                if (h2 != null) {
                    window.setBackgroundDrawable(h2);
                }
                p.f490b.recycle();
                this.f46f = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public void E(int i2, k kVar, Menu menu) {
        if (menu == null && kVar != null) {
            menu = kVar.h;
        }
        if ((kVar == null || kVar.m) && !this.L) {
            this.f47g.f197b.onPanelClosed(i2, menu);
        }
    }

    public void F(a.b.h.i.g gVar) {
        if (!this.E) {
            this.E = true;
            this.l.l();
            Window.Callback Q = Q();
            if (Q != null && !this.L) {
                Q.onPanelClosed(108, gVar);
            }
            this.E = false;
        }
    }

    public void G(k kVar, boolean z) {
        ViewGroup viewGroup;
        c0 c0Var;
        if (!z || kVar.f63a != 0 || (c0Var = this.l) == null || !c0Var.c()) {
            WindowManager windowManager = (WindowManager) this.f45e.getSystemService("window");
            if (!(windowManager == null || !kVar.m || (viewGroup = kVar.f67e) == null)) {
                windowManager.removeView(viewGroup);
                if (z) {
                    E(kVar.f63a, kVar, null);
                }
            }
            kVar.k = false;
            kVar.l = false;
            kVar.m = false;
            kVar.f68f = null;
            kVar.o = true;
            if (this.G == kVar) {
                this.G = null;
                return;
            }
            return;
        }
        F(kVar.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean H(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.c.m.H(android.view.KeyEvent):boolean");
    }

    public void I(int i2) {
        k P = P(i2);
        if (P.h != null) {
            Bundle bundle = new Bundle();
            P.h.w(bundle);
            if (bundle.size() > 0) {
                P.q = bundle;
            }
            P.h.z();
            P.h.clear();
        }
        P.p = true;
        P.o = true;
        if ((i2 == 108 || i2 == 0) && this.l != null) {
            k P2 = P(0);
            P2.k = false;
            V(P2, null);
        }
    }

    public void J() {
        r rVar = this.s;
        if (rVar != null) {
            rVar.b();
        }
    }

    public final void K() {
        ViewGroup viewGroup;
        Throwable e2;
        int[] iArr = a.b.b.j;
        if (!this.t) {
            TypedArray obtainStyledAttributes = this.f45e.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(115)) {
                if (obtainStyledAttributes.getBoolean(124, false)) {
                    u(1);
                } else if (obtainStyledAttributes.getBoolean(115, false)) {
                    u(108);
                }
                if (obtainStyledAttributes.getBoolean(116, false)) {
                    u(109);
                }
                if (obtainStyledAttributes.getBoolean(117, false)) {
                    u(10);
                }
                this.C = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                L();
                this.f46f.getDecorView();
                LayoutInflater from = LayoutInflater.from(this.f45e);
                if (this.D) {
                    viewGroup = (ViewGroup) from.inflate(this.B ? R.layout.abc_screen_simple_overlay_action_mode : R.layout.abc_screen_simple, (ViewGroup) null);
                    if (Build.VERSION.SDK_INT >= 21) {
                        a.h.j.m.A(viewGroup, new n(this));
                    } else {
                        ((g0) viewGroup).setOnFitSystemWindowsListener(new o(this));
                    }
                } else if (this.C) {
                    viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                    this.A = false;
                    this.z = false;
                } else if (this.z) {
                    TypedValue typedValue = new TypedValue();
                    this.f45e.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new a.b.h.c(this.f45e, typedValue.resourceId) : this.f45e).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
                    c0 c0Var = (c0) viewGroup.findViewById(R.id.decor_content_parent);
                    this.l = c0Var;
                    c0Var.setWindowCallback(Q());
                    if (this.A) {
                        this.l.k(109);
                    }
                    if (this.x) {
                        this.l.k(2);
                    }
                    if (this.y) {
                        this.l.k(5);
                    }
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    if (this.l == null) {
                        this.v = (TextView) viewGroup.findViewById(R.id.title);
                    }
                    Method method = d1.f332a;
                    try {
                        Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
                        if (!method2.isAccessible()) {
                            method2.setAccessible(true);
                        }
                        method2.invoke(viewGroup, new Object[0]);
                    } catch (IllegalAccessException e3) {
                        e2 = e3;
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
                    } catch (NoSuchMethodException unused) {
                        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
                    } catch (InvocationTargetException e4) {
                        e2 = e4;
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.f46f.findViewById(16908290);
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
                    this.f46f.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new p(this));
                    this.u = viewGroup;
                    Object obj = this.f44d;
                    CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.k;
                    if (!TextUtils.isEmpty(title)) {
                        c0 c0Var2 = this.l;
                        if (c0Var2 != null) {
                            c0Var2.setWindowTitle(title);
                        } else {
                            a.b.c.a aVar = this.i;
                            if (aVar != null) {
                                aVar.p(title);
                            } else {
                                TextView textView = this.v;
                                if (textView != null) {
                                    textView.setText(title);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.u.findViewById(16908290);
                    View decorView = this.f46f.getDecorView();
                    contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    if (a.h.j.m.m(contentFrameLayout2)) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = this.f45e.obtainStyledAttributes(iArr);
                    obtainStyledAttributes2.getValue(122, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(123, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(120)) {
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(118)) {
                        obtainStyledAttributes2.getValue(118, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(119)) {
                        obtainStyledAttributes2.getValue(119, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.t = true;
                    k P = P(0);
                    if (!this.L && P.h == null) {
                        S(108);
                        return;
                    }
                    return;
                }
                StringBuilder i2 = b.a.a.a.a.i("AppCompat does not support the current theme features: { windowActionBar: ");
                i2.append(this.z);
                i2.append(", windowActionBarOverlay: ");
                i2.append(this.A);
                i2.append(", android:windowIsFloating: ");
                i2.append(this.C);
                i2.append(", windowActionModeOverlay: ");
                i2.append(this.B);
                i2.append(", windowNoTitle: ");
                i2.append(this.D);
                i2.append(" }");
                throw new IllegalArgumentException(i2.toString());
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void L() {
        if (this.f46f == null) {
            Object obj = this.f44d;
            if (obj instanceof Activity) {
                D(((Activity) obj).getWindow());
            }
        }
        if (this.f46f == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public k M(Menu menu) {
        k[] kVarArr = this.F;
        int length = kVarArr != null ? kVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            k kVar = kVarArr[i2];
            if (kVar != null && kVar.h == menu) {
                return kVar;
            }
        }
        return null;
    }

    public final Context N() {
        R();
        a.b.c.a aVar = this.i;
        Context e2 = aVar != null ? aVar.e() : null;
        return e2 == null ? this.f45e : e2;
    }

    public final h O() {
        if (this.Q == null) {
            Context context = this.f45e;
            if (v.f97d == null) {
                Context applicationContext = context.getApplicationContext();
                v.f97d = new v(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.Q = new i(v.f97d);
        }
        return this.Q;
    }

    public k P(int i2) {
        k[] kVarArr = this.F;
        if (kVarArr == null || kVarArr.length <= i2) {
            k[] kVarArr2 = new k[i2 + 1];
            if (kVarArr != null) {
                System.arraycopy(kVarArr, 0, kVarArr2, 0, kVarArr.length);
            }
            this.F = kVarArr2;
            kVarArr = kVarArr2;
        }
        k kVar = kVarArr[i2];
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(i2);
        kVarArr[i2] = kVar2;
        return kVar2;
    }

    public final Window.Callback Q() {
        return this.f46f.getCallback();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R() {
        /*
            r3 = this;
            r3.K()
            boolean r0 = r3.z
            if (r0 == 0) goto L_0x0037
            a.b.c.a r0 = r3.i
            if (r0 == 0) goto L_0x000c
            goto L_0x0037
        L_0x000c:
            java.lang.Object r0 = r3.f44d
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x0020
            a.b.c.w r0 = new a.b.c.w
            java.lang.Object r1 = r3.f44d
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r2 = r3.A
            r0.<init>(r1, r2)
        L_0x001d:
            r3.i = r0
            goto L_0x002e
        L_0x0020:
            boolean r0 = r0 instanceof android.app.Dialog
            if (r0 == 0) goto L_0x002e
            a.b.c.w r0 = new a.b.c.w
            java.lang.Object r1 = r3.f44d
            android.app.Dialog r1 = (android.app.Dialog) r1
            r0.<init>(r1)
            goto L_0x001d
        L_0x002e:
            a.b.c.a r0 = r3.i
            if (r0 == 0) goto L_0x0037
            boolean r1 = r3.V
            r0.l(r1)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.c.m.R():void");
    }

    public final void S(int i2) {
        this.T = (1 << i2) | this.T;
        if (!this.S) {
            View decorView = this.f46f.getDecorView();
            Runnable runnable = this.U;
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            decorView.postOnAnimation(runnable);
            this.S = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0147, code lost:
        if (r14 != null) goto L_0x0149;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T(a.b.c.m.k r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.c.m.T(a.b.c.m$k, android.view.KeyEvent):void");
    }

    public final boolean U(k kVar, int i2, KeyEvent keyEvent, int i3) {
        a.b.h.i.g gVar;
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((kVar.k || V(kVar, keyEvent)) && (gVar = kVar.h) != null) {
            z = gVar.performShortcut(i2, keyEvent, i3);
        }
        if (z && (i3 & 1) == 0 && this.l == null) {
            G(kVar, true);
        }
        return z;
    }

    public final boolean V(k kVar, KeyEvent keyEvent) {
        c0 c0Var;
        c0 c0Var2;
        c0 c0Var3;
        Resources.Theme theme;
        c0 c0Var4;
        if (this.L) {
            return false;
        }
        if (kVar.k) {
            return true;
        }
        k kVar2 = this.G;
        if (!(kVar2 == null || kVar2 == kVar)) {
            G(kVar2, false);
        }
        Window.Callback Q = Q();
        if (Q != null) {
            kVar.f69g = Q.onCreatePanelView(kVar.f63a);
        }
        int i2 = kVar.f63a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (c0Var4 = this.l) != null) {
            c0Var4.f();
        }
        if (kVar.f69g == null && (!z || !(this.i instanceof t))) {
            a.b.h.i.g gVar = kVar.h;
            if (gVar == null || kVar.p) {
                if (gVar == null) {
                    Context context = this.f45e;
                    int i3 = kVar.f63a;
                    if ((i3 == 0 || i3 == 108) && this.l != null) {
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
                            a.b.h.c cVar = new a.b.h.c(context, 0);
                            cVar.getTheme().setTo(theme);
                            context = cVar;
                        }
                    }
                    a.b.h.i.g gVar2 = new a.b.h.i.g(context);
                    gVar2.f247e = this;
                    kVar.a(gVar2);
                    if (kVar.h == null) {
                        return false;
                    }
                }
                if (z && (c0Var3 = this.l) != null) {
                    if (this.m == null) {
                        this.m = new d();
                    }
                    c0Var3.a(kVar.h, this.m);
                }
                kVar.h.z();
                if (!Q.onCreatePanelMenu(kVar.f63a, kVar.h)) {
                    kVar.a(null);
                    if (z && (c0Var2 = this.l) != null) {
                        c0Var2.a(null, this.m);
                    }
                    return false;
                }
                kVar.p = false;
            }
            kVar.h.z();
            Bundle bundle = kVar.q;
            if (bundle != null) {
                kVar.h.v(bundle);
                kVar.q = null;
            }
            if (!Q.onPreparePanel(0, kVar.f69g, kVar.h)) {
                if (z && (c0Var = this.l) != null) {
                    c0Var.a(null, this.m);
                }
                kVar.h.y();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            kVar.n = z2;
            kVar.h.setQwertyMode(z2);
            kVar.h.y();
        }
        kVar.k = true;
        kVar.l = false;
        this.G = kVar;
        return true;
    }

    public final boolean W() {
        ViewGroup viewGroup;
        return this.t && (viewGroup = this.u) != null && a.h.j.m.m(viewGroup);
    }

    public final void X() {
        if (this.t) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public int Y(int i2) {
        boolean z;
        ActionBarContextView actionBarContextView = this.p;
        int i3 = 0;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p.getLayoutParams();
            boolean z2 = true;
            if (this.p.isShown()) {
                if (this.W == null) {
                    this.W = new Rect();
                    this.X = new Rect();
                }
                Rect rect = this.W;
                Rect rect2 = this.X;
                rect.set(0, i2, 0, 0);
                d1.a(this.u, rect, rect2);
                if (marginLayoutParams.topMargin != (rect2.top == 0 ? i2 : 0)) {
                    marginLayoutParams.topMargin = i2;
                    View view = this.w;
                    if (view == null) {
                        View view2 = new View(this.f45e);
                        this.w = view2;
                        view2.setBackgroundColor(this.f45e.getResources().getColor(R.color.abc_input_method_navigation_guard));
                        this.u.addView(this.w, -1, new ViewGroup.LayoutParams(-1, i2));
                    } else {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams.height != i2) {
                            layoutParams.height = i2;
                            this.w.setLayoutParams(layoutParams);
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.w == null) {
                    z2 = false;
                }
                if (!this.B && z2) {
                    i2 = 0;
                }
                z = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z2 = false;
            }
            if (z2) {
                this.p.setLayoutParams(marginLayoutParams);
            }
        }
        View view3 = this.w;
        if (view3 != null) {
            if (!z) {
                i3 = 8;
            }
            view3.setVisibility(i3);
        }
        return i2;
    }

    @Override // a.b.h.i.g.a
    public boolean a(a.b.h.i.g gVar, MenuItem menuItem) {
        k M;
        Window.Callback Q = Q();
        if (Q == null || this.L || (M = M(gVar.k())) == null) {
            return false;
        }
        return Q.onMenuItemSelected(M.f63a, menuItem);
    }

    @Override // a.b.h.i.g.a
    public void b(a.b.h.i.g gVar) {
        c0 c0Var = this.l;
        if (c0Var == null || !c0Var.g() || (ViewConfiguration.get(this.f45e).hasPermanentMenuKey() && !this.l.b())) {
            k P = P(0);
            P.o = true;
            G(P, false);
            T(P, null);
            return;
        }
        Window.Callback Q = Q();
        if (this.l.c()) {
            this.l.d();
            if (!this.L) {
                Q.onPanelClosed(108, P(0).h);
            }
        } else if (Q != null && !this.L) {
            if (this.S && (1 & this.T) != 0) {
                this.f46f.getDecorView().removeCallbacks(this.U);
                this.U.run();
            }
            k P2 = P(0);
            a.b.h.i.g gVar2 = P2.h;
            if (gVar2 != null && !P2.p && Q.onPreparePanel(0, P2.f69g, gVar2)) {
                Q.onMenuOpened(108, P2.h);
                this.l.e();
            }
        }
    }

    @Override // a.b.c.l
    public void c(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        ((ViewGroup) this.u.findViewById(16908290)).addView(view, layoutParams);
        this.f47g.f197b.onContentChanged();
    }

    @Override // a.b.c.l
    public void d(Context context) {
        C(false);
        this.I = true;
    }

    @Override // a.b.c.l
    public <T extends View> T e(int i2) {
        K();
        return (T) this.f46f.findViewById(i2);
    }

    @Override // a.b.c.l
    public final c.a f() {
        return new c();
    }

    @Override // a.b.c.l
    public int g() {
        return this.M;
    }

    @Override // a.b.c.l
    public MenuInflater h() {
        if (this.j == null) {
            R();
            a.b.c.a aVar = this.i;
            this.j = new a.b.h.f(aVar != null ? aVar.e() : this.f45e);
        }
        return this.j;
    }

    @Override // a.b.c.l
    public a.b.c.a i() {
        R();
        return this.i;
    }

    @Override // a.b.c.l
    public void j() {
        LayoutInflater from = LayoutInflater.from(this.f45e);
        if (from.getFactory() == null) {
            a.h.b.g.O(from, this);
        } else if (!(from.getFactory2() instanceof m)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // a.b.c.l
    public void k() {
        R();
        a.b.c.a aVar = this.i;
        if (aVar == null || !aVar.f()) {
            S(0);
        }
    }

    @Override // a.b.c.l
    public void l(Configuration configuration) {
        if (this.z && this.t) {
            R();
            a.b.c.a aVar = this.i;
            if (aVar != null) {
                aVar.g(configuration);
            }
        }
        a.b.i.j a2 = a.b.i.j.a();
        Context context = this.f45e;
        synchronized (a2) {
            n0 n0Var = a2.f382a;
            synchronized (n0Var) {
                a.e.e<WeakReference<Drawable.ConstantState>> eVar = n0Var.f414d.get(context);
                if (eVar != null) {
                    eVar.b();
                }
            }
        }
        C(false);
    }

    @Override // a.b.c.l
    public void m(Bundle bundle) {
        this.I = true;
        C(false);
        L();
        Object obj = this.f44d;
        if (obj instanceof Activity) {
            String str = null;
            try {
                Activity activity = (Activity) obj;
                try {
                    str = a.h.b.g.z(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                a.b.c.a aVar = this.i;
                if (aVar == null) {
                    this.V = true;
                } else {
                    aVar.l(true);
                }
            }
        }
        this.J = true;
    }

    @Override // a.b.c.l
    public void n() {
        synchronized (a.b.c.l.f43c) {
            a.b.c.l.t(this);
        }
        if (this.S) {
            this.f46f.getDecorView().removeCallbacks(this.U);
        }
        this.K = false;
        this.L = true;
        a.b.c.a aVar = this.i;
        if (aVar != null) {
            aVar.h();
        }
        h hVar = this.Q;
        if (hVar != null) {
            hVar.a();
        }
        h hVar2 = this.R;
        if (hVar2 != null) {
            hVar2.a();
        }
    }

    @Override // a.b.c.l
    public void o(Bundle bundle) {
        K();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
        if (((org.xmlpull.v1.XmlPullParser) r12).getDepth() > 1) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0168, code lost:
        if (r10.equals("ImageButton") == false) goto L_0x0197;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0235 A[Catch: all -> 0x0241, Exception -> 0x0249, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0249, all -> 0x0241, blocks: (B:117:0x0207, B:120:0x0216, B:122:0x021b, B:127:0x0235), top: B:146:0x0207 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ab  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x0249 -> B:145:0x024f). Please submit an issue!!! */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.c.m.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // a.b.c.l
    public void p() {
        R();
        a.b.c.a aVar = this.i;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    @Override // a.b.c.l
    public void q(Bundle bundle) {
        if (this.M != -100) {
            ((a.e.h) Z).put(this.f44d.getClass(), Integer.valueOf(this.M));
        }
    }

    @Override // a.b.c.l
    public void r() {
        this.K = true;
        B();
        synchronized (a.b.c.l.f43c) {
            a.b.c.l.t(this);
            a.b.c.l.f42b.add(new WeakReference<>(this));
        }
    }

    @Override // a.b.c.l
    public void s() {
        this.K = false;
        synchronized (a.b.c.l.f43c) {
            a.b.c.l.t(this);
        }
        R();
        a.b.c.a aVar = this.i;
        if (aVar != null) {
            aVar.o(false);
        }
        if (this.f44d instanceof Dialog) {
            h hVar = this.Q;
            if (hVar != null) {
                hVar.a();
            }
            h hVar2 = this.R;
            if (hVar2 != null) {
                hVar2.a();
            }
        }
    }

    @Override // a.b.c.l
    public boolean u(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = 109;
        }
        if (this.D && i2 == 108) {
            return false;
        }
        if (this.z && i2 == 1) {
            this.z = false;
        }
        if (i2 == 1) {
            X();
            this.D = true;
            return true;
        } else if (i2 == 2) {
            X();
            this.x = true;
            return true;
        } else if (i2 == 5) {
            X();
            this.y = true;
            return true;
        } else if (i2 == 10) {
            X();
            this.B = true;
            return true;
        } else if (i2 == 108) {
            X();
            this.z = true;
            return true;
        } else if (i2 != 109) {
            return this.f46f.requestFeature(i2);
        } else {
            X();
            this.A = true;
            return true;
        }
    }

    @Override // a.b.c.l
    public void v(int i2) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.u.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f45e).inflate(i2, viewGroup);
        this.f47g.f197b.onContentChanged();
    }

    @Override // a.b.c.l
    public void w(View view) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.u.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f47g.f197b.onContentChanged();
    }

    @Override // a.b.c.l
    public void x(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.u.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f47g.f197b.onContentChanged();
    }

    @Override // a.b.c.l
    public void y(Toolbar toolbar) {
        Window window;
        Window.Callback callback;
        if (this.f44d instanceof Activity) {
            R();
            a.b.c.a aVar = this.i;
            if (!(aVar instanceof w)) {
                this.j = null;
                if (aVar != null) {
                    aVar.h();
                }
                if (toolbar != null) {
                    Object obj = this.f44d;
                    t tVar = new t(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : this.k, this.f47g);
                    this.i = tVar;
                    window = this.f46f;
                    callback = tVar.f82c;
                } else {
                    this.i = null;
                    window = this.f46f;
                    callback = this.f47g;
                }
                window.setCallback(callback);
                k();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    @Override // a.b.c.l
    public void z(int i2) {
        this.N = i2;
    }

    /* loaded from: classes.dex */
    public class f extends a.b.h.h {
        public f(Window.Callback callback) {
            super(callback);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final android.view.ActionMode a(android.view.ActionMode.Callback r10) {
            /*
                Method dump skipped, instructions count: 432
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: a.b.c.m.f.a(android.view.ActionMode$Callback):android.view.ActionMode");
        }

        @Override // a.b.h.h, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return m.this.H(keyEvent) || this.f197b.dispatchKeyEvent(keyEvent);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
            if (r6 != false) goto L_0x001d;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
        @Override // a.b.h.h, android.view.Window.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean dispatchKeyShortcutEvent(android.view.KeyEvent r6) {
            /*
                r5 = this;
                android.view.Window$Callback r0 = r5.f197b
                boolean r0 = r0.dispatchKeyShortcutEvent(r6)
                r1 = 0
                r2 = 1
                if (r0 != 0) goto L_0x004f
                a.b.c.m r0 = a.b.c.m.this
                int r3 = r6.getKeyCode()
                r0.R()
                a.b.c.a r4 = r0.i
                if (r4 == 0) goto L_0x001f
                boolean r3 = r4.i(r3, r6)
                if (r3 == 0) goto L_0x001f
            L_0x001d:
                r6 = 1
                goto L_0x004d
            L_0x001f:
                a.b.c.m$k r3 = r0.G
                if (r3 == 0) goto L_0x0034
                int r4 = r6.getKeyCode()
                boolean r3 = r0.U(r3, r4, r6, r2)
                if (r3 == 0) goto L_0x0034
                a.b.c.m$k r6 = r0.G
                if (r6 == 0) goto L_0x001d
                r6.l = r2
                goto L_0x001d
            L_0x0034:
                a.b.c.m$k r3 = r0.G
                if (r3 != 0) goto L_0x004c
                a.b.c.m$k r3 = r0.P(r1)
                r0.V(r3, r6)
                int r4 = r6.getKeyCode()
                boolean r6 = r0.U(r3, r4, r6, r2)
                r3.k = r1
                if (r6 == 0) goto L_0x004c
                goto L_0x001d
            L_0x004c:
                r6 = 0
            L_0x004d:
                if (r6 == 0) goto L_0x0050
            L_0x004f:
                r1 = 1
            L_0x0050:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: a.b.c.m.f.dispatchKeyShortcutEvent(android.view.KeyEvent):boolean");
        }

        @Override // a.b.h.h, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // a.b.h.h, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof a.b.h.i.g)) {
                return this.f197b.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // a.b.h.h, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            this.f197b.onMenuOpened(i, menu);
            m mVar = m.this;
            mVar.getClass();
            if (i == 108) {
                mVar.R();
                a.b.c.a aVar = mVar.i;
                if (aVar != null) {
                    aVar.c(true);
                }
            }
            return true;
        }

        @Override // a.b.h.h, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            this.f197b.onPanelClosed(i, menu);
            m mVar = m.this;
            mVar.getClass();
            if (i == 108) {
                mVar.R();
                a.b.c.a aVar = mVar.i;
                if (aVar != null) {
                    aVar.c(false);
                }
            } else if (i == 0) {
                k P = mVar.P(i);
                if (P.m) {
                    mVar.G(P, false);
                }
            }
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            a.b.h.i.g gVar = menu instanceof a.b.h.i.g ? (a.b.h.i.g) menu : null;
            if (i == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.x = true;
            }
            boolean onPreparePanel = this.f197b.onPreparePanel(i, view, menu);
            if (gVar != null) {
                gVar.x = false;
            }
            return onPreparePanel;
        }

        @Override // a.b.h.h, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            a.b.h.i.g gVar = m.this.P(0).h;
            if (gVar != null) {
                this.f197b.onProvideKeyboardShortcuts(list, gVar, i);
            } else {
                this.f197b.onProvideKeyboardShortcuts(list, menu, i);
            }
        }

        @Override // a.b.h.h, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            m.this.getClass();
            return a(callback);
        }

        @Override // a.b.h.h, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            m.this.getClass();
            if (i != 0) {
                return this.f197b.onWindowStartingActionMode(callback, i);
            }
            return a(callback);
        }
    }
}

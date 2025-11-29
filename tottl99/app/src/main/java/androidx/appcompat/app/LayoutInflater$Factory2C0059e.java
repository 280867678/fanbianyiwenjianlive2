package androidx.appcompat.app;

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
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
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
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.view.menu.AbstractC0133n;
import androidx.appcompat.view.menu.C0113e;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.widget.AbstractC0255p;
import androidx.appcompat.widget.AbstractC0261t;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0229g;
import androidx.appcompat.widget.C0231g0;
import androidx.appcompat.widget.C0245l0;
import androidx.appcompat.widget.C0247m0;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.app.C0422a;
import androidx.core.app.C0437f;
import androidx.core.content.C0453b;
import androidx.core.content.p005d.C0466f;
import androidx.core.widget.C0495h;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0610h;
import com.p381uc.crashsdk.export.LogType;
import java.lang.Thread;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import p006b.p007a.C0845a;
import p006b.p007a.C0847c;
import p006b.p007a.C0850f;
import p006b.p007a.C0851g;
import p006b.p007a.C0853i;
import p006b.p007a.C0854j;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p007a.p014o.AbstractC0876b;
import p006b.p007a.p014o.C0879d;
import p006b.p007a.p014o.C0880e;
import p006b.p007a.p014o.C0881f;
import p006b.p007a.p014o.C0883g;
import p006b.p007a.p014o.Window$CallbackC0888i;
import p006b.p020d.C0921g;
import p006b.p028g.p037k.C1058c;
import p006b.p028g.p038l.AbstractC1126q;
import p006b.p028g.p038l.C1067a0;
import p006b.p028g.p038l.C1076c0;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1094f;
import p006b.p028g.p038l.C1116g;
import p006b.p028g.p038l.C1132w;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: androidx.appcompat.app.e */
/* loaded from: classes.dex */
public class LayoutInflater$Factory2C0059e extends AbstractC0058d implements C0116g.AbstractC0117a, LayoutInflater.Factory2 {

    /* renamed from: d */
    private static final C0921g<String, Integer> f233d = new C0921g<>();

    /* renamed from: e */
    private static final boolean f234e;

    /* renamed from: f */
    private static final int[] f235f;

    /* renamed from: g */
    private static final boolean f236g;

    /* renamed from: h */
    private static final boolean f237h;

    /* renamed from: i */
    private static boolean f238i;

    /* renamed from: A */
    private boolean f239A;

    /* renamed from: B */
    ViewGroup f240B;

    /* renamed from: C */
    private TextView f241C;

    /* renamed from: D */
    private View f242D;

    /* renamed from: G */
    private boolean f243G;

    /* renamed from: H */
    private boolean f244H;

    /* renamed from: I */
    boolean f245I;

    /* renamed from: J */
    boolean f246J;

    /* renamed from: K */
    boolean f247K;

    /* renamed from: L */
    boolean f248L;

    /* renamed from: M */
    boolean f249M;

    /* renamed from: N */
    private boolean f250N;

    /* renamed from: O */
    private C0081s[] f251O;

    /* renamed from: P */
    private C0081s f252P;

    /* renamed from: Q */
    private boolean f253Q;

    /* renamed from: R */
    private boolean f254R;

    /* renamed from: S */
    private boolean f255S;

    /* renamed from: T */
    private boolean f256T;

    /* renamed from: U */
    boolean f257U;

    /* renamed from: V */
    private int f258V;

    /* renamed from: W */
    private int f259W;

    /* renamed from: X */
    private boolean f260X;

    /* renamed from: Y */
    private boolean f261Y;

    /* renamed from: Z */
    private AbstractC0073l f262Z;

    /* renamed from: a0 */
    private AbstractC0073l f263a0;

    /* renamed from: b0 */
    boolean f264b0;

    /* renamed from: c0 */
    int f265c0;

    /* renamed from: d0 */
    private final Runnable f266d0;

    /* renamed from: e0 */
    private boolean f267e0;

    /* renamed from: f0 */
    private Rect f268f0;

    /* renamed from: g0 */
    private Rect f269g0;

    /* renamed from: h0 */
    private C0085g f270h0;

    /* renamed from: j */
    final Object f271j;

    /* renamed from: k */
    final Context f272k;

    /* renamed from: l */
    Window f273l;

    /* renamed from: m */
    private C0071j f274m;

    /* renamed from: n */
    final AbstractC0057c f275n;

    /* renamed from: o */
    AbstractC0051a f276o;

    /* renamed from: p */
    MenuInflater f277p;

    /* renamed from: q */
    private CharSequence f278q;

    /* renamed from: r */
    private AbstractC0255p f279r;

    /* renamed from: s */
    private C0068h f280s;

    /* renamed from: t */
    private C0082t f281t;

    /* renamed from: u */
    AbstractC0876b f282u;

    /* renamed from: v */
    ActionBarContextView f283v;

    /* renamed from: w */
    PopupWindow f284w;

    /* renamed from: x */
    Runnable f285x;

    /* renamed from: y */
    C1067a0 f286y;

    /* renamed from: z */
    private boolean f287z;

    /* renamed from: androidx.appcompat.app.e$a */
    /* loaded from: classes.dex */
    class C0060a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a */
        final /* synthetic */ Thread.UncaughtExceptionHandler f288a;

        C0060a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f288a = uncaughtExceptionHandler;
        }

        /* renamed from: a */
        private boolean m316a(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (!m316a(th)) {
                this.f288a.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.f288a.uncaughtException(thread, notFoundException);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.app.e$b */
    /* loaded from: classes.dex */
    public class RunnableC0061b implements Runnable {
        RunnableC0061b() {
            LayoutInflater$Factory2C0059e.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e = LayoutInflater$Factory2C0059e.this;
            if ((layoutInflater$Factory2C0059e.f265c0 & 1) != 0) {
                layoutInflater$Factory2C0059e.mo309V(0);
            }
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e2 = LayoutInflater$Factory2C0059e.this;
            if ((layoutInflater$Factory2C0059e2.f265c0 & 4096) != 0) {
                layoutInflater$Factory2C0059e2.mo309V(108);
            }
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e3 = LayoutInflater$Factory2C0059e.this;
            layoutInflater$Factory2C0059e3.f264b0 = false;
            layoutInflater$Factory2C0059e3.f265c0 = 0;
        }
    }

    /* renamed from: androidx.appcompat.app.e$c */
    /* loaded from: classes.dex */
    public class C0062c implements AbstractC1126q {
        C0062c() {
            LayoutInflater$Factory2C0059e.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1126q
        /* renamed from: a */
        public C1084e0 mo332a(View view, C1084e0 c1084e0) {
            int mo5959h = c1084e0.mo5959h();
            int mo303M0 = LayoutInflater$Factory2C0059e.this.mo303M0(c1084e0, null);
            if (mo5959h != mo303M0) {
                c1084e0 = c1084e0.mo5965n(c1084e0.mo5957f(), mo303M0, c1084e0.mo5958g(), c1084e0.mo5955e());
            }
            return C1132w.m6291Z(view, c1084e0);
        }
    }

    /* renamed from: androidx.appcompat.app.e$d */
    /* loaded from: classes.dex */
    public class C0063d implements AbstractC0261t.AbstractC0262a {
        C0063d() {
            LayoutInflater$Factory2C0059e.this = r1;
        }

        @Override // androidx.appcompat.widget.AbstractC0261t.AbstractC0262a
        /* renamed from: a */
        public void mo333a(Rect rect) {
            rect.top = LayoutInflater$Factory2C0059e.this.mo303M0(null, rect);
        }
    }

    /* renamed from: androidx.appcompat.app.e$e */
    /* loaded from: classes.dex */
    public class C0064e implements ContentFrameLayout.AbstractC0171a {
        C0064e() {
            LayoutInflater$Factory2C0059e.this = r1;
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.AbstractC0171a
        /* renamed from: a */
        public void mo334a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.AbstractC0171a
        public void onDetachedFromWindow() {
            LayoutInflater$Factory2C0059e.this.mo307T();
        }
    }

    /* renamed from: androidx.appcompat.app.e$f */
    /* loaded from: classes.dex */
    public class RunnableC0065f implements Runnable {

        /* renamed from: androidx.appcompat.app.e$f$a */
        /* loaded from: classes.dex */
        class C0066a extends C1076c0 {
            C0066a() {
                RunnableC0065f.this = r1;
            }

            @Override // p006b.p028g.p038l.AbstractC1074b0
            /* renamed from: b */
            public void mo337b(View view) {
                LayoutInflater$Factory2C0059e.this.f283v.setAlpha(1.0f);
                LayoutInflater$Factory2C0059e.this.f286y.mo5931f(null);
                LayoutInflater$Factory2C0059e.this.f286y = null;
            }

            @Override // p006b.p028g.p038l.C1076c0, p006b.p028g.p038l.AbstractC1074b0
            /* renamed from: c */
            public void mo338c(View view) {
                LayoutInflater$Factory2C0059e.this.f283v.setVisibility(0);
            }
        }

        RunnableC0065f() {
            LayoutInflater$Factory2C0059e.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e = LayoutInflater$Factory2C0059e.this;
            layoutInflater$Factory2C0059e.f284w.showAtLocation(layoutInflater$Factory2C0059e.f283v, 55, 0, 0);
            LayoutInflater$Factory2C0059e.this.mo310W();
            if (!LayoutInflater$Factory2C0059e.this.mo297E0()) {
                LayoutInflater$Factory2C0059e.this.f283v.setAlpha(1.0f);
                LayoutInflater$Factory2C0059e.this.f283v.setVisibility(0);
                return;
            }
            LayoutInflater$Factory2C0059e.this.f283v.setAlpha(0.0f);
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e2 = LayoutInflater$Factory2C0059e.this;
            layoutInflater$Factory2C0059e2.f286y = C1132w.m6298d(layoutInflater$Factory2C0059e2.f283v).mo5926a(1.0f);
            LayoutInflater$Factory2C0059e.this.f286y.mo5931f(new C0066a());
        }
    }

    /* renamed from: androidx.appcompat.app.e$g */
    /* loaded from: classes.dex */
    public class C0067g extends C1076c0 {
        C0067g() {
            LayoutInflater$Factory2C0059e.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: b */
        public void mo337b(View view) {
            LayoutInflater$Factory2C0059e.this.f283v.setAlpha(1.0f);
            LayoutInflater$Factory2C0059e.this.f286y.mo5931f(null);
            LayoutInflater$Factory2C0059e.this.f286y = null;
        }

        @Override // p006b.p028g.p038l.C1076c0, p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: c */
        public void mo338c(View view) {
            LayoutInflater$Factory2C0059e.this.f283v.setVisibility(0);
            LayoutInflater$Factory2C0059e.this.f283v.sendAccessibilityEvent(32);
            if (LayoutInflater$Factory2C0059e.this.f283v.getParent() instanceof View) {
                C1132w.m6313k0((View) LayoutInflater$Factory2C0059e.this.f283v.getParent());
            }
        }
    }

    /* renamed from: androidx.appcompat.app.e$h */
    /* loaded from: classes.dex */
    public final class C0068h implements AbstractC0131m.AbstractC0132a {
        C0068h() {
            LayoutInflater$Factory2C0059e.this = r1;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
        /* renamed from: b */
        public void mo339b(C0116g c0116g, boolean z) {
            LayoutInflater$Factory2C0059e.this.mo302M(c0116g);
        }

        @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
        /* renamed from: c */
        public boolean mo340c(C0116g c0116g) {
            Window.Callback mo317g0 = LayoutInflater$Factory2C0059e.this.mo317g0();
            if (mo317g0 != null) {
                mo317g0.onMenuOpened(108, c0116g);
                return true;
            }
            return true;
        }
    }

    /* renamed from: androidx.appcompat.app.e$i */
    /* loaded from: classes.dex */
    public class C0069i implements AbstractC0876b.AbstractC0877a {

        /* renamed from: a */
        private AbstractC0876b.AbstractC0877a f297a;

        /* renamed from: androidx.appcompat.app.e$i$a */
        /* loaded from: classes.dex */
        class C0070a extends C1076c0 {
            C0070a() {
                C0069i.this = r1;
            }

            @Override // p006b.p028g.p038l.AbstractC1074b0
            /* renamed from: b */
            public void mo337b(View view) {
                LayoutInflater$Factory2C0059e.this.f283v.setVisibility(8);
                LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e = LayoutInflater$Factory2C0059e.this;
                PopupWindow popupWindow = layoutInflater$Factory2C0059e.f284w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflater$Factory2C0059e.f283v.getParent() instanceof View) {
                    C1132w.m6313k0((View) LayoutInflater$Factory2C0059e.this.f283v.getParent());
                }
                LayoutInflater$Factory2C0059e.this.f283v.removeAllViews();
                LayoutInflater$Factory2C0059e.this.f286y.mo5931f(null);
                LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e2 = LayoutInflater$Factory2C0059e.this;
                layoutInflater$Factory2C0059e2.f286y = null;
                C1132w.m6313k0(layoutInflater$Factory2C0059e2.f240B);
            }
        }

        public C0069i(AbstractC0876b.AbstractC0877a abstractC0877a) {
            LayoutInflater$Factory2C0059e.this = r1;
            this.f297a = abstractC0877a;
        }

        @Override // p006b.p007a.p014o.AbstractC0876b.AbstractC0877a
        /* renamed from: a */
        public void mo341a(AbstractC0876b abstractC0876b) {
            this.f297a.mo341a(abstractC0876b);
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e = LayoutInflater$Factory2C0059e.this;
            if (layoutInflater$Factory2C0059e.f284w != null) {
                layoutInflater$Factory2C0059e.f273l.getDecorView().removeCallbacks(LayoutInflater$Factory2C0059e.this.f285x);
            }
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e2 = LayoutInflater$Factory2C0059e.this;
            if (layoutInflater$Factory2C0059e2.f283v != null) {
                layoutInflater$Factory2C0059e2.mo310W();
                LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e3 = LayoutInflater$Factory2C0059e.this;
                layoutInflater$Factory2C0059e3.f286y = C1132w.m6298d(layoutInflater$Factory2C0059e3.f283v).mo5926a(0.0f);
                LayoutInflater$Factory2C0059e.this.f286y.mo5931f(new C0070a());
            }
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e4 = LayoutInflater$Factory2C0059e.this;
            AbstractC0057c abstractC0057c = layoutInflater$Factory2C0059e4.f275n;
            if (abstractC0057c != null) {
                abstractC0057c.mo192j(layoutInflater$Factory2C0059e4.f282u);
            }
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e5 = LayoutInflater$Factory2C0059e.this;
            layoutInflater$Factory2C0059e5.f282u = null;
            C1132w.m6313k0(layoutInflater$Factory2C0059e5.f240B);
        }

        @Override // p006b.p007a.p014o.AbstractC0876b.AbstractC0877a
        /* renamed from: b */
        public boolean mo342b(AbstractC0876b abstractC0876b, Menu menu) {
            return this.f297a.mo342b(abstractC0876b, menu);
        }

        @Override // p006b.p007a.p014o.AbstractC0876b.AbstractC0877a
        /* renamed from: c */
        public boolean mo343c(AbstractC0876b abstractC0876b, Menu menu) {
            C1132w.m6313k0(LayoutInflater$Factory2C0059e.this.f240B);
            return this.f297a.mo343c(abstractC0876b, menu);
        }

        @Override // p006b.p007a.p014o.AbstractC0876b.AbstractC0877a
        /* renamed from: d */
        public boolean mo344d(AbstractC0876b abstractC0876b, MenuItem menuItem) {
            return this.f297a.mo344d(abstractC0876b, menuItem);
        }
    }

    /* renamed from: androidx.appcompat.app.e$j */
    /* loaded from: classes.dex */
    public class C0071j extends Window$CallbackC0888i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0071j(Window.Callback callback) {
            super(callback);
            LayoutInflater$Factory2C0059e.this = r1;
        }

        /* renamed from: b */
        final ActionMode mo345b(ActionMode.Callback callback) {
            C0881f.C0882a c0882a = new C0881f.C0882a(LayoutInflater$Factory2C0059e.this.f272k, callback);
            AbstractC0876b mo299G0 = LayoutInflater$Factory2C0059e.this.mo299G0(c0882a);
            if (mo299G0 != null) {
                return c0882a.mo5185e(mo299G0);
            }
            return null;
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflater$Factory2C0059e.this.mo308U(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || LayoutInflater$Factory2C0059e.this.mo324s0(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof C0116g)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            LayoutInflater$Factory2C0059e.this.mo326v0(i);
            return true;
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            LayoutInflater$Factory2C0059e.this.mo327w0(i);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            C0116g c0116g = menu instanceof C0116g ? (C0116g) menu : null;
            if (i == 0 && c0116g == null) {
                return false;
            }
            if (c0116g != null) {
                c0116g.mo648e0(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (c0116g != null) {
                c0116g.mo648e0(false);
            }
            return onPreparePanel;
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            C0116g c0116g;
            C0081s mo315e0 = LayoutInflater$Factory2C0059e.this.mo315e0(0, true);
            if (mo315e0 == null || (c0116g = mo315e0.f318j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, c0116g, i);
            }
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return LayoutInflater$Factory2C0059e.this.mo318n0() ? mo345b(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            return (!LayoutInflater$Factory2C0059e.this.mo318n0() || i != 0) ? super.onWindowStartingActionMode(callback, i) : mo345b(callback);
        }
    }

    /* renamed from: androidx.appcompat.app.e$k */
    /* loaded from: classes.dex */
    public class C0072k extends AbstractC0073l {

        /* renamed from: c */
        private final PowerManager f301c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0072k(Context context) {
            super();
            LayoutInflater$Factory2C0059e.this = r1;
            this.f301c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0059e.AbstractC0073l
        /* renamed from: b */
        IntentFilter mo356b() {
            if (Build.VERSION.SDK_INT >= 21) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            }
            return null;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0059e.AbstractC0073l
        /* renamed from: c */
        public int mo357c() {
            return (Build.VERSION.SDK_INT < 21 || !this.f301c.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0059e.AbstractC0073l
        /* renamed from: d */
        public void mo358d() {
            LayoutInflater$Factory2C0059e.this.mo298G();
        }
    }

    /* renamed from: androidx.appcompat.app.e$l */
    /* loaded from: classes.dex */
    public abstract class AbstractC0073l {

        /* renamed from: a */
        private BroadcastReceiver f303a;

        /* renamed from: androidx.appcompat.app.e$l$a */
        /* loaded from: classes.dex */
        public class C0074a extends BroadcastReceiver {
            C0074a() {
                AbstractC0073l.this = r1;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AbstractC0073l.this.mo358d();
            }
        }

        AbstractC0073l() {
            LayoutInflater$Factory2C0059e.this = r1;
        }

        /* renamed from: a */
        void mo359a() {
            BroadcastReceiver broadcastReceiver = this.f303a;
            if (broadcastReceiver != null) {
                try {
                    LayoutInflater$Factory2C0059e.this.f272k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f303a = null;
            }
        }

        /* renamed from: b */
        abstract IntentFilter mo356b();

        /* renamed from: c */
        abstract int mo357c();

        /* renamed from: d */
        abstract void mo358d();

        /* renamed from: e */
        void mo360e() {
            mo359a();
            IntentFilter mo356b = mo356b();
            if (mo356b == null || mo356b.countActions() == 0) {
                return;
            }
            if (this.f303a == null) {
                this.f303a = new C0074a();
            }
            LayoutInflater$Factory2C0059e.this.f272k.registerReceiver(this.f303a, mo356b);
        }
    }

    /* renamed from: androidx.appcompat.app.e$m */
    /* loaded from: classes.dex */
    public class C0075m extends AbstractC0073l {

        /* renamed from: c */
        private final C0095k f306c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0075m(C0095k c0095k) {
            super();
            LayoutInflater$Factory2C0059e.this = r1;
            this.f306c = c0095k;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0059e.AbstractC0073l
        /* renamed from: b */
        IntentFilter mo356b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0059e.AbstractC0073l
        /* renamed from: c */
        public int mo357c() {
            return this.f306c.mo407d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0059e.AbstractC0073l
        /* renamed from: d */
        public void mo358d() {
            LayoutInflater$Factory2C0059e.this.mo298G();
        }
    }

    /* renamed from: androidx.appcompat.app.e$n */
    /* loaded from: classes.dex */
    public static class C0076n {
        /* renamed from: a */
        static void m343a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i = configuration.densityDpi;
            int i2 = configuration2.densityDpi;
            if (i != i2) {
                configuration3.densityDpi = i2;
            }
        }
    }

    /* renamed from: androidx.appcompat.app.e$o */
    /* loaded from: classes.dex */
    public static class C0077o {
        /* renamed from: a */
        static void m344a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }
    }

    /* renamed from: androidx.appcompat.app.e$p */
    /* loaded from: classes.dex */
    public static class C0078p {
        /* renamed from: a */
        static void m345a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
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

    /* renamed from: androidx.appcompat.app.e$q */
    /* loaded from: classes.dex */
    private static class C0079q {
        /* renamed from: a */
        static void m346a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* renamed from: androidx.appcompat.app.e$r */
    /* loaded from: classes.dex */
    public class C0080r extends ContentFrameLayout {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0080r(Context context) {
            super(context);
            LayoutInflater$Factory2C0059e.this = r1;
        }

        /* renamed from: c */
        private boolean m347c(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflater$Factory2C0059e.this.mo308U(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m347c((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            LayoutInflater$Factory2C0059e.this.mo304O(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(C0855a.m4860d(getContext(), i));
        }
    }

    /* renamed from: androidx.appcompat.app.e$s */
    /* loaded from: classes.dex */
    public static final class C0081s {

        /* renamed from: a */
        int f309a;

        /* renamed from: b */
        int f310b;

        /* renamed from: c */
        int f311c;

        /* renamed from: d */
        int f312d;

        /* renamed from: e */
        int f313e;

        /* renamed from: f */
        int f314f;

        /* renamed from: g */
        ViewGroup f315g;

        /* renamed from: h */
        View f316h;

        /* renamed from: i */
        View f317i;

        /* renamed from: j */
        C0116g f318j;

        /* renamed from: k */
        C0113e f319k;

        /* renamed from: l */
        Context f320l;

        /* renamed from: m */
        boolean f321m;

        /* renamed from: n */
        boolean f322n;

        /* renamed from: o */
        boolean f323o;

        /* renamed from: p */
        public boolean f324p;

        /* renamed from: q */
        boolean f325q = false;

        /* renamed from: r */
        boolean f326r;

        /* renamed from: s */
        Bundle f327s;

        C0081s(int i) {
            this.f309a = i;
        }

        /* renamed from: a */
        AbstractC0133n mo365a(AbstractC0131m.AbstractC0132a abstractC0132a) {
            if (this.f318j == null) {
                return null;
            }
            if (this.f319k == null) {
                C0113e c0113e = new C0113e(this.f320l, C0851g.f4377l);
                this.f319k = c0113e;
                c0113e.mo541h(abstractC0132a);
                this.f318j.mo638b(this.f319k);
            }
            return this.f319k.mo584k(this.f315g);
        }

        /* renamed from: b */
        public boolean mo366b() {
            if (this.f316h == null) {
                return false;
            }
            return this.f317i != null || this.f319k.mo583a().getCount() > 0;
        }

        /* renamed from: c */
        void mo367c(C0116g c0116g) {
            C0113e c0113e;
            C0116g c0116g2 = this.f318j;
            if (c0116g == c0116g2) {
                return;
            }
            if (c0116g2 != null) {
                c0116g2.mo618Q(this.f319k);
            }
            this.f318j = c0116g;
            if (c0116g == null || (c0113e = this.f319k) == null) {
                return;
            }
            c0116g.mo638b(c0113e);
        }

        /* renamed from: d */
        void mo368d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(C0845a.f4225a, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                newTheme.applyStyle(i, true);
            }
            newTheme.resolveAttribute(C0845a.f4215G, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 == 0) {
                i2 = C0853i.f4404c;
            }
            newTheme.applyStyle(i2, true);
            C0879d c0879d = new C0879d(context, 0);
            c0879d.getTheme().setTo(newTheme);
            this.f320l = c0879d;
            TypedArray obtainStyledAttributes = c0879d.obtainStyledAttributes(C0854j.f4413B0);
            this.f310b = obtainStyledAttributes.getResourceId(C0854j.f4428E0, 0);
            this.f314f = obtainStyledAttributes.getResourceId(C0854j.f4423D0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.appcompat.app.e$t */
    /* loaded from: classes.dex */
    public final class C0082t implements AbstractC0131m.AbstractC0132a {
        C0082t() {
            LayoutInflater$Factory2C0059e.this = r1;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
        /* renamed from: b */
        public void mo339b(C0116g c0116g, boolean z) {
            C0116g mo608F = c0116g.mo608F();
            boolean z2 = mo608F != c0116g;
            LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e = LayoutInflater$Factory2C0059e.this;
            if (z2) {
                c0116g = mo608F;
            }
            C0081s mo311Z = layoutInflater$Factory2C0059e.mo311Z(c0116g);
            if (mo311Z != null) {
                if (!z2) {
                    LayoutInflater$Factory2C0059e.this.mo305P(mo311Z, z);
                    return;
                }
                LayoutInflater$Factory2C0059e.this.mo301L(mo311Z.f309a, mo311Z, mo608F);
                LayoutInflater$Factory2C0059e.this.mo305P(mo311Z, true);
            }
        }

        @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
        /* renamed from: c */
        public boolean mo340c(C0116g c0116g) {
            Window.Callback mo317g0;
            if (c0116g == c0116g.mo608F()) {
                LayoutInflater$Factory2C0059e layoutInflater$Factory2C0059e = LayoutInflater$Factory2C0059e.this;
                if (!layoutInflater$Factory2C0059e.f245I || (mo317g0 = layoutInflater$Factory2C0059e.mo317g0()) == null || LayoutInflater$Factory2C0059e.this.f257U) {
                    return true;
                }
                mo317g0.onMenuOpened(108, c0116g);
                return true;
            }
            return true;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        boolean z2 = i < 21;
        f234e = z2;
        f235f = new int[]{16842836};
        f236g = !"robolectric".equals(Build.FINGERPRINT);
        if (i >= 17) {
            z = true;
        }
        f237h = z;
        if (!z2 || f238i) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new C0060a(Thread.getDefaultUncaughtExceptionHandler()));
        f238i = true;
    }

    public LayoutInflater$Factory2C0059e(Activity activity, AbstractC0057c abstractC0057c) {
        this(activity, null, abstractC0057c, activity);
    }

    public LayoutInflater$Factory2C0059e(Dialog dialog, AbstractC0057c abstractC0057c) {
        this(dialog.getContext(), dialog.getWindow(), abstractC0057c, dialog);
    }

    private LayoutInflater$Factory2C0059e(Context context, Window window, AbstractC0057c abstractC0057c, Object obj) {
        C0921g<String, Integer> c0921g;
        Integer num;
        AppCompatActivity m240J0;
        this.f286y = null;
        this.f287z = true;
        this.f258V = -100;
        this.f266d0 = new RunnableC0061b();
        this.f272k = context;
        this.f275n = abstractC0057c;
        this.f271j = obj;
        if (this.f258V == -100 && (obj instanceof Dialog) && (m240J0 = m240J0()) != null) {
            this.f258V = m240J0.mo194m0().mo283k();
        }
        if (this.f258V == -100 && (num = (c0921g = f233d).get(obj.getClass().getName())) != null) {
            this.f258V = num.intValue();
            c0921g.remove(obj.getClass().getName());
        }
        if (window != null) {
            m239J(window);
        }
        C0229g.m1173h();
    }

    /* renamed from: A0 */
    private boolean m231A0(C0081s c0081s, int i, KeyEvent keyEvent, int i2) {
        C0116g c0116g;
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c0081s.f321m || m232B0(c0081s, keyEvent)) && (c0116g = c0081s.f318j) != null) {
            z = c0116g.performShortcut(i, keyEvent, i2);
        }
        if (z && (i2 & 1) == 0 && this.f279r == null) {
            mo305P(c0081s, true);
        }
        return z;
    }

    /* renamed from: B0 */
    private boolean m232B0(C0081s c0081s, KeyEvent keyEvent) {
        AbstractC0255p abstractC0255p;
        AbstractC0255p abstractC0255p2;
        AbstractC0255p abstractC0255p3;
        if (this.f257U) {
            return false;
        }
        if (c0081s.f321m) {
            return true;
        }
        C0081s c0081s2 = this.f252P;
        if (c0081s2 != null && c0081s2 != c0081s) {
            mo305P(c0081s2, false);
        }
        Window.Callback mo317g0 = mo317g0();
        if (mo317g0 != null) {
            c0081s.f317i = mo317g0.onCreatePanelView(c0081s.f309a);
        }
        int i = c0081s.f309a;
        boolean z = i == 0 || i == 108;
        if (z && (abstractC0255p3 = this.f279r) != null) {
            abstractC0255p3.mo923c();
        }
        if (c0081s.f317i == null && (!z || !(mo329z0() instanceof C0088i))) {
            C0116g c0116g = c0081s.f318j;
            if (c0116g == null || c0081s.f326r) {
                if (c0116g == null && (!m256k0(c0081s) || c0081s.f318j == null)) {
                    return false;
                }
                if (z && this.f279r != null) {
                    if (this.f280s == null) {
                        this.f280s = new C0068h();
                    }
                    this.f279r.mo921a(c0081s.f318j, this.f280s);
                }
                c0081s.f318j.mo654h0();
                if (!mo317g0.onCreatePanelMenu(c0081s.f309a, c0081s.f318j)) {
                    c0081s.mo367c(null);
                    if (z && (abstractC0255p = this.f279r) != null) {
                        abstractC0255p.mo921a(null, this.f280s);
                    }
                    return false;
                }
                c0081s.f326r = false;
            }
            c0081s.f318j.mo654h0();
            Bundle bundle = c0081s.f327s;
            if (bundle != null) {
                c0081s.f318j.mo619R(bundle);
                c0081s.f327s = null;
            }
            if (!mo317g0.onPreparePanel(0, c0081s.f317i, c0081s.f318j)) {
                if (z && (abstractC0255p2 = this.f279r) != null) {
                    abstractC0255p2.mo921a(null, this.f280s);
                }
                c0081s.f318j.mo651g0();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            c0081s.f324p = z2;
            c0081s.f318j.setQwertyMode(z2);
            c0081s.f318j.mo651g0();
        }
        c0081s.f321m = true;
        c0081s.f322n = false;
        this.f252P = c0081s;
        return true;
    }

    /* renamed from: C0 */
    private void m233C0(boolean z) {
        AbstractC0255p abstractC0255p = this.f279r;
        if (abstractC0255p == null || !abstractC0255p.mo925d() || (ViewConfiguration.get(this.f272k).hasPermanentMenuKey() && !this.f279r.mo928f())) {
            C0081s mo315e0 = mo315e0(0, true);
            mo315e0.f325q = true;
            mo305P(mo315e0, false);
            m261y0(mo315e0, null);
            return;
        }
        Window.Callback mo317g0 = mo317g0();
        if (this.f279r.mo922b() && z) {
            this.f279r.mo930g();
            if (this.f257U) {
                return;
            }
            mo317g0.onPanelClosed(108, mo315e0(0, true).f318j);
        } else if (mo317g0 == null || this.f257U) {
        } else {
            if (this.f264b0 && (this.f265c0 & 1) != 0) {
                this.f273l.getDecorView().removeCallbacks(this.f266d0);
                this.f266d0.run();
            }
            C0081s mo315e02 = mo315e0(0, true);
            C0116g c0116g = mo315e02.f318j;
            if (c0116g == null || mo315e02.f326r || !mo317g0.onPreparePanel(0, mo315e02.f317i, c0116g)) {
                return;
            }
            mo317g0.onMenuOpened(108, mo315e02.f318j);
            this.f279r.mo937h();
        }
    }

    /* renamed from: D0 */
    private int m234D0(int i) {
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

    /* renamed from: F0 */
    private boolean m235F0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f273l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || C1132w.m6281R((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* renamed from: H */
    private boolean m236H(boolean z) {
        if (this.f257U) {
            return false;
        }
        int m241K = m241K();
        boolean m242K0 = m242K0(mo319o0(this.f272k, m241K), z);
        if (m241K == 0) {
            m252d0(this.f272k).mo360e();
        } else {
            AbstractC0073l abstractC0073l = this.f262Z;
            if (abstractC0073l != null) {
                abstractC0073l.mo359a();
            }
        }
        if (m241K == 3) {
            m251c0(this.f272k).mo360e();
        } else {
            AbstractC0073l abstractC0073l2 = this.f263a0;
            if (abstractC0073l2 != null) {
                abstractC0073l2.mo359a();
            }
        }
        return m242K0;
    }

    /* renamed from: I */
    private void m237I() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f240B.findViewById(16908290);
        View decorView = this.f273l.getDecorView();
        contentFrameLayout.mo1263b(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f272k.obtainStyledAttributes(C0854j.f4413B0);
        obtainStyledAttributes.getValue(C0854j.f4473N0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(C0854j.f4478O0, contentFrameLayout.getMinWidthMinor());
        int i = C0854j.f4463L0;
        if (obtainStyledAttributes.hasValue(i)) {
            obtainStyledAttributes.getValue(i, contentFrameLayout.getFixedWidthMajor());
        }
        int i2 = C0854j.f4468M0;
        if (obtainStyledAttributes.hasValue(i2)) {
            obtainStyledAttributes.getValue(i2, contentFrameLayout.getFixedWidthMinor());
        }
        int i3 = C0854j.f4453J0;
        if (obtainStyledAttributes.hasValue(i3)) {
            obtainStyledAttributes.getValue(i3, contentFrameLayout.getFixedHeightMajor());
        }
        int i4 = C0854j.f4458K0;
        if (obtainStyledAttributes.hasValue(i4)) {
            obtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* renamed from: I0 */
    private void m238I0() {
        if (!this.f239A) {
            return;
        }
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    /* renamed from: J */
    private void m239J(Window window) {
        if (this.f273l == null) {
            Window.Callback callback = window.getCallback();
            if (callback instanceof C0071j) {
                throw new IllegalStateException("AppCompat has already installed itself into the Window");
            }
            C0071j c0071j = new C0071j(callback);
            this.f274m = c0071j;
            window.setCallback(c0071j);
            C0231g0 m1192u = C0231g0.m1192u(this.f272k, null, f235f);
            Drawable mo1707h = m1192u.mo1707h(0);
            if (mo1707h != null) {
                window.setBackgroundDrawable(mo1707h);
            }
            m1192u.mo1719w();
            this.f273l = window;
            return;
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    /* renamed from: J0 */
    private AppCompatActivity m240J0() {
        for (Context context = this.f272k; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* renamed from: K */
    private int m241K() {
        int i = this.f258V;
        return i != -100 ? i : AbstractC0058d.m204j();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m242K0(int i, boolean z) {
        boolean z2;
        Configuration m246Q = m246Q(this.f272k, i, null);
        boolean m258m0 = m258m0();
        int i2 = this.f272k.getResources().getConfiguration().uiMode & 48;
        int i3 = m246Q.uiMode & 48;
        boolean z3 = true;
        if (i2 != i3 && z && !m258m0 && this.f254R && (f236g || this.f255S)) {
            Object obj = this.f271j;
            if ((obj instanceof Activity) && !((Activity) obj).isChild()) {
                C0422a.m2380m((Activity) this.f271j);
                z2 = true;
                if (!z2 || i2 == i3) {
                    z3 = z2;
                } else {
                    m243L0(i3, m258m0, null);
                }
                if (z3) {
                    Object obj2 = this.f271j;
                    if (obj2 instanceof AppCompatActivity) {
                        ((AppCompatActivity) obj2).mo210p0(i);
                    }
                }
                return z3;
            }
        }
        z2 = false;
        if (!z2) {
        }
        z3 = z2;
        if (z3) {
        }
        return z3;
    }

    /* renamed from: L0 */
    private void m243L0(int i, boolean z, Configuration configuration) {
        Resources resources = this.f272k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            C0087h.m384a(resources);
        }
        int i3 = this.f259W;
        if (i3 != 0) {
            this.f272k.setTheme(i3);
            if (i2 >= 23) {
                this.f272k.getTheme().applyStyle(this.f259W, true);
            }
        }
        if (z) {
            Object obj = this.f271j;
            if (!(obj instanceof Activity)) {
                return;
            }
            Activity activity = (Activity) obj;
            if (activity instanceof AbstractC0610h) {
                if (!((AbstractC0610h) activity).getLifecycle().mo3579b().isAtLeast(AbstractC0605e.EnumC0607b.STARTED)) {
                    return;
                }
            } else if (!this.f256T) {
                return;
            }
            activity.onConfigurationChanged(configuration2);
        }
    }

    /* renamed from: N */
    private void m244N() {
        AbstractC0073l abstractC0073l = this.f262Z;
        if (abstractC0073l != null) {
            abstractC0073l.mo359a();
        }
        AbstractC0073l abstractC0073l2 = this.f263a0;
        if (abstractC0073l2 != null) {
            abstractC0073l2.mo359a();
        }
    }

    /* renamed from: N0 */
    private void m245N0(View view) {
        Context context;
        int i;
        if ((C1132w.m6269L(view) & 8192) != 0) {
            context = this.f272k;
            i = C0847c.f4253b;
        } else {
            context = this.f272k;
            i = C0847c.f4252a;
        }
        view.setBackgroundColor(C0453b.m2466b(context, i));
    }

    /* renamed from: Q */
    private Configuration m246Q(Context context, int i, Configuration configuration) {
        int i2 = i != 1 ? i != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* renamed from: R */
    private ViewGroup m247R() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.f272k.obtainStyledAttributes(C0854j.f4413B0);
        int i = C0854j.f4438G0;
        if (!obtainStyledAttributes.hasValue(i)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(C0854j.f4483P0, false)) {
            mo296z(1);
        } else if (obtainStyledAttributes.getBoolean(i, false)) {
            mo296z(108);
        }
        if (obtainStyledAttributes.getBoolean(C0854j.f4443H0, false)) {
            mo296z(109);
        }
        if (obtainStyledAttributes.getBoolean(C0854j.f4448I0, false)) {
            mo296z(10);
        }
        this.f248L = obtainStyledAttributes.getBoolean(C0854j.f4418C0, false);
        obtainStyledAttributes.recycle();
        m249Y();
        this.f273l.getDecorView();
        LayoutInflater from = LayoutInflater.from(this.f272k);
        if (this.f249M) {
            viewGroup = (ViewGroup) from.inflate(this.f247K ? C0851g.f4382q : C0851g.f4381p, (ViewGroup) null);
        } else if (this.f248L) {
            viewGroup = (ViewGroup) from.inflate(C0851g.f4373h, (ViewGroup) null);
            this.f246J = false;
            this.f245I = false;
        } else if (this.f245I) {
            TypedValue typedValue = new TypedValue();
            this.f272k.getTheme().resolveAttribute(C0845a.f4231g, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C0879d(this.f272k, typedValue.resourceId) : this.f272k).inflate(C0851g.f4383r, (ViewGroup) null);
            AbstractC0255p abstractC0255p = (AbstractC0255p) viewGroup.findViewById(C0850f.f4356q);
            this.f279r = abstractC0255p;
            abstractC0255p.setWindowCallback(mo317g0());
            if (this.f246J) {
                this.f279r.mo938i(109);
            }
            if (this.f243G) {
                this.f279r.mo938i(2);
            }
            if (this.f244H) {
                this.f279r.mo938i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f245I + ", windowActionBarOverlay: " + this.f246J + ", android:windowIsFloating: " + this.f248L + ", windowActionModeOverlay: " + this.f247K + ", windowNoTitle: " + this.f249M + " }");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            C1132w.m6250B0(viewGroup, new C0062c());
        } else if (viewGroup instanceof AbstractC0261t) {
            ((AbstractC0261t) viewGroup).setOnFitSystemWindowsListener(new C0063d());
        }
        if (this.f279r == null) {
            this.f241C = (TextView) viewGroup.findViewById(C0850f.f4336S);
        }
        C0247m0.m1299c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C0850f.f4341b);
        ViewGroup viewGroup2 = (ViewGroup) this.f273l.findViewById(16908290);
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
        this.f273l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C0064e());
        return viewGroup;
    }

    /* renamed from: X */
    private void m248X() {
        if (!this.f239A) {
            this.f240B = m247R();
            CharSequence mo316f0 = mo316f0();
            if (!TextUtils.isEmpty(mo316f0)) {
                AbstractC0255p abstractC0255p = this.f279r;
                if (abstractC0255p != null) {
                    abstractC0255p.setWindowTitle(mo316f0);
                } else if (mo329z0() != null) {
                    mo329z0().mo240v(mo316f0);
                } else {
                    TextView textView = this.f241C;
                    if (textView != null) {
                        textView.setText(mo316f0);
                    }
                }
            }
            m237I();
            mo328x0(this.f240B);
            this.f239A = true;
            C0081s mo315e0 = mo315e0(0, false);
            if (this.f257U) {
                return;
            }
            if (mo315e0 != null && mo315e0.f318j != null) {
                return;
            }
            m257l0(108);
        }
    }

    /* renamed from: Y */
    private void m249Y() {
        if (this.f273l == null) {
            Object obj = this.f271j;
            if (obj instanceof Activity) {
                m239J(((Activity) obj).getWindow());
            }
        }
        if (this.f273l != null) {
            return;
        }
        throw new IllegalStateException("We have not been given a Window");
    }

    /* renamed from: a0 */
    private static Configuration m250a0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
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
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 24) {
                C0077o.m344a(configuration, configuration2, configuration3);
            } else if (!C1058c.m5954a(configuration.locale, configuration2.locale)) {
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
            int i20 = configuration.screenLayout & 192;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & 192)) {
                configuration3.screenLayout |= i21 & 192;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & LogType.UNEXP_OTHER;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & LogType.UNEXP_OTHER)) {
                configuration3.screenLayout |= i25 & LogType.UNEXP_OTHER;
            }
            if (i5 >= 26) {
                C0078p.m345a(configuration, configuration2, configuration3);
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
            if (i5 >= 17) {
                C0076n.m343a(configuration, configuration2, configuration3);
            }
        }
        return configuration3;
    }

    /* renamed from: c0 */
    private AbstractC0073l m251c0(Context context) {
        if (this.f263a0 == null) {
            this.f263a0 = new C0072k(context);
        }
        return this.f263a0;
    }

    /* renamed from: d0 */
    private AbstractC0073l m252d0(Context context) {
        if (this.f262Z == null) {
            this.f262Z = new C0075m(C0095k.m416a(context));
        }
        return this.f262Z;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m253h0() {
        C0097l c0097l;
        AbstractC0051a abstractC0051a;
        m248X();
        if (!this.f245I || this.f276o != null) {
            return;
        }
        Object obj = this.f271j;
        if (!(obj instanceof Activity)) {
            if (obj instanceof Dialog) {
                c0097l = new C0097l((Dialog) this.f271j);
            }
            abstractC0051a = this.f276o;
            if (abstractC0051a != null) {
                return;
            }
            abstractC0051a.mo237s(this.f267e0);
            return;
        }
        c0097l = new C0097l((Activity) this.f271j, this.f246J);
        this.f276o = c0097l;
        abstractC0051a = this.f276o;
        if (abstractC0051a != null) {
        }
    }

    /* renamed from: i0 */
    private boolean m254i0(C0081s c0081s) {
        View view = c0081s.f317i;
        if (view != null) {
            c0081s.f316h = view;
            return true;
        } else if (c0081s.f318j == null) {
            return false;
        } else {
            if (this.f281t == null) {
                this.f281t = new C0082t();
            }
            View view2 = (View) c0081s.mo365a(this.f281t);
            c0081s.f316h = view2;
            return view2 != null;
        }
    }

    /* renamed from: j0 */
    private boolean m255j0(C0081s c0081s) {
        c0081s.mo368d(mo314b0());
        c0081s.f315g = new C0080r(c0081s.f320l);
        c0081s.f311c = 81;
        return true;
    }

    /* renamed from: k0 */
    private boolean m256k0(C0081s c0081s) {
        Context context = this.f272k;
        int i = c0081s.f309a;
        if ((i == 0 || i == 108) && this.f279r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(C0845a.f4231g, typedValue, true);
            Resources.Theme theme2 = null;
            if (typedValue.resourceId != 0) {
                theme2 = context.getResources().newTheme();
                theme2.setTo(theme);
                theme2.applyStyle(typedValue.resourceId, true);
                theme2.resolveAttribute(C0845a.f4232h, typedValue, true);
            } else {
                theme.resolveAttribute(C0845a.f4232h, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (theme2 == null) {
                    theme2 = context.getResources().newTheme();
                    theme2.setTo(theme);
                }
                theme2.applyStyle(typedValue.resourceId, true);
            }
            if (theme2 != null) {
                C0879d c0879d = new C0879d(context, 0);
                c0879d.getTheme().setTo(theme2);
                context = c0879d;
            }
        }
        C0116g c0116g = new C0116g(context);
        c0116g.mo623V(this);
        c0081s.mo367c(c0116g);
        return true;
    }

    /* renamed from: l0 */
    private void m257l0(int i) {
        this.f265c0 = (1 << i) | this.f265c0;
        if (!this.f264b0) {
            C1132w.m6303f0(this.f273l.getDecorView(), this.f266d0);
            this.f264b0 = true;
        }
    }

    /* renamed from: m0 */
    private boolean m258m0() {
        if (!this.f261Y && (this.f271j instanceof Activity)) {
            PackageManager packageManager = this.f272k.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f272k, this.f271j.getClass()), i >= 29 ? 269221888 : i >= 24 ? 786432 : 0);
                this.f260X = (activityInfo == null || (activityInfo.configChanges & IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                this.f260X = false;
            }
        }
        this.f261Y = true;
        return this.f260X;
    }

    /* renamed from: r0 */
    private boolean m259r0(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            C0081s mo315e0 = mo315e0(i, true);
            if (mo315e0.f323o) {
                return false;
            }
            return m232B0(mo315e0, keyEvent);
        }
        return false;
    }

    /* renamed from: u0 */
    private boolean m260u0(int i, KeyEvent keyEvent) {
        boolean z;
        AbstractC0255p abstractC0255p;
        if (this.f282u != null) {
            return false;
        }
        boolean z2 = true;
        C0081s mo315e0 = mo315e0(i, true);
        if (i != 0 || (abstractC0255p = this.f279r) == null || !abstractC0255p.mo925d() || ViewConfiguration.get(this.f272k).hasPermanentMenuKey()) {
            boolean z3 = mo315e0.f323o;
            if (z3 || mo315e0.f322n) {
                mo305P(mo315e0, true);
                z2 = z3;
            } else {
                if (mo315e0.f321m) {
                    if (mo315e0.f326r) {
                        mo315e0.f321m = false;
                        z = m232B0(mo315e0, keyEvent);
                    } else {
                        z = true;
                    }
                    if (z) {
                        m261y0(mo315e0, keyEvent);
                    }
                }
                z2 = false;
            }
        } else if (!this.f279r.mo922b()) {
            if (!this.f257U && m232B0(mo315e0, keyEvent)) {
                z2 = this.f279r.mo937h();
            }
            z2 = false;
        } else {
            z2 = this.f279r.mo930g();
        }
        if (z2) {
            AudioManager audioManager = (AudioManager) this.f272k.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return z2;
    }

    /* renamed from: y0 */
    private void m261y0(C0081s c0081s, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (c0081s.f323o || this.f257U) {
            return;
        }
        if (c0081s.f309a == 0) {
            if ((this.f272k.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback mo317g0 = mo317g0();
        if (mo317g0 != null && !mo317g0.onMenuOpened(c0081s.f309a, c0081s.f318j)) {
            mo305P(c0081s, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f272k.getSystemService("window");
        if (windowManager == null || !m232B0(c0081s, keyEvent)) {
            return;
        }
        ViewGroup viewGroup = c0081s.f315g;
        if (viewGroup == null || c0081s.f325q) {
            if (viewGroup == null) {
                if (!m255j0(c0081s) || c0081s.f315g == null) {
                    return;
                }
            } else if (c0081s.f325q && viewGroup.getChildCount() > 0) {
                c0081s.f315g.removeAllViews();
            }
            if (!m254i0(c0081s) || !c0081s.mo366b()) {
                c0081s.f325q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = c0081s.f316h.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
            }
            c0081s.f315g.setBackgroundResource(c0081s.f310b);
            ViewParent parent = c0081s.f316h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(c0081s.f316h);
            }
            c0081s.f315g.addView(c0081s.f316h, layoutParams2);
            if (!c0081s.f316h.hasFocus()) {
                c0081s.f316h.requestFocus();
            }
        } else {
            View view = c0081s.f317i;
            if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                i = -1;
                c0081s.f322n = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, c0081s.f312d, c0081s.f313e, 1002, 8519680, -3);
                layoutParams3.gravity = c0081s.f311c;
                layoutParams3.windowAnimations = c0081s.f314f;
                windowManager.addView(c0081s.f315g, layoutParams3);
                c0081s.f323o = true;
            }
        }
        i = -2;
        c0081s.f322n = false;
        WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i, -2, c0081s.f312d, c0081s.f313e, 1002, 8519680, -3);
        layoutParams32.gravity = c0081s.f311c;
        layoutParams32.windowAnimations = c0081s.f314f;
        windowManager.addView(c0081s.f315g, layoutParams32);
        c0081s.f323o = true;
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: A */
    public void mo273A(int i) {
        m248X();
        ViewGroup viewGroup = (ViewGroup) this.f240B.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f272k).inflate(i, viewGroup);
        this.f274m.mo5204a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: B */
    public void mo274B(View view) {
        m248X();
        ViewGroup viewGroup = (ViewGroup) this.f240B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f274m.mo5204a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: C */
    public void mo275C(View view, ViewGroup.LayoutParams layoutParams) {
        m248X();
        ViewGroup viewGroup = (ViewGroup) this.f240B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f274m.mo5204a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: D */
    public void mo276D(Toolbar toolbar) {
        Window window;
        Window.Callback callback;
        if (!(this.f271j instanceof Activity)) {
            return;
        }
        AbstractC0051a mo285m = mo285m();
        if (mo285m instanceof C0097l) {
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
        this.f277p = null;
        if (mo285m != null) {
            mo285m.mo233o();
        }
        if (toolbar != null) {
            C0088i c0088i = new C0088i(toolbar, mo316f0(), this.f274m);
            this.f276o = c0088i;
            window = this.f273l;
            callback = c0088i.mo402z();
        } else {
            this.f276o = null;
            window = this.f273l;
            callback = this.f274m;
        }
        window.setCallback(callback);
        mo287o();
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: E */
    public void mo277E(int i) {
        this.f259W = i;
    }

    /* renamed from: E0 */
    final boolean mo297E0() {
        ViewGroup viewGroup;
        return this.f239A && (viewGroup = this.f240B) != null && C1132w.m6283S(viewGroup);
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: F */
    public final void mo278F(CharSequence charSequence) {
        this.f278q = charSequence;
        AbstractC0255p abstractC0255p = this.f279r;
        if (abstractC0255p != null) {
            abstractC0255p.setWindowTitle(charSequence);
        } else if (mo329z0() != null) {
            mo329z0().mo240v(charSequence);
        } else {
            TextView textView = this.f241C;
            if (textView == null) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    /* renamed from: G */
    public boolean mo298G() {
        return m236H(true);
    }

    /* renamed from: G0 */
    public AbstractC0876b mo299G0(AbstractC0876b.AbstractC0877a abstractC0877a) {
        AbstractC0057c abstractC0057c;
        if (abstractC0877a != null) {
            AbstractC0876b abstractC0876b = this.f282u;
            if (abstractC0876b != null) {
                abstractC0876b.mo425c();
            }
            C0069i c0069i = new C0069i(abstractC0877a);
            AbstractC0051a mo285m = mo285m();
            if (mo285m != null) {
                AbstractC0876b mo242x = mo285m.mo242x(c0069i);
                this.f282u = mo242x;
                if (mo242x != null && (abstractC0057c = this.f275n) != null) {
                    abstractC0057c.mo190h(mo242x);
                }
            }
            if (this.f282u == null) {
                this.f282u = mo300H0(c0069i);
            }
            return this.f282u;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0029  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    AbstractC0876b mo300H0(AbstractC0876b.AbstractC0877a abstractC0877a) {
        AbstractC0876b abstractC0876b;
        Context context;
        AbstractC0876b abstractC0876b2;
        AbstractC0057c abstractC0057c;
        mo310W();
        AbstractC0876b abstractC0876b3 = this.f282u;
        if (abstractC0876b3 != null) {
            abstractC0876b3.mo425c();
        }
        if (!(abstractC0877a instanceof C0069i)) {
            abstractC0877a = new C0069i(abstractC0877a);
        }
        AbstractC0057c abstractC0057c2 = this.f275n;
        if (abstractC0057c2 != null && !this.f257U) {
            try {
                abstractC0876b = abstractC0057c2.mo222y(abstractC0877a);
            } catch (AbstractMethodError unused) {
            }
            if (abstractC0876b == null) {
                this.f282u = abstractC0876b;
            } else {
                boolean z = true;
                if (this.f283v == null) {
                    if (this.f248L) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = this.f272k.getTheme();
                        theme.resolveAttribute(C0845a.f4231g, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme newTheme = this.f272k.getResources().newTheme();
                            newTheme.setTo(theme);
                            newTheme.applyStyle(typedValue.resourceId, true);
                            context = new C0879d(this.f272k, 0);
                            context.getTheme().setTo(newTheme);
                        } else {
                            context = this.f272k;
                        }
                        this.f283v = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, C0845a.f4234j);
                        this.f284w = popupWindow;
                        C0495h.m2690b(popupWindow, 2);
                        this.f284w.setContentView(this.f283v);
                        this.f284w.setWidth(-1);
                        context.getTheme().resolveAttribute(C0845a.f4226b, typedValue, true);
                        this.f283v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.f284w.setHeight(-2);
                        this.f285x = new RunnableC0065f();
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.f240B.findViewById(C0850f.f4347h);
                        if (viewStubCompat != null) {
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(mo314b0()));
                            this.f283v = (ActionBarContextView) viewStubCompat.mo1607a();
                        }
                    }
                }
                if (this.f283v != null) {
                    mo310W();
                    this.f283v.mo905k();
                    Context context2 = this.f283v.getContext();
                    ActionBarContextView actionBarContextView = this.f283v;
                    if (this.f284w != null) {
                        z = false;
                    }
                    C0880e c0880e = new C0880e(context2, actionBarContextView, abstractC0877a, z);
                    if (abstractC0877a.mo342b(c0880e, c0880e.mo427e())) {
                        c0880e.mo431k();
                        this.f283v.mo903h(c0880e);
                        this.f282u = c0880e;
                        if (mo297E0()) {
                            this.f283v.setAlpha(0.0f);
                            C1067a0 mo5926a = C1132w.m6298d(this.f283v).mo5926a(1.0f);
                            this.f286y = mo5926a;
                            mo5926a.mo5931f(new C0067g());
                        } else {
                            this.f283v.setAlpha(1.0f);
                            this.f283v.setVisibility(0);
                            this.f283v.sendAccessibilityEvent(32);
                            if (this.f283v.getParent() instanceof View) {
                                C1132w.m6313k0((View) this.f283v.getParent());
                            }
                        }
                        if (this.f284w != null) {
                            this.f273l.getDecorView().post(this.f285x);
                        }
                    } else {
                        this.f282u = null;
                    }
                }
            }
            abstractC0876b2 = this.f282u;
            if (abstractC0876b2 != null && (abstractC0057c = this.f275n) != null) {
                abstractC0057c.mo190h(abstractC0876b2);
            }
            return this.f282u;
        }
        abstractC0876b = null;
        if (abstractC0876b == null) {
        }
        abstractC0876b2 = this.f282u;
        if (abstractC0876b2 != null) {
            abstractC0057c.mo190h(abstractC0876b2);
        }
        return this.f282u;
    }

    /* renamed from: L */
    void mo301L(int i, C0081s c0081s, Menu menu) {
        if (menu == null) {
            if (c0081s == null && i >= 0) {
                C0081s[] c0081sArr = this.f251O;
                if (i < c0081sArr.length) {
                    c0081s = c0081sArr[i];
                }
            }
            if (c0081s != null) {
                menu = c0081s.f318j;
            }
        }
        if ((c0081s == null || c0081s.f323o) && !this.f257U) {
            this.f274m.mo5204a().onPanelClosed(i, menu);
        }
    }

    /* renamed from: M */
    void mo302M(C0116g c0116g) {
        if (this.f250N) {
            return;
        }
        this.f250N = true;
        this.f279r.mo939j();
        Window.Callback mo317g0 = mo317g0();
        if (mo317g0 != null && !this.f257U) {
            mo317g0.onPanelClosed(108, c0116g);
        }
        this.f250N = false;
    }

    /* renamed from: M0 */
    final int mo303M0(C1084e0 c1084e0, Rect rect) {
        boolean z;
        boolean z2;
        int i = 0;
        int mo5959h = c1084e0 != null ? c1084e0.mo5959h() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f283v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f283v.getLayoutParams();
            boolean z3 = true;
            if (this.f283v.isShown()) {
                if (this.f268f0 == null) {
                    this.f268f0 = new Rect();
                    this.f269g0 = new Rect();
                }
                Rect rect2 = this.f268f0;
                Rect rect3 = this.f269g0;
                if (c1084e0 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c1084e0.mo5957f(), c1084e0.mo5959h(), c1084e0.mo5958g(), c1084e0.mo5955e());
                }
                C0247m0.m1297a(this.f240B, rect2, rect3);
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                C1084e0 m6263I = C1132w.m6263I(this.f240B);
                int mo5957f = m6263I == null ? 0 : m6263I.mo5957f();
                int mo5958g = m6263I == null ? 0 : m6263I.mo5958g();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 <= 0 || this.f242D != null) {
                    View view = this.f242D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != mo5957f || marginLayoutParams2.rightMargin != mo5958g) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = mo5957f;
                            marginLayoutParams2.rightMargin = mo5958g;
                            this.f242D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f272k);
                    this.f242D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = mo5957f;
                    layoutParams.rightMargin = mo5958g;
                    this.f240B.addView(this.f242D, -1, layoutParams);
                }
                View view3 = this.f242D;
                if (view3 == null) {
                    z3 = false;
                }
                if (z3 && view3.getVisibility() != 0) {
                    m245N0(this.f242D);
                }
                if (!this.f247K && z3) {
                    mo5959h = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.f283v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f242D;
        if (view4 != null) {
            if (!z) {
                i = 8;
            }
            view4.setVisibility(i);
        }
        return mo5959h;
    }

    /* renamed from: O */
    void mo304O(int i) {
        mo305P(mo315e0(i, true), true);
    }

    /* renamed from: P */
    void mo305P(C0081s c0081s, boolean z) {
        ViewGroup viewGroup;
        AbstractC0255p abstractC0255p;
        if (z && c0081s.f309a == 0 && (abstractC0255p = this.f279r) != null && abstractC0255p.mo922b()) {
            mo302M(c0081s.f318j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f272k.getSystemService("window");
        if (windowManager != null && c0081s.f323o && (viewGroup = c0081s.f315g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                mo301L(c0081s.f309a, c0081s, null);
            }
        }
        c0081s.f321m = false;
        c0081s.f322n = false;
        c0081s.f323o = false;
        c0081s.f316h = null;
        c0081s.f325q = true;
        if (this.f252P != c0081s) {
            return;
        }
        this.f252P = null;
    }

    /* renamed from: S */
    public View mo306S(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        C0085g c0085g;
        boolean z2 = false;
        if (this.f270h0 == null) {
            String string = this.f272k.obtainStyledAttributes(C0854j.f4413B0).getString(C0854j.f4433F0);
            if (string == null) {
                c0085g = new C0085g();
            } else {
                try {
                    this.f270h0 = (C0085g) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    c0085g = new C0085g();
                }
            }
            this.f270h0 = c0085g;
        }
        boolean z3 = f234e;
        if (z3) {
            if (!(attributeSet instanceof XmlPullParser)) {
                z2 = m235F0((ViewParent) view);
            } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                z2 = true;
            }
            z = z2;
        } else {
            z = false;
        }
        return this.f270h0.mo398q(view, str, context, attributeSet, z, z3, true, C0245l0.m1293b());
    }

    /* renamed from: T */
    void mo307T() {
        C0116g c0116g;
        AbstractC0255p abstractC0255p = this.f279r;
        if (abstractC0255p != null) {
            abstractC0255p.mo939j();
        }
        if (this.f284w != null) {
            this.f273l.getDecorView().removeCallbacks(this.f285x);
            if (this.f284w.isShowing()) {
                try {
                    this.f284w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f284w = null;
        }
        mo310W();
        C0081s mo315e0 = mo315e0(0, false);
        if (mo315e0 == null || (c0116g = mo315e0.f318j) == null) {
            return;
        }
        c0116g.close();
    }

    /* renamed from: U */
    boolean mo308U(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f271j;
        boolean z = true;
        if (((obj instanceof C1094f.AbstractC1095a) || (obj instanceof DialogC0083f)) && (decorView = this.f273l.getDecorView()) != null && C1094f.m6083d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f274m.mo5204a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z = false;
        }
        return z ? mo323q0(keyCode, keyEvent) : mo325t0(keyCode, keyEvent);
    }

    /* renamed from: V */
    void mo309V(int i) {
        C0081s mo315e0;
        C0081s mo315e02 = mo315e0(i, true);
        if (mo315e02.f318j != null) {
            Bundle bundle = new Bundle();
            mo315e02.f318j.mo621T(bundle);
            if (bundle.size() > 0) {
                mo315e02.f327s = bundle;
            }
            mo315e02.f318j.mo654h0();
            mo315e02.f318j.clear();
        }
        mo315e02.f326r = true;
        mo315e02.f325q = true;
        if ((i != 108 && i != 0) || this.f279r == null || (mo315e0 = mo315e0(0, false)) == null) {
            return;
        }
        mo315e0.f321m = false;
        m232B0(mo315e0, null);
    }

    /* renamed from: W */
    void mo310W() {
        C1067a0 c1067a0 = this.f286y;
        if (c1067a0 != null) {
            c1067a0.mo5927b();
        }
    }

    /* renamed from: Z */
    C0081s mo311Z(Menu menu) {
        C0081s[] c0081sArr = this.f251O;
        int length = c0081sArr != null ? c0081sArr.length : 0;
        for (int i = 0; i < length; i++) {
            C0081s c0081s = c0081sArr[i];
            if (c0081s != null && c0081s.f318j == menu) {
                return c0081s;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
    /* renamed from: a */
    public boolean mo312a(C0116g c0116g, MenuItem menuItem) {
        C0081s mo311Z;
        Window.Callback mo317g0 = mo317g0();
        if (mo317g0 == null || this.f257U || (mo311Z = mo311Z(c0116g.mo608F())) == null) {
            return false;
        }
        return mo317g0.onMenuItemSelected(mo311Z.f309a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
    /* renamed from: b */
    public void mo313b(C0116g c0116g) {
        m233C0(true);
    }

    /* renamed from: b0 */
    final Context mo314b0() {
        AbstractC0051a mo285m = mo285m();
        Context mo229k = mo285m != null ? mo285m.mo229k() : null;
        return mo229k == null ? this.f272k : mo229k;
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: d */
    public void mo279d(View view, ViewGroup.LayoutParams layoutParams) {
        m248X();
        ((ViewGroup) this.f240B.findViewById(16908290)).addView(view, layoutParams);
        this.f274m.mo5204a().onContentChanged();
    }

    /* renamed from: e0 */
    protected C0081s mo315e0(int i, boolean z) {
        C0081s[] c0081sArr = this.f251O;
        if (c0081sArr == null || c0081sArr.length <= i) {
            C0081s[] c0081sArr2 = new C0081s[i + 1];
            if (c0081sArr != null) {
                System.arraycopy(c0081sArr, 0, c0081sArr2, 0, c0081sArr.length);
            }
            this.f251O = c0081sArr2;
            c0081sArr = c0081sArr2;
        }
        C0081s c0081s = c0081sArr[i];
        if (c0081s == null) {
            C0081s c0081s2 = new C0081s(i);
            c0081sArr[i] = c0081s2;
            return c0081s2;
        }
        return c0081s;
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: f */
    public Context mo281f(Context context) {
        boolean z = true;
        this.f254R = true;
        int mo319o0 = mo319o0(context, m241K());
        Configuration configuration = null;
        if (f237h && (context instanceof ContextThemeWrapper)) {
            try {
                C0079q.m346a((ContextThemeWrapper) context, m246Q(context, mo319o0, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof C0879d) {
            try {
                ((C0879d) context).mo5159a(m246Q(context, mo319o0, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f236g) {
            return super.mo281f(context);
        }
        try {
            Configuration configuration2 = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
            Configuration configuration3 = context.getResources().getConfiguration();
            if (!configuration2.equals(configuration3)) {
                configuration = m250a0(configuration2, configuration3);
            }
            Configuration m246Q = m246Q(context, mo319o0, configuration);
            C0879d c0879d = new C0879d(context, C0853i.f4405d);
            c0879d.mo5159a(m246Q);
            boolean z2 = false;
            try {
                if (context.getTheme() == null) {
                    z = false;
                }
                z2 = z;
            } catch (NullPointerException unused3) {
            }
            if (z2) {
                C0466f.C0470b.m2530a(c0879d.getTheme());
            }
            return super.mo281f(c0879d);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Application failed to obtain resources from itself", e);
        }
    }

    /* renamed from: f0 */
    final CharSequence mo316f0() {
        Object obj = this.f271j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f278q;
    }

    /* renamed from: g0 */
    final Window.Callback mo317g0() {
        return this.f273l.getCallback();
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: i */
    public <T extends View> T mo282i(int i) {
        m248X();
        return (T) this.f273l.findViewById(i);
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: k */
    public int mo283k() {
        return this.f258V;
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: l */
    public MenuInflater mo284l() {
        if (this.f277p == null) {
            m253h0();
            AbstractC0051a abstractC0051a = this.f276o;
            this.f277p = new C0883g(abstractC0051a != null ? abstractC0051a.mo229k() : this.f272k);
        }
        return this.f277p;
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: m */
    public AbstractC0051a mo285m() {
        m253h0();
        return this.f276o;
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: n */
    public void mo286n() {
        LayoutInflater from = LayoutInflater.from(this.f272k);
        if (from.getFactory() == null) {
            C1116g.m6194b(from, this);
        } else if (from.getFactory2() instanceof LayoutInflater$Factory2C0059e) {
        } else {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* renamed from: n0 */
    public boolean mo318n0() {
        return this.f287z;
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: o */
    public void mo287o() {
        AbstractC0051a mo285m = mo285m();
        if (mo285m == null || !mo285m.mo231m()) {
            m257l0(0);
        }
    }

    /* renamed from: o0 */
    int mo319o0(Context context, int i) {
        AbstractC0073l m252d0;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        m252d0 = m251c0(context);
                    }
                } else if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() == 0) {
                    return -1;
                } else {
                    m252d0 = m252d0(context);
                }
                return m252d0.mo357c();
            }
            return i;
        }
        return -1;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return mo306S(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: p */
    public void mo288p(Configuration configuration) {
        AbstractC0051a mo285m;
        if (this.f245I && this.f239A && (mo285m = mo285m()) != null) {
            mo285m.mo232n(configuration);
        }
        C0229g.m1171b().mo1694g(this.f272k);
        m236H(false);
    }

    /* renamed from: p0 */
    boolean mo322p0() {
        AbstractC0876b abstractC0876b = this.f282u;
        if (abstractC0876b != null) {
            abstractC0876b.mo425c();
            return true;
        }
        AbstractC0051a mo285m = mo285m();
        return mo285m != null && mo285m.mo226h();
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: q */
    public void mo289q(Bundle bundle) {
        this.f254R = true;
        m236H(false);
        m249Y();
        Object obj = this.f271j;
        if (obj instanceof Activity) {
            String str = null;
            try {
                str = C0437f.m2404c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                AbstractC0051a mo329z0 = mo329z0();
                if (mo329z0 == null) {
                    this.f267e0 = true;
                } else {
                    mo329z0.mo237s(true);
                }
            }
            AbstractC0058d.m201c(this);
        }
        this.f255S = true;
    }

    /* renamed from: q0 */
    boolean mo323q0(int i, KeyEvent keyEvent) {
        boolean z = true;
        if (i == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z = false;
            }
            this.f253Q = z;
        } else if (i == 82) {
            m259r0(0, keyEvent);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo290r() {
        AbstractC0051a abstractC0051a;
        if (this.f271j instanceof Activity) {
            AbstractC0058d.m205x(this);
        }
        if (this.f264b0) {
            this.f273l.getDecorView().removeCallbacks(this.f266d0);
        }
        this.f256T = false;
        this.f257U = true;
        if (this.f258V != -100) {
            Object obj = this.f271j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f233d.put(this.f271j.getClass().getName(), Integer.valueOf(this.f258V));
                abstractC0051a = this.f276o;
                if (abstractC0051a != null) {
                    abstractC0051a.mo233o();
                }
                m244N();
            }
        }
        f233d.remove(this.f271j.getClass().getName());
        abstractC0051a = this.f276o;
        if (abstractC0051a != null) {
        }
        m244N();
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: s */
    public void mo291s(Bundle bundle) {
        m248X();
    }

    /* renamed from: s0 */
    boolean mo324s0(int i, KeyEvent keyEvent) {
        AbstractC0051a mo285m = mo285m();
        if (mo285m == null || !mo285m.mo234p(i, keyEvent)) {
            C0081s c0081s = this.f252P;
            if (c0081s != null && m231A0(c0081s, keyEvent.getKeyCode(), keyEvent, 1)) {
                C0081s c0081s2 = this.f252P;
                if (c0081s2 != null) {
                    c0081s2.f322n = true;
                }
                return true;
            }
            if (this.f252P == null) {
                C0081s mo315e0 = mo315e0(0, true);
                m232B0(mo315e0, keyEvent);
                boolean m231A0 = m231A0(mo315e0, keyEvent.getKeyCode(), keyEvent, 1);
                mo315e0.f321m = false;
                if (m231A0) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: t */
    public void mo292t() {
        AbstractC0051a mo285m = mo285m();
        if (mo285m != null) {
            mo285m.mo239u(true);
        }
    }

    /* renamed from: t0 */
    boolean mo325t0(int i, KeyEvent keyEvent) {
        if (i == 4) {
            boolean z = this.f253Q;
            this.f253Q = false;
            C0081s mo315e0 = mo315e0(0, false);
            if (mo315e0 != null && mo315e0.f323o) {
                if (!z) {
                    mo305P(mo315e0, true);
                }
                return true;
            } else if (mo322p0()) {
                return true;
            }
        } else if (i == 82) {
            m260u0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: u */
    public void mo293u(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: v */
    public void mo294v() {
        this.f256T = true;
        mo298G();
    }

    /* renamed from: v0 */
    void mo326v0(int i) {
        AbstractC0051a mo285m;
        if (i != 108 || (mo285m = mo285m()) == null) {
            return;
        }
        mo285m.mo227i(true);
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: w */
    public void mo295w() {
        this.f256T = false;
        AbstractC0051a mo285m = mo285m();
        if (mo285m != null) {
            mo285m.mo239u(false);
        }
    }

    /* renamed from: w0 */
    void mo327w0(int i) {
        if (i == 108) {
            AbstractC0051a mo285m = mo285m();
            if (mo285m == null) {
                return;
            }
            mo285m.mo227i(false);
        } else if (i != 0) {
        } else {
            C0081s mo315e0 = mo315e0(i, true);
            if (!mo315e0.f323o) {
                return;
            }
            mo305P(mo315e0, false);
        }
    }

    /* renamed from: x0 */
    void mo328x0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.AbstractC0058d
    /* renamed from: z */
    public boolean mo296z(int i) {
        int m234D0 = m234D0(i);
        if (!this.f249M || m234D0 != 108) {
            if (this.f245I && m234D0 == 1) {
                this.f245I = false;
            }
            if (m234D0 == 1) {
                m238I0();
                this.f249M = true;
                return true;
            } else if (m234D0 == 2) {
                m238I0();
                this.f243G = true;
                return true;
            } else if (m234D0 == 5) {
                m238I0();
                this.f244H = true;
                return true;
            } else if (m234D0 == 10) {
                m238I0();
                this.f247K = true;
                return true;
            } else if (m234D0 == 108) {
                m238I0();
                this.f245I = true;
                return true;
            } else if (m234D0 != 109) {
                return this.f273l.requestFeature(m234D0);
            } else {
                m238I0();
                this.f246J = true;
                return true;
            }
        }
        return false;
    }

    /* renamed from: z0 */
    final AbstractC0051a mo329z0() {
        return this.f276o;
    }
}

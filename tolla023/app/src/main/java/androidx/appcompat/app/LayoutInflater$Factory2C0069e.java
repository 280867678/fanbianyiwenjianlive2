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
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.appcompat.view.menu.C0123e;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.widget.AbstractC0266p;
import androidx.appcompat.widget.AbstractC0272t;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0240g;
import androidx.appcompat.widget.C0242g0;
import androidx.appcompat.widget.C0256l0;
import androidx.appcompat.widget.C0258m0;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.app.C0433a;
import androidx.core.app.C0448f;
import androidx.core.content.C0464b;
import androidx.core.content.p005d.C0477f;
import androidx.core.widget.C0506h;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0623h;
import com.p385uc.crashsdk.export.LogType;
import java.lang.Thread;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import p006b.p007a.C0871a;
import p006b.p007a.C0873c;
import p006b.p007a.C0876f;
import p006b.p007a.C0877g;
import p006b.p007a.C0879i;
import p006b.p007a.C0880j;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p007a.p014o.AbstractC0902b;
import p006b.p007a.p014o.C0905d;
import p006b.p007a.p014o.C0906e;
import p006b.p007a.p014o.C0907f;
import p006b.p007a.p014o.C0909g;
import p006b.p007a.p014o.Window$CallbackC0914i;
import p006b.p020d.C0947g;
import p006b.p028g.p037k.C1084c;
import p006b.p028g.p038l.AbstractC1152q;
import p006b.p028g.p038l.C1093a0;
import p006b.p028g.p038l.C1102c0;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1120f;
import p006b.p028g.p038l.C1142g;
import p006b.p028g.p038l.C1158w;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: androidx.appcompat.app.e */
/* loaded from: classes.dex */
public class LayoutInflater$Factory2C0069e extends AbstractC0068d implements C0126g.AbstractC0127a, LayoutInflater.Factory2 {

    /* renamed from: d */
    private static final C0947g<String, Integer> f233d = new C0947g<>();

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
    private C0091s[] f251O;

    /* renamed from: P */
    private C0091s f252P;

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
    private AbstractC0083l f262Z;

    /* renamed from: a0 */
    private AbstractC0083l f263a0;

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
    private C0095g f270h0;

    /* renamed from: j */
    final Object f271j;

    /* renamed from: k */
    final Context f272k;

    /* renamed from: l */
    Window f273l;

    /* renamed from: m */
    private C0081j f274m;

    /* renamed from: n */
    final AbstractC0067c f275n;

    /* renamed from: o */
    AbstractC0061a f276o;

    /* renamed from: p */
    MenuInflater f277p;

    /* renamed from: q */
    private CharSequence f278q;

    /* renamed from: r */
    private AbstractC0266p f279r;

    /* renamed from: s */
    private C0078h f280s;

    /* renamed from: t */
    private C0092t f281t;

    /* renamed from: u */
    AbstractC0902b f282u;

    /* renamed from: v */
    ActionBarContextView f283v;

    /* renamed from: w */
    PopupWindow f284w;

    /* renamed from: x */
    Runnable f285x;

    /* renamed from: y */
    C1093a0 f286y;

    /* renamed from: z */
    private boolean f287z;

    /* renamed from: androidx.appcompat.app.e$a */
    /* loaded from: classes.dex */
    class C0070a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a */
        final /* synthetic */ Thread.UncaughtExceptionHandler f288a;

        C0070a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f288a = uncaughtExceptionHandler;
        }

        /* renamed from: a */
        private boolean m27362a(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (!m27362a(th)) {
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
    public class RunnableC0071b implements Runnable {
        RunnableC0071b() {
            LayoutInflater$Factory2C0069e.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e = LayoutInflater$Factory2C0069e.this;
            if ((layoutInflater$Factory2C0069e.f265c0 & 1) != 0) {
                layoutInflater$Factory2C0069e.m27410V(0);
            }
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e2 = LayoutInflater$Factory2C0069e.this;
            if ((layoutInflater$Factory2C0069e2.f265c0 & 4096) != 0) {
                layoutInflater$Factory2C0069e2.m27410V(108);
            }
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e3 = LayoutInflater$Factory2C0069e.this;
            layoutInflater$Factory2C0069e3.f264b0 = false;
            layoutInflater$Factory2C0069e3.f265c0 = 0;
        }
    }

    /* renamed from: androidx.appcompat.app.e$c */
    /* loaded from: classes.dex */
    public class C0072c implements AbstractC1152q {
        C0072c() {
            LayoutInflater$Factory2C0069e.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1152q
        /* renamed from: a */
        public C1110e0 mo9903a(View view, C1110e0 c1110e0) {
            int m22834h = c1110e0.m22834h();
            int m27420M0 = LayoutInflater$Factory2C0069e.this.m27420M0(c1110e0, null);
            if (m22834h != m27420M0) {
                c1110e0 = c1110e0.m22828n(c1110e0.m22836f(), m27420M0, c1110e0.m22835g(), c1110e0.m22837e());
            }
            return C1158w.m22602Z(view, c1110e0);
        }
    }

    /* renamed from: androidx.appcompat.app.e$d */
    /* loaded from: classes.dex */
    public class C0073d implements AbstractC0272t.AbstractC0273a {
        C0073d() {
            LayoutInflater$Factory2C0069e.this = r1;
        }

        @Override // androidx.appcompat.widget.AbstractC0272t.AbstractC0273a
        /* renamed from: a */
        public void mo26562a(Rect rect) {
            rect.top = LayoutInflater$Factory2C0069e.this.m27420M0(null, rect);
        }
    }

    /* renamed from: androidx.appcompat.app.e$e */
    /* loaded from: classes.dex */
    public class C0074e implements ContentFrameLayout.AbstractC0182a {
        C0074e() {
            LayoutInflater$Factory2C0069e.this = r1;
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.AbstractC0182a
        /* renamed from: a */
        public void mo27015a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.AbstractC0182a
        public void onDetachedFromWindow() {
            LayoutInflater$Factory2C0069e.this.m27412T();
        }
    }

    /* renamed from: androidx.appcompat.app.e$f */
    /* loaded from: classes.dex */
    public class RunnableC0075f implements Runnable {

        /* renamed from: androidx.appcompat.app.e$f$a */
        /* loaded from: classes.dex */
        class C0076a extends C1102c0 {
            C0076a() {
                RunnableC0075f.this = r1;
            }

            @Override // p006b.p028g.p038l.AbstractC1100b0
            /* renamed from: b */
            public void mo22856b(View view) {
                LayoutInflater$Factory2C0069e.this.f283v.setAlpha(1.0f);
                LayoutInflater$Factory2C0069e.this.f286y.m22875f(null);
                LayoutInflater$Factory2C0069e.this.f286y = null;
            }

            @Override // p006b.p028g.p038l.C1102c0, p006b.p028g.p038l.AbstractC1100b0
            /* renamed from: c */
            public void mo22853c(View view) {
                LayoutInflater$Factory2C0069e.this.f283v.setVisibility(0);
            }
        }

        RunnableC0075f() {
            LayoutInflater$Factory2C0069e.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e = LayoutInflater$Factory2C0069e.this;
            layoutInflater$Factory2C0069e.f284w.showAtLocation(layoutInflater$Factory2C0069e.f283v, 55, 0, 0);
            LayoutInflater$Factory2C0069e.this.m27409W();
            if (!LayoutInflater$Factory2C0069e.this.m27436E0()) {
                LayoutInflater$Factory2C0069e.this.f283v.setAlpha(1.0f);
                LayoutInflater$Factory2C0069e.this.f283v.setVisibility(0);
                return;
            }
            LayoutInflater$Factory2C0069e.this.f283v.setAlpha(0.0f);
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e2 = LayoutInflater$Factory2C0069e.this;
            layoutInflater$Factory2C0069e2.f286y = C1158w.m22595d(layoutInflater$Factory2C0069e2.f283v).m22880a(1.0f);
            LayoutInflater$Factory2C0069e.this.f286y.m22875f(new C0076a());
        }
    }

    /* renamed from: androidx.appcompat.app.e$g */
    /* loaded from: classes.dex */
    public class C0077g extends C1102c0 {
        C0077g() {
            LayoutInflater$Factory2C0069e.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: b */
        public void mo22856b(View view) {
            LayoutInflater$Factory2C0069e.this.f283v.setAlpha(1.0f);
            LayoutInflater$Factory2C0069e.this.f286y.m22875f(null);
            LayoutInflater$Factory2C0069e.this.f286y = null;
        }

        @Override // p006b.p028g.p038l.C1102c0, p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: c */
        public void mo22853c(View view) {
            LayoutInflater$Factory2C0069e.this.f283v.setVisibility(0);
            LayoutInflater$Factory2C0069e.this.f283v.sendAccessibilityEvent(32);
            if (LayoutInflater$Factory2C0069e.this.f283v.getParent() instanceof View) {
                C1158w.m22580k0((View) LayoutInflater$Factory2C0069e.this.f283v.getParent());
            }
        }
    }

    /* renamed from: androidx.appcompat.app.e$h */
    /* loaded from: classes.dex */
    public final class C0078h implements AbstractC0141m.AbstractC0142a {
        C0078h() {
            LayoutInflater$Factory2C0069e.this = r1;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: b */
        public void mo26798b(C0126g c0126g, boolean z) {
            LayoutInflater$Factory2C0069e.this.m27421M(c0126g);
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: c */
        public boolean mo26797c(C0126g c0126g) {
            Window.Callback m27397g0 = LayoutInflater$Factory2C0069e.this.m27397g0();
            if (m27397g0 != null) {
                m27397g0.onMenuOpened(108, c0126g);
                return true;
            }
            return true;
        }
    }

    /* renamed from: androidx.appcompat.app.e$i */
    /* loaded from: classes.dex */
    public class C0079i implements AbstractC0902b.AbstractC0903a {

        /* renamed from: a */
        private AbstractC0902b.AbstractC0903a f297a;

        /* renamed from: androidx.appcompat.app.e$i$a */
        /* loaded from: classes.dex */
        class C0080a extends C1102c0 {
            C0080a() {
                C0079i.this = r1;
            }

            @Override // p006b.p028g.p038l.AbstractC1100b0
            /* renamed from: b */
            public void mo22856b(View view) {
                LayoutInflater$Factory2C0069e.this.f283v.setVisibility(8);
                LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e = LayoutInflater$Factory2C0069e.this;
                PopupWindow popupWindow = layoutInflater$Factory2C0069e.f284w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflater$Factory2C0069e.f283v.getParent() instanceof View) {
                    C1158w.m22580k0((View) LayoutInflater$Factory2C0069e.this.f283v.getParent());
                }
                LayoutInflater$Factory2C0069e.this.f283v.removeAllViews();
                LayoutInflater$Factory2C0069e.this.f286y.m22875f(null);
                LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e2 = LayoutInflater$Factory2C0069e.this;
                layoutInflater$Factory2C0069e2.f286y = null;
                C1158w.m22580k0(layoutInflater$Factory2C0069e2.f240B);
            }
        }

        public C0079i(AbstractC0902b.AbstractC0903a abstractC0903a) {
            LayoutInflater$Factory2C0069e.this = r1;
            this.f297a = abstractC0903a;
        }

        @Override // p006b.p007a.p014o.AbstractC0902b.AbstractC0903a
        /* renamed from: a */
        public void mo23684a(AbstractC0902b abstractC0902b) {
            this.f297a.mo23684a(abstractC0902b);
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e = LayoutInflater$Factory2C0069e.this;
            if (layoutInflater$Factory2C0069e.f284w != null) {
                layoutInflater$Factory2C0069e.f273l.getDecorView().removeCallbacks(LayoutInflater$Factory2C0069e.this.f285x);
            }
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e2 = LayoutInflater$Factory2C0069e.this;
            if (layoutInflater$Factory2C0069e2.f283v != null) {
                layoutInflater$Factory2C0069e2.m27409W();
                LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e3 = LayoutInflater$Factory2C0069e.this;
                layoutInflater$Factory2C0069e3.f286y = C1158w.m22595d(layoutInflater$Factory2C0069e3.f283v).m22880a(0.0f);
                LayoutInflater$Factory2C0069e.this.f286y.m22875f(new C0080a());
            }
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e4 = LayoutInflater$Factory2C0069e.this;
            AbstractC0067c abstractC0067c = layoutInflater$Factory2C0069e4.f275n;
            if (abstractC0067c != null) {
                abstractC0067c.mo27340k(layoutInflater$Factory2C0069e4.f282u);
            }
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e5 = LayoutInflater$Factory2C0069e.this;
            layoutInflater$Factory2C0069e5.f282u = null;
            C1158w.m22580k0(layoutInflater$Factory2C0069e5.f240B);
        }

        @Override // p006b.p007a.p014o.AbstractC0902b.AbstractC0903a
        /* renamed from: b */
        public boolean mo23683b(AbstractC0902b abstractC0902b, Menu menu) {
            return this.f297a.mo23683b(abstractC0902b, menu);
        }

        @Override // p006b.p007a.p014o.AbstractC0902b.AbstractC0903a
        /* renamed from: c */
        public boolean mo23682c(AbstractC0902b abstractC0902b, Menu menu) {
            C1158w.m22580k0(LayoutInflater$Factory2C0069e.this.f240B);
            return this.f297a.mo23682c(abstractC0902b, menu);
        }

        @Override // p006b.p007a.p014o.AbstractC0902b.AbstractC0903a
        /* renamed from: d */
        public boolean mo23681d(AbstractC0902b abstractC0902b, MenuItem menuItem) {
            return this.f297a.mo23681d(abstractC0902b, menuItem);
        }
    }

    /* renamed from: androidx.appcompat.app.e$j */
    /* loaded from: classes.dex */
    public class C0081j extends Window$CallbackC0914i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0081j(Window.Callback callback) {
            super(callback);
            LayoutInflater$Factory2C0069e.this = r1;
        }

        /* renamed from: b */
        final ActionMode m27361b(ActionMode.Callback callback) {
            C0907f.C0908a c0908a = new C0907f.C0908a(LayoutInflater$Factory2C0069e.this.f272k, callback);
            AbstractC0902b m27432G0 = LayoutInflater$Factory2C0069e.this.m27432G0(c0908a);
            if (m27432G0 != null) {
                return c0908a.m23680e(m27432G0);
            }
            return null;
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflater$Factory2C0069e.this.m27411U(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || LayoutInflater$Factory2C0069e.this.m27375s0(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof C0126g)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            LayoutInflater$Factory2C0069e.this.m27369v0(i);
            return true;
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            LayoutInflater$Factory2C0069e.this.m27367w0(i);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            C0126g c0126g = menu instanceof C0126g ? (C0126g) menu : null;
            if (i == 0 && c0126g == null) {
                return false;
            }
            if (c0126g != null) {
                c0126g.m27200e0(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (c0126g != null) {
                c0126g.m27200e0(false);
            }
            return onPreparePanel;
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            C0126g c0126g;
            C0091s m27400e0 = LayoutInflater$Factory2C0069e.this.m27400e0(0, true);
            if (m27400e0 == null || (c0126g = m27400e0.f318j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, c0126g, i);
            }
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return LayoutInflater$Factory2C0069e.this.m27385n0() ? m27361b(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            return (!LayoutInflater$Factory2C0069e.this.m27385n0() || i != 0) ? super.onWindowStartingActionMode(callback, i) : m27361b(callback);
        }
    }

    /* renamed from: androidx.appcompat.app.e$k */
    /* loaded from: classes.dex */
    public class C0082k extends AbstractC0083l {

        /* renamed from: c */
        private final PowerManager f301c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0082k(Context context) {
            super();
            LayoutInflater$Factory2C0069e.this = r1;
            this.f301c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0069e.AbstractC0083l
        /* renamed from: b */
        IntentFilter mo27358b() {
            if (Build.VERSION.SDK_INT >= 21) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            }
            return null;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0069e.AbstractC0083l
        /* renamed from: c */
        public int mo27357c() {
            return (Build.VERSION.SDK_INT < 21 || !this.f301c.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0069e.AbstractC0083l
        /* renamed from: d */
        public void mo27356d() {
            LayoutInflater$Factory2C0069e.this.m27433G();
        }
    }

    /* renamed from: androidx.appcompat.app.e$l */
    /* loaded from: classes.dex */
    public abstract class AbstractC0083l {

        /* renamed from: a */
        private BroadcastReceiver f303a;

        /* renamed from: androidx.appcompat.app.e$l$a */
        /* loaded from: classes.dex */
        public class C0084a extends BroadcastReceiver {
            C0084a() {
                AbstractC0083l.this = r1;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AbstractC0083l.this.mo27356d();
            }
        }

        AbstractC0083l() {
            LayoutInflater$Factory2C0069e.this = r1;
        }

        /* renamed from: a */
        void m27360a() {
            BroadcastReceiver broadcastReceiver = this.f303a;
            if (broadcastReceiver != null) {
                try {
                    LayoutInflater$Factory2C0069e.this.f272k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f303a = null;
            }
        }

        /* renamed from: b */
        abstract IntentFilter mo27358b();

        /* renamed from: c */
        abstract int mo27357c();

        /* renamed from: d */
        abstract void mo27356d();

        /* renamed from: e */
        void m27359e() {
            m27360a();
            IntentFilter mo27358b = mo27358b();
            if (mo27358b == null || mo27358b.countActions() == 0) {
                return;
            }
            if (this.f303a == null) {
                this.f303a = new C0084a();
            }
            LayoutInflater$Factory2C0069e.this.f272k.registerReceiver(this.f303a, mo27358b);
        }
    }

    /* renamed from: androidx.appcompat.app.e$m */
    /* loaded from: classes.dex */
    public class C0085m extends AbstractC0083l {

        /* renamed from: c */
        private final C0105k f306c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0085m(C0105k c0105k) {
            super();
            LayoutInflater$Factory2C0069e.this = r1;
            this.f306c = c0105k;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0069e.AbstractC0083l
        /* renamed from: b */
        IntentFilter mo27358b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0069e.AbstractC0083l
        /* renamed from: c */
        public int mo27357c() {
            return this.f306c.m27303d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.LayoutInflater$Factory2C0069e.AbstractC0083l
        /* renamed from: d */
        public void mo27356d() {
            LayoutInflater$Factory2C0069e.this.m27433G();
        }
    }

    /* renamed from: androidx.appcompat.app.e$n */
    /* loaded from: classes.dex */
    public static class C0086n {
        /* renamed from: a */
        static void m27355a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i = configuration.densityDpi;
            int i2 = configuration2.densityDpi;
            if (i != i2) {
                configuration3.densityDpi = i2;
            }
        }
    }

    /* renamed from: androidx.appcompat.app.e$o */
    /* loaded from: classes.dex */
    public static class C0087o {
        /* renamed from: a */
        static void m27354a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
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
    public static class C0088p {
        /* renamed from: a */
        static void m27353a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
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
    private static class C0089q {
        /* renamed from: a */
        static void m27352a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* renamed from: androidx.appcompat.app.e$r */
    /* loaded from: classes.dex */
    public class C0090r extends ContentFrameLayout {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0090r(Context context) {
            super(context);
            LayoutInflater$Factory2C0069e.this = r1;
        }

        /* renamed from: c */
        private boolean m27351c(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflater$Factory2C0069e.this.m27411U(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m27351c((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            LayoutInflater$Factory2C0069e.this.m27417O(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(C0881a.m23785d(getContext(), i));
        }
    }

    /* renamed from: androidx.appcompat.app.e$s */
    /* loaded from: classes.dex */
    public static final class C0091s {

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
        C0126g f318j;

        /* renamed from: k */
        C0123e f319k;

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

        C0091s(int i) {
            this.f309a = i;
        }

        /* renamed from: a */
        AbstractC0143n m27350a(AbstractC0141m.AbstractC0142a abstractC0142a) {
            if (this.f318j == null) {
                return null;
            }
            if (this.f319k == null) {
                C0123e c0123e = new C0123e(this.f320l, C0877g.f4368l);
                this.f319k = c0123e;
                c0123e.mo27129h(abstractC0142a);
                this.f318j.m27207b(this.f319k);
            }
            return this.f319k.m27237k(this.f315g);
        }

        /* renamed from: b */
        public boolean m27349b() {
            if (this.f316h == null) {
                return false;
            }
            return this.f317i != null || this.f319k.m27238a().getCount() > 0;
        }

        /* renamed from: c */
        void m27348c(C0126g c0126g) {
            C0123e c0123e;
            C0126g c0126g2 = this.f318j;
            if (c0126g == c0126g2) {
                return;
            }
            if (c0126g2 != null) {
                c0126g2.m27217Q(this.f319k);
            }
            this.f318j = c0126g;
            if (c0126g == null || (c0123e = this.f319k) == null) {
                return;
            }
            c0126g.m27207b(c0123e);
        }

        /* renamed from: d */
        void m27347d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(C0871a.f4216a, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                newTheme.applyStyle(i, true);
            }
            newTheme.resolveAttribute(C0871a.f4206G, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 == 0) {
                i2 = C0879i.f4395c;
            }
            newTheme.applyStyle(i2, true);
            C0905d c0905d = new C0905d(context, 0);
            c0905d.getTheme().setTo(newTheme);
            this.f320l = c0905d;
            TypedArray obtainStyledAttributes = c0905d.obtainStyledAttributes(C0880j.f4404B0);
            this.f310b = obtainStyledAttributes.getResourceId(C0880j.f4419E0, 0);
            this.f314f = obtainStyledAttributes.getResourceId(C0880j.f4414D0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.appcompat.app.e$t */
    /* loaded from: classes.dex */
    public final class C0092t implements AbstractC0141m.AbstractC0142a {
        C0092t() {
            LayoutInflater$Factory2C0069e.this = r1;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: b */
        public void mo26798b(C0126g c0126g, boolean z) {
            C0126g mo27120F = c0126g.mo27120F();
            boolean z2 = mo27120F != c0126g;
            LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e = LayoutInflater$Factory2C0069e.this;
            if (z2) {
                c0126g = mo27120F;
            }
            C0091s m27406Z = layoutInflater$Factory2C0069e.m27406Z(c0126g);
            if (m27406Z != null) {
                if (!z2) {
                    LayoutInflater$Factory2C0069e.this.m27416P(m27406Z, z);
                    return;
                }
                LayoutInflater$Factory2C0069e.this.m27423L(m27406Z.f309a, m27406Z, mo27120F);
                LayoutInflater$Factory2C0069e.this.m27416P(m27406Z, true);
            }
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: c */
        public boolean mo26797c(C0126g c0126g) {
            Window.Callback m27397g0;
            if (c0126g == c0126g.mo27120F()) {
                LayoutInflater$Factory2C0069e layoutInflater$Factory2C0069e = LayoutInflater$Factory2C0069e.this;
                if (!layoutInflater$Factory2C0069e.f245I || (m27397g0 = layoutInflater$Factory2C0069e.m27397g0()) == null || LayoutInflater$Factory2C0069e.this.f257U) {
                    return true;
                }
                m27397g0.onMenuOpened(108, c0126g);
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
        Thread.setDefaultUncaughtExceptionHandler(new C0070a(Thread.getDefaultUncaughtExceptionHandler()));
        f238i = true;
    }

    public LayoutInflater$Factory2C0069e(Activity activity, AbstractC0067c abstractC0067c) {
        this(activity, null, abstractC0067c, activity);
    }

    public LayoutInflater$Factory2C0069e(Dialog dialog, AbstractC0067c abstractC0067c) {
        this(dialog.getContext(), dialog.getWindow(), abstractC0067c, dialog);
    }

    private LayoutInflater$Factory2C0069e(Context context, Window window, AbstractC0067c abstractC0067c, Object obj) {
        C0947g<String, Integer> c0947g;
        Integer num;
        AppCompatActivity m27426J0;
        this.f286y = null;
        this.f287z = true;
        this.f258V = -100;
        this.f266d0 = new RunnableC0071b();
        this.f272k = context;
        this.f275n = abstractC0067c;
        this.f271j = obj;
        if (this.f258V == -100 && (obj instanceof Dialog) && (m27426J0 = m27426J0()) != null) {
            this.f258V = m27426J0.m27477w0().mo27392k();
        }
        if (this.f258V == -100 && (num = (c0947g = f233d).get(obj.getClass().getName())) != null) {
            this.f258V = num.intValue();
            c0947g.remove(obj.getClass().getName());
        }
        if (window != null) {
            m27427J(window);
        }
        C0240g.m26765h();
    }

    /* renamed from: A0 */
    private boolean m27444A0(C0091s c0091s, int i, KeyEvent keyEvent, int i2) {
        C0126g c0126g;
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c0091s.f321m || m27442B0(c0091s, keyEvent)) && (c0126g = c0091s.f318j) != null) {
            z = c0126g.performShortcut(i, keyEvent, i2);
        }
        if (z && (i2 & 1) == 0 && this.f279r == null) {
            m27416P(c0091s, true);
        }
        return z;
    }

    /* renamed from: B0 */
    private boolean m27442B0(C0091s c0091s, KeyEvent keyEvent) {
        AbstractC0266p abstractC0266p;
        AbstractC0266p abstractC0266p2;
        AbstractC0266p abstractC0266p3;
        if (this.f257U) {
            return false;
        }
        if (c0091s.f321m) {
            return true;
        }
        C0091s c0091s2 = this.f252P;
        if (c0091s2 != null && c0091s2 != c0091s) {
            m27416P(c0091s2, false);
        }
        Window.Callback m27397g0 = m27397g0();
        if (m27397g0 != null) {
            c0091s.f317i = m27397g0.onCreatePanelView(c0091s.f309a);
        }
        int i = c0091s.f309a;
        boolean z = i == 0 || i == 108;
        if (z && (abstractC0266p3 = this.f279r) != null) {
            abstractC0266p3.mo26611c();
        }
        if (c0091s.f317i == null && (!z || !(m27363z0() instanceof C0098i))) {
            C0126g c0126g = c0091s.f318j;
            if (c0126g == null || c0091s.f326r) {
                if (c0126g == null && (!m27391k0(c0091s) || c0091s.f318j == null)) {
                    return false;
                }
                if (z && this.f279r != null) {
                    if (this.f280s == null) {
                        this.f280s = new C0078h();
                    }
                    this.f279r.mo26613a(c0091s.f318j, this.f280s);
                }
                c0091s.f318j.m27196h0();
                if (!m27397g0.onCreatePanelMenu(c0091s.f309a, c0091s.f318j)) {
                    c0091s.m27348c(null);
                    if (z && (abstractC0266p = this.f279r) != null) {
                        abstractC0266p.mo26613a(null, this.f280s);
                    }
                    return false;
                }
                c0091s.f326r = false;
            }
            c0091s.f318j.m27196h0();
            Bundle bundle = c0091s.f327s;
            if (bundle != null) {
                c0091s.f318j.m27216R(bundle);
                c0091s.f327s = null;
            }
            if (!m27397g0.onPreparePanel(0, c0091s.f317i, c0091s.f318j)) {
                if (z && (abstractC0266p2 = this.f279r) != null) {
                    abstractC0266p2.mo26613a(null, this.f280s);
                }
                c0091s.f318j.m27197g0();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            c0091s.f324p = z2;
            c0091s.f318j.setQwertyMode(z2);
            c0091s.f318j.m27197g0();
        }
        c0091s.f321m = true;
        c0091s.f322n = false;
        this.f252P = c0091s;
        return true;
    }

    /* renamed from: C0 */
    private void m27440C0(boolean z) {
        AbstractC0266p abstractC0266p = this.f279r;
        if (abstractC0266p == null || !abstractC0266p.mo26610d() || (ViewConfiguration.get(this.f272k).hasPermanentMenuKey() && !this.f279r.mo26609f())) {
            C0091s m27400e0 = m27400e0(0, true);
            m27400e0.f325q = true;
            m27416P(m27400e0, false);
            m27365y0(m27400e0, null);
            return;
        }
        Window.Callback m27397g0 = m27397g0();
        if (this.f279r.mo26612b() && z) {
            this.f279r.mo26608g();
            if (this.f257U) {
                return;
            }
            m27397g0.onPanelClosed(108, m27400e0(0, true).f318j);
        } else if (m27397g0 == null || this.f257U) {
        } else {
            if (this.f264b0 && (this.f265c0 & 1) != 0) {
                this.f273l.getDecorView().removeCallbacks(this.f266d0);
                this.f266d0.run();
            }
            C0091s m27400e02 = m27400e0(0, true);
            C0126g c0126g = m27400e02.f318j;
            if (c0126g == null || m27400e02.f326r || !m27397g0.onPreparePanel(0, m27400e02.f317i, c0126g)) {
                return;
            }
            m27397g0.onMenuOpened(108, m27400e02.f318j);
            this.f279r.mo26607h();
        }
    }

    /* renamed from: D0 */
    private int m27438D0(int i) {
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
    private boolean m27434F0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f273l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || C1158w.m22612R((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* renamed from: H */
    private boolean m27431H(boolean z) {
        if (this.f257U) {
            return false;
        }
        int m27425K = m27425K();
        boolean m27424K0 = m27424K0(m27383o0(this.f272k, m27425K), z);
        if (m27425K == 0) {
            m27401d0(this.f272k).m27359e();
        } else {
            AbstractC0083l abstractC0083l = this.f262Z;
            if (abstractC0083l != null) {
                abstractC0083l.m27360a();
            }
        }
        if (m27425K == 3) {
            m27403c0(this.f272k).m27359e();
        } else {
            AbstractC0083l abstractC0083l2 = this.f263a0;
            if (abstractC0083l2 != null) {
                abstractC0083l2.m27360a();
            }
        }
        return m27424K0;
    }

    /* renamed from: I */
    private void m27429I() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f240B.findViewById(16908290);
        View decorView = this.f273l.getDecorView();
        contentFrameLayout.m27016b(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f272k.obtainStyledAttributes(C0880j.f4404B0);
        obtainStyledAttributes.getValue(C0880j.f4464N0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(C0880j.f4469O0, contentFrameLayout.getMinWidthMinor());
        int i = C0880j.f4454L0;
        if (obtainStyledAttributes.hasValue(i)) {
            obtainStyledAttributes.getValue(i, contentFrameLayout.getFixedWidthMajor());
        }
        int i2 = C0880j.f4459M0;
        if (obtainStyledAttributes.hasValue(i2)) {
            obtainStyledAttributes.getValue(i2, contentFrameLayout.getFixedWidthMinor());
        }
        int i3 = C0880j.f4444J0;
        if (obtainStyledAttributes.hasValue(i3)) {
            obtainStyledAttributes.getValue(i3, contentFrameLayout.getFixedHeightMajor());
        }
        int i4 = C0880j.f4449K0;
        if (obtainStyledAttributes.hasValue(i4)) {
            obtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* renamed from: I0 */
    private void m27428I0() {
        if (!this.f239A) {
            return;
        }
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    /* renamed from: J */
    private void m27427J(Window window) {
        if (this.f273l == null) {
            Window.Callback callback = window.getCallback();
            if (callback instanceof C0081j) {
                throw new IllegalStateException("AppCompat has already installed itself into the Window");
            }
            C0081j c0081j = new C0081j(callback);
            this.f274m = c0081j;
            window.setCallback(c0081j);
            C0242g0 m26736u = C0242g0.m26736u(this.f272k, null, f235f);
            Drawable m26749h = m26736u.m26749h(0);
            if (m26749h != null) {
                window.setBackgroundDrawable(m26749h);
            }
            m26736u.m26734w();
            this.f273l = window;
            return;
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    /* renamed from: J0 */
    private AppCompatActivity m27426J0() {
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
    private int m27425K() {
        int i = this.f258V;
        return i != -100 ? i : AbstractC0068d.m27448j();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m27424K0(int i, boolean z) {
        boolean z2;
        Configuration m27415Q = m27415Q(this.f272k, i, null);
        boolean m27387m0 = m27387m0();
        int i2 = this.f272k.getResources().getConfiguration().uiMode & 48;
        int i3 = m27415Q.uiMode & 48;
        boolean z3 = true;
        if (i2 != i3 && z && !m27387m0 && this.f254R && (f236g || this.f255S)) {
            Object obj = this.f271j;
            if ((obj instanceof Activity) && !((Activity) obj).isChild()) {
                C0433a.m25765m((Activity) this.f271j);
                z2 = true;
                if (!z2 || i2 == i3) {
                    z3 = z2;
                } else {
                    m27422L0(i3, m27387m0, null);
                }
                if (z3) {
                    Object obj2 = this.f271j;
                    if (obj2 instanceof AppCompatActivity) {
                        ((AppCompatActivity) obj2).m27474z0(i);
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
    private void m27422L0(int i, boolean z, Configuration configuration) {
        Resources resources = this.f272k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            C0097h.m27322a(resources);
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
            if (activity instanceof AbstractC0623h) {
                if (!((AbstractC0623h) activity).getLifecycle().mo24996b().isAtLeast(AbstractC0618e.EnumC0620b.STARTED)) {
                    return;
                }
            } else if (!this.f256T) {
                return;
            }
            activity.onConfigurationChanged(configuration2);
        }
    }

    /* renamed from: N */
    private void m27419N() {
        AbstractC0083l abstractC0083l = this.f262Z;
        if (abstractC0083l != null) {
            abstractC0083l.m27360a();
        }
        AbstractC0083l abstractC0083l2 = this.f263a0;
        if (abstractC0083l2 != null) {
            abstractC0083l2.m27360a();
        }
    }

    /* renamed from: N0 */
    private void m27418N0(View view) {
        Context context;
        int i;
        if ((C1158w.m22624L(view) & 8192) != 0) {
            context = this.f272k;
            i = C0873c.f4244b;
        } else {
            context = this.f272k;
            i = C0873c.f4243a;
        }
        view.setBackgroundColor(C0464b.m25682b(context, i));
    }

    /* renamed from: Q */
    private Configuration m27415Q(Context context, int i, Configuration configuration) {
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
    private ViewGroup m27414R() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.f272k.obtainStyledAttributes(C0880j.f4404B0);
        int i = C0880j.f4429G0;
        if (!obtainStyledAttributes.hasValue(i)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(C0880j.f4474P0, false)) {
            mo27364z(1);
        } else if (obtainStyledAttributes.getBoolean(i, false)) {
            mo27364z(108);
        }
        if (obtainStyledAttributes.getBoolean(C0880j.f4434H0, false)) {
            mo27364z(109);
        }
        if (obtainStyledAttributes.getBoolean(C0880j.f4439I0, false)) {
            mo27364z(10);
        }
        this.f248L = obtainStyledAttributes.getBoolean(C0880j.f4409C0, false);
        obtainStyledAttributes.recycle();
        m27407Y();
        this.f273l.getDecorView();
        LayoutInflater from = LayoutInflater.from(this.f272k);
        if (this.f249M) {
            viewGroup = (ViewGroup) from.inflate(this.f247K ? C0877g.f4373q : C0877g.f4372p, (ViewGroup) null);
        } else if (this.f248L) {
            viewGroup = (ViewGroup) from.inflate(C0877g.f4364h, (ViewGroup) null);
            this.f246J = false;
            this.f245I = false;
        } else if (this.f245I) {
            TypedValue typedValue = new TypedValue();
            this.f272k.getTheme().resolveAttribute(C0871a.f4222g, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C0905d(this.f272k, typedValue.resourceId) : this.f272k).inflate(C0877g.f4374r, (ViewGroup) null);
            AbstractC0266p abstractC0266p = (AbstractC0266p) viewGroup.findViewById(C0876f.f4347q);
            this.f279r = abstractC0266p;
            abstractC0266p.setWindowCallback(m27397g0());
            if (this.f246J) {
                this.f279r.mo26606i(109);
            }
            if (this.f243G) {
                this.f279r.mo26606i(2);
            }
            if (this.f244H) {
                this.f279r.mo26606i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f245I + ", windowActionBarOverlay: " + this.f246J + ", android:windowIsFloating: " + this.f248L + ", windowActionModeOverlay: " + this.f247K + ", windowNoTitle: " + this.f249M + " }");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            C1158w.m22643B0(viewGroup, new C0072c());
        } else if (viewGroup instanceof AbstractC0272t) {
            ((AbstractC0272t) viewGroup).setOnFitSystemWindowsListener(new C0073d());
        }
        if (this.f279r == null) {
            this.f241C = (TextView) viewGroup.findViewById(C0876f.f4327S);
        }
        C0258m0.m26676c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C0876f.f4332b);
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
        contentFrameLayout.setAttachListener(new C0074e());
        return viewGroup;
    }

    /* renamed from: X */
    private void m27408X() {
        if (!this.f239A) {
            this.f240B = m27414R();
            CharSequence m27398f0 = m27398f0();
            if (!TextUtils.isEmpty(m27398f0)) {
                AbstractC0266p abstractC0266p = this.f279r;
                if (abstractC0266p != null) {
                    abstractC0266p.setWindowTitle(m27398f0);
                } else if (m27363z0() != null) {
                    m27363z0().mo27274v(m27398f0);
                } else {
                    TextView textView = this.f241C;
                    if (textView != null) {
                        textView.setText(m27398f0);
                    }
                }
            }
            m27429I();
            m27366x0(this.f240B);
            this.f239A = true;
            C0091s m27400e0 = m27400e0(0, false);
            if (this.f257U) {
                return;
            }
            if (m27400e0 != null && m27400e0.f318j != null) {
                return;
            }
            m27389l0(108);
        }
    }

    /* renamed from: Y */
    private void m27407Y() {
        if (this.f273l == null) {
            Object obj = this.f271j;
            if (obj instanceof Activity) {
                m27427J(((Activity) obj).getWindow());
            }
        }
        if (this.f273l != null) {
            return;
        }
        throw new IllegalStateException("We have not been given a Window");
    }

    /* renamed from: a0 */
    private static Configuration m27405a0(Configuration configuration, Configuration configuration2) {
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
                C0087o.m27354a(configuration, configuration2, configuration3);
            } else if (!C1084c.m22901a(configuration.locale, configuration2.locale)) {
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
                C0088p.m27353a(configuration, configuration2, configuration3);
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
                C0086n.m27355a(configuration, configuration2, configuration3);
            }
        }
        return configuration3;
    }

    /* renamed from: c0 */
    private AbstractC0083l m27403c0(Context context) {
        if (this.f263a0 == null) {
            this.f263a0 = new C0082k(context);
        }
        return this.f263a0;
    }

    /* renamed from: d0 */
    private AbstractC0083l m27401d0(Context context) {
        if (this.f262Z == null) {
            this.f262Z = new C0085m(C0105k.m27306a(context));
        }
        return this.f262Z;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m27396h0() {
        C0107l c0107l;
        AbstractC0061a abstractC0061a;
        m27408X();
        if (!this.f245I || this.f276o != null) {
            return;
        }
        Object obj = this.f271j;
        if (!(obj instanceof Activity)) {
            if (obj instanceof Dialog) {
                c0107l = new C0107l((Dialog) this.f271j);
            }
            abstractC0061a = this.f276o;
            if (abstractC0061a != null) {
                return;
            }
            abstractC0061a.mo27277s(this.f267e0);
            return;
        }
        c0107l = new C0107l((Activity) this.f271j, this.f246J);
        this.f276o = c0107l;
        abstractC0061a = this.f276o;
        if (abstractC0061a != null) {
        }
    }

    /* renamed from: i0 */
    private boolean m27394i0(C0091s c0091s) {
        View view = c0091s.f317i;
        if (view != null) {
            c0091s.f316h = view;
            return true;
        } else if (c0091s.f318j == null) {
            return false;
        } else {
            if (this.f281t == null) {
                this.f281t = new C0092t();
            }
            View view2 = (View) c0091s.m27350a(this.f281t);
            c0091s.f316h = view2;
            return view2 != null;
        }
    }

    /* renamed from: j0 */
    private boolean m27393j0(C0091s c0091s) {
        c0091s.m27347d(m27404b0());
        c0091s.f315g = new C0090r(c0091s.f320l);
        c0091s.f311c = 81;
        return true;
    }

    /* renamed from: k0 */
    private boolean m27391k0(C0091s c0091s) {
        Context context = this.f272k;
        int i = c0091s.f309a;
        if ((i == 0 || i == 108) && this.f279r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(C0871a.f4222g, typedValue, true);
            Resources.Theme theme2 = null;
            if (typedValue.resourceId != 0) {
                theme2 = context.getResources().newTheme();
                theme2.setTo(theme);
                theme2.applyStyle(typedValue.resourceId, true);
                theme2.resolveAttribute(C0871a.f4223h, typedValue, true);
            } else {
                theme.resolveAttribute(C0871a.f4223h, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (theme2 == null) {
                    theme2 = context.getResources().newTheme();
                    theme2.setTo(theme);
                }
                theme2.applyStyle(typedValue.resourceId, true);
            }
            if (theme2 != null) {
                C0905d c0905d = new C0905d(context, 0);
                c0905d.getTheme().setTo(theme2);
                context = c0905d;
            }
        }
        C0126g c0126g = new C0126g(context);
        c0126g.mo27116V(this);
        c0091s.m27348c(c0126g);
        return true;
    }

    /* renamed from: l0 */
    private void m27389l0(int i) {
        this.f265c0 = (1 << i) | this.f265c0;
        if (!this.f264b0) {
            C1158w.m22590f0(this.f273l.getDecorView(), this.f266d0);
            this.f264b0 = true;
        }
    }

    /* renamed from: m0 */
    private boolean m27387m0() {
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
    private boolean m27377r0(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            C0091s m27400e0 = m27400e0(i, true);
            if (m27400e0.f323o) {
                return false;
            }
            return m27442B0(m27400e0, keyEvent);
        }
        return false;
    }

    /* renamed from: u0 */
    private boolean m27371u0(int i, KeyEvent keyEvent) {
        boolean z;
        AbstractC0266p abstractC0266p;
        if (this.f282u != null) {
            return false;
        }
        boolean z2 = true;
        C0091s m27400e0 = m27400e0(i, true);
        if (i != 0 || (abstractC0266p = this.f279r) == null || !abstractC0266p.mo26610d() || ViewConfiguration.get(this.f272k).hasPermanentMenuKey()) {
            boolean z3 = m27400e0.f323o;
            if (z3 || m27400e0.f322n) {
                m27416P(m27400e0, true);
                z2 = z3;
            } else {
                if (m27400e0.f321m) {
                    if (m27400e0.f326r) {
                        m27400e0.f321m = false;
                        z = m27442B0(m27400e0, keyEvent);
                    } else {
                        z = true;
                    }
                    if (z) {
                        m27365y0(m27400e0, keyEvent);
                    }
                }
                z2 = false;
            }
        } else if (!this.f279r.mo26612b()) {
            if (!this.f257U && m27442B0(m27400e0, keyEvent)) {
                z2 = this.f279r.mo26607h();
            }
            z2 = false;
        } else {
            z2 = this.f279r.mo26608g();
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
    private void m27365y0(C0091s c0091s, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (c0091s.f323o || this.f257U) {
            return;
        }
        if (c0091s.f309a == 0) {
            if ((this.f272k.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback m27397g0 = m27397g0();
        if (m27397g0 != null && !m27397g0.onMenuOpened(c0091s.f309a, c0091s.f318j)) {
            m27416P(c0091s, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f272k.getSystemService("window");
        if (windowManager == null || !m27442B0(c0091s, keyEvent)) {
            return;
        }
        ViewGroup viewGroup = c0091s.f315g;
        if (viewGroup == null || c0091s.f325q) {
            if (viewGroup == null) {
                if (!m27393j0(c0091s) || c0091s.f315g == null) {
                    return;
                }
            } else if (c0091s.f325q && viewGroup.getChildCount() > 0) {
                c0091s.f315g.removeAllViews();
            }
            if (!m27394i0(c0091s) || !c0091s.m27349b()) {
                c0091s.f325q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = c0091s.f316h.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
            }
            c0091s.f315g.setBackgroundResource(c0091s.f310b);
            ViewParent parent = c0091s.f316h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(c0091s.f316h);
            }
            c0091s.f315g.addView(c0091s.f316h, layoutParams2);
            if (!c0091s.f316h.hasFocus()) {
                c0091s.f316h.requestFocus();
            }
        } else {
            View view = c0091s.f317i;
            if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                i = -1;
                c0091s.f322n = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, c0091s.f312d, c0091s.f313e, 1002, 8519680, -3);
                layoutParams3.gravity = c0091s.f311c;
                layoutParams3.windowAnimations = c0091s.f314f;
                windowManager.addView(c0091s.f315g, layoutParams3);
                c0091s.f323o = true;
            }
        }
        i = -2;
        c0091s.f322n = false;
        WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i, -2, c0091s.f312d, c0091s.f313e, 1002, 8519680, -3);
        layoutParams32.gravity = c0091s.f311c;
        layoutParams32.windowAnimations = c0091s.f314f;
        windowManager.addView(c0091s.f315g, layoutParams32);
        c0091s.f323o = true;
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: A */
    public void mo27445A(int i) {
        m27408X();
        ViewGroup viewGroup = (ViewGroup) this.f240B.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f272k).inflate(i, viewGroup);
        this.f274m.m23657a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: B */
    public void mo27443B(View view) {
        m27408X();
        ViewGroup viewGroup = (ViewGroup) this.f240B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f274m.m23657a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: C */
    public void mo27441C(View view, ViewGroup.LayoutParams layoutParams) {
        m27408X();
        ViewGroup viewGroup = (ViewGroup) this.f240B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f274m.m23657a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: D */
    public void mo27439D(Toolbar toolbar) {
        Window window;
        Window.Callback callback;
        if (!(this.f271j instanceof Activity)) {
            return;
        }
        AbstractC0061a mo27388m = mo27388m();
        if (mo27388m instanceof C0107l) {
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
        this.f277p = null;
        if (mo27388m != null) {
            mo27388m.mo27313o();
        }
        if (toolbar != null) {
            C0098i c0098i = new C0098i(toolbar, m27398f0(), this.f274m);
            this.f276o = c0098i;
            window = this.f273l;
            callback = c0098i.m27309z();
        } else {
            this.f276o = null;
            window = this.f273l;
            callback = this.f274m;
        }
        window.setCallback(callback);
        mo27384o();
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: E */
    public void mo27437E(int i) {
        this.f259W = i;
    }

    /* renamed from: E0 */
    final boolean m27436E0() {
        ViewGroup viewGroup;
        return this.f239A && (viewGroup = this.f240B) != null && C1158w.m22610S(viewGroup);
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: F */
    public final void mo27435F(CharSequence charSequence) {
        this.f278q = charSequence;
        AbstractC0266p abstractC0266p = this.f279r;
        if (abstractC0266p != null) {
            abstractC0266p.setWindowTitle(charSequence);
        } else if (m27363z0() != null) {
            m27363z0().mo27274v(charSequence);
        } else {
            TextView textView = this.f241C;
            if (textView == null) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    /* renamed from: G */
    public boolean m27433G() {
        return m27431H(true);
    }

    /* renamed from: G0 */
    public AbstractC0902b m27432G0(AbstractC0902b.AbstractC0903a abstractC0903a) {
        AbstractC0067c abstractC0067c;
        if (abstractC0903a != null) {
            AbstractC0902b abstractC0902b = this.f282u;
            if (abstractC0902b != null) {
                abstractC0902b.mo23698c();
            }
            C0079i c0079i = new C0079i(abstractC0903a);
            AbstractC0061a mo27388m = mo27388m();
            if (mo27388m != null) {
                AbstractC0902b mo27272x = mo27388m.mo27272x(c0079i);
                this.f282u = mo27272x;
                if (mo27272x != null && (abstractC0067c = this.f275n) != null) {
                    abstractC0067c.mo27341i(mo27272x);
                }
            }
            if (this.f282u == null) {
                this.f282u = m27430H0(c0079i);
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
    AbstractC0902b m27430H0(AbstractC0902b.AbstractC0903a abstractC0903a) {
        AbstractC0902b abstractC0902b;
        Context context;
        AbstractC0902b abstractC0902b2;
        AbstractC0067c abstractC0067c;
        m27409W();
        AbstractC0902b abstractC0902b3 = this.f282u;
        if (abstractC0902b3 != null) {
            abstractC0902b3.mo23698c();
        }
        if (!(abstractC0903a instanceof C0079i)) {
            abstractC0903a = new C0079i(abstractC0903a);
        }
        AbstractC0067c abstractC0067c2 = this.f275n;
        if (abstractC0067c2 != null && !this.f257U) {
            try {
                abstractC0902b = abstractC0067c2.mo27346E(abstractC0903a);
            } catch (AbstractMethodError unused) {
            }
            if (abstractC0902b == null) {
                this.f282u = abstractC0902b;
            } else {
                boolean z = true;
                if (this.f283v == null) {
                    if (this.f248L) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = this.f272k.getTheme();
                        theme.resolveAttribute(C0871a.f4222g, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme newTheme = this.f272k.getResources().newTheme();
                            newTheme.setTo(theme);
                            newTheme.applyStyle(typedValue.resourceId, true);
                            context = new C0905d(this.f272k, 0);
                            context.getTheme().setTo(newTheme);
                        } else {
                            context = this.f272k;
                        }
                        this.f283v = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, C0871a.f4225j);
                        this.f284w = popupWindow;
                        C0506h.m25475b(popupWindow, 2);
                        this.f284w.setContentView(this.f283v);
                        this.f284w.setWidth(-1);
                        context.getTheme().resolveAttribute(C0871a.f4217b, typedValue, true);
                        this.f283v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.f284w.setHeight(-2);
                        this.f285x = new RunnableC0075f();
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.f240B.findViewById(C0876f.f4338h);
                        if (viewStubCompat != null) {
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(m27404b0()));
                            this.f283v = (ActionBarContextView) viewStubCompat.m26860a();
                        }
                    }
                }
                if (this.f283v != null) {
                    m27409W();
                    this.f283v.m27104k();
                    Context context2 = this.f283v.getContext();
                    ActionBarContextView actionBarContextView = this.f283v;
                    if (this.f284w != null) {
                        z = false;
                    }
                    C0906e c0906e = new C0906e(context2, actionBarContextView, abstractC0903a, z);
                    if (abstractC0903a.mo23683b(c0906e, c0906e.mo23696e())) {
                        c0906e.mo23692k();
                        this.f283v.m27107h(c0906e);
                        this.f282u = c0906e;
                        if (m27436E0()) {
                            this.f283v.setAlpha(0.0f);
                            C1093a0 m22880a = C1158w.m22595d(this.f283v).m22880a(1.0f);
                            this.f286y = m22880a;
                            m22880a.m22875f(new C0077g());
                        } else {
                            this.f283v.setAlpha(1.0f);
                            this.f283v.setVisibility(0);
                            this.f283v.sendAccessibilityEvent(32);
                            if (this.f283v.getParent() instanceof View) {
                                C1158w.m22580k0((View) this.f283v.getParent());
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
            abstractC0902b2 = this.f282u;
            if (abstractC0902b2 != null && (abstractC0067c = this.f275n) != null) {
                abstractC0067c.mo27341i(abstractC0902b2);
            }
            return this.f282u;
        }
        abstractC0902b = null;
        if (abstractC0902b == null) {
        }
        abstractC0902b2 = this.f282u;
        if (abstractC0902b2 != null) {
            abstractC0067c.mo27341i(abstractC0902b2);
        }
        return this.f282u;
    }

    /* renamed from: L */
    void m27423L(int i, C0091s c0091s, Menu menu) {
        if (menu == null) {
            if (c0091s == null && i >= 0) {
                C0091s[] c0091sArr = this.f251O;
                if (i < c0091sArr.length) {
                    c0091s = c0091sArr[i];
                }
            }
            if (c0091s != null) {
                menu = c0091s.f318j;
            }
        }
        if ((c0091s == null || c0091s.f323o) && !this.f257U) {
            this.f274m.m23657a().onPanelClosed(i, menu);
        }
    }

    /* renamed from: M */
    void m27421M(C0126g c0126g) {
        if (this.f250N) {
            return;
        }
        this.f250N = true;
        this.f279r.mo26605j();
        Window.Callback m27397g0 = m27397g0();
        if (m27397g0 != null && !this.f257U) {
            m27397g0.onPanelClosed(108, c0126g);
        }
        this.f250N = false;
    }

    /* renamed from: M0 */
    final int m27420M0(C1110e0 c1110e0, Rect rect) {
        boolean z;
        boolean z2;
        int i = 0;
        int m22834h = c1110e0 != null ? c1110e0.m22834h() : rect != null ? rect.top : 0;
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
                if (c1110e0 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c1110e0.m22836f(), c1110e0.m22834h(), c1110e0.m22835g(), c1110e0.m22837e());
                }
                C0258m0.m26678a(this.f240B, rect2, rect3);
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                C1110e0 m22630I = C1158w.m22630I(this.f240B);
                int m22836f = m22630I == null ? 0 : m22630I.m22836f();
                int m22835g = m22630I == null ? 0 : m22630I.m22835g();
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
                        if (i5 != i6 || marginLayoutParams2.leftMargin != m22836f || marginLayoutParams2.rightMargin != m22835g) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = m22836f;
                            marginLayoutParams2.rightMargin = m22835g;
                            this.f242D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f272k);
                    this.f242D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = m22836f;
                    layoutParams.rightMargin = m22835g;
                    this.f240B.addView(this.f242D, -1, layoutParams);
                }
                View view3 = this.f242D;
                if (view3 == null) {
                    z3 = false;
                }
                if (z3 && view3.getVisibility() != 0) {
                    m27418N0(this.f242D);
                }
                if (!this.f247K && z3) {
                    m22834h = 0;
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
        return m22834h;
    }

    /* renamed from: O */
    void m27417O(int i) {
        m27416P(m27400e0(i, true), true);
    }

    /* renamed from: P */
    void m27416P(C0091s c0091s, boolean z) {
        ViewGroup viewGroup;
        AbstractC0266p abstractC0266p;
        if (z && c0091s.f309a == 0 && (abstractC0266p = this.f279r) != null && abstractC0266p.mo26612b()) {
            m27421M(c0091s.f318j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f272k.getSystemService("window");
        if (windowManager != null && c0091s.f323o && (viewGroup = c0091s.f315g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                m27423L(c0091s.f309a, c0091s, null);
            }
        }
        c0091s.f321m = false;
        c0091s.f322n = false;
        c0091s.f323o = false;
        c0091s.f316h = null;
        c0091s.f325q = true;
        if (this.f252P != c0091s) {
            return;
        }
        this.f252P = null;
    }

    /* renamed from: S */
    public View m27413S(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        C0095g c0095g;
        boolean z2 = false;
        if (this.f270h0 == null) {
            String string = this.f272k.obtainStyledAttributes(C0880j.f4404B0).getString(C0880j.f4424F0);
            if (string == null) {
                c0095g = new C0095g();
            } else {
                try {
                    this.f270h0 = (C0095g) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    c0095g = new C0095g();
                }
            }
            this.f270h0 = c0095g;
        }
        boolean z3 = f234e;
        if (z3) {
            if (!(attributeSet instanceof XmlPullParser)) {
                z2 = m27434F0((ViewParent) view);
            } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                z2 = true;
            }
            z = z2;
        } else {
            z = false;
        }
        return this.f270h0.m27328q(view, str, context, attributeSet, z, z3, true, C0256l0.m26682b());
    }

    /* renamed from: T */
    void m27412T() {
        C0126g c0126g;
        AbstractC0266p abstractC0266p = this.f279r;
        if (abstractC0266p != null) {
            abstractC0266p.mo26605j();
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
        m27409W();
        C0091s m27400e0 = m27400e0(0, false);
        if (m27400e0 == null || (c0126g = m27400e0.f318j) == null) {
            return;
        }
        c0126g.close();
    }

    /* renamed from: U */
    boolean m27411U(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f271j;
        boolean z = true;
        if (((obj instanceof C1120f.AbstractC1121a) || (obj instanceof DialogC0093f)) && (decorView = this.f273l.getDecorView()) != null && C1120f.m22805d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f274m.m23657a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z = false;
        }
        return z ? m27379q0(keyCode, keyEvent) : m27373t0(keyCode, keyEvent);
    }

    /* renamed from: V */
    void m27410V(int i) {
        C0091s m27400e0;
        C0091s m27400e02 = m27400e0(i, true);
        if (m27400e02.f318j != null) {
            Bundle bundle = new Bundle();
            m27400e02.f318j.m27214T(bundle);
            if (bundle.size() > 0) {
                m27400e02.f327s = bundle;
            }
            m27400e02.f318j.m27196h0();
            m27400e02.f318j.clear();
        }
        m27400e02.f326r = true;
        m27400e02.f325q = true;
        if ((i != 108 && i != 0) || this.f279r == null || (m27400e0 = m27400e0(0, false)) == null) {
            return;
        }
        m27400e0.f321m = false;
        m27442B0(m27400e0, null);
    }

    /* renamed from: W */
    void m27409W() {
        C1093a0 c1093a0 = this.f286y;
        if (c1093a0 != null) {
            c1093a0.m22879b();
        }
    }

    /* renamed from: Z */
    C0091s m27406Z(Menu menu) {
        C0091s[] c0091sArr = this.f251O;
        int length = c0091sArr != null ? c0091sArr.length : 0;
        for (int i = 0; i < length; i++) {
            C0091s c0091s = c0091sArr[i];
            if (c0091s != null && c0091s.f318j == menu) {
                return c0091s;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
    /* renamed from: a */
    public boolean mo10181a(C0126g c0126g, MenuItem menuItem) {
        C0091s m27406Z;
        Window.Callback m27397g0 = m27397g0();
        if (m27397g0 == null || this.f257U || (m27406Z = m27406Z(c0126g.mo27120F())) == null) {
            return false;
        }
        return m27397g0.onMenuItemSelected(m27406Z.f309a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
    /* renamed from: b */
    public void mo10180b(C0126g c0126g) {
        m27440C0(true);
    }

    /* renamed from: b0 */
    final Context m27404b0() {
        AbstractC0061a mo27388m = mo27388m();
        Context mo27281k = mo27388m != null ? mo27388m.mo27281k() : null;
        return mo27281k == null ? this.f272k : mo27281k;
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: d */
    public void mo27402d(View view, ViewGroup.LayoutParams layoutParams) {
        m27408X();
        ((ViewGroup) this.f240B.findViewById(16908290)).addView(view, layoutParams);
        this.f274m.m23657a().onContentChanged();
    }

    /* renamed from: e0 */
    protected C0091s m27400e0(int i, boolean z) {
        C0091s[] c0091sArr = this.f251O;
        if (c0091sArr == null || c0091sArr.length <= i) {
            C0091s[] c0091sArr2 = new C0091s[i + 1];
            if (c0091sArr != null) {
                System.arraycopy(c0091sArr, 0, c0091sArr2, 0, c0091sArr.length);
            }
            this.f251O = c0091sArr2;
            c0091sArr = c0091sArr2;
        }
        C0091s c0091s = c0091sArr[i];
        if (c0091s == null) {
            C0091s c0091s2 = new C0091s(i);
            c0091sArr[i] = c0091s2;
            return c0091s2;
        }
        return c0091s;
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: f */
    public Context mo27399f(Context context) {
        boolean z = true;
        this.f254R = true;
        int m27383o0 = m27383o0(context, m27425K());
        Configuration configuration = null;
        if (f237h && (context instanceof ContextThemeWrapper)) {
            try {
                C0089q.m27352a((ContextThemeWrapper) context, m27415Q(context, m27383o0, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof C0905d) {
            try {
                ((C0905d) context).m23703a(m27415Q(context, m27383o0, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f236g) {
            return super.mo27399f(context);
        }
        try {
            Configuration configuration2 = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
            Configuration configuration3 = context.getResources().getConfiguration();
            if (!configuration2.equals(configuration3)) {
                configuration = m27405a0(configuration2, configuration3);
            }
            Configuration m27415Q = m27415Q(context, m27383o0, configuration);
            C0905d c0905d = new C0905d(context, C0879i.f4396d);
            c0905d.m23703a(m27415Q);
            boolean z2 = false;
            try {
                if (context.getTheme() == null) {
                    z = false;
                }
                z2 = z;
            } catch (NullPointerException unused3) {
            }
            if (z2) {
                C0477f.C0481b.m25620a(c0905d.getTheme());
            }
            return super.mo27399f(c0905d);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Application failed to obtain resources from itself", e);
        }
    }

    /* renamed from: f0 */
    final CharSequence m27398f0() {
        Object obj = this.f271j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f278q;
    }

    /* renamed from: g0 */
    final Window.Callback m27397g0() {
        return this.f273l.getCallback();
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: i */
    public <T extends View> T mo27395i(int i) {
        m27408X();
        return (T) this.f273l.findViewById(i);
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: k */
    public int mo27392k() {
        return this.f258V;
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: l */
    public MenuInflater mo27390l() {
        if (this.f277p == null) {
            m27396h0();
            AbstractC0061a abstractC0061a = this.f276o;
            this.f277p = new C0909g(abstractC0061a != null ? abstractC0061a.mo27281k() : this.f272k);
        }
        return this.f277p;
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: m */
    public AbstractC0061a mo27388m() {
        m27396h0();
        return this.f276o;
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: n */
    public void mo27386n() {
        LayoutInflater from = LayoutInflater.from(this.f272k);
        if (from.getFactory() == null) {
            C1142g.m22698b(from, this);
        } else if (from.getFactory2() instanceof LayoutInflater$Factory2C0069e) {
        } else {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* renamed from: n0 */
    public boolean m27385n0() {
        return this.f287z;
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: o */
    public void mo27384o() {
        AbstractC0061a mo27388m = mo27388m();
        if (mo27388m == null || !mo27388m.mo27314m()) {
            m27389l0(0);
        }
    }

    /* renamed from: o0 */
    int m27383o0(Context context, int i) {
        AbstractC0083l m27401d0;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        m27401d0 = m27403c0(context);
                    }
                } else if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() == 0) {
                    return -1;
                } else {
                    m27401d0 = m27401d0(context);
                }
                return m27401d0.mo27357c();
            }
            return i;
        }
        return -1;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m27413S(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: p */
    public void mo27382p(Configuration configuration) {
        AbstractC0061a mo27388m;
        if (this.f245I && this.f239A && (mo27388m = mo27388m()) != null) {
            mo27388m.mo27279n(configuration);
        }
        C0240g.m26771b().m26766g(this.f272k);
        m27431H(false);
    }

    /* renamed from: p0 */
    boolean m27381p0() {
        AbstractC0902b abstractC0902b = this.f282u;
        if (abstractC0902b != null) {
            abstractC0902b.mo23698c();
            return true;
        }
        AbstractC0061a mo27388m = mo27388m();
        return mo27388m != null && mo27388m.mo27284h();
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: q */
    public void mo27380q(Bundle bundle) {
        this.f254R = true;
        m27431H(false);
        m27407Y();
        Object obj = this.f271j;
        if (obj instanceof Activity) {
            String str = null;
            try {
                str = C0448f.m25742c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                AbstractC0061a m27363z0 = m27363z0();
                if (m27363z0 == null) {
                    this.f267e0 = true;
                } else {
                    m27363z0.mo27277s(true);
                }
            }
            AbstractC0068d.m27452c(this);
        }
        this.f255S = true;
    }

    /* renamed from: q0 */
    boolean m27379q0(int i, KeyEvent keyEvent) {
        boolean z = true;
        if (i == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z = false;
            }
            this.f253Q = z;
        } else if (i == 82) {
            m27377r0(0, keyEvent);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo27378r() {
        AbstractC0061a abstractC0061a;
        if (this.f271j instanceof Activity) {
            AbstractC0068d.m27447x(this);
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
                abstractC0061a = this.f276o;
                if (abstractC0061a != null) {
                    abstractC0061a.mo27313o();
                }
                m27419N();
            }
        }
        f233d.remove(this.f271j.getClass().getName());
        abstractC0061a = this.f276o;
        if (abstractC0061a != null) {
        }
        m27419N();
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: s */
    public void mo27376s(Bundle bundle) {
        m27408X();
    }

    /* renamed from: s0 */
    boolean m27375s0(int i, KeyEvent keyEvent) {
        AbstractC0061a mo27388m = mo27388m();
        if (mo27388m == null || !mo27388m.mo27278p(i, keyEvent)) {
            C0091s c0091s = this.f252P;
            if (c0091s != null && m27444A0(c0091s, keyEvent.getKeyCode(), keyEvent, 1)) {
                C0091s c0091s2 = this.f252P;
                if (c0091s2 != null) {
                    c0091s2.f322n = true;
                }
                return true;
            }
            if (this.f252P == null) {
                C0091s m27400e0 = m27400e0(0, true);
                m27442B0(m27400e0, keyEvent);
                boolean m27444A0 = m27444A0(m27400e0, keyEvent.getKeyCode(), keyEvent, 1);
                m27400e0.f321m = false;
                if (m27444A0) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: t */
    public void mo27374t() {
        AbstractC0061a mo27388m = mo27388m();
        if (mo27388m != null) {
            mo27388m.mo27275u(true);
        }
    }

    /* renamed from: t0 */
    boolean m27373t0(int i, KeyEvent keyEvent) {
        if (i == 4) {
            boolean z = this.f253Q;
            this.f253Q = false;
            C0091s m27400e0 = m27400e0(0, false);
            if (m27400e0 != null && m27400e0.f323o) {
                if (!z) {
                    m27416P(m27400e0, true);
                }
                return true;
            } else if (m27381p0()) {
                return true;
            }
        } else if (i == 82) {
            m27371u0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: u */
    public void mo27372u(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: v */
    public void mo27370v() {
        this.f256T = true;
        m27433G();
    }

    /* renamed from: v0 */
    void m27369v0(int i) {
        AbstractC0061a mo27388m;
        if (i != 108 || (mo27388m = mo27388m()) == null) {
            return;
        }
        mo27388m.mo27283i(true);
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: w */
    public void mo27368w() {
        this.f256T = false;
        AbstractC0061a mo27388m = mo27388m();
        if (mo27388m != null) {
            mo27388m.mo27275u(false);
        }
    }

    /* renamed from: w0 */
    void m27367w0(int i) {
        if (i == 108) {
            AbstractC0061a mo27388m = mo27388m();
            if (mo27388m == null) {
                return;
            }
            mo27388m.mo27283i(false);
        } else if (i != 0) {
        } else {
            C0091s m27400e0 = m27400e0(i, true);
            if (!m27400e0.f323o) {
                return;
            }
            m27416P(m27400e0, false);
        }
    }

    /* renamed from: x0 */
    void m27366x0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.AbstractC0068d
    /* renamed from: z */
    public boolean mo27364z(int i) {
        int m27438D0 = m27438D0(i);
        if (!this.f249M || m27438D0 != 108) {
            if (this.f245I && m27438D0 == 1) {
                this.f245I = false;
            }
            if (m27438D0 == 1) {
                m27428I0();
                this.f249M = true;
                return true;
            } else if (m27438D0 == 2) {
                m27428I0();
                this.f243G = true;
                return true;
            } else if (m27438D0 == 5) {
                m27428I0();
                this.f244H = true;
                return true;
            } else if (m27438D0 == 10) {
                m27428I0();
                this.f247K = true;
                return true;
            } else if (m27438D0 == 108) {
                m27428I0();
                this.f245I = true;
                return true;
            } else if (m27438D0 != 109) {
                return this.f273l.requestFeature(m27438D0);
            } else {
                m27428I0();
                this.f246J = true;
                return true;
            }
        }
        return false;
    }

    /* renamed from: z0 */
    final AbstractC0061a m27363z0() {
        return this.f276o;
    }
}

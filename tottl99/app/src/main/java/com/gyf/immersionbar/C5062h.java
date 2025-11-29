package com.gyf.immersionbar;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.content.C0453b;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.p381uc.crashsdk.export.LogType;
import java.util.HashMap;
import java.util.Map;
import p006b.p028g.p029d.C0999a;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

@TargetApi(19)
/* renamed from: com.gyf.immersionbar.h */
/* loaded from: classes.dex */
public final class C5062h implements AbstractRunnableC5065i {

    /* renamed from: A */
    private int f19719A;

    /* renamed from: a */
    private Activity f19720a;

    /* renamed from: b */
    private Fragment f19721b;

    /* renamed from: c */
    private android.app.Fragment f19722c;

    /* renamed from: d */
    private Dialog f19723d;

    /* renamed from: e */
    private Window f19724e;

    /* renamed from: f */
    private ViewGroup f19725f;

    /* renamed from: g */
    private ViewGroup f19726g;

    /* renamed from: h */
    private C5062h f19727h;

    /* renamed from: i */
    private boolean f19728i;

    /* renamed from: j */
    private boolean f19729j;

    /* renamed from: k */
    private boolean f19730k;

    /* renamed from: l */
    private boolean f19731l;

    /* renamed from: m */
    private C5055c f19732m;

    /* renamed from: n */
    private C5053a f19733n;

    /* renamed from: o */
    private int f19734o;

    /* renamed from: p */
    private int f19735p;

    /* renamed from: q */
    private int f19736q;

    /* renamed from: r */
    private ViewTreeObserver$OnGlobalLayoutListenerC5061g f19737r;

    /* renamed from: s */
    private Map<String, C5055c> f19738s;

    /* renamed from: t */
    private int f19739t;

    /* renamed from: u */
    private boolean f19740u;

    /* renamed from: v */
    private boolean f19741v;

    /* renamed from: w */
    private boolean f19742w;

    /* renamed from: x */
    private int f19743x;

    /* renamed from: y */
    private int f19744y;

    /* renamed from: z */
    private int f19745z;

    /* renamed from: com.gyf.immersionbar.h$a */
    /* loaded from: classes.dex */
    public static class RunnableC5063a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ViewGroup.LayoutParams f19746a;

        /* renamed from: b */
        final /* synthetic */ View f19747b;

        /* renamed from: c */
        final /* synthetic */ int f19748c;

        /* renamed from: d */
        final /* synthetic */ Integer f19749d;

        RunnableC5063a(ViewGroup.LayoutParams layoutParams, View view, int i, Integer num) {
            this.f19746a = layoutParams;
            this.f19747b = view;
            this.f19748c = i;
            this.f19749d = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19746a.height = (this.f19747b.getHeight() + this.f19748c) - this.f19749d.intValue();
            View view = this.f19747b;
            view.setPadding(view.getPaddingLeft(), (this.f19747b.getPaddingTop() + this.f19748c) - this.f19749d.intValue(), this.f19747b.getPaddingRight(), this.f19747b.getPaddingBottom());
            this.f19747b.setLayoutParams(this.f19746a);
        }
    }

    /* renamed from: com.gyf.immersionbar.h$b */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5064b {

        /* renamed from: a */
        static final /* synthetic */ int[] f19750a;

        static {
            int[] iArr = new int[EnumC5054b.values().length];
            f19750a = iArr;
            try {
                iArr[EnumC5054b.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19750a[EnumC5054b.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19750a[EnumC5054b.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19750a[EnumC5054b.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C5062h(Activity activity) {
        this.f19728i = false;
        this.f19729j = false;
        this.f19730k = false;
        this.f19731l = false;
        this.f19734o = 0;
        this.f19735p = 0;
        this.f19736q = 0;
        this.f19737r = null;
        this.f19738s = new HashMap();
        this.f19739t = 0;
        this.f19740u = false;
        this.f19741v = false;
        this.f19742w = false;
        this.f19743x = 0;
        this.f19744y = 0;
        this.f19745z = 0;
        this.f19719A = 0;
        this.f19728i = true;
        this.f19720a = activity;
        m22658H(activity.getWindow());
    }

    public C5062h(DialogFragment dialogFragment) {
        this.f19728i = false;
        this.f19729j = false;
        this.f19730k = false;
        this.f19731l = false;
        this.f19734o = 0;
        this.f19735p = 0;
        this.f19736q = 0;
        this.f19737r = null;
        this.f19738s = new HashMap();
        this.f19739t = 0;
        this.f19740u = false;
        this.f19741v = false;
        this.f19742w = false;
        this.f19743x = 0;
        this.f19744y = 0;
        this.f19745z = 0;
        this.f19719A = 0;
        this.f19731l = true;
        this.f19730k = true;
        this.f19720a = dialogFragment.getActivity();
        this.f19722c = dialogFragment;
        this.f19723d = dialogFragment.getDialog();
        m22671e();
        m22658H(this.f19723d.getWindow());
    }

    public C5062h(android.app.Fragment fragment) {
        this.f19728i = false;
        this.f19729j = false;
        this.f19730k = false;
        this.f19731l = false;
        this.f19734o = 0;
        this.f19735p = 0;
        this.f19736q = 0;
        this.f19737r = null;
        this.f19738s = new HashMap();
        this.f19739t = 0;
        this.f19740u = false;
        this.f19741v = false;
        this.f19742w = false;
        this.f19743x = 0;
        this.f19744y = 0;
        this.f19745z = 0;
        this.f19719A = 0;
        this.f19729j = true;
        this.f19720a = fragment.getActivity();
        this.f19722c = fragment;
        m22671e();
        m22658H(this.f19720a.getWindow());
    }

    public C5062h(androidx.fragment.app.DialogFragment dialogFragment) {
        this.f19728i = false;
        this.f19729j = false;
        this.f19730k = false;
        this.f19731l = false;
        this.f19734o = 0;
        this.f19735p = 0;
        this.f19736q = 0;
        this.f19737r = null;
        this.f19738s = new HashMap();
        this.f19739t = 0;
        this.f19740u = false;
        this.f19741v = false;
        this.f19742w = false;
        this.f19743x = 0;
        this.f19744y = 0;
        this.f19745z = 0;
        this.f19719A = 0;
        this.f19731l = true;
        this.f19730k = true;
        this.f19720a = dialogFragment.getActivity();
        this.f19721b = dialogFragment;
        this.f19723d = dialogFragment.getDialog();
        m22671e();
        m22658H(this.f19723d.getWindow());
    }

    public C5062h(Fragment fragment) {
        this.f19728i = false;
        this.f19729j = false;
        this.f19730k = false;
        this.f19731l = false;
        this.f19734o = 0;
        this.f19735p = 0;
        this.f19736q = 0;
        this.f19737r = null;
        this.f19738s = new HashMap();
        this.f19739t = 0;
        this.f19740u = false;
        this.f19741v = false;
        this.f19742w = false;
        this.f19743x = 0;
        this.f19744y = 0;
        this.f19745z = 0;
        this.f19719A = 0;
        this.f19729j = true;
        this.f19720a = fragment.getActivity();
        this.f19721b = fragment;
        m22671e();
        m22658H(this.f19720a.getWindow());
    }

    /* renamed from: C */
    private int m22655C(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i2 = C5064b.f19750a[this.f19732m.f19675j.ordinal()];
            if (i2 == 1) {
                i |= 518;
            } else if (i2 == 2) {
                i |= 1028;
            } else if (i2 == 3) {
                i |= 514;
            } else if (i2 == 4) {
                i |= 0;
            }
        }
        return i | 4096;
    }

    /* renamed from: F */
    private int m22656F(int i) {
        Window window;
        int i2;
        int i3;
        Window window2;
        int i4;
        if (!this.f19740u) {
            this.f19732m.f19668c = this.f19724e.getNavigationBarColor();
        }
        int i5 = i | 1024;
        C5055c c5055c = this.f19732m;
        if (c5055c.f19673h && c5055c.f19659J) {
            i5 |= IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
        }
        this.f19724e.clearFlags(67108864);
        if (this.f19733n.mo18405k()) {
            this.f19724e.clearFlags(134217728);
        }
        this.f19724e.addFlags(Integer.MIN_VALUE);
        C5055c c5055c2 = this.f19732m;
        if (c5055c2.f19682q) {
            window = this.f19724e;
            i2 = c5055c2.f19666a;
            i3 = c5055c2.f19683r;
        } else {
            window = this.f19724e;
            i2 = c5055c2.f19666a;
            i3 = 0;
        }
        window.setStatusBarColor(C0999a.m5759a(i2, i3, c5055c2.f19669d));
        C5055c c5055c3 = this.f19732m;
        if (c5055c3.f19659J) {
            window2 = this.f19724e;
            i4 = C0999a.m5759a(c5055c3.f19667b, c5055c3.f19684s, c5055c3.f19671f);
        } else {
            window2 = this.f19724e;
            i4 = c5055c3.f19668c;
        }
        window2.setNavigationBarColor(i4);
        return i5;
    }

    /* renamed from: G */
    private void m22657G() {
        this.f19724e.addFlags(67108864);
        m22676g0();
        if (this.f19733n.mo18405k() || C5071m.m22755i()) {
            C5055c c5055c = this.f19732m;
            if (!c5055c.f19659J || !c5055c.f19660K) {
                this.f19724e.clearFlags(134217728);
            } else {
                this.f19724e.addFlags(134217728);
            }
            if (this.f19734o == 0) {
                this.f19734o = this.f19733n.mo18402d();
            }
            if (this.f19735p == 0) {
                this.f19735p = this.f19733n.mo18403f();
            }
            m22674f0();
        }
    }

    /* renamed from: H */
    private void m22658H(Window window) {
        this.f19724e = window;
        this.f19732m = new C5055c();
        ViewGroup viewGroup = (ViewGroup) this.f19724e.getDecorView();
        this.f19725f = viewGroup;
        this.f19726g = (ViewGroup) viewGroup.findViewById(16908290);
    }

    /* renamed from: K */
    public static boolean m22659K() {
        return C5071m.m22759m() || Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: L */
    public static boolean m22660L() {
        return C5071m.m22759m() || C5071m.m22757k() || Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: V */
    private void m22661V() {
        m22684o0();
        m22682m();
        if (this.f19729j || !C5071m.m22755i()) {
            return;
        }
        m22681l();
    }

    /* renamed from: X */
    private int m22662X(int i) {
        return (Build.VERSION.SDK_INT < 26 || !this.f19732m.f19677l) ? i : i | 16;
    }

    /* renamed from: Z */
    private void m22663Z(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.f19726g;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.f19743x = i;
        this.f19744y = i2;
        this.f19745z = i3;
        this.f19719A = i4;
    }

    /* renamed from: a0 */
    private void m22664a0() {
        if (C5071m.m22759m()) {
            C5080t.m22775c(this.f19724e, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.f19732m.f19676k);
            C5055c c5055c = this.f19732m;
            if (c5055c.f19659J) {
                C5080t.m22775c(this.f19724e, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", c5055c.f19677l);
            }
        }
        if (C5071m.m22757k()) {
            C5055c c5055c2 = this.f19732m;
            int i = c5055c2.f19654C;
            if (i != 0) {
                C5080t.m22777e(this.f19720a, i);
            } else {
                C5080t.m22778f(this.f19720a, c5055c2.f19676k);
            }
        }
    }

    /* renamed from: b */
    private void m22665b() {
        int i;
        int i2;
        C5055c c5055c = this.f19732m;
        boolean z = true;
        if (c5055c.f19678m && (i2 = c5055c.f19666a) != 0) {
            mo18450k0(i2 > -4539718, c5055c.f19680o);
        }
        C5055c c5055c2 = this.f19732m;
        if (!c5055c2.f19679n || (i = c5055c2.f19667b) == 0) {
            return;
        }
        if (i <= -4539718) {
            z = false;
        }
        mo18440R(z, c5055c2.f19681p);
    }

    /* renamed from: b0 */
    private int m22666b0(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.f19732m.f19676k) ? i : i | 8192;
    }

    /* renamed from: c */
    private void m22667c() {
        if (this.f19720a != null) {
            ViewTreeObserver$OnGlobalLayoutListenerC5061g viewTreeObserver$OnGlobalLayoutListenerC5061g = this.f19737r;
            if (viewTreeObserver$OnGlobalLayoutListenerC5061g != null) {
                viewTreeObserver$OnGlobalLayoutListenerC5061g.mo18425a();
                this.f19737r = null;
            }
            C5058f.m22647b().mo18423d(this);
            C5067k.m22732a().mo18472c(this.f19732m.f19664O);
        }
    }

    /* renamed from: c0 */
    public static void m22668c0(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = C5075q.f19760b;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, 0);
                    }
                    layoutParams.height = i;
                    view.setLayoutParams(layoutParams);
                }
            }
        }
    }

    /* renamed from: d */
    public static boolean m22669d(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (((childAt instanceof DrawerLayout) && m22669d(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d0 */
    public static void m22670d0(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = C5075q.f19760b;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    }
                    int i3 = layoutParams.height;
                    if (i3 == -2 || i3 == -1) {
                        view.post(new RunnableC5063a(layoutParams, view, i, num));
                    } else {
                        layoutParams.height = i3 + (i - num.intValue());
                        view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                        view.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private void m22671e() {
        if (this.f19727h == null) {
            this.f19727h = m22686q0(this.f19720a);
        }
        C5062h c5062h = this.f19727h;
        if (c5062h == null || c5062h.f19740u) {
            return;
        }
        c5062h.mo18432E();
    }

    /* renamed from: e0 */
    public static void m22672e0(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = C5075q.f19760b;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (marginLayoutParams.topMargin + i) - num.intValue(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    /* renamed from: f */
    private void m22673f() {
        ViewTreeObserver$OnGlobalLayoutListenerC5061g viewTreeObserver$OnGlobalLayoutListenerC5061g;
        if (Build.VERSION.SDK_INT >= 19) {
            if (this.f19729j) {
                C5062h c5062h = this.f19727h;
                if (c5062h == null) {
                    return;
                }
                if (c5062h.f19732m.f19657H) {
                    if (c5062h.f19737r == null) {
                        c5062h.f19737r = new ViewTreeObserver$OnGlobalLayoutListenerC5061g(c5062h);
                    }
                    C5062h c5062h2 = this.f19727h;
                    c5062h2.f19737r.mo18427c(c5062h2.f19732m.f19658I);
                    return;
                }
                viewTreeObserver$OnGlobalLayoutListenerC5061g = c5062h.f19737r;
                if (viewTreeObserver$OnGlobalLayoutListenerC5061g == null) {
                    return;
                }
            } else if (this.f19732m.f19657H) {
                if (this.f19737r == null) {
                    this.f19737r = new ViewTreeObserver$OnGlobalLayoutListenerC5061g(this);
                }
                this.f19737r.mo18427c(this.f19732m.f19658I);
                return;
            } else {
                viewTreeObserver$OnGlobalLayoutListenerC5061g = this.f19737r;
                if (viewTreeObserver$OnGlobalLayoutListenerC5061g == null) {
                    return;
                }
            }
            viewTreeObserver$OnGlobalLayoutListenerC5061g.mo18426b();
        }
    }

    /* renamed from: f0 */
    private void m22674f0() {
        FrameLayout.LayoutParams layoutParams;
        int i;
        ViewGroup viewGroup = this.f19725f;
        int i2 = C5057e.f19703b;
        View findViewById = viewGroup.findViewById(i2);
        if (findViewById == null) {
            findViewById = new View(this.f19720a);
            findViewById.setId(i2);
            this.f19725f.addView(findViewById);
        }
        if (this.f19733n.mo18406l()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f19733n.mo18402d());
            i = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f19733n.mo18403f(), -1);
            i = 8388613;
        }
        layoutParams.gravity = i;
        findViewById.setLayoutParams(layoutParams);
        C5055c c5055c = this.f19732m;
        findViewById.setBackgroundColor(C0999a.m5759a(c5055c.f19667b, c5055c.f19684s, c5055c.f19671f));
        C5055c c5055c2 = this.f19732m;
        findViewById.setVisibility((!c5055c2.f19659J || !c5055c2.f19660K || c5055c2.f19674i) ? 8 : 0);
    }

    /* renamed from: g */
    private void m22675g() {
        int m22690y = this.f19732m.f19653B ? m22690y(this.f19720a) : 0;
        int i = this.f19739t;
        if (i == 1) {
            m22670d0(this.f19720a, m22690y, this.f19732m.f19691z);
        } else if (i == 2) {
            m22672e0(this.f19720a, m22690y, this.f19732m.f19691z);
        } else if (i != 3) {
        } else {
            m22668c0(this.f19720a, m22690y, this.f19732m.f19652A);
        }
    }

    /* renamed from: g0 */
    private void m22676g0() {
        ViewGroup viewGroup = this.f19725f;
        int i = C5057e.f19702a;
        View findViewById = viewGroup.findViewById(i);
        if (findViewById == null) {
            findViewById = new View(this.f19720a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f19733n.mo18404i());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(i);
            this.f19725f.addView(findViewById);
        }
        C5055c c5055c = this.f19732m;
        findViewById.setBackgroundColor(c5055c.f19682q ? C0999a.m5759a(c5055c.f19666a, c5055c.f19683r, c5055c.f19669d) : C0999a.m5759a(c5055c.f19666a, 0, c5055c.f19669d));
    }

    /* renamed from: h */
    private void m22677h() {
        if (Build.VERSION.SDK_INT < 28 || this.f19740u) {
            return;
        }
        WindowManager.LayoutParams attributes = this.f19724e.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        this.f19724e.setAttributes(attributes);
    }

    /* renamed from: i */
    private void m22678i() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            if (i < 21 || C5071m.m22755i()) {
                m22680k();
            } else {
                m22679j();
            }
            m22675g();
        }
    }

    /* renamed from: j */
    private void m22679j() {
        m22684o0();
        if (m22669d(this.f19725f.findViewById(16908290))) {
            m22663Z(0, 0, 0, 0);
            return;
        }
        int mo18404i = (!this.f19732m.f19690y || this.f19739t != 4) ? 0 : this.f19733n.mo18404i();
        if (this.f19732m.f19656G) {
            mo18404i = this.f19733n.mo18404i() + this.f19736q;
        }
        m22663Z(0, mo18404i, 0, 0);
    }

    /* renamed from: k */
    private void m22680k() {
        if (this.f19732m.f19656G) {
            this.f19741v = true;
            this.f19726g.post(this);
            return;
        }
        this.f19741v = false;
        m22661V();
    }

    /* renamed from: l */
    private void m22681l() {
        View findViewById = this.f19725f.findViewById(C5057e.f19703b);
        C5055c c5055c = this.f19732m;
        if (!c5055c.f19659J || !c5055c.f19660K) {
            C5058f.m22647b().mo18423d(this);
            findViewById.setVisibility(8);
        } else if (findViewById == null) {
        } else {
            C5058f.m22647b().mo18421a(this);
            C5058f.m22647b().mo18422c(this.f19720a.getApplication());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m22682m() {
        int i;
        int i2;
        if (m22669d(this.f19725f.findViewById(16908290))) {
            m22663Z(0, 0, 0, 0);
            return;
        }
        int mo18404i = (!this.f19732m.f19690y || this.f19739t != 4) ? 0 : this.f19733n.mo18404i();
        if (this.f19732m.f19656G) {
            mo18404i = this.f19733n.mo18404i() + this.f19736q;
        }
        if (this.f19733n.mo18405k()) {
            C5055c c5055c = this.f19732m;
            if (c5055c.f19659J && c5055c.f19660K) {
                if (c5055c.f19673h) {
                    i = 0;
                } else if (this.f19733n.mo18406l()) {
                    i2 = this.f19733n.mo18402d();
                    i = 0;
                    if (!this.f19732m.f19674i) {
                        if (!this.f19733n.mo18406l()) {
                            i = 0;
                        }
                        i2 = 0;
                    } else if (!this.f19733n.mo18406l()) {
                        i = this.f19733n.mo18403f();
                    }
                    m22663Z(0, mo18404i, i, i2);
                } else {
                    i = this.f19733n.mo18403f();
                }
                i2 = 0;
                if (!this.f19732m.f19674i) {
                }
                m22663Z(0, mo18404i, i, i2);
            }
        }
        i = 0;
        i2 = 0;
        m22663Z(0, mo18404i, i, i2);
    }

    /* renamed from: n0 */
    private void m22683n0() {
        int intValue;
        int intValue2;
        float f;
        if (this.f19732m.f19685t.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.f19732m.f19685t.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.f19732m.f19666a);
                Integer valueOf2 = Integer.valueOf(this.f19732m.f19683r);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    Integer key2 = entry2.getKey();
                    valueOf2 = entry2.getValue();
                    valueOf = key2;
                }
                if (key != null) {
                    if (Math.abs(this.f19732m.f19686u - 0.0f) == 0.0f) {
                        intValue = valueOf.intValue();
                        intValue2 = valueOf2.intValue();
                        f = this.f19732m.f19669d;
                    } else {
                        intValue = valueOf.intValue();
                        intValue2 = valueOf2.intValue();
                        f = this.f19732m.f19686u;
                    }
                    key.setBackgroundColor(C0999a.m5759a(intValue, intValue2, f));
                }
            }
        }
    }

    /* renamed from: o0 */
    private void m22684o0() {
        C5053a c5053a = new C5053a(this.f19720a);
        this.f19733n = c5053a;
        if (!this.f19740u || this.f19741v) {
            this.f19736q = c5053a.mo18401a();
        }
    }

    /* renamed from: p0 */
    private void m22685p0() {
        m22665b();
        if (Build.VERSION.SDK_INT >= 19) {
            m22684o0();
            C5062h c5062h = this.f19727h;
            if (c5062h == null) {
                return;
            }
            if (this.f19729j) {
                c5062h.f19732m = this.f19732m;
            }
            if (!this.f19731l || !c5062h.f19742w) {
                return;
            }
            c5062h.f19732m.f19657H = false;
        }
    }

    /* renamed from: q0 */
    public static C5062h m22686q0(Activity activity) {
        return m22689x().mo18481b(activity);
    }

    /* renamed from: r0 */
    public static C5062h m22687r0(androidx.fragment.app.DialogFragment dialogFragment) {
        return m22689x().mo18482c(dialogFragment, false);
    }

    /* renamed from: s0 */
    public static C5062h m22688s0(Fragment fragment) {
        return m22689x().mo18482c(fragment, false);
    }

    /* renamed from: x */
    private static C5077s m22689x() {
        return C5077s.m22767f();
    }

    @TargetApi(14)
    /* renamed from: y */
    public static int m22690y(Activity activity) {
        return new C5053a(activity).mo18404i();
    }

    @TargetApi(14)
    /* renamed from: z */
    public static int m22691z(Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return m22690y(fragment.getActivity());
    }

    /* renamed from: A */
    public Fragment mo18429A() {
        return this.f19721b;
    }

    /* renamed from: B */
    public Window mo18430B() {
        return this.f19724e;
    }

    /* renamed from: D */
    public C5062h mo18431D(EnumC5054b enumC5054b) {
        this.f19732m.f19675j = enumC5054b;
        if (Build.VERSION.SDK_INT == 19 || C5071m.m22755i()) {
            C5055c c5055c = this.f19732m;
            EnumC5054b enumC5054b2 = c5055c.f19675j;
            c5055c.f19674i = enumC5054b2 == EnumC5054b.FLAG_HIDE_NAVIGATION_BAR || enumC5054b2 == EnumC5054b.FLAG_HIDE_BAR;
        }
        return this;
    }

    /* renamed from: E */
    public void mo18432E() {
        if (Build.VERSION.SDK_INT < 19 || !this.f19732m.f19662M) {
            return;
        }
        m22685p0();
        mo18444W();
        m22678i();
        m22673f();
        m22683n0();
        this.f19740u = true;
    }

    /* renamed from: I */
    public boolean mo18433I() {
        return this.f19740u;
    }

    /* renamed from: J */
    public boolean mo18434J() {
        return this.f19730k;
    }

    /* renamed from: M */
    public C5062h mo18435M(boolean z) {
        return mo18436N(z, this.f19732m.f19658I);
    }

    /* renamed from: N */
    public C5062h mo18436N(boolean z, int i) {
        C5055c c5055c = this.f19732m;
        c5055c.f19657H = z;
        c5055c.f19658I = i;
        this.f19742w = z;
        return this;
    }

    /* renamed from: O */
    public C5062h mo18437O(int i) {
        return mo18438P(C0453b.m2466b(this.f19720a, i));
    }

    /* renamed from: P */
    public C5062h mo18438P(int i) {
        this.f19732m.f19667b = i;
        return this;
    }

    /* renamed from: Q */
    public C5062h mo18439Q(boolean z) {
        return mo18440R(z, 0.2f);
    }

    /* renamed from: R */
    public C5062h mo18440R(boolean z, float f) {
        C5055c c5055c;
        this.f19732m.f19677l = z;
        if (!z || m22659K()) {
            c5055c = this.f19732m;
            f = c5055c.f19672g;
        } else {
            c5055c = this.f19732m;
        }
        c5055c.f19671f = f;
        return this;
    }

    /* renamed from: S */
    public void mo18441S(Configuration configuration) {
        if ((C5071m.m22755i() || Build.VERSION.SDK_INT == 19) && this.f19740u && !this.f19729j && this.f19732m.f19660K) {
            mo18432E();
        } else {
            m22678i();
        }
    }

    /* renamed from: T */
    public void mo18442T() {
        C5062h c5062h;
        m22667c();
        if (this.f19731l && (c5062h = this.f19727h) != null) {
            C5055c c5055c = c5062h.f19732m;
            c5055c.f19657H = c5062h.f19742w;
            if (c5055c.f19675j != EnumC5054b.FLAG_SHOW_BAR) {
                c5062h.mo18444W();
            }
        }
        this.f19740u = false;
    }

    /* renamed from: U */
    public void mo18443U() {
        if (this.f19729j || !this.f19740u || this.f19732m == null) {
            return;
        }
        if (C5071m.m22755i() && this.f19732m.f19661L) {
            mo18432E();
        } else if (this.f19732m.f19675j == EnumC5054b.FLAG_SHOW_BAR) {
        } else {
            mo18444W();
        }
    }

    /* renamed from: W */
    public void mo18444W() {
        int i = Build.VERSION.SDK_INT;
        int i2 = LogType.UNEXP;
        if (i < 21 || C5071m.m22755i()) {
            m22657G();
        } else {
            m22677h();
            i2 = m22662X(m22666b0(m22656F(LogType.UNEXP)));
        }
        this.f19725f.setSystemUiVisibility(m22655C(i2));
        m22664a0();
        if (this.f19732m.f19664O != null) {
            C5067k.m22732a().mo18471b(this.f19720a.getApplication());
        }
    }

    /* renamed from: Y */
    public C5062h mo18445Y(AbstractC5072n abstractC5072n) {
        if (abstractC5072n != null) {
            C5055c c5055c = this.f19732m;
            if (c5055c.f19665P == null) {
                c5055c.f19665P = abstractC5072n;
            }
        } else {
            C5055c c5055c2 = this.f19732m;
            if (c5055c2.f19665P != null) {
                c5055c2.f19665P = null;
            }
        }
        return this;
    }

    @Override // com.gyf.immersionbar.AbstractC5074p
    /* renamed from: a */
    public void mo18446a(boolean z) {
        View findViewById = this.f19725f.findViewById(C5057e.f19703b);
        if (findViewById != null) {
            this.f19733n = new C5053a(this.f19720a);
            int paddingBottom = this.f19726g.getPaddingBottom();
            int paddingRight = this.f19726g.getPaddingRight();
            if (!z) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                if (!m22669d(this.f19725f.findViewById(16908290))) {
                    if (this.f19734o == 0) {
                        this.f19734o = this.f19733n.mo18402d();
                    }
                    if (this.f19735p == 0) {
                        this.f19735p = this.f19733n.mo18403f();
                    }
                    if (!this.f19732m.f19674i) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.f19733n.mo18406l()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.f19734o;
                            layoutParams.height = paddingBottom;
                            if (this.f19732m.f19673h) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            int i = this.f19735p;
                            layoutParams.width = i;
                            if (this.f19732m.f19673h) {
                                i = 0;
                            }
                            paddingRight = i;
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    m22663Z(0, this.f19726g.getPaddingTop(), paddingRight, paddingBottom);
                }
            }
            paddingBottom = 0;
            paddingRight = 0;
            m22663Z(0, this.f19726g.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    /* renamed from: h0 */
    public C5062h mo18447h0(int i) {
        return mo18448i0(C0453b.m2466b(this.f19720a, i));
    }

    /* renamed from: i0 */
    public C5062h mo18448i0(int i) {
        this.f19732m.f19666a = i;
        return this;
    }

    /* renamed from: j0 */
    public C5062h mo18449j0(boolean z) {
        return mo18450k0(z, 0.2f);
    }

    /* renamed from: k0 */
    public C5062h mo18450k0(boolean z, float f) {
        C5055c c5055c;
        this.f19732m.f19676k = z;
        if (!z || m22660L()) {
            c5055c = this.f19732m;
            c5055c.f19654C = c5055c.f19655D;
            f = c5055c.f19670e;
        } else {
            c5055c = this.f19732m;
        }
        c5055c.f19669d = f;
        return this;
    }

    /* renamed from: l0 */
    public C5062h mo18451l0(View view) {
        return view == null ? this : mo18452m0(view, true);
    }

    /* renamed from: m0 */
    public C5062h mo18452m0(View view, boolean z) {
        if (view == null) {
            return this;
        }
        if (this.f19739t == 0) {
            this.f19739t = 1;
        }
        C5055c c5055c = this.f19732m;
        c5055c.f19691z = view;
        c5055c.f19682q = z;
        return this;
    }

    /* renamed from: n */
    public C5062h mo18453n(boolean z) {
        this.f19732m.f19673h = z;
        return this;
    }

    /* renamed from: o */
    public int mo18454o() {
        return this.f19736q;
    }

    /* renamed from: p */
    public Activity mo18455p() {
        return this.f19720a;
    }

    /* renamed from: q */
    public C5053a mo18456q() {
        if (this.f19733n == null) {
            this.f19733n = new C5053a(this.f19720a);
        }
        return this.f19733n;
    }

    /* renamed from: r */
    public C5055c mo18457r() {
        return this.f19732m;
    }

    @Override // java.lang.Runnable
    public void run() {
        m22661V();
    }

    /* renamed from: s */
    public android.app.Fragment mo18459s() {
        return this.f19722c;
    }

    /* renamed from: t */
    public int mo18460t() {
        return this.f19719A;
    }

    /* renamed from: u */
    public int mo18461u() {
        return this.f19743x;
    }

    /* renamed from: v */
    public int mo18462v() {
        return this.f19745z;
    }

    /* renamed from: w */
    public int mo18463w() {
        return this.f19744y;
    }
}

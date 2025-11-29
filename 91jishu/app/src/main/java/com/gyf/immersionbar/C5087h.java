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
import androidx.core.content.C0464b;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.p380uc.crashsdk.export.LogType;
import java.util.HashMap;
import java.util.Map;
import p006b.p028g.p029d.C1017a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@TargetApi(19)
/* renamed from: com.gyf.immersionbar.h */
/* loaded from: classes.dex */
public final class C5087h implements AbstractRunnableC5090i {

    /* renamed from: A */
    private int f19732A;

    /* renamed from: a */
    private Activity f19733a;

    /* renamed from: b */
    private Fragment f19734b;

    /* renamed from: c */
    private android.app.Fragment f19735c;

    /* renamed from: d */
    private Dialog f19736d;

    /* renamed from: e */
    private Window f19737e;

    /* renamed from: f */
    private ViewGroup f19738f;

    /* renamed from: g */
    private ViewGroup f19739g;

    /* renamed from: h */
    private C5087h f19740h;

    /* renamed from: i */
    private boolean f19741i;

    /* renamed from: j */
    private boolean f19742j;

    /* renamed from: k */
    private boolean f19743k;

    /* renamed from: l */
    private boolean f19744l;

    /* renamed from: m */
    private C5080c f19745m;

    /* renamed from: n */
    private C5078a f19746n;

    /* renamed from: o */
    private int f19747o;

    /* renamed from: p */
    private int f19748p;

    /* renamed from: q */
    private int f19749q;

    /* renamed from: r */
    private ViewTreeObserver$OnGlobalLayoutListenerC5086g f19750r;

    /* renamed from: s */
    private Map<String, C5080c> f19751s;

    /* renamed from: t */
    private int f19752t;

    /* renamed from: u */
    private boolean f19753u;

    /* renamed from: v */
    private boolean f19754v;

    /* renamed from: w */
    private boolean f19755w;

    /* renamed from: x */
    private int f19756x;

    /* renamed from: y */
    private int f19757y;

    /* renamed from: z */
    private int f19758z;

    /* renamed from: com.gyf.immersionbar.h$a */
    /* loaded from: classes.dex */
    public static class RunnableC5088a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ViewGroup.LayoutParams f19759a;

        /* renamed from: b */
        final /* synthetic */ View f19760b;

        /* renamed from: c */
        final /* synthetic */ int f19761c;

        /* renamed from: d */
        final /* synthetic */ Integer f19762d;

        RunnableC5088a(ViewGroup.LayoutParams layoutParams, View view, int i, Integer num) {
            this.f19759a = layoutParams;
            this.f19760b = view;
            this.f19761c = i;
            this.f19762d = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19759a.height = (this.f19760b.getHeight() + this.f19761c) - this.f19762d.intValue();
            View view = this.f19760b;
            view.setPadding(view.getPaddingLeft(), (this.f19760b.getPaddingTop() + this.f19761c) - this.f19762d.intValue(), this.f19760b.getPaddingRight(), this.f19760b.getPaddingBottom());
            this.f19760b.setLayoutParams(this.f19759a);
        }
    }

    /* renamed from: com.gyf.immersionbar.h$b */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5089b {

        /* renamed from: a */
        static final /* synthetic */ int[] f19763a;

        static {
            int[] iArr = new int[EnumC5079b.values().length];
            f19763a = iArr;
            try {
                iArr[EnumC5079b.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19763a[EnumC5079b.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19763a[EnumC5079b.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19763a[EnumC5079b.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C5087h(Activity activity) {
        this.f19741i = false;
        this.f19742j = false;
        this.f19743k = false;
        this.f19744l = false;
        this.f19747o = 0;
        this.f19748p = 0;
        this.f19749q = 0;
        this.f19750r = null;
        this.f19751s = new HashMap();
        this.f19752t = 0;
        this.f19753u = false;
        this.f19754v = false;
        this.f19755w = false;
        this.f19756x = 0;
        this.f19757y = 0;
        this.f19758z = 0;
        this.f19732A = 0;
        this.f19741i = true;
        this.f19733a = activity;
        m8442H(activity.getWindow());
    }

    public C5087h(DialogFragment dialogFragment) {
        this.f19741i = false;
        this.f19742j = false;
        this.f19743k = false;
        this.f19744l = false;
        this.f19747o = 0;
        this.f19748p = 0;
        this.f19749q = 0;
        this.f19750r = null;
        this.f19751s = new HashMap();
        this.f19752t = 0;
        this.f19753u = false;
        this.f19754v = false;
        this.f19755w = false;
        this.f19756x = 0;
        this.f19757y = 0;
        this.f19758z = 0;
        this.f19732A = 0;
        this.f19744l = true;
        this.f19743k = true;
        this.f19733a = dialogFragment.getActivity();
        this.f19735c = dialogFragment;
        this.f19736d = dialogFragment.getDialog();
        m8416e();
        m8442H(this.f19736d.getWindow());
    }

    public C5087h(android.app.Fragment fragment) {
        this.f19741i = false;
        this.f19742j = false;
        this.f19743k = false;
        this.f19744l = false;
        this.f19747o = 0;
        this.f19748p = 0;
        this.f19749q = 0;
        this.f19750r = null;
        this.f19751s = new HashMap();
        this.f19752t = 0;
        this.f19753u = false;
        this.f19754v = false;
        this.f19755w = false;
        this.f19756x = 0;
        this.f19757y = 0;
        this.f19758z = 0;
        this.f19732A = 0;
        this.f19742j = true;
        this.f19733a = fragment.getActivity();
        this.f19735c = fragment;
        m8416e();
        m8442H(this.f19733a.getWindow());
    }

    public C5087h(androidx.fragment.app.DialogFragment dialogFragment) {
        this.f19741i = false;
        this.f19742j = false;
        this.f19743k = false;
        this.f19744l = false;
        this.f19747o = 0;
        this.f19748p = 0;
        this.f19749q = 0;
        this.f19750r = null;
        this.f19751s = new HashMap();
        this.f19752t = 0;
        this.f19753u = false;
        this.f19754v = false;
        this.f19755w = false;
        this.f19756x = 0;
        this.f19757y = 0;
        this.f19758z = 0;
        this.f19732A = 0;
        this.f19744l = true;
        this.f19743k = true;
        this.f19733a = dialogFragment.getActivity();
        this.f19734b = dialogFragment;
        this.f19736d = dialogFragment.getDialog();
        m8416e();
        m8442H(this.f19736d.getWindow());
    }

    public C5087h(Fragment fragment) {
        this.f19741i = false;
        this.f19742j = false;
        this.f19743k = false;
        this.f19744l = false;
        this.f19747o = 0;
        this.f19748p = 0;
        this.f19749q = 0;
        this.f19750r = null;
        this.f19751s = new HashMap();
        this.f19752t = 0;
        this.f19753u = false;
        this.f19754v = false;
        this.f19755w = false;
        this.f19756x = 0;
        this.f19757y = 0;
        this.f19758z = 0;
        this.f19732A = 0;
        this.f19742j = true;
        this.f19733a = fragment.getActivity();
        this.f19734b = fragment;
        m8416e();
        m8442H(this.f19733a.getWindow());
    }

    /* renamed from: C */
    private int m8447C(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i2 = C5089b.f19763a[this.f19745m.f19688j.ordinal()];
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
    private int m8444F(int i) {
        Window window;
        int i2;
        int i3;
        Window window2;
        int i4;
        if (!this.f19753u) {
            this.f19745m.f19681c = this.f19737e.getNavigationBarColor();
        }
        int i5 = i | 1024;
        C5080c c5080c = this.f19745m;
        if (c5080c.f19686h && c5080c.f19672J) {
            i5 |= IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
        }
        this.f19737e.clearFlags(67108864);
        if (this.f19746n.m8472k()) {
            this.f19737e.clearFlags(134217728);
        }
        this.f19737e.addFlags(Integer.MIN_VALUE);
        C5080c c5080c2 = this.f19745m;
        if (c5080c2.f19695q) {
            window = this.f19737e;
            i2 = c5080c2.f19679a;
            i3 = c5080c2.f19696r;
        } else {
            window = this.f19737e;
            i2 = c5080c2.f19679a;
            i3 = 0;
        }
        window.setStatusBarColor(C1017a.m22026a(i2, i3, c5080c2.f19682d));
        C5080c c5080c3 = this.f19745m;
        if (c5080c3.f19672J) {
            window2 = this.f19737e;
            i4 = C1017a.m22026a(c5080c3.f19680b, c5080c3.f19697s, c5080c3.f19684f);
        } else {
            window2 = this.f19737e;
            i4 = c5080c3.f19681c;
        }
        window2.setNavigationBarColor(i4);
        return i5;
    }

    /* renamed from: G */
    private void m8443G() {
        this.f19737e.addFlags(67108864);
        m8411g0();
        if (this.f19746n.m8472k() || C5096m.m8350i()) {
            C5080c c5080c = this.f19745m;
            if (!c5080c.f19672J || !c5080c.f19673K) {
                this.f19737e.clearFlags(134217728);
            } else {
                this.f19737e.addFlags(134217728);
            }
            if (this.f19747o == 0) {
                this.f19747o = this.f19746n.m8479d();
            }
            if (this.f19748p == 0) {
                this.f19748p = this.f19746n.m8477f();
            }
            m8413f0();
        }
    }

    /* renamed from: H */
    private void m8442H(Window window) {
        this.f19737e = window;
        this.f19745m = new C5080c();
        ViewGroup viewGroup = (ViewGroup) this.f19737e.getDecorView();
        this.f19738f = viewGroup;
        this.f19739g = (ViewGroup) viewGroup.findViewById(16908290);
    }

    /* renamed from: K */
    public static boolean m8439K() {
        return C5096m.m8346m() || Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: L */
    public static boolean m8438L() {
        return C5096m.m8346m() || C5096m.m8348k() || Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: V */
    private void m8428V() {
        m8395o0();
        m8400m();
        if (this.f19742j || !C5096m.m8350i()) {
            return;
        }
        m8402l();
    }

    /* renamed from: X */
    private int m8426X(int i) {
        return (Build.VERSION.SDK_INT < 26 || !this.f19745m.f19690l) ? i : i | 16;
    }

    /* renamed from: Z */
    private void m8424Z(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.f19739g;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.f19756x = i;
        this.f19757y = i2;
        this.f19758z = i3;
        this.f19732A = i4;
    }

    /* renamed from: a0 */
    private void m8423a0() {
        if (C5096m.m8346m()) {
            C5105t.m8331c(this.f19737e, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.f19745m.f19689k);
            C5080c c5080c = this.f19745m;
            if (c5080c.f19672J) {
                C5105t.m8331c(this.f19737e, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", c5080c.f19690l);
            }
        }
        if (C5096m.m8348k()) {
            C5080c c5080c2 = this.f19745m;
            int i = c5080c2.f19667C;
            if (i != 0) {
                C5105t.m8329e(this.f19733a, i);
            } else {
                C5105t.m8328f(this.f19733a, c5080c2.f19689k);
            }
        }
    }

    /* renamed from: b */
    private void m8422b() {
        int i;
        int i2;
        C5080c c5080c = this.f19745m;
        boolean z = true;
        if (c5080c.f19691m && (i2 = c5080c.f19679a) != 0) {
            m8403k0(i2 > -4539718, c5080c.f19693o);
        }
        C5080c c5080c2 = this.f19745m;
        if (!c5080c2.f19692n || (i = c5080c2.f19680b) == 0) {
            return;
        }
        if (i <= -4539718) {
            z = false;
        }
        m8432R(z, c5080c2.f19694p);
    }

    /* renamed from: b0 */
    private int m8421b0(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.f19745m.f19689k) ? i : i | 8192;
    }

    /* renamed from: c */
    private void m8420c() {
        if (this.f19733a != null) {
            ViewTreeObserver$OnGlobalLayoutListenerC5086g viewTreeObserver$OnGlobalLayoutListenerC5086g = this.f19750r;
            if (viewTreeObserver$OnGlobalLayoutListenerC5086g != null) {
                viewTreeObserver$OnGlobalLayoutListenerC5086g.m8452a();
                this.f19750r = null;
            }
            C5083f.m8456b().m8454d(this);
            C5092k.m8373a().m8371c(this.f19745m.f19677O);
        }
    }

    /* renamed from: c0 */
    public static void m8419c0(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = C5100q.f19773b;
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
    public static boolean m8418d(View view) {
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
                if (((childAt instanceof DrawerLayout) && m8418d(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d0 */
    public static void m8417d0(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = C5100q.f19773b;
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
                        view.post(new RunnableC5088a(layoutParams, view, i, num));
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
    private void m8416e() {
        if (this.f19740h == null) {
            this.f19740h = m8391q0(this.f19733a);
        }
        C5087h c5087h = this.f19740h;
        if (c5087h == null || c5087h.f19753u) {
            return;
        }
        c5087h.m8445E();
    }

    /* renamed from: e0 */
    public static void m8415e0(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = C5100q.f19773b;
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
    private void m8414f() {
        ViewTreeObserver$OnGlobalLayoutListenerC5086g viewTreeObserver$OnGlobalLayoutListenerC5086g;
        if (Build.VERSION.SDK_INT >= 19) {
            if (this.f19742j) {
                C5087h c5087h = this.f19740h;
                if (c5087h == null) {
                    return;
                }
                if (c5087h.f19745m.f19670H) {
                    if (c5087h.f19750r == null) {
                        c5087h.f19750r = new ViewTreeObserver$OnGlobalLayoutListenerC5086g(c5087h);
                    }
                    C5087h c5087h2 = this.f19740h;
                    c5087h2.f19750r.m8450c(c5087h2.f19745m.f19671I);
                    return;
                }
                viewTreeObserver$OnGlobalLayoutListenerC5086g = c5087h.f19750r;
                if (viewTreeObserver$OnGlobalLayoutListenerC5086g == null) {
                    return;
                }
            } else if (this.f19745m.f19670H) {
                if (this.f19750r == null) {
                    this.f19750r = new ViewTreeObserver$OnGlobalLayoutListenerC5086g(this);
                }
                this.f19750r.m8450c(this.f19745m.f19671I);
                return;
            } else {
                viewTreeObserver$OnGlobalLayoutListenerC5086g = this.f19750r;
                if (viewTreeObserver$OnGlobalLayoutListenerC5086g == null) {
                    return;
                }
            }
            viewTreeObserver$OnGlobalLayoutListenerC5086g.m8451b();
        }
    }

    /* renamed from: f0 */
    private void m8413f0() {
        FrameLayout.LayoutParams layoutParams;
        int i;
        ViewGroup viewGroup = this.f19738f;
        int i2 = C5082e.f19716b;
        View findViewById = viewGroup.findViewById(i2);
        if (findViewById == null) {
            findViewById = new View(this.f19733a);
            findViewById.setId(i2);
            this.f19738f.addView(findViewById);
        }
        if (this.f19746n.m8471l()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f19746n.m8479d());
            i = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f19746n.m8477f(), -1);
            i = 8388613;
        }
        layoutParams.gravity = i;
        findViewById.setLayoutParams(layoutParams);
        C5080c c5080c = this.f19745m;
        findViewById.setBackgroundColor(C1017a.m22026a(c5080c.f19680b, c5080c.f19697s, c5080c.f19684f));
        C5080c c5080c2 = this.f19745m;
        findViewById.setVisibility((!c5080c2.f19672J || !c5080c2.f19673K || c5080c2.f19687i) ? 8 : 0);
    }

    /* renamed from: g */
    private void m8412g() {
        int m8381y = this.f19745m.f19666B ? m8381y(this.f19733a) : 0;
        int i = this.f19752t;
        if (i == 1) {
            m8417d0(this.f19733a, m8381y, this.f19745m.f19704z);
        } else if (i == 2) {
            m8415e0(this.f19733a, m8381y, this.f19745m.f19704z);
        } else if (i != 3) {
        } else {
            m8419c0(this.f19733a, m8381y, this.f19745m.f19665A);
        }
    }

    /* renamed from: g0 */
    private void m8411g0() {
        ViewGroup viewGroup = this.f19738f;
        int i = C5082e.f19715a;
        View findViewById = viewGroup.findViewById(i);
        if (findViewById == null) {
            findViewById = new View(this.f19733a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f19746n.m8474i());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(i);
            this.f19738f.addView(findViewById);
        }
        C5080c c5080c = this.f19745m;
        findViewById.setBackgroundColor(c5080c.f19695q ? C1017a.m22026a(c5080c.f19679a, c5080c.f19696r, c5080c.f19682d) : C1017a.m22026a(c5080c.f19679a, 0, c5080c.f19682d));
    }

    /* renamed from: h */
    private void m8410h() {
        if (Build.VERSION.SDK_INT < 28 || this.f19753u) {
            return;
        }
        WindowManager.LayoutParams attributes = this.f19737e.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        this.f19737e.setAttributes(attributes);
    }

    /* renamed from: i */
    private void m8408i() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            if (i < 21 || C5096m.m8350i()) {
                m8404k();
            } else {
                m8406j();
            }
            m8412g();
        }
    }

    /* renamed from: j */
    private void m8406j() {
        m8395o0();
        if (m8418d(this.f19738f.findViewById(16908290))) {
            m8424Z(0, 0, 0, 0);
            return;
        }
        int m8474i = (!this.f19745m.f19703y || this.f19752t != 4) ? 0 : this.f19746n.m8474i();
        if (this.f19745m.f19669G) {
            m8474i = this.f19746n.m8474i() + this.f19749q;
        }
        m8424Z(0, m8474i, 0, 0);
    }

    /* renamed from: k */
    private void m8404k() {
        if (this.f19745m.f19669G) {
            this.f19754v = true;
            this.f19739g.post(this);
            return;
        }
        this.f19754v = false;
        m8428V();
    }

    /* renamed from: l */
    private void m8402l() {
        View findViewById = this.f19738f.findViewById(C5082e.f19716b);
        C5080c c5080c = this.f19745m;
        if (!c5080c.f19672J || !c5080c.f19673K) {
            C5083f.m8456b().m8454d(this);
            findViewById.setVisibility(8);
        } else if (findViewById == null) {
        } else {
            C5083f.m8456b().m8457a(this);
            C5083f.m8456b().m8455c(this.f19733a.getApplication());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m8400m() {
        int i;
        int i2;
        if (m8418d(this.f19738f.findViewById(16908290))) {
            m8424Z(0, 0, 0, 0);
            return;
        }
        int m8474i = (!this.f19745m.f19703y || this.f19752t != 4) ? 0 : this.f19746n.m8474i();
        if (this.f19745m.f19669G) {
            m8474i = this.f19746n.m8474i() + this.f19749q;
        }
        if (this.f19746n.m8472k()) {
            C5080c c5080c = this.f19745m;
            if (c5080c.f19672J && c5080c.f19673K) {
                if (c5080c.f19686h) {
                    i = 0;
                } else if (this.f19746n.m8471l()) {
                    i2 = this.f19746n.m8479d();
                    i = 0;
                    if (!this.f19745m.f19687i) {
                        if (!this.f19746n.m8471l()) {
                            i = 0;
                        }
                        i2 = 0;
                    } else if (!this.f19746n.m8471l()) {
                        i = this.f19746n.m8477f();
                    }
                    m8424Z(0, m8474i, i, i2);
                } else {
                    i = this.f19746n.m8477f();
                }
                i2 = 0;
                if (!this.f19745m.f19687i) {
                }
                m8424Z(0, m8474i, i, i2);
            }
        }
        i = 0;
        i2 = 0;
        m8424Z(0, m8474i, i, i2);
    }

    /* renamed from: n0 */
    private void m8397n0() {
        int intValue;
        int intValue2;
        float f;
        if (this.f19745m.f19698t.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.f19745m.f19698t.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.f19745m.f19679a);
                Integer valueOf2 = Integer.valueOf(this.f19745m.f19696r);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    Integer key2 = entry2.getKey();
                    valueOf2 = entry2.getValue();
                    valueOf = key2;
                }
                if (key != null) {
                    if (Math.abs(this.f19745m.f19699u - 0.0f) == 0.0f) {
                        intValue = valueOf.intValue();
                        intValue2 = valueOf2.intValue();
                        f = this.f19745m.f19682d;
                    } else {
                        intValue = valueOf.intValue();
                        intValue2 = valueOf2.intValue();
                        f = this.f19745m.f19699u;
                    }
                    key.setBackgroundColor(C1017a.m22026a(intValue, intValue2, f));
                }
            }
        }
    }

    /* renamed from: o0 */
    private void m8395o0() {
        C5078a c5078a = new C5078a(this.f19733a);
        this.f19746n = c5078a;
        if (!this.f19753u || this.f19754v) {
            this.f19749q = c5078a.m8482a();
        }
    }

    /* renamed from: p0 */
    private void m8393p0() {
        m8422b();
        if (Build.VERSION.SDK_INT >= 19) {
            m8395o0();
            C5087h c5087h = this.f19740h;
            if (c5087h == null) {
                return;
            }
            if (this.f19742j) {
                c5087h.f19745m = this.f19745m;
            }
            if (!this.f19744l || !c5087h.f19755w) {
                return;
            }
            c5087h.f19745m.f19670H = false;
        }
    }

    /* renamed from: q0 */
    public static C5087h m8391q0(Activity activity) {
        return m8382x().m8341b(activity);
    }

    /* renamed from: r0 */
    public static C5087h m8389r0(androidx.fragment.app.DialogFragment dialogFragment) {
        return m8382x().m8340c(dialogFragment, false);
    }

    /* renamed from: s0 */
    public static C5087h m8387s0(Fragment fragment) {
        return m8382x().m8340c(fragment, false);
    }

    /* renamed from: x */
    private static C5102s m8382x() {
        return C5102s.m8337f();
    }

    @TargetApi(14)
    /* renamed from: y */
    public static int m8381y(Activity activity) {
        return new C5078a(activity).m8474i();
    }

    @TargetApi(14)
    /* renamed from: z */
    public static int m8380z(Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return m8381y(fragment.getActivity());
    }

    /* renamed from: A */
    public Fragment m8449A() {
        return this.f19734b;
    }

    /* renamed from: B */
    public Window m8448B() {
        return this.f19737e;
    }

    /* renamed from: D */
    public C5087h m8446D(EnumC5079b enumC5079b) {
        this.f19745m.f19688j = enumC5079b;
        if (Build.VERSION.SDK_INT == 19 || C5096m.m8350i()) {
            C5080c c5080c = this.f19745m;
            EnumC5079b enumC5079b2 = c5080c.f19688j;
            c5080c.f19687i = enumC5079b2 == EnumC5079b.FLAG_HIDE_NAVIGATION_BAR || enumC5079b2 == EnumC5079b.FLAG_HIDE_BAR;
        }
        return this;
    }

    /* renamed from: E */
    public void m8445E() {
        if (Build.VERSION.SDK_INT < 19 || !this.f19745m.f19675M) {
            return;
        }
        m8393p0();
        m8427W();
        m8408i();
        m8414f();
        m8397n0();
        this.f19753u = true;
    }

    /* renamed from: I */
    public boolean m8441I() {
        return this.f19753u;
    }

    /* renamed from: J */
    public boolean m8440J() {
        return this.f19743k;
    }

    /* renamed from: M */
    public C5087h m8437M(boolean z) {
        return m8436N(z, this.f19745m.f19671I);
    }

    /* renamed from: N */
    public C5087h m8436N(boolean z, int i) {
        C5080c c5080c = this.f19745m;
        c5080c.f19670H = z;
        c5080c.f19671I = i;
        this.f19755w = z;
        return this;
    }

    /* renamed from: O */
    public C5087h m8435O(int i) {
        return m8434P(C0464b.m24647b(this.f19733a, i));
    }

    /* renamed from: P */
    public C5087h m8434P(int i) {
        this.f19745m.f19680b = i;
        return this;
    }

    /* renamed from: Q */
    public C5087h m8433Q(boolean z) {
        return m8432R(z, 0.2f);
    }

    /* renamed from: R */
    public C5087h m8432R(boolean z, float f) {
        C5080c c5080c;
        this.f19745m.f19690l = z;
        if (!z || m8439K()) {
            c5080c = this.f19745m;
            f = c5080c.f19685g;
        } else {
            c5080c = this.f19745m;
        }
        c5080c.f19684f = f;
        return this;
    }

    /* renamed from: S */
    public void m8431S(Configuration configuration) {
        if ((C5096m.m8350i() || Build.VERSION.SDK_INT == 19) && this.f19753u && !this.f19742j && this.f19745m.f19673K) {
            m8445E();
        } else {
            m8408i();
        }
    }

    /* renamed from: T */
    public void m8430T() {
        C5087h c5087h;
        m8420c();
        if (this.f19744l && (c5087h = this.f19740h) != null) {
            C5080c c5080c = c5087h.f19745m;
            c5080c.f19670H = c5087h.f19755w;
            if (c5080c.f19688j != EnumC5079b.FLAG_SHOW_BAR) {
                c5087h.m8427W();
            }
        }
        this.f19753u = false;
    }

    /* renamed from: U */
    public void m8429U() {
        if (this.f19742j || !this.f19753u || this.f19745m == null) {
            return;
        }
        if (C5096m.m8350i() && this.f19745m.f19674L) {
            m8445E();
        } else if (this.f19745m.f19688j == EnumC5079b.FLAG_SHOW_BAR) {
        } else {
            m8427W();
        }
    }

    /* renamed from: W */
    public void m8427W() {
        int i = Build.VERSION.SDK_INT;
        int i2 = LogType.UNEXP;
        if (i < 21 || C5096m.m8350i()) {
            m8443G();
        } else {
            m8410h();
            i2 = m8426X(m8421b0(m8444F(LogType.UNEXP)));
        }
        this.f19738f.setSystemUiVisibility(m8447C(i2));
        m8423a0();
        if (this.f19745m.f19677O != null) {
            C5092k.m8373a().m8372b(this.f19733a.getApplication());
        }
    }

    /* renamed from: Y */
    public C5087h m8425Y(AbstractC5097n abstractC5097n) {
        if (abstractC5097n != null) {
            C5080c c5080c = this.f19745m;
            if (c5080c.f19678P == null) {
                c5080c.f19678P = abstractC5097n;
            }
        } else {
            C5080c c5080c2 = this.f19745m;
            if (c5080c2.f19678P != null) {
                c5080c2.f19678P = null;
            }
        }
        return this;
    }

    @Override // com.gyf.immersionbar.AbstractC5099p
    /* renamed from: a */
    public void mo8344a(boolean z) {
        View findViewById = this.f19738f.findViewById(C5082e.f19716b);
        if (findViewById != null) {
            this.f19746n = new C5078a(this.f19733a);
            int paddingBottom = this.f19739g.getPaddingBottom();
            int paddingRight = this.f19739g.getPaddingRight();
            if (!z) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                if (!m8418d(this.f19738f.findViewById(16908290))) {
                    if (this.f19747o == 0) {
                        this.f19747o = this.f19746n.m8479d();
                    }
                    if (this.f19748p == 0) {
                        this.f19748p = this.f19746n.m8477f();
                    }
                    if (!this.f19745m.f19687i) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.f19746n.m8471l()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.f19747o;
                            layoutParams.height = paddingBottom;
                            if (this.f19745m.f19686h) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            int i = this.f19748p;
                            layoutParams.width = i;
                            if (this.f19745m.f19686h) {
                                i = 0;
                            }
                            paddingRight = i;
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    m8424Z(0, this.f19739g.getPaddingTop(), paddingRight, paddingBottom);
                }
            }
            paddingBottom = 0;
            paddingRight = 0;
            m8424Z(0, this.f19739g.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    /* renamed from: h0 */
    public C5087h m8409h0(int i) {
        return m8407i0(C0464b.m24647b(this.f19733a, i));
    }

    /* renamed from: i0 */
    public C5087h m8407i0(int i) {
        this.f19745m.f19679a = i;
        return this;
    }

    /* renamed from: j0 */
    public C5087h m8405j0(boolean z) {
        return m8403k0(z, 0.2f);
    }

    /* renamed from: k0 */
    public C5087h m8403k0(boolean z, float f) {
        C5080c c5080c;
        this.f19745m.f19689k = z;
        if (!z || m8438L()) {
            c5080c = this.f19745m;
            c5080c.f19667C = c5080c.f19668D;
            f = c5080c.f19683e;
        } else {
            c5080c = this.f19745m;
        }
        c5080c.f19682d = f;
        return this;
    }

    /* renamed from: l0 */
    public C5087h m8401l0(View view) {
        return view == null ? this : m8399m0(view, true);
    }

    /* renamed from: m0 */
    public C5087h m8399m0(View view, boolean z) {
        if (view == null) {
            return this;
        }
        if (this.f19752t == 0) {
            this.f19752t = 1;
        }
        C5080c c5080c = this.f19745m;
        c5080c.f19704z = view;
        c5080c.f19695q = z;
        return this;
    }

    /* renamed from: n */
    public C5087h m8398n(boolean z) {
        this.f19745m.f19686h = z;
        return this;
    }

    /* renamed from: o */
    public int m8396o() {
        return this.f19749q;
    }

    /* renamed from: p */
    public Activity m8394p() {
        return this.f19733a;
    }

    /* renamed from: q */
    public C5078a m8392q() {
        if (this.f19746n == null) {
            this.f19746n = new C5078a(this.f19733a);
        }
        return this.f19746n;
    }

    /* renamed from: r */
    public C5080c m8390r() {
        return this.f19745m;
    }

    @Override // java.lang.Runnable
    public void run() {
        m8428V();
    }

    /* renamed from: s */
    public android.app.Fragment m8388s() {
        return this.f19735c;
    }

    /* renamed from: t */
    public int m8386t() {
        return this.f19732A;
    }

    /* renamed from: u */
    public int m8385u() {
        return this.f19756x;
    }

    /* renamed from: v */
    public int m8384v() {
        return this.f19758z;
    }

    /* renamed from: w */
    public int m8383w() {
        return this.f19757y;
    }
}
